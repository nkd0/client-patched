/*    */ package com.mojang.joxsi.demo;
/*    */ 
/*    */ import com.mojang.joxsi.loader.Template;
/*    */ import javax.swing.JTree;
/*    */ import javax.swing.tree.DefaultMutableTreeNode;
/*    */ import javax.swing.tree.DefaultTreeModel;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TemplateTree
/*    */   extends JTree
/*    */ {
/*    */   public TemplateTree(Template template) {
/* 14 */     DefaultMutableTreeNode defaultmutabletreenode = 
/* 15 */       new DefaultMutableTreeNode(template);
/* 16 */     populateTree(defaultmutabletreenode, template);
/* 17 */     setModel(new DefaultTreeModel(defaultmutabletreenode));
/*    */   }
/*    */ 
/*    */   
/*    */   private void populateTree(DefaultMutableTreeNode defaultmutabletreenode, Template template) {
/* 22 */     for (int i = 0; i < template.templates.size(); i++) {
/* 23 */       DefaultMutableTreeNode defaultmutabletreenode_0_ = 
/* 24 */         new DefaultMutableTreeNode(template.templates.get(i));
/* 25 */       defaultmutabletreenode.add(defaultmutabletreenode_0_);
/* 26 */       populateTree(defaultmutabletreenode_0_, 
/* 27 */           template.templates.get(i));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\mojang\joxsi\demo\TemplateTree.class
 * Java compiler version: 2 (46.0)
 * JD-Core Version:       1.1.3
 */