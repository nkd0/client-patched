/*    */ package com.wurmonline.client.renderer.gui.maps.valrei.Creatures;
/*    */ 
/*    */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiCreatureType;
/*    */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiMapHexType;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ValreiCreatureStandard
/*    */   extends ValreiCreatureEntity
/*    */ {
/*    */   public ValreiCreatureStandard(ValreiCreatureType type, ValreiMapHexType mapHex, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, long timeToNextMove, String targethexTileName) {
/* 12 */     super(type.getName(), type.getTextureXPos(), type.getTextureYPos(), mapHex, bodyStr, bodySta, bodyCon, mindLog, mindSpe, soulStr, soulDep, timeToNextMove, targethexTileName);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\Creatures\ValreiCreatureStandard.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */