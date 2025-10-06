/*     */ package com.wurmonline.client.renderer.cell;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ final class LimboCell
/*     */   extends Cell
/*     */ {
/*     */   LimboCell(World world) {
/*  24 */     super(world, 0, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void addAllRenderables(List<CellRenderable> renderables) {
/*  33 */     for (CellRenderable renderable : renderables)
/*     */     {
/*  35 */       addRenderable(renderable);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void addAllStructures(List<StructureData> structures) {
/*  45 */     for (StructureData structure : structures)
/*     */     {
/*  47 */       addStructure(structure);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void dump(CellRenderer renderer) {
/*  67 */     tick();
/*  68 */     List<CellRenderable> tmp1 = this.mobileRenderables;
/*  69 */     List<CellRenderable> tmp2 = this.staticRenderables;
/*  70 */     List<CellRenderable> tmp3 = this.renderablesToAdd;
/*  71 */     List<StructureData> tmp4 = this.staticStructures;
/*  72 */     List<StructureData> tmp5 = this.mobileStructures;
/*  73 */     List<StructureData> tmp6 = this.structuresToAdd;
/*  74 */     List<CellRenderable> tmp7 = this.staticAnimatedRenderables;
/*     */     
/*  76 */     this.mobileRenderables = new ArrayList<>();
/*  77 */     this.staticRenderables = new ArrayList<>();
/*  78 */     this.staticAnimatedRenderables = new ArrayList<>();
/*  79 */     this.renderablesToAdd = new ArrayList<>();
/*     */     
/*  81 */     this.staticStructures = new ArrayList<>();
/*  82 */     this.mobileStructures = new ArrayList<>();
/*  83 */     this.structuresToAdd = new ArrayList<>();
/*     */ 
/*     */     
/*  86 */     for (CellRenderable renderable : tmp1)
/*     */     {
/*  88 */       renderer.addRenderable(renderable);
/*     */     }
/*     */     
/*  91 */     for (CellRenderable renderable : tmp2)
/*     */     {
/*  93 */       renderer.addRenderable(renderable);
/*     */     }
/*     */     
/*  96 */     for (CellRenderable renderable : tmp3)
/*     */     {
/*  98 */       renderer.addRenderable(renderable);
/*     */     }
/*     */     
/* 101 */     for (StructureData structure : tmp4)
/*     */     {
/* 103 */       renderer.addStructure(structure);
/*     */     }
/*     */     
/* 106 */     for (StructureData structure : tmp5)
/*     */     {
/* 108 */       renderer.addStructure(structure);
/*     */     }
/*     */     
/* 111 */     for (StructureData structure : tmp6)
/*     */     {
/* 113 */       renderer.addStructure(structure);
/*     */     }
/*     */     
/* 116 */     for (CellRenderable renderable : tmp7)
/*     */     {
/* 118 */       renderer.addRenderable(renderable);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doCleanup() {
/* 128 */     if (!this.renderablesToRemove.isEmpty())
/*     */     {
/* 130 */       for (Iterator<CellRenderable> it = this.renderablesToRemove.iterator(); it.hasNext(); ) {
/*     */         
/* 132 */         CellRenderable renderable = it.next();
/* 133 */         this.staticAnimatedRenderables.remove(renderable);
/* 134 */         this.staticRenderables.remove(renderable);
/* 135 */         this.mobileRenderables.remove(renderable);
/* 136 */         it.remove();
/*     */       } 
/*     */     }
/*     */     
/* 140 */     if (!this.structuresToRemove.isEmpty())
/*     */     {
/* 142 */       for (Iterator<StructureData> it = this.structuresToRemove.iterator(); it.hasNext(); ) {
/*     */         
/* 144 */         StructureData structure = it.next();
/* 145 */         if (structure.isLoaded()) {
/*     */           
/* 147 */           this.staticStructures.remove(structure);
/* 148 */           this.mobileStructures.remove(structure);
/* 149 */           it.remove();
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean updateTrees() {
/* 158 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 164 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 166 */       return "[Limbo]";
/*     */     }
/* 168 */     return super.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\cell\LimboCell.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */