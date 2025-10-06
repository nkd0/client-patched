/*    */ package com.wurmonline.client.renderer.gui.maps.valrei;
/*    */ 
/*    */ public enum ValreiMapHexType
/*    */ {
/*  5 */   Error("Error", 0, 0, 0),
/*    */   
/*  7 */   Faltersteps("Faltersteps", 1, 433, 54),
/*  8 */   ShadedDepthsUttacha("Shaded Depths of Uttacha", 2, 393, 81),
/*  9 */   TheDrown("The Drown", 3, 433, 108),
/* 10 */   NogumpTheDirty("Nogump The Dirty", 4, 473, 81),
/* 11 */   AltarsOfContemplation("Altars Of Contemplation", 5, 353, 108),
/* 12 */   Brokeneyes("Brokeneyes", 6, 393, 135),
/* 13 */   Firejaw("Firejaw", 7, 433, 162),
/* 14 */   TheShift("The Shift", 8, 473, 135),
/* 15 */   ValreisWorriedBrow("Valreis Worried Brow", 9, 513, 108),
/* 16 */   PlainsOfHiddenThoughts("Plains Of Hidden Thoughts", 10, 313, 135),
/* 17 */   WindsweptHeights("Windswept Heights", 11, 353, 162),
/* 18 */   ScaryOldTrees("Scary Old Trees", 12, 393, 189),
/* 19 */   ReallyBadLands("Really Bad Lands", 13, 433, 216),
/* 20 */   BeastwatchRange("Beastwatch Range", 14, 473, 189),
/* 21 */   TheNobody("The Nobody", 15, 513, 162),
/* 22 */   WhosThereForest("Who's There Forest", 16, 553, 135),
/* 23 */   DiamondMines("Diamond Mines", 17, 313, 189),
/* 24 */   JeopardyHunt("Jeopardy Hunt", 18, 353, 216),
/* 25 */   DyingPlateau("Dying Plateau", 19, 393, 243),
/* 26 */   SkyrisenRange("Skyrisen Range", 20, 433, 270),
/* 27 */   BrittlerockMountains("Brittlerock Mountains", 21, 473, 243),
/* 28 */   LoftDespair("Loft Despair", 22, 513, 216),
/* 29 */   TheDarkSongsForest("The Dark Songs Forest", 23, 553, 189),
/* 30 */   JackalsSanctuary("Jackal's Sanctuary", 24, 273, 216),
/* 31 */   CastleGlittercrown("Castle Glittercrown", 25, 313, 243),
/* 32 */   Spiritgathers("Spiritgathers", 26, 353, 270),
/* 33 */   WeirdpeaksFall("Weirdpeaks Fall", 27, 393, 297),
/* 34 */   SpringValleys("Spring Valleys", 28, 433, 324),
/* 35 */   EaglespiritGlacier("Eaglespirit Glacier", 29, 473, 297),
/* 36 */   WintertreeHills("Wintertree Hills", 30, 513, 270),
/* 37 */   BloodsuckerMarch("Bloodsucker March", 31, 553, 243),
/* 38 */   DenOfTheDeathcrawler("Den Of The Deathcrawler", 32, 593, 216),
/* 39 */   Saltwalk("Saltwalk", 33, 273, 270),
/* 40 */   MountCreation("Mount Creation", 34, 313, 297),
/* 41 */   GoldenJungle("Golden Jungle", 35, 353, 324),
/* 42 */   MountAssami("Mount Assami", 36, 393, 351),
/* 43 */   HumidHills("Humid Hills", 37, 433, 378),
/* 44 */   Deadends("Deadends", 38, 473, 351),
/* 45 */   FoulwaterIces("Foulwater Ices", 39, 513, 324),
/* 46 */   RustyDaggers("Rusty Daggers", 40, 553, 297),
/* 47 */   BrokenFingernails("Broken Fingernails", 41, 593, 270),
/* 48 */   FlamestrikeDesert("Flamestrike Desert", 42, 273, 324),
/* 49 */   WesternSpur("Western Spur", 43, 313, 351),
/* 50 */   DrakespiritGardens("Drakespirit Gardens", 44, 353, 378),
/* 51 */   JaggedRise("Jagged Rise", 45, 393, 405),
/* 52 */   TheMyriad("The Myriad", 46, 433, 432),
/* 53 */   ForestOfTheDreadwalkers("Forest Of The Dreadwalkers", 47, 473, 405),
/* 54 */   MisthollowFlats("Misthollow Flats", 48, 513, 378),
/* 55 */   HomeOfTheTreekeeper("Home Of The Treekeeper", 49, 553, 351),
/* 56 */   TheFence("The Fence", 50, 593, 324),
/* 57 */   BleakPlains("Bleak Plains", 51, 313, 405),
/* 58 */   Deforestation("Deforestation", 52, 353, 432),
/* 59 */   TheMawpits("The Mawpits", 53, 393, 459),
/* 60 */   Stompinggrounds("Stompinggrounds", 54, 433, 486),
/* 61 */   GlowingShrubs("Glowing Shrubs", 55, 473, 459),
/* 62 */   StargazersHollows("Stargazers' Hollows", 56, 513, 432),
/* 63 */   WitheringMarble("Withering Marble", 57, 553, 405);
/*    */   
/*    */   private final String name;
/*    */   
/*    */   private final int hexNumber;
/*    */   private final int xPos;
/*    */   private final int yPos;
/*    */   
/*    */   ValreiMapHexType(String name, int hexNumber, int xPos, int yPos) {
/* 72 */     this.name = name;
/* 73 */     this.hexNumber = hexNumber;
/* 74 */     this.xPos = xPos;
/* 75 */     this.yPos = yPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 80 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHexNumber() {
/* 85 */     return this.hexNumber;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getxPos() {
/* 90 */     return this.xPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getyPos() {
/* 95 */     return this.yPos;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\valrei\ValreiMapHexType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */