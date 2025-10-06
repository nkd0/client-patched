/*    */ package com.wurmonline.client.renderer.backend;
/*    */ 
/*    */ import com.wurmonline.client.util.GLHelper;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.ConcurrentHashMap;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GLPooler
/*    */ {
/* 12 */   private static Map<Long, ArrayList<UniformBuffer>> freeUBOs = new ConcurrentHashMap<>();
/* 13 */   private static Map<Long, ArrayList<UniformBuffer>> usedUBOs = new ConcurrentHashMap<>();
/*    */ 
/*    */   
/*    */   public static UniformBuffer getUBO() {
/* 17 */     long thread = Thread.currentThread().getId();
/*    */     
/* 19 */     UniformBuffer ubo = null;
/*    */     
/* 21 */     ArrayList<UniformBuffer> freeList = freeUBOs.get(Long.valueOf(thread));
/* 22 */     ArrayList<UniformBuffer> usedList = usedUBOs.get(Long.valueOf(thread));
/*    */     
/* 24 */     if (freeList == null) {
/*    */       
/* 26 */       freeList = new ArrayList<>();
/* 27 */       usedList = new ArrayList<>();
/*    */       
/* 29 */       freeUBOs.put(Long.valueOf(thread), freeList);
/* 30 */       usedUBOs.put(Long.valueOf(thread), usedList);
/*    */     } 
/*    */     
/* 33 */     if (freeList.size() > 0) {
/*    */       
/* 35 */       ubo = freeList.remove(0);
/*    */     }
/*    */     else {
/*    */       
/* 39 */       ubo = new UniformBuffer(GLHelper.getMaxInstances() * 50);
/*    */     } 
/* 41 */     usedList.add(ubo);
/*    */     
/* 43 */     return ubo;
/*    */   }
/*    */ 
/*    */   
/*    */   public static void clear() {
/* 48 */     for (Long thread : freeUBOs.keySet()) {
/*    */       
/* 50 */       ArrayList<UniformBuffer> freeList = freeUBOs.get(thread);
/* 51 */       ArrayList<UniformBuffer> usedList = usedUBOs.get(thread);
/*    */       
/* 53 */       freeList.addAll(usedList);
/* 54 */       usedList.clear();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\backend\GLPooler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */