/*    */ package com.wurmonline.client.settings;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ColorDefinitions
/*    */ {
/*    */   public static float[] getColor(byte colorCode) {
/* 10 */     switch (colorCode) {
/*    */       
/*    */       case 0:
/* 13 */         return Options.colorWhite.value();
/*    */       case 1:
/* 15 */         return Options.colorBlack.value();
/*    */       case 2:
/* 17 */         return Options.colorNavyBlue.value();
/*    */       case 3:
/* 19 */         return Options.colorGreen.value();
/*    */       case 4:
/* 21 */         return Options.colorRed.value();
/*    */       case 5:
/* 23 */         return Options.colorMaroon.value();
/*    */       case 6:
/* 25 */         return Options.colorPurple.value();
/*    */       case 7:
/* 27 */         return Options.colorOrange.value();
/*    */       case 8:
/* 29 */         return Options.colorYellow.value();
/*    */       case 9:
/* 31 */         return Options.colorLime.value();
/*    */       case 10:
/* 33 */         return Options.colorTeal.value();
/*    */       case 11:
/* 35 */         return Options.colorCyan.value();
/*    */       case 12:
/* 37 */         return Options.colorRoyalBlue.value();
/*    */       case 13:
/* 39 */         return Options.colorFuchsia.value();
/*    */       case 14:
/* 41 */         return Options.colorGrey.value();
/*    */       case 15:
/* 43 */         return Options.colorSilver.value();
/*    */       case 100:
/* 45 */         return Options.colorSystem.value();
/*    */       case 101:
/* 47 */         return Options.colorError.value();
/*    */       
/*    */       case 16:
/* 50 */         return Options.colorEnchantName.value();
/*    */       
/*    */       case 17:
/* 53 */         return Options.colorEnchantDesc.value();
/*    */       
/*    */       case 18:
/* 56 */         return Options.colorEnchantPower.value();
/*    */       
/*    */       case 19:
/* 59 */         return Options.colorAcid.value();
/*    */       
/*    */       case 20:
/* 62 */         return Options.colorFire.value();
/*    */       
/*    */       case 21:
/* 65 */         return Options.colorFrost.value();
/*    */     } 
/* 67 */     return Options.colorBlack.value();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\settings\ColorDefinitions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */