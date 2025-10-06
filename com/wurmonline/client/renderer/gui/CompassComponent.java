/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.resources.textures.ResourceTexture;
/*     */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.resources.textures.TextureLoader;
/*     */ import com.wurmonline.client.settings.WindowPosition;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CompassComponent
/*     */   extends StaticComponent
/*     */   implements WindowSerializer
/*     */ {
/*     */   private static final float FADE_STEP = 0.04F;
/*     */   private static final int SMALL_SIZE = 64;
/*     */   private static final int LARGE_SIZE = 128;
/*     */   private final World world;
/*     */   private final DragController dragger;
/*     */   private boolean smallSize;
/*     */   private int ql;
/*     */   private boolean isMoving;
/*     */   private float actualAngle;
/*     */   private float fadeAlpha;
/*     */   private float stability;
/*     */   private float stabilityIncrease;
/*     */   private float stabilityDecrease;
/*     */   private final VertexBuffer vbo;
/*  40 */   private final Matrix modelMatrix = new Matrix();
/*     */ 
/*     */   
/*     */   CompassComponent(World world) {
/*  44 */     super("Compass", 170, 16, 128, 128);
/*     */     
/*  46 */     this.world = world;
/*  47 */     this.dragger = new DragController(this);
/*     */     
/*  49 */     this.vbo = VertexBuffer.create(VertexBuffer.Usage.GUI, 12, true, false, false, false, false, 2, 0, false, true);
/*  50 */     FloatBuffer vbuffer = this.vbo.lock();
/*     */ 
/*     */     
/*  53 */     vbuffer.put(-0.5F); vbuffer.put(-0.5F); vbuffer.put(0.0F);
/*  54 */     vbuffer.put(0.0F); vbuffer.put(0.0F);
/*  55 */     vbuffer.put(-0.5F); vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  56 */     vbuffer.put(0.0F); vbuffer.put(0.5F);
/*  57 */     vbuffer.put(0.5F); vbuffer.put(-0.5F); vbuffer.put(0.0F);
/*  58 */     vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  59 */     vbuffer.put(0.5F); vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  60 */     vbuffer.put(0.5F); vbuffer.put(0.5F);
/*     */ 
/*     */     
/*  63 */     vbuffer.put(-0.5F); vbuffer.put(-0.5F); vbuffer.put(0.0F);
/*  64 */     vbuffer.put(0.0F); vbuffer.put(0.5F);
/*  65 */     vbuffer.put(-0.5F); vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  66 */     vbuffer.put(0.0F); vbuffer.put(1.0F);
/*  67 */     vbuffer.put(0.5F); vbuffer.put(-0.5F); vbuffer.put(0.0F);
/*  68 */     vbuffer.put(1.0F); vbuffer.put(0.5F);
/*  69 */     vbuffer.put(0.5F); vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  70 */     vbuffer.put(1.0F); vbuffer.put(1.0F);
/*     */ 
/*     */     
/*  73 */     vbuffer.put(-0.5F); vbuffer.put(-0.5F); vbuffer.put(0.0F);
/*  74 */     vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  75 */     vbuffer.put(-0.5F); vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  76 */     vbuffer.put(0.5F); vbuffer.put(0.5F);
/*  77 */     vbuffer.put(0.5F); vbuffer.put(-0.5F); vbuffer.put(0.0F);
/*  78 */     vbuffer.put(1.0F); vbuffer.put(0.0F);
/*  79 */     vbuffer.put(0.5F); vbuffer.put(0.5F); vbuffer.put(0.0F);
/*  80 */     vbuffer.put(1.0F); vbuffer.put(0.5F);
/*     */     
/*  82 */     this.vbo.unlock();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setQl(int newQl) {
/*  91 */     this.ql = newQl;
/*     */ 
/*     */     
/*  94 */     this.fadeAlpha = 0.0F;
/*  95 */     this.stability = -1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 104 */     int qlSquared = (this.ql > 0) ? (this.ql * this.ql) : 1;
/* 105 */     this.stabilityDecrease = 500.0F / qlSquared / 24.0F;
/* 106 */     int qlInvSquared = (this.ql < 100) ? ((100 - this.ql) * (100 - this.ql)) : 1;
/* 107 */     this.stabilityIncrease = 500.0F / qlInvSquared / 24.0F;
/*     */     
/* 109 */     hud.mainMenu.setAvailable(this, isAvailable());
/* 110 */     hud.hudSettings.setAvailable(this, isAvailable());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 116 */     this.isMoving = (this.world.getPlayer().getSpeed() > 0.0F && !this.world.getServerConnection().canFly());
/*     */ 
/*     */     
/* 119 */     if (this.isMoving) {
/*     */       
/* 121 */       this.stability -= this.stabilityDecrease;
/* 122 */       if (this.stability < -1.0F) {
/* 123 */         this.stability = -1.0F;
/*     */       }
/*     */     } else {
/*     */       
/* 127 */       this.stability += this.stabilityIncrease;
/* 128 */       if (this.stability > 1.0F) {
/* 129 */         this.stability = 1.0F;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     if (this.stability > 0.0F) {
/*     */       
/* 135 */       this.fadeAlpha += 0.04F;
/* 136 */       if (this.fadeAlpha > 1.0F) {
/* 137 */         this.fadeAlpha = 1.0F;
/*     */       }
/*     */     } else {
/*     */       
/* 141 */       this.fadeAlpha -= 0.04F;
/* 142 */       if (this.fadeAlpha < 0.0F) {
/* 143 */         this.fadeAlpha = 0.0F;
/*     */       }
/*     */     } 
/*     */     
/* 147 */     this.actualAngle = -this.world.getPlayerRotX();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 153 */     ResourceTexture resourceTexture = ResourceTextureLoader.getResidentTexture(this.smallSize ? "img.texture.gui.compass.small" : "img.texture.gui.compass", TextureLoader.Filter.LINEAR, false, false);
/*     */ 
/*     */     
/* 156 */     Primitive p = queue.reservePrimitive();
/*     */     
/* 158 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 159 */     p.setColor(null);
/* 160 */     p.program = null;
/* 161 */     p.vertex = this.vbo;
/* 162 */     p.index = null;
/* 163 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 164 */     p.num = 2;
/* 165 */     p.lightManager = null;
/* 166 */     p.texture[0] = (Texture)resourceTexture;
/* 167 */     p.texture[1] = null;
/* 168 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 169 */     p.texturematrix = null;
/* 170 */     p.offset = 0;
/* 171 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 173 */     this.modelMatrix.fromTranslationAndNonUniformScale((this.x + this.width / 2), (this.y + this.height / 2), 0.0F, this.width, this.height, 0.0F);
/* 174 */     queue.queue(p, this.modelMatrix);
/*     */ 
/*     */     
/* 177 */     p = queue.reservePrimitive();
/*     */     
/* 179 */     p.copyStateFrom(Renderer.stateAlphaBlend);
/* 180 */     p.setColor(null);
/* 181 */     p.program = null;
/* 182 */     p.vertex = this.vbo;
/* 183 */     p.index = null;
/* 184 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 185 */     p.num = 2;
/* 186 */     p.lightManager = null;
/* 187 */     p.texture[0] = (Texture)resourceTexture;
/* 188 */     p.texture[1] = null;
/* 189 */     p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 190 */     p.texturematrix = null;
/* 191 */     p.offset = 4;
/* 192 */     p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */     
/* 194 */     this.modelMatrix.fromTranslationRotationAndNonUniformScale((this.x + this.width / 2), (this.y + this.height / 2), 0.0F, 0.0F, 0.0F, (float)Math.toRadians(this.actualAngle), this.width, this.height, 0.0F);
/* 195 */     queue.queue(p, this.modelMatrix);
/*     */ 
/*     */     
/* 198 */     if (this.fadeAlpha < 1.0F) {
/*     */       
/* 200 */       p = queue.reservePrimitive();
/*     */       
/* 202 */       p.copyStateFrom(Renderer.stateAlphaBlend);
/* 203 */       p.setColor(1.0F, 1.0F, 1.0F, 1.0F - this.fadeAlpha);
/*     */       
/* 205 */       p.program = null;
/* 206 */       p.vertex = this.vbo;
/* 207 */       p.index = null;
/* 208 */       p.type = Primitive.Type.TRIANGLESTRIP;
/* 209 */       p.num = 2;
/* 210 */       p.lightManager = null;
/* 211 */       p.texture[0] = (Texture)resourceTexture;
/* 212 */       p.texture[1] = null;
/* 213 */       p.texenv[0] = Primitive.TexEnv.MODULATE;
/* 214 */       p.texturematrix = null;
/* 215 */       p.offset = 8;
/* 216 */       p.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*     */       
/* 218 */       this.modelMatrix.fromTranslationAndNonUniformScale((this.x + this.width / 2), (this.y + this.height / 2), 0.0F, this.width, this.height, 0.0F);
/* 219 */       queue.queue(p, this.modelMatrix);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/* 226 */     this.dragger.leftPressed(xMouse, yMouse, clickCount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void mouseDragged(int xMouse, int yMouse) {
/* 232 */     this.dragger.mouseDragged(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void leftReleased(int xMouse, int yMouse) {
/* 238 */     this.dragger.leftReleased(xMouse, yMouse);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 244 */     WurmPopup popup = new WurmPopup("compassMenu", "Options", xMouse, yMouse);
/*     */     
/* 246 */     popup.addSeparator();
/*     */     
/* 248 */     this.dragger.addContextMenuEntry(popup);
/*     */     
/* 250 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Hide compass", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 255 */             hud.toggleCompassVisible();
/*     */           }
/*     */         });
/*     */     
/* 259 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle size", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 264 */             CompassComponent.this.toggleSize();
/*     */           }
/*     */         });
/*     */     
/* 268 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 277 */     if (this.fadeAlpha == 0.0F) {
/*     */       
/* 279 */       pickData.addText("The compass is too unstable to read.");
/*     */       
/* 281 */       if (!this.isMoving) {
/*     */ 
/*     */         
/* 284 */         float ticks = -this.stability / this.stabilityIncrease;
/* 285 */         float secs = ticks / 24.0F;
/*     */         
/* 287 */         pickData.addText("It will settle in about " + (int)(secs + 1.0F) + " seconds.");
/*     */       }
/*     */       else {
/*     */         
/* 291 */         pickData.addText("Stop moving to let it settle.");
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 297 */     String[] headings = { "North", "Northwest", "West", "Southwest", "South", "Southeast", "East", "Northeast" };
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
/* 308 */     float prettyAngle = this.actualAngle % 360.0F;
/* 309 */     if (prettyAngle < 0.0F) {
/* 310 */       prettyAngle += 360.0F;
/*     */     }
/* 312 */     float slice = 360.0F / headings.length;
/*     */     
/* 314 */     float a = prettyAngle + slice / 2.0F;
/*     */     
/* 316 */     int idx = (int)(a / slice) % headings.length;
/* 317 */     if (idx < 0) {
/* 318 */       idx += headings.length;
/*     */     }
/* 320 */     String heading = headings[idx];
/*     */     
/* 322 */     pickData.addText("Compass reading: " + heading);
/* 323 */     pickData.addDevText("Angle: " + prettyAngle);
/*     */   }
/*     */ 
/*     */   
/*     */   void toggleSize() {
/* 328 */     this.smallSize = !this.smallSize;
/* 329 */     resize();
/*     */   }
/*     */ 
/*     */   
/*     */   private void resize() {
/* 334 */     if (this.smallSize) {
/*     */       
/* 336 */       setSize(64, 64);
/*     */     }
/*     */     else {
/*     */       
/* 340 */       setSize(128, 128);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowPosition createPositionHints() {
/* 347 */     int flags = 0;
/* 348 */     if (!hud.isComponentEnabled(this)) flags |= 0x1; 
/* 349 */     if (this.dragger.isDisabled()) flags |= 0x2; 
/* 350 */     if (this.smallSize) flags |= 0x4; 
/* 351 */     return new WindowPosition(this.x, this.y, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void restorePositionHints(WindowPosition pos) {
/* 357 */     boolean isHidden = ((pos.flags & 0x1) > 0);
/* 358 */     this.dragger.setDisabled(((pos.flags & 0x2) > 0));
/* 359 */     setPosition(pos.x, pos.y);
/* 360 */     this.smallSize = ((pos.flags & 0x4) > 0);
/*     */     
/* 362 */     resize();
/*     */     
/* 364 */     hud.toggleComponent(this, !isHidden);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isAvailable() {
/* 371 */     return (this.ql > 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\CompassComponent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */