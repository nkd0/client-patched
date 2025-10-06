/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_Image
/*    */   extends Template
/*    */ {
/*    */   public String filename;
/*    */   public int imageX;
/*    */   public int imageY;
/*    */   public int channel_count;
/*    */   public int bitsPerPixels;
/*    */   public float minimumX;
/*    */   public float maximumX;
/*    */   public float minimumY;
/*    */   public float maximumY;
/*    */   public float frame_rate;
/*    */   public int frame_count;
/*    */   public int first;
/*    */   public int last;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 24 */     Iterator iterator = rawtemplate.values.iterator();
/* 25 */     this.filename = iterator.next();
/* 26 */     this.imageX = ((Integer)iterator.next()).intValue();
/* 27 */     this.imageY = ((Integer)iterator.next()).intValue();
/* 28 */     this.channel_count = ((Integer)iterator.next()).intValue();
/* 29 */     this.bitsPerPixels = ((Integer)iterator.next()).intValue();
/* 30 */     this.minimumX = ((Float)iterator.next()).floatValue();
/* 31 */     this.maximumX = ((Float)iterator.next()).floatValue();
/* 32 */     this.minimumY = ((Float)iterator.next()).floatValue();
/* 33 */     this.maximumY = ((Float)iterator.next()).floatValue();
/* 34 */     this.frame_rate = ((Float)iterator.next()).floatValue();
/* 35 */     this.frame_count = ((Integer)iterator.next()).intValue();
/* 36 */     this.first = ((Integer)iterator.next()).intValue();
/* 37 */     this.last = ((Integer)iterator.next()).intValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_Image.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */