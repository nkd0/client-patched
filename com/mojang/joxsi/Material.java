/*    */ package com.mojang.joxsi;
/*    */ 
/*    */ import com.mojang.joxsi.loader.SI_Material;
/*    */ import com.mojang.joxsi.loader.SI_Texture2D;
/*    */ import com.mojang.joxsi.loader.Template;
/*    */ import com.mojang.joxsi.loader.XSI_Image;
/*    */ import com.mojang.joxsi.loader.XSI_Material;
/*    */ import com.mojang.joxsi.loader.XSI_Shader;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Material
/*    */ {
/*    */   public String name;
/*    */   public String imageName;
/*    */   
/*    */   public Material(SI_Material si_material) {
/* 20 */     this.name = si_material.template_info;
/* 21 */     SI_Texture2D si_texture2d = 
/* 22 */       (SI_Texture2D)si_material.get("SI_Texture2D");
/* 23 */     if (si_texture2d != null) {
/* 24 */       this.imageName = si_texture2d.imageName;
/*    */     } else {
/* 26 */       this.imageName = null;
/*    */     } 
/*    */   }
/*    */   public Material(XSI_Material xsi_material, Map map) {
/* 30 */     this.name = xsi_material.template_info;
/* 31 */     Iterator iterator = xsi_material.getAll("XSI_Shader").iterator();
/* 32 */     while (iterator.hasNext()) {
/* 33 */       XSI_Shader xsi_shader = iterator.next();
/* 34 */       XSI_Shader.Connection connection = xsi_shader.getConnection("tex");
/* 35 */       if (connection != null) {
/* 36 */         XSI_Image xsi_image = (XSI_Image)map.get(connection.point);
/* 37 */         if (xsi_image == null) {
/* 38 */           Template template = 
/* 39 */             xsi_material.getRoot();
/* 40 */           System.out.println("Null XSI_Image for \"" + 
/* 41 */               connection.point + "\" in " + template + 
/* 42 */               ". Loading model anyway.."); continue;
/*    */         } 
/* 44 */         this.imageName = xsi_image.filename;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\Material.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */