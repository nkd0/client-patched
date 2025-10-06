/*    */ package com.wurmonline.client.launcherfx.controls;
/*    */ 
/*    */ import com.wurmonline.client.launcherfx.WurmMain;
/*    */ import javafx.geometry.Pos;
/*    */ import javafx.scene.Node;
/*    */ import javafx.scene.control.Label;
/*    */ import javafx.scene.control.Tooltip;
/*    */ import javafx.scene.image.Image;
/*    */ import javafx.scene.image.ImageView;
/*    */ 
/*    */ 
/*    */ public abstract class OptionControl<T>
/*    */ {
/* 14 */   private static final Image helpIcon = new Image(WurmMain.imageResources + "/Help.png");
/*    */   
/*    */   protected final T option;
/*    */   
/*    */   private final boolean runtimeEditable;
/*    */   private final Label label;
/*    */   private final Label help;
/*    */   
/*    */   protected OptionControl(T option, String description, boolean runtimeEditable) {
/* 23 */     this(option, description, null, runtimeEditable);
/*    */   }
/*    */   
/*    */   protected OptionControl(T option, String description, String toolTip, boolean runtimeEditable) {
/* 27 */     this.option = option;
/* 28 */     this.runtimeEditable = runtimeEditable;
/*    */     
/* 30 */     this.label = new Label();
/* 31 */     this.label.setText(description);
/* 32 */     this.label.setAlignment(Pos.CENTER_RIGHT);
/* 33 */     if (toolTip != null) {
/* 34 */       Tooltip tip = new Tooltip(toolTip);
/* 35 */       ImageView icon = new ImageView(helpIcon);
/* 36 */       this.help = new Label("", (Node)icon);
/* 37 */       this.help.setTooltip(tip);
/* 38 */       this.help.setAlignment(Pos.CENTER);
/*    */       
/* 40 */       this.label.setTooltip(tip);
/*    */     } else {
/*    */       
/* 43 */       this.help = new Label();
/*    */     } 
/*    */   }
/*    */   
/*    */   public Label getLabel() {
/* 48 */     return this.label;
/*    */   }
/*    */   
/*    */   public Label getHelp() {
/* 52 */     return this.help;
/*    */   }
/*    */   
/*    */   public boolean isEditableAtRuntime() {
/* 56 */     return this.runtimeEditable;
/*    */   }
/*    */   
/*    */   public abstract Node getControl();
/*    */   
/*    */   public abstract void saveChanges();
/*    */   
/*    */   public abstract void setToDefault();
/*    */   
/*    */   public abstract boolean isChanged();
/*    */   
/*    */   public abstract void setEnabled(boolean paramBoolean);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\launcherfx\controls\OptionControl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */