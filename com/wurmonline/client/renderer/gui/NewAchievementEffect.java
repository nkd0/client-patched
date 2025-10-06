/*     */ package com.wurmonline.client.renderer.gui;
/*     */ 
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.effects.Effect;
/*     */ import java.util.LinkedList;
/*     */ import java.util.Queue;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NewAchievementEffect
/*     */   extends Effect
/*     */ {
/*     */   private final HeadsUpDisplay hud;
/*     */   private final NewAchievementComponent newAchievementComponent;
/*     */   private boolean showAchievement;
/*     */   private boolean fadeIn;
/*     */   private float fadeAlpha;
/*     */   
/*     */   private static final class PendingAchievement
/*     */   {
/*     */     private final String name;
/*     */     private final byte type;
/*     */     
/*     */     PendingAchievement(String name, byte type) {
/*  26 */       this.name = name;
/*  27 */       this.type = type;
/*     */     }
/*     */ 
/*     */     
/*     */     public String getName() {
/*  32 */       return this.name;
/*     */     }
/*     */ 
/*     */     
/*     */     public byte getType() {
/*  37 */       return this.type;
/*     */     }
/*     */   }
/*     */   
/*  41 */   private final Queue<PendingAchievement> pendingAchievements = new LinkedList<>();
/*     */ 
/*     */   
/*     */   public NewAchievementEffect(World world, HeadsUpDisplay hud) {
/*  45 */     super(world);
/*  46 */     this.hud = hud;
/*  47 */     this.newAchievementComponent = new NewAchievementComponent();
/*  48 */     this.showAchievement = false;
/*  49 */     this.fadeIn = false;
/*  50 */     this.fadeAlpha = 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gameTick() {
/*  56 */     if (this.showAchievement) {
/*     */       
/*  58 */       if (this.fadeIn) {
/*     */         
/*  60 */         this.fadeAlpha += 0.041666668F;
/*  61 */         if (this.fadeAlpha > 2.5F)
/*     */         {
/*  63 */           this.fadeIn = false;
/*     */         }
/*     */       }
/*     */       else {
/*     */         
/*  68 */         this.fadeAlpha -= 0.041666668F;
/*     */         
/*  70 */         if (this.fadeAlpha <= 0.0F) {
/*     */           
/*  72 */           stopShowingAchievement();
/*     */ 
/*     */           
/*  75 */           PendingAchievement pa = this.pendingAchievements.poll();
/*  76 */           if (pa != null)
/*     */           {
/*  78 */             startShowingAchievement(pa);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  83 */       this.newAchievementComponent.setFadeAlpha(this.fadeAlpha);
/*     */     } 
/*     */     
/*  86 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addNewAchievement(String name, byte type) {
/*  91 */     PendingAchievement pa = new PendingAchievement(name, type);
/*     */     
/*  93 */     if (this.showAchievement) {
/*     */ 
/*     */       
/*  96 */       this.pendingAchievements.offer(pa);
/*     */     }
/*     */     else {
/*     */       
/* 100 */       startShowingAchievement(pa);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void startShowingAchievement(PendingAchievement pa) {
/* 106 */     this.newAchievementComponent.addNewAchievement(pa.getName(), pa.getType());
/* 107 */     this.hud.toggleComponent(this.newAchievementComponent, true);
/* 108 */     this.showAchievement = true;
/* 109 */     this.fadeIn = true;
/* 110 */     this.fadeAlpha = 0.0F;
/* 111 */     this.newAchievementComponent.setFadeAlpha(this.fadeAlpha);
/*     */   }
/*     */ 
/*     */   
/*     */   private void stopShowingAchievement() {
/* 116 */     this.hud.toggleComponent(this.newAchievementComponent, false);
/* 117 */     this.showAchievement = false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\gui\NewAchievementEffect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */