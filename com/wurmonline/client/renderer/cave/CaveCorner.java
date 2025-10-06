/*    */ package com.wurmonline.client.renderer.cave;
/*    */ 
/*    */ import com.wurmonline.client.options.Options;
/*    */ import javax.vecmath.Color3f;
/*    */ import javax.vecmath.Point3f;
/*    */ import javax.vecmath.Point4f;
/*    */ import javax.vecmath.Tuple3f;
/*    */ import javax.vecmath.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class CaveCorner
/*    */ {
/* 19 */   final Vector3f normal = new Vector3f();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 24 */   final Color3f color = new Color3f();
/*    */ 
/*    */ 
/*    */   
/*    */   Point3f point;
/*    */ 
/*    */ 
/*    */   
/*    */   Point4f rawPoint;
/*    */ 
/*    */ 
/*    */   
/*    */   void addNormal(Vector3f newNormal) {
/* 37 */     this.normal.add((Tuple3f)newNormal);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void normalize() {
/* 45 */     if (this.normal.lengthSquared() < 0.01F) {
/*    */       
/* 47 */       if (Options.USE_DEV_DEBUG)
/*    */       {
/* 49 */         System.out.println("WARNING: TINY NORMAL AT " + this.point);
/*    */       }
/* 51 */       this.normal.set(0.0F, 0.0F, 1.0F);
/*    */     }
/*    */     else {
/*    */       
/* 55 */       this.normal.normalize();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String toString() {
/* 62 */     if (Options.USE_DEV_DEBUG)
/*    */     {
/* 64 */       return "CaveCorner@" + hashCode() + " " + this.point + " [raw " + this.rawPoint + "]";
/*    */     }
/* 66 */     return super.toString();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cave\CaveCorner.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */