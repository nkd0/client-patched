/*     */ package com.mojang.joxsi.loader;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.LineNumberReader;
/*     */ import java.io.Reader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.StringTokenizer;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DotXSILoader
/*     */ {
/*     */   private Header header;
/*     */   private InputStream in;
/*     */   private StringTokenizer st;
/*     */   
/*     */   private DotXSILoader(InputStream inputstream) {
/*  20 */     this.in = inputstream;
/*     */   }
/*     */   
/*     */   private Header readHeader() throws IOException, ParseException {
/*  24 */     byte[] is = new byte[4];
/*  25 */     for (int i = 0; i < 4; i += this.in.read(is, i, 4 - i));
/*     */ 
/*     */     
/*  28 */     String string = new String(is, 0, 3);
/*  29 */     if (!string.equals("xsi"))
/*  30 */       throw new ParseException("Corrupt .xsi file: Bad magic number"); 
/*  31 */     Header header = new Header(); int j;
/*  32 */     for (j = 0; j < 2; j += this.in.read(is, j, 2 - j));
/*     */ 
/*     */     
/*  35 */     header.majorVersion = Integer.parseInt(new String(is, 0, 2));
/*  36 */     for (j = 0; j < 2; j += this.in.read(is, j, 2 - j));
/*     */ 
/*     */     
/*  39 */     header.minorVersion = Integer.parseInt(new String(is, 0, 2));
/*  40 */     for (j = 0; j < 4; j += this.in.read(is, j, 4 - j));
/*     */ 
/*     */     
/*  43 */     header.formatType = new String(is, 0, 3);
/*  44 */     if (header.formatType.equals("com")) {
/*  45 */       for (j = 0; j < 4; j += this.in.read(is, j, 4 - j));
/*     */ 
/*     */       
/*  48 */       header.compressionType = new String(is, 0, 3);
/*     */     } 
/*  50 */     for (j = 0; j < 4; j += this.in.read(is, j, 4 - j));
/*     */ 
/*     */     
/*  53 */     header.floatSize = Integer.parseInt(new String(is, 0, 4));
/*  54 */     return header;
/*     */   }
/*     */ 
/*     */   
/*     */   private String readUntilEndOfString(Reader reader) throws IOException, ParseException {
/*  59 */     StringBuffer stringbuffer = new StringBuffer();
/*  60 */     boolean bool = true;
/*  61 */     while (bool) {
/*  62 */       int i = reader.read();
/*  63 */       if (i == -1)
/*  64 */         throw new ParseException(
/*  65 */             "Corrupt .xsi file: Unexpected EOF in string"); 
/*  66 */       char c = (char)i;
/*  67 */       if (c != '"') {
/*  68 */         stringbuffer.append(c); continue;
/*     */       } 
/*  70 */       c = (char)reader.read();
/*  71 */       if (c != ',')
/*  72 */         throw new ParseException(
/*  73 */             "Corrupt .xsi file: Expected \",\", got \"" + c + 
/*  74 */             "\""); 
/*  75 */       bool = false;
/*     */     } 
/*     */     
/*  78 */     return stringbuffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   private RawTemplate parseRawTemplates(Reader reader) throws IOException, ParseException {
/*  83 */     StringBuffer stringbuffer = new StringBuffer();
/*  84 */     boolean bool = true;
/*  85 */     RawTemplate rawtemplate = new RawTemplate("RootTemplate", "");
/*  86 */     ArrayList arraylist = new ArrayList();
/*  87 */     arraylist.add(rawtemplate);
/*  88 */     while (bool) {
/*  89 */       int i = reader.read();
/*  90 */       if (i >= 0) {
/*  91 */         char c = (char)i;
/*  92 */         if (c != '"' && c != '{' && c != '}' && c != ',') {
/*  93 */           stringbuffer.append(c); continue;
/*     */         } 
/*  95 */         if (c == '"') {
/*  96 */           String string = readUntilEndOfString(reader);
/*  97 */           rawtemplate.values.add(string);
/*     */         } else {
/*  99 */           String string = stringbuffer.toString().trim();
/* 100 */           if (c == ',')
/* 101 */             if (string.indexOf('.') >= 0) {
/* 102 */               rawtemplate.values.add(new Float(string));
/*     */             } else {
/* 104 */               rawtemplate.values.add(new Integer(string));
/*     */             }  
/* 106 */           if (c == '{') {
/* 107 */             StringTokenizer stringtokenizer = 
/* 108 */               new StringTokenizer(string);
/* 109 */             String string_0_ = stringtokenizer.nextToken();
/* 110 */             String string_1_ = "";
/* 111 */             if (stringtokenizer.hasMoreTokens())
/* 112 */               string_1_ = stringtokenizer.nextToken(); 
/* 113 */             rawtemplate = 
/* 114 */               new RawTemplate(string_0_, string_1_);
/* 115 */             arraylist.add(rawtemplate);
/*     */           } 
/* 117 */           if (c == '}') {
/* 118 */             RawTemplate rawtemplate_2_ = rawtemplate;
/* 119 */             arraylist.remove(arraylist.size() - 1);
/* 120 */             rawtemplate = 
/*     */               
/* 122 */               arraylist.get(arraylist.size() - 1);
/* 123 */             rawtemplate.values.add(rawtemplate_2_);
/*     */           } 
/*     */         } 
/* 126 */         stringbuffer = new StringBuffer();
/*     */         continue;
/*     */       } 
/* 129 */       bool = false;
/*     */     } 
/* 131 */     return rawtemplate;
/*     */   }
/*     */   
/*     */   private Template buildTemplate(RawTemplate rawtemplate) throws ParseException {
/*     */     Template template;
/* 136 */     for (int i = 0; i < rawtemplate.values.size(); i++) {
/* 137 */       Object object = rawtemplate.values.get(i);
/* 138 */       if (object instanceof RawTemplate) {
/*     */         try {
/* 140 */           Template template1 = buildTemplate((RawTemplate)object);
/* 141 */           rawtemplate.values.set(i, template1);
/* 142 */         } catch (ParseException parseException) {}
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 149 */       Class var_class = 
/* 150 */         Class.forName("com.mojang.joxsi.loader." + rawtemplate.name);
/* 151 */       Template template_3_ = (Template)var_class.newInstance();
/* 152 */       template_3_.parseBlock(this.header, rawtemplate);
/* 153 */       template = template_3_;
/* 154 */     } catch (Exception exception) {
/* 155 */       exception.printStackTrace();
/* 156 */       throw new ParseException("Failed to create template object: " + 
/* 157 */           exception);
/*     */     } 
/* 159 */     return template;
/*     */   }
/*     */   private RootTemplate parse() throws IOException, ParseException {
/*     */     RootTemplate roottemplate;
/* 163 */     LineNumberReader linenumberreader = null;
/*     */     
/*     */     try {
/* 166 */       this.header = readHeader();
/* 167 */       if (!this.header.formatType.equals("txt"))
/* 168 */         throw new ParseException(
/* 169 */             "Failed to read dotXSI: Only txt format supported"); 
/* 170 */       if (this.header.majorVersion != 3)
/* 171 */         throw new ParseException(
/* 172 */             "Failed to read dotXSI: Only 3.x files supported"); 
/* 173 */       linenumberreader = new LineNumberReader(new InputStreamReader(this.in));
/* 174 */       RawTemplate rawtemplate = parseRawTemplates(linenumberreader);
/* 175 */       roottemplate = (RootTemplate)buildTemplate(rawtemplate);
/* 176 */     } catch (Exception exception) {
/* 177 */       int i = 1;
/* 178 */       if (linenumberreader != null)
/* 179 */         i = linenumberreader.getLineNumber() + 1; 
/* 180 */       System.out.println("Error occured on line " + i);
/* 181 */       exception.printStackTrace();
/* 182 */       throw new ParseException("Failed to read file: " + exception);
/*     */     } 
/* 184 */     return roottemplate;
/*     */   }
/*     */ 
/*     */   
/*     */   public static RootTemplate load(InputStream inputstream) throws IOException, ParseException {
/* 189 */     return (new DotXSILoader(inputstream)).parse();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\loader\DotXSILoader.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */