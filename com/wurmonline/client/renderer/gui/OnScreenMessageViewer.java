/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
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
/*     */ public class OnScreenMessageViewer
/*     */ {
/*  19 */   private final List<OnScreenMessage> messageList = new ArrayList<>();
/*     */   
/*     */   private long lastTime;
/*     */   
/*     */   public void prepareRender(TextFont headerText, int width, int height) {
/*  24 */     long now = System.currentTimeMillis();
/*  25 */     if (!this.messageList.isEmpty()) {
/*     */       
/*  27 */       long delta = now - this.lastTime;
/*  28 */       float timeToAdd = (float)delta / 1000.0F;
/*     */       
/*  30 */       for (int i = 0; i < this.messageList.size(); i++) {
/*     */         
/*  32 */         OnScreenMessage currentMessage = this.messageList.get(i);
/*     */         
/*  34 */         int x = (width - headerText.getWidth(currentMessage.getMessage())) / 2;
/*  35 */         int y = calculateMessageYPosition(i, height, headerText);
/*     */         
/*  37 */         currentMessage.prepareRender(timeToAdd, x, y);
/*     */       } 
/*     */ 
/*     */       
/*  41 */       for (Iterator<OnScreenMessage> iterator = this.messageList.iterator(); iterator.hasNext(); ) {
/*     */         
/*  43 */         OnScreenMessage currentMessage = iterator.next();
/*     */         
/*  45 */         if (!currentMessage.getShowMessage())
/*     */         {
/*  47 */           iterator.remove();
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     this.lastTime = System.currentTimeMillis();
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Queue queue, TextFont headerText) {
/*  57 */     for (int i = 0; i < this.messageList.size(); i++)
/*     */     {
/*  59 */       ((OnScreenMessage)this.messageList.get(i)).render(queue, headerText);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void addMessage(String message, float r, float g, float b, TextFont headerText, int width, int height, byte onScreenType) {
/*  65 */     if (addOnScreenMessageCheck(onScreenType)) {
/*     */       
/*  67 */       int x = (width - headerText.getWidth(message)) / 2;
/*  68 */       int y = calculateMessageYPosition(this.messageList.size(), height, headerText);
/*     */       
/*  70 */       this.messageList.add(new OnScreenMessage(message, x, y, r, g, b));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int calculateMessageYPosition(int numberInList, int height, TextFont headerText) {
/*  76 */     return height / 4 + numberInList * headerText.getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean addOnScreenMessageCheck(byte onScreenType) {
/*  82 */     if (onScreenType == 1)
/*     */     {
/*  84 */       return true;
/*     */     }
/*     */ 
/*     */     
/*  88 */     if (onScreenType == 2)
/*     */     {
/*  90 */       if (Options.hideOnScreenInfoMessages.value())
/*     */       {
/*  92 */         return false;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*  97 */     if (onScreenType == 3)
/*     */     {
/*  99 */       if (Options.hideOnScreenFailMessages.value())
/*     */       {
/* 101 */         return false;
/*     */       }
/*     */     }
/*     */ 
/*     */     
/* 106 */     if (onScreenType == 4)
/*     */     {
/* 108 */       if (Options.hideOnScreenHostileMessages.value())
/*     */       {
/* 110 */         return false;
/*     */       }
/*     */     }
/*     */     
/* 114 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\OnScreenMessageViewer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */