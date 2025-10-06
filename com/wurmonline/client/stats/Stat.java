/*    */ package com.wurmonline.client.stats;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public abstract class Stat
/*    */ {
/*    */   private final String description;
/* 10 */   private final List<Stat> children = new ArrayList<>();
/*    */ 
/*    */   
/*    */   Stat(String aDescription) {
/* 14 */     this.description = aDescription;
/*    */   }
/*    */   
/*    */   public abstract String getCurrent();
/*    */   
/*    */   public abstract String getTotal();
/*    */   
/*    */   final void addChild(Stat stat) {
/* 22 */     this.children.add(stat);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final String getDescription() {
/* 30 */     return this.description;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final List<Stat> getChildren() {
/* 38 */     return this.children;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\stats\Stat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */