/*     */ package org.apache.http.impl.client;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.TreeSet;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.client.CookieStore;
/*     */ import org.apache.http.cookie.Cookie;
/*     */ import org.apache.http.cookie.CookieIdentityComparator;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public class BasicCookieStore
/*     */   implements CookieStore, Serializable
/*     */ {
/*     */   private static final long serialVersionUID = -7581093305228232025L;
/*  57 */   private final TreeSet<Cookie> cookies = new TreeSet<Cookie>((Comparator<? super Cookie>)new CookieIdentityComparator());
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
/*     */   public synchronized void addCookie(Cookie cookie) {
/*  72 */     if (cookie != null) {
/*     */       
/*  74 */       this.cookies.remove(cookie);
/*  75 */       if (!cookie.isExpired(new Date())) {
/*  76 */         this.cookies.add(cookie);
/*     */       }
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
/*     */   public synchronized void addCookies(Cookie[] cookies) {
/*  92 */     if (cookies != null) {
/*  93 */       for (Cookie cooky : cookies) {
/*  94 */         addCookie(cooky);
/*     */       }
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
/*     */   public synchronized List<Cookie> getCookies() {
/* 108 */     return new ArrayList<Cookie>(this.cookies);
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
/*     */   public synchronized boolean clearExpired(Date date) {
/* 121 */     if (date == null) {
/* 122 */       return false;
/*     */     }
/* 124 */     boolean removed = false;
/* 125 */     for (Iterator<Cookie> it = this.cookies.iterator(); it.hasNext();) {
/* 126 */       if (((Cookie)it.next()).isExpired(date)) {
/* 127 */         it.remove();
/* 128 */         removed = true;
/*     */       } 
/*     */     } 
/* 131 */     return removed;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void clear() {
/* 139 */     this.cookies.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized String toString() {
/* 144 */     return this.cookies.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\client\BasicCookieStore.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */