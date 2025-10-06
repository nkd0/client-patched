/*     */ package com.mojang.joxsi;
/*     */ 
/*     */ import com.mojang.joxsi.loader.SI_Mesh;
/*     */ import com.mojang.joxsi.loader.SI_Model;
/*     */ import com.mojang.joxsi.loader.SI_Transform;
/*     */ import com.mojang.joxsi.loader.XSI_Action;
/*     */ import com.mojang.joxsi.loader.XSI_Mixer;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Model
/*     */ {
/*     */   private static final float DEG_TO_RAD = 0.017453292F;
/*     */   public Model[] models;
/*     */   public Mesh[] meshes;
/*     */   public Action[] actions;
/*     */   public String name;
/*     */   public String fullName;
/*     */   public SI_Transform transform;
/*     */   public SI_Transform basepose;
/*     */   public SI_Transform animated;
/*     */   public Envelope[] envelopes;
/*     */   public Model parent;
/*     */   public Scene scene;
/*     */   
/*     */   public Model(Scene scene, SI_Model si_model) {
/*  29 */     this(scene, null, si_model);
/*     */   }
/*     */   
/*     */   public Model(Scene scene, Model model_0_, SI_Model si_model) {
/*  33 */     this.parent = model_0_;
/*  34 */     this.scene = scene;
/*  35 */     this.name = si_model.template_info;
/*  36 */     this.fullName = si_model.template_info;
/*  37 */     if (this.name.lastIndexOf('.') >= 0)
/*  38 */       this.name = this.name.substring(this.name.lastIndexOf('.') + 1); 
/*  39 */     if (this.name.startsWith("MDL-"))
/*  40 */       this.name = this.name.substring("MDL-".length()); 
/*  41 */     List list = si_model.getAll("SI_Model");
/*  42 */     this.models = new Model[list.size()];
/*  43 */     for (int i = 0; i < list.size(); i++)
/*  44 */       this.models[i] = new Model(scene, this, list.get(i)); 
/*  45 */     List list_1_ = si_model.getAll("SI_Mesh");
/*  46 */     this.meshes = new Mesh[list_1_.size()];
/*  47 */     for (int j = 0; j < list_1_.size(); j++)
/*  48 */       this.meshes[j] = new Mesh(scene, list_1_.get(j)); 
/*  49 */     List list_2_ = si_model.getAll("SI_Transform");
/*  50 */     if (list_2_.size() > 0)
/*  51 */       this.transform = list_2_.get(0); 
/*  52 */     this.basepose = this.transform;
/*  53 */     for (int k = 0; k < list_2_.size(); k++) {
/*  54 */       SI_Transform si_transform = list_2_.get(k);
/*  55 */       if (si_transform.template_info.startsWith("SRT-")) {
/*  56 */         this.transform = si_transform;
/*  57 */       } else if (si_transform.template_info.startsWith("BASEPOSE-")) {
/*  58 */         this.basepose = si_transform;
/*     */       } 
/*  60 */     }  if (this.transform != null)
/*  61 */       this.animated = new SI_Transform(this.transform); 
/*  62 */     XSI_Mixer xsi_mixer = (XSI_Mixer)si_model.get("XSI_Mixer");
/*  63 */     if (xsi_mixer != null) {
/*  64 */       List list_3_ = xsi_mixer.getAll("XSI_Action");
/*  65 */       this.actions = new Action[list_3_.size()];
/*  66 */       for (int m = 0; m < list_3_.size(); m++) {
/*  67 */         XSI_Action xsi_action = list_3_.get(m);
/*  68 */         this.actions[m] = new Action(xsi_action, this);
/*     */       } 
/*     */     } else {
/*  71 */       this.actions = new Action[0];
/*     */     } 
/*     */   }
/*     */   public Model getModel(String string) {
/*  75 */     if (string.equals(this.name))
/*  76 */       return this; 
/*  77 */     for (int i = 0; i < this.models.length; i++) {
/*  78 */       Model model_4_ = this.models[i].getModel(string);
/*  79 */       if (model_4_ != null)
/*  80 */         return model_4_; 
/*     */     } 
/*  82 */     return null;
/*     */   }
/*     */   
/*     */   public Model getModelFullName(String string) {
/*  86 */     if (string.equals(this.fullName))
/*  87 */       return this; 
/*  88 */     for (int i = 0; i < this.models.length; i++) {
/*  89 */       Model model_5_ = this.models[i].getModelFullName(string);
/*  90 */       if (model_5_ != null)
/*  91 */         return model_5_; 
/*     */     } 
/*  93 */     return null;
/*     */   }
/*     */   
/*     */   public void addEnvelope(Envelope envelope) {
/*  97 */     if (this.envelopes == null) {
/*  98 */       this.envelopes = new Envelope[1];
/*  99 */       this.envelopes[0] = envelope;
/*     */     } else {
/* 101 */       Envelope[] envelopes = new Envelope[this.envelopes.length + 1];
/* 102 */       System.arraycopy(this.envelopes, 0, envelopes, 0, 
/* 103 */           this.envelopes.length);
/* 104 */       envelopes[envelopes.length - 1] = envelope;
/* 105 */       this.envelopes = envelopes;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void compile() {
/* 110 */     if (this.envelopes != null)
/* 111 */       for (int j = 0; j < this.meshes.length; j++) {
/* 112 */         this.meshes[j].setEnvelopes(this.envelopes);
/*     */       } 
/* 114 */     for (int i = 0; i < this.models.length; i++)
/* 115 */       this.models[i].compile(); 
/*     */   }
/*     */   
/*     */   public void resetAnimation() {
/* 119 */     this.animated.set(this.transform);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Model.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */