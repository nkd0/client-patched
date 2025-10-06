/*     */ package com.wurmonline.client.renderer.gui.maps;
/*     */ 
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MapAnnotationGroup
/*     */ {
/*     */   private boolean isEnabled = false;
/*     */   private final List<MapAnnotation> annotationList;
/*     */   
/*     */   public MapAnnotationGroup(boolean isEnabled) {
/*  16 */     this.isEnabled = isEnabled;
/*  17 */     this.annotationList = new ArrayList<>();
/*     */   }
/*     */ 
/*     */   
/*     */   public void addAnnotation(long id, String name, int x, int y, byte iconId) {
/*  22 */     if (!containsId(id))
/*     */     {
/*  24 */       this.annotationList.add(new MapAnnotation(id, "AnnotationIcon" + iconId, name, x, y));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addAnnotation(MapAnnotation annotation) {
/*  30 */     if (!containsId(annotation.getId()))
/*     */     {
/*  32 */       this.annotationList.add(annotation);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeAnnotation(long id) {
/*  38 */     int indexToremove = -1;
/*     */     
/*  40 */     for (int i = 0; i < this.annotationList.size(); i++) {
/*     */       
/*  42 */       if (((MapAnnotation)this.annotationList.get(i)).getId() == id)
/*     */       {
/*  44 */         indexToremove = i;
/*     */       }
/*     */     } 
/*     */     
/*  48 */     if (indexToremove != -1)
/*     */     {
/*  50 */       this.annotationList.remove(indexToremove);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public long getAnnotationId(int xMouse, int yMouse) {
/*  56 */     MapAnnotation annotation = getHoveringAnnotation(xMouse, yMouse);
/*     */     
/*  58 */     if (annotation != null)
/*     */     {
/*  60 */       return annotation.getId();
/*     */     }
/*     */     
/*  63 */     return -1L;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean containsId(long id) {
/*  68 */     for (int i = 0; i < this.annotationList.size(); i++) {
/*     */       
/*  70 */       if (((MapAnnotation)this.annotationList.get(i)).getId() == id)
/*     */       {
/*  72 */         return true;
/*     */       }
/*     */     } 
/*  75 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHoveringAnnotation(int xMouse, int yMouse) {
/*  80 */     if (this.isEnabled)
/*     */     {
/*  82 */       for (int i = 0; i < this.annotationList.size(); i++) {
/*     */         
/*  84 */         if (((MapAnnotation)this.annotationList.get(i)).isHoveringAnnotation(xMouse, yMouse))
/*     */         {
/*  86 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/*  90 */     return false;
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
/*     */   private MapAnnotation getHoveringAnnotation(int xMouse, int yMouse) {
/* 102 */     if (this.isEnabled)
/*     */     {
/* 104 */       for (int i = 0; i < this.annotationList.size(); i++) {
/*     */         
/* 106 */         if (((MapAnnotation)this.annotationList.get(i)).isHoveringAnnotation(xMouse, yMouse))
/*     */         {
/* 108 */           return this.annotationList.get(i);
/*     */         }
/*     */       } 
/*     */     }
/* 112 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 117 */     if (this.isEnabled)
/*     */     {
/* 119 */       for (int i = 0; i < this.annotationList.size(); i++) {
/*     */         
/* 121 */         if (((MapAnnotation)this.annotationList.get(i)).isHoveringAnnotation(xMouse, yMouse))
/*     */         {
/* 123 */           ((MapAnnotation)this.annotationList.get(i)).pick(pickData);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void gameTick(int windowX, int windowY, int offsetX, int offsetY, float scale) {
/* 131 */     if (this.isEnabled)
/*     */     {
/* 133 */       for (int i = 0; i < this.annotationList.size(); i++)
/*     */       {
/* 135 */         ((MapAnnotation)this.annotationList.get(i)).gameTick(windowX, windowY, offsetX, offsetY, scale);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue) {
/* 142 */     if (this.isEnabled)
/*     */     {
/* 144 */       for (int i = 0; i < this.annotationList.size(); i++)
/*     */       {
/* 146 */         ((MapAnnotation)this.annotationList.get(i)).render(queue);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsEnabled(boolean isEnabled) {
/* 153 */     this.isEnabled = isEnabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getIsEnabled() {
/* 158 */     return this.isEnabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void reset() {
/* 163 */     this.annotationList.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\maps\MapAnnotationGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */