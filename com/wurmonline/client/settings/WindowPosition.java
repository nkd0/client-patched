/*    */ package com.wurmonline.client.settings;
/*    */ 
/*    */ import java.util.Scanner;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class WindowPosition
/*    */ {
/*    */   private static final int DEF_X = 0;
/*    */   private static final int DEF_Y = 0;
/*    */   private static final int DEF_WIDTH = -1;
/*    */   private static final int DEF_HEIGHT = -1;
/*    */   private static final int DEF_FLAGS = 0;
/*    */   private static final int MIN_WIDTH = 50;
/*    */   private static final int MIN_HEIGHT = 50;
/*    */   public final int x;
/*    */   public final int y;
/*    */   public final int width;
/*    */   public final int height;
/*    */   public final int flags;
/*    */   
/*    */   public static WindowPosition parseFromString(String serializedWindow) {
/* 24 */     Scanner parts = new Scanner(serializedWindow);
/* 25 */     if (!parts.hasNext()) {
/*    */       
/* 27 */       System.out.println("Cannot parse whitespace into a WindowPosition!");
/* 28 */       parts.close();
/* 29 */       return null;
/*    */     } 
/*    */     
/* 32 */     int x = parts.hasNextInt() ? parts.nextInt() : 0;
/* 33 */     int y = parts.hasNextInt() ? parts.nextInt() : 0;
/* 34 */     int w = parts.hasNextInt() ? parts.nextInt() : 0;
/* 35 */     int h = parts.hasNextInt() ? parts.nextInt() : 0;
/*    */     
/* 37 */     if (parts.hasNextBoolean()) parts.nextBoolean(); 
/* 38 */     int flags = parts.hasNextInt() ? parts.nextInt() : 0;
/*    */     
/* 40 */     parts.close();
/*    */ 
/*    */     
/* 43 */     if ((w != -1 && w < 50) || (h != -1 && h < 50))
/*    */     {
/* 45 */       return null;
/*    */     }
/*    */     
/* 48 */     return new WindowPosition(x, y, w, h, flags);
/*    */   }
/*    */ 
/*    */   
/*    */   public WindowPosition(int aFlags) {
/* 53 */     this(0, 0, -1, -1, aFlags);
/*    */   }
/*    */ 
/*    */   
/*    */   public WindowPosition(int aX, int aY) {
/* 58 */     this(aX, aY, -1, -1, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public WindowPosition(int aX, int aY, int aFlags) {
/* 63 */     this(aX, aY, -1, -1, aFlags);
/*    */   }
/*    */ 
/*    */   
/*    */   public WindowPosition(int aX, int aY, int aWidth, int aHeight) {
/* 68 */     this(aX, aY, aWidth, aHeight, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public WindowPosition(int aX, int aY, int aWidth, int aHeight, int aFlags) {
/* 73 */     this.x = aX;
/* 74 */     this.y = aY;
/* 75 */     this.width = aWidth;
/* 76 */     this.height = aHeight;
/* 77 */     this.flags = aFlags;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 88 */     return String.format("%d %d %d %d %d", new Object[] { Integer.valueOf(this.x), Integer.valueOf(this.y), 
/* 89 */           Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.flags) });
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\WindowPosition.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */