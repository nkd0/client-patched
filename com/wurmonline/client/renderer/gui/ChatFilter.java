/*    */ package com.wurmonline.client.renderer.gui;
/*    */ 
/*    */ import com.wurmonline.client.WurmClientBase;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.File;
/*    */ import java.io.FileReader;
/*    */ import java.io.IOException;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.regex.Pattern;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class ChatFilter
/*    */ {
/* 21 */   private final Map<Pattern, String> badWords = new HashMap<>();
/*    */ 
/*    */   
/*    */   ChatFilter() {
/* 25 */     loadFilter();
/*    */   }
/*    */ 
/*    */   
/*    */   private void loadFilter() {
/* 30 */     File f_words = WurmClientBase.getProfileManager().getWordFilterFile();
/*    */     
/* 32 */     BufferedReader br = null;
/*    */     
/*    */     try {
/* 35 */       br = new BufferedReader(new FileReader(f_words));
/*    */       
/* 37 */       String line = null;
/* 38 */       while ((line = br.readLine()) != null) {
/*    */         
/* 40 */         if (line.length() == 0) {
/*    */           continue;
/*    */         }
/* 43 */         char mark = line.charAt(0);
/* 44 */         int endMark = line.indexOf(mark, 1);
/*    */         
/* 46 */         if (endMark != -1 && (mark == '/' || mark == '"')) {
/*    */           
/* 48 */           String pattern = line.substring(1, endMark);
/* 49 */           String replace = line.substring(endMark + 1).trim();
/*    */           
/* 51 */           if (mark == '"')
/* 52 */             pattern = Pattern.quote(pattern); 
/* 53 */           this.badWords.put(Pattern.compile(pattern, 2), replace); continue;
/*    */         } 
/* 55 */         if (mark != '#')
/*    */         {
/* 57 */           System.out.println("Could not parse filter line '" + line + "'");
/*    */         }
/*    */       } 
/*    */       
/* 61 */       System.out.println("Word filter loaded: " + this.badWords.size());
/*    */     }
/* 63 */     catch (IOException e) {
/*    */       
/* 65 */       System.out.println("Could not load word filter.");
/* 66 */       e.printStackTrace();
/*    */     }
/*    */     finally {
/*    */       
/* 70 */       if (br != null) {
/*    */         
/*    */         try {
/* 73 */           br.close();
/*    */         }
/* 75 */         catch (IOException e) {
/*    */           
/* 77 */           e.printStackTrace();
/*    */         } 
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   String filter(String input) {
/* 88 */     for (Map.Entry<Pattern, String> entry : this.badWords.entrySet())
/*    */     {
/* 90 */       input = ((Pattern)entry.getKey()).matcher(input).replaceAll(entry.getValue());
/*    */     }
/* 92 */     return input;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\ChatFilter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */