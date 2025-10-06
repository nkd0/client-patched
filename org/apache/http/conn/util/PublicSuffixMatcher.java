/*     */ package org.apache.http.conn.util;
/*     */ 
/*     */ import java.net.IDN;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import org.apache.http.annotation.Contract;
/*     */ import org.apache.http.annotation.ThreadingBehavior;
/*     */ import org.apache.http.util.Args;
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
/*     */ 
/*     */ @Contract(threading = ThreadingBehavior.SAFE)
/*     */ public final class PublicSuffixMatcher
/*     */ {
/*     */   private final Map<String, DomainType> rules;
/*     */   private final Map<String, DomainType> exceptions;
/*     */   
/*     */   public PublicSuffixMatcher(Collection<String> rules, Collection<String> exceptions) {
/*  57 */     this(DomainType.UNKNOWN, rules, exceptions);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PublicSuffixMatcher(DomainType domainType, Collection<String> rules, Collection<String> exceptions) {
/*  65 */     Args.notNull(domainType, "Domain type");
/*  66 */     Args.notNull(rules, "Domain suffix rules");
/*  67 */     this.rules = new ConcurrentHashMap<String, DomainType>(rules.size());
/*  68 */     for (String rule : rules) {
/*  69 */       this.rules.put(rule, domainType);
/*     */     }
/*  71 */     this.exceptions = new ConcurrentHashMap<String, DomainType>();
/*  72 */     if (exceptions != null) {
/*  73 */       for (String exception : exceptions) {
/*  74 */         this.exceptions.put(exception, domainType);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PublicSuffixMatcher(Collection<PublicSuffixList> lists) {
/*  83 */     Args.notNull(lists, "Domain suffix lists");
/*  84 */     this.rules = new ConcurrentHashMap<String, DomainType>();
/*  85 */     this.exceptions = new ConcurrentHashMap<String, DomainType>();
/*  86 */     for (PublicSuffixList list : lists) {
/*  87 */       DomainType domainType = list.getType();
/*  88 */       List<String> rules = list.getRules();
/*  89 */       for (String rule : rules) {
/*  90 */         this.rules.put(rule, domainType);
/*     */       }
/*  92 */       List<String> exceptions = list.getExceptions();
/*  93 */       if (exceptions != null) {
/*  94 */         for (String exception : exceptions) {
/*  95 */           this.exceptions.put(exception, domainType);
/*     */         }
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean hasEntry(Map<String, DomainType> map, String rule, DomainType expectedType) {
/* 102 */     if (map == null) {
/* 103 */       return false;
/*     */     }
/* 105 */     DomainType domainType = map.get(rule);
/* 106 */     if (domainType == null) {
/* 107 */       return false;
/*     */     }
/* 109 */     return (expectedType == null || domainType.equals(expectedType));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean hasRule(String rule, DomainType expectedType) {
/* 114 */     return hasEntry(this.rules, rule, expectedType);
/*     */   }
/*     */   
/*     */   private boolean hasException(String exception, DomainType expectedType) {
/* 118 */     return hasEntry(this.exceptions, exception, expectedType);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getDomainRoot(String domain) {
/* 129 */     return getDomainRoot(domain, null);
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
/*     */   public String getDomainRoot(String domain, DomainType expectedType) {
/* 143 */     if (domain == null) {
/* 144 */       return null;
/*     */     }
/* 146 */     if (domain.startsWith(".")) {
/* 147 */       return null;
/*     */     }
/* 149 */     String domainName = null;
/* 150 */     String segment = domain.toLowerCase(Locale.ROOT);
/* 151 */     while (segment != null) {
/*     */ 
/*     */       
/* 154 */       if (hasException(IDN.toUnicode(segment), expectedType)) {
/* 155 */         return segment;
/*     */       }
/*     */       
/* 158 */       if (hasRule(IDN.toUnicode(segment), expectedType)) {
/*     */         break;
/*     */       }
/*     */       
/* 162 */       int nextdot = segment.indexOf('.');
/* 163 */       String nextSegment = (nextdot != -1) ? segment.substring(nextdot + 1) : null;
/*     */       
/* 165 */       if (nextSegment != null && 
/* 166 */         hasRule("*." + IDN.toUnicode(nextSegment), expectedType)) {
/*     */         break;
/*     */       }
/*     */       
/* 170 */       if (nextdot != -1) {
/* 171 */         domainName = segment;
/*     */       }
/* 173 */       segment = nextSegment;
/*     */     } 
/* 175 */     return domainName;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean matches(String domain) {
/* 182 */     return matches(domain, null);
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
/*     */   public boolean matches(String domain, DomainType expectedType) {
/* 195 */     if (domain == null) {
/* 196 */       return false;
/*     */     }
/* 198 */     String domainRoot = getDomainRoot(domain.startsWith(".") ? domain.substring(1) : domain, expectedType);
/*     */     
/* 200 */     return (domainRoot == null);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\con\\util\PublicSuffixMatcher.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */