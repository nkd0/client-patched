/*    */ package com.wurmonline.client.renderer.gui.maps.valrei;
/*    */ 
/*    */ public enum ValreiCreatureType
/*    */ {
/*  5 */   Error(0L, "Error", 0, 0),
/*    */   
/*  7 */   Fo(1L, "Fo", 2, 0),
/*  8 */   Magranon(2L, "Magranon", 3, 1),
/*  9 */   Vynora(3L, "Vynora", 2, 1),
/* 10 */   Libila(4L, "Libila", 5, 0),
/*    */ 
/*    */   
/* 13 */   Wurm(5L, "Wurm", 1, 1),
/* 14 */   Nogump(6L, "Nogump", 4, 0),
/* 15 */   Walnut(7L, "Walnut", 7, 1),
/* 16 */   Pharmakos(8L, "Pharmakos", 3, 0),
/* 17 */   Jackal(9L, "Jackal", 0, 1),
/* 18 */   TheDeathcrawler(10L, "The Deathcrawler", 6, 0),
/* 19 */   TheScavenger(11L, "The Scavenger", 7, 0),
/* 20 */   TheDirtmawGiant(12L, "The Dirtmaw Giant", 4, 0);
/*    */   
/*    */   private final long id;
/*    */   
/*    */   private final String name;
/*    */   private final int textureXPos;
/*    */   private final int textureYPos;
/*    */   
/*    */   ValreiCreatureType(long id, String name, int textureXPos, int textureYPos) {
/* 29 */     this.id = id;
/* 30 */     this.name = name;
/* 31 */     this.textureXPos = textureXPos;
/* 32 */     this.textureYPos = textureYPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getId() {
/* 37 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 42 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTextureXPos() {
/* 47 */     return this.textureXPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTextureYPos() {
/* 52 */     return this.textureYPos;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\ValreiCreatureType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */