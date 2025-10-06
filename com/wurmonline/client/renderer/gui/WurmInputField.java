/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.resources.textures.ResourceTextureLoader;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import com.wurmonline.client.util.Computer;
/*      */ import java.util.ArrayList;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ final class WurmInputField
/*      */   extends FlexComponent
/*      */ {
/*      */   boolean hasKbFocus;
/*   19 */   private int historyPosition = -1;
/*      */   private static final int MAX_HISTORY_LENGTH = 100;
/*   21 */   private final List<String> inputHistory = new ArrayList<>();
/*      */   
/*      */   private String input;
/*   24 */   private int editPos = 0;
/*   25 */   private int selectionStart = 0;
/*      */   
/*      */   private int lineHeight;
/*      */   int maxLines;
/*      */   boolean enabled = true;
/*      */   private boolean doubleClicked = false;
/*   31 */   String prompt = "] ";
/*   32 */   private int tick = 0;
/*   33 */   private int xTextOffs = 0;
/*   34 */   int maxInput = -1;
/*      */   
/*      */   private final InputFieldListener inputFieldListener;
/*      */   boolean simpleInput = false;
/*      */   boolean defaultFocusable = false;
/*      */   private int maxHeight;
/*      */   private boolean useBgTexture = true;
/*   41 */   private float bgR = 1.0F;
/*   42 */   private float bgG = 1.0F;
/*   43 */   private float bgB = 1.0F;
/*      */   
/*      */   private boolean usePenColor = false;
/*   46 */   private float penR = 1.0F;
/*   47 */   private float penG = 1.0F;
/*   48 */   private float penB = 1.0F;
/*      */   
/*      */   private boolean useLocalTexture = false;
/*      */   
/*      */   private Texture localTexture;
/*      */   
/*      */   private Texture localTextureTilingH;
/*   55 */   private int curX = 0;
/*   56 */   private int curY = 0;
/*      */ 
/*      */   
/*      */   private static final int TPOS_TILING_H = 109;
/*      */   
/*      */   private static final int TEX_HEIGHT = 16;
/*      */   
/*      */   private static final int TEX_WIDTH = 8;
/*      */ 
/*      */   
/*      */   WurmInputField(String name, InputFieldListener inputFieldListener) {
/*   67 */     this(name, inputFieldListener, 1, -1);
/*      */   }
/*      */ 
/*      */   
/*      */   WurmInputField(String name, InputFieldListener inputFieldListener, int maxlines, int maxChars) {
/*   72 */     super(name);
/*   73 */     this.inputFieldListener = inputFieldListener;
/*   74 */     this.input = "default input text size";
/*   75 */     this.lineHeight = this.text.getHeight() + 1;
/*   76 */     this.maxLines = maxlines;
/*   77 */     this.maxInput = maxChars;
/*      */     
/*   79 */     if (this.maxLines == 1) {
/*   80 */       this.maxHeight = this.lineHeight;
/*   81 */     } else if (this.maxLines < 0) {
/*   82 */       this.maxHeight = this.lineHeight;
/*      */     } else {
/*   84 */       this.maxHeight = this.lineHeight * this.maxLines;
/*      */     } 
/*   86 */     setSize(this.text.getWidth(this.input) + 8, this.maxHeight);
/*   87 */     this.input = "";
/*      */   }
/*      */ 
/*      */   
/*      */   protected void setLineHeight(int lineHeight) {
/*   92 */     this.lineHeight = lineHeight;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMaxLines(int maxlines) {
/*   97 */     this.maxLines = maxlines;
/*   98 */     if (this.maxLines == 1) {
/*   99 */       this.maxHeight = this.lineHeight;
/*  100 */     } else if (this.maxLines < 0) {
/*  101 */       this.maxHeight = this.lineHeight;
/*      */     } else {
/*  103 */       this.maxHeight = this.lineHeight * this.maxLines;
/*      */     } 
/*  105 */     setSize(this.width, this.maxHeight);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBackgroundColor(float r, float g, float b) {
/*  110 */     this.useBgTexture = false;
/*  111 */     this.bgR = r;
/*  112 */     this.bgG = g;
/*  113 */     this.bgB = b;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPenColor(float r, float g, float b) {
/*  118 */     this.usePenColor = true;
/*  119 */     this.penR = r;
/*  120 */     this.penG = g;
/*  121 */     this.penB = b;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBackgroundTexture(String themeName) {
/*  126 */     this.localTexture = (Texture)ResourceTextureLoader.getNearestTexture("img.gui.panel.".concat(themeName));
/*  127 */     this.localTextureTilingH = (Texture)ResourceTextureLoader.getNearestTexture("img.gui.tilinghorizontal.".concat(themeName));
/*  128 */     if (this.localTexture != null && this.localTextureTilingH != null) {
/*  129 */       this.useLocalTexture = true;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void renderComponent(Queue queue, float alpha) {
/*  135 */     if (this.useBgTexture || this.useLocalTexture) {
/*      */       
/*  137 */       int yo = 32;
/*      */ 
/*      */       
/*  140 */       drawTexture(queue, this.useLocalTexture ? this.localTexture : (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x, this.y, 8, this.maxHeight, 64, 48, 8, 16);
/*      */ 
/*      */       
/*  143 */       drawTexture(queue, this.useLocalTexture ? this.localTexture : (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + this.width - 8, this.y, 8, this.maxHeight, 88, 48, 8, 16);
/*      */ 
/*      */       
/*  146 */       if (this.width > 16)
/*      */       {
/*  148 */         drawTexTilingH(queue, this.useLocalTexture ? this.localTextureTilingH : (Texture)panelTextureTilingH, this.r, this.g, this.b, 1.0F, this.x + 8, this.y, this.width - 16, this.maxHeight, 109, 16);
/*      */       
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  155 */       float bgAlpha = Options.guiTransparancy.value() * 0.25F;
/*  156 */       fillRect(queue, this.bgR, this.bgG, this.bgB, bgAlpha, this.x, this.y, this.width, this.maxHeight);
/*      */     } 
/*      */     
/*  159 */     float tr = 1.0F;
/*  160 */     float tg = 1.0F;
/*  161 */     float tb = 1.0F;
/*  162 */     if (this.usePenColor) {
/*      */       
/*  164 */       tr = this.penR;
/*  165 */       tg = this.penG;
/*  166 */       tb = this.penB;
/*      */     } 
/*      */     
/*  169 */     if (this.maxLines == 1) {
/*      */       
/*  171 */       String str = this.prompt + this.input;
/*  172 */       int xCaret = this.text.getWidth(str.substring(0, this.editPos + this.prompt.length())) + 4;
/*  173 */       this.xTextOffs = 0;
/*  174 */       if (xCaret > this.width / 2) {
/*      */         
/*  176 */         this.xTextOffs = this.width / 2 - xCaret;
/*  177 */         int w = this.text.getWidth(str) + 4 + this.xTextOffs;
/*      */         
/*  179 */         if (w < this.width) {
/*  180 */           this.xTextOffs += this.width - w;
/*      */         }
/*  182 */         if (this.xTextOffs > 0) {
/*  183 */           this.xTextOffs = 0;
/*      */         }
/*      */       } 
/*  186 */       this.text.moveTo(this.x + 4 + this.xTextOffs, this.y + this.maxHeight);
/*  187 */       this.text.paint(queue, str, tr, tg, tb, 1.0F);
/*      */       
/*  189 */       if (this.hasKbFocus)
/*      */       {
/*  191 */         if (this.selectionStart != this.editPos)
/*      */         {
/*  193 */           int sStart = (this.editPos > this.selectionStart) ? this.selectionStart : this.editPos;
/*  194 */           int sEnd = (this.editPos > this.selectionStart) ? this.editPos : this.selectionStart;
/*      */           
/*  196 */           int xStart = this.text.getWidth(str.substring(0, sStart + this.prompt.length())) + 4;
/*  197 */           int xEnd = this.text.getWidth(str.substring(0, sEnd + this.prompt.length())) + 4;
/*      */ 
/*      */ 
/*      */           
/*  201 */           fillInvertRect(queue, 1.0F, 1.0F, 1.0F, 1.0F, this.x + this.xTextOffs + xStart - 1, this.y, xEnd - xStart + 1, this.maxHeight);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*  207 */         else if ((this.tick / 8 & 0x1) == 0)
/*      */         {
/*  209 */           this.text.moveTo(this.x + this.xTextOffs + xCaret - this.text.getWidth("|") / 3, this.y + this.maxHeight);
/*  210 */           this.text.paint(queue, "|");
/*      */         
/*      */         }
/*      */       
/*      */       }
/*      */     }
/*      */     else {
/*      */       
/*  218 */       List<String> subdivided = new LinkedList<>();
/*  219 */       subdivide(subdivided, this.input, textArea(), 0);
/*  220 */       int cHeight = this.lineHeight;
/*  221 */       for (String sub : subdivided) {
/*      */         
/*  223 */         this.text.moveTo(this.x + 4, this.y + cHeight);
/*  224 */         this.text.paint(queue, sub);
/*  225 */         cHeight += this.lineHeight;
/*      */       } 
/*      */       
/*  228 */       if (this.hasKbFocus)
/*      */       {
/*  230 */         if (this.selectionStart != this.editPos) {
/*      */           
/*  232 */           int startPos = (this.editPos > this.selectionStart) ? this.selectionStart : this.editPos;
/*  233 */           int endPos = (this.editPos > this.selectionStart) ? this.editPos : this.selectionStart;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  241 */           int runningTotal = 0;
/*  242 */           int xStart = 0;
/*  243 */           int yStart = 0;
/*  244 */           int xEnd = this.width;
/*  245 */           boolean looking4Start = true;
/*  246 */           for (String sub : subdivided)
/*      */           {
/*  248 */             if (looking4Start) {
/*      */               
/*  250 */               if (startPos <= sub.length() + runningTotal) {
/*      */ 
/*      */                 
/*  253 */                 xStart = this.text.getWidth(sub.substring(0, startPos - runningTotal)) + 4;
/*  254 */                 looking4Start = false;
/*      */               } 
/*      */             } else {
/*      */               
/*  258 */               xStart = 4;
/*      */             } 
/*  260 */             if (!looking4Start) {
/*      */               
/*  262 */               if (endPos <= sub.length() + runningTotal) {
/*  263 */                 xEnd = this.text.getWidth(sub.substring(0, endPos - runningTotal)) + 4;
/*      */               }
/*  265 */               fillInvertRect(queue, 1.0F, 1.0F, 1.0F, 1.0F, this.x + xStart - 1, this.y + yStart, xEnd - xStart + 1, this.lineHeight);
/*      */               
/*  267 */               if (endPos <= sub.length() + runningTotal)
/*      */                 break; 
/*      */             } 
/*  270 */             yStart += this.lineHeight;
/*  271 */             runningTotal += sub.length();
/*      */           
/*      */           }
/*      */         
/*      */         }
/*  276 */         else if ((this.tick / 8 & 0x1) == 0) {
/*      */ 
/*      */ 
/*      */           
/*  280 */           int runningTotal = 0;
/*  281 */           int xCaret = 0;
/*  282 */           int yCaret = this.lineHeight;
/*  283 */           for (String sub : subdivided) {
/*      */             
/*  285 */             if (this.editPos <= sub.length() + runningTotal) {
/*      */ 
/*      */               
/*  288 */               xCaret = this.text.getWidth(sub.substring(0, this.editPos - runningTotal)) + 4;
/*      */               break;
/*      */             } 
/*  291 */             yCaret += this.lineHeight;
/*  292 */             runningTotal += sub.length();
/*      */           } 
/*      */           
/*  295 */           this.text.moveTo(this.x + xCaret - this.text.getWidth("|") / 3, this.y + yCaret);
/*  296 */           this.text.paint(queue, "|");
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private int textArea() {
/*  305 */     return Math.max(this.width - 8, 10);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void componentResized() {
/*  312 */     if (this.maxLines == -1) {
/*      */       
/*  314 */       int newmax = (this.text.getWidth("n") + 1) * this.maxInput;
/*  315 */       this.maxHeight = this.lineHeight + this.lineHeight * newmax / textArea();
/*  316 */       this.height = this.maxHeight;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void keyReleased(int keyCode, char keyChar) {}
/*      */ 
/*      */ 
/*      */   
/*      */   protected void keyPressed(int keyCode, char keyChar) {
/*      */     int delMin, delMax;
/*  328 */     boolean isShiftDown = hud.isShiftDown();
/*  329 */     boolean isControlDown = hud.isControlDown();
/*      */     
/*  331 */     switch (keyCode) {
/*      */ 
/*      */       
/*      */       case 1:
/*  335 */         if (this.inputFieldListener != null) this.inputFieldListener.handleEscape(this);
/*      */         
/*      */         break;
/*      */ 
/*      */       
/*      */       case 200:
/*  341 */         if (this.maxLines == 1) {
/*      */           
/*  343 */           if (this.historyPosition == -1)
/*      */           {
/*  345 */             this.historyPosition = this.inputHistory.size();
/*      */           }
/*      */           
/*  348 */           if (this.historyPosition > 0) {
/*      */             
/*  350 */             this.historyPosition--;
/*  351 */             this.input = this.inputHistory.get(this.historyPosition);
/*  352 */             this.editPos = this.input.length();
/*  353 */             this.selectionStart = this.editPos;
/*      */             
/*  355 */             if (this.inputFieldListener != null)
/*      */             {
/*  357 */               this.inputFieldListener.handleInputChanged(this, this.input);
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/*      */           break;
/*      */         } 
/*      */         
/*  365 */         getXY();
/*  366 */         if (this.curY < this.lineHeight) {
/*  367 */           this.curX = 0;
/*      */         } else {
/*  369 */           this.curY -= this.lineHeight;
/*  370 */         }  this.editPos = getEditPos(this.curX + this.x, this.curY + this.y);
/*  371 */         if (!isShiftDown) {
/*  372 */           this.selectionStart = this.editPos;
/*      */         }
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 208:
/*  379 */         if (this.maxLines == 1) {
/*      */           
/*  381 */           if (this.historyPosition >= this.inputHistory.size() - 1 || this.historyPosition == -1) {
/*      */             
/*  383 */             this.input = "";
/*  384 */             this.editPos = this.input.length();
/*  385 */             this.historyPosition = -1;
/*      */           }
/*      */           else {
/*      */             
/*  389 */             this.historyPosition++;
/*  390 */             this.input = this.inputHistory.get(this.historyPosition);
/*  391 */             this.editPos = this.input.length();
/*      */           } 
/*  393 */           this.selectionStart = this.editPos;
/*  394 */           if (this.inputFieldListener != null)
/*      */           {
/*  396 */             this.inputFieldListener.handleInputChanged(this, this.input);
/*      */           }
/*      */ 
/*      */           
/*      */           break;
/*      */         } 
/*      */         
/*  403 */         getXY();
/*  404 */         this.curY += this.lineHeight;
/*  405 */         this.editPos = getEditPos(this.curX + this.x, this.curY + this.y);
/*  406 */         if (!isShiftDown) {
/*  407 */           this.selectionStart = this.editPos;
/*      */         }
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 203:
/*  415 */         if (!isControlDown) {
/*      */ 
/*      */           
/*  418 */           if (this.editPos > 0) {
/*  419 */             this.editPos--;
/*      */           }
/*      */           
/*  422 */           if (!isShiftDown) {
/*  423 */             this.selectionStart = this.editPos;
/*      */           }
/*      */           
/*      */           break;
/*      */         } 
/*  428 */         if (this.editPos > 0) {
/*  429 */           this.editPos = getPreviousWordStart();
/*      */         }
/*      */         
/*  432 */         if (!isShiftDown) {
/*  433 */           this.selectionStart = this.editPos;
/*      */         }
/*      */         break;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 205:
/*  441 */         if (!isControlDown) {
/*      */ 
/*      */           
/*  444 */           if (this.editPos < this.input.length()) {
/*  445 */             this.editPos++;
/*      */           }
/*      */           
/*  448 */           if (!isShiftDown) {
/*  449 */             this.selectionStart = this.editPos;
/*      */           }
/*      */           
/*      */           break;
/*      */         } 
/*  454 */         if (this.editPos < this.input.length()) {
/*  455 */           this.editPos = getNextWordStart();
/*      */         }
/*      */         
/*  458 */         if (!isShiftDown) {
/*  459 */           this.selectionStart = this.editPos;
/*      */         }
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 199:
/*  466 */         this.editPos = 0;
/*      */         
/*  468 */         if (!isShiftDown) this.selectionStart = this.editPos;
/*      */         
/*      */         break;
/*      */ 
/*      */       
/*      */       case 207:
/*  474 */         this.editPos = this.input.length();
/*      */         
/*  476 */         if (!isShiftDown) this.selectionStart = this.editPos;
/*      */         
/*      */         break;
/*      */ 
/*      */       
/*      */       case 211:
/*  482 */         if (!this.enabled) {
/*      */           break;
/*      */         }
/*  485 */         if (this.editPos != this.selectionStart) {
/*      */           
/*  487 */           int min = Math.min(this.editPos, this.selectionStart);
/*  488 */           int max = Math.max(this.editPos, this.selectionStart);
/*      */           
/*  490 */           this.input = this.input.substring(0, min) + this.input.substring(max);
/*  491 */           this.editPos = min;
/*  492 */           this.selectionStart = this.editPos;
/*      */           
/*  494 */           if (this.inputFieldListener != null)
/*      */           {
/*  496 */             this.inputFieldListener.handleInputChanged(this, this.input); } 
/*      */           break;
/*      */         } 
/*  499 */         if (isShiftDown && !isControlDown) {
/*      */           break;
/*      */         }
/*      */         
/*  503 */         if (this.editPos < this.input.length()) {
/*      */           int until;
/*      */           
/*  506 */           if (isControlDown && isShiftDown) {
/*      */             
/*  508 */             this.input = this.input.substring(0, this.editPos);
/*      */             
/*  510 */             this.selectionStart = this.editPos;
/*      */             
/*  512 */             if (this.inputFieldListener != null)
/*      */             {
/*  514 */               this.inputFieldListener.handleInputChanged(this, this.input);
/*      */             }
/*      */ 
/*      */             
/*      */             break;
/*      */           } 
/*      */           
/*  521 */           if (isControlDown) {
/*      */             
/*  523 */             until = getNextWordStart();
/*      */           
/*      */           }
/*      */           else {
/*      */             
/*  528 */             until = this.editPos + 1;
/*      */           } 
/*  530 */           this.input = this.input.substring(0, this.editPos) + this.input.substring(until);
/*      */           
/*  532 */           if (this.inputFieldListener != null)
/*      */           {
/*  534 */             this.inputFieldListener.handleInputChanged(this, this.input);
/*      */           }
/*      */         } 
/*      */         break;
/*      */ 
/*      */ 
/*      */       
/*      */       case 14:
/*  542 */         if (!this.enabled) {
/*      */           break;
/*      */         }
/*      */ 
/*      */         
/*  547 */         if (this.editPos != this.selectionStart) {
/*      */           
/*  549 */           delMin = Math.min(this.editPos, this.selectionStart);
/*  550 */           delMax = Math.max(this.editPos, this.selectionStart);
/*      */         }
/*  552 */         else if (this.editPos > 0) {
/*      */ 
/*      */           
/*  555 */           if (isControlDown) {
/*      */             
/*  557 */             delMin = getPreviousWordStart();
/*      */           
/*      */           }
/*      */           else {
/*      */             
/*  562 */             delMin = this.editPos - 1;
/*      */           } 
/*  564 */           delMax = this.editPos;
/*      */         } else {
/*      */           break;
/*      */         } 
/*      */ 
/*      */         
/*  570 */         this.input = this.input.substring(0, delMin) + this.input.substring(delMax);
/*  571 */         this.editPos = delMin;
/*  572 */         this.selectionStart = this.editPos;
/*      */         
/*  574 */         if (this.inputFieldListener != null)
/*      */         {
/*  576 */           this.inputFieldListener.handleInputChanged(this, this.input);
/*      */         }
/*      */         break;
/*      */ 
/*      */       
/*      */       case 30:
/*  582 */         if (!Options.disableSelectAllShortcut.value() && isControlDown)
/*      */         {
/*  584 */           selectAll();
/*      */         }
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private int getNextWordStart() {
/*  596 */     int startPos = this.editPos;
/*      */ 
/*      */     
/*  599 */     while (startPos < this.input.length() && this.input.charAt(startPos) != ' ') {
/*  600 */       startPos++;
/*      */     }
/*      */     
/*  603 */     while (startPos < this.input.length() && this.input.charAt(startPos) == ' ') {
/*  604 */       startPos++;
/*      */     }
/*  606 */     return startPos;
/*      */   }
/*      */ 
/*      */   
/*      */   private int getPreviousWordStart() {
/*  611 */     int startPos = this.editPos;
/*      */ 
/*      */     
/*  614 */     while (startPos > 0 && this.input.charAt(startPos - 1) == ' ') {
/*  615 */       startPos--;
/*      */     }
/*      */     
/*  618 */     while (startPos > 0 && this.input.charAt(startPos - 1) != ' ') {
/*  619 */       startPos--;
/*      */     }
/*  621 */     return startPos;
/*      */   }
/*      */ 
/*      */   
/*      */   private void paste() {
/*  626 */     if (!this.enabled) {
/*      */       return;
/*      */     }
/*      */     
/*  630 */     String copied = Computer.readClipboardContents().replace('\n', ' ');
/*      */     
/*  632 */     if (copied != null) {
/*      */       
/*  634 */       if (this.editPos != this.selectionStart) {
/*      */         
/*  636 */         int sStart = (this.editPos >= this.selectionStart) ? this.selectionStart : this.editPos;
/*  637 */         int sEnd = (this.editPos >= this.selectionStart) ? this.editPos : this.selectionStart;
/*  638 */         String str1 = this.input.substring(0, sStart);
/*  639 */         String str2 = this.input.substring(sEnd, this.input.length());
/*  640 */         this.input = str1 + str2;
/*  641 */         this.editPos = sStart;
/*      */       } 
/*      */       
/*  644 */       String pre = this.input.substring(0, this.editPos);
/*  645 */       String post = this.input.substring(this.editPos);
/*  646 */       this.input = pre + copied + post;
/*  647 */       this.editPos += copied.length();
/*  648 */       if (this.maxInput > 0 && this.input.length() > this.maxInput) {
/*      */         
/*  650 */         this.input = this.input.substring(0, this.maxInput);
/*  651 */         if (this.editPos > this.input.length())
/*  652 */           this.editPos = this.input.length(); 
/*      */       } 
/*  654 */       this.selectionStart = this.editPos;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void cut() {
/*  660 */     if (!this.enabled) {
/*  661 */       copy();
/*  662 */     } else if (this.editPos != this.selectionStart) {
/*      */       
/*  664 */       int sStart = (this.editPos >= this.selectionStart) ? this.selectionStart : this.editPos;
/*  665 */       int sEnd = (this.editPos >= this.selectionStart) ? this.editPos : this.selectionStart;
/*  666 */       String pre = this.input.substring(0, sStart);
/*  667 */       String toCopy = this.input.substring(sStart, sEnd);
/*  668 */       String post = this.input.substring(sEnd, this.input.length());
/*      */       
/*  670 */       Computer.setClipboardContents(toCopy);
/*      */       
/*  672 */       this.input = pre + post;
/*  673 */       this.editPos = sStart;
/*  674 */       this.selectionStart = this.editPos;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void copy() {
/*  680 */     if (this.editPos != this.selectionStart) {
/*      */       
/*  682 */       int sStart = (this.editPos >= this.selectionStart) ? this.selectionStart : this.editPos;
/*  683 */       int sEnd = (this.editPos >= this.selectionStart) ? this.editPos : this.selectionStart;
/*      */       
/*  685 */       String toCopy = this.input.substring(sStart, sEnd);
/*      */ 
/*      */       
/*  688 */       Computer.setClipboardContents(toCopy);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void keyTyped(char keyChar) {
/*  694 */     if (!this.enabled) {
/*      */       return;
/*      */     }
/*  697 */     char c = keyChar;
/*      */     
/*  699 */     if (c == '\030') {
/*      */       
/*  701 */       cut();
/*      */     }
/*  703 */     else if (c == '\003') {
/*      */       
/*  705 */       copy();
/*      */     }
/*  707 */     else if (c == '\026') {
/*      */       
/*  709 */       paste();
/*      */     }
/*  711 */     else if (c == '\n' || c == '\r') {
/*      */       
/*  713 */       String originalInput = this.input;
/*      */       
/*  715 */       if (!this.simpleInput) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  720 */         if (this.inputHistory.isEmpty() || !((String)this.inputHistory.get(this.inputHistory.size() - 1)).equals(this.input)) {
/*      */           
/*  722 */           this.inputHistory.add(this.input);
/*  723 */           while (this.inputHistory.size() > 100) {
/*  724 */             this.inputHistory.remove(0);
/*      */           }
/*      */         } 
/*  727 */         this.historyPosition = -1;
/*      */         
/*  729 */         this.input = "";
/*  730 */         this.editPos = this.input.length();
/*  731 */         this.selectionStart = this.editPos;
/*      */       } 
/*      */ 
/*      */       
/*  735 */       hud.stopTyping();
/*      */       
/*  737 */       if (this.inputFieldListener != null)
/*      */       {
/*  739 */         this.inputFieldListener.handleInput(originalInput);
/*      */       }
/*      */     }
/*  742 */     else if (c != '') {
/*      */ 
/*      */ 
/*      */       
/*  746 */       if (c != '\b')
/*      */       {
/*      */ 
/*      */         
/*  750 */         if (c >= ' ') {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  756 */           if (this.editPos != this.selectionStart) {
/*      */             
/*  758 */             int sStart = (this.editPos >= this.selectionStart) ? this.selectionStart : this.editPos;
/*  759 */             int sEnd = (this.editPos >= this.selectionStart) ? this.editPos : this.selectionStart;
/*  760 */             String str1 = this.input.substring(0, sStart);
/*  761 */             String str2 = this.input.substring(sEnd, this.input.length());
/*  762 */             this.input = str1 + str2;
/*  763 */             this.editPos = sStart;
/*      */           } 
/*      */           
/*  766 */           String pre = this.input.substring(0, this.editPos);
/*  767 */           String post = this.input.substring(this.editPos);
/*  768 */           this.input = pre + c + post;
/*  769 */           this.editPos++;
/*  770 */           if (this.maxInput > 0 && this.input.length() > this.maxInput) {
/*      */             
/*  772 */             this.input = this.input.substring(0, this.maxInput);
/*  773 */             if (this.editPos > this.input.length()) this.editPos = this.input.length(); 
/*      */           } 
/*  775 */           this.selectionStart = this.editPos;
/*  776 */           if (this.inputFieldListener != null)
/*      */           {
/*  778 */             this.inputFieldListener.handleInputChanged(this, this.input); } 
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void selectAll() {
/*  785 */     this.editPos = this.input.length();
/*  786 */     this.selectionStart = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void gameTick() {
/*  792 */     this.tick++;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void setTextMoveToEnd(String text) {
/*  802 */     setText(text);
/*  803 */     this.editPos = this.input.length();
/*  804 */     this.selectionStart = this.editPos;
/*      */   }
/*      */ 
/*      */   
/*      */   void setTextAndSelect(String text) {
/*  809 */     setText(text);
/*  810 */     if (this.enabled) {
/*  811 */       this.editPos = this.input.length();
/*      */     } else {
/*  813 */       this.editPos = 0;
/*  814 */     }  this.selectionStart = 0;
/*      */   }
/*      */ 
/*      */   
/*      */   void setText(String text) {
/*  819 */     if (this.editPos > text.length())
/*  820 */       this.editPos = 0; 
/*  821 */     this.selectionStart = 0;
/*  822 */     this.input = text;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void setKbFocus(boolean hasKbFocus) {
/*  827 */     this.hasKbFocus = hasKbFocus;
/*      */   }
/*      */ 
/*      */   
/*      */   private void getXY() {
/*  832 */     List<String> subdivided = new LinkedList<>();
/*  833 */     subdivide(subdivided, this.input, textArea(), 0);
/*  834 */     int runningTotal = 0;
/*  835 */     this.curX = 0;
/*  836 */     this.curY = 0;
/*  837 */     for (String sub : subdivided) {
/*      */       
/*  839 */       if (this.editPos <= sub.length() + runningTotal) {
/*      */ 
/*      */         
/*  842 */         this.curX = this.text.getWidth(sub.substring(0, this.editPos - runningTotal)) + 4;
/*      */         break;
/*      */       } 
/*  845 */       this.curY += this.lineHeight;
/*  846 */       runningTotal += sub.length();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private int getEditPos(int xPos, int yPos) {
/*  853 */     if (this.maxLines == 1) {
/*      */       
/*  855 */       int i = this.x + 4 + this.xTextOffs + this.text.getWidth(this.prompt);
/*  856 */       int j = 0;
/*  857 */       int k = 0;
/*  858 */       int m = 0;
/*  859 */       while (j < this.input.length()) {
/*      */ 
/*      */         
/*  862 */         k = this.text.getWidth(this.input.substring(0, j)) + this.text.getWidth(Character.toString(this.input.charAt(j))) / 2;
/*  863 */         if (i + k >= xPos) {
/*  864 */           return m;
/*      */         }
/*  866 */         m++;
/*  867 */         j++;
/*      */       } 
/*  869 */       return this.input.length();
/*      */     } 
/*      */ 
/*      */     
/*  873 */     int xTextStart = this.x + 4;
/*  874 */     int runningTotal = 0;
/*  875 */     List<String> subdivided = new LinkedList<>();
/*  876 */     subdivide(subdivided, this.input, textArea(), 0);
/*  877 */     String str = "";
/*  878 */     int cHeight = this.lineHeight;
/*  879 */     for (String sub : subdivided) {
/*      */       
/*  881 */       if (cHeight > yPos - this.y) {
/*      */         
/*  883 */         str = sub;
/*      */         break;
/*      */       } 
/*  886 */       cHeight += this.lineHeight;
/*  887 */       runningTotal += sub.length();
/*      */     } 
/*  889 */     int xx = 0;
/*  890 */     int estimatedEditPos = 0;
/*  891 */     int lastGood = estimatedEditPos;
/*  892 */     while (estimatedEditPos < str.length()) {
/*      */ 
/*      */       
/*  895 */       xx = this.text.getWidth(str.substring(0, estimatedEditPos)) + this.text.getWidth(Character.toString(str.charAt(estimatedEditPos))) / 2;
/*  896 */       if (xTextStart + xx >= xPos) {
/*  897 */         return lastGood + runningTotal;
/*      */       }
/*  899 */       lastGood++;
/*  900 */       estimatedEditPos++;
/*      */     } 
/*      */     
/*  903 */     return str.length() + runningTotal;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void leftReleased(int xMouse, int yMouse) {
/*  909 */     if (!this.doubleClicked) {
/*      */       
/*  911 */       this.editPos = getEditPos(xMouse, yMouse);
/*      */     }
/*      */     else {
/*      */       
/*  915 */       this.doubleClicked = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void mouseDragged(int xMouse, int yMouse) {
/*  922 */     this.editPos = getEditPos(xMouse, yMouse);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  928 */     this.editPos = getEditPos(xMouse, yMouse);
/*  929 */     this.selectionStart = this.editPos;
/*      */     
/*  931 */     if (clickCount == 2) {
/*      */       
/*  933 */       this.doubleClicked = true;
/*  934 */       selectWordAtPosition(this.editPos);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void selectWordAtPosition(int pos) {
/*  940 */     if (this.editPos >= this.input.length() || Character.isWhitespace(this.input.charAt(this.editPos))) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  945 */     int startPos = pos;
/*  946 */     while (startPos != 0 && !Character.isWhitespace(this.input.charAt(startPos - 1))) {
/*  947 */       startPos--;
/*      */     }
/*      */     
/*  950 */     int endPos = pos;
/*  951 */     while (endPos != this.input.length() && !Character.isWhitespace(this.input.charAt(endPos))) {
/*  952 */       endPos++;
/*      */     }
/*      */     
/*  955 */     this.selectionStart = startPos;
/*  956 */     this.editPos = endPos;
/*      */   }
/*      */ 
/*      */   
/*      */   void setMaxInput(int i) {
/*  961 */     this.maxInput = i;
/*      */   }
/*      */ 
/*      */   
/*      */   String getText() {
/*  966 */     return this.input;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void subdivide(List<String> output, String line, int maxAllowedWidth, int startIndex) {
/*  972 */     int len = line.length();
/*  973 */     char[] chars = line.toCharArray();
/*      */     
/*  975 */     float measuredLength = 0.0F;
/*  976 */     int measuredUntil = startIndex;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  981 */     int pos = startIndex;
/*      */     
/*  983 */     while (measuredUntil < len) {
/*      */ 
/*      */       
/*  986 */       while (pos < len && line.charAt(pos) != ' ') {
/*  987 */         pos++;
/*      */       }
/*      */       
/*  990 */       while (pos < len && line.charAt(pos) == ' ') {
/*  991 */         pos++;
/*      */       }
/*      */       
/*  994 */       measuredLength += this.text.getWidth(chars, measuredUntil, pos - measuredUntil);
/*  995 */       int previousMeasure = measuredUntil;
/*  996 */       measuredUntil = pos;
/*      */ 
/*      */       
/*  999 */       if (measuredLength > maxAllowedWidth) {
/*      */ 
/*      */         
/* 1002 */         if (startIndex != previousMeasure) {
/*      */           
/* 1004 */           pos = previousMeasure;
/*      */ 
/*      */           
/*      */           break;
/*      */         } 
/*      */         
/* 1010 */         pos = startIndex;
/* 1011 */         while (pos < len && this.text.getWidth(chars, startIndex, pos - startIndex) < maxAllowedWidth) {
/* 1012 */           pos++;
/*      */         }
/*      */         
/* 1015 */         if (pos > chars.length) {
/* 1016 */           pos = chars.length;
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/* 1023 */     String segment = new String(chars, startIndex, pos - startIndex);
/*      */ 
/*      */     
/* 1026 */     output.add(segment);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1033 */     if (pos < len)
/*      */     {
/* 1035 */       subdivide(output, line, maxAllowedWidth, pos);
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmInputField.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */