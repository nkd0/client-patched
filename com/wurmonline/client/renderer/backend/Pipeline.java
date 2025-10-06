/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.debug.Debugs;
/*     */ import com.wurmonline.client.debug.TimeDebug;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.util.BufferUtil;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL20;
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
/*     */ public class Pipeline
/*     */ {
/*     */   private Target target;
/*     */   private List<Queue> queue;
/*  44 */   private Queue[] mergedQueue = new Queue[100];
/*     */ 
/*     */   
/*     */   private int viewportX;
/*     */ 
/*     */   
/*     */   private int viewportY;
/*     */ 
/*     */   
/*     */   private int viewportWidth;
/*     */ 
/*     */   
/*     */   private int viewportHeight;
/*     */ 
/*     */   
/*     */   private boolean doClearColor;
/*     */   
/*     */   private boolean doClearDepth;
/*     */   
/*     */   private Color colorClear;
/*     */   
/*     */   private float depthClear;
/*     */   
/*     */   private boolean useModernGL;
/*     */   
/*     */   private boolean isDeferredShading;
/*     */   
/*     */   private boolean isReflection;
/*     */   
/*     */   public TimeDebug timeDebugMergeAndSort;
/*     */   
/*     */   public TimeDebug timeDebugFlush;
/*     */ 
/*     */   
/*     */   public Pipeline(Target target) {
/*  79 */     this.target = target;
/*  80 */     this.queue = new ArrayList<>();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsDeferred(boolean deferred) {
/*  85 */     this.isDeferredShading = deferred;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUseModern(boolean doUse) {
/*  90 */     this.useModernGL = doUse;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsReflection(boolean isReflection) {
/*  95 */     this.isReflection = isReflection;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearQueues() {
/* 103 */     this.queue.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addQueue(int order, Queue q) {
/* 113 */     q.setDeferred(this.isDeferredShading);
/* 114 */     q.setModern(this.useModernGL);
/* 115 */     q.setIsReflection(this.isReflection);
/* 116 */     q.order = (order < 0) ? 0 : ((order >= 100) ? 99 : order);
/* 117 */     this.queue.add(q);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void removeQueue(Queue q) {
/* 126 */     this.queue.remove(q);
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
/*     */   public void clear(boolean color, boolean depth, Color colorValue, float depthValue) {
/* 140 */     this.doClearColor = color;
/* 141 */     this.doClearDepth = depth;
/* 142 */     this.colorClear = colorValue;
/* 143 */     this.depthClear = depthValue;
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
/*     */   public void setViewport(int x, int y, int width, int height) {
/* 155 */     this.viewportX = x;
/* 156 */     this.viewportY = y;
/* 157 */     this.viewportWidth = width;
/* 158 */     this.viewportHeight = height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void sortAndMerge() {
/* 169 */     for (Queue q : this.queue) {
/*     */ 
/*     */       
/* 172 */       if (this.mergedQueue[q.order] != null) {
/* 173 */         this.mergedQueue[q.order].merge(q);
/*     */       } else {
/* 175 */         this.mergedQueue[q.order] = q;
/* 176 */       }  this.mergedQueue[q.order].sort();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void doInstancing() {
/* 182 */     for (Queue q : this.queue) {
/*     */       
/* 184 */       if (q.isModern()) {
/* 185 */         this.mergedQueue[q.order].doInstancing();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void renderPrimitives() {
/* 194 */     if (this.useModernGL) {
/*     */       
/* 196 */       for (int i = 0; i < 100; i++) {
/*     */         
/* 198 */         if (this.mergedQueue[i] != null)
/*     */         {
/* 200 */           this.mergedQueue[i].renderModern();
/* 201 */           this.mergedQueue[i] = null;
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 207 */       for (int i = 0; i < 100; i++) {
/*     */         
/* 209 */         if (this.mergedQueue[i] != null) {
/*     */           
/* 211 */           this.mergedQueue[i].render();
/* 212 */           this.mergedQueue[i] = null;
/*     */         } 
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
/*     */   public boolean flush() {
/* 226 */     if (!this.target.activate()) {
/* 227 */       return false;
/*     */     }
/* 229 */     this.target.applyViewport(this.viewportX, this.viewportY, this.viewportWidth, this.viewportHeight);
/* 230 */     this.target.clearTarget(this.doClearColor, this.doClearDepth, this.colorClear, this.depthClear);
/*     */     
/* 232 */     Debugs.beginDebugTimer(this.timeDebugMergeAndSort);
/* 233 */     sortAndMerge();
/* 234 */     Debugs.endDebugTimer(this.timeDebugMergeAndSort);
/*     */     
/* 236 */     Debugs.beginDebugTimer(Debugs.RENDER_WORLD_INSTANCING);
/* 237 */     if (GLHelper.useInstancing())
/* 238 */       doInstancing(); 
/* 239 */     Debugs.endDebugTimer(Debugs.RENDER_WORLD_INSTANCING);
/*     */     
/* 241 */     Debugs.beginDebugTimer(this.timeDebugFlush);
/* 242 */     renderPrimitives();
/* 243 */     Debugs.endDebugTimer(this.timeDebugFlush);
/*     */     
/* 245 */     this.target.deactivate();
/*     */     
/* 247 */     this.doClearColor = false;
/* 248 */     this.doClearDepth = false;
/*     */     
/* 250 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTarget(Target target) {
/* 259 */     this.target = target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Target getTarget() {
/* 268 */     return this.target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void initializeState() {
/* 276 */     GL11.glEnable(3553);
/* 277 */     GL11.glEnable(2884);
/* 278 */     GL11.glEnable(2929);
/*     */     
/* 280 */     GL11.glDisable(3042);
/*     */     
/* 282 */     GL11.glDepthFunc(515);
/* 283 */     GL11.glDepthMask(true);
/*     */     
/* 285 */     if (GLHelper.useDeferredShading()) {
/*     */       
/* 287 */       GL20.glDisableVertexAttribArray(3);
/* 288 */       ByteBuffer bb = BufferUtil.newByteBuffer(4);
/* 289 */       bb.put((byte)-1);
/* 290 */       bb.put((byte)-1);
/* 291 */       bb.put((byte)-1);
/*     */       
/* 293 */       bb.put((byte)-1);
/* 294 */       GL20.glVertexAttrib4f(3, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */     
/* 297 */     Options.applyFogCoordinateSourceOption();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Pipeline.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */