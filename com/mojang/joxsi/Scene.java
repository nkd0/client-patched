/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.DotXSILoader;
/*    */ import com.mojang.joxsi.loader.ParseException;
/*    */ import com.mojang.joxsi.loader.RootTemplate;
/*    */ import com.mojang.joxsi.loader.SI_Envelope;
/*    */ import com.mojang.joxsi.loader.SI_EnvelopeList;
/*    */ import com.mojang.joxsi.loader.SI_Material;
/*    */ import com.mojang.joxsi.loader.SI_MaterialLibrary;
/*    */ import com.mojang.joxsi.loader.SI_Model;
/*    */ import com.mojang.joxsi.loader.XSI_Image;
/*    */ import com.mojang.joxsi.loader.XSI_ImageLibrary;
/*    */ import com.mojang.joxsi.loader.XSI_Material;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Scene
/*    */ {
/*    */   public Model[] models;
/*    */   public RootTemplate root;
/*    */   public Envelope[] envelopes;
/* 29 */   public Map materials = new HashMap();
/* 30 */   public Map images = new HashMap();
/*    */ 
/*    */   
/*    */   public static Scene load(InputStream inputstream) throws IOException, ParseException {
/* 34 */     return new Scene(DotXSILoader.load(inputstream));
/*    */   }
/*    */   
/*    */   public Scene(RootTemplate roottemplate) {
/* 38 */     this.root = roottemplate;
/* 39 */     List list = roottemplate.getAll("SI_Model");
/* 40 */     this.models = new Model[list.size()];
/* 41 */     for (int i = 0; i < list.size(); i++)
/* 42 */       this.models[i] = new Model(this, list.get(i)); 
/* 43 */     SI_EnvelopeList si_envelopelist = 
/* 44 */       (SI_EnvelopeList)roottemplate.get("SI_EnvelopeList");
/* 45 */     if (si_envelopelist != null) {
/* 46 */       this.envelopes = new Envelope[si_envelopelist.envelopes.length];
/* 47 */       for (int k = 0; k < si_envelopelist.envelopes.length; k++) {
/* 48 */         SI_Envelope si_envelope = si_envelopelist.envelopes[k];
/* 49 */         Model model = getModelFullName(si_envelope.envelope);
/* 50 */         Model model_0_ = getModelFullName(si_envelope.deformer);
/* 51 */         this.envelopes[k] = 
/* 52 */           new Envelope(si_envelope.vertexWeights, model, model_0_);
/* 53 */         model.addEnvelope(this.envelopes[k]);
/*    */       } 
/*    */     } 
/* 56 */     XSI_ImageLibrary xsi_imagelibrary = 
/* 57 */       (XSI_ImageLibrary)roottemplate.get("XSI_ImageLibrary");
/* 58 */     if (xsi_imagelibrary != null) {
/* 59 */       Iterator iterator = 
/* 60 */         xsi_imagelibrary.getAll("XSI_Image").iterator();
/* 61 */       while (iterator.hasNext()) {
/* 62 */         XSI_Image xsi_image = iterator.next();
/* 63 */         this.images.put(xsi_image.template_info.trim(), xsi_image);
/*    */       } 
/*    */     } 
/* 66 */     SI_MaterialLibrary si_materiallibrary = 
/* 67 */       (SI_MaterialLibrary)roottemplate.get("SI_MaterialLibrary");
/* 68 */     if (si_materiallibrary != null) {
/* 69 */       Iterator iterator = 
/* 70 */         si_materiallibrary.getAll("SI_Material").iterator();
/* 71 */       while (iterator.hasNext()) {
/* 72 */         SI_Material si_material = iterator.next();
/* 73 */         this.materials.put(si_material.template_info, 
/* 74 */             new Material(si_material));
/*    */       } 
/* 76 */       iterator = si_materiallibrary.getAll("XSI_Material").iterator();
/* 77 */       while (iterator.hasNext()) {
/* 78 */         XSI_Material xsi_material = (XSI_Material)iterator.next();
/* 79 */         this.materials.put(xsi_material.template_info, 
/* 80 */             new Material(xsi_material, this.images));
/*    */       } 
/*    */     } 
/* 83 */     for (int j = 0; j < this.models.length; j++)
/* 84 */       this.models[j].compile(); 
/*    */   }
/*    */   
/*    */   public Model getModelFullName(String string) {
/* 88 */     for (int i = 0; i < this.models.length; i++) {
/* 89 */       Model model = this.models[i].getModelFullName(string);
/* 90 */       if (model != null)
/* 91 */         return model; 
/*    */     } 
/* 93 */     return null;
/*    */   }
/*    */   
/*    */   public Material getMaterial(String string) {
/* 97 */     return (Material)this.materials.get(string);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Scene.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */