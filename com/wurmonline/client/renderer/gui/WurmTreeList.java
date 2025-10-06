/*      */ package com.wurmonline.client.renderer.gui;
/*      */ 
/*      */ import com.wurmonline.client.options.Options;
/*      */ import com.wurmonline.client.renderer.Matrix;
/*      */ import com.wurmonline.client.renderer.PickData;
/*      */ import com.wurmonline.client.renderer.backend.Primitive;
/*      */ import com.wurmonline.client.renderer.backend.Queue;
/*      */ import com.wurmonline.client.renderer.backend.RenderState;
/*      */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*      */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*      */ import com.wurmonline.client.resources.textures.Texture;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.text.DecimalFormat;
/*      */ import java.text.DecimalFormatSymbols;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class WurmTreeList<T extends TreeListItem>
/*      */   extends WurmBorderPanel
/*      */   implements ButtonListener
/*      */ {
/*   26 */   private final Matrix matrixCheckbox = Matrix.createIdentity();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*   32 */   private static final VertexBuffer vboCheckbox = VertexBuffer.create(VertexBuffer.Usage.GUI, 12, true, false, false, false, false, 0, 0, false, true); static {
/*   33 */     FloatBuffer vertex = vboCheckbox.lock();
/*      */     
/*   35 */     vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F);
/*   36 */     vertex.put(9.0F); vertex.put(0.0F); vertex.put(0.0F);
/*      */     
/*   38 */     vertex.put(0.0F); vertex.put(8.0F); vertex.put(0.0F);
/*   39 */     vertex.put(9.0F); vertex.put(8.0F); vertex.put(0.0F);
/*      */     
/*   41 */     vertex.put(0.0F); vertex.put(0.0F); vertex.put(0.0F);
/*   42 */     vertex.put(0.0F); vertex.put(9.0F); vertex.put(0.0F);
/*      */     
/*   44 */     vertex.put(9.0F); vertex.put(0.0F); vertex.put(0.0F);
/*   45 */     vertex.put(9.0F); vertex.put(8.0F); vertex.put(0.0F);
/*      */     
/*   47 */     vertex.put(2.0F); vertex.put(1.0F); vertex.put(0.0F);
/*   48 */     vertex.put(7.0F); vertex.put(6.0F); vertex.put(0.0F);
/*      */     
/*   50 */     vertex.put(7.0F); vertex.put(1.0F); vertex.put(0.0F);
/*   51 */     vertex.put(2.0F); vertex.put(6.0F); vertex.put(0.0F);
/*      */     
/*   53 */     vboCheckbox.unlock();
/*      */     
/*   55 */     DecimalFormat decFormat = new DecimalFormat();
/*   56 */     DecimalFormatSymbols decSymbols = decFormat.getDecimalFormatSymbols();
/*   57 */     decimalSeparator = decSymbols.getDecimalSeparator();
/*      */   }
/*      */   
/*      */   private static final char decimalSeparator;
/*      */   
/*      */   class TreeListButton extends WButton {
/*      */     final int index;
/*      */     
/*      */     TreeListButton(int index, String aLabel) {
/*   66 */       super(aLabel, WurmTreeList.this);
/*   67 */       this.index = index;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   class TreeListPanel
/*      */     extends FlexComponent
/*      */   {
/*      */     private int start;
/*      */     
/*      */     private int end;
/*      */     private WTreeListNode<T> dragCandidate;
/*      */     private int xDragStart;
/*      */     private int yDragStart;
/*      */     private boolean clickUsedControl;
/*      */     WTreeListNode<T> selectionStart;
/*      */     
/*      */     TreeListPanel(String name) {
/*   85 */       super(name);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected void renderComponent(Queue queue, float alpha) {
/*   92 */       if (WurmTreeList.this.shouldRecalcLines) {
/*      */         
/*   94 */         WurmTreeList.this.recalcLines();
/*   95 */         WurmTreeList.this.shouldRecalcLines = false;
/*      */       } 
/*      */       
/*   98 */       this.start = (HeadsUpDisplay.scissor.getStartY() - this.y) / WurmTreeList.this.lineHeight;
/*   99 */       this.end = (HeadsUpDisplay.scissor.getEndY() - this.y) / WurmTreeList.this.lineHeight + 1;
/*      */       
/*  101 */       if (this.start < 0)
/*  102 */         this.start = 0; 
/*  103 */       if (this.end > WurmTreeList.this.lines.size())
/*  104 */         this.end = WurmTreeList.this.lines.size(); 
/*  105 */       for (int yy = this.start; yy < this.end; yy++) {
/*      */         
/*  107 */         boolean lineSelected = ((WTreeListNode)WurmTreeList.this.lines.get(yy)).isSelected();
/*      */         
/*  109 */         if (lineSelected) {
/*      */           
/*  111 */           boolean lastLineSelected = (yy > 0 && ((WTreeListNode)WurmTreeList.this.lines.get(yy - 1)).isSelected());
/*  112 */           boolean nextLineSelected = (yy < WurmTreeList.this.lines.size() - 1 && ((WTreeListNode)WurmTreeList.this.lines.get(yy + 1)).isSelected());
/*      */           
/*  114 */           fillRect(queue, 0.0F, 0.0F, 1.0F, 0.2F, this.x, this.y + yy * WurmTreeList.this.lineHeight, this.width, WurmTreeList.this.lineHeight);
/*      */           
/*  116 */           if (!lastLineSelected) {
/*      */             
/*  118 */             fillRect(queue, 0.0F, 0.0F, 1.0F, 0.2F, this.x, this.y + yy * WurmTreeList.this.lineHeight, this.width, 2);
/*  119 */             fillRect(queue, 1.0F, 1.0F, 1.0F, 0.2F, this.x, this.y + yy * WurmTreeList.this.lineHeight, this.width, 1);
/*      */           } 
/*      */           
/*  122 */           if (!nextLineSelected)
/*      */           {
/*  124 */             fillRect(queue, 0.0F, 0.0F, 1.0F, 0.2F, this.x, this.y + yy * WurmTreeList.this.lineHeight + WurmTreeList.this.lineHeight - 2, this.width, 2);
/*  125 */             fillRect(queue, 1.0F, 1.0F, 1.0F, 0.2F, this.x, this.y + yy * WurmTreeList.this.lineHeight + WurmTreeList.this.lineHeight - 1, this.width, 1);
/*      */           
/*      */           }
/*      */         
/*      */         }
/*  130 */         else if ((yy & 0x1) == 1) {
/*      */           
/*  132 */           fillRect(queue, 0.0F, 0.0F, 0.0F, 0.1F, this.x, this.y + yy * WurmTreeList.this.lineHeight, this.width, WurmTreeList.this.lineHeight);
/*      */         } 
/*      */ 
/*      */         
/*  136 */         if (((WTreeListNode)WurmTreeList.this.lines.get(yy)).isHovered()) {
/*      */           
/*  138 */           fillRect(queue, 1.0F, 1.0F, 1.0F, 0.3F, this.x, this.y + yy * WurmTreeList.this.lineHeight, this.width, 2);
/*      */           
/*  140 */           fillRect(queue, 1.0F, 1.0F, 1.0F, 0.3F, this.x, this.y + yy * WurmTreeList.this.lineHeight, this.width, 1);
/*  141 */           fillRect(queue, 1.0F, 1.0F, 1.0F, 0.3F, this.x, this.y + yy * WurmTreeList.this.lineHeight + WurmTreeList.this.lineHeight - 2, this.width, 2);
/*      */           
/*  143 */           ((WTreeListNode)WurmTreeList.this.lines.get(yy)).setHovered(false);
/*      */         } 
/*      */       } 
/*      */       
/*  147 */       int fixedWidth = WurmTreeList.this.commonWidth + (WurmTreeList.this.hasImpColumn ? 16 : 0);
/*      */       try {
/*  149 */         if (HeadsUpDisplay.scissor.pushClip(this.x, this.y, this.width - 4 - fixedWidth, this.height)) {
/*      */           
/*  151 */           Primitive expandprim = queue.reservePrimitive();
/*  152 */           expandprim.copyStateFrom(RenderState.RENDERSTATE_DEFAULT);
/*  153 */           expandprim.depthtest = Primitive.TestFunc.ALWAYS;
/*  154 */           expandprim.depthwrite = false;
/*  155 */           expandprim.index = null;
/*  156 */           expandprim.vertex = VertexBuffer.create(VertexBuffer.Usage.GUI, 12 * (this.end - this.start), true, false, false, false, false, 0, 0, false, false);
/*  157 */           expandprim.destroyBuffers = true;
/*  158 */           expandprim.type = Primitive.Type.LINES;
/*  159 */           expandprim.texture[0] = null;
/*  160 */           expandprim.texture[1] = null;
/*  161 */           expandprim.texenv[0] = Primitive.TexEnv.MODULATE;
/*  162 */           expandprim.lightManager = null;
/*  163 */           expandprim.program = null;
/*  164 */           expandprim.setColor(null);
/*      */           
/*  166 */           FloatBuffer expandvertex = expandprim.vertex.lock();
/*  167 */           int expandnum = 0;
/*      */           int i;
/*  169 */           for (i = this.start; i < this.end; i++) {
/*      */             
/*  171 */             WTreeListNode<T> node = WurmTreeList.this.lines.get(i);
/*      */ 
/*      */             
/*  174 */             if (node.children.size() > 0 || node.item.isContainer()) {
/*      */               
/*  176 */               float x0 = (this.x + (node.depth - 1) * 16) + 0.5F;
/*  177 */               float y0 = (this.y + i * WurmTreeList.this.lineHeight) + 0.5F;
/*      */               
/*  179 */               int z0 = 3;
/*  180 */               int z1 = 13;
/*      */               
/*  182 */               int z2 = 5;
/*  183 */               int z3 = 8;
/*  184 */               int z4 = 12;
/*      */               
/*  186 */               expandvertex.put(x0 + 3.0F); expandvertex.put(y0 + 3.0F); expandvertex.put(0.0F);
/*  187 */               expandvertex.put(x0 + 13.0F); expandvertex.put(y0 + 3.0F); expandvertex.put(0.0F); expandnum++;
/*      */               
/*  189 */               expandvertex.put(x0 + 13.0F); expandvertex.put(y0 + 3.0F); expandvertex.put(0.0F);
/*  190 */               expandvertex.put(x0 + 13.0F); expandvertex.put(y0 + 13.0F); expandvertex.put(0.0F); expandnum++;
/*      */               
/*  192 */               expandvertex.put(x0 + 13.0F); expandvertex.put(y0 + 13.0F); expandvertex.put(0.0F);
/*  193 */               expandvertex.put(x0 + 3.0F); expandvertex.put(y0 + 13.0F); expandvertex.put(0.0F); expandnum++;
/*      */               
/*  195 */               expandvertex.put(x0 + 3.0F); expandvertex.put(y0 + 13.0F); expandvertex.put(0.0F);
/*  196 */               expandvertex.put(x0 + 3.0F); expandvertex.put(y0 + 3.0F); expandvertex.put(0.0F); expandnum++;
/*      */               
/*  198 */               if (node.children.size() > 0) {
/*      */                 
/*  200 */                 expandvertex.put(x0 + 5.0F); expandvertex.put(y0 + 8.0F); expandvertex.put(0.0F);
/*  201 */                 expandvertex.put(x0 + 12.0F); expandvertex.put(y0 + 8.0F); expandvertex.put(0.0F); expandnum++;
/*      */                 
/*  203 */                 if (!node.isOpen()) {
/*      */                   
/*  205 */                   expandvertex.put(x0 + 8.0F); expandvertex.put(y0 + 5.0F); expandvertex.put(0.0F);
/*  206 */                   expandvertex.put(x0 + 8.0F); expandvertex.put(y0 + 12.0F); expandvertex.put(0.0F); expandnum++;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */           } 
/*  211 */           expandprim.vertex.unlock();
/*  212 */           expandprim.num = expandnum;
/*  213 */           expandprim.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*  214 */           queue.queue(expandprim, null);
/*      */           
/*  216 */           for (i = this.start; i < this.end; i++) {
/*      */             
/*  218 */             WTreeListNode<T> node = WurmTreeList.this.lines.get(i);
/*      */             
/*  220 */             Texture icon = node.item.getIcon();
/*  221 */             node.item.isBeingRenderered();
/*      */             
/*  223 */             this.text.moveTo(this.x + node.depth * 16 + 4 + ((icon != null) ? 16 : 0), this.y + WurmTreeList.this.lineHeight - 2 + i * WurmTreeList.this.lineHeight);
/*  224 */             this.text.paint(queue, node.item.getName(), node.item.getR(), node.item.getG(), node.item.getB(), 1.0F);
/*      */             
/*  226 */             if (icon != null) {
/*      */               
/*  228 */               int j = node.depth;
/*  229 */               boolean unfinished = node.item.getName().toLowerCase().startsWith("unfinished");
/*      */               
/*  231 */               drawTexture(queue, icon, unfinished ? 0.5F : 1.0F, unfinished ? 0.5F : 1.0F, unfinished ? 0.5F : 1.0F, unfinished ? 0.4F : 1.0F, this.x + j * 16, this.y + i * WurmTreeList.this
/*      */                   
/*  233 */                   .lineHeight, 16, 16, 0, 0, 256, 256);
/*      */ 
/*      */ 
/*      */               
/*  237 */               int tempIndex = node.item.getTemperatureIndex();
/*  238 */               if (tempIndex > 0) {
/*  239 */                 drawTexture(queue, (Texture)panelTexture, this.r, this.g, this.b, 1.0F, this.x + j * 16, this.y + i * WurmTreeList.this.lineHeight, 16, 16, 80 + tempIndex * 16, 16, 16, 16);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } finally {
/*  245 */         HeadsUpDisplay.scissor.popClip();
/*      */       } 
/*      */       try {
/*  248 */         if (HeadsUpDisplay.scissor.pushClip(this.x + this.width - 4 - fixedWidth, this.y, fixedWidth + 4, this.height))
/*      */         {
/*  250 */           for (int i = this.start; i < this.end; i++) {
/*      */             
/*  252 */             WTreeListNode<T> node = WurmTreeList.this.lines.get(i);
/*      */             
/*  254 */             int startX = this.x + this.width - 4 - fixedWidth;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  260 */             int curX = startX;
/*      */ 
/*      */             
/*  263 */             for (int j = 0; j < WurmTreeList.this.columnWidths.length; j++) {
/*      */ 
/*      */               
/*  266 */               if (node.item.hasCheckbox(j)) {
/*      */ 
/*      */                 
/*  269 */                 int dy = (WurmTreeList.this.lineHeight - 8) / 2;
/*  270 */                 float y0 = (this.y + i * WurmTreeList.this.lineHeight) + 0.5F + dy;
/*  271 */                 float x0 = (curX + 12);
/*      */                 
/*  273 */                 Primitive prim = queue.reservePrimitive();
/*      */                 
/*  275 */                 prim.type = Primitive.Type.LINES;
/*  276 */                 prim.num = node.item.getChecked(j) ? 6 : 4;
/*  277 */                 prim.r = prim.g = prim.b = 0.8F;
/*  278 */                 prim.a = 1.0F;
/*  279 */                 prim.texture[1] = null; prim.texture[0] = null;
/*  280 */                 prim.texenv[0] = Primitive.TexEnv.MODULATE;
/*  281 */                 prim.vertex = WurmTreeList.vboCheckbox;
/*  282 */                 prim.index = null;
/*  283 */                 prim.clipRect = HeadsUpDisplay.scissor.getCurrent();
/*      */                 
/*  285 */                 WurmTreeList.this.matrixCheckbox.setTranslation(x0, y0, 0.0F);
/*      */                 
/*  287 */                 queue.queue(prim, WurmTreeList.this.matrixCheckbox);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  294 */                 curX += WurmTreeList.this.columnWidths[j];
/*      */               }
/*      */               else {
/*      */                 
/*  298 */                 String parameter = node.item.getParameter(j);
/*  299 */                 int textWidth = this.text.getWidth(parameter);
/*  300 */                 boolean isNumb = false;
/*  301 */                 if (parameter.matches("\\d*\\" + WurmTreeList.decimalSeparator + "?\\d*")) {
/*      */ 
/*      */                   
/*  304 */                   curX += WurmTreeList.this.columnWidths[j] - textWidth;
/*  305 */                   isNumb = true;
/*      */                 }
/*      */                 else {
/*      */                   
/*  309 */                   curX += 10;
/*  310 */                   isNumb = false;
/*      */                 } 
/*      */                 
/*  313 */                 this.text.moveTo(curX, this.y + WurmTreeList.this.lineHeight - 2 + i * WurmTreeList.this.lineHeight);
/*  314 */                 this.text.paint(queue, parameter, node.item.getSecondaryR(j), node.item.getSecondaryG(j), node.item.getSecondaryB(j), 1.0F);
/*  315 */                 if (isNumb) {
/*  316 */                   curX += textWidth;
/*      */                 } else {
/*  318 */                   curX += WurmTreeList.this.columnWidths[j] - 10;
/*      */                 } 
/*      */               } 
/*      */             } 
/*  322 */             if (WurmTreeList.this.hasImpColumn)
/*      */             {
/*  324 */               Texture icon = node.item.getImpIcon();
/*  325 */               if (icon != null)
/*      */               {
/*  327 */                 drawTexture(queue, icon, 1.0F, 1.0F, 1.0F, 1.0F, curX, this.y + i * WurmTreeList.this
/*      */                     
/*  329 */                     .lineHeight, 16, 16, 0, 0, 256, 256);
/*      */               }
/*      */             }
/*      */           
/*      */           } 
/*      */         }
/*      */       } finally {
/*      */         
/*  337 */         HeadsUpDisplay.scissor.popClip();
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void pick(PickData pickData, int xMouse, int yMouse) {
/*  344 */       WTreeListNode<T> line = getNodeAt(xMouse, yMouse);
/*  345 */       if (line != null) {
/*      */         
/*  347 */         line.item.getHoverDescription(pickData);
/*      */         
/*  349 */         if (Options.treeListOutline.value())
/*      */         {
/*  351 */           line.setHovered(true);
/*      */         }
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  357 */       super.pick(pickData, xMouse, yMouse);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected final void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  364 */       WTreeListNode<T> line = getNodeAt(xMouse, yMouse);
/*  365 */       if (line == null) {
/*      */         return;
/*      */       }
/*  368 */       this.dragCandidate = null;
/*      */       
/*  370 */       int xx = line.depth * 16 + this.x - 16;
/*  371 */       if (line.children.size() > 0 && xMouse >= xx && xMouse <= xx + 16) {
/*      */         
/*  373 */         line.setOpen(!line.isOpen());
/*  374 */         WurmTreeList.this.shouldRecalcLines = true;
/*      */         
/*      */         return;
/*      */       } 
/*  378 */       this.start = 0;
/*  379 */       this.end = WurmTreeList.this.lines.size();
/*      */ 
/*      */       
/*  382 */       for (int yy = this.start; yy < this.end; yy++) {
/*      */         
/*  384 */         WTreeListNode<T> node = WurmTreeList.this.lines.get(yy);
/*  385 */         int startX = this.x + this.width - 4 - WurmTreeList.this.commonWidth;
/*  386 */         float y0 = (this.y + yy * WurmTreeList.this.lineHeight) + 0.5F;
/*  387 */         int curX = startX + 8;
/*      */ 
/*      */         
/*  390 */         for (int i = 0; i < WurmTreeList.this.columnWidths.length; i++) {
/*      */ 
/*      */ 
/*      */           
/*  394 */           if (node.item.hasCheckbox(i) && xMouse <= curX + 16 && xMouse >= curX && yMouse >= y0 && yMouse <= y0 + WurmTreeList.this
/*  395 */             .lineHeight) {
/*      */             
/*  397 */             WurmTreeList.this.setChildren(i, !node.item.getChecked(i), node);
/*      */             return;
/*      */           } 
/*  400 */           curX += WurmTreeList.this.columnWidths[i];
/*      */         } 
/*      */       } 
/*  403 */       this.clickUsedControl = hud.isControlDown();
/*  404 */       this.dragCandidate = line;
/*  405 */       if (this.dragCandidate != null) {
/*      */         
/*  407 */         this.xDragStart = xMouse;
/*  408 */         this.yDragStart = yMouse;
/*      */       } 
/*      */       
/*  411 */       if (this.selectionStart == null)
/*      */       {
/*  413 */         this.selectionStart = line;
/*      */       }
/*      */       
/*  416 */       if (hud.isShiftDown() && this.selectionStart != line && this.selectionStart.parentNode == line.parentNode) {
/*      */         
/*  418 */         boolean selecting = false;
/*  419 */         for (WTreeListNode<T> node : this.selectionStart.parentNode.children)
/*      */         {
/*  421 */           if (node == line || node == this.selectionStart) {
/*      */             
/*  423 */             node.setSelected(true);
/*  424 */             selecting = !selecting;
/*      */             
/*      */             continue;
/*      */           } 
/*  428 */           node.setSelected(selecting);
/*      */         }
/*      */       
/*      */       }
/*  432 */       else if (!hud.isControlDown()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  438 */         if (!line.isSelected()) {
/*      */           
/*  440 */           WurmTreeList.this.clearSelections();
/*  441 */           line.setSelected(true);
/*  442 */           this.selectionStart = line;
/*      */         } 
/*      */         
/*  445 */         if (clickCount == 2)
/*      */         {
/*  447 */           line.item.doubleClick(xMouse, yMouse);
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  452 */       line.item.leftClick(xMouse, yMouse);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/*  458 */       WTreeListNode<T> line = getNodeAt(xMouse, yMouse);
/*  459 */       if (line == null) {
/*      */         return;
/*      */       }
/*      */       
/*  463 */       if (!line.isSelected()) {
/*      */         
/*  465 */         WurmTreeList.this.clearSelections();
/*  466 */         line.setSelected(true);
/*  467 */         this.dragCandidate = line;
/*  468 */         this.selectionStart = line;
/*      */       } 
/*      */       
/*  471 */       line.item.rightClick(xMouse, yMouse);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected final void leftReleased(int xMouse, int yMouse) {
/*  477 */       if (this.dragCandidate != null && this.clickUsedControl) {
/*      */         
/*  479 */         WTreeListNode<T> line = this.dragCandidate;
/*      */         
/*  481 */         WTreeListNode<T> current = line.parentNode;
/*  482 */         while (current != null && !current.isSelected())
/*      */         {
/*  484 */           current = current.parentNode;
/*      */         }
/*      */ 
/*      */         
/*  488 */         if (current == null) {
/*      */           
/*  490 */           line.setSelected(!line.isSelected());
/*  491 */           line.setChildrenSelected(false, true);
/*  492 */           this.selectionStart = line;
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected final void mouseDragged(int xMouse, int yMouse) {
/*  500 */       if (this.dragCandidate != null) {
/*      */         
/*  502 */         DraggableComponent draggable = this.dragCandidate.item.getDraggable();
/*      */         
/*  504 */         if (draggable != null) {
/*      */           
/*  506 */           int xDelta = Math.abs(xMouse - this.xDragStart);
/*  507 */           int yDelta = Math.abs(yMouse - this.yDragStart);
/*  508 */           if (xDelta > 5 || yDelta > 5) {
/*      */             
/*  510 */             hud.startDrag(draggable);
/*  511 */             this.dragCandidate = null;
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     protected final void mouseDraggedOver(int xMouse, int yMouse) {
/*  520 */       if (Options.treeListOutline.value() || hud.isDragging()) {
/*      */         
/*  522 */         WTreeListNode<T> line = getNodeAt(xMouse, yMouse);
/*  523 */         if (line != null)
/*      */         {
/*  525 */           line.setHovered(true);
/*      */         }
/*      */       } 
/*  528 */       super.mouseDraggedOver(xMouse, yMouse);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final WTreeListNode<T> getNodeAt(int xMouse, int yMouse) {
/*  541 */       int yy = (yMouse - this.y) / WurmTreeList.this.lineHeight;
/*  542 */       if (yy >= 0 && yy < WurmTreeList.this.lines.size())
/*      */       {
/*  544 */         return WurmTreeList.this.lines.get(yy);
/*      */       }
/*  546 */       return null;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     final boolean isAtUpperHalfOfNode(int yMouse) {
/*  553 */       int yy = 2 * (yMouse - this.y) / WurmTreeList.this.lineHeight;
/*  554 */       if (yy >= 0 && yy < WurmTreeList.this.lines.size() * 2)
/*      */       {
/*  556 */         return (yy % 2 == 0);
/*      */       }
/*  558 */       return false;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static final boolean SHOW_ACTIVITY = false;
/*      */   
/*  565 */   private int lineHeight = this.text.getHeight() + 1;
/*      */   
/*      */   private final TreeListPanel treeList;
/*      */   
/*      */   private WurmArrayPanel<TreeListButton> buttonRow;
/*      */   
/*      */   private final WTreeListNode<T> rootNode;
/*      */   
/*      */   final List<WTreeListNode<T>> lines;
/*      */   private final Map<T, WTreeListNode<T>> listItemNodes;
/*      */   private boolean shouldRecalcLines = false;
/*  576 */   private int sortOn = -1;
/*      */   private boolean keepAutoSorted = false;
/*  578 */   private int lastSortOn = -1;
/*  579 */   private int sortOrder = 1;
/*      */   
/*      */   private boolean sortRootOnly = false;
/*      */   
/*      */   final int[] columnWidths;
/*      */   
/*      */   final int commonWidth;
/*      */   
/*      */   private final T rootItem;
/*      */   
/*      */   boolean hasImpColumn;
/*      */   
/*      */   private final boolean canHaveImpColumn;
/*      */   
/*  593 */   private final int impColumnWidth = 16;
/*      */   
/*      */   private TreeListButton impButton;
/*      */   
/*      */   private final boolean useCheckboxes;
/*      */   private final boolean isPlayerOneInventory;
/*      */   
/*      */   WurmTreeList(String _name, int[] colWidths, String[] colNames) {
/*  601 */     this(_name, colWidths, colNames, false, false, (T)null, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   WurmTreeList(String _name, int[] colWidths, String[] colNames, String[] colNames2, String[] hover) {
/*  607 */     this(_name, colWidths, colNames, colNames2, true, hover, false, false, (T)null, false, false, true);
/*      */   }
/*      */ 
/*      */   
/*      */   WurmTreeList(String _name, int[] colWidths, String[] colNames, boolean removeButtonRow) {
/*  612 */     this(_name, colWidths, colNames, colNames, false, (String[])null, false, false, (T)null, false, removeButtonRow, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   WurmTreeList(String _name, int[] colWidths, String[] colNames, boolean _canHaveImpColumn, boolean _hasImpColumn, T _rootItem, boolean isPlayerOneInventory) {
/*  618 */     this(_name, colWidths, colNames, colNames, false, (String[])null, _canHaveImpColumn, _hasImpColumn, _rootItem, isPlayerOneInventory, false, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   WurmTreeList(String _name, int[] colWidths, String[] colNames, String[] colNames2, boolean hasHover, String[] hover, boolean _canHaveImpColumn, boolean _hasImpColumn, T _rootItem, boolean isPlayerOneInventory, boolean removeButtonRow, boolean hasCheckboxes) {
/*  626 */     super(_name);
/*      */     
/*  628 */     this.treeList = new TreeListPanel(_name + "'s TLP");
/*  629 */     this.columnWidths = colWidths;
/*  630 */     this.canHaveImpColumn = _canHaveImpColumn;
/*  631 */     this.hasImpColumn = (_canHaveImpColumn && _hasImpColumn);
/*  632 */     this.rootItem = _rootItem;
/*  633 */     this.isPlayerOneInventory = isPlayerOneInventory;
/*      */     
/*  635 */     this.rootNode = new WTreeListNode<>(null, this.rootItem);
/*  636 */     this.lines = new ArrayList<>();
/*  637 */     this.listItemNodes = new HashMap<>();
/*  638 */     this.useCheckboxes = hasCheckboxes;
/*      */ 
/*      */     
/*  641 */     int newHeight = fontSize + 5;
/*  642 */     if (this.useCheckboxes) {
/*  643 */       newHeight *= 2;
/*      */     }
/*  645 */     WurmBorderPanel topPanel = new WurmBorderPanel(_name + "'s header row", 0, 0, 0, newHeight);
/*  646 */     if (this.useCheckboxes) {
/*      */ 
/*      */       
/*  649 */       WurmTextPanel txtName = new WurmTextPanel();
/*  650 */       txtName.text = TextFont.getBoldText();
/*  651 */       txtName.addLine("");
/*  652 */       txtName.addLine("Name");
/*      */       
/*  654 */       int w = 0;
/*  655 */       WurmArrayPanel<WurmTextPanel> colRow = new WurmArrayPanel<>(1);
/*  656 */       for (int i = 0; i < colNames.length; i++) {
/*      */         
/*  658 */         WurmTextPanel txtCol = new WurmTextPanel();
/*  659 */         txtCol.text = TextFont.getBoldText();
/*  660 */         txtCol.addLine(colNames[i]);
/*  661 */         txtCol.addLine(colNames2[i]);
/*  662 */         if (hasHover && 
/*  663 */           hover[i].length() > 0)
/*  664 */           txtCol.setHoverString(hover[i]); 
/*  665 */         txtCol.resize();
/*  666 */         colWidths[i] = txtCol.width;
/*  667 */         txtCol.setSize(colWidths[i], newHeight);
/*  668 */         colRow.addComponent(txtCol);
/*  669 */         w += colWidths[i];
/*      */       } 
/*  671 */       this.commonWidth = w;
/*      */       
/*  673 */       topPanel.setComponent(txtName, 4);
/*  674 */       topPanel.setComponent(colRow, 1);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  679 */       TreeListButton nameButton = new TreeListButton(-2, "Name");
/*      */       
/*  681 */       int w = 0;
/*  682 */       this.buttonRow = new WurmArrayPanel<>(1);
/*  683 */       for (int i = 0; i < colNames.length; i++) {
/*      */         
/*  685 */         TreeListButton aButton = new TreeListButton(i, colNames[i]);
/*  686 */         aButton.setButtonListener(this);
/*  687 */         aButton.setSize(colWidths[i], fontSize + 5);
/*  688 */         this.buttonRow.addComponent(aButton);
/*  689 */         w += colWidths[i];
/*      */       } 
/*  691 */       this.commonWidth = w;
/*      */       
/*  693 */       this.impButton = new TreeListButton(-3, "i");
/*  694 */       this.impButton.setButtonListener(this);
/*  695 */       this.impButton.setSize(16, fontSize + 5);
/*      */       
/*  697 */       if (this.hasImpColumn)
/*      */       {
/*  699 */         this.buttonRow.addComponent(this.impButton);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  705 */       topPanel.setComponent(nameButton, 4);
/*  706 */       topPanel.setComponent(this.buttonRow, 1);
/*      */     } 
/*      */     
/*  709 */     WurmScrollPanel scrollPanel = new WurmScrollPanel(this.treeList, false, true);
/*      */     
/*  711 */     if (!removeButtonRow) {
/*  712 */       scrollPanel.setComponent(topPanel, 0);
/*      */     }
/*  714 */     setComponent(scrollPanel, 4);
/*      */ 
/*      */     
/*  717 */     recalcLines();
/*      */   }
/*      */ 
/*      */   
/*      */   public void changeText(TextFont font) {
/*  722 */     this.text = font;
/*  723 */     this.treeList.text = font;
/*  724 */     this.lineHeight = this.text.getHeight() + 1;
/*      */   }
/*      */ 
/*      */   
/*      */   public void recalcLines() {
/*  729 */     this.lines.clear();
/*  730 */     addLines(this.rootNode);
/*  731 */     this.treeList.setSize(this.treeList.width, this.lines.size() * this.lineHeight);
/*      */   }
/*      */ 
/*      */   
/*      */   private void addLines(WTreeListNode<T> wTreeListNode) {
/*  736 */     if (!this.sortRootOnly || wTreeListNode == this.rootNode)
/*      */     {
/*  738 */       if (this.keepAutoSorted) {
/*      */         
/*  740 */         if (this.lastSortOn != -1)
/*      */         {
/*  742 */           wTreeListNode.sortOn(this.lastSortOn, this.sortOrder);
/*      */         
/*      */         }
/*      */       
/*      */       }
/*  747 */       else if (this.sortOn != -1) {
/*      */         
/*  749 */         wTreeListNode.sortOn(this.sortOn, this.sortOrder);
/*      */       } 
/*      */     }
/*      */     
/*  753 */     for (WTreeListNode<T> child : wTreeListNode.children) {
/*      */ 
/*      */       
/*  756 */       if (!Options.showBodyInInventory.value())
/*      */       {
/*  758 */         if (this.isPlayerOneInventory)
/*      */         {
/*  760 */           if (child.item != null && child.item.getName() != null && child.item.getName().equals("body")) {
/*      */             continue;
/*      */           }
/*      */         }
/*      */       }
/*      */ 
/*      */       
/*  767 */       this.lines.add(child);
/*      */       
/*  769 */       if (child.isOpen())
/*      */       {
/*  771 */         addLines(child);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   final void toggleImpColumn(boolean setEnabled) {
/*  778 */     if (!this.canHaveImpColumn) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  783 */     this.hasImpColumn = setEnabled;
/*      */     
/*  785 */     if (this.hasImpColumn) {
/*      */       
/*  787 */       this.buttonRow.addComponent(this.impButton);
/*      */     }
/*      */     else {
/*      */       
/*  791 */       this.buttonRow.removeComponent(this.impButton);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void leftPressed(int xMouse, int yMouse, int clickCount) {
/*  798 */     if (clickCount != 2) {
/*      */       return;
/*      */     }
/*      */     
/*  802 */     for (WTreeListNode<T> node : this.lines)
/*      */     {
/*  804 */       node.setSelected(false);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void rightPressed(int xMouse, int yMouse, int clickCount) {
/*  811 */     WurmPopup popup = new WurmPopup("treelistMenu", "Options", xMouse, yMouse);
/*      */     
/*  813 */     popup.addSeparator();
/*      */     
/*  815 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Expand all", null)
/*      */         {
/*      */           
/*      */           protected void handleLeftClick()
/*      */           {
/*  820 */             WurmTreeList.this.toggleAllNodes(true);
/*      */           }
/*      */         });
/*      */     
/*  824 */     popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Collapse all", null)
/*      */         {
/*      */           
/*      */           protected void handleLeftClick()
/*      */           {
/*  829 */             WurmTreeList.this.toggleAllNodes(false);
/*      */           }
/*      */         });
/*      */     
/*  833 */     if (this.canHaveImpColumn) {
/*      */       
/*  835 */       popup.getClass(); popup.addButton(new WurmPopup.WPopupLiveButton(popup, "Toggle imp column", null)
/*      */           {
/*      */             
/*      */             protected void handleLeftClick()
/*      */             {
/*  840 */               WurmTreeList.this.toggleImpColumn(!WurmTreeList.this.hasImpColumn);
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/*  845 */     hud.showPopupComponent(popup);
/*      */   }
/*      */ 
/*      */   
/*      */   void toggleAllNodes(boolean setOpen) {
/*  850 */     toggleRecursively(setOpen, this.rootNode);
/*  851 */     recalcLines();
/*      */   }
/*      */ 
/*      */   
/*      */   private void setChildren(int index, boolean checked, WTreeListNode<T> node) {
/*  856 */     node.item.setChecked(index, checked);
/*      */     
/*  858 */     if (!node.children.isEmpty())
/*      */     {
/*  860 */       for (WTreeListNode<T> child : node.children)
/*      */       {
/*  862 */         setChildren(index, checked, child);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   private void toggleRecursively(boolean setOpen, WTreeListNode<T> node) {
/*  869 */     if (node.children.isEmpty()) {
/*      */       return;
/*      */     }
/*      */ 
/*      */     
/*  874 */     node.setOpen(setOpen);
/*  875 */     for (WTreeListNode<T> child : node.children)
/*      */     {
/*  877 */       toggleRecursively(setOpen, child);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   final WTreeListNode<T> addTreeListItem(T item, T parentItem) {
/*  883 */     WTreeListNode<T> parentNode = getNode(parentItem);
/*  884 */     WTreeListNode<T> node = new WTreeListNode<>(parentNode, item);
/*  885 */     this.listItemNodes.put(item, node);
/*      */ 
/*      */     
/*  888 */     node.parentNode.children.add(node);
/*      */     
/*  890 */     recalcLines();
/*      */     
/*  892 */     if (SHOW_ACTIVITY)
/*      */     {
/*  894 */       System.out.println("Parent of " + item + " is " + parentItem + ((parentNode != null) ? (" and now has " + parentNode.children
/*  895 */           .size() + " children") : " which has no node!"));
/*      */     }
/*      */     
/*  898 */     return node;
/*      */   }
/*      */ 
/*      */   
/*      */   final void removeTreeListItem(T item) {
/*  903 */     WTreeListNode<T> node = this.listItemNodes.remove(item);
/*      */ 
/*      */     
/*  906 */     node.parentNode.children.remove(node);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  915 */     if (this.treeList.selectionStart == node)
/*      */     {
/*  917 */       this.treeList.selectionStart = null;
/*      */     }
/*      */     
/*  920 */     recalcLines();
/*      */     
/*  922 */     if (SHOW_ACTIVITY)
/*      */     {
/*  924 */       System.out.println("Now removing " + node + " for item " + item);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   final boolean changeParent(T item, T parentItem) {
/*  930 */     boolean oldParentRemoved = false;
/*  931 */     WTreeListNode<T> newParentNode = getNode(parentItem);
/*  932 */     WTreeListNode<T> itemNode = this.listItemNodes.get(item);
/*      */ 
/*      */ 
/*      */     
/*  936 */     int pos = itemNode.parentNode.children.indexOf(itemNode);
/*  937 */     itemNode.parentNode.children.remove(pos);
/*  938 */     if (itemNode.parentNode.children.size() == 0) {
/*      */       
/*  940 */       int parentPos = this.rootNode.children.indexOf(itemNode.parentNode);
/*  941 */       this.rootNode.children.remove(parentPos);
/*  942 */       oldParentRemoved = true;
/*      */     } 
/*  944 */     newParentNode.children.add(itemNode);
/*  945 */     itemNode.reparent(newParentNode);
/*      */     
/*  947 */     recalcLines();
/*      */     
/*  949 */     if (SHOW_ACTIVITY)
/*      */     {
/*  951 */       System.out.println("Parent of " + item + " is now " + parentItem + ((parentItem != null) ? (" and now has " + newParentNode.children
/*  952 */           .size() + " children") : " which has no node!"));
/*      */     }
/*      */     
/*  955 */     return oldParentRemoved;
/*      */   }
/*      */ 
/*      */   
/*      */   final void spliceTreeListItem(T item, T newParent) {
/*  960 */     WTreeListNode<T> node = this.listItemNodes.get(item);
/*  961 */     WTreeListNode<T> newParentNode = new WTreeListNode<>(node.parentNode, newParent);
/*  962 */     this.listItemNodes.put(newParent, newParentNode);
/*      */ 
/*      */     
/*  965 */     int pos = node.parentNode.children.indexOf(node);
/*  966 */     node.parentNode.children.set(pos, newParentNode);
/*  967 */     newParentNode.children.add(node);
/*      */ 
/*      */     
/*  970 */     node.reparent(newParentNode);
/*      */     
/*  972 */     recalcLines();
/*      */     
/*  974 */     if (SHOW_ACTIVITY)
/*      */     {
/*  976 */       System.out.println("After splice " + node);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   final void unspliceTreeListItem(T deadParent, T survivor) {
/*  982 */     WTreeListNode<T> deadNode = this.listItemNodes.remove(deadParent);
/*  983 */     WTreeListNode<T> survivorNode = this.listItemNodes.get(survivor);
/*      */ 
/*      */     
/*  986 */     int pos = deadNode.parentNode.children.indexOf(deadNode);
/*  987 */     deadNode.parentNode.children.set(pos, survivorNode);
/*      */ 
/*      */     
/*  990 */     survivorNode.reparent(deadNode.parentNode);
/*      */ 
/*      */     
/*  993 */     if (this.treeList.selectionStart == deadNode)
/*      */     {
/*  995 */       this.treeList.selectionStart = survivorNode;
/*      */     }
/*      */     
/*  998 */     recalcLines();
/*      */     
/* 1000 */     if (SHOW_ACTIVITY)
/*      */     {
/* 1002 */       System.out.println("After unsplice " + survivorNode);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   final void insertBefore(List<WTreeListNode<T>> toInsert, WTreeListNode<T> anchor, int yMouse) {
/* 1008 */     WTreeListNode<T> parentNode = anchor.getParent();
/*      */     
/* 1010 */     int anchorPos = toInsert.indexOf(anchor);
/*      */     
/* 1012 */     if (anchorPos != -1) {
/*      */ 
/*      */       
/* 1015 */       int newAnchorPos = anchorPos - 1;
/* 1016 */       WTreeListNode<T> newAnchor = null;
/*      */ 
/*      */       
/* 1019 */       while (newAnchorPos >= 0) {
/*      */         
/* 1021 */         newAnchor = parentNode.children.get(newAnchorPos);
/* 1022 */         if (!toInsert.contains(newAnchor))
/*      */           break; 
/* 1024 */         newAnchorPos--;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1031 */       if (newAnchorPos == -1) {
/* 1032 */         newAnchor = null;
/*      */       }
/* 1034 */       parentNode.children.removeAll(toInsert);
/*      */       
/* 1036 */       int insertPos = parentNode.children.indexOf(newAnchor) + 1;
/* 1037 */       parentNode.children.addAll(insertPos, toInsert);
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 1042 */       parentNode.children.removeAll(toInsert);
/* 1043 */       int posShift = this.treeList.isAtUpperHalfOfNode(yMouse) ? 0 : 1;
/* 1044 */       int insertPos = parentNode.children.indexOf(anchor) + posShift;
/* 1045 */       parentNode.children.addAll(insertPos, toInsert);
/*      */     } 
/*      */     
/* 1048 */     parentNode.orderChanged();
/*      */     
/* 1050 */     recalcLines();
/*      */   }
/*      */ 
/*      */   
/*      */   WTreeListNode<T> getNode(T treeListItem) {
/* 1055 */     if (treeListItem == null || treeListItem == this.rootItem)
/*      */     {
/* 1057 */       return this.rootNode;
/*      */     }
/* 1059 */     return this.listItemNodes.get(treeListItem);
/*      */   }
/*      */ 
/*      */   
/*      */   boolean containsNode(T treeListItem) {
/* 1064 */     return this.listItemNodes.containsKey(treeListItem);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final WTreeListNode<T> getNodeAt(int xMouse, int yMouse) {
/* 1076 */     return this.treeList.getNodeAt(xMouse, yMouse);
/*      */   }
/*      */ 
/*      */   
/*      */   final List<T> getSelections() {
/* 1081 */     List<T> list = new ArrayList<>();
/*      */     
/* 1083 */     for (WTreeListNode<T> node : this.lines) {
/*      */       
/* 1085 */       if (node.isSelected())
/*      */       {
/* 1087 */         list.add(node.item);
/*      */       }
/*      */     } 
/*      */     
/* 1091 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected final void clearSelections() {
/* 1097 */     for (WTreeListNode<T> node : this.listItemNodes.values())
/*      */     {
/* 1099 */       node.setSelected(false);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   final int[] getColumnWidths() {
/* 1105 */     return this.columnWidths;
/*      */   }
/*      */ 
/*      */   
/*      */   final void setSortRootOnly(boolean sortRootOnly) {
/* 1110 */     this.sortRootOnly = sortRootOnly;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void setSortOn(int newSortOn) {
/* 1121 */     if (newSortOn == this.lastSortOn) {
/*      */ 
/*      */       
/* 1124 */       this.sortOrder = -this.sortOrder;
/*      */     
/*      */     }
/*      */     else {
/*      */       
/* 1129 */       this.lastSortOn = newSortOn;
/*      */     } 
/*      */     
/* 1132 */     this.sortOn = newSortOn;
/* 1133 */     recalcLines();
/* 1134 */     this.sortOn = -1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final void clear() {
/* 1142 */     this.listItemNodes.clear();
/* 1143 */     this.rootNode.children.clear();
/* 1144 */     recalcLines();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final int getLeavesCount() {
/* 1152 */     int leavesCount = 0;
/* 1153 */     for (WTreeListNode<?> node : this.rootNode.children)
/*      */     {
/* 1155 */       leavesCount += countLeavesRecursively(node);
/*      */     }
/*      */     
/* 1158 */     return leavesCount;
/*      */   }
/*      */ 
/*      */   
/*      */   private int countLeavesRecursively(WTreeListNode<?> currentNode) {
/* 1163 */     if (currentNode.children.isEmpty())
/*      */     {
/* 1165 */       return 1;
/*      */     }
/*      */     
/* 1168 */     int leavesCount = 0;
/* 1169 */     for (WTreeListNode<?> nextNode : currentNode.children)
/*      */     {
/* 1171 */       leavesCount += countLeavesRecursively(nextNode);
/*      */     }
/*      */     
/* 1174 */     return leavesCount;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void buttonPressed(WButton button) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void buttonClicked(WButton button) {
/* 1187 */     if (button instanceof TreeListButton)
/*      */     {
/* 1189 */       setSortOn(((TreeListButton)button).index);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void fireUpdate() {
/* 1195 */     this.shouldRecalcLines = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getLastSortOn() {
/* 1200 */     return this.lastSortOn;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setKeepAutoSorted(boolean value) {
/* 1205 */     this.keepAutoSorted = value;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\WurmTreeList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */