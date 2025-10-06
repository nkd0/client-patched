/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.sun.management.OperatingSystemMXBean;
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import com.wurmonline.client.util.HashUtil;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.io.PrintStream;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.lang.management.ManagementFactory;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.net.URLEncoder;
/*     */ import org.lwjgl.opengl.Display;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Callback
/*     */ {
/*     */   public static void submitNothing() {
/*  54 */     submitData(null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void submit() {
/*  60 */     OperatingSystemMXBean osBean = (OperatingSystemMXBean)ManagementFactory.getOperatingSystemMXBean();
/*     */     
/*  62 */     ByteArrayOutputStream tempOut = new ByteArrayOutputStream();
/*  63 */     PrintStream printOut = new PrintStream(tempOut);
/*  64 */     Options.dumpOptionValues(printOut, ";");
/*  65 */     String allOptions = tempOut.toString();
/*     */     
/*  67 */     char SEP = '\t';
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     StringBuilder data = (new StringBuilder()).append("wurm_ver=").append(enc("")).append('\t').append("wurm_opts=").append(enc(allOptions)).append('\t').append("sys_os=").append(enc(System.getProperty("os.name"))).append('\t').append("sys_arch=").append(enc(System.getProperty("os.arch"))).append('\t').append("sys_ver=").append(enc(System.getProperty("os.version"))).append('\t').append("sys_cpus=").append(enc(Runtime.getRuntime().availableProcessors())).append('\t').append("sys_mem=").append(enc(osBean.getTotalPhysicalMemorySize())).append('\t').append("java_ver=").append(enc(System.getProperty("java.version"))).append('\t').append("java_ven=").append(enc(System.getProperty("java.vendor"))).append('\t').append("java_url=").append(enc(System.getProperty("java.vendor.url"))).append('\t').append("adp_name=").append(enc(Display.getAdapter())).append('\t').append("adp_ver=").append(enc(Display.getVersion())).append('\t').append("gl_ven=").append(enc(GL11.glGetString(7936))).append('\t').append("gl_ren=").append(enc(GL11.glGetString(7937))).append('\t').append("gl_ver=").append(enc(GL11.glGetString(7938))).append('\t').append("gl_exts=").append(enc(GL11.glGetString(7939))).append('\t').append("gl_glsl=").append(enc(GL11.glGetString(35724))).append('\t').append("gl_r=").append(enc(GL11.glGetInteger(3410))).append('\t').append("gl_g=").append(enc(GL11.glGetInteger(3411))).append('\t').append("gl_b=").append(enc(GL11.glGetInteger(3412))).append('\t').append("gl_a=").append(enc(GL11.glGetInteger(3413))).append('\t').append("gl_s=").append(enc(GL11.glGetInteger(3415))).append('\t').append("gl_d=").append(enc(GL11.glGetInteger(3414))).append('\t').append("gl_t=").append(enc(GL11.glGetInteger(34018))).append('\t').append("gl_x=").append(enc(GL11.glGetInteger(3072))).append('\t').append("gl_l=").append(enc(GL11.glGetInteger(3377))).append('\t');
/*     */ 
/*     */     
/* 102 */     GLHelper.checkGlError("Feature checking, ignore");
/*     */     
/* 104 */     submitData(data.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void submitData(String data) {
/*     */     URL serverURL;
/*     */     try {
/* 113 */       serverURL = new URL("http://www.wurmonline.com/client/ping/");
/*     */     }
/* 115 */     catch (MalformedURLException e) {
/*     */       
/* 117 */       e.printStackTrace();
/* 118 */       GameCrashedException.warn("Bad callback URL");
/*     */ 
/*     */ 
/*     */       
/*     */       return;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 127 */     String userHash = HashUtil.hash(WurmClientBase.getUsername() + "||" + WurmClientBase.getPassword());
/*     */     
/* 129 */     String content = "user=" + enc(userHash) + "&data=" + ((data != null) ? data : "");
/*     */ 
/*     */     
/*     */     try {
/*     */       byte[] bytes;
/*     */       
/* 135 */       HttpURLConnection urlConn = (HttpURLConnection)serverURL.openConnection();
/*     */ 
/*     */       
/* 138 */       urlConn.setUseCaches(false);
/* 139 */       urlConn.setDoInput(true);
/* 140 */       urlConn.setDoOutput(true);
/*     */       
/* 142 */       urlConn.setRequestMethod("POST");
/* 143 */       urlConn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
/*     */ 
/*     */       
/* 146 */       urlConn.connect();
/*     */ 
/*     */       
/* 149 */       OutputStream out = urlConn.getOutputStream();
/*     */       
/* 151 */       out.write(content.getBytes("UTF-8"));
/* 152 */       out.flush();
/* 153 */       out.close();
/*     */       
/* 155 */       int len = urlConn.getContentLength();
/* 156 */       InputStream is = urlConn.getInputStream();
/*     */       
/* 158 */       if (len < 100) {
/*     */         
/* 160 */         bytes = Computer.readAllBytesFromStream(is);
/*     */       }
/*     */       else {
/*     */         
/* 164 */         bytes = new byte[len];
/* 165 */         is.read(bytes);
/*     */       } 
/*     */       
/* 168 */       if (Options.USE_DEV_DEBUG)
/*     */       {
/* 170 */         System.out.println("Request: " + content);
/*     */       }
/* 172 */       System.out.println("Server response: " + new String(bytes, "UTF-8"));
/* 173 */       is.close();
/*     */     }
/* 175 */     catch (IOException e) {
/*     */       
/* 177 */       System.out.println("Error connection to server, giving up.");
/* 178 */       e.printStackTrace();
/*     */     } 
/*     */   }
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
/*     */   private static String enc(String unencoded) {
/* 192 */     if (unencoded == null) {
/* 193 */       return "";
/*     */     }
/*     */     try {
/* 196 */       return URLEncoder.encode(unencoded, "UTF-8");
/*     */     }
/* 198 */     catch (UnsupportedEncodingException e) {
/*     */ 
/*     */       
/* 201 */       return unencoded.replaceAll("&", "%26");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static String enc(long unencoded) {
/* 212 */     return enc(Long.toString(unencoded));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\Callback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */