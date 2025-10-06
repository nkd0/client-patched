/*     */ package com.github.memo33.jsquish;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ final class Matrix
/*     */ {
/*     */   private static final float FLT_EPSILON = 1.0E-5F;
/*  36 */   private float[] values = new float[6];
/*     */ 
/*     */   
/*     */   Matrix() {}
/*     */   
/*     */   Matrix(float a) {
/*  42 */     for (int i = 0; i < 6; i++)
/*  43 */       this.values[i] = a; 
/*     */   }
/*     */   
/*     */   float get(int index) {
/*  47 */     return this.values[index];
/*     */   }
/*     */   
/*     */   static Matrix computeWeightedCovariance(ColourSet m_colours, Matrix covariance) {
/*  51 */     int count = m_colours.getCount();
/*  52 */     Vec[] points = m_colours.getPoints();
/*  53 */     float[] weights = m_colours.getWeights();
/*     */     
/*  55 */     Vec centroid = new Vec();
/*  56 */     Vec a = new Vec();
/*  57 */     Vec b = new Vec();
/*     */ 
/*     */     
/*  60 */     float total = 0.0F;
/*  61 */     for (int i = 0; i < count; i++) {
/*  62 */       total += weights[i];
/*  63 */       centroid.add(a.set(points[i]).mul(weights[i]));
/*     */     } 
/*  65 */     centroid.div(total);
/*     */ 
/*     */     
/*  68 */     if (covariance == null) {
/*  69 */       covariance = new Matrix();
/*     */     } else {
/*  71 */       Arrays.fill(covariance.values, 0.0F);
/*     */     } 
/*  73 */     float[] values = covariance.values;
/*     */     
/*  75 */     for (int j = 0; j < count; j++) {
/*  76 */       a.set(points[j]).sub(centroid);
/*  77 */       b.set(a).mul(weights[j]);
/*     */       
/*  79 */       values[0] = values[0] + a.x() * b.x();
/*  80 */       values[1] = values[1] + a.x() * b.y();
/*  81 */       values[2] = values[2] + a.x() * b.z();
/*  82 */       values[3] = values[3] + a.y() * b.y();
/*  83 */       values[4] = values[4] + a.y() * b.z();
/*  84 */       values[5] = values[5] + a.z() * b.z();
/*     */     } 
/*     */ 
/*     */     
/*  88 */     return covariance;
/*     */   }
/*     */   
/*     */   private static Vec getMultiplicity1Evector(Matrix matrix, float evalue) {
/*  92 */     float[] values = matrix.values;
/*     */ 
/*     */     
/*  95 */     float[] m = {
/*  96 */         values[0] - evalue, 
/*  97 */         values[1], 
/*  98 */         values[2], 
/*  99 */         values[3] - evalue, 
/* 100 */         values[4], 
/* 101 */         values[5] - evalue
/*     */       };
/*     */ 
/*     */     
/* 105 */     float[] u = {
/* 106 */         m[3] * m[5] - m[4] * m[4], 
/* 107 */         m[2] * m[4] - m[1] * m[5], 
/* 108 */         m[1] * m[4] - m[2] * m[3], 
/* 109 */         m[0] * m[5] - m[2] * m[2], 
/* 110 */         m[1] * m[2] - m[4] * m[0], 
/* 111 */         m[0] * m[3] - m[1] * m[1]
/*     */       };
/*     */ 
/*     */     
/* 115 */     float mc = Math.abs(u[0]);
/* 116 */     int mi = 0;
/* 117 */     for (int i = 1; i < 6; i++) {
/* 118 */       float c = Math.abs(u[i]);
/* 119 */       if (c > mc) {
/* 120 */         mc = c;
/* 121 */         mi = i;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 126 */     switch (mi) {
/*     */       case 0:
/* 128 */         return new Vec(u[0], u[1], u[2]);
/*     */       case 1:
/*     */       case 3:
/* 131 */         return new Vec(u[1], u[3], u[4]);
/*     */     } 
/* 133 */     return new Vec(u[2], u[4], u[5]);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vec getMultiplicity2Evector(Matrix matrix, float evalue) {
/* 138 */     float[] values = matrix.values;
/*     */ 
/*     */     
/* 141 */     float[] m = {
/* 142 */         values[0] - evalue, 
/* 143 */         values[1], 
/* 144 */         values[2], 
/* 145 */         values[3] - evalue, 
/* 146 */         values[4], 
/* 147 */         values[5] - evalue
/*     */       };
/*     */ 
/*     */     
/* 151 */     float mc = Math.abs(m[0]);
/* 152 */     int mi = 0;
/* 153 */     for (int i = 1; i < 6; i++) {
/* 154 */       float c = Math.abs(m[i]);
/* 155 */       if (c > mc) {
/* 156 */         mc = c;
/* 157 */         mi = i;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 162 */     switch (mi) {
/*     */       case 0:
/*     */       case 1:
/* 165 */         return new Vec(-m[1], m[0], 0.0F);
/*     */       case 2:
/* 167 */         return new Vec(m[2], 0.0F, -m[0]);
/*     */       case 3:
/*     */       case 4:
/* 170 */         return new Vec(0.0F, -m[4], m[3]);
/*     */     } 
/* 172 */     return new Vec(0.0F, -m[5], m[4]);
/*     */   }
/*     */ 
/*     */   
/*     */   static Vec computePrincipleComponent(Matrix matrix) {
/* 177 */     float rt, m[] = matrix.values;
/*     */ 
/*     */     
/* 180 */     float c0 = m[0] * m[3] * m[5] + 
/* 181 */       2.0F * m[1] * m[2] * m[4] - 
/* 182 */       m[0] * m[4] * m[4] - 
/* 183 */       m[3] * m[2] * m[2] - 
/* 184 */       m[5] * m[1] * m[1];
/* 185 */     float c1 = m[0] * m[3] + m[0] * m[5] + m[3] * m[5] - 
/* 186 */       m[1] * m[1] - m[2] * m[2] - m[4] * m[4];
/* 187 */     float c2 = m[0] + m[3] + m[5];
/*     */ 
/*     */     
/* 190 */     float a = c1 - 0.33333334F * c2 * c2;
/* 191 */     float b = -0.074074075F * c2 * c2 * c2 + 0.33333334F * c1 * c2 - c0;
/*     */ 
/*     */     
/* 194 */     float Q = 0.25F * b * b + 0.037037037F * a * a * a;
/*     */ 
/*     */     
/* 197 */     if (1.0E-5F < Q)
/*     */     {
/* 199 */       return new Vec(1.0F); } 
/* 200 */     if (Q < -1.0E-5F) {
/*     */       
/* 202 */       float theta = (float)Math.atan2(Math.sqrt(-Q), (-0.5F * b));
/* 203 */       float rho = (float)Math.sqrt((0.25F * b * b - Q));
/*     */       
/* 205 */       float f1 = (float)Math.pow(rho, 0.3333333432674408D);
/* 206 */       float ct = (float)Math.cos((theta / 3.0F));
/* 207 */       float st = (float)Math.sin((theta / 3.0F));
/*     */       
/* 209 */       float f2 = 0.33333334F * c2 + 2.0F * f1 * ct;
/* 210 */       float f3 = 0.33333334F * c2 - f1 * (ct + (float)Math.sqrt(3.0D) * st);
/* 211 */       float l3 = 0.33333334F * c2 - f1 * (ct - (float)Math.sqrt(3.0D) * st);
/*     */ 
/*     */       
/* 214 */       if (Math.abs(f3) > Math.abs(f2))
/* 215 */         f2 = f3; 
/* 216 */       if (Math.abs(l3) > Math.abs(f2)) {
/* 217 */         f2 = l3;
/*     */       }
/*     */       
/* 220 */       return getMultiplicity1Evector(matrix, f2);
/*     */     } 
/*     */ 
/*     */     
/* 224 */     if (b < 0.0F) {
/* 225 */       rt = (float)-Math.pow((-0.5F * b), 0.3333333432674408D);
/*     */     } else {
/* 227 */       rt = (float)Math.pow((0.5F * b), 0.3333333432674408D);
/*     */     } 
/* 229 */     float l1 = 0.33333334F * c2 + rt;
/* 230 */     float l2 = 0.33333334F * c2 - 2.0F * rt;
/*     */ 
/*     */     
/* 233 */     if (Math.abs(l1) > Math.abs(l2)) {
/* 234 */       return getMultiplicity2Evector(matrix, l1);
/*     */     }
/* 236 */     return getMultiplicity1Evector(matrix, l2);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\github\memo33\jsquish\Matrix.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */