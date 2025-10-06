/*     */ package com.wurmonline.client.renderer.model.collada.importer;
/*     */ 
/*     */ import com.wurmonline.math.FastMath;
/*     */ import java.io.Externalizable;
/*     */ import java.io.IOException;
/*     */ import java.io.ObjectInput;
/*     */ import java.io.ObjectOutput;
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
/*     */ public final class ColorRGBA
/*     */   implements Externalizable, Cloneable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*  26 */   public static final ColorRGBA BLACK_RGBA = new ColorRGBA(0.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  30 */   public static final ColorRGBA WHITE_RGBA = new ColorRGBA(1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  34 */   public static final ColorRGBA DARK_GRAY_RGBA = new ColorRGBA(0.2F, 0.2F, 0.2F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  38 */   public static final ColorRGBA GRAY_RGBA = new ColorRGBA(0.5F, 0.5F, 0.5F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  42 */   public static final ColorRGBA LIGHT_GRAY_RGBA = new ColorRGBA(0.8F, 0.8F, 0.8F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  46 */   public static final ColorRGBA RED_RGBA = new ColorRGBA(1.0F, 0.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  50 */   public static final ColorRGBA GREEN_RGBA = new ColorRGBA(0.0F, 1.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  54 */   public static final ColorRGBA BLUE_RGBA = new ColorRGBA(0.0F, 0.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  58 */   public static final ColorRGBA YELLOW_RGBA = new ColorRGBA(1.0F, 1.0F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  62 */   public static final ColorRGBA MAGENTA_RGBA = new ColorRGBA(1.0F, 0.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  66 */   public static final ColorRGBA CYAN_RGBA = new ColorRGBA(0.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  70 */   public static final ColorRGBA ORANGE_RGBA = new ColorRGBA(0.9843137F, 0.50980395F, 0.0F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  74 */   public static final ColorRGBA BROWN_RGBA = new ColorRGBA(0.25490198F, 0.15686275F, 0.09803922F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*  78 */   public static final ColorRGBA PINK_RGBA = new ColorRGBA(1.0F, 0.68F, 0.68F, 1.0F);
/*     */ 
/*     */ 
/*     */   
/*     */   private float r;
/*     */ 
/*     */ 
/*     */   
/*     */   private float g;
/*     */ 
/*     */ 
/*     */   
/*     */   private float b;
/*     */ 
/*     */ 
/*     */   
/*     */   private float a;
/*     */ 
/*     */   
/*  97 */   private float[] rgbaArray = new float[4];
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ColorRGBA() {
/* 105 */     this.r = 1.0F;
/* 106 */     this.g = 1.0F;
/* 107 */     this.b = 1.0F;
/* 108 */     this.a = 1.0F;
/*     */   }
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
/*     */   public ColorRGBA(float r, float g, float b, float a) {
/* 126 */     this.r = r;
/* 127 */     this.g = g;
/* 128 */     this.b = b;
/* 129 */     this.a = a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ColorRGBA(ColorRGBA rgba) {
/* 141 */     this.a = rgba.a;
/* 142 */     this.r = rgba.r;
/* 143 */     this.g = rgba.g;
/* 144 */     this.b = rgba.b;
/*     */   }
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
/*     */   public void set(float r, float g, float b, float a) {
/* 163 */     this.r = r;
/* 164 */     this.g = g;
/* 165 */     this.b = b;
/* 166 */     this.a = a;
/*     */   }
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
/*     */   public ColorRGBA set(ColorRGBA rgba) {
/* 179 */     if (rgba == null) {
/*     */       
/* 181 */       this.r = 0.0F;
/* 182 */       this.g = 0.0F;
/* 183 */       this.b = 0.0F;
/* 184 */       this.a = 0.0F;
/*     */     }
/*     */     else {
/*     */       
/* 188 */       this.r = rgba.r;
/* 189 */       this.g = rgba.g;
/* 190 */       this.b = rgba.b;
/* 191 */       this.a = rgba.a;
/*     */     } 
/* 193 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void clamp() {
/* 203 */     if (this.r < 0.0F) {
/*     */       
/* 205 */       this.r = 0.0F;
/*     */     }
/* 207 */     else if (this.r > 1.0F) {
/*     */       
/* 209 */       this.r = 1.0F;
/*     */     } 
/*     */     
/* 212 */     if (this.g < 0.0F) {
/*     */       
/* 214 */       this.g = 0.0F;
/*     */     }
/* 216 */     else if (this.g > 1.0F) {
/*     */       
/* 218 */       this.g = 1.0F;
/*     */     } 
/*     */     
/* 221 */     if (this.b < 0.0F) {
/*     */       
/* 223 */       this.b = 0.0F;
/*     */     }
/* 225 */     else if (this.b > 1.0F) {
/*     */       
/* 227 */       this.b = 1.0F;
/*     */     } 
/*     */     
/* 230 */     if (this.a < 0.0F) {
/*     */       
/* 232 */       this.a = 0.0F;
/*     */     }
/* 234 */     else if (this.a > 1.0F) {
/*     */       
/* 236 */       this.a = 1.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] getColorArray() {
/* 248 */     this.rgbaArray[0] = this.r;
/* 249 */     this.rgbaArray[1] = this.g;
/* 250 */     this.rgbaArray[2] = this.b;
/* 251 */     this.rgbaArray[3] = this.a;
/*     */     
/* 253 */     return this.rgbaArray;
/*     */   }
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
/*     */   public float[] getColorArray(float[] store) {
/* 266 */     store[0] = this.r;
/* 267 */     store[1] = this.g;
/* 268 */     store[2] = this.b;
/* 269 */     store[3] = this.a;
/* 270 */     return store;
/*     */   }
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
/*     */   public void interpolate(ColorRGBA finalColor, float changeAmnt) {
/* 284 */     this.r = (1.0F - changeAmnt) * this.r + changeAmnt * finalColor.r;
/* 285 */     this.g = (1.0F - changeAmnt) * this.g + changeAmnt * finalColor.g;
/* 286 */     this.b = (1.0F - changeAmnt) * this.b + changeAmnt * finalColor.b;
/* 287 */     this.a = (1.0F - changeAmnt) * this.a + changeAmnt * finalColor.a;
/*     */   }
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
/*     */   public void interpolate(ColorRGBA beginColor, ColorRGBA finalColor, float changeAmnt) {
/* 303 */     this.r = (1.0F - changeAmnt) * beginColor.r + changeAmnt * finalColor.r;
/* 304 */     this.g = (1.0F - changeAmnt) * beginColor.g + changeAmnt * finalColor.g;
/* 305 */     this.b = (1.0F - changeAmnt) * beginColor.b + changeAmnt * finalColor.b;
/* 306 */     this.a = (1.0F - changeAmnt) * beginColor.a + changeAmnt * finalColor.a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ColorRGBA randomColor() {
/* 317 */     ColorRGBA rVal = new ColorRGBA(0.0F, 0.0F, 0.0F, 1.0F);
/* 318 */     rVal.r = FastMath.nextRandomFloat();
/* 319 */     rVal.g = FastMath.nextRandomFloat();
/* 320 */     rVal.b = FastMath.nextRandomFloat();
/* 321 */     rVal.clamp();
/* 322 */     return rVal;
/*     */   }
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
/*     */   public ColorRGBA mult(ColorRGBA c) {
/* 335 */     return new ColorRGBA(c.r * this.r, c.g * this.g, c.b * this.b, c.a * this.a);
/*     */   }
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
/*     */   public ColorRGBA multLocal(float scalar) {
/* 348 */     this.r *= scalar;
/* 349 */     this.g *= scalar;
/* 350 */     this.b *= scalar;
/* 351 */     this.a *= scalar;
/* 352 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ColorRGBA add(ColorRGBA c) {
/* 364 */     return new ColorRGBA(c.r + this.r, c.g + this.g, c.b + this.b, c.a + this.a);
/*     */   }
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
/*     */   public ColorRGBA addLocal(ColorRGBA c) {
/* 377 */     set(c.r + this.r, c.g + this.g, c.b + this.b, c.a + this.a);
/* 378 */     return this;
/*     */   }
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
/*     */   public String toString() {
/* 393 */     return "[R=" + this.r + ", G=" + this.g + ", B=" + this.b + ", A=" + this.a + "]";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ColorRGBA clone() {
/*     */     try {
/* 401 */       return (ColorRGBA)super.clone();
/*     */     }
/* 403 */     catch (CloneNotSupportedException e) {
/*     */       
/* 405 */       throw new AssertionError();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] toArray(float[] floats) {
/* 418 */     if (floats == null)
/*     */     {
/* 420 */       floats = new float[4];
/*     */     }
/* 422 */     floats[0] = this.r;
/* 423 */     floats[1] = this.g;
/* 424 */     floats[2] = this.b;
/* 425 */     floats[3] = this.a;
/* 426 */     return floats;
/*     */   }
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
/*     */   public boolean equals(Object o) {
/* 440 */     if (!(o instanceof ColorRGBA))
/*     */     {
/* 442 */       return false;
/*     */     }
/*     */     
/* 445 */     if (this == o)
/*     */     {
/* 447 */       return true;
/*     */     }
/*     */     
/* 450 */     ColorRGBA comp = (ColorRGBA)o;
/* 451 */     if (Float.compare(this.r, comp.r) != 0)
/* 452 */       return false; 
/* 453 */     if (Float.compare(this.g, comp.g) != 0)
/* 454 */       return false; 
/* 455 */     if (Float.compare(this.b, comp.b) != 0)
/* 456 */       return false; 
/* 457 */     if (Float.compare(this.a, comp.a) != 0)
/* 458 */       return false; 
/* 459 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 471 */     int hash = 37;
/* 472 */     hash += 37 * hash + Float.floatToIntBits(this.r);
/* 473 */     hash += 37 * hash + Float.floatToIntBits(this.g);
/* 474 */     hash += 37 * hash + Float.floatToIntBits(this.b);
/* 475 */     hash += 37 * hash + Float.floatToIntBits(this.a);
/* 476 */     return hash;
/*     */   }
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
/*     */   public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
/* 491 */     this.r = in.readFloat();
/* 492 */     this.g = in.readFloat();
/* 493 */     this.b = in.readFloat();
/* 494 */     this.a = in.readFloat();
/*     */   }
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
/*     */   public void writeExternal(ObjectOutput out) throws IOException {
/* 508 */     out.writeFloat(this.r);
/* 509 */     out.writeFloat(this.g);
/* 510 */     out.writeFloat(this.b);
/* 511 */     out.writeFloat(this.a);
/*     */   }
/*     */ 
/*     */   
/*     */   public Class<? extends ColorRGBA> getClassTag() {
/* 516 */     return (Class)getClass();
/*     */   }
/*     */ 
/*     */   
/*     */   public int asIntARGB() {
/* 521 */     int argb = ((int)(this.a * 255.0F) & 0xFF) << 24 | ((int)(this.r * 255.0F) & 0xFF) << 16 | ((int)(this.g * 255.0F) & 0xFF) << 8 | (int)(this.b * 255.0F) & 0xFF;
/*     */     
/* 523 */     return argb;
/*     */   }
/*     */ 
/*     */   
/*     */   public int asIntRGBA() {
/* 528 */     int rgba = ((int)(this.r * 255.0F) & 0xFF) << 24 | ((int)(this.g * 255.0F) & 0xFF) << 16 | ((int)(this.b * 255.0F) & 0xFF) << 8 | (int)(this.a * 255.0F) & 0xFF;
/*     */     
/* 530 */     return rgba;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromIntARGB(int color) {
/* 535 */     this.a = ((byte)(color >> 24) & 0xFF) / 255.0F;
/* 536 */     this.r = ((byte)(color >> 16) & 0xFF) / 255.0F;
/* 537 */     this.g = ((byte)(color >> 8) & 0xFF) / 255.0F;
/* 538 */     this.b = ((byte)color & 0xFF) / 255.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void fromIntRGBA(int color) {
/* 543 */     this.r = ((byte)(color >> 24) & 0xFF) / 255.0F;
/* 544 */     this.g = ((byte)(color >> 16) & 0xFF) / 255.0F;
/* 545 */     this.b = ((byte)(color >> 8) & 0xFF) / 255.0F;
/* 546 */     this.a = ((byte)color & 0xFF) / 255.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getR() {
/* 556 */     return this.r;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setR(float aR) {
/* 567 */     this.r = aR;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getG() {
/* 577 */     return this.g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setG(float aG) {
/* 588 */     this.g = aG;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getB() {
/* 598 */     return this.b;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setB(float aB) {
/* 609 */     this.b = aB;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getA() {
/* 619 */     return this.a;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setA(float aA) {
/* 630 */     this.a = aA;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\model\collada\importer\ColorRGBA.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */