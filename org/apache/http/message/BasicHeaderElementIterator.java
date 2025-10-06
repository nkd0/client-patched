/*     */ package org.apache.http.message;
/*     */ 
/*     */ import java.util.NoSuchElementException;
/*     */ import org.apache.http.FormattedHeader;
/*     */ import org.apache.http.Header;
/*     */ import org.apache.http.HeaderElement;
/*     */ import org.apache.http.HeaderElementIterator;
/*     */ import org.apache.http.HeaderIterator;
/*     */ import org.apache.http.util.Args;
/*     */ import org.apache.http.util.CharArrayBuffer;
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
/*     */ public class BasicHeaderElementIterator
/*     */   implements HeaderElementIterator
/*     */ {
/*     */   private final HeaderIterator headerIt;
/*     */   private final HeaderValueParser parser;
/*  50 */   private HeaderElement currentElement = null;
/*  51 */   private CharArrayBuffer buffer = null;
/*  52 */   private ParserCursor cursor = null;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BasicHeaderElementIterator(HeaderIterator headerIterator, HeaderValueParser parser) {
/*  60 */     this.headerIt = (HeaderIterator)Args.notNull(headerIterator, "Header iterator");
/*  61 */     this.parser = (HeaderValueParser)Args.notNull(parser, "Parser");
/*     */   }
/*     */ 
/*     */   
/*     */   public BasicHeaderElementIterator(HeaderIterator headerIterator) {
/*  66 */     this(headerIterator, BasicHeaderValueParser.INSTANCE);
/*     */   }
/*     */ 
/*     */   
/*     */   private void bufferHeaderValue() {
/*  71 */     this.cursor = null;
/*  72 */     this.buffer = null;
/*  73 */     while (this.headerIt.hasNext()) {
/*  74 */       Header h = this.headerIt.nextHeader();
/*  75 */       if (h instanceof FormattedHeader) {
/*  76 */         this.buffer = ((FormattedHeader)h).getBuffer();
/*  77 */         this.cursor = new ParserCursor(0, this.buffer.length());
/*  78 */         this.cursor.updatePos(((FormattedHeader)h).getValuePos());
/*     */         break;
/*     */       } 
/*  81 */       String value = h.getValue();
/*  82 */       if (value != null) {
/*  83 */         this.buffer = new CharArrayBuffer(value.length());
/*  84 */         this.buffer.append(value);
/*  85 */         this.cursor = new ParserCursor(0, this.buffer.length());
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void parseNextElement() {
/*  94 */     while (this.headerIt.hasNext() || this.cursor != null) {
/*  95 */       if (this.cursor == null || this.cursor.atEnd())
/*     */       {
/*  97 */         bufferHeaderValue();
/*     */       }
/*     */       
/* 100 */       if (this.cursor != null) {
/*     */         
/* 102 */         while (!this.cursor.atEnd()) {
/* 103 */           HeaderElement e = this.parser.parseHeaderElement(this.buffer, this.cursor);
/* 104 */           if (e.getName().length() != 0 || e.getValue() != null) {
/*     */             
/* 106 */             this.currentElement = e;
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/* 111 */         if (this.cursor.atEnd()) {
/*     */           
/* 113 */           this.cursor = null;
/* 114 */           this.buffer = null;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasNext() {
/* 122 */     if (this.currentElement == null) {
/* 123 */       parseNextElement();
/*     */     }
/* 125 */     return (this.currentElement != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public HeaderElement nextElement() throws NoSuchElementException {
/* 130 */     if (this.currentElement == null) {
/* 131 */       parseNextElement();
/*     */     }
/*     */     
/* 134 */     if (this.currentElement == null) {
/* 135 */       throw new NoSuchElementException("No more header elements available");
/*     */     }
/*     */     
/* 138 */     HeaderElement element = this.currentElement;
/* 139 */     this.currentElement = null;
/* 140 */     return element;
/*     */   }
/*     */ 
/*     */   
/*     */   public final Object next() throws NoSuchElementException {
/* 145 */     return nextElement();
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove() throws UnsupportedOperationException {
/* 150 */     throw new UnsupportedOperationException("Remove not supported");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\message\BasicHeaderElementIterator.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */