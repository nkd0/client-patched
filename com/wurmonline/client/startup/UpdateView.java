/*     */ package com.wurmonline.client.startup;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.settings.GlobalData;
/*     */ import com.wurmonline.client.startup.packs.MultiPack;
/*     */ import com.wurmonline.client.startup.packs.MultiPackListener;
/*     */ import com.wurmonline.client.startup.packs.MultiPackUpdater;
/*     */ import com.wurmonline.client.util.Computer;
/*     */ import java.awt.BorderLayout;
/*     */ import java.awt.Color;
/*     */ import java.awt.Dimension;
/*     */ import java.awt.Font;
/*     */ import java.awt.GridBagConstraints;
/*     */ import java.awt.GridBagLayout;
/*     */ import java.awt.Insets;
/*     */ import java.awt.Toolkit;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JCheckBox;
/*     */ import javax.swing.JComponent;
/*     */ import javax.swing.JDialog;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JProgressBar;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTextPane;
/*     */ import javax.swing.border.EmptyBorder;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class UpdateView
/*     */   extends JPanel
/*     */   implements MultiPackListener, ActionListener
/*     */ {
/*     */   private final LoginFramesCallback owner;
/*     */   private final MultiPackUpdater updateHandler;
/*     */   private JLabel updateStatus;
/*     */   private JCheckBox updateGraphicsPacks;
/*     */   private JCheckBox updateSoundPacks;
/*     */   private JCheckBox updateUnknownPacks;
/*     */   private JPanel progressPanel;
/*     */   private JProgressBar transferBar;
/*     */   private String transferMode;
/*     */   private JLabel transferData;
/*     */   private Color messageNormalColor;
/*     */   private Font messageNormal;
/*     */   private Font messageEmphasis;
/*     */   private final Map<MultiPack, JProgressBar> packProgressBars;
/*     */   private final Map<MultiPack, JLabel> packMessageLabels;
/*     */   private final Map<MultiPack, JLabel> packTransferLabels;
/*     */   private JButton retryButton;
/*     */   private JButton errorButton;
/*     */   private JButton forceCheckButton;
/*  66 */   private float totalProgress = 0.0F;
/*  67 */   private String packName = "";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean updateInPackTransfer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private JComponent buildMain() {
/*  88 */     this.progressPanel = new JPanel();
/*  89 */     this.progressPanel.setLayout(new GridBagLayout());
/*     */     
/*  91 */     JScrollPane scrollPane = new JScrollPane(this.progressPanel);
/*  92 */     scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
/*  93 */     scrollPane.setViewportBorder(new EmptyBorder(8, 8, 8, 8));
/*     */     
/*  95 */     return scrollPane;
/*     */   }
/*     */ 
/*     */   
/*     */   private JPanel buildFooter() {
/* 100 */     JPanel footer = new JPanel();
/* 101 */     footer.setLayout(new GridBagLayout());
/*     */ 
/*     */ 
/*     */     
/* 105 */     this.updateStatus = new JLabel("Awaiting orders");
/* 106 */     this.messageNormal = this.updateStatus.getFont();
/* 107 */     this.messageEmphasis = this.messageNormal.deriveFont(1);
/* 108 */     this.messageNormalColor = this.updateStatus.getForeground();
/*     */     
/* 110 */     this.transferBar = new JProgressBar();
/* 111 */     this.transferBar.setString("Setting up...");
/* 112 */     this.transferBar.setStringPainted(true);
/* 113 */     this.transferData = new JLabel("");
/*     */ 
/*     */ 
/*     */     
/* 117 */     JLabel updateLabel = new JLabel("Download optional packs:");
/*     */     
/* 119 */     boolean useGraphics = (GlobalData.getPackTypes().indexOf("graphics") != -1);
/* 120 */     this.updateGraphicsPacks = new JCheckBox("Graphics", useGraphics);
/* 121 */     this.updateGraphicsPacks.addActionListener(this);
/*     */     
/* 123 */     boolean useSound = (GlobalData.getPackTypes().indexOf("sound") != -1);
/* 124 */     this.updateSoundPacks = new JCheckBox("Sound", useSound);
/* 125 */     this.updateSoundPacks.addActionListener(this);
/*     */     
/* 127 */     boolean useUnknown = (GlobalData.getPackTypes().indexOf("unknown") != -1);
/* 128 */     this.updateUnknownPacks = new JCheckBox("Experimental", useUnknown);
/* 129 */     this.updateUnknownPacks.addActionListener(this);
/*     */     
/* 131 */     this.retryButton = new JButton("Retry pack update");
/* 132 */     this.retryButton.addActionListener(this);
/*     */     
/* 134 */     this.forceCheckButton = new JButton("Verify all packs");
/* 135 */     this.forceCheckButton.setEnabled(false);
/* 136 */     this.forceCheckButton.addActionListener(this);
/*     */     
/* 138 */     this.errorButton = new JButton("Show error log");
/* 139 */     this.errorButton.setEnabled(false);
/* 140 */     this.errorButton.addActionListener(this);
/*     */     
/* 142 */     GridBagConstraints gbc = new GridBagConstraints();
/*     */     
/* 144 */     gbc.anchor = 17;
/* 145 */     gbc.fill = 2;
/* 146 */     gbc.gridwidth = 4;
/* 147 */     gbc.weightx = 1.0D;
/* 148 */     gbc.gridy = 0;
/* 149 */     gbc.gridx = 0;
/* 150 */     footer.add(this.transferBar, gbc);
/*     */     
/* 152 */     gbc.anchor = 17;
/* 153 */     gbc.fill = 2;
/* 154 */     gbc.gridwidth = 3;
/* 155 */     gbc.weightx = 1.0D;
/* 156 */     gbc.gridy = 1;
/* 157 */     gbc.gridx = 0;
/* 158 */     footer.add(this.updateStatus, gbc);
/*     */     
/* 160 */     gbc.anchor = 13;
/* 161 */     gbc.fill = 0;
/* 162 */     gbc.gridwidth = 1;
/* 163 */     gbc.weightx = 0.0D;
/* 164 */     gbc.gridy = 1;
/* 165 */     gbc.gridx = 3;
/* 166 */     footer.add(this.transferData, gbc);
/*     */     
/* 168 */     gbc.anchor = 17;
/* 169 */     gbc.fill = 0;
/* 170 */     gbc.gridwidth = 1;
/* 171 */     gbc.weightx = 1.0D;
/* 172 */     gbc.gridy = 2;
/* 173 */     gbc.gridx = 0;
/* 174 */     footer.add(updateLabel, gbc);
/*     */     
/* 176 */     gbc.anchor = 17;
/* 177 */     gbc.fill = 0;
/* 178 */     gbc.gridwidth = 1;
/* 179 */     gbc.weightx = 1.0D;
/*     */     
/* 181 */     gbc.gridx = 1;
/* 182 */     footer.add(this.updateGraphicsPacks, gbc);
/* 183 */     gbc.gridx = 2;
/* 184 */     footer.add(this.updateSoundPacks, gbc);
/* 185 */     gbc.gridx = 3;
/* 186 */     footer.add(this.updateUnknownPacks, gbc);
/*     */     
/* 188 */     gbc.weightx = 0.0D;
/*     */     
/* 190 */     gbc.gridy = 3;
/* 191 */     gbc.gridx = 1;
/* 192 */     footer.add(this.retryButton, gbc);
/* 193 */     gbc.gridx = 2;
/* 194 */     footer.add(this.forceCheckButton, gbc);
/* 195 */     gbc.gridx = 3;
/* 196 */     footer.add(this.errorButton, gbc);
/*     */     
/* 198 */     return footer;
/*     */   }
/*     */ 
/*     */   
/*     */   void startUpdate(boolean isForceCheck) {
/* 203 */     Set<String> packTypes = new LinkedHashSet<>();
/* 204 */     packTypes.add("base");
/* 205 */     if (this.updateGraphicsPacks.isSelected())
/* 206 */       packTypes.add("graphics"); 
/* 207 */     if (this.updateSoundPacks.isSelected())
/* 208 */       packTypes.add("sound"); 
/* 209 */     if (this.updateUnknownPacks.isSelected())
/* 210 */       packTypes.add("unknown"); 
/* 211 */     GlobalData.setPackTypes(packTypes.toString());
/*     */     
/* 213 */     if (isForceCheck) {
/* 214 */       packTypes.add("force-check");
/*     */     }
/* 216 */     updateProgress("Starting up...");
/*     */     
/* 218 */     this.retryButton.setEnabled(false);
/* 219 */     this.forceCheckButton.setEnabled(false);
/* 220 */     this.errorButton.setEnabled(false);
/*     */     
/* 222 */     this.owner.setPacksReady(null);
/* 223 */     this.updateHandler.startThread(packTypes);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionPerformed(ActionEvent evt) {
/* 229 */     Object source = evt.getSource();
/*     */     
/* 231 */     if (source == this.retryButton) {
/*     */       
/* 233 */       startUpdate(false);
/*     */     }
/* 235 */     else if (source == this.errorButton) {
/*     */       
/* 237 */       showErrorWindow();
/*     */     }
/* 239 */     else if (source == this.forceCheckButton) {
/*     */       
/* 241 */       startUpdate(true);
/*     */     }
/*     */     else {
/*     */       
/* 245 */       startUpdate(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void showErrorWindow() {
/* 251 */     JTextPane textPanel = new JTextPane();
/* 252 */     final String logContents = WurmClientBase.getLogContents();
/* 253 */     textPanel.setText(logContents);
/* 254 */     textPanel.setEditable(false);
/*     */ 
/*     */ 
/*     */     
/* 258 */     JButton closeButton = new JButton("Close");
/* 259 */     JButton copyButton = new JButton("Copy to clipboard");
/*     */     
/* 261 */     JPanel wrapper = new JPanel();
/* 262 */     GridBagConstraints gbc = new GridBagConstraints();
/* 263 */     wrapper.setLayout(new GridBagLayout());
/*     */     
/* 265 */     gbc.weightx = 1.0D;
/*     */     
/* 267 */     gbc.fill = 1;
/* 268 */     gbc.gridwidth = 0;
/* 269 */     gbc.weighty = 1.0D;
/* 270 */     wrapper.add(new JScrollPane(textPanel), gbc);
/*     */     
/* 272 */     gbc.fill = 0;
/* 273 */     gbc.gridwidth = 1;
/* 274 */     gbc.weighty = 0.0D;
/* 275 */     gbc.insets = new Insets(8, 0, 0, 0);
/* 276 */     wrapper.add(copyButton, gbc);
/* 277 */     wrapper.add(closeButton, gbc);
/*     */     
/* 279 */     final JDialog d = new JDialog(this.owner.getFrame(), "Error log contents");
/* 280 */     d.add(wrapper);
/* 281 */     d.getRootPane().setBorder(new EmptyBorder(10, 10, 10, 10));
/*     */     
/* 283 */     Toolkit toolkit = Toolkit.getDefaultToolkit();
/* 284 */     Dimension size = toolkit.getScreenSize();
/* 285 */     d.setSize(500, 300);
/* 286 */     d.setLocation((int)(size.getWidth() - getWidth()) / 2, (int)(size.getHeight() - getHeight()) / 2);
/*     */ 
/*     */ 
/*     */     
/* 290 */     d.setVisible(true);
/*     */     
/* 292 */     closeButton.addActionListener(new ActionListener()
/*     */         {
/*     */           
/*     */           public void actionPerformed(ActionEvent e)
/*     */           {
/* 297 */             d.dispose();
/*     */           }
/*     */         });
/* 300 */     copyButton.addActionListener(new ActionListener()
/*     */         {
/*     */           
/*     */           public void actionPerformed(ActionEvent e)
/*     */           {
/* 305 */             Computer.setClipboardContents(logContents);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private void setMessageFormat(Color color, boolean emphasis) {
/* 312 */     this.updateStatus.setForeground(color);
/* 313 */     this.updateStatus.setFont(emphasis ? this.messageEmphasis : this.messageNormal);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateComplete(String message, List<MultiPack> packs) {
/* 319 */     this.updateStatus.setText("Update complete! (" + message + ")");
/* 320 */     setMessageFormat(this.messageNormalColor, true);
/*     */     
/* 322 */     this.retryButton.setEnabled(false);
/* 323 */     this.errorButton.setEnabled(false);
/* 324 */     this.forceCheckButton.setEnabled(true);
/*     */     
/* 326 */     this.transferBar.setValue(100);
/* 327 */     this.transferBar.setString("");
/* 328 */     this.transferData.setText("");
/*     */     
/* 330 */     List<String> packNames = new ArrayList<>();
/*     */     
/* 332 */     for (MultiPack pack : packs) packNames.add(0, pack.getName());
/*     */     
/* 334 */     this.owner.setPacksReady(packNames);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateFailed(String message) {
/* 340 */     this.updateStatus.setText("Update failed! (" + message + ")");
/* 341 */     setMessageFormat(Color.RED, true);
/*     */     
/* 343 */     this.retryButton.setEnabled(true);
/* 344 */     this.errorButton.setEnabled(true);
/* 345 */     this.forceCheckButton.setEnabled(false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateProgress(String message) {
/* 351 */     this.updateStatus.setText("Update in progress (" + message + ")");
/* 352 */     setMessageFormat(this.messageNormalColor, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackList(List<MultiPack> packs) {
/* 358 */     this.progressPanel.removeAll();
/* 359 */     this.progressPanel.repaint();
/*     */     
/* 361 */     this.packProgressBars.clear();
/* 362 */     this.packMessageLabels.clear();
/* 363 */     this.packTransferLabels.clear();
/*     */     
/* 365 */     GridBagConstraints cProgress = new GridBagConstraints();
/* 366 */     cProgress.gridwidth = 0;
/* 367 */     cProgress.fill = 2;
/* 368 */     cProgress.weightx = 1.0D;
/*     */     
/* 370 */     GridBagConstraints cMessage = new GridBagConstraints();
/* 371 */     cMessage.gridwidth = 1;
/* 372 */     cMessage.anchor = 17;
/* 373 */     cMessage.weightx = 1.0D;
/*     */     
/* 375 */     GridBagConstraints cTransfer = new GridBagConstraints();
/* 376 */     cTransfer.gridwidth = 0;
/* 377 */     cTransfer.anchor = 13;
/*     */     
/* 379 */     for (MultiPack pack : packs) {
/*     */       
/* 381 */       JProgressBar bar = new JProgressBar();
/* 382 */       bar.setString(pack.getName());
/* 383 */       bar.setStringPainted(true);
/*     */       
/* 385 */       JLabel message = new JLabel("Setting up...");
/* 386 */       JLabel transfer = new JLabel("");
/*     */       
/* 388 */       this.packProgressBars.put(pack, bar);
/* 389 */       this.packMessageLabels.put(pack, message);
/* 390 */       this.packTransferLabels.put(pack, transfer);
/*     */       
/* 392 */       this.progressPanel.add(bar, cProgress);
/* 393 */       this.progressPanel.add(message, cMessage);
/* 394 */       this.progressPanel.add(transfer, cTransfer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackStatus(MultiPack pack, String message, String mode) {
/* 401 */     ((JProgressBar)this.packProgressBars.get(pack)).setValue(0);
/* 402 */     ((JLabel)this.packMessageLabels.get(pack)).setText(message);
/* 403 */     ((JLabel)this.packTransferLabels.get(pack)).setText("");
/*     */     
/* 405 */     this.transferBar.setString("");
/* 406 */     this.transferMode = mode;
/*     */   }
/*     */   
/*     */   UpdateView(LoginFramesCallback owner) {
/* 410 */     this.updateInPackTransfer = true; this.owner = owner; JPanel panel = this; panel.setLayout(new BorderLayout()); panel.add(buildMain(), "Center"); panel.add(buildFooter(), "South");
/*     */     panel.setBorder(new EmptyBorder(4, 4, 4, 4));
/*     */     this.updateHandler = new MultiPackUpdater(this);
/*     */     this.packProgressBars = new HashMap<>();
/*     */     this.packMessageLabels = new HashMap<>();
/* 415 */     this.packTransferLabels = new HashMap<>(); } public void setPackProgress(MultiPack pack, String piece, long current, long total) { float progress = (float)(100L * current) / (float)total;
/*     */     
/* 417 */     if (total > 1L) {
/*     */       
/* 419 */       this.totalProgress = (float)(100L * current) / (float)total;
/* 420 */       this.packName = pack.getName();
/* 421 */       this.updateInPackTransfer = false;
/*     */     }
/*     */     else {
/*     */       
/* 425 */       this.updateInPackTransfer = true;
/*     */     } 
/*     */     
/* 428 */     ((JProgressBar)this.packProgressBars.get(pack)).setValue((int)progress);
/* 429 */     ((JLabel)this.packTransferLabels.get(pack)).setText(current + "/" + total + " items");
/*     */     
/* 431 */     this.transferBar.setString(piece);
/* 432 */     this.transferBar.setValue(0);
/* 433 */     this.transferData.setText(this.transferMode);
/*     */     
/* 435 */     this.owner.checkEnabled(); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackTransfer(MultiPack pack, long current, long total) {
/* 441 */     float progress = (float)(100L * current) / (float)total;
/*     */     
/* 443 */     if (this.updateInPackTransfer) {
/*     */       
/* 445 */       this.totalProgress = (float)(100L * current) / (float)total;
/* 446 */       this.packName = pack.getName();
/*     */     } 
/*     */     
/* 449 */     current /= 1024L;
/* 450 */     total /= 1024L;
/*     */     
/* 452 */     this.transferBar.setValue((int)progress);
/* 453 */     this.transferData.setText(current + "/" + total + " kB");
/* 454 */     this.owner.checkEnabled();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackComplete(MultiPack pack, String message) {
/* 460 */     ((JProgressBar)this.packProgressBars.get(pack)).setValue(100);
/* 461 */     ((JLabel)this.packMessageLabels.get(pack)).setText(message);
/* 462 */     ((JLabel)this.packTransferLabels.get(pack)).setText("");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackFailed(MultiPack pack, String message) {
/* 468 */     ((JProgressBar)this.packProgressBars.get(pack)).setValue(0);
/* 469 */     ((JLabel)this.packMessageLabels.get(pack)).setText(message);
/* 470 */     ((JLabel)this.packTransferLabels.get(pack)).setText("");
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean verify() {
/* 475 */     if (!this.updateHandler.verify())
/*     */     {
/* 477 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 481 */     this.progressPanel.removeAll();
/* 482 */     this.packProgressBars.clear();
/* 483 */     this.packMessageLabels.clear();
/* 484 */     this.packTransferLabels.clear();
/*     */     
/* 486 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getTotalProgress() {
/* 491 */     return this.totalProgress;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getPackName() {
/* 496 */     return this.packName;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackChangelog(String changelog) {
/* 502 */     this.owner.setPackChangelog(changelog);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\UpdateView.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */