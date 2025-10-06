/*     */ package de.vxart.zipupdate.ui;
/*     */ 
/*     */ import de.vxart.zipupdate.ProgressListener;
/*     */ import javax.swing.Box;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JProgressBar;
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
/*     */ public class ProgressPanel
/*     */   extends Box
/*     */   implements ProgressListener
/*     */ {
/*     */   private JProgressBar progressBar;
/*     */   private JLabel message;
/*     */   private JLabel leftDetail;
/*     */   private JLabel rightDetail;
/*     */   private boolean speedShown = true;
/*     */   private boolean timeShown = true;
/*     */   private long start;
/*     */   private long prevSecsLeft;
/*     */   private float prevSpeed;
/*  42 */   private int call = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public ProgressPanel() {
/*  47 */     super(1);
/*     */ 
/*     */ 
/*     */     
/*  51 */     this.message = new JLabel("Â¿?");
/*     */     
/*  53 */     Box box = new Box(0);
/*  54 */     box.add(this.message);
/*  55 */     box.add(Box.createHorizontalGlue());
/*     */     
/*  57 */     this.progressBar = new JProgressBar();
/*  58 */     this.progressBar.setStringPainted(false);
/*     */     
/*  60 */     this.leftDetail = new JLabel(" ");
/*  61 */     this.rightDetail = new JLabel(" ");
/*     */     
/*  63 */     Box details = new Box(0);
/*  64 */     details.add(this.leftDetail);
/*  65 */     details.add(Box.createHorizontalGlue());
/*  66 */     details.add(this.rightDetail);
/*     */     
/*  68 */     add(box);
/*  69 */     add(details);
/*  70 */     add(this.progressBar);
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(String _message) {
/*  75 */     this.message.setText(_message);
/*     */     
/*  77 */     this.leftDetail.setText(" ");
/*  78 */     this.rightDetail.setText(" ");
/*     */     
/*  80 */     this.progressBar.setStringPainted(false);
/*  81 */     this.progressBar.setIndeterminate(true);
/*     */     
/*  83 */     this.start = System.currentTimeMillis();
/*  84 */     this.call = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(String _message, int min, int max) {
/*  89 */     this.message.setText(_message);
/*     */     
/*  91 */     this.progressBar.setStringPainted(true);
/*  92 */     this.progressBar.setIndeterminate(false);
/*     */     
/*  94 */     this.progressBar.setMinimum(min);
/*  95 */     this.progressBar.setMaximum(max);
/*  96 */     this.progressBar.setValue(min);
/*     */     
/*  98 */     this.start = System.currentTimeMillis();
/*  99 */     this.call = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(int value) {
/* 104 */     long now = System.currentTimeMillis();
/*     */     
/* 106 */     float speed = (float)(value / (1L + now - this.start));
/*     */ 
/*     */     
/* 109 */     speed = (speed + this.prevSpeed) / 2.0F;
/*     */     
/* 111 */     String kBytePerSecond = String.valueOf(speed);
/* 112 */     kBytePerSecond = kBytePerSecond.substring(
/* 113 */         0, kBytePerSecond.indexOf('.') + 2);
/*     */     
/* 115 */     this.prevSpeed = speed;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 120 */     int percent = 100 * value / this.progressBar.getMaximum();
/*     */     
/* 122 */     long secsElapsed = (now - this.start) / 1000L;
/* 123 */     long secsTotal = 100L * secsElapsed / (percent + 1);
/* 124 */     long secsLeft = 1L + secsTotal - secsElapsed;
/*     */ 
/*     */     
/* 127 */     secsLeft = (secsLeft + this.prevSecsLeft) / 2L;
/*     */     
/* 129 */     this.prevSecsLeft = secsLeft;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 135 */     if (speed > 0.0F && this.speedShown) {
/* 136 */       this.leftDetail.setText(String.valueOf(kBytePerSecond) + " KB/s");
/*     */     } else {
/* 138 */       this.leftDetail.setText("");
/*     */     } 
/* 140 */     if (this.timeShown) {
/* 141 */       this.rightDetail.setText("(" + getFormattedTime(secsLeft) + " left)");
/*     */     }
/* 143 */     this.progressBar.setValue(value);
/*     */     
/* 145 */     this.call++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void label(String _message) {
/* 150 */     this.message.setText(_message);
/*     */   }
/*     */ 
/*     */   
/*     */   private static String getFormattedTime(long seconds) {
/* 155 */     StringBuffer buffer = new StringBuffer();
/*     */     
/* 157 */     long minutes = seconds / 60L;
/* 158 */     if (minutes > 0L) {
/*     */       
/* 160 */       buffer.append(minutes);
/* 161 */       buffer.append("m ");
/* 162 */       seconds %= 60L;
/*     */     } 
/*     */     
/* 165 */     buffer.append(seconds);
/* 166 */     buffer.append("s");
/*     */     
/* 168 */     return buffer.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getProgress() {
/* 173 */     return this.progressBar.getValue();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void finish() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isSpeedShown() {
/* 183 */     return this.speedShown;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSpeedShown(boolean speedShown) {
/* 188 */     this.speedShown = speedShown;
/*     */     
/* 190 */     if (!speedShown) {
/* 191 */       this.leftDetail.setText(" ");
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean isTimeShown() {
/* 196 */     return this.timeShown;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTimeShown(boolean timeShown) {
/* 201 */     this.timeShown = timeShown;
/*     */     
/* 203 */     if (!timeShown)
/* 204 */       this.rightDetail.setText(" "); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\de\vxart\zipupdat\\ui\ProgressPanel.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */