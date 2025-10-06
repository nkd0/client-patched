/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.Iterator;
/*    */ 
/*    */ public class XSI_CustomPSet extends Template {
/*    */   public String propagation;
/*    */   public int field_count;
/*    */   public Field[] fields;
/*    */   
/*    */   public class Field implements Serializable { public String name;
/*    */     
/*    */     public Field(XSI_CustomPSet this$0) {
/* 14 */       this.this$0 = this$0;
/*    */     }
/*    */     
/*    */     public String type;
/*    */     public String value;
/*    */     final XSI_CustomPSet this$0; }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 22 */     Iterator iterator = rawtemplate.values.iterator();
/* 23 */     this.propagation = iterator.next();
/* 24 */     this.field_count = ((Integer)iterator.next()).intValue();
/* 25 */     this.fields = new Field[this.field_count];
/* 26 */     for (int i = 0; i < this.field_count; i++) {
/* 27 */       this.fields[i] = new Field(this);
/* 28 */       (this.fields[i]).name = iterator.next();
/* 29 */       (this.fields[i]).type = iterator.next();
/* 30 */       (this.fields[i]).value = iterator.next().toString();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_CustomPSet.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */