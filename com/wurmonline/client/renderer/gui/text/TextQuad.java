/*     */ package com.wurmonline.client.renderer.gui.text;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Material;
/*     */ import com.wurmonline.client.renderer.MaterialInstance;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.FBO;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.math.Quaternion;
/*     */ import com.wurmonline.math.Transform;
/*     */ import com.wurmonline.math.Vector2f;
/*     */ import com.wurmonline.math.Vector3f;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import org.lwjgl.opengl.GLContext;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TextQuad
/*     */ {
/*     */   private static final boolean TEXTQUAD_DEBUG = false;
/*     */   private String text;
/*  44 */   private List<String> lines = new LinkedList<>();
/*     */   
/*     */   private Vector2f size;
/*  47 */   private Vector3f originPos = new Vector3f();
/*  48 */   private Vector3f originRotation = new Vector3f();
/*     */   
/*  50 */   private Vector3f offset = new Vector3f();
/*  51 */   private Vector3f rotation = new Vector3f();
/*     */   private TextFont font;
/*  53 */   private float minCharacterSize = 1.0F;
/*  54 */   private float maxCharacterSize = 1.0F;
/*  55 */   private float maxLineSize = 900.0F;
/*     */   
/*     */   private Matrix modelMatrix;
/*     */   
/*     */   private Pipeline pipeline;
/*     */   
/*     */   private Queue queue;
/*     */   private FBO fbo;
/*     */   private VertexBuffer vbo;
/*     */   private MaterialInstance material;
/*  65 */   private int tex_width = 0;
/*  66 */   private int tex_height = 0;
/*     */   
/*  68 */   private int text_width = 0;
/*  69 */   private int text_height = 0;
/*     */   
/*  71 */   private float tex_width_ratio = 0.0F;
/*  72 */   private float tex_height_ratio = 0.0F;
/*     */   
/*  74 */   private float longestLine = 0.0F;
/*     */   
/*     */   private boolean norender = false;
/*     */   
/*     */   private boolean loaded = false;
/*     */   
/*     */   private boolean dirty = false;
/*     */   
/*     */   public static boolean isSupported() {
/*  83 */     return ((GLContext.getCapabilities()).OpenGL30 && !Options.useFBO.disabled());
/*     */   }
/*     */ 
/*     */   
/*     */   public TextQuad(String text) {
/*  88 */     this(text, TextFont.getText());
/*     */   }
/*     */ 
/*     */   
/*     */   public TextQuad(String text, TextFont font) {
/*  93 */     this(text, font, new Vector2f(1.0F, 1.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   public TextQuad(String text, TextFont font, Vector2f size) {
/*  98 */     this(text, font, size, new Vector3f());
/*     */   }
/*     */ 
/*     */   
/*     */   public TextQuad(String text, TextFont font, Vector2f size, Vector3f offset) {
/* 103 */     this(text, font, size, offset, new Vector3f());
/*     */   }
/*     */ 
/*     */   
/*     */   public TextQuad(String text, TextFont font, Vector2f size, Vector3f offset, Vector3f rotation) {
/* 108 */     setRotation(rotation);
/* 109 */     setOffset(offset);
/* 110 */     setSize(size);
/* 111 */     setFont(font);
/* 112 */     setText(text);
/* 113 */     this.modelMatrix = Matrix.identityMatrix;
/*     */     
/* 115 */     this.dirty = true;
/*     */     
/* 117 */     if (GLHelper.useDeferredShading())
/*     */     {
/* 119 */       this.material = Material.load("material.simple").instance();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateMatrix() {
/* 126 */     Transform worldTransform = new Transform();
/* 127 */     Matrix model = new Matrix();
/*     */     
/* 129 */     worldTransform.rotation.fromAngles((float)Math.toRadians(this.originRotation.x), (float)Math.toRadians(this.originRotation.y), (float)Math.toRadians(this.originRotation.z));
/* 130 */     worldTransform.translation.set(this.originPos.x, this.originPos.y, this.originPos.z);
/*     */     
/* 132 */     Transform localTransform = new Transform();
/* 133 */     localTransform.translation.set(this.offset);
/* 134 */     Matrix localMatrix = new Matrix();
/* 135 */     localMatrix.fromTransform(localTransform);
/*     */     
/* 137 */     Transform rotTransform = new Transform();
/* 138 */     Quaternion quat = new Quaternion();
/* 139 */     quat.fromAngles((float)Math.toRadians(this.rotation.x), (float)Math.toRadians(this.rotation.y), (float)Math.toRadians(this.rotation.z));
/* 140 */     rotTransform.rotation.set(quat);
/* 141 */     Matrix rotMat = new Matrix();
/* 142 */     rotMat.fromTransform(rotTransform);
/* 143 */     Matrix world = new Matrix();
/* 144 */     world.fromTransform(worldTransform);
/*     */     
/* 146 */     Matrix res = new Matrix();
/* 147 */     Matrix.mult(rotMat, localMatrix, res);
/* 148 */     Matrix.mult(world, res, model);
/* 149 */     this.modelMatrix = model;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 154 */     if (this.dirty)
/*     */     {
/* 156 */       rebuild();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void rebuild() {
/* 162 */     calculateTextureSize();
/* 163 */     if (this.tex_width == 0 || this.tex_height == 0) {
/*     */       
/* 165 */       this.norender = true;
/* 166 */       this.dirty = false;
/*     */       
/*     */       return;
/*     */     } 
/* 170 */     if (this.fbo != null)
/*     */     {
/* 172 */       this.fbo.delete();
/*     */     }
/*     */     
/* 175 */     if (this.vbo == null) {
/*     */       
/* 177 */       this.vbo = VertexBuffer.create(VertexBuffer.Usage.DECORATION, 4, true, false, false, false, false, 2, 0, false, true);
/* 178 */       FloatBuffer verts = this.vbo.lock();
/* 179 */       verts.put(-this.size.x); verts.put(this.size.y); verts.put(0.0F);
/* 180 */       verts.put(0.0F); verts.put(1.0F);
/* 181 */       verts.put(-this.size.x); verts.put(-this.size.y); verts.put(0.0F);
/* 182 */       verts.put(0.0F); verts.put(0.0F);
/* 183 */       verts.put(this.size.x); verts.put(-this.size.y); verts.put(0.0F);
/* 184 */       verts.put(1.0F); verts.put(0.0F);
/* 185 */       verts.put(this.size.x); verts.put(this.size.y); verts.put(0.0F);
/* 186 */       verts.put(1.0F); verts.put(1.0F);
/* 187 */       this.vbo.unlock();
/*     */     } 
/*     */     
/* 190 */     if (this.pipeline == null) {
/*     */       
/* 192 */       this.pipeline = new Pipeline((Target)this.fbo);
/* 193 */       this.queue = new Queue(4, false);
/* 194 */       this.pipeline.addQueue(0, this.queue);
/*     */     } 
/*     */     
/* 197 */     this.fbo = new FBO(this.tex_width, this.tex_height, false, true, true, true, true, 6408, new int[] { 32856 });
/* 198 */     this.fbo.init();
/*     */     
/* 200 */     this.pipeline.setTarget((Target)this.fbo);
/* 201 */     this.pipeline.setViewport(0, 0, this.tex_width, this.tex_height);
/* 202 */     this.pipeline.clear(true, true, Color.ZERO, 0.0F);
/* 203 */     Matrix projection = new Matrix();
/*     */     
/* 205 */     this.queue.setProjectionMatrix(projection.orthoProjection(0.0F, this.tex_width, 0.0F, this.tex_height, -1.0F, 1.0F));
/* 206 */     this.queue.setViewMatrix(Matrix.staticIdentity());
/*     */     
/* 208 */     int lineIdx = 0;
/* 209 */     int line_height = this.font.getAscent() + this.font.getLeading() + this.font.getDescent();
/* 210 */     for (String line : this.lines) {
/*     */       
/* 212 */       this.font.moveTo((this.tex_width - this.font.getWidth(line)) / 2 + 1, line_height * ++lineIdx);
/* 213 */       this.font.paint(this.queue, line, 0.0F, 0.0F, 0.0F, 1.0F);
/*     */     } 
/* 215 */     this.pipeline.flush();
/* 216 */     this.queue.clear();
/*     */     
/* 218 */     this.loaded = true;
/* 219 */     this.dirty = false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculateTextureSize() {
/* 224 */     this.text_width = 0;
/* 225 */     this.text_height = this.lines.size() * (this.font.getAscent() + this.font.getLeading() + this.font.getDescent());
/*     */     
/* 227 */     for (String line : this.lines) {
/*     */       
/* 229 */       int length = this.font.getWidth(line);
/* 230 */       if (length > this.text_width) {
/* 231 */         this.text_width = length;
/*     */       }
/*     */     } 
/* 234 */     this.tex_width = (int)Math.pow(2.0D, Math.ceil(Math.log(this.text_width) / Math.log(2.0D)));
/* 235 */     this.tex_height = (int)Math.pow(2.0D, Math.ceil(Math.log(this.text_height) / Math.log(2.0D)));
/*     */     
/* 237 */     this.tex_width_ratio = this.text_width / this.tex_width;
/* 238 */     this.tex_height_ratio = this.text_height / this.tex_height;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 244 */     if (this.norender) {
/*     */       return;
/*     */     }
/* 247 */     if (this.vbo == null) {
/*     */       return;
/*     */     }
/* 250 */     if (this.fbo == null || this.fbo.getTexture() == null) {
/*     */       return;
/*     */     }
/* 253 */     if (!this.loaded) {
/*     */       
/* 255 */       GameCrashedException.warn("Tried to render uninitialized text quad!");
/*     */       
/*     */       return;
/*     */     } 
/* 259 */     Primitive p = queue.reservePrimitive();
/* 260 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 261 */     p.offset = 0;
/* 262 */     p.type = Primitive.Type.QUADS;
/* 263 */     p.clipRect = null;
/* 264 */     p.vertex = this.vbo;
/* 265 */     p.nolight = true;
/*     */     
/* 267 */     p.num = 1;
/* 268 */     p.texture[0] = this.fbo.getTexture();
/* 269 */     p.index = null;
/*     */     
/* 271 */     if (this.material != null) {
/*     */       
/* 273 */       p.materialInstance = this.material;
/* 274 */       p.program = this.material.getProgram();
/* 275 */       p.bindings = this.material.getProgramBindings();
/*     */     } 
/*     */     
/* 278 */     queue.queue(p, this.modelMatrix);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unload() {
/* 283 */     if (this.vbo != null)
/* 284 */       this.vbo.delete(); 
/* 285 */     if (this.fbo != null) {
/* 286 */       this.fbo.delete();
/*     */     }
/* 288 */     this.norender = true;
/* 289 */     this.loaded = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String text) {
/* 294 */     if (!text.equals(this.text)) {
/*     */       
/* 296 */       if (text.length() < 1) {
/*     */         
/* 298 */         this.norender = true;
/* 299 */         this.text = "";
/*     */         
/*     */         return;
/*     */       } 
/* 303 */       this.text = text;
/* 304 */       this.lines.clear();
/* 305 */       cutLine(text, text.toCharArray(), 0);
/* 306 */       this.dirty = true;
/* 307 */       this.norender = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOrigin(float x, float y, float z, float rx, float ry, float rz) {
/* 314 */     if (this.originPos.x == x && this.originPos.y == y && this.originPos.z == z && this.originRotation.x == rx && this.originRotation.y == ry && this.originRotation.z == rz) {
/*     */       return;
/*     */     }
/* 317 */     this.originPos.x = x;
/* 318 */     this.originPos.y = y;
/* 319 */     this.originPos.z = z;
/* 320 */     this.originRotation.x = rx;
/* 321 */     this.originRotation.y = ry;
/* 322 */     this.originRotation.z = rz;
/* 323 */     updateMatrix();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOffset(Vector3f offset) {
/* 328 */     this.offset = offset;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRotation(Vector3f rotation) {
/* 333 */     this.rotation = rotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFont(TextFont font) {
/* 338 */     if (!font.equals(this.font)) {
/*     */       
/* 340 */       this.font = font;
/* 341 */       this.dirty = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSize(Vector2f size) {
/* 347 */     this.size = size.divide(2.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaxLineSize(float maxLineSize) {
/* 352 */     this.maxLineSize = maxLineSize;
/* 353 */     this.lines.clear();
/* 354 */     cutLine(this.text, this.text.toCharArray(), 0);
/*     */   }
/*     */ 
/*     */   
/*     */   private void cutLine(String line, char[] chars, int startIndex) {
/* 359 */     int maxTextWidth = (int)this.maxLineSize;
/* 360 */     int len = chars.length;
/*     */     
/* 362 */     float charWidthMult = Math.max(1024.0F / Options.getTextureSize(Options.maxTextureSize), 1.0F);
/*     */     
/* 364 */     float measuredLength = 0.0F;
/* 365 */     int measuredUntil = startIndex;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 370 */     int pos = startIndex;
/*     */     
/* 372 */     while (measuredUntil < len) {
/*     */ 
/*     */       
/* 375 */       while (pos < len && chars[pos] != ' ') {
/* 376 */         pos++;
/*     */       }
/*     */       
/* 379 */       measuredLength += this.font.getWidth(chars, measuredUntil, pos - measuredUntil) * charWidthMult;
/* 380 */       int previousMeasure = measuredUntil;
/* 381 */       measuredUntil = pos;
/*     */ 
/*     */       
/* 384 */       if (measuredLength > maxTextWidth) {
/*     */ 
/*     */         
/* 387 */         if (startIndex != previousMeasure) {
/*     */           
/* 389 */           pos = previousMeasure;
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 394 */         pos = measuredUntil;
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */       
/* 400 */       while (pos < len && chars[pos] == ' ') {
/* 401 */         pos++;
/*     */       }
/*     */     } 
/*     */     
/* 405 */     String segment = new String(chars, startIndex, pos - startIndex);
/*     */ 
/*     */     
/* 408 */     addLine(segment);
/*     */ 
/*     */     
/* 411 */     while (pos < len && chars[pos] == ' ') {
/* 412 */       pos++;
/*     */     }
/*     */     
/* 415 */     if (pos < len)
/*     */     {
/* 417 */       cutLine(line, chars, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void addLine(String line) {
/* 423 */     this.lines.add(line);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\text\TextQuad.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */