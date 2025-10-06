/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ public class XSI_Shader
/*    */   extends Template
/*    */ {
/*    */   public String path;
/*    */   public int output;
/*    */   public int param_number;
/*    */   public int cnx_number;
/*    */   public Parameter[] parameters;
/*    */   public Connection[] connections;
/* 18 */   public Map parameterMap = new HashMap();
/* 19 */   public Map connectionMap = new HashMap(); public class Connection implements Serializable { public String name; public String point;
/*    */     public Connection(XSI_Shader this$0) {
/* 21 */       this.this$0 = this$0;
/*    */     }
/*    */     public String type; final XSI_Shader this$0; }
/*    */   public class Parameter implements Serializable { public String name; public String type; public Object value;
/*    */     final XSI_Shader this$0;
/*    */     
/*    */     public Parameter(XSI_Shader this$0) {
/* 28 */       this.this$0 = this$0;
/*    */     } }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 36 */     Iterator iterator = rawtemplate.values.iterator();
/* 37 */     this.path = iterator.next();
/* 38 */     this.output = ((Integer)iterator.next()).intValue();
/* 39 */     this.param_number = ((Integer)iterator.next()).intValue();
/* 40 */     this.cnx_number = ((Integer)iterator.next()).intValue();
/* 41 */     this.parameters = new Parameter[this.param_number]; int i;
/* 42 */     for (i = 0; i < this.param_number; i++) {
/* 43 */       this.parameters[i] = new Parameter(this);
/* 44 */       (this.parameters[i]).name = iterator.next();
/* 45 */       (this.parameters[i]).type = iterator.next();
/* 46 */       (this.parameters[i]).value = iterator.next();
/* 47 */       this.parameterMap.put((this.parameters[i]).name, this.parameters[i]);
/*    */     } 
/* 49 */     this.connections = new Connection[this.cnx_number];
/* 50 */     for (i = 0; i < this.cnx_number; i++) {
/* 51 */       this.connections[i] = new Connection(this);
/* 52 */       (this.connections[i]).name = iterator.next();
/* 53 */       (this.connections[i]).point = iterator.next();
/* 54 */       (this.connections[i]).type = iterator.next();
/* 55 */       this.connectionMap.put((this.connections[i]).name, this.connections[i]);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Connection getConnection(String string) {
/* 60 */     return (Connection)this.connectionMap.get(string);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_Shader.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */