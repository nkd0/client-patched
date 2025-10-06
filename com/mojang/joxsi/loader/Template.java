/*     */ package com.mojang.joxsi.loader;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Template
/*     */ {
/*     */   public static final String SI_Ambience = "SI_Ambience";
/*     */   public static final String SI_Angle = "SI_Angle";
/*     */   public static final String SI_Camera = "SI_Camera";
/*     */   public static final String SI_Cluster = "SI_Cluster";
/*     */   public static final String SI_Constraint = "SI_Constraint";
/*     */   public static final String SI_CoordinateSystem = "SI_CoordinateSystem";
/*     */   public static final String SI_ElementUserData = "SI_ElementUserData";
/*     */   public static final String SI_Envelope = "SI_Envelope";
/*     */   public static final String SI_EnvelopeList = "SI_EnvelopeList";
/*     */   public static final String SI_FileInfo = "SI_FileInfo";
/*     */   public static final String SI_FCurve = "SI_FCurve";
/*     */   public static final String SI_Fog = "SI_Fog";
/*     */   public static final String SI_GlobalMaterial = "SI_GlobalMaterial";
/*     */   public static final String SI_IK_Effector = "SI_IK_Effector";
/*     */   public static final String SI_IK_Joint = "SI_IK_Joint";
/*     */   public static final String SI_IK_Root = "SI_IK_Root";
/*     */   public static final String SI_ImageClip = "SI_ImageClip";
/*     */   public static final String SI_Instance = "SI_Instance";
/*     */   public static final String SI_Light = "SI_Light";
/*     */   public static final String SI_LightInfo = "SI_LightInfo";
/*     */   public static final String SI_Material = "SI_Material";
/*     */   public static final String SI_MaterialLibrary = "SI_MaterialLibrary";
/*     */   public static final String SI_Mesh = "SI_Mesh";
/*     */   public static final String SI_Model = "SI_Model";
/*     */   public static final String SI_Null = "SI_Null";
/*     */   public static final String SI_NurbsCurve = "SI_NurbsCurve";
/*     */   public static final String SI_NurbsSurface = "SI_NurbsSurface";
/*     */   public static final String SI_PatchSurface = "SI_PatchSurface";
/*     */   public static final String SI_PolygonList = "SI_PolygonList";
/*     */   public static final String SI_Scene = "SI_Scene";
/*     */   public static final String SI_Shape = "SI_Shape";
/*     */   public static final String SI_ShapeAnimation = "SI_ShapeAnimation";
/*     */   public static final String SI_SubelementUserDataPolygon = "SI_SubelementUserDataPolygon";
/*     */   public static final String SI_SubelementUserDataVertex = "SI_SubelementUserDataVertex";
/*     */   public static final String SI_Texture2D = "SI_Texture2D";
/*     */   public static final String SI_Transform = "SI_Transform";
/*     */   public static final String SI_TriangleList = "SI_TriangleList";
/*     */   public static final String SI_TriStrip = "SI_TriStrip";
/*     */   public static final String SI_TriStripList = "SI_TriStripList";
/*     */   public static final String SI_UserDataFormat = "SI_UserDataFormat";
/*     */   public static final String SI_Visibility = "SI_Visibility";
/*     */   public static final String XSI_Action = "XSI_Action";
/*     */   public static final String XSI_ActionClip = "XSI_ActionClip";
/*     */   public static final String XSI_ClusterInfo = "XSI_ClusterInfo";
/*     */   public static final String XSI_CurveList = "XSI_CurveList";
/*     */   public static final String XSI_CustomPSet = "XSI_CustomPSet";
/*     */   public static final String XSI_CustomParamInfo = "XSI_CustomParamInfo";
/*     */   public static final String XSI_Extrapolation = "XSI_Extrapolation";
/*     */   public static final String XSI_FXOperator = "XSI_FXOperator";
/*     */   public static final String XSI_FXTree = "XSI_FXTree";
/*     */   public static final String XSI_Image = "XSI_Image";
/*     */   public static final String XSI_ImageData = "XSI_ImageData";
/*     */   public static final String XSI_ImageFX = "XSI_ImageFX";
/*     */   public static final String XSI_ImageLibrary = "XSI_ImageLibrary";
/*     */   public static final String XSI_Material = "XSI_Material";
/*     */   public static final String XSI_MaterialInfo = "XSI_MaterialInfo";
/*     */   public static final String XSI_Mixer = "XSI_Mixer";
/*     */   public static final String XSI_NurbsProjection = "XSI_NurbsProjection";
/*     */   public static final String XSI_NurbsTrim = "XSI_NurbsTrim";
/*     */   public static final String XSI_Shader = "XSI_Shader";
/*     */   public static final String XSI_StaticValues = "XSI_StaticValues";
/*     */   public static final String XSI_SurfaceMesh = "XSI_SurfaceMesh";
/*     */   public static final String XSI_TimeControl = "XSI_TimeControl";
/*     */   public static final String XSI_Track = "XSI_Track";
/*     */   public static final String XSI_UserData = "XSI_UserData";
/*     */   public static final String XSI_UserDataList = "XSI_UserDataList";
/*     */   public Template parent;
/*     */   public String template_type;
/*     */   public String template_info;
/*     */   protected Header dot_xsi_header;
/*  83 */   public List templates = new ArrayList();
/*     */   
/*     */   public void parseBlock(Header header, RawTemplate rawtemplate) {
/*  86 */     this.dot_xsi_header = header;
/*  87 */     this.template_type = rawtemplate.name;
/*  88 */     this.template_info = rawtemplate.info;
/*  89 */     parse(rawtemplate);
/*  90 */     Iterator iterator = rawtemplate.values.iterator();
/*  91 */     while (iterator.hasNext()) {
/*  92 */       Object object = iterator.next();
/*  93 */       if (object instanceof Template) {
/*  94 */         this.templates.add(object);
/*  95 */         ((Template)object).parent = this;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Template get(String string) {
/* 101 */     Template template_0_ = null;
/* 102 */     Iterator iterator = this.templates.iterator();
/* 103 */     while (iterator.hasNext()) {
/* 104 */       Template template_1_ = iterator.next();
/* 105 */       if (template_1_.template_type.equals(string)) {
/* 106 */         if (template_0_ != null) {
/* 107 */           System.out.println("WARNING: Found multiple instances of " + 
/* 108 */               string + " in " + this + " [" + 
/* 109 */               template_0_ + " and " + template_1_ + 
/* 110 */               "]"); continue;
/*     */         } 
/* 112 */         template_0_ = template_1_;
/*     */       } 
/*     */     } 
/* 115 */     return template_0_;
/*     */   }
/*     */   
/*     */   public Template getStartsWith(String string, String string_2_) {
/* 119 */     Template template_3_ = null;
/* 120 */     Iterator iterator = this.templates.iterator();
/* 121 */     while (iterator.hasNext()) {
/* 122 */       Template template_4_ = iterator.next();
/* 123 */       if (template_4_.template_type.equals(string) && 
/* 124 */         template_4_.template_info.startsWith(string_2_)) {
/* 125 */         if (template_3_ != null) {
/* 126 */           System.out.println("WARNING: Found multiple instances of " + 
/* 127 */               string + " in " + this + " [" + 
/* 128 */               template_3_ + " and " + template_4_ + 
/* 129 */               "]"); continue;
/*     */         } 
/* 131 */         template_3_ = template_4_;
/*     */       } 
/*     */     } 
/* 134 */     return template_3_;
/*     */   }
/*     */   
/*     */   public Template get(String string, String string_5_) {
/* 138 */     Template template_6_ = null;
/* 139 */     Iterator iterator = this.templates.iterator();
/* 140 */     while (iterator.hasNext()) {
/* 141 */       Template template_7_ = iterator.next();
/* 142 */       if (template_7_.template_type.equals(string) && 
/* 143 */         template_7_.template_info.equals(string_5_)) {
/* 144 */         if (template_6_ != null) {
/* 145 */           System.out.println("WARNING: Found multiple instances of " + 
/* 146 */               string + " in " + this + " [" + 
/* 147 */               template_6_ + " and " + template_7_ + 
/* 148 */               "]"); continue;
/*     */         } 
/* 150 */         template_6_ = template_7_;
/*     */       } 
/*     */     } 
/* 153 */     return template_6_;
/*     */   }
/*     */   
/*     */   public List getAll(String string) {
/* 157 */     ArrayList arraylist = new ArrayList();
/* 158 */     Iterator iterator = this.templates.iterator();
/* 159 */     while (iterator.hasNext()) {
/* 160 */       Template template_8_ = iterator.next();
/* 161 */       if (template_8_.template_type.equals(string))
/* 162 */         arraylist.add(template_8_); 
/*     */     } 
/* 164 */     return arraylist;
/*     */   }
/*     */   
/*     */   public List getAllStartingWith(String string) {
/* 168 */     ArrayList arraylist = new ArrayList();
/* 169 */     Iterator iterator = this.templates.iterator();
/* 170 */     while (iterator.hasNext()) {
/* 171 */       Template template_9_ = iterator.next();
/* 172 */       if (template_9_.template_type.startsWith(string))
/* 173 */         arraylist.add(template_9_); 
/*     */     } 
/* 175 */     return arraylist;
/*     */   }
/*     */   
/*     */   public abstract void parse(RawTemplate paramRawTemplate);
/*     */   
/*     */   public String toString() {
/* 181 */     return String.valueOf(this.template_type) + " " + this.template_info;
/*     */   }
/*     */   
/*     */   public Template getRoot() {
/* 185 */     if (this.parent != null)
/* 186 */       return this.parent.getRoot(); 
/* 187 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\Template.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */