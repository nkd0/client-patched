/*     */ package com.bulletphysics.extras.gimpact;
/*     */ 
/*     */ import com.bulletphysics.;
/*     */ import com.bulletphysics.linearmath.VectorUtil;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class BvhTree
/*     */ {
/*  41 */   protected int num_nodes = 0;
/*  42 */   protected BvhTreeNodeArray node_array = new BvhTreeNodeArray();
/*     */   
/*     */   protected int _calc_splitting_axis(BvhDataArray primitive_boxes, int startIndex, int endIndex) {
/*  45 */     .Stack stack = .Stack.get(); try { stack.push$javax$vecmath$Vector3f(); Vector3f means = stack.get$javax$vecmath$Vector3f();
/*  46 */       means.set(0.0F, 0.0F, 0.0F);
/*  47 */       Vector3f variance = stack.get$javax$vecmath$Vector3f();
/*  48 */       variance.set(0.0F, 0.0F, 0.0F);
/*     */       
/*  50 */       int numIndices = SYNTHETIC_LOCAL_VARIABLE_3 - SYNTHETIC_LOCAL_VARIABLE_2;
/*     */       
/*  52 */       Vector3f center = stack.get$javax$vecmath$Vector3f();
/*  53 */       Vector3f diff2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  55 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  56 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  58 */       for (Object object2 = SYNTHETIC_LOCAL_VARIABLE_2; object2 < SYNTHETIC_LOCAL_VARIABLE_3; object2++) {
/*  59 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMax(object2, tmp1);
/*  60 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMin(object2, tmp2);
/*  61 */         center.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/*  62 */         center.scale(0.5F);
/*  63 */         means.add((Tuple3f)center);
/*     */       } 
/*  65 */       means.scale(1.0F / numIndices);
/*     */       
/*  67 */       for (Object object1 = SYNTHETIC_LOCAL_VARIABLE_2; object1 < SYNTHETIC_LOCAL_VARIABLE_3; object1++) {
/*  68 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMax(object1, tmp1);
/*  69 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMin(object1, tmp2);
/*  70 */         center.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/*  71 */         center.scale(0.5F);
/*  72 */         diff2.sub((Tuple3f)center, (Tuple3f)means);
/*  73 */         VectorUtil.mul(diff2, diff2, diff2);
/*  74 */         variance.add((Tuple3f)diff2);
/*     */       } 
/*  76 */       variance.scale(1.0F / (numIndices - 1));
/*     */       
/*  78 */       return VectorUtil.maxAxis(variance); } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   protected int _sort_and_calc_splitting_index(BvhDataArray primitive_boxes, int startIndex, int endIndex, int splitAxis) {
/*  82 */     .Stack stack = .Stack.get(); try { int i; stack.push$javax$vecmath$Vector3f(); Object object1 = SYNTHETIC_LOCAL_VARIABLE_2;
/*  83 */       int numIndices = SYNTHETIC_LOCAL_VARIABLE_3 - SYNTHETIC_LOCAL_VARIABLE_2;
/*     */ 
/*     */       
/*  86 */       float splitValue = 0.0F;
/*     */       
/*  88 */       Vector3f means = stack.get$javax$vecmath$Vector3f();
/*  89 */       means.set(0.0F, 0.0F, 0.0F);
/*     */       
/*  91 */       Vector3f center = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  93 */       Vector3f tmp1 = stack.get$javax$vecmath$Vector3f();
/*  94 */       Vector3f tmp2 = stack.get$javax$vecmath$Vector3f();
/*     */       
/*  96 */       for (Object object3 = SYNTHETIC_LOCAL_VARIABLE_2; object3 < SYNTHETIC_LOCAL_VARIABLE_3; object3++) {
/*  97 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMax(object3, tmp1);
/*  98 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMin(object3, tmp2);
/*  99 */         center.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 100 */         center.scale(0.5F);
/* 101 */         means.add((Tuple3f)center);
/*     */       } 
/* 103 */       means.scale(1.0F / numIndices);
/*     */       
/* 105 */       splitValue = VectorUtil.getCoord(means, SYNTHETIC_LOCAL_VARIABLE_4);
/*     */ 
/*     */       
/* 108 */       for (Object object2 = SYNTHETIC_LOCAL_VARIABLE_2; object2 < SYNTHETIC_LOCAL_VARIABLE_3; object2++) {
/* 109 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMax(object2, tmp1);
/* 110 */         SYNTHETIC_LOCAL_VARIABLE_1.getBoundMin(object2, tmp2);
/* 111 */         center.add((Tuple3f)tmp1, (Tuple3f)tmp2);
/* 112 */         center.scale(0.5F);
/*     */         
/* 114 */         if (VectorUtil.getCoord(center, SYNTHETIC_LOCAL_VARIABLE_4) > splitValue) {
/*     */           
/* 116 */           SYNTHETIC_LOCAL_VARIABLE_1.swap(object2, object1);
/*     */           
/* 118 */           object1++;
/*     */         } 
/*     */       } 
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
/* 131 */       int rangeBalancedIndices = numIndices / 3;
/* 132 */       boolean unbalanced = (object1 <= SYNTHETIC_LOCAL_VARIABLE_2 + rangeBalancedIndices || object1 >= SYNTHETIC_LOCAL_VARIABLE_3 - 1 - rangeBalancedIndices);
/*     */       
/* 134 */       if (unbalanced) {
/* 135 */         i = SYNTHETIC_LOCAL_VARIABLE_2 + (numIndices >> 1);
/*     */       }
/*     */       
/* 138 */       boolean unbal = (i == SYNTHETIC_LOCAL_VARIABLE_2 || i == SYNTHETIC_LOCAL_VARIABLE_3);
/* 139 */       assert !unbal;
/*     */       
/* 141 */       return i; } finally { stack.pop$javax$vecmath$Vector3f(); }
/*     */   
/*     */   }
/*     */   protected void _build_sub_tree(BvhDataArray primitive_boxes, int startIndex, int endIndex) {
/* 145 */     .Stack stack = .Stack.get(); try { stack.push$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); int curIndex = this.num_nodes;
/* 146 */       this.num_nodes++;
/*     */       
/* 148 */       assert SYNTHETIC_LOCAL_VARIABLE_3 - SYNTHETIC_LOCAL_VARIABLE_2 > 0;
/*     */       
/* 150 */       if (SYNTHETIC_LOCAL_VARIABLE_3 - SYNTHETIC_LOCAL_VARIABLE_2 == 1) {
/*     */ 
/*     */ 
/*     */         
/* 154 */         this.node_array.set(curIndex, (BvhDataArray)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2);
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */ 
/*     */       
/* 161 */       int splitIndex = _calc_splitting_axis((BvhDataArray)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 163 */       splitIndex = _sort_and_calc_splitting_index((BvhDataArray)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, SYNTHETIC_LOCAL_VARIABLE_3, splitIndex);
/*     */ 
/*     */ 
/*     */       
/* 167 */       BoxCollision.AABB node_bound = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/* 168 */       BoxCollision.AABB tmpAABB = stack.get$com$bulletphysics$extras$gimpact$BoxCollision$AABB();
/*     */       
/* 170 */       node_bound.invalidate();
/*     */       
/* 172 */       for (Object object = SYNTHETIC_LOCAL_VARIABLE_2; object < SYNTHETIC_LOCAL_VARIABLE_3; object++) {
/* 173 */         SYNTHETIC_LOCAL_VARIABLE_1.getBound(object, tmpAABB);
/* 174 */         node_bound.merge(tmpAABB);
/*     */       } 
/*     */       
/* 177 */       setNodeBound(curIndex, node_bound);
/*     */ 
/*     */       
/* 180 */       _build_sub_tree((BvhDataArray)SYNTHETIC_LOCAL_VARIABLE_1, SYNTHETIC_LOCAL_VARIABLE_2, splitIndex);
/*     */ 
/*     */       
/* 183 */       _build_sub_tree((BvhDataArray)SYNTHETIC_LOCAL_VARIABLE_1, splitIndex, SYNTHETIC_LOCAL_VARIABLE_3);
/*     */       
/* 185 */       this.node_array.setEscapeIndex(curIndex, this.num_nodes - curIndex); return; }
/* 186 */     finally { stack.pop$com$bulletphysics$extras$gimpact$BoxCollision$AABB(); }
/*     */   
/*     */   }
/*     */   public void build_tree(BvhDataArray primitive_boxes) {
/* 190 */     this.num_nodes = 0;
/*     */     
/* 192 */     this.node_array.resize(primitive_boxes.size() * 2);
/*     */     
/* 194 */     _build_sub_tree(primitive_boxes, 0, primitive_boxes.size());
/*     */   }
/*     */   
/*     */   public void clearNodes() {
/* 198 */     this.node_array.clear();
/* 199 */     this.num_nodes = 0;
/*     */   }
/*     */   
/*     */   public int getNodeCount() {
/* 203 */     return this.num_nodes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLeafNode(int nodeindex) {
/* 210 */     return this.node_array.isLeafNode(nodeindex);
/*     */   }
/*     */   
/*     */   public int getNodeData(int nodeindex) {
/* 214 */     return this.node_array.getDataIndex(nodeindex);
/*     */   }
/*     */   
/*     */   public void getNodeBound(int nodeindex, BoxCollision.AABB bound) {
/* 218 */     this.node_array.getBound(nodeindex, bound);
/*     */   }
/*     */   
/*     */   public void setNodeBound(int nodeindex, BoxCollision.AABB bound) {
/* 222 */     this.node_array.setBound(nodeindex, bound);
/*     */   }
/*     */   
/*     */   public int getLeftNode(int nodeindex) {
/* 226 */     return nodeindex + 1;
/*     */   }
/*     */   
/*     */   public int getRightNode(int nodeindex) {
/* 230 */     if (this.node_array.isLeafNode(nodeindex + 1)) {
/* 231 */       return nodeindex + 2;
/*     */     }
/* 233 */     return nodeindex + 1 + this.node_array.getEscapeIndex(nodeindex + 1);
/*     */   }
/*     */   
/*     */   public int getEscapeNodeIndex(int nodeindex) {
/* 237 */     return this.node_array.getEscapeIndex(nodeindex);
/*     */   }
/*     */   
/*     */   public BvhTreeNodeArray get_node_pointer() {
/* 241 */     return this.node_array;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\bulletphysics\extras\gimpact\BvhTree.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */