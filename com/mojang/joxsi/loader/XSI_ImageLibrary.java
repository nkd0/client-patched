/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class XSI_ImageLibrary
/*    */   extends Template
/*    */ {
/*    */   public int image_count;
/*    */   public XSI_Image[] images;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 13 */     Iterator iterator = rawtemplate.values.iterator();
/* 14 */     this.image_count = ((Integer)iterator.next()).intValue();
/* 15 */     this.images = new XSI_Image[this.image_count];
/* 16 */     int i = 0;
/* 17 */     Iterator iterator_0_ = getAll("XSI_Image").iterator();
/* 18 */     while (iterator_0_.hasNext()) {
/* 19 */       this.images[i] = iterator_0_.next();
/* 20 */       i++;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\XSI_ImageLibrary.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */