/*     */ package com.wurmonline.client.renderer.backend;
/*     */ 
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import org.lwjgl.opengl.ARBOcclusionQuery;
/*     */ import org.lwjgl.opengl.GL15;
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
/*     */ public class Query
/*     */ {
/*  40 */   private int query = -1;
/*  41 */   private int result = -1;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean pending = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void finalize() throws Throwable {
/*  51 */     super.finalize();
/*  52 */     free();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void free() {
/*  60 */     if (this.query != -1)
/*     */     {
/*  62 */       if (GLHelper.occlusionQueries == GLHelper.GLSupport.CORE) {
/*     */         
/*  64 */         GL15.glDeleteQueries(this.query);
/*     */       }
/*  66 */       else if (GLHelper.occlusionQueries == GLHelper.GLSupport.EXT) {
/*     */         
/*  68 */         ARBOcclusionQuery.glDeleteQueriesARB(this.query);
/*     */       } 
/*     */     }
/*  71 */     this.query = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void beginSamples() {
/*  79 */     if (this.query == -1)
/*  80 */       generate(); 
/*  81 */     if (this.query != -1)
/*     */     {
/*  83 */       if (GLHelper.occlusionQueries == GLHelper.GLSupport.CORE) {
/*     */         
/*  85 */         GL15.glBeginQuery(35092, this.query);
/*     */       }
/*  87 */       else if (GLHelper.occlusionQueries == GLHelper.GLSupport.EXT) {
/*     */         
/*  89 */         ARBOcclusionQuery.glBeginQueryARB(35092, this.query);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void endSamples() {
/*  99 */     if (this.query != -1)
/*     */     {
/* 101 */       if (GLHelper.occlusionQueries == GLHelper.GLSupport.CORE) {
/*     */         
/* 103 */         GL15.glEndQuery(35092);
/*     */       }
/* 105 */       else if (GLHelper.occlusionQueries == GLHelper.GLSupport.EXT) {
/*     */         
/* 107 */         ARBOcclusionQuery.glEndQueryARB(35092);
/*     */       } 
/*     */     }
/* 110 */     this.pending = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isPending() {
/* 119 */     return this.pending;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getResult() {
/* 128 */     if (this.query != -1 && this.pending)
/*     */     {
/* 130 */       if (GL15.glGetQueryObjecti(this.query, 34919) > 0) {
/*     */         
/* 132 */         if (GLHelper.occlusionQueries == GLHelper.GLSupport.CORE) {
/*     */           
/* 134 */           this.result = GL15.glGetQueryObjecti(this.query, 34918);
/*     */         }
/* 136 */         else if (GLHelper.occlusionQueries == GLHelper.GLSupport.EXT) {
/*     */           
/* 138 */           this.result = ARBOcclusionQuery.glGetQueryObjectiARB(this.query, 34918);
/*     */         } 
/* 140 */         this.pending = false;
/*     */       } 
/*     */     }
/* 143 */     return this.result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void generate() {
/* 151 */     if (this.query != -1)
/*     */       return; 
/* 153 */     if (GLHelper.occlusionQueries == GLHelper.GLSupport.CORE) {
/*     */       
/* 155 */       this.query = GL15.glGenQueries();
/*     */     }
/* 157 */     else if (GLHelper.occlusionQueries == GLHelper.GLSupport.EXT) {
/*     */       
/* 159 */       this.query = ARBOcclusionQuery.glGenQueriesARB();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\Query.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */