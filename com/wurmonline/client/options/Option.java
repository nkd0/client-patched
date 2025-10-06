/*    */ package com.wurmonline.client.options;
/*    */ 
/*    */ import com.wurmonline.client.settings.Profile;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class Option
/*    */ {
/*    */   final String key;
/*    */   private final List<OptionChangeListener> listeners;
/*    */   
/*    */   Option(String aKey, Set<Option> aSet) {
/* 30 */     this.key = aKey;
/* 31 */     aSet.add(this);
/* 32 */     Options.allOptions.put(this.key, this);
/* 33 */     this.listeners = new ArrayList<>();
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean isDynamic() {
/* 38 */     return Options.isDynamic(this);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final void saveValue() {
/* 46 */     Profile.properties.setProperty(this.key, valueString());
/* 47 */     notifyListeners();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   final void loadValue() {
/* 55 */     setString(Profile.properties.getProperty(this.key));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   abstract String valueString();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   abstract void setString(String paramString);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final String toString() {
/* 77 */     return this.key + " = " + valueString();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void addListener(OptionChangeListener listener) {
/* 86 */     this.listeners.add(listener);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void notifyListeners() {
/* 94 */     for (OptionChangeListener listener : this.listeners)
/*    */     {
/* 96 */       listener.optionChanged(this);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\Option.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */