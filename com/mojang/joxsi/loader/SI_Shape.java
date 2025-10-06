/*    */ package com.mojang.joxsi.loader;
/*    */ import java.io.Serializable;
/*    */ import java.util.ListIterator;
/*    */ 
/*    */ public class SI_Shape extends Template {
/*    */   public static final String POSITION = "POSITION";
/*    */   public static final String NORMAL = "NORMAL";
/*    */   public static final String COLOR = "COLOR";
/*    */   public static final String TEX_COORD_UV = "TEX_COORD_UV";
/*    */   public static final String INDEXED = "INDEXED";
/*    */   public static final String ORDERED = "ORDERED";
/*    */   public int nbShapeArrays;
/*    */   public String layout;
/*    */   public ShapeArray[] shapeArrays;
/*    */   public boolean isIndexed;
/*    */   
/*    */   public class ShapeArray implements Serializable {
/*    */     public int nbElements;
/*    */     
/*    */     public ShapeArray(SI_Shape this$0) {
/* 21 */       this.this$0 = this$0;
/*    */     }
/*    */     public String elements;
/*    */     public int[] indexes;
/*    */     public float[] values;
/*    */     final SI_Shape this$0;
/*    */     
/*    */     public boolean isType(String string) {
/* 29 */       return this.elements.startsWith(string);
/*    */     }
/*    */   }
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 34 */     ListIterator listiterator = rawtemplate.values.listIterator();
/* 35 */     this.nbShapeArrays = ((Integer)listiterator.next()).intValue();
/* 36 */     this.layout = (String)listiterator.next();
/* 37 */     this.isIndexed = this.layout.equals("INDEXED");
/* 38 */     this.shapeArrays = new ShapeArray[this.nbShapeArrays];
/* 39 */     for (int i = 0; i < this.nbShapeArrays; i++) {
/* 40 */       this.shapeArrays[i] = new ShapeArray(this);
/* 41 */       (this.shapeArrays[i]).nbElements = (
/* 42 */         (Integer)listiterator.next()).intValue();
/* 43 */       (this.shapeArrays[i]).elements = (String)listiterator.next();
/* 44 */       int i_0_ = 0;
/* 45 */       if (this.shapeArrays[i].isType("POSITION"))
/* 46 */         i_0_ = 3; 
/* 47 */       if (this.shapeArrays[i].isType("NORMAL"))
/* 48 */         i_0_ = 3; 
/* 49 */       if (this.shapeArrays[i].isType("COLOR"))
/* 50 */         i_0_ = 4; 
/* 51 */       if (this.shapeArrays[i].isType("TEX_COORD_UV"))
/* 52 */         i_0_ = 2; 
/* 53 */       (this.shapeArrays[i]).values = 
/* 54 */         new float[(this.shapeArrays[i]).nbElements * i_0_];
/* 55 */       if (this.isIndexed)
/* 56 */         (this.shapeArrays[i]).indexes = new int[(this.shapeArrays[i]).nbElements]; 
/* 57 */       Object object = listiterator.next();
/* 58 */       if (object instanceof Float)
/* 59 */         listiterator.previous(); 
/* 60 */       for (int i_1_ = 0; i_1_ < (this.shapeArrays[i]).nbElements; i_1_++) {
/* 61 */         if (this.isIndexed)
/* 62 */           (this.shapeArrays[i]).indexes[i_1_] = (
/* 63 */             (Number)listiterator.next()).intValue(); 
/* 64 */         for (int i_2_ = 0; i_2_ < i_0_; i_2_++)
/* 65 */           (this.shapeArrays[i]).values[i_1_ * i_0_ + i_2_] = (
/* 66 */             (Float)listiterator.next()).floatValue(); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_Shape.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */