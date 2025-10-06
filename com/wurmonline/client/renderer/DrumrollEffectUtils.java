/*     */ package com.wurmonline.client.renderer;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.RenderState;
/*     */ import com.wurmonline.client.renderer.shaders.Program;
/*     */ import com.wurmonline.client.renderer.shaders.ProgramBindings;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import java.nio.FloatBuffer;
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
/*     */ public final class DrumrollEffectUtils
/*     */ {
/*     */   private static final int DRUMROLL_EFFECT_DURATION_MS = 1000;
/*  28 */   private int drumrollPerformingState = -1;
/*     */   
/*     */   private long drumrollLastTick;
/*  31 */   private static final DrumrollEffectUtils instance = new DrumrollEffectUtils();
/*     */   
/*     */   private static Program programDrumroll;
/*     */   private static ProgramBindings programBindings;
/*  35 */   private FloatBuffer drumrollData = BufferUtil.newFloatBuffer(4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private DrumrollEffectUtils() {
/*  42 */     programDrumroll = Program.load("program.drumroll");
/*     */     
/*  44 */     if (programDrumroll == null) {
/*     */       return;
/*     */     }
/*  47 */     this.drumrollData.put(0.0F); this.drumrollData.put(0.0F); this.drumrollData.put(0.0F); this.drumrollData.put(0.0F); this.drumrollData.flip();
/*  48 */     programBindings = new ProgramBindings();
/*  49 */     programBindings.bindUniformFloat(programDrumroll.getUniformByName("drumrollData"), this.drumrollData);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static DrumrollEffectUtils getInstance() {
/*  58 */     return instance;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderDrumrollEffect(Queue queue, World world, int width, int height) {
/*  69 */     if (world.isDrumrollEffectRequested() || this.drumrollPerformingState >= 0) {
/*     */       
/*  71 */       if (world.isDrumrollEffectRequested()) {
/*     */         
/*  73 */         world.setDrumrollEffectRequested(false);
/*  74 */         this.drumrollLastTick = System.currentTimeMillis();
/*  75 */         this.drumrollPerformingState = 0;
/*     */       } 
/*     */       
/*  78 */       this.drumrollPerformingState = (int)(this.drumrollPerformingState + System.currentTimeMillis() - this.drumrollLastTick);
/*  79 */       this.drumrollLastTick = System.currentTimeMillis();
/*     */       
/*  81 */       if (this.drumrollPerformingState >= 1000) {
/*     */         
/*  83 */         this.drumrollPerformingState = -1;
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/*  88 */       renderIt(queue, width, height, this.drumrollPerformingState / 1000.0F);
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
/*     */   private void renderIt(Queue queue, int width, int height, float fraction) {
/* 100 */     if (Options.useGLSL.disabled()) {
/*     */       return;
/*     */     }
/* 103 */     this.drumrollData.clear();
/* 104 */     this.drumrollData.put(width);
/* 105 */     this.drumrollData.put(height);
/* 106 */     this.drumrollData.put(fraction * 3.1415927F);
/* 107 */     this.drumrollData.put(0.0F);
/* 108 */     this.drumrollData.flip();
/*     */     
/* 110 */     Primitive p = queue.reservePrimitive();
/* 111 */     p.copyStateFrom(RenderState.RENDERSTATE_ALPHABLEND);
/* 112 */     p.num = 2;
/* 113 */     p.index = null;
/* 114 */     p.type = Primitive.Type.TRIANGLESTRIP;
/* 115 */     p.vertex = Primitive.staticVertexSquare2D;
/* 116 */     p.program = programDrumroll;
/* 117 */     p.bindings = programBindings;
/* 118 */     p.depthtest = Primitive.TestFunc.ALWAYS;
/* 119 */     p.depthwrite = false;
/* 120 */     queue.queue(p, null);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\DrumrollEffectUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */