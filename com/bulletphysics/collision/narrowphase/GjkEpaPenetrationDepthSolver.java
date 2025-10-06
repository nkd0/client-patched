/*    */ package com.bulletphysics.collision.narrowphase;
/*    */ 
/*    */ import com.bulletphysics.collision.shapes.ConvexShape;
/*    */ import com.bulletphysics.linearmath.IDebugDraw;
/*    */ import com.bulletphysics.linearmath.Transform;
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
/*    */ public class GjkEpaPenetrationDepthSolver
/*    */   extends ConvexPenetrationDepthSolver
/*    */ {
/* 39 */   private GjkEpaSolver gjkEpaSolver = new GjkEpaSolver();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean calcPenDepth(SimplexSolverInterface simplexSolver, ConvexShape pConvexA, ConvexShape pConvexB, Transform transformA, Transform transformB, Vector3f v, Vector3f wWitnessOnA, Vector3f wWitnessOnB, IDebugDraw debugDraw) {
/* 47 */     float radialmargin = 0.0F;
/*    */ 
/*    */ 
/*    */     
/* 51 */     GjkEpaSolver.Results results = new GjkEpaSolver.Results();
/* 52 */     if (this.gjkEpaSolver.collide(pConvexA, transformA, pConvexB, transformB, radialmargin, results)) {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 57 */       wWitnessOnA.set((Tuple3f)results.witnesses[0]);
/* 58 */       wWitnessOnB.set((Tuple3f)results.witnesses[1]);
/* 59 */       return true;
/*    */     } 
/*    */     
/* 62 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\collision\narrowphase\GjkEpaPenetrationDepthSolver.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */