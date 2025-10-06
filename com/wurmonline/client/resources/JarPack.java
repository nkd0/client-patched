/*    */ package com.wurmonline.client.resources;
/*    */ 
/*    */ import com.wurmonline.client.game.World;
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.Enumeration;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.jar.Attributes;
/*    */ import java.util.jar.JarEntry;
/*    */ import java.util.jar.JarFile;
/*    */ import java.util.jar.Manifest;
/*    */ 
/*    */ 
/*    */ 
/*    */ final class JarPack
/*    */   extends Pack
/*    */ {
/*    */   private final String jarVersion;
/*    */   private final JarFile jarFile;
/* 22 */   private Map<String, JarEntry> entries = new HashMap<>();
/*    */ 
/*    */   
/*    */   JarPack(File packFile) throws IOException {
/* 26 */     super(packFile.getName());
/*    */     
/* 28 */     this.jarFile = new JarFile(packFile);
/*    */     
/* 30 */     Manifest manifest = this.jarFile.getManifest();
/* 31 */     if (manifest != null) {
/*    */       
/* 33 */       Attributes atts = manifest.getMainAttributes();
/* 34 */       this.jarVersion = atts.getValue("Implementation-Version");
/*    */     }
/*    */     else {
/*    */       
/* 38 */       this.jarVersion = "Unknown";
/*    */     } 
/*    */     
/* 41 */     Enumeration<JarEntry> jarEntries = this.jarFile.entries();
/* 42 */     while (jarEntries.hasMoreElements()) {
/*    */       
/* 44 */       JarEntry jarEntry = jarEntries.nextElement();
/* 45 */       this.entries.put(jarEntry.getName(), jarEntry);
/*    */     } 
/* 47 */     if (this.jarFile.getName().contains("graphics.jar"))
/*    */     {
/* 49 */       World.setJarFileStuff(this.jarFile.size(), this.jarFile.hashCode());
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void close() {
/*    */     try {
/* 58 */       this.jarFile.close();
/*    */     }
/* 60 */     catch (IOException e) {
/*    */       
/* 62 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   InputStream openStream(String name) throws IOException {
/* 69 */     return this.jarFile.getInputStream(this.entries.get(name));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   long getSize(String name) {
/* 75 */     JarEntry entry = this.entries.get(name);
/* 76 */     if (entry != null)
/*    */     {
/* 78 */       return entry.getSize();
/*    */     }
/* 80 */     return -1L;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   boolean contains(String name) {
/* 86 */     JarEntry entry = this.entries.get(name);
/* 87 */     return (entry != null);
/*    */   }
/*    */ 
/*    */   
/*    */   String getVersion() {
/* 92 */     return this.jarVersion;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\resources\JarPack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */