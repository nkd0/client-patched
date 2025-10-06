/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.cell.CreatureCellRenderable;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.resources.textures.TextureLoader;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TargetIronRenderer
/*     */   extends TargetWindowRenderer
/*     */ {
/*  19 */   private Texture unitframes = null;
/*  20 */   private VertexBuffer vbo = null;
/*     */   
/*     */   private Matrix matrix;
/*     */   private boolean initialized = false;
/*  24 */   private final int bgSizeWidth = 249;
/*  25 */   private final int bgSizeHeight = 75;
/*     */   
/*  27 */   private final int bgFrameSize = 70;
/*     */   
/*  29 */   private final int bgBarWidth = 159;
/*  30 */   private final int bgBarHeight = 9;
/*     */   
/*  32 */   private final int bgSelectedBarHeight = 21;
/*     */   
/*     */   private float bgScale;
/*  35 */   private long lastCreatureID = -1L;
/*  36 */   private float lastDamagePercent = 0.0F;
/*     */   
/*  38 */   private final int[] plainFramePosition = new int[] { 442, 138 };
/*  39 */   private final int[] friendlyFramePosition = new int[] { 442, 208 };
/*  40 */   private final int[] enemyFramePosition = new int[] { 442, 278 };
/*  41 */   private final int[] enemyJKFramePosition = new int[] { 232, 372 };
/*  42 */   private final int[] friendlyJKFramePosition = new int[] { 232, 442 };
/*  43 */   private final int[] enemyMRFramePosition = new int[] { 302, 372 };
/*  44 */   private final int[] friendlyMRFramePosition = new int[] { 302, 442 };
/*  45 */   private final int[] enemyFDFramePosition = new int[] { 372, 372 };
/*  46 */   private final int[] friendlyFDFramePosition = new int[] { 372, 442 };
/*  47 */   private final int[] enemyBLFramePosition = new int[] { 442, 372 };
/*  48 */   private final int[] friendlyBLFramePosition = new int[] { 442, 442 };
/*     */   
/*  50 */   private int[] currentBackground = this.plainFramePosition;
/*     */ 
/*     */   
/*  53 */   private ResourceTexture creatureTex = null;
/*     */   
/*  55 */   private String currentCreatureMapping = null;
/*     */   
/*     */   private static final int CREATURE_TEX_SIZE = 64;
/*     */   
/*     */   private ResourceTexture frameTex;
/*     */ 
/*     */   
/*     */   public TargetIronRenderer(TargetWindow targetWindow) {
/*  63 */     super(targetWindow);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void init() {
/*  69 */     if (this.targetWindow.text.getHeight() > 19.0F) {
/*  70 */       this.bgScale = this.targetWindow.text.getHeight() / 15.0F;
/*     */     } else {
/*  72 */       this.bgScale = 1.0F;
/*     */     } 
/*  74 */     updatePosition();
/*     */     
/*  76 */     this.frameTex = ResourceTextureLoader.getResidentTexture("img.texture.gui.unitframes", TextureLoader.Filter.LINEAR, false, false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 20, true, false, false, false, false, 2, 0, true, true);
/*  82 */     FloatBuffer vertex = this.vbo.lock();
/*     */     
/*  84 */     float[] tex = GaugeComponent.TranslateLocationtoUV(this.currentBackground[0], this.currentBackground[1], 70, 70, 512, 512);
/*  85 */     vertex.put(new float[] { 0.0F, 70.0F, 0.0F });
/*  86 */     vertex.put(new float[] { tex[2], tex[3] });
/*  87 */     vertex.put(new float[] { 70.0F, 70.0F, 0.0F });
/*  88 */     vertex.put(new float[] { tex[4], tex[5] });
/*  89 */     vertex.put(new float[] { 70.0F, 0.0F, 0.0F });
/*  90 */     vertex.put(new float[] { tex[6], tex[7] });
/*  91 */     vertex.put(new float[] { 0.0F, 0.0F, 0.0F });
/*  92 */     vertex.put(new float[] { tex[0], tex[1] });
/*     */     
/*  94 */     tex = GaugeComponent.TranslateLocationtoUV(248, 38, 249, 75, 512, 512);
/*  95 */     vertex.put(new float[] { 0.0F, 75.0F, 0.0F });
/*  96 */     vertex.put(new float[] { tex[2], tex[3] });
/*  97 */     vertex.put(new float[] { 249.0F, 75.0F, 0.0F });
/*  98 */     vertex.put(new float[] { tex[4], tex[5] });
/*  99 */     vertex.put(new float[] { 249.0F, 0.0F, 0.0F });
/* 100 */     vertex.put(new float[] { tex[6], tex[7] });
/* 101 */     vertex.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 102 */     vertex.put(new float[] { tex[0], tex[1] });
/*     */     
/* 104 */     tex = GaugeComponent.TranslateLocationtoUV(1, 159, 159, 9, 512, 512);
/* 105 */     vertex.put(new float[] { 0.0F, 9.0F, 0.0F });
/* 106 */     vertex.put(new float[] { tex[2], tex[3] });
/* 107 */     vertex.put(new float[] { 159.0F, 9.0F, 0.0F });
/* 108 */     vertex.put(new float[] { tex[4], tex[5] });
/* 109 */     vertex.put(new float[] { 159.0F, 0.0F, 0.0F });
/* 110 */     vertex.put(new float[] { tex[6], tex[7] });
/* 111 */     vertex.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 112 */     vertex.put(new float[] { tex[0], tex[1] });
/*     */     
/* 114 */     tex = GaugeComponent.TranslateLocationtoUV(1, 131, 159, 9, 512, 512);
/* 115 */     vertex.put(new float[] { 0.0F, 9.0F, 0.0F });
/* 116 */     vertex.put(new float[] { tex[2], tex[3] });
/* 117 */     vertex.put(new float[] { 159.0F, 9.0F, 0.0F });
/* 118 */     vertex.put(new float[] { tex[4], tex[5] });
/* 119 */     vertex.put(new float[] { 159.0F, 0.0F, 0.0F });
/* 120 */     vertex.put(new float[] { tex[6], tex[7] });
/* 121 */     vertex.put(new float[] { 0.0F, 0.0F, 0.0F });
/* 122 */     vertex.put(new float[] { tex[0], tex[1] });
/*     */     
/* 124 */     int margin = 3;
/* 125 */     vertex.put(new float[] { 3.0F, 67.0F, 0.0F });
/* 126 */     vertex.put(new float[] { 0.0F, 1.0F });
/* 127 */     vertex.put(new float[] { 67.0F, 67.0F, 0.0F });
/* 128 */     vertex.put(new float[] { 1.0F, 1.0F });
/* 129 */     vertex.put(new float[] { 67.0F, 3.0F, 0.0F });
/* 130 */     vertex.put(new float[] { 1.0F, 0.0F });
/* 131 */     vertex.put(new float[] { 3.0F, 3.0F, 0.0F });
/* 132 */     vertex.put(new float[] { 0.0F, 0.0F });
/*     */     
/* 134 */     this.vbo.unlock();
/*     */     
/* 136 */     this.unitframes = (Texture)ResourceTextureLoader.getNowrapLinearTexture("img.texture.gui.unitframes");
/* 137 */     this.matrix = Matrix.createIdentity();
/*     */     
/* 139 */     this.initialized = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 145 */     if (!this.initialized) {
/*     */       return;
/*     */     }
/*     */     
/* 149 */     int x = this.targetWindow.x;
/* 150 */     int y = this.targetWindow.y;
/*     */     
/* 152 */     Primitive p = queue.reservePrimitive();
/* 153 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 154 */     p.num = 1;
/* 155 */     p.type = Primitive.Type.QUADS;
/* 156 */     p.texture[0] = this.unitframes;
/* 157 */     p.vertex = this.vbo;
/* 158 */     this.matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 159 */     queue.queue(p, this.matrix);
/*     */     
/* 161 */     if (this.creatureTex != null) {
/*     */       
/* 163 */       p = queue.reservePrimitive();
/* 164 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 165 */       p.num = 1;
/* 166 */       p.type = Primitive.Type.QUADS;
/* 167 */       p.texture[0] = (Texture)this.creatureTex;
/* 168 */       p.vertex = this.vbo;
/* 169 */       p.offset = 16;
/* 170 */       this.matrix.fromTranslationAndNonUniformScale(x, y, 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 171 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */ 
/*     */     
/* 175 */     p = queue.reservePrimitive();
/* 176 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 177 */     p.num = 1;
/* 178 */     p.type = Primitive.Type.QUADS;
/* 179 */     p.texture[0] = this.unitframes;
/* 180 */     p.vertex = this.vbo;
/* 181 */     p.offset = 4;
/* 182 */     this.matrix.fromTranslationAndNonUniformScale((x - 2), (y - 2), 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 183 */     queue.queue(p, this.matrix);
/*     */     
/* 185 */     if (this.targetWindow.creature != null) {
/*     */       
/* 187 */       p = queue.reservePrimitive();
/* 188 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 189 */       p.num = 2;
/* 190 */       p.type = Primitive.Type.QUADS;
/* 191 */       p.texture[0] = this.unitframes;
/* 192 */       p.vertex = this.vbo;
/* 193 */       p.offset = 8;
/* 194 */       this.matrix.fromTranslationAndNonUniformScale(x + 78.0F * this.bgScale, y + 23.0F * this.bgScale, 0.0F, this.bgScale, this.bgScale, 1.0F);
/* 195 */       queue.queue(p, this.matrix);
/*     */     } 
/*     */     
/* 198 */     this.targetWindow.text.moveTo((int)(x + 78.0F * this.bgScale), (int)((y - 1) + (this.targetWindow.text.getHeight() + 21.0F * this.bgScale) / 2.0F));
/*     */     
/* 200 */     if (this.targetWindow.creature != null) {
/* 201 */       this.targetWindow.text.paint(queue, this.targetWindow.creature.getCreatureData().getName(), 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } else {
/* 203 */       this.targetWindow.text.paint(queue, "No target", 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateDamageVBO() {
/* 208 */     if (!this.initialized) {
/*     */       return;
/*     */     }
/* 211 */     CreatureCellRenderable targetCreature = this.targetWindow.creature;
/*     */     
/* 213 */     if (targetCreature != null && (this.lastDamagePercent != this.targetWindow.targetHealth || this.lastCreatureID == targetCreature.getId())) {
/*     */ 
/*     */       
/* 216 */       int newW = (int)(this.targetWindow.targetHealth / 100.0F * 159.0F);
/* 217 */       float[] tex = GaugeComponent.TranslateLocationtoUV(1, 78, newW, 75, 512, 512);
/*     */       
/* 219 */       FloatBuffer uniBuffer = this.vbo.lock();
/*     */ 
/*     */       
/* 222 */       uniBuffer.put(65, newW);
/* 223 */       uniBuffer.put(70, newW);
/*     */       
/* 225 */       uniBuffer.put(68, tex[4]);
/* 226 */       uniBuffer.put(73, tex[4]);
/*     */       
/* 228 */       this.vbo.unlock();
/*     */       
/* 230 */       this.lastDamagePercent = this.targetWindow.targetHealth;
/* 231 */       this.lastCreatureID = targetCreature.getId();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateFrameBackground() {
/*     */     int[] newFrame;
/* 237 */     if (!this.initialized) {
/*     */       return;
/*     */     }
/* 240 */     CreatureCellRenderable targetCreature = this.targetWindow.creature;
/*     */     
/* 242 */     if (targetCreature == null) {
/*     */       
/* 244 */       newFrame = this.plainFramePosition;
/* 245 */       switchIconTexture(null);
/*     */     }
/*     */     else {
/*     */       
/* 249 */       if (targetCreature.isFriend()) {
/*     */         
/* 251 */         switch (targetCreature.getKingdomId()) {
/*     */           
/*     */           case 1:
/* 254 */             newFrame = this.friendlyJKFramePosition;
/*     */             break;
/*     */           case 4:
/* 257 */             newFrame = this.friendlyFDFramePosition;
/*     */             break;
/*     */           case 2:
/* 260 */             newFrame = this.friendlyMRFramePosition;
/*     */             break;
/*     */           case 3:
/* 263 */             newFrame = this.friendlyBLFramePosition;
/*     */             break;
/*     */           default:
/* 266 */             newFrame = this.friendlyFramePosition;
/*     */             break;
/*     */         } 
/*     */       
/*     */       } else {
/* 271 */         switch (targetCreature.getKingdomId()) {
/*     */           
/*     */           case 1:
/* 274 */             newFrame = this.enemyJKFramePosition;
/*     */             break;
/*     */           case 4:
/* 277 */             newFrame = this.enemyFDFramePosition;
/*     */             break;
/*     */           case 2:
/* 280 */             newFrame = this.enemyMRFramePosition;
/*     */             break;
/*     */           case 3:
/* 283 */             newFrame = this.enemyBLFramePosition;
/*     */             break;
/*     */           default:
/* 286 */             newFrame = this.enemyFramePosition;
/*     */             break;
/*     */         } 
/*     */       } 
/* 290 */       if (newFrame == this.enemyFramePosition || newFrame == this.friendlyFramePosition) {
/*     */ 
/*     */         
/* 293 */         switchIconTexture(targetCreature.getModelName().toString());
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 298 */         switchIconTexture(null);
/*     */       } 
/*     */     } 
/*     */     
/* 302 */     if (newFrame != this.currentBackground) {
/*     */       
/* 304 */       this.currentBackground = newFrame;
/*     */       
/* 306 */       float[] tex = GaugeComponent.TranslateLocationtoUV(this.currentBackground[0], this.currentBackground[1], 70, 70, 512, 512);
/*     */       
/* 308 */       FloatBuffer uniBuffer = this.vbo.lock();
/*     */ 
/*     */       
/* 311 */       uniBuffer.put(3, tex[2]); uniBuffer.put(4, tex[3]);
/* 312 */       uniBuffer.put(8, tex[4]); uniBuffer.put(9, tex[5]);
/* 313 */       uniBuffer.put(13, tex[6]); uniBuffer.put(14, tex[7]);
/* 314 */       uniBuffer.put(18, tex[0]); uniBuffer.put(19, tex[1]);
/*     */       
/* 316 */       if (this.vbo != null) {
/* 317 */         this.vbo.unlock();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void switchIconTexture(String newMapping) {
/* 330 */     if (newMapping == null) {
/*     */       
/* 332 */       this.currentCreatureMapping = null;
/*     */       
/* 334 */       this.creatureTex = null;
/*     */     }
/* 336 */     else if (!newMapping.equals(this.currentCreatureMapping)) {
/*     */       
/* 338 */       this.currentCreatureMapping = newMapping;
/* 339 */       this.creatureTex = ResourceTextureLoader.getNearestTexture("icon." + this.currentCreatureMapping);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePosition() {
/* 346 */     int newWidth = (int)(249.0F * this.bgScale);
/* 347 */     int newHeight = (int)(75.0F * this.bgScale);
/* 348 */     this.targetWindow.setSize(newWidth, newHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 354 */     if (xMouse < this.targetWindow.x + 249.0F * this.bgScale && this.targetWindow.creature != null) {
/*     */       
/* 356 */       WurmComponent.hud.popupRequested(xMouse, yMouse, this.targetWindow.targetName, this.targetWindow.targetId);
/*     */     }
/*     */     else {
/*     */       
/* 360 */       WurmPopup popup = new WurmPopup("targetMenu", "Options", xMouse, yMouse);
/*     */       
/* 362 */       popup.addSeparator();
/*     */       
/* 364 */       this.targetWindow.dragger.addContextMenuEntry(popup);
/*     */       
/* 366 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide window", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 371 */               hud.toggleTargetWindowVisible();
/*     */             }
/*     */           });
/*     */       
/* 375 */       WurmComponent.hud.showPopupComponent(popup);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 382 */     if (this.targetWindow.creature != null)
/*     */     {
/* 384 */       this.targetWindow.targetHealth = this.targetWindow.targetHealth * 0.8F + this.targetWindow.creature.getPercentHealth() * 0.2F;
/*     */     }
/*     */     
/* 387 */     updateDamageVBO();
/* 388 */     updateFrameBackground();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\TargetIronRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */