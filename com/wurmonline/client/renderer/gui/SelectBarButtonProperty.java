/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ 
/*    */ public class SelectBarButtonProperty
/*    */ {
/*    */   private final short id;
/*    */   private final String name;
/*    */   private final int x;
/*    */   private final int y;
/*    */   
/*    */   public SelectBarButtonProperty(short id, String name, int x, int y) {
/* 12 */     this.id = id;
/* 13 */     this.name = name;
/* 14 */     this.x = x;
/* 15 */     this.y = y;
/*    */   }
/*    */ 
/*    */   
/*    */   public short getId() {
/* 20 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 25 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getX() {
/* 30 */     return this.x;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getY() {
/* 35 */     return this.y;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\SelectBarButtonProperty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */