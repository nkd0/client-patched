/*     */ package com.wurmonline.client.collision.advanced;
/*     */ 
/*     */ import javax.vecmath.Matrix3f;
/*     */ import javax.vecmath.Point3f;
/*     */ import javax.vecmath.Tuple3f;
/*     */ import javax.vecmath.Vector3f;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BoundingBox
/*     */ {
/*     */   public float minX;
/*     */   public float minY;
/*     */   public float minZ;
/*     */   public float maxX;
/*     */   public float maxY;
/*     */   public float maxZ;
/*     */   
/*     */   public BoundingBox() {
/*  23 */     this.minX = Float.MAX_VALUE;
/*  24 */     this.minY = Float.MAX_VALUE;
/*  25 */     this.minZ = Float.MAX_VALUE;
/*  26 */     this.maxX = -3.4028235E38F;
/*  27 */     this.maxY = -3.4028235E38F;
/*  28 */     this.maxZ = -3.4028235E38F;
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingBox(Point3f min, Point3f max) {
/*  33 */     this.minX = min.x;
/*  34 */     this.minY = min.y;
/*  35 */     this.minZ = min.z;
/*  36 */     this.maxX = max.x;
/*  37 */     this.maxY = max.y;
/*  38 */     this.maxZ = max.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public BoundingBox(float x1, float y1, float z1, float x2, float y2, float z2) {
/*  43 */     this.minX = x1;
/*  44 */     this.minY = y1;
/*  45 */     this.minZ = z1;
/*  46 */     this.maxX = x2;
/*  47 */     this.maxY = y2;
/*  48 */     this.maxZ = z2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(BoundingBox bbox) {
/*  53 */     this.minX = bbox.minX;
/*  54 */     this.minY = bbox.minY;
/*  55 */     this.minZ = bbox.minZ;
/*  56 */     this.maxX = bbox.maxX;
/*  57 */     this.maxY = bbox.maxY;
/*  58 */     this.maxZ = bbox.maxZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(Point3f min, Point3f max) {
/*  63 */     this.minX = min.x;
/*  64 */     this.minY = min.y;
/*  65 */     this.minZ = min.z;
/*  66 */     this.maxX = max.x;
/*  67 */     this.maxY = max.y;
/*  68 */     this.maxZ = max.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(float x1, float y1, float z1, float x2, float y2, float z2) {
/*  73 */     this.minX = x1;
/*  74 */     this.minY = y1;
/*  75 */     this.minZ = z1;
/*  76 */     this.maxX = x2;
/*  77 */     this.maxY = y2;
/*  78 */     this.maxZ = z2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMin(Point3f min) {
/*  83 */     this.minX = min.x;
/*  84 */     this.minY = min.y;
/*  85 */     this.minZ = min.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMax(Point3f max) {
/*  90 */     this.maxX = max.x;
/*  91 */     this.maxY = max.y;
/*  92 */     this.maxZ = max.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFromHalfExtents(Point3f center, Vector3f halfExtents) {
/*  97 */     this.minX = center.x - halfExtents.x;
/*  98 */     this.minY = center.y - halfExtents.y;
/*  99 */     this.minZ = center.z - halfExtents.z;
/* 100 */     this.maxX = center.x + halfExtents.x;
/* 101 */     this.maxY = center.y + halfExtents.y;
/* 102 */     this.maxZ = center.z + halfExtents.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(Tuple3f p) {
/* 107 */     add(p.x, p.y, p.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(float x, float y, float z) {
/* 112 */     if (x < this.minX) this.minX = x; 
/* 113 */     if (y < this.minY) this.minY = y; 
/* 114 */     if (z < this.minZ) this.minZ = z; 
/* 115 */     if (x > this.maxX) this.maxX = x; 
/* 116 */     if (y > this.maxY) this.maxY = y; 
/* 117 */     if (z > this.maxZ) this.maxZ = z;
/*     */   
/*     */   }
/*     */   
/*     */   public void add(BoundingBox bbox) {
/* 122 */     if (bbox.minX < this.minX) this.minX = bbox.minX; 
/* 123 */     if (bbox.minY < this.minY) this.minY = bbox.minY; 
/* 124 */     if (bbox.minZ < this.minZ) this.minZ = bbox.minZ; 
/* 125 */     if (bbox.maxX > this.maxX) this.maxX = bbox.maxX; 
/* 126 */     if (bbox.maxY > this.maxY) this.maxY = bbox.maxY; 
/* 127 */     if (bbox.maxZ > this.maxZ) this.maxZ = bbox.maxZ;
/*     */   
/*     */   }
/*     */   
/*     */   public void addMargin(float margin) {
/* 132 */     this.minX -= margin;
/* 133 */     this.minY -= margin;
/* 134 */     this.minZ -= margin;
/* 135 */     this.maxX += margin;
/* 136 */     this.maxY += margin;
/* 137 */     this.maxZ += margin;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addMargin(float margin, BoundingBox bbox) {
/* 142 */     bbox.minX -= margin;
/* 143 */     bbox.minY -= margin;
/* 144 */     bbox.minZ -= margin;
/* 145 */     bbox.maxX += margin;
/* 146 */     bbox.maxY += margin;
/* 147 */     bbox.maxZ += margin;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 152 */     return (this.minX > this.maxX);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 157 */     this.minX = Float.MAX_VALUE;
/* 158 */     this.minY = Float.MAX_VALUE;
/* 159 */     this.minZ = Float.MAX_VALUE;
/* 160 */     this.maxX = -3.4028235E38F;
/* 161 */     this.maxY = -3.4028235E38F;
/* 162 */     this.maxZ = -3.4028235E38F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 168 */     return String.format("bbox(min=(%.4f, %.4f, %.4f),max=(%.4f, %.4f, %.4f))", new Object[] { Float.valueOf(this.minX), Float.valueOf(this.minY), Float.valueOf(this.minZ), Float.valueOf(this.maxX), Float.valueOf(this.maxY), Float.valueOf(this.maxZ) });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInside(BoundingBox other) {
/* 173 */     return isInside(this, other);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isInside(BoundingBox a, BoundingBox b) {
/* 178 */     if (a.isEmpty() || b.isEmpty()) {
/* 179 */       return false;
/*     */     }
/* 181 */     float a1_x = a.minX;
/* 182 */     float a1_y = a.minY;
/* 183 */     float a1_z = a.minZ;
/* 184 */     float a2_x = a.maxX;
/* 185 */     float a2_y = a.maxY;
/* 186 */     float a2_z = a.maxZ;
/* 187 */     float b1_x = b.minX;
/* 188 */     float b1_y = b.minY;
/* 189 */     float b1_z = b.minZ;
/* 190 */     float b2_x = b.maxX;
/* 191 */     float b2_y = b.maxY;
/* 192 */     float b2_z = b.maxZ;
/*     */     
/* 194 */     boolean tx = ((a2_x > b1_x && a2_x <= b2_x) || (a1_x >= b1_x && a1_x < b2_x) || (a1_x < b1_x && a2_x > b2_x));
/* 195 */     boolean ty = ((a2_y > b1_y && a2_y <= b2_y) || (a1_y >= b1_y && a1_y < b2_y) || (a1_y < b1_y && a2_y > b2_y));
/* 196 */     boolean tz = ((a2_z > b1_z && a2_z <= b2_z) || (a1_z >= b1_z && a1_z < b2_z) || (a1_z < b1_z && a2_z > b2_z));
/*     */     
/* 198 */     return (tx && ty && tz);
/*     */   }
/*     */ 
/*     */   
/*     */   public Point3f getMin(Point3f out) {
/* 203 */     out.set(this.minX, this.minY, this.minZ);
/* 204 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public Point3f getMax(Point3f out) {
/* 209 */     out.set(this.maxX, this.maxY, this.maxZ);
/* 210 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public Point3f getCenter(Point3f out) {
/* 215 */     out.set(this.minX + (this.maxX - this.minX) * 0.5F, this.minY + (this.maxY - this.minY) * 0.5F, this.minZ + (this.maxZ - this.minZ) * 0.5F);
/* 216 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector3f getSize(Vector3f out) {
/* 221 */     out.set(this.maxX - this.minX, this.maxY - this.minY, this.maxZ - this.minZ);
/* 222 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(Point3f p) {
/* 227 */     if (isEmpty()) {
/* 228 */       return false;
/*     */     }
/* 230 */     return (p.x >= this.minX && p.x <= this.maxX && p.y >= this.minY && p.y <= this.maxY && p.z >= this.minZ && p.z <= this.maxZ);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(Point3f p, float margin) {
/* 235 */     if (isEmpty()) {
/* 236 */       return false;
/*     */     }
/* 238 */     return (p.x >= this.minX - margin && p.x <= this.maxX + margin && p.y >= this.minY - margin && p.y <= this.maxY + margin && p.z >= this.minZ - margin && p.z <= this.maxZ + margin);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void translate(Tuple3f t) {
/* 244 */     this.minX += t.x;
/* 245 */     this.minY += t.y;
/* 246 */     this.minZ += t.z;
/* 247 */     this.maxX += t.x;
/* 248 */     this.maxY += t.y;
/* 249 */     this.maxZ += t.z;
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Matrix3f mat) {
/* 254 */     float heX = (this.maxX - this.minX) * 0.5F;
/* 255 */     float heY = (this.maxY - this.minY) * 0.5F;
/* 256 */     float heZ = (this.maxZ - this.minZ) * 0.5F;
/* 257 */     float cX = (this.minX + this.maxX) * 0.5F;
/* 258 */     float cY = (this.minY + this.maxY) * 0.5F;
/* 259 */     float cZ = (this.minZ + this.maxZ) * 0.5F;
/*     */     
/* 261 */     float rX = Math.abs(mat.m00) * heX + Math.abs(mat.m01) * heY + Math.abs(mat.m02) * heZ;
/* 262 */     float rY = Math.abs(mat.m10) * heX + Math.abs(mat.m11) * heY + Math.abs(mat.m12) * heZ;
/* 263 */     float rZ = Math.abs(mat.m20) * heX + Math.abs(mat.m21) * heY + Math.abs(mat.m22) * heZ;
/*     */     
/* 265 */     this.minX = cX - rX;
/* 266 */     this.minY = cY - rY;
/* 267 */     this.minZ = cZ - rZ;
/* 268 */     this.maxX = cX + rX;
/* 269 */     this.maxY = cY + rY;
/* 270 */     this.maxZ = cZ + rZ;
/*     */   }
/*     */ 
/*     */   
/*     */   public void transform(Transform tr) {
/* 275 */     translate((Tuple3f)tr.origin);
/* 276 */     transform(tr.basis);
/*     */   }
/*     */ 
/*     */   
/*     */   public void sweep(Vector3f vec) {
/* 281 */     if (vec.x > 0.0F) {
/* 282 */       this.maxX += vec.x;
/*     */     } else {
/* 284 */       this.minX += vec.x;
/*     */     } 
/* 286 */     if (vec.y > 0.0F) {
/* 287 */       this.maxY += vec.y;
/*     */     } else {
/* 289 */       this.minY += vec.y;
/*     */     } 
/* 291 */     if (vec.z > 0.0F) {
/* 292 */       this.maxZ += vec.z;
/*     */     } else {
/* 294 */       this.minZ += vec.z;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMinX() {
/* 304 */     return this.minX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMinY() {
/* 314 */     return this.minY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMinZ() {
/* 324 */     return this.minZ;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMaxX() {
/* 334 */     return this.maxX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMaxY() {
/* 344 */     return this.maxY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMaxZ() {
/* 354 */     return this.maxZ;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\collision\advanced\BoundingBox.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */