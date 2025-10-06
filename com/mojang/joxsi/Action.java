/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_FCurve;
/*    */ import com.mojang.joxsi.loader.XSI_Action;
/*    */ import java.util.List;
/*    */ import java.util.StringTokenizer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Action
/*    */ {
/*    */   private XSI_Action action;
/*    */   private Interpolator[] interpolators;
/*    */   
/*    */   public Action(XSI_Action xsi_action, Model model) {
/* 17 */     this.action = xsi_action;
/* 18 */     if (xsi_action.type == 0) {
/* 19 */       List list = xsi_action.getAll("SI_FCurve");
/* 20 */       this.interpolators = new Interpolator[list.size()];
/* 21 */       for (int i = 0; i < list.size(); i++) {
/* 22 */         SI_FCurve si_fcurve = list.get(i);
/* 23 */         StringTokenizer stringtokenizer = 
/* 24 */           new StringTokenizer(si_fcurve.fcurve, ".");
/* 25 */         String string = stringtokenizer.nextToken();
/* 26 */         String string_0_ = stringtokenizer.nextToken();
/* 27 */         String string_1_ = stringtokenizer.nextToken();
/* 28 */         String string_2_ = stringtokenizer.nextToken();
/* 29 */         Model model_3_ = model.getModel(string);
/* 30 */         this.interpolators[i] = 
/* 31 */           new Interpolator(string_2_, si_fcurve, model_3_, 
/* 32 */             xsi_action.template_info.endsWith("L"));
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void apply(float f) {
/* 38 */     for (int i = 0; i < this.interpolators.length; i++)
/* 39 */       this.interpolators[i].apply(f * 30.0F); 
/*    */   }
/*    */   
/*    */   public String getName() {
/* 43 */     return this.action.template_info;
/*    */   }
/*    */   
/*    */   public float getLength() {
/* 47 */     return this.action.end - this.action.start;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Action.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */