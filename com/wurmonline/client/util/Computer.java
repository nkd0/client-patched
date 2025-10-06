/*     */ package com.wurmonline.client.util;
/*     */ 
/*     */ import com.wurmonline.client.GameCrashedException;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.shared.util.IoUtilities;
/*     */ import java.awt.Toolkit;
/*     */ import java.awt.datatransfer.Clipboard;
/*     */ import java.awt.datatransfer.DataFlavor;
/*     */ import java.awt.datatransfer.StringSelection;
/*     */ import java.awt.datatransfer.Transferable;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.FileWriter;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.math.BigInteger;
/*     */ import java.net.InetAddress;
/*     */ import java.net.NetworkInterface;
/*     */ import java.net.SocketException;
/*     */ import java.net.UnknownHostException;
/*     */ import java.nio.channels.Channels;
/*     */ import java.nio.channels.FileChannel;
/*     */ import java.nio.channels.ReadableByteChannel;
/*     */ import java.util.Locale;
/*     */ import java.util.Properties;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.regex.PatternSyntaxException;
/*     */ import javax.imageio.ImageIO;
/*     */ import org.lwjgl.Sys;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Computer
/*     */ {
/*  45 */   private static String OS = System.getProperty("os.name").toLowerCase(Locale.ENGLISH);
/*     */   
/*     */   private static final boolean IS_WINDOWS;
/*     */   
/*     */   private static final boolean IS_MAC;
/*     */   private static final boolean IS_UNIX;
/*     */   private static final boolean IS_OS_32_BIT;
/*     */   private static final boolean IS_OS_64_BIT;
/*     */   
/*     */   static {
/*  55 */     boolean isWin = false;
/*  56 */     boolean isMac = false;
/*  57 */     boolean isUnix = false;
/*  58 */     if (OS.indexOf("win") >= 0) {
/*     */       
/*  60 */       isWin = true;
/*     */     }
/*  62 */     else if (OS.indexOf("mac") >= 0) {
/*     */       
/*  64 */       isMac = true;
/*     */     
/*     */     }
/*  67 */     else if (OS.indexOf("nux") >= 0) {
/*     */       
/*  69 */       isUnix = true;
/*     */     } 
/*  71 */     IS_WINDOWS = isWin;
/*  72 */     IS_MAC = isMac;
/*  73 */     IS_UNIX = isUnix;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     boolean is32 = false;
/*  81 */     boolean is64 = false;
/*  82 */     if (IS_WINDOWS) {
/*     */       
/*  84 */       String osArch = System.getenv("PROCESSOR_ARCHITECTURE");
/*  85 */       String osCompatArch = System.getenv("PROCESSOR_ARCHITEW6432");
/*  86 */       if ("AMD64".equals(osArch) || "AMD64".equals(osCompatArch)) {
/*  87 */         is64 = true;
/*  88 */       } else if ("x86".equals(osArch) && (osCompatArch == null || "x86".equals(osCompatArch))) {
/*  89 */         is32 = true;
/*     */       } 
/*     */     } 
/*  92 */     IS_OS_32_BIT = is32;
/*  93 */     IS_OS_64_BIT = is64;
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
/*     */ 
/*     */   
/*     */   public static boolean isWindows() {
/* 108 */     return IS_WINDOWS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isMac() {
/* 115 */     return IS_MAC;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isUnix() {
/* 122 */     return IS_UNIX;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isOs32Bit() {
/* 129 */     return IS_OS_32_BIT;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isOs64Bit() {
/* 136 */     return IS_OS_64_BIT;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean openURL(String url) {
/* 141 */     return Sys.openURL(url);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void copyRecursive(File from, File to) {
/* 146 */     if (from.isDirectory()) {
/*     */       
/* 148 */       ensureDirectoryExists(to, true);
/* 149 */       for (File child : from.listFiles())
/*     */       {
/* 151 */         copyRecursive(child, new File(to, child.getName()));
/*     */       }
/*     */     }
/*     */     else {
/*     */       
/* 156 */       copyFile(from, to);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void copyInternalFile(String resource, File to) {
/* 162 */     InputStream inStream = null;
/* 163 */     FileOutputStream outStream = null;
/*     */     try {
/*     */       long actualRead;
/* 166 */       inStream = WurmClientBase.class.getResourceAsStream(resource);
/* 167 */       outStream = new FileOutputStream(to);
/* 168 */       ReadableByteChannel srcChannel = Channels.newChannel(inStream);
/* 169 */       FileChannel dstChannel = outStream.getChannel();
/*     */ 
/*     */       
/* 172 */       long wantedRead = 1024L;
/* 173 */       long pos = 0L;
/*     */       
/*     */       do {
/* 176 */         actualRead = dstChannel.transferFrom(srcChannel, pos, 1024L);
/* 177 */         pos += actualRead;
/*     */       }
/* 179 */       while (actualRead > 0L);
/*     */       
/* 181 */       srcChannel.close();
/* 182 */       dstChannel.close();
/* 183 */       System.out.println("Copied default file " + resource + " to " + filterUsername(to.toString()));
/*     */     }
/* 185 */     catch (FileNotFoundException e) {
/*     */       
/* 187 */       System.out.println("Unable to write to file: " + to);
/* 188 */       e.printStackTrace();
/*     */     }
/* 190 */     catch (IOException e) {
/*     */       
/* 192 */       System.out.println("Error reading internal defaults file.");
/* 193 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 197 */       IoUtilities.closeClosable(inStream);
/* 198 */       IoUtilities.closeClosable(outStream);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void copyFile(File from, File to) {
/* 204 */     String fromClean = filterUsername(from.toString());
/* 205 */     String toClean = filterUsername(to.toString());
/* 206 */     FileInputStream src = null;
/* 207 */     FileOutputStream dst = null;
/*     */     
/*     */     try {
/* 210 */       src = new FileInputStream(from);
/* 211 */       dst = new FileOutputStream(to);
/* 212 */       FileChannel srcChannel = src.getChannel();
/* 213 */       FileChannel dstChannel = dst.getChannel();
/* 214 */       dstChannel.transferFrom(srcChannel, 0L, srcChannel.size());
/*     */       
/* 216 */       System.out.println("Copied " + fromClean + " to " + toClean);
/*     */     }
/* 218 */     catch (IOException e) {
/*     */       
/* 220 */       System.out.println("Error copying file to new profile: " + fromClean + " and " + toClean);
/* 221 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 225 */       IoUtilities.closeClosable(src);
/* 226 */       IoUtilities.closeClosable(dst);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void writeOneLiner(File file, String content) {
/* 232 */     BufferedWriter bw = null;
/*     */     
/*     */     try {
/* 235 */       bw = new BufferedWriter(new FileWriter(file));
/* 236 */       bw.write(content);
/* 237 */       bw.newLine();
/*     */     }
/* 239 */     catch (IOException e) {
/*     */       
/* 241 */       System.out.println("Could not write file: " + filterUsername(file.toString()));
/* 242 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 246 */       IoUtilities.closeClosable(bw);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void savePropertiesGeneric(File file, Properties props, String comment) {
/* 252 */     FileOutputStream stream = null;
/* 253 */     String cleanName = filterUsername(file.toString());
/*     */ 
/*     */     
/*     */     try {
/* 257 */       System.out.println("Saving props file " + cleanName);
/* 258 */       stream = new FileOutputStream(file);
/* 259 */       props.store(stream, comment);
/*     */     }
/* 261 */     catch (IOException e) {
/*     */       
/* 263 */       System.out.println("Failed to save properties file: " + cleanName);
/* 264 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 268 */       IoUtilities.closeClosable(stream);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void loadPropertiesGeneric(File file, Properties props) {
/* 274 */     FileInputStream stream = null;
/* 275 */     String cleanName = filterUsername(file.toString());
/*     */ 
/*     */     
/*     */     try {
/* 279 */       System.out.println("Loading props file " + cleanName);
/* 280 */       stream = new FileInputStream(file);
/* 281 */       props.load(stream);
/*     */     }
/* 283 */     catch (IOException e) {
/*     */       
/* 285 */       System.out.println("Failed to load properties file: " + cleanName);
/* 286 */       StringWriter sw = new StringWriter();
/* 287 */       PrintWriter pw = new PrintWriter(sw);
/* 288 */       e.printStackTrace(pw);
/* 289 */       System.out.println(filterUsername(sw.toString()));
/*     */       
/* 291 */       props.clear();
/*     */     }
/* 293 */     catch (IllegalArgumentException e) {
/*     */       
/* 295 */       System.out.println("Failed to parse properties file: " + cleanName);
/* 296 */       e.printStackTrace();
/*     */       
/* 298 */       props.clear();
/*     */     }
/*     */     finally {
/*     */       
/* 302 */       IoUtilities.closeClosable(stream);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static BufferedImage loadIcon(String resource) {
/* 308 */     BufferedImage icon = null;
/* 309 */     InputStream stream = WurmClientBase.class.getResourceAsStream("images" + resource);
/*     */     
/*     */     try {
/* 312 */       icon = ImageIO.read(stream);
/*     */     }
/* 314 */     catch (Exception e) {
/*     */       
/* 316 */       System.out.println("Could not load resource " + resource + ": " + e.getMessage());
/* 317 */       e.printStackTrace();
/*     */     }
/*     */     finally {
/*     */       
/* 321 */       IoUtilities.closeClosable(stream);
/*     */     } 
/* 323 */     return icon;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void ensureDirectoryExists(File directory, boolean fatal) {
/* 339 */     if (directory.isDirectory())
/*     */       return; 
/* 341 */     if (!directory.mkdirs()) {
/*     */       
/* 343 */       if (fatal)
/*     */       {
/* 345 */         throw GameCrashedException.forCrash("Could not create directory " + directory);
/*     */       }
/* 347 */       System.out.println("Could not create directory " + directory);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getMacAddress() {
/*     */     try {
/* 359 */       InetAddress localHost = InetAddress.getLocalHost();
/* 360 */       NetworkInterface ni = NetworkInterface.getByInetAddress(localHost);
/* 361 */       if (ni != null) {
/*     */         
/* 363 */         byte[] mac = ni.getHardwareAddress();
/* 364 */         if (mac != null) {
/*     */           
/* 366 */           StringBuilder sb = new StringBuilder();
/* 367 */           for (int i = 0; i < mac.length; i++) {
/*     */             
/* 369 */             sb.append(String.format("%02X%s", new Object[] { Byte.valueOf(mac[i]), (i < mac.length - 1) ? "-" : "" }));
/*     */           } 
/* 371 */           return sb.toString();
/*     */         } 
/*     */       } 
/* 374 */       return "unknown";
/*     */     }
/* 376 */     catch (UnknownHostException e) {
/*     */       
/* 378 */       return "unknown";
/*     */     }
/* 380 */     catch (SocketException e) {
/*     */       
/* 382 */       return "unknown";
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static String byteArrayToHexString(byte[] bytes) {
/* 393 */     BigInteger bigInt = new BigInteger(1, bytes);
/* 394 */     String hex = bigInt.toString(16);
/* 395 */     if (hex.length() % 2 == 1)
/* 396 */       hex = "0" + hex; 
/* 397 */     return hex;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setClipboardContents(String contents) {
/*     */     try {
/* 404 */       Toolkit toolkit = Toolkit.getDefaultToolkit();
/* 405 */       Clipboard clipboard = toolkit.getSystemClipboard();
/* 406 */       StringSelection s = new StringSelection(contents);
/* 407 */       clipboard.setContents(s, null);
/*     */     }
/* 409 */     catch (Exception e) {
/*     */       
/* 411 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String readClipboardContents() {
/*     */     try {
/* 419 */       Toolkit toolkit = Toolkit.getDefaultToolkit();
/* 420 */       Clipboard clipboard = toolkit.getSystemClipboard();
/* 421 */       Transferable transferable = clipboard.getContents(null);
/* 422 */       return (String)transferable.getTransferData(DataFlavor.stringFlavor);
/*     */     }
/* 424 */     catch (Exception e) {
/*     */       
/* 426 */       e.printStackTrace();
/* 427 */       return "";
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static byte[] readAllBytesFromStream(InputStream is) {
/* 433 */     ByteArrayOutputStream os = null;
/*     */     
/*     */     try {
/* 436 */       os = new ByteArrayOutputStream();
/* 437 */       byte[] tmp = new byte[4096];
/*     */       int size;
/* 439 */       while ((size = is.read(tmp)) != -1)
/*     */       {
/* 441 */         os.write(tmp, 0, size);
/*     */       }
/* 443 */       return os.toByteArray();
/*     */     }
/* 445 */     catch (IOException e) {
/*     */       
/* 447 */       return new byte[0];
/*     */     }
/*     */     finally {
/*     */       
/* 451 */       IoUtilities.closeClosable(os);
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
/*     */ 
/*     */   
/*     */   public static String filterUsername(String path) {
/* 467 */     String cleanPath, username = System.getProperty("user.name");
/*     */     
/*     */     try {
/* 470 */       Pattern p = Pattern.compile("(?<!players)([/\\\\])" + username + "([/\\\\]*)");
/* 471 */       Matcher m = p.matcher(path);
/* 472 */       cleanPath = m.replaceAll("$1USERNAME$2");
/*     */     }
/* 474 */     catch (PatternSyntaxException e) {
/*     */       
/* 476 */       System.out.println("Error building username matching pattern.");
/* 477 */       cleanPath = path;
/*     */     } 
/*     */     
/* 480 */     return cleanPath;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\clien\\util\Computer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */