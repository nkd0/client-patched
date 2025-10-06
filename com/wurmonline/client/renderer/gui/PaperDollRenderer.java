/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.job.Job;
/*     */ import com.wurmonline.client.job.JobCompletionCallback;
/*     */ import com.wurmonline.client.job.JobManager;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.PlayerBodyRenderable;
/*     */ import com.wurmonline.client.renderer.backend.Offscreen;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.light.MasterLightManager;
/*     */ import com.wurmonline.client.renderer.light.PaperDollLightManager;
/*     */ import com.wurmonline.client.renderer.shaders.StateUniformManager;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.nio.FloatBuffer;
/*     */ 
/*     */ public class PaperDollRenderer
/*     */   implements Job, JobCompletionCallback {
/*     */   private final HeadsUpDisplay hud;
/*     */   private Pipeline pipeline;
/*     */   private Queue queue;
/*     */   private Offscreen offscreen;
/*     */   private int wantedWidth;
/*     */   private int wantedHeight;
/*     */   private boolean shouldRender;
/*     */   private PlayerBodyRenderable body;
/*     */   private float bodyRotation;
/*     */   private boolean onlyHead;
/*     */   private MasterLightManager lightManager;
/*  35 */   private float wantedFOV = 0.0F;
/*     */   
/*     */   private volatile int jobToken;
/*     */   
/*     */   private volatile boolean jobDone;
/*     */   
/*     */   public PaperDollRenderer(HeadsUpDisplay hud) {
/*  42 */     this.hud = hud;
/*  43 */     this.shouldRender = false;
/*  44 */     this.jobToken = -1;
/*  45 */     this.jobDone = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void initialize() {
/*  50 */     this.offscreen = new Offscreen();
/*  51 */     this.lightManager = (MasterLightManager)new PaperDollLightManager();
/*  52 */     this.pipeline = new Pipeline((Target)this.offscreen);
/*  53 */     if (GLHelper.useDeferredShading())
/*     */     {
/*  55 */       this.pipeline.setUseModern(true);
/*     */     }
/*  57 */     this.queue = new Queue(64, true);
/*     */     
/*  59 */     this.pipeline.addQueue(31, this.queue);
/*     */   }
/*     */ 
/*     */   
/*     */   public void requestRender(PlayerBodyRenderable playerBody, float rotation, int width, int height, boolean headOnly) {
/*  64 */     requestRender(playerBody, rotation, width, height, headOnly, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void requestRender(PlayerBodyRenderable playerBody, float rotation, int width, int height, boolean headOnly, float fov) {
/*  69 */     this.shouldRender = true;
/*  70 */     this.body = playerBody;
/*  71 */     this.bodyRotation = (float)Math.toRadians(rotation);
/*  72 */     this.wantedWidth = width;
/*  73 */     this.wantedHeight = height;
/*  74 */     this.onlyHead = headOnly;
/*  75 */     this.wantedFOV = fov;
/*     */   }
/*     */ 
/*     */   
/*     */   public void beginRender() {
/*  80 */     if (!this.shouldRender) {
/*     */       return;
/*     */     }
/*  83 */     this.jobDone = false;
/*  84 */     this.jobToken = JobManager.getInstance().nextToken();
/*  85 */     JobManager.getInstance().schedule(this.jobToken, this, null, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void endRender() {
/*  90 */     if (this.jobToken != -1) {
/*     */       
/*  92 */       while (!this.jobDone) {
/*  93 */         JobManager.getInstance().yield();
/*     */       }
/*  95 */       this.jobToken = -1;
/*     */       
/*  97 */       if (this.offscreen.getWidth() != this.wantedWidth || this.offscreen.getHeight() != this.wantedHeight) {
/*  98 */         this.offscreen.init(this.wantedWidth, this.wantedHeight, true, false, false, true, false);
/*     */       }
/* 100 */       if (GLHelper.useDeferredShading()) {
/*     */         
/* 102 */         FloatBuffer fb = StateUniformManager.get().getSunData();
/* 103 */         fb.rewind();
/* 104 */         this.lightManager.addSunLight(fb);
/* 105 */         StateUniformManager.get().bumpSunState();
/*     */       } 
/* 107 */       this.pipeline.flush();
/* 108 */       this.queue.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void execute(Object arg) {
/* 115 */     if (!this.shouldRender) {
/*     */       return;
/*     */     }
/* 118 */     doRender();
/*     */   }
/*     */ 
/*     */   
/*     */   private void doRender() {
/* 123 */     this.shouldRender = false;
/*     */     
/* 125 */     this.pipeline.setViewport(0, 0, this.wantedWidth, this.wantedHeight);
/* 126 */     this.pipeline.clear(true, true, Color.ZERO, 1.0F);
/*     */ 
/*     */     
/* 129 */     float aspect = this.offscreen.getWidth() / this.offscreen.getHeight();
/* 130 */     float fov = (this.wantedFOV == 0.0F) ? (this.onlyHead ? 50 : 32) : this.wantedFOV;
/* 131 */     double maxSize = Math.max(this.wantedHeight, this.wantedWidth) / Math.min(this.wantedHeight, this.wantedWidth);
/* 132 */     double vFovRad = 2.0D * Math.atan(Math.tan(Math.toRadians(fov) / 2.0D) * maxSize);
/* 133 */     fov = (float)Math.ceil(Math.toDegrees(vFovRad));
/*     */     
/* 135 */     this.queue.getProjectionMatrix().perspectiveProjection(aspect, fov, 0.01F, 100.0F);
/* 136 */     this.queue.setViewMatrix(Matrix.identityMatrix);
/* 137 */     this.queue.setPrimaryLightManager(this.lightManager);
/*     */     
/* 139 */     this.body.renderPaperDoll(this.queue, this.onlyHead, this.bodyRotation, 0.0F, 0.0F, 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture getTexture() {
/* 144 */     Texture texture = (this.offscreen != null) ? this.offscreen.getTexture() : null;
/* 145 */     return (texture != null) ? texture : BuiltinTexture.getWhite();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onJobComplete(int token) {
/* 151 */     if (token == this.jobToken) {
/* 152 */       this.jobDone = true;
/*     */     } else {
/* 154 */       throw GameCrashedException.forFailure("Unknown job in paper doll callback");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\PaperDollRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */