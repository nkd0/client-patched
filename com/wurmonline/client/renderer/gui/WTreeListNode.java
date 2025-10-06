/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.options.Options;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class WTreeListNode<T extends TreeListItem>
/*     */ {
/*     */   final T item;
/*     */   WTreeListNode<T> parentNode;
/*     */   int depth;
/*     */   final List<WTreeListNode<T>> children;
/*     */   private boolean isOpen;
/*     */   private boolean isSelected;
/*     */   private boolean isHovered;
/*     */   
/*     */   WTreeListNode(WTreeListNode<T> itemParent, T item) {
/*  26 */     this.item = item;
/*  27 */     this.children = new ArrayList<>();
/*     */     
/*  29 */     reparent(itemParent);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reparent(WTreeListNode<T> newParent) {
/*  40 */     this.parentNode = newParent;
/*     */     
/*  42 */     updateDepth();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void updateDepth() {
/*  50 */     this.depth = (this.parentNode != null) ? (this.parentNode.depth + 1) : 0;
/*     */     
/*  52 */     for (WTreeListNode<T> child : this.children)
/*     */     {
/*  54 */       child.updateDepth();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOpen(boolean isOpen) {
/*  60 */     if (this.item != null)
/*     */     {
/*  62 */       if (isOpen) {
/*  63 */         this.item.opening();
/*     */       } else {
/*  65 */         this.item.closing();
/*     */       }  } 
/*  67 */     this.isOpen = isOpen;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOpen() {
/*  72 */     return this.isOpen;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHovered(boolean isHovered) {
/*  77 */     this.isHovered = isHovered;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHovered() {
/*  82 */     return this.isHovered;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSelected(boolean isSelected) {
/*  87 */     this.isSelected = isSelected;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSelected() {
/*  92 */     return this.isSelected;
/*     */   }
/*     */ 
/*     */   
/*     */   public WTreeListNode<T> getParent() {
/*  97 */     return this.parentNode;
/*     */   }
/*     */ 
/*     */   
/*     */   void sortOn(final int aSortOn, final int order) {
/* 102 */     this.children.sort((Comparator)new Comparator<WTreeListNode<WTreeListNode<T>>>()
/*     */         {
/*     */           public int compare(WTreeListNode<T> o0, WTreeListNode<T> o1)
/*     */           {
/* 106 */             WTreeListNode<T> n0 = o0;
/* 107 */             WTreeListNode<T> n1 = o1;
/* 108 */             return n0.item.compareTo((TreeListItem)n1.item, aSortOn) * order;
/*     */           }
/*     */         });
/*     */     
/* 112 */     orderChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   void orderChanged() {
/* 117 */     if (this.item != null) {
/* 118 */       this.item.orderChanged();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 124 */     if (Options.USE_DEV_DEBUG)
/*     */     {
/* 126 */       return "Node for " + this.item + " with " + this.children.size() + " children\n\tparent " + this.parentNode;
/*     */     }
/*     */     
/* 129 */     return super.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChildrenSelected(boolean selected, boolean recursive) {
/* 134 */     if (this.children == null || this.children.isEmpty()) {
/*     */       return;
/*     */     }
/* 137 */     for (WTreeListNode<T> child : this.children) {
/*     */       
/* 139 */       child.setSelected(selected);
/* 140 */       if (recursive)
/* 141 */         child.setChildrenSelected(selected, recursive); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WTreeListNode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */