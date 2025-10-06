/*    */ package com.wurmonline.client.renderer;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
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
/*    */ 
/*    */ 
/*    */ public final class OutlineColors
/*    */ {
/* 30 */   public static Color NEUTRAL = new Color(0.5F, 0.5F, 1.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 38 */   public static Color ALLY = new Color(0.5F, 1.0F, 0.5F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 45 */   public static Color FRIEND = new Color(0.5F, 0.75F, 1.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 53 */   public static Color HOSTILE = new Color(1.0F, 0.0F, 0.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 60 */   public static final Color GM = new Color(1.0F, 1.0F, 0.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 67 */   public static final Color DEV = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 74 */   public static final Color PLANET = new Color(0.0F, 0.0F, 0.0F, 0.0F);
/*    */ 
/*    */   
/*    */   public static final void refresh() {
/* 78 */     float[] value = Options.colorNeutralOutline.value();
/* 79 */     NEUTRAL.set(value[0], value[1], value[2], value[3]);
/* 80 */     value = Options.colorAllyOutline.value();
/* 81 */     ALLY.set(value[0], value[1], value[2], value[3]);
/* 82 */     value = Options.colorFriendOutline.value();
/* 83 */     FRIEND.set(value[0], value[1], value[2], value[3]);
/* 84 */     value = Options.colorHostileOutline.value();
/* 85 */     HOSTILE.set(value[0], value[1], value[2], value[3]);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\OutlineColors.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */