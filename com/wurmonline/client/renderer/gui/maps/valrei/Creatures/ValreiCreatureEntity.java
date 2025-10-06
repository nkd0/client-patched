/*     */ package com.wurmonline.client.renderer.gui.maps.valrei.Creatures;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiEntity;
/*     */ import com.wurmonline.client.renderer.gui.maps.valrei.ValreiMapHexType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ValreiCreatureEntity
/*     */   extends ValreiEntity
/*     */ {
/*     */   private float bodyStr;
/*     */   private float bodySta;
/*     */   private float bodyCon;
/*     */   private float mindLog;
/*     */   private float mindSpe;
/*     */   private float soulStr;
/*     */   private float soulDep;
/*     */   private String collectibleName;
/*     */   private int numberOfollectibles;
/*     */   private int numberOfSourceTokens;
/*     */   private long timeToNextMove;
/*     */   private long days;
/*     */   private long hours;
/*     */   private String targethexTileName;
/*     */   
/*     */   public ValreiCreatureEntity(String name, int texturePosX, int texturePosY, ValreiMapHexType mapHex, float bodyStr, float bodySta, float bodyCon, float mindLog, float mindSpe, float soulStr, float soulDep, long timeToNextMove, String targethexTileName) {
/*  36 */     super(name, texturePosX, texturePosY, mapHex, "");
/*     */ 
/*     */ 
/*     */     
/*  40 */     this.bodyStr = bodyStr;
/*  41 */     this.bodySta = bodySta;
/*  42 */     this.bodyCon = bodyCon;
/*  43 */     this.mindLog = mindLog;
/*  44 */     this.mindSpe = mindSpe;
/*  45 */     this.soulStr = soulStr;
/*  46 */     this.soulDep = soulDep;
/*     */     
/*  48 */     this.timeToNextMove = timeToNextMove;
/*  49 */     this.targethexTileName = targethexTileName;
/*     */     
/*  51 */     this.collectibleName = "";
/*  52 */     this.numberOfollectibles = 0;
/*     */     
/*  54 */     this.numberOfSourceTokens = 0;
/*     */     
/*  56 */     calculateTimeRemaining();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addPickingText(PickData pickData) {
/*  62 */     super.addPickingText(pickData);
/*     */     
/*  64 */     pickData.addText("Body Strength: " + this.bodyStr);
/*  65 */     pickData.addText("Body Stamina: " + this.bodySta);
/*  66 */     pickData.addText("Body Control: " + this.bodyCon);
/*  67 */     pickData.addText("Mind Logic: " + this.mindLog);
/*  68 */     pickData.addText("Mind Speed: " + this.mindSpe);
/*  69 */     pickData.addText("Soul Strength: " + this.soulStr);
/*  70 */     pickData.addText("Soul Depth: " + this.soulDep);
/*  71 */     pickData.addText("Collectibles: " + this.collectibleName + " x" + this.numberOfollectibles);
/*  72 */     pickData.addText("Source tokens: x" + this.numberOfSourceTokens);
/*     */ 
/*     */     
/*  75 */     if (this.timeToNextMove > 0L) {
/*     */       
/*  77 */       String dayString = (this.days == 1L) ? " day " : " days ";
/*  78 */       String hourString = (this.hours == 1L) ? " hour " : " hours ";
/*     */       
/*  80 */       pickData.addText("Heading to " + this.targethexTileName + " in " + this.days + dayString + this.hours + hourString);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCollectible(String nameOfCollectible, int numberToAdd) {
/*  86 */     this.collectibleName = nameOfCollectible;
/*  87 */     this.numberOfollectibles = numberToAdd;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSourceToken(int numberToAdd) {
/*  92 */     this.numberOfSourceTokens = numberToAdd;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBodyStr(float bodyStr) {
/*  97 */     this.bodyStr = bodyStr;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBodySta(float bodySta) {
/* 102 */     this.bodySta = bodySta;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBodyCon(float bodyCon) {
/* 107 */     this.bodyCon = bodyCon;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMindLog(float mindLog) {
/* 112 */     this.mindLog = mindLog;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMindSpe(float mindSpe) {
/* 117 */     this.mindSpe = mindSpe;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSoulStr(float soulStr) {
/* 122 */     this.soulStr = soulStr;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSoulDep(float soulDep) {
/* 127 */     this.soulDep = soulDep;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTimeToNextMove(long timeToNextMove) {
/* 132 */     this.timeToNextMove = timeToNextMove;
/* 133 */     calculateTimeRemaining();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTargethexTileName(String targethexTileName) {
/* 138 */     this.targethexTileName = targethexTileName;
/*     */   }
/*     */ 
/*     */   
/*     */   private void calculateTimeRemaining() {
/* 143 */     long daysMiliseconds = 86400000L;
/* 144 */     long hoursMiliseconds = 3600000L;
/*     */ 
/*     */     
/* 147 */     if (this.timeToNextMove > 0L) {
/*     */       
/* 149 */       this.days = this.timeToNextMove / 86400000L;
/* 150 */       this.timeToNextMove -= this.days * 86400000L;
/* 151 */       this.hours = this.timeToNextMove / 3600000L;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\Creatures\ValreiCreatureEntity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */