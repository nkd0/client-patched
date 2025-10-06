/*     */ package com.wurmonline.client.renderer.terrain.weather;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import java.awt.BorderLayout;
/*     */ import java.awt.FlowLayout;
/*     */ import java.awt.GridLayout;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.WindowAdapter;
/*     */ import java.awt.event.WindowEvent;
/*     */ import javax.swing.JCheckBox;
/*     */ import javax.swing.JComponent;
/*     */ import javax.swing.JFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JSlider;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.event.ChangeEvent;
/*     */ import javax.swing.event.ChangeListener;
/*     */ import javax.swing.text.AbstractDocument;
/*     */ import javax.swing.text.AttributeSet;
/*     */ import javax.swing.text.BadLocationException;
/*     */ import javax.swing.text.DocumentFilter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class WeatherControls
/*     */ {
/*     */   final World world;
/*     */   private JFrame frame;
/*     */   private JTextField hourInput;
/*     */   private JTextField minuteInput;
/*     */   private JLabel currentTimeLabel;
/*     */   private static WeatherControls instance;
/*     */   
/*     */   class TimeFilter
/*     */     extends DocumentFilter
/*     */   {
/*     */     final int min;
/*     */     final int max;
/*     */     
/*     */     public TimeFilter(int min, int max) {
/*  44 */       this.min = min;
/*  45 */       this.max = max;
/*     */     }
/*     */     
/*     */     public void insertString(DocumentFilter.FilterBypass fb, int offset, String text, AttributeSet attr) throws BadLocationException {
/*  49 */       fb.insertString(offset, text.toUpperCase(), attr);
/*     */     }
/*     */ 
/*     */     
/*     */     public void replace(DocumentFilter.FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
/*  54 */       StringBuilder newStr = new StringBuilder(fb.getDocument().getText(0, fb.getDocument().getLength()));
/*  55 */       newStr.replace(offset, offset + length, text);
/*  56 */       for (int i = 0; i < text.length(); i++) {
/*     */         
/*  58 */         if (!Character.isDigit(text.charAt(i))) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       try {
/*  63 */         int newNumber = Integer.parseInt(newStr.toString());
/*  64 */         if (newNumber < this.min || newNumber > this.max) {
/*     */           return;
/*     */         }
/*  67 */       } catch (NumberFormatException e) {
/*     */         return;
/*     */       } 
/*     */       
/*  71 */       fb.replace(offset, length, text.toUpperCase(), attrs);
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
/*     */   
/*  86 */   private int lastHour = -1;
/*  87 */   private int lastMinute = -1;
/*     */ 
/*     */   
/*     */   public WeatherControls(World world) {
/*  91 */     this.world = world;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateTimeInputs(int hour, int minute) {
/*  96 */     if (this.hourInput == null || this.hourInput.hasFocus() || this.minuteInput.hasFocus()) {
/*     */       return;
/*     */     }
/*  99 */     this.hourInput.setText((hour < 10) ? ("0" + hour) : ("" + hour));
/* 100 */     this.minuteInput.setText((minute < 10) ? ("0" + minute) : ("" + minute));
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateTimeLabel(int hour, int minute) {
/* 105 */     if (this.currentTimeLabel == null || (hour == this.lastHour && minute == this.lastMinute)) {
/*     */       return;
/*     */     }
/* 108 */     this.lastHour = hour;
/* 109 */     this.lastMinute = minute;
/*     */     
/* 111 */     String hourS = (hour < 10) ? ("0" + hour) : ("" + hour);
/* 112 */     String minuteS = (minute < 10) ? ("0" + minute) : ("" + minute);
/* 113 */     this.currentTimeLabel.setText(" Current time: " + hourS + ":" + minuteS);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 118 */     if (instance != null) {
/*     */       
/* 120 */       instance.frame.setVisible(false);
/* 121 */       instance.frame.dispose();
/*     */     } 
/* 123 */     instance = this;
/* 124 */     this.frame = new JFrame("Wurm Weather Control");
/*     */     
/* 126 */     JPanel panel = new JPanel();
/* 127 */     panel.setLayout(new GridLayout(0, 1));
/*     */     
/* 129 */     final JSlider timeSlider = new JSlider(0, 1440);
/* 130 */     timeSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 135 */             WeatherControls.this.world.setWurmTimeOffset((timeSlider.getValue() * 60));
/* 136 */             if (WeatherControls.this.world.getSky().isTimeFrozen()) {
/*     */               
/* 138 */               WeatherControls.this.world.getSky().setTimeFrozen(false);
/* 139 */               WeatherControls.this.world.getSky().setTime();
/* 140 */               WeatherControls.this.world.getSky().setTimeFrozen(true);
/*     */             } 
/*     */           }
/*     */         });
/* 144 */     panel.add(labelComponent("Timeoffset: ", timeSlider));
/* 145 */     timeSlider.setValue(1440); timeSlider.setValue(0);
/*     */     
/* 147 */     JPanel timePanel = new JPanel();
/*     */     
/* 149 */     ActionListener timeInputListener = new ActionListener()
/*     */       {
/*     */         
/*     */         public void actionPerformed(ActionEvent e)
/*     */         {
/* 154 */           int hour = 0;
/* 155 */           int minute = 0;
/*     */           
/*     */           try {
/* 158 */             hour = WeatherControls.this.hourInput.getText().isEmpty() ? 0 : Integer.parseInt(WeatherControls.this.hourInput.getText());
/* 159 */             minute = WeatherControls.this.minuteInput.getText().isEmpty() ? 0 : Integer.parseInt(WeatherControls.this.minuteInput.getText());
/*     */           }
/* 161 */           catch (NumberFormatException numberFormatException) {}
/*     */ 
/*     */           
/* 164 */           WeatherControls.this.world.setWurmTimeOffsetFromTime(hour, minute, 0);
/*     */         }
/*     */       };
/* 167 */     this.hourInput = new JTextField();
/* 168 */     AbstractDocument hourDoc = (AbstractDocument)this.hourInput.getDocument();
/* 169 */     hourDoc.setDocumentFilter(new TimeFilter(0, 23));
/* 170 */     this.hourInput.setColumns(2);
/* 171 */     this.hourInput.addActionListener(timeInputListener);
/*     */     
/* 173 */     this.minuteInput = new JTextField();
/* 174 */     AbstractDocument minuteDoc = (AbstractDocument)this.minuteInput.getDocument();
/* 175 */     minuteDoc.setDocumentFilter(new TimeFilter(0, 59));
/* 176 */     this.minuteInput.setColumns(2);
/* 177 */     this.minuteInput.addActionListener(timeInputListener);
/*     */     
/* 179 */     final JCheckBox freezeTimeCheckbox = new JCheckBox("Freeze time");
/* 180 */     freezeTimeCheckbox.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 185 */             WeatherControls.this.world.getSky().setTimeFrozen(freezeTimeCheckbox.isSelected());
/*     */           }
/*     */         });
/* 188 */     JLabel setTimeLabel = new JLabel("Set time: ");
/* 189 */     this.currentTimeLabel = new JLabel();
/* 190 */     timePanel.add(setTimeLabel);
/* 191 */     timePanel.add(this.hourInput);
/* 192 */     timePanel.add(this.minuteInput);
/* 193 */     timePanel.add(this.currentTimeLabel);
/* 194 */     timePanel.add(freezeTimeCheckbox);
/* 195 */     timePanel.setLayout(new FlowLayout(0, 0, 0));
/*     */     
/* 197 */     long totalMinutes = this.world.getWurmTime() / 60L;
/* 198 */     long totalHours = totalMinutes / 60L;
/* 199 */     updateTimeLabel((int)(totalHours % 24L), (int)(totalMinutes % 60L));
/*     */     
/* 201 */     panel.add(timePanel);
/*     */     
/* 203 */     final JSlider windDirSlider = new JSlider(0, 360);
/* 204 */     windDirSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 209 */             Weather.getInstance().setWindDir(windDirSlider.getValue());
/*     */           }
/*     */         });
/* 212 */     panel.add(labelComponent("Wind angle: ", windDirSlider));
/* 213 */     windDirSlider.setValue(180);
/*     */     
/* 215 */     final JSlider windForceSlider = new JSlider(-50, 50);
/* 216 */     windForceSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 221 */             Weather.getInstance().setWindForce(windForceSlider.getValue() / 100.0F);
/*     */           }
/*     */         });
/* 224 */     panel.add(labelComponent("Wind force: ", windForceSlider));
/* 225 */     windForceSlider.setValue(-50); windForceSlider.setValue(0);
/*     */     
/* 227 */     final JSlider cloudSlider = new JSlider(0, 100);
/* 228 */     cloudSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 233 */             Weather.getInstance().setCloudiness(cloudSlider.getValue() / 100.0F);
/*     */           }
/*     */         });
/* 236 */     panel.add(labelComponent("Cloudiness: ", cloudSlider));
/* 237 */     cloudSlider.setValue(100); cloudSlider.setValue(0);
/*     */     
/* 239 */     final JSlider rainSlider = new JSlider(0, 100);
/* 240 */     rainSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 245 */             Weather.getInstance().setRain(rainSlider.getValue() / 100.0F);
/*     */           }
/*     */         });
/* 248 */     panel.add(labelComponent("Rain: ", rainSlider));
/* 249 */     rainSlider.setValue(100); rainSlider.setValue(0);
/*     */     
/* 251 */     final JSlider tempSlider = new JSlider(-100, 100);
/* 252 */     tempSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 257 */             Weather.getInstance().setTemperature(tempSlider.getValue());
/*     */           }
/*     */         });
/* 260 */     panel.add(labelComponent("Temperature: ", tempSlider));
/* 261 */     tempSlider.setValue(20);
/*     */     
/* 263 */     final JSlider fogSlider = new JSlider(0, 100);
/* 264 */     fogSlider.addChangeListener(new ChangeListener()
/*     */         {
/*     */           
/*     */           public void stateChanged(ChangeEvent e)
/*     */           {
/* 269 */             (Weather.getInstance()).foginess = fogSlider.getValue() / 100.0F;
/*     */           }
/*     */         });
/* 272 */     panel.add(labelComponent("Foggyness: ", fogSlider));
/* 273 */     fogSlider.setValue(100); fogSlider.setValue(0);
/*     */     
/* 275 */     this.frame.addWindowListener(new WindowAdapter()
/*     */         {
/*     */           public void windowClosing(WindowEvent e)
/*     */           {
/* 279 */             Weather.getInstance().setIgnoreWeather(false);
/* 280 */             WeatherControls.this.world.getSky().setTimeFrozen(false);
/* 281 */             WeatherControls.this.world.setWurmTimeOffset(0L);
/*     */           }
/*     */         });
/*     */     
/* 285 */     this.frame.setContentPane(panel);
/* 286 */     this.frame.pack();
/* 287 */     this.frame.setResizable(false);
/* 288 */     this.frame.setVisible(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public static WeatherControls getInstance() {
/* 293 */     return instance;
/*     */   }
/*     */ 
/*     */   
/*     */   private JComponent labelComponent(String label, JComponent component) {
/* 298 */     JPanel panel = new JPanel();
/* 299 */     panel.setLayout(new BorderLayout());
/* 300 */     panel.add(new JLabel(label), "West");
/* 301 */     panel.add(component, "Center");
/* 302 */     return panel;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\terrain\weather\WeatherControls.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */