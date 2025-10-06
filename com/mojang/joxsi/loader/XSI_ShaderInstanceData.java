/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class XSI_ShaderInstanceData
/*    */   extends Template
/*    */ {
/*    */   public String objectName;
/*    */   public int output;
/*    */   public int param_number;
/*    */   public Parameter[] parameters;
/*    */   
/*    */   public class Parameter
/*    */     implements Serializable
/*    */   {
/*    */     public String name;
/*    */     public String type;
/*    */     public Object value;
/*    */     final XSI_ShaderInstanceData this$0;
/*    */     
/*    */     public Parameter(XSI_ShaderInstanceData this$0) {
/* 46 */       this.this$0 = this$0;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 57 */   public Map parameterMap = new HashMap();
/*    */ 
/*    */   
/*    */   public void parse(RawTemplate block) {
/* 61 */     Iterator it = block.values.iterator();
/*    */     
/* 63 */     this.objectName = it.next();
/* 64 */     this.param_number = ((Integer)it.next()).intValue();
/*    */     
/* 66 */     this.parameters = new Parameter[this.param_number];
/* 67 */     for (int i = 0; i < this.param_number; i++) {
/*    */       
/* 69 */       this.parameters[i] = new Parameter(this);
/* 70 */       (this.parameters[i]).name = it.next();
/* 71 */       (this.parameters[i]).type = it.next();
/* 72 */       (this.parameters[i]).value = it.next();
/*    */       
/* 74 */       this.parameterMap.put((this.parameters[i]).name, this.parameters[i]);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_ShaderInstanceData.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */