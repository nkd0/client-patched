/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.KingdomInfo;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.ItemColorsXml;
/*     */ import java.util.Map;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class PlayerArmorBuilder
/*     */ {
/*     */   private static String getRarityFolderName(byte rareId) {
/*  25 */     String rarityFolderName = "";
/*  26 */     switch (rareId)
/*     */     
/*     */     { case 1:
/*  29 */         rarityFolderName = "rare";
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
/*     */ 
/*     */         
/*  43 */         return rarityFolderName;case 2: rarityFolderName = "supreme"; return rarityFolderName;case 3: rarityFolderName = "fantastic"; return rarityFolderName; }  rarityFolderName = "rare"; return rarityFolderName;
/*     */   }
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
/*     */   public static void setArmorMeshes(World world, String itemName, byte kingdomId, boolean isMale, Map<String, String> armorDrawing) {
/*  56 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/*  58 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/*  61 */     ArmorMeshData armorMeshData = getArmorMeshData(world, itemName, kingdomId, isMale);
/*     */     
/*  63 */     if (armorMeshData == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  68 */     String[] meshPlaces = armorMeshData.getMeshPlaces();
/*  69 */     String[] meshNames = armorMeshData.getMeshNames();
/*  70 */     if (meshPlaces.length == (armorMeshData.getMeshNames()).length)
/*     */     {
/*  72 */       for (int i = 0; i < meshPlaces.length; i++) {
/*     */         
/*  74 */         if (!meshPlaces[i].equals("torso") && !meshPlaces[i].equals("legs") && !meshPlaces[i].equals("tasset") && 
/*  75 */           !meshPlaces[i].equals("cape") && !meshPlaces[i].equals("belt") && !meshPlaces[i].equals("tabardTop") && 
/*  76 */           !meshPlaces[i].equals("tabardDown") && !meshPlaces[i].equals("helmetNeck") && 
/*  77 */           !meshPlaces[i].equals("helmetTorso")) {
/*     */           
/*  79 */           armorDrawing.put(meshPlaces[i] + "L", meshNames[i] + "L");
/*  80 */           armorDrawing.put(meshPlaces[i] + "R", meshNames[i] + "R");
/*     */         }
/*     */         else {
/*     */           
/*  84 */           armorDrawing.put(meshPlaces[i], meshNames[i]);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setArmorMeshes(World world, String itemName, String sufixToAdd, byte kingdomId, boolean isMale, Map<String, String> armorDrawing) {
/* 104 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/* 106 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/* 109 */     ArmorMeshData armorMeshData = getArmorMeshData(world, itemName, kingdomId, isMale);
/* 110 */     if (armorMeshData == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 115 */     String[] meshPlaces = armorMeshData.getMeshPlaces();
/* 116 */     String[] meshNames = armorMeshData.getMeshNames();
/* 117 */     if (meshPlaces != null && meshNames != null)
/*     */     {
/* 119 */       if (meshPlaces.length == meshNames.length)
/*     */       {
/* 121 */         for (int i = 0; i < meshPlaces.length; i++) {
/*     */ 
/*     */ 
/*     */           
/* 125 */           if (meshNames[i] != null)
/*     */           {
/* 127 */             armorDrawing.put(meshPlaces[i] + sufixToAdd, meshNames[i] + sufixToAdd);
/*     */           }
/*     */         } 
/*     */       }
/*     */     }
/*     */   }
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
/*     */   public static boolean getArmorMeshDataBoolean1(World world, String itemName, byte kingdomId, boolean isMale) {
/* 145 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/* 147 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/* 150 */     ArmorMeshData armorMeshData = getArmorMeshData(world, itemName, kingdomId, isMale);
/* 151 */     if (armorMeshData == null)
/*     */     {
/* 153 */       return false;
/*     */     }
/*     */     
/* 156 */     return armorMeshData.getBoolean1();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean getArmorMeshDataBoolean2(World world, String itemName, byte kingdomId, boolean isMale) {
/* 166 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/* 168 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/* 171 */     ArmorMeshData armorMeshData = getArmorMeshData(world, itemName, kingdomId, isMale);
/* 172 */     if (armorMeshData == null)
/*     */     {
/* 174 */       return false;
/*     */     }
/*     */     
/* 177 */     return armorMeshData.getBoolean2();
/*     */   }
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
/*     */   public static boolean getArmorMeshDataBoolean3(World world, String itemName, byte kingdomId, boolean isMale) {
/* 191 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/* 193 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/* 196 */     ArmorMeshData armorMeshData = getArmorMeshData(world, itemName, kingdomId, isMale);
/* 197 */     if (armorMeshData == null)
/*     */     {
/*     */       
/* 200 */       return true;
/*     */     }
/*     */     
/* 203 */     return armorMeshData.getBoolean3();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setArmorTextures(World world, String armorName, byte kingdomId, boolean isMale, Map<String, PlayerArmorBuilderComponent> armorTextureList, byte rareId, Color color, Color secondaryColor) {
/* 209 */     ArmorMeshData armorMesh = getArmorMeshData(world, armorName, kingdomId, isMale);
/*     */     
/* 211 */     if (armorMesh != null)
/*     */     {
/* 213 */       if ((armorMesh.getTexturePlaces()).length == (armorMesh.getTextureNames()).length)
/*     */       {
/* 215 */         for (int i = 0; i < (armorMesh.getTexturePlaces()).length; i++) {
/*     */           
/* 217 */           if (!armorMesh.getTexturePlaces()[i].equals("torso") && 
/* 218 */             !armorMesh.getTexturePlaces()[i].equals("legs") && 
/* 219 */             !armorMesh.getTexturePlaces()[i].equals("tasset") && 
/* 220 */             !armorMesh.getTexturePlaces()[i].equals("cape") && 
/* 221 */             !armorMesh.getTexturePlaces()[i].equals("belt") && 
/* 222 */             !armorMesh.getTexturePlaces()[i].equals("tabardTop") && 
/* 223 */             !armorMesh.getTexturePlaces()[i].equals("tabardDown") && 
/* 224 */             !armorMesh.getTexturePlaces()[i].equals("helmetNeck") && 
/* 225 */             !armorMesh.getTexturePlaces()[i].equals("helmetTorso")) {
/*     */             
/* 227 */             addToTextureList(armorName, armorMesh.getTexturePlaces()[i] + "L", armorMesh.getTextureNames()[i], armorMesh
/* 228 */                 .getTextureHasAlpha()[i], armorTextureList, color, secondaryColor);
/* 229 */             addToTextureList(armorName, armorMesh.getTexturePlaces()[i] + "R", armorMesh.getTextureNames()[i], armorMesh
/* 230 */                 .getTextureHasAlpha()[i], armorTextureList, color, secondaryColor);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */           else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 243 */             addToTextureList(armorName, armorMesh.getTexturePlaces()[i], armorMesh.getTextureNames()[i], armorMesh
/* 244 */                 .getTextureHasAlpha()[i], armorTextureList, color, secondaryColor);
/*     */           } 
/*     */         } 
/*     */       }
/*     */     }
/*     */   }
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
/*     */   public static void setArmorTexturesWithSufix(World world, String armorName, String sufix, byte kingdomId, boolean isMale, Map<String, PlayerArmorBuilderComponent> armorTextureList, byte rareId, Color color, Color secondaryColor) {
/* 262 */     ArmorMeshData armorMesh = getArmorMeshData(world, armorName, kingdomId, isMale);
/*     */     
/* 264 */     if (armorMesh != null)
/*     */     {
/* 266 */       if ((armorMesh.getTexturePlaces()).length == (armorMesh.getTextureNames()).length)
/*     */       {
/* 268 */         for (int i = 0; i < (armorMesh.getTexturePlaces()).length; i++)
/*     */         {
/* 270 */           addToTextureList(armorName, armorMesh.getTexturePlaces()[i] + sufix, armorMesh.getTextureNames()[i], armorMesh
/* 271 */               .getTextureHasAlpha()[i], armorTextureList, color, secondaryColor);
/*     */         }
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String getRareTextureName(String texturePlace, String textureName, byte rareId) {
/* 286 */     String rarityFolder = getRarityFolderName(rareId);
/*     */     
/* 288 */     String newTextureName = "textures/";
/*     */ 
/*     */     
/* 291 */     newTextureName = newTextureName + rarityFolder + "/";
/*     */ 
/*     */     
/* 294 */     newTextureName = newTextureName + texturePlace + ".png";
/*     */     
/* 296 */     return newTextureName;
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getBaseSkinTextureName(World world, byte kingdomId, boolean isMale) {
/* 301 */     ArmorMeshData armorMesh = getArmorMeshData(world, "baseSkin", kingdomId, isMale);
/*     */     
/* 303 */     if (armorMesh != null)
/*     */     {
/* 305 */       if ((armorMesh.getTextureNames()).length != 0)
/*     */       {
/* 307 */         return armorMesh.getTextureNames()[0];
/*     */       }
/*     */     }
/*     */     
/* 311 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getBaseClothTextureName(World world, byte kingdomId, boolean isMale) {
/* 316 */     ArmorMeshData armorMesh = getArmorMeshData(world, "baseCloth", kingdomId, isMale);
/*     */     
/* 318 */     if (armorMesh != null)
/*     */     {
/* 320 */       if ((armorMesh.getTextureNames()).length != 0)
/*     */       {
/* 322 */         return armorMesh.getTextureNames()[0];
/*     */       }
/*     */     }
/*     */     
/* 326 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArmorMeshData getArmorMeshData(World world, String itemName, byte kingdomId, boolean isMale) {
/* 332 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/* 334 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/* 337 */     ArmorMeshData armorMeshData = null;
/*     */     
/* 339 */     String kingdom = "_default";
/*     */     
/* 341 */     KingdomInfo kingdomInfo = (KingdomInfo)world.getKingdomList().get(Byte.valueOf(kingdomId));
/*     */     
/* 343 */     if (kingdomInfo != null) {
/*     */       
/* 345 */       kingdom = "_" + kingdomInfo.getSuffix();
/*     */     }
/*     */     else {
/*     */       
/* 349 */       switch (kingdomId) {
/*     */         
/*     */         case 4:
/* 352 */           kingdom = "_default";
/*     */           break;
/*     */         case 3:
/* 355 */           kingdom = "_hots";
/*     */           break;
/*     */         case 1:
/* 358 */           kingdom = "_jenn";
/*     */           break;
/*     */         case 2:
/* 361 */           kingdom = "_molr";
/*     */           break;
/*     */         default:
/* 364 */           kingdom = "_default";
/*     */           break;
/*     */       } 
/*     */     
/*     */     } 
/* 369 */     if (isMale) {
/*     */       
/* 371 */       armorMeshData = getMaleArmor(world, itemName, kingdom);
/*     */     }
/*     */     else {
/*     */       
/* 375 */       armorMeshData = getFemaleArmor(world, itemName, kingdom);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 380 */       if (armorMeshData == null)
/*     */       {
/* 382 */         armorMeshData = getMaleArmor(world, itemName, kingdom);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 387 */     if (armorMeshData == null)
/*     */     {
/* 389 */       armorMeshData = getArmorMeshDataRemoveLastInMapping(world, itemName, kingdomId, isMale);
/*     */     }
/*     */     
/* 392 */     return armorMeshData;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ArmorMeshData getArmorMeshDataRemoveLastInMapping(World world, String itemName1, byte kingdomId, boolean isMale) {
/* 398 */     if (world.getArmorMeshDataList() == null)
/*     */     {
/* 400 */       world.setArmorMeshDataList(ArmorXmlParser.parse());
/*     */     }
/*     */     
/* 403 */     String itemName = "";
/* 404 */     if (itemName1 != null)
/*     */     {
/* 406 */       if (itemName1.lastIndexOf('.') != -1)
/*     */       {
/* 408 */         itemName = itemName1.substring(0, itemName1.lastIndexOf('.'));
/*     */       }
/*     */     }
/*     */     
/* 412 */     ArmorMeshData armorMeshData = null;
/*     */     
/* 414 */     String kingdom = "_default";
/*     */     
/* 416 */     KingdomInfo kingdomInfo = (KingdomInfo)world.getKingdomList().get(Byte.valueOf(kingdomId));
/*     */     
/* 418 */     if (kingdomInfo != null) {
/*     */       
/* 420 */       kingdom = "_" + kingdomInfo.getSuffix();
/*     */     }
/*     */     else {
/*     */       
/* 424 */       switch (kingdomId) {
/*     */         
/*     */         case 4:
/* 427 */           kingdom = "_default";
/*     */           break;
/*     */         case 3:
/* 430 */           kingdom = "_hots";
/*     */           break;
/*     */         case 1:
/* 433 */           kingdom = "_jenn";
/*     */           break;
/*     */         case 2:
/* 436 */           kingdom = "_molr";
/*     */           break;
/*     */         default:
/* 439 */           kingdom = "_default";
/*     */           break;
/*     */       } 
/*     */     
/*     */     } 
/* 444 */     if (isMale) {
/*     */       
/* 446 */       armorMeshData = getMaleArmor(world, itemName, kingdom);
/*     */     }
/*     */     else {
/*     */       
/* 450 */       armorMeshData = getFemaleArmor(world, itemName, kingdom);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 455 */       if (armorMeshData == null)
/*     */       {
/* 457 */         armorMeshData = getMaleArmor(world, itemName, kingdom);
/*     */       }
/*     */     } 
/*     */     
/* 461 */     return armorMeshData;
/*     */   }
/*     */ 
/*     */   
/*     */   private static ArmorMeshData getMaleArmor(World world, String itemName, String kingdom) {
/* 466 */     ArmorMeshData armorMeshData = (ArmorMeshData)world.getArmorMeshDataList().get(itemName + kingdom + "_male");
/*     */ 
/*     */     
/* 469 */     if (armorMeshData == null)
/*     */     {
/* 471 */       armorMeshData = (ArmorMeshData)world.getArmorMeshDataList().get(itemName + "_default_male");
/*     */     }
/*     */     
/* 474 */     return armorMeshData;
/*     */   }
/*     */ 
/*     */   
/*     */   private static ArmorMeshData getFemaleArmor(World world, String itemName, String kingdom) {
/* 479 */     ArmorMeshData armorMeshData = (ArmorMeshData)world.getArmorMeshDataList().get(itemName + kingdom + "_female");
/*     */ 
/*     */     
/* 482 */     if (armorMeshData == null)
/*     */     {
/* 484 */       armorMeshData = (ArmorMeshData)world.getArmorMeshDataList().get(itemName + "_default_female");
/*     */     }
/*     */     
/* 487 */     return armorMeshData;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addToTextureList(String itemName, String texturePlace, String textureName, boolean hasAlpha, Map<String, PlayerArmorBuilderComponent> armorTextureList, Color color, Color secondaryColor) {
/* 494 */     if (!armorTextureList.containsKey(texturePlace))
/*     */     {
/* 496 */       armorTextureList.put(texturePlace, new PlayerArmorBuilderComponent());
/*     */     }
/*     */     
/* 499 */     Color materialColor = ItemColorsXml.findItemColor(itemName);
/*     */     
/* 501 */     if (hasAlpha) {
/*     */       
/* 503 */       ((PlayerArmorBuilderComponent)armorTextureList.get(texturePlace)).getTextureList().add(textureName);
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 509 */       ((PlayerArmorBuilderComponent)armorTextureList.get(texturePlace)).getTextureList().clear();
/* 510 */       ((PlayerArmorBuilderComponent)armorTextureList.get(texturePlace)).getTextureList().add(textureName);
/*     */     } 
/*     */     
/* 513 */     if (materialColor != null)
/* 514 */       ((PlayerArmorBuilderComponent)armorTextureList.get(texturePlace)).getMaterialMap().put(textureName, materialColor); 
/* 515 */     if (color != null)
/* 516 */       ((PlayerArmorBuilderComponent)armorTextureList.get(texturePlace)).getColorMap().put(textureName, color); 
/* 517 */     if (secondaryColor != null)
/* 518 */       ((PlayerArmorBuilderComponent)armorTextureList.get(texturePlace)).getSecondaryColorMap().put(textureName, secondaryColor); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\PlayerArmorBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */