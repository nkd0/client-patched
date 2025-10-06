/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.FBO;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.renderer.shaders.Uniform;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ final class FramePostProcessing
/*     */ {
/*  30 */   private static boolean postprocessAvailable = ((GLContext.getCapabilities()).OpenGL30 && GLHelper.useDeferredShading());
/*     */   
/*     */   private Program fxaaProgram;
/*     */   
/*     */   private ProgramBindings fxaaBindings;
/*     */   
/*     */   private FloatBuffer fxaaSize;
/*     */   
/*     */   private Program bloomProgram;
/*     */   
/*     */   private FBO bloomFbo;
/*     */   
/*     */   private Pipeline bloomPipeline;
/*     */   
/*     */   private Queue bloomQueue;
/*     */   
/*     */   private Program gaussBlurProgram;
/*     */   
/*     */   private ProgramBindings gaussBlurBindings;
/*     */   
/*     */   private final FloatBuffer gaussDirection;
/*     */   
/*     */   private final FloatBuffer gaussResolution;
/*     */   
/*     */   private Program vignetteProgram;
/*     */   
/*     */   private Program ssaoProgram;
/*     */   
/*     */   private FBO ssaoFbo;
/*     */   
/*     */   private Pipeline ssaoPipeline;
/*     */   
/*     */   private Queue ssaoQueue;
/*     */   
/*     */   private int width;
/*     */   
/*     */   private int height;
/*     */   private int outputWidth;
/*     */   private int outputHeight;
/*     */   private World world;
/*     */   private DeferredRenderer deferredRenderer;
/*     */   
/*     */   public FramePostProcessing(World world, DeferredRenderer deferredRenderer) {
/*  73 */     this.world = world;
/*  74 */     this.deferredRenderer = deferredRenderer;
/*     */     
/*  76 */     this.width = WurmClientBase.getGameWindow().getWidth();
/*  77 */     this.height = WurmClientBase.getGameWindow().getHeight();
/*     */     
/*  79 */     this.outputWidth = WurmClientBase.getGameWindow().getWidth();
/*  80 */     this.outputHeight = WurmClientBase.getGameWindow().getHeight();
/*     */     
/*  82 */     this.fxaaProgram = Program.load("program.fxaa");
/*  83 */     this.fxaaBindings = new ProgramBindings();
/*  84 */     this.fxaaSize = BufferUtils.createFloatBuffer(2);
/*  85 */     this.fxaaSize.put(this.width); this.fxaaSize.put(this.height);
/*  86 */     this.fxaaBindings.bindUniformFloat(this.fxaaProgram.getUniformByName("frameBufSize"), this.fxaaSize);
/*     */     
/*  88 */     this.bloomProgram = Program.load("program.bloom");
/*  89 */     this.bloomFbo = new FBO(this.width, this.height, false, true, false, false, false, 6408, new int[] { 32856 });
/*  90 */     this.bloomFbo.init();
/*  91 */     this.bloomPipeline = new Pipeline((Target)this.bloomFbo);
/*  92 */     this.bloomQueue = new Queue(1, false);
/*  93 */     this.bloomPipeline.addQueue(0, this.bloomQueue);
/*     */     
/*  95 */     this.gaussBlurProgram = Program.load("program.gaussBlur");
/*  96 */     this.gaussDirection = BufferUtils.createFloatBuffer(2);
/*  97 */     this.gaussResolution = BufferUtils.createFloatBuffer(2);
/*  98 */     this.gaussBlurBindings = new ProgramBindings();
/*  99 */     this.gaussBlurBindings.bindUniformFloat(this.gaussBlurProgram.getUniformByName("resolution"), this.gaussResolution);
/* 100 */     this.gaussBlurBindings.bindUniformFloat(this.gaussBlurProgram.getUniformByName("direction"), this.gaussDirection);
/*     */     
/* 102 */     this.vignetteProgram = Program.load("program.vignette");
/*     */   }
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
/*     */   public void sizeChanged() {
/* 119 */     this.fxaaSize.rewind();
/* 120 */     this.fxaaSize.put(this.outputWidth); this.fxaaSize.put(this.outputHeight);
/*     */     
/* 122 */     this.bloomFbo = new FBO(this.width / 2, this.height / 2, false, true, false, false, false, 6408, new int[] { 32856 });
/* 123 */     this.bloomFbo.init();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setSize(int width, int height) {
/* 129 */     if (this.width != width || this.height != height) {
/*     */       
/* 131 */       this.outputWidth = WurmClientBase.getGameWindow().getWidth();
/* 132 */       this.outputHeight = WurmClientBase.getGameWindow().getHeight();
/*     */       
/* 134 */       this.width = width;
/* 135 */       this.height = height;
/* 136 */       sizeChanged();
/* 137 */       return true;
/*     */     } 
/* 139 */     this.width = width;
/* 140 */     this.height = height;
/* 141 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private void doGaussBlur(Pipeline pipeline, Queue queue) {
/* 146 */     FBO fbo = (FBO)pipeline.getTarget();
/* 147 */     int fWidth = fbo.getWidth();
/* 148 */     int fHeight = fbo.getHeight();
/*     */     
/* 150 */     this.gaussResolution.rewind();
/* 151 */     this.gaussResolution.put(fWidth);
/* 152 */     this.gaussResolution.put(fHeight);
/*     */     
/* 154 */     Primitive p = queue.reservePrimitive();
/* 155 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 156 */     p.texture[0] = fbo.getTexture();
/* 157 */     p.texture[1] = null;
/* 158 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 159 */     p.num = 2;
/* 160 */     p.offset = 0;
/* 161 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 162 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 163 */     p.setColor(1.0F, 0.0F, 0.0F, 1.0F);
/* 164 */     p.program = this.gaussBlurProgram;
/* 165 */     this.gaussDirection.clear();
/* 166 */     this.gaussDirection.put(1.0F); this.gaussDirection.put(0.0F);
/* 167 */     p.bindings = this.gaussBlurBindings;
/*     */     
/* 169 */     queue.queue(p, null);
/*     */     
/* 171 */     pipeline.setViewport(0, 0, fWidth, fHeight);
/* 172 */     pipeline.setTarget((Target)fbo);
/* 173 */     pipeline.flush();
/* 174 */     queue.clear();
/*     */ 
/*     */     
/* 177 */     p = queue.reservePrimitive();
/* 178 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 179 */     p.texture[0] = fbo.getTexture();
/* 180 */     p.texture[1] = null;
/* 181 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 182 */     p.num = 2;
/* 183 */     p.offset = 0;
/* 184 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 185 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 186 */     p.program = this.gaussBlurProgram;
/* 187 */     this.gaussDirection.clear();
/* 188 */     this.gaussDirection.put(0.0F); this.gaussDirection.put(1.0F);
/* 189 */     p.bindings = this.gaussBlurBindings;
/*     */     
/* 191 */     queue.queue(p, null);
/*     */     
/* 193 */     pipeline.setViewport(0, 0, fWidth, fHeight);
/* 194 */     pipeline.setTarget((Target)fbo);
/* 195 */     pipeline.flush();
/* 196 */     queue.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderBloom(Queue queue) {
/* 208 */     this.bloomQueue.clear();
/*     */     
/* 210 */     Matrix projectionBlur = new Matrix();
/* 211 */     projectionBlur.orthoProjection(0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 1.0F);
/* 212 */     this.bloomQueue.setProjectionMatrix(projectionBlur);
/* 213 */     this.bloomQueue.setViewMatrix(null);
/*     */     
/* 215 */     Primitive p = this.bloomQueue.reservePrimitive();
/* 216 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 217 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 218 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 219 */     p.num = 2;
/*     */     
/* 221 */     p.program = null;
/* 222 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 223 */     p.program = this.bloomProgram;
/* 224 */     this.bloomQueue.queue(p, null);
/*     */     
/* 226 */     this.bloomPipeline.setViewport(0, 0, this.width / 2, this.height / 2);
/* 227 */     this.bloomPipeline.setTarget((Target)this.bloomFbo);
/* 228 */     this.bloomPipeline.flush();
/* 229 */     this.bloomQueue.clear();
/*     */ 
/*     */     
/* 232 */     int blurPasses = 3;
/* 233 */     for (int i = 0; i < 3; i++)
/*     */     {
/* 235 */       doGaussBlur(this.bloomPipeline, this.bloomQueue);
/*     */     }
/*     */     
/* 238 */     p = queue.reservePrimitive();
/* 239 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 240 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 241 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 242 */     p.num = 2;
/* 243 */     p.texture[0] = this.bloomFbo.getTexture();
/* 244 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 245 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 246 */     p.blendmode = Primitive.BlendMode.ADD;
/* 247 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderSSAO(Queue queue) {
/* 252 */     Matrix projectionScreen = new Matrix();
/* 253 */     projectionScreen.orthoProjection(0.0F, 1.0F, 0.0F, 1.0F, -1.0F, 1.0F);
/* 254 */     this.ssaoQueue.setProjectionMatrix(projectionScreen);
/* 255 */     this.ssaoQueue.setViewMatrix(null);
/* 256 */     this.ssaoQueue.clear();
/* 257 */     Primitive p = this.ssaoQueue.reservePrimitive();
/* 258 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 259 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 260 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 261 */     p.num = 2;
/* 262 */     p.texture[0] = this.deferredRenderer.getRenderTarget().getDepthTexture();
/* 263 */     p.texture[1] = this.deferredRenderer.getRenderTarget().getNormalTexture();
/* 264 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 265 */     p.blendmode = Primitive.BlendMode.OPAQUE;
/* 266 */     p.program = this.ssaoProgram;
/* 267 */     ProgramBindings bindings = new ProgramBindings();
/*     */     
/* 269 */     bindings.bindUniformSampler(this.ssaoProgram.getUniformByName("tex0").getLocation(), 0);
/* 270 */     bindings.bindUniformSampler(this.ssaoProgram.getUniformByName("tex1").getLocation(), 1);
/*     */     
/* 272 */     Matrix projview = new Matrix();
/* 273 */     Matrix.mult((this.world.getWorldRenderer()).projectionMatrixWorld, (this.world.getWorldRenderer()).viewMatrixWorldRender, projview);
/*     */     
/* 275 */     Uniform puni = this.ssaoProgram.getUniformByName("projView");
/* 276 */     ProgramBindings.UniformBindingFloat ubf = bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 277 */     ubf.values = projview.getBuffer();
/*     */     
/* 279 */     puni = this.ssaoProgram.getUniformByName("projection");
/* 280 */     ubf = bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 281 */     ubf.values = (this.world.getWorldRenderer()).projectionMatrixWorld.getBuffer();
/* 282 */     puni = this.ssaoProgram.getUniformByName("view");
/* 283 */     ubf = bindings.bindUniformMatrix(puni.getLocation(), puni.getDimension(), puni.getType());
/* 284 */     ubf.values = (this.world.getWorldRenderer()).viewMatrixWorldRender.getBuffer();
/* 285 */     p.bindings = bindings;
/* 286 */     this.ssaoQueue.queue(p, null);
/*     */     
/* 288 */     this.ssaoPipeline.setViewport(0, 0, this.width, this.height);
/* 289 */     this.ssaoPipeline.setTarget((Target)this.ssaoFbo);
/* 290 */     this.ssaoPipeline.flush();
/*     */     
/* 292 */     int blurPasses = 1;
/* 293 */     for (int i = 0; i < blurPasses; i++)
/*     */     {
/* 295 */       doGaussBlur(this.ssaoPipeline, this.ssaoQueue);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void renderWorldTexture(Queue queue) {
/* 301 */     Primitive p = queue.reservePrimitive();
/* 302 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 303 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 304 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 305 */     p.num = 2;
/* 306 */     p.texture[0] = this.deferredRenderer.getPostLightTarget().getTexture();
/* 307 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/*     */     
/* 309 */     if (Options.useFXAA.value()) {
/*     */       
/* 311 */       p.program = this.fxaaProgram;
/* 312 */       p.bindings = this.fxaaBindings;
/*     */     } 
/* 314 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderVignette(Queue queue) {
/* 320 */     Primitive p = queue.reservePrimitive();
/* 321 */     p.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/* 322 */     p.vertex = Primitive.staticVertexSquareVerticalFlip2D;
/* 323 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 324 */     p.num = 2;
/* 325 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 326 */     p.program = this.vignetteProgram;
/* 327 */     p.blendmode = Primitive.BlendMode.ALPHABLEND;
/* 328 */     queue.queue(p, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void finishPostprocess(Queue queue) {
/* 333 */     renderWorldTexture(queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isPostprocessAvailable() {
/* 338 */     return (postprocessAvailable && !Options.useFBO.disabled());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\FramePostProcessing.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */