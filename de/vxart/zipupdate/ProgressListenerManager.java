/*     */ package de.vxart.zipupdate;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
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
/*     */ public class ProgressListenerManager
/*     */   implements ProgressListener, Iterable<ProgressListener>
/*     */ {
/*  34 */   private List<ProgressListener> listeners = new LinkedList<ProgressListener>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(ProgressListener listener) {
/*  39 */     this.listeners.add(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(ProgressListener listener) {
/*  44 */     this.listeners.remove(listener);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(String message) {
/*  49 */     for (ProgressListener listener : this.listeners)
/*     */     {
/*  51 */       listener.init(message);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(String message, int min, int max) {
/*  57 */     for (ProgressListener listener : this.listeners)
/*     */     {
/*  59 */       listener.init(message, min, max);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(int progress) {
/*  65 */     for (ProgressListener listener : this.listeners)
/*     */     {
/*  67 */       listener.update(progress);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void label(String label) {
/*  73 */     for (ProgressListener listener : this.listeners)
/*     */     {
/*  75 */       listener.label(label);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void finish() {
/*  81 */     for (ProgressListener listener : this.listeners)
/*     */     {
/*  83 */       listener.finish();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<ProgressListener> iterator() {
/*  93 */     return this.listeners.iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getProgress() {
/* 101 */     return ((ProgressListener)this.listeners.get(0)).getProgress();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/* 111 */     return this.listeners.size();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdate\ProgressListenerManager.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */