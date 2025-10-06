/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ public class XSI_Material
/*    */   extends Template implements Material {
/*    */   public int cnx_number;
/*    */   public Connection[] connections;
/*    */   
/*    */   public class Connection implements Serializable {
/*    */     public Connection(XSI_Material this$0) {
/* 13 */       this.this$0 = this$0;
/*    */     }
/*    */     public String name;
/*    */     public String source;
/*    */     final XSI_Material this$0; }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 20 */     Iterator iterator = rawtemplate.values.iterator();
/* 21 */     this.cnx_number = ((Integer)iterator.next()).intValue();
/* 22 */     this.connections = new Connection[this.cnx_number];
/* 23 */     for (int i = 0; i < this.cnx_number; i++) {
/* 24 */       this.connections[i] = new Connection(this);
/* 25 */       (this.connections[i]).name = (String)iterator.next();
/* 26 */       (this.connections[i]).source = (String)iterator.next();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_Material.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */