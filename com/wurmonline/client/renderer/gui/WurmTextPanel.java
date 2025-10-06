/*     */ package com.wurmonline.client.renderer.gui;
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.launcherfx.WurmSettingsFX;
/*     */ import com.wurmonline.client.renderer.PickData;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import com.wurmonline.shared.util.ColoredChar;
/*     */ import com.wurmonline.shared.util.MulticolorLineSegment;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.TreeSet;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ class WurmTextPanel extends FlexComponent {
/*     */   private static final float READ_COLOR_MULT = 0.82F;
/*     */   private static final int xOff = 4;
/*     */   private final List<Line> lines;
/*     */   private final List<Line> orgLines;
/*     */   private final boolean useWrap;
/*     */   private int lineCounter;
/*     */   private int lastReadLine;
/*     */   
/*     */   enum Mode {
/*  27 */     WORD_WRAP,
/*  28 */     RESIZE;
/*     */   }
/*     */ 
/*     */   
/*     */   class Line
/*     */     implements Comparable<Line>
/*     */   {
/*     */     final float r;
/*     */     
/*     */     final float g;
/*     */     
/*     */     final float b;
/*     */     
/*     */     String text;
/*     */     
/*     */     boolean selected = false;
/*     */     
/*     */     int width;
/*  46 */     int id = 0;
/*     */ 
/*     */     
/*     */     Line(String text, float r, float g, float b) {
/*  50 */       this.text = text;
/*  51 */       this.r = r;
/*  52 */       this.g = g;
/*  53 */       this.b = b;
/*     */       
/*  55 */       this.width = WurmTextPanel.this.text.getWidth(text);
/*     */     }
/*     */ 
/*     */     
/*     */     Line(String text, float r, float g, float b, int id) {
/*  60 */       this(text, r, g, b);
/*  61 */       this.id = id;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int compareTo(Line other) {
/*  67 */       return this.text.compareTo(other.text);
/*     */     }
/*     */ 
/*     */     
/*     */     public void renderLine(Queue queue, TextFont font, int pos_x, int pos_y, boolean renderAsRead) {
/*  72 */       font.moveTo(pos_x, pos_y);
/*  73 */       if (renderAsRead) {
/*  74 */         font.paint(queue, this.text, 0.82F * this.r, 0.82F * this.g, 0.82F * this.b, 1.0F);
/*     */       } else {
/*  76 */         font.paint(queue, this.text, this.r, this.g, this.b, 1.0F);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   class MulticolorLine extends Line {
/*  82 */     List<MulticolorLineSegment> segments = null;
/*  83 */     ColoredChar[] colchars = null;
/*     */ 
/*     */     
/*     */     MulticolorLine(List<MulticolorLineSegment> segments) {
/*  87 */       super("", 1.0F, 1.0F, 1.0F);
/*  88 */       String localtext = "";
/*  89 */       for (MulticolorLineSegment segment : segments)
/*  90 */         localtext = localtext + segment.getText(); 
/*  91 */       this.text = localtext;
/*  92 */       this.width = WurmTextPanel.this.text.getWidth(localtext);
/*  93 */       this.segments = segments;
/*     */       
/*  95 */       this.colchars = new ColoredChar[localtext.length()];
/*  96 */       int start = 0;
/*  97 */       for (MulticolorLineSegment s : segments) {
/*     */         
/*  99 */         for (int i = 0; i < s.getText().length(); i++)
/*     */         {
/* 101 */           this.colchars[start + i] = new ColoredChar(s.getText().charAt(i), s.getColor());
/*     */         }
/* 103 */         start += s.getText().length();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     MulticolorLine(List<MulticolorLineSegment> segments, int id) {
/* 109 */       this(segments);
/* 110 */       this.id = id;
/*     */     }
/*     */ 
/*     */     
/*     */     MulticolorLine(ColoredChar[] chars, int id) {
/* 115 */       super("", 1.0F, 1.0F, 1.0F);
/* 116 */       this.colchars = chars;
/* 117 */       this.text = "";
/* 118 */       for (int i = 0; i < chars.length; i++)
/* 119 */         this.text += (chars[i]).chr; 
/* 120 */       this.width = WurmTextPanel.this.text.getWidth(this.text);
/* 121 */       this.id = id;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void renderLine(Queue queue, TextFont font, int pos_x, int pos_y, boolean renderAsRead) {
/* 127 */       for (ColoredChar ch : this.colchars) {
/*     */         
/* 129 */         float[] color = ColorDefinitions.getColor((byte)(int)ch.color);
/*     */         
/* 131 */         font.moveTo(pos_x, pos_y);
/* 132 */         if (renderAsRead) {
/* 133 */           font.paint(queue, ch.chr, 0.82F * color[0], 0.82F * color[1], 0.82F * color[2], 1.0F);
/*     */         } else {
/* 135 */           font.paint(queue, ch.chr, color[0], color[1], color[2], 1.0F);
/*     */         } 
/* 137 */         pos_x += WurmTextPanel.this.text.getWidth("" + ch.chr);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean muteable = false;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private String hoverString;
/*     */ 
/*     */ 
/*     */   
/* 154 */   String newLineInset = "    ";
/*     */   
/*     */   private boolean rebuild;
/*     */   
/*     */   private boolean resize;
/*     */   
/*     */   private int lastRebuildWidth;
/*     */   
/* 162 */   int maxLines = 500;
/*     */ 
/*     */   
/*     */   WurmTextPanel() {
/* 166 */     this((String)null, false);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmTextPanel(boolean useWrap) {
/* 171 */     this((String)null, useWrap);
/*     */   }
/*     */ 
/*     */   
/*     */   WurmTextPanel(String name, boolean useWrap) {
/* 176 */     super(name);
/* 177 */     this.useWrap = useWrap;
/* 178 */     this.lines = new ArrayList<>();
/* 179 */     this.orgLines = new ArrayList<>();
/* 180 */     resize();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void renderComponent(Queue queue, float alpha) {
/* 186 */     int lineHeight = getLineHeight();
/* 187 */     int yOff = lineHeight;
/*     */     
/* 189 */     int start = (HeadsUpDisplay.scissor.getStartY() - this.y) / lineHeight;
/* 190 */     int end = (HeadsUpDisplay.scissor.getEndY() - this.y) / lineHeight + 1;
/*     */     
/* 192 */     if (start < 0)
/* 193 */       start = 0; 
/* 194 */     if (end > this.lines.size()) {
/* 195 */       end = this.lines.size();
/*     */     }
/* 197 */     for (int yy = start; yy < end; yy++) {
/*     */       
/* 199 */       Line line = this.lines.get(yy);
/* 200 */       int y0 = this.y + yy * lineHeight;
/*     */       
/* 202 */       if (line.selected) {
/* 203 */         fillRect(queue, 0.2F, 0.2F, 1.0F, 0.3F, this.x, y0, this.width, lineHeight);
/*     */       }
/* 205 */       line.renderLine(queue, this.text, this.x + 4, y0 + yOff, (line.id < this.lastReadLine));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void renderComponentWithAplha(Queue queue, float alpha) {
/* 216 */     int lineHeight = getLineHeight();
/* 217 */     int yOff = lineHeight;
/*     */     
/* 219 */     int start = (HeadsUpDisplay.scissor.getStartY() - this.y) / lineHeight;
/* 220 */     int end = (HeadsUpDisplay.scissor.getEndY() - this.y) / lineHeight + 1;
/*     */     
/* 222 */     if (start < 0)
/* 223 */       start = 0; 
/* 224 */     if (end > this.lines.size()) {
/* 225 */       end = this.lines.size();
/*     */     }
/* 227 */     for (int yy = start; yy < end; yy++) {
/*     */       
/* 229 */       Line line = this.lines.get(yy);
/* 230 */       int y0 = this.y + yy * lineHeight;
/*     */       
/* 232 */       if (line.selected) {
/* 233 */         fillRect(queue, 0.2F, 0.2F, 1.0F, 0.3F, this.x, y0, this.width, lineHeight);
/*     */       }
/* 235 */       line.renderLine(queue, this.text, this.x + 4, y0 + yOff, (line.id < this.lastReadLine));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLineIndent(String newIndent) {
/* 241 */     this.newLineInset = newIndent;
/*     */   }
/*     */   
/*     */   public void addLine(String line) {
/* 245 */     addLine(line, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLine(List<MulticolorLineSegment> segments) {
/* 250 */     addExternalLine(segments);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addLine(String line, float r, float g, float b) {
/* 256 */     addExternalLine(line, r, g, b);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addExternalLine(String line, float r, float g, float b) {
/* 262 */     String lineToUse = line;
/* 263 */     while (lineToUse.contains("$bind:")) {
/*     */       
/* 265 */       int start = lineToUse.indexOf("$bind:");
/* 266 */       String bindArea = lineToUse.substring(start, lineToUse.indexOf("$", start + 1) + 1);
/* 267 */       if (bindArea.startsWith("$") && bindArea.endsWith("$")) {
/*     */         
/* 269 */         String replacement = WurmSettingsFX.getKeybind(bindArea.substring(6, bindArea.length() - 1).replaceAll("'", "\""));
/* 270 */         if (bindArea != null) {
/*     */           
/* 272 */           if (replacement == null) {
/* 273 */             lineToUse = lineToUse.replace(bindArea, "NO_BIND"); continue;
/*     */           } 
/* 275 */           lineToUse = lineToUse.replace(bindArea, replacement);
/*     */         } 
/*     */       } 
/*     */     } 
/* 279 */     Line newLine = new Line(lineToUse, r, g, b, this.lineCounter++);
/* 280 */     this.orgLines.add(newLine);
/* 281 */     cutLine(newLine);
/*     */ 
/*     */     
/* 284 */     if (this.maxLines > 0 && this.orgLines.size() > this.maxLines) {
/*     */       
/* 286 */       this.orgLines.remove(0);
/* 287 */       this.rebuild = true;
/*     */     }
/*     */     else {
/*     */       
/* 291 */       this.resize = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addExternalLine(List<MulticolorLineSegment> segments) {
/* 297 */     MulticolorLine newLine = new MulticolorLine(segments, this.lineCounter++);
/* 298 */     this.orgLines.add(newLine);
/* 299 */     cutLine(newLine);
/*     */ 
/*     */     
/* 302 */     if (this.maxLines > 0 && this.orgLines.size() > this.maxLines) {
/*     */       
/* 304 */       this.orgLines.remove(0);
/* 305 */       this.rebuild = true;
/*     */     }
/*     */     else {
/*     */       
/* 309 */       this.resize = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addVisibleLine(Line line) {
/* 315 */     this.lines.add(line);
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeLine(String line) {
/* 320 */     this.orgLines.remove(lineFor(line));
/* 321 */     this.rebuild = true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void cutLine(Line line) {
/* 326 */     if (this.useWrap) {
/*     */       
/* 328 */       char[] chars = line.text.toCharArray();
/* 329 */       if (line instanceof MulticolorLine) {
/* 330 */         cutLineMulticolor((MulticolorLine)line, chars, 0);
/*     */       } else {
/* 332 */         cutLine(line, chars, 0);
/*     */       } 
/*     */     } else {
/*     */       
/* 336 */       addVisibleLine(line);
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
/*     */   private void cutLine(Line line, char[] chars, int startIndex) {
/* 349 */     int maxTextWidth = this.width - 8 - ((startIndex > 0) ? this.text.getWidth(this.newLineInset) : 0);
/* 350 */     int len = chars.length;
/*     */     
/* 352 */     float measuredLength = 0.0F;
/* 353 */     int measuredUntil = startIndex;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 358 */     int pos = startIndex;
/*     */     
/* 360 */     while (measuredUntil < len) {
/*     */ 
/*     */       
/* 363 */       while (pos < len && chars[pos] != ' ') {
/* 364 */         pos++;
/*     */       }
/*     */       
/* 367 */       measuredLength += this.text.getWidth(chars, measuredUntil, pos - measuredUntil);
/* 368 */       int previousMeasure = measuredUntil;
/* 369 */       measuredUntil = pos;
/*     */ 
/*     */       
/* 372 */       if (measuredLength > maxTextWidth) {
/*     */ 
/*     */         
/* 375 */         if (startIndex != previousMeasure) {
/*     */           
/* 377 */           pos = previousMeasure;
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 382 */         pos = measuredUntil;
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */       
/* 388 */       while (pos < len && chars[pos] == ' ') {
/* 389 */         pos++;
/*     */       }
/*     */     } 
/*     */     
/* 393 */     String segment = ((startIndex > 0) ? this.newLineInset : "") + new String(chars, startIndex, pos - startIndex);
/*     */ 
/*     */     
/* 396 */     addVisibleLine(new Line(segment, line.r, line.g, line.b, line.id));
/*     */ 
/*     */     
/* 399 */     while (pos < len && chars[pos] == ' ') {
/* 400 */       pos++;
/*     */     }
/*     */     
/* 403 */     if (pos < len)
/*     */     {
/* 405 */       cutLine(line, chars, pos);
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
/*     */   private void cutLineMulticolor(MulticolorLine line, char[] chars, int startIndex) {
/* 418 */     int maxTextWidth = this.width - 8 - ((startIndex > 0) ? this.text.getWidth(this.newLineInset) : 0);
/* 419 */     int len = chars.length;
/*     */     
/* 421 */     float measuredLength = 0.0F;
/* 422 */     int measuredUntil = startIndex;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 427 */     int pos = startIndex;
/*     */     
/* 429 */     while (measuredUntil < len) {
/*     */ 
/*     */       
/* 432 */       while (pos < len && chars[pos] != ' ') {
/* 433 */         pos++;
/*     */       }
/*     */       
/* 436 */       measuredLength += this.text.getWidth(chars, measuredUntil, pos - measuredUntil);
/* 437 */       int previousMeasure = measuredUntil;
/* 438 */       measuredUntil = pos;
/*     */ 
/*     */       
/* 441 */       if (measuredLength > maxTextWidth) {
/*     */ 
/*     */         
/* 444 */         if (startIndex != previousMeasure) {
/*     */           
/* 446 */           pos = previousMeasure;
/*     */           
/*     */           break;
/*     */         } 
/*     */         
/* 451 */         pos = measuredUntil;
/*     */ 
/*     */         
/*     */         break;
/*     */       } 
/*     */       
/* 457 */       while (pos < len && chars[pos] == ' ') {
/* 458 */         pos++;
/*     */       }
/*     */     } 
/*     */     
/* 462 */     String segment = ((startIndex > 0) ? this.newLineInset : "") + new String(chars, startIndex, pos - startIndex);
/*     */ 
/*     */     
/* 465 */     int linelen = segment.length();
/*     */     
/* 467 */     ColoredChar[] colchars = new ColoredChar[linelen];
/* 468 */     int curPos = 0;
/*     */     
/* 470 */     if (startIndex > 0) {
/* 471 */       for (int j = 0; j < this.newLineInset.length(); j++) {
/*     */         
/* 473 */         colchars[j] = new ColoredChar(this.newLineInset.charAt(j), (byte)0);
/* 474 */         curPos++;
/*     */       } 
/*     */     }
/* 477 */     for (int i = 0; i < pos - startIndex; i++)
/*     */     {
/* 479 */       colchars[curPos + i] = new ColoredChar(segment.charAt(curPos + i), (byte)(int)(line.colchars[startIndex + i]).color);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 484 */     addVisibleLine(new MulticolorLine(colchars, line.id));
/*     */ 
/*     */     
/* 487 */     while (pos < len && chars[pos] == ' ') {
/* 488 */       pos++;
/*     */     }
/*     */     
/* 491 */     if (pos < len)
/*     */     {
/* 493 */       cutLineMulticolor(line, chars, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private Line lineFor(String lineText) {
/* 499 */     for (Line line : this.orgLines) {
/*     */       
/* 501 */       if (line.text.equals(lineText))
/*     */       {
/* 503 */         return line;
/*     */       }
/*     */     } 
/* 506 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean contains(String line) {
/* 511 */     return (lineFor(line) != null);
/*     */   }
/*     */ 
/*     */   
/*     */   final boolean isEmpty() {
/* 516 */     return this.lines.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   final Line getLineAt(int yPos) {
/* 521 */     int yy = (yPos - this.y) / getLineHeight();
/* 522 */     if (yy >= 0 && yy < this.lines.size())
/*     */     {
/* 524 */       return this.lines.get(yy);
/*     */     }
/* 526 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resize() {
/* 531 */     int w = this.width;
/* 532 */     if (!this.useWrap) {
/*     */       
/* 534 */       w = 0;
/* 535 */       for (Line line : this.lines) {
/*     */         
/* 537 */         if (line.width > w) {
/* 538 */           w = line.width;
/*     */         }
/*     */       } 
/* 541 */       w += 8;
/*     */     } 
/* 543 */     setSize(w, this.lines.size() * getLineHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   private int getLineHeight() {
/* 548 */     return this.text.getHeight() + 1;
/*     */   }
/*     */ 
/*     */   
/*     */   final void sort() {
/* 553 */     Collections.sort(this.orgLines);
/* 554 */     this.rebuild = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void gameTick() {
/* 560 */     if (this.rebuild || (this.useWrap && this.lastRebuildWidth != this.width)) {
/*     */ 
/*     */       
/* 563 */       this.lines.clear();
/*     */       
/* 565 */       for (Line line : this.orgLines)
/*     */       {
/* 567 */         cutLine(line);
/*     */       }
/*     */       
/* 570 */       this.lastRebuildWidth = this.width;
/* 571 */       this.rebuild = false;
/* 572 */       this.resize = true;
/*     */     } 
/*     */     
/* 575 */     if (this.resize) {
/*     */       
/* 577 */       resize();
/* 578 */       this.resize = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void markRead() {
/* 584 */     this.lastReadLine = this.lineCounter;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeAllLines() {
/* 589 */     this.orgLines.clear();
/* 590 */     this.rebuild = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/* 596 */     Line visibleLine = getLineAt(yMouse);
/* 597 */     if (visibleLine == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 602 */     Line orgLine = null;
/* 603 */     for (Line candidate : this.orgLines) {
/*     */       
/* 605 */       if (candidate.id == visibleLine.id) {
/*     */         
/* 607 */         orgLine = candidate;
/*     */         break;
/*     */       } 
/*     */     } 
/* 611 */     if (orgLine == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 616 */     WurmPopup popup = new WurmPopup("copy_menu", "Options", xMouse, yMouse);
/* 617 */     popup.addSeparator();
/*     */     
/* 619 */     final String copyLine = orgLine.text;
/* 620 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Copy line", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 625 */             Computer.setClipboardContents(copyLine);
/*     */           }
/*     */         });
/*     */     
/* 629 */     Pattern urlPattern = Pattern.compile("(https?://[^/ ]+)[^ ]*");
/* 630 */     Matcher urlMatcher = urlPattern.matcher(copyLine);
/* 631 */     while (urlMatcher.find()) {
/*     */       
/* 633 */       final String url = urlMatcher.group();
/* 634 */       String trimmedUrl = urlMatcher.group(1);
/* 635 */       if (trimmedUrl.length() < url.length())
/*     */       {
/* 637 */         trimmedUrl = trimmedUrl + "...";
/*     */       }
/*     */       
/* 640 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Copy " + trimmedUrl, null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 645 */               Computer.setClipboardContents(url);
/*     */             }
/*     */           });
/*     */       
/* 649 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Open in browser: " + trimmedUrl, null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 654 */               Computer.openURL(url);
/*     */             }
/*     */           });
/*     */     } 
/*     */ 
/*     */     
/* 660 */     String ownPlayerName = WurmClientBase.getUsername();
/* 661 */     Pattern nickPattern = Pattern.compile("<([a-zA-Z]+)>");
/* 662 */     Matcher nickMatcher = nickPattern.matcher(copyLine);
/*     */     
/* 664 */     Set<String> nicks = new TreeSet<>();
/* 665 */     String playerName = "";
/* 666 */     while (nickMatcher.find()) {
/*     */       
/* 668 */       nicks.add(nickMatcher.group(1));
/* 669 */       if (playerName.length() == 0)
/* 670 */         playerName = nickMatcher.group(1); 
/*     */     } 
/* 672 */     for (String nick : nicks) {
/*     */       
/* 674 */       if (nick.equalsIgnoreCase(ownPlayerName)) {
/*     */         continue;
/*     */       }
/* 677 */       WurmPopup nickPopup = new WurmPopup("nick_" + nick);
/*     */       
/* 679 */       nickPopup.getClass(); nickPopup.addButton(new WurmPopup.WPopupLiveButton(nickPopup, "Copy name", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 684 */               Computer.setClipboardContents(nick);
/*     */             }
/*     */           });
/* 687 */       nickPopup.getClass(); nickPopup.addButton(new WurmPopup.WPopupLiveButton(nickPopup, "Open chat", null)
/*     */           {
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 692 */               hud.openChat(nick);
/*     */             }
/*     */           });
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
/* 715 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupDeadButton(popup, nick, nickPopup));
/*     */     } 
/*     */     
/* 718 */     final List<Line> orgLinesFinal = this.orgLines;
/* 719 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Copy entire tab", null)
/*     */         {
/*     */           
/*     */           protected void handleLeftClick()
/*     */           {
/* 724 */             StringBuilder sb = new StringBuilder();
/* 725 */             for (WurmTextPanel.Line line : orgLinesFinal)
/*     */             {
/* 727 */               sb.append(line.text).append('\n');
/*     */             }
/* 729 */             Computer.setClipboardContents(sb.toString());
/*     */           }
/*     */         });
/*     */     
/* 733 */     if (hud.canSeeMgmt() && this.muteable) {
/*     */       
/* 735 */       final String pName = playerName;
/* 736 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Mute(warn) " + pName, null)
/*     */           {
/*     */ 
/*     */             
/*     */             protected void handleLeftClick()
/*     */             {
/* 742 */               hud.showMuteWindow(pName, copyLine);
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 747 */     hud.showPopupComponent(popup);
/*     */   }
/*     */ 
/*     */   
/*     */   void setIsMutable(boolean isMuteable) {
/* 752 */     this.muteable = isMuteable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   boolean isCenterable() {
/* 758 */     return !this.useWrap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void pick(PickData pickData, int xMouse, int yMouse) {
/* 764 */     if (this.hoverString != null)
/*     */     {
/* 766 */       pickData.addText(this.hoverString);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setHoverString(String description) {
/* 772 */     this.hoverString = description;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmTextPanel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */