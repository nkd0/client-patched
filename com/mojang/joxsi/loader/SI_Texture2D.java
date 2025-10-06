/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_Texture2D
/*    */   extends Template
/*    */ {
/*    */   public String imageName;
/*    */   public int mappingType;
/*    */   public int width;
/*    */   public int height;
/*    */   public int cropUMin;
/*    */   public int cropUMax;
/*    */   public int cropVMin;
/*    */   public int cropVMax;
/*    */   public boolean uvSwap;
/*    */   public int uRepeat;
/*    */   public int vRepeat;
/*    */   public boolean uAlternate;
/*    */   public boolean vAlternate;
/*    */   public float uScale;
/*    */   public float vScale;
/*    */   public float uOffset;
/*    */   public float vOffset;
/*    */   public Matrix4x4 projectionMatrix;
/*    */   public int blendingType;
/*    */   public float blending;
/*    */   public float ambient;
/*    */   public float diffuse;
/*    */   public float specular;
/*    */   public float transparency;
/*    */   public float reflectivity;
/*    */   public float roughness;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 37 */     Iterator iterator = rawtemplate.values.iterator();
/* 38 */     this.imageName = iterator.next();
/* 39 */     this.mappingType = ((Integer)iterator.next()).intValue();
/* 40 */     this.width = ((Integer)iterator.next()).intValue();
/* 41 */     this.height = ((Integer)iterator.next()).intValue();
/* 42 */     this.cropUMin = ((Integer)iterator.next()).intValue();
/* 43 */     this.cropUMax = ((Integer)iterator.next()).intValue();
/* 44 */     this.cropVMin = ((Integer)iterator.next()).intValue();
/* 45 */     this.cropVMax = ((Integer)iterator.next()).intValue();
/* 46 */     this.uvSwap = (((Integer)iterator.next()).intValue() != 0);
/* 47 */     this.uRepeat = ((Integer)iterator.next()).intValue();
/* 48 */     this.vRepeat = ((Integer)iterator.next()).intValue();
/* 49 */     this.uAlternate = (((Integer)iterator.next()).intValue() != 0);
/* 50 */     this.vAlternate = (((Integer)iterator.next()).intValue() != 0);
/* 51 */     this.uScale = ((Float)iterator.next()).floatValue();
/* 52 */     this.vScale = ((Float)iterator.next()).floatValue();
/* 53 */     this.uOffset = ((Float)iterator.next()).floatValue();
/* 54 */     this.vOffset = ((Float)iterator.next()).floatValue();
/* 55 */     this.projectionMatrix = new Matrix4x4(iterator);
/* 56 */     this.blendingType = ((Integer)iterator.next()).intValue();
/* 57 */     this.blending = ((Float)iterator.next()).floatValue();
/* 58 */     this.ambient = ((Float)iterator.next()).floatValue();
/* 59 */     this.diffuse = ((Float)iterator.next()).floatValue();
/* 60 */     this.specular = ((Float)iterator.next()).floatValue();
/* 61 */     this.transparency = ((Float)iterator.next()).floatValue();
/* 62 */     this.reflectivity = ((Float)iterator.next()).floatValue();
/* 63 */     this.roughness = ((Float)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Texture2D.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */