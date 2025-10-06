/*    */ package com.mojang.joxsi.loader;
/*    */ 
/*    */ import java.util.Iterator;
/*    */ 
/*    */ 
/*    */ public class SI_IK_Joint
/*    */   extends Template
/*    */ {
/*    */   public String solver_type;
/*    */   public float length;
/*    */   public float pref_rot_x;
/*    */   public float pref_rot_y;
/*    */   public float pref_rot_z;
/*    */   public boolean rotation_limit_activation;
/*    */   public float rot_limit_min_x;
/*    */   public float rot_limit_min_y;
/*    */   public float rot_limit_min_z;
/*    */   public float rot_limit_max_x;
/*    */   public float rot_limit_max_y;
/*    */   public float rot_limit_max_z;
/*    */   public boolean pseudo_root;
/*    */   public boolean stiffness_activation;
/*    */   public float stiffness;
/*    */   
/*    */   public void parse(RawTemplate rawtemplate) {
/* 26 */     Iterator iterator = rawtemplate.values.iterator();
/* 27 */     this.solver_type = iterator.next();
/* 28 */     this.length = ((Float)iterator.next()).floatValue();
/* 29 */     this.pref_rot_x = ((Float)iterator.next()).floatValue();
/* 30 */     this.pref_rot_y = ((Float)iterator.next()).floatValue();
/* 31 */     this.pref_rot_z = ((Float)iterator.next()).floatValue();
/* 32 */     this.rotation_limit_activation = 
/* 33 */       (((Integer)iterator.next()).intValue() != 0);
/* 34 */     this.rot_limit_min_x = ((Float)iterator.next()).floatValue();
/* 35 */     this.rot_limit_min_y = ((Float)iterator.next()).floatValue();
/* 36 */     this.rot_limit_min_z = ((Float)iterator.next()).floatValue();
/* 37 */     this.rot_limit_max_x = ((Float)iterator.next()).floatValue();
/* 38 */     this.rot_limit_max_y = ((Float)iterator.next()).floatValue();
/* 39 */     this.rot_limit_max_z = ((Float)iterator.next()).floatValue();
/* 40 */     this.pseudo_root = (((Integer)iterator.next()).intValue() != 0);
/* 41 */     this.stiffness_activation = (((Integer)iterator.next()).intValue() != 0);
/* 42 */     this.stiffness = ((Float)iterator.next()).floatValue();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\SI_IK_Joint.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */