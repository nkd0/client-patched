/*     */ package com.wurmonline.client.startup.splash;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.options.Options;
/*     */ import com.wurmonline.client.renderer.Color;
/*     */ import com.wurmonline.client.renderer.Matrix;
/*     */ import com.wurmonline.client.renderer.backend.BackBuffer;
/*     */ import com.wurmonline.client.renderer.backend.IndexBuffer;
/*     */ import com.wurmonline.client.renderer.backend.Pipeline;
/*     */ import com.wurmonline.client.renderer.backend.Primitive;
/*     */ import com.wurmonline.client.renderer.backend.Queue;
/*     */ import com.wurmonline.client.renderer.backend.Target;
/*     */ import com.wurmonline.client.renderer.backend.VertexBuffer;
/*     */ import com.wurmonline.client.renderer.gui.text.TextFont;
/*     */ import com.wurmonline.client.resources.textures.BuiltinTexture;
/*     */ import com.wurmonline.client.resources.textures.ImageTexture;
/*     */ import com.wurmonline.client.resources.textures.ImageTextureLoader;
/*     */ import com.wurmonline.client.resources.textures.Texture;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class StartupRenderer
/*     */ {
/*  33 */   private static final String[] possibleMotds = new String[] { "\"I am not your servant!\" - William Benth", "\"We will never add dragons.\" - Notch", "\"I'm an angel. ... Now I'm a goddess!\" - Mona", "\"Do not mistake purpose for malice.\" - Terean of the Ice", "\"Burning homes, burning hearts\" - the Scrolls of Magranon", "\"There's no need to reason with Fo. He already knows.\" - unknown priest", "\"Killed by that which shouldn't be.\" - from a village tombstone", "\"Send the poor and the condemned!\" - Treion, High Advisor", "\"It makes perfect sense, I just don't know why yet!\" - Terean of the Flames", "\"Hold your ground! Don't let her pass!\" - Wossoo, Dragonslayer", "\"If it were to.. vanish.. they'd never know.\" - Treion", "\"The lands are wild, that's certain. But rich!\" - Trader Dole", "\"Ah-hahaha! A volcano in newtown!\" - the puppetmaster", "\"Everybody danec!\" - Notch", "\"What am i speaking in?\" - the Jester", "\"What, I can die if I simply dig up some of this dirt? Yeah sure.\" - famous last words", "\"It bit my arm off! Quick, hand me a satchel!\" - Ilena Nedanstrom", "\"We need boats. Lots of boats.\" - Tich, harbormaster", "\"I'll take care of Auras!\" - spirit guard", "\"The taint was far worse than we suspected. It was even in the trees!\" - Renon, Master Scout", "\"One boar, two boar, three boar, bear! Lady Red can your dreams hear!\" - nursery rhyme", "\"You have my life, but never my sword.\" - Terean of the Rock", "\"Harder! Better! Faster! Stronger!\" - Daft Punk, slavedriver", "\"Sewer lost in net!\" - Trina Denalon, city planner", "\"These spiders are becoming a problem.\" - Hargus, head of the city guard", "\"Destroy all creatures! They cannot be regenerated!\" - Fiana, zombie hunter", "\"It's just a flesh wound!\" - the Black Knight", "\"Oh.\" - said by a squire after activating the Orb of Doom in the middle of a big melee", "(sorry, no quote today)", "\"Your hate is rejected by my contempt.\" - Starving, Trollslayer", "\"It is not what is there that matters. What matters is what is there no more.\" - Leve'dara, HOTS Philosopher/Destroyer", "\"Love is the treasure - tolerance is the key.\" - Goglepox, Fo Priest", "\"Death is coming\" - Female champion of Libila.", "\"One boar, two boar, thr..\" - child near the Trollwoods", "\"I'm reasonably certain.\" - Geton, witnessing against a Libilian priest", "\"It all depends on us finding the Scales.\" - Treion, High Advisor", "\"You wish to see my face? I don't think you do.\" - The Masked Woman", "\"Ouch! That hurt!\" - John Stumblefoot", "\"It's all a big scam, you see..\" - whistleblower", "\"Show me your face, coward!\" - William Benth", "\"Love, compassion, help. In that order.\" - Terean of the Wind", "\"Every truth needs only six words.\" - Merkon Sikcis", "\"No worries mother. It is just too difficult.\" - child during a dragon attack", "\"Hour by hour, minute by minute, second by second, I lose one more piece of my sanity.\" - Garrettwademan, Weaponsmith", "\"This looks really bugged\" - Rolf", "\"I'd rather be greedy than jealous\" - Mol Rehan trader", "\"It's all luck, luck, luck.\" - Nosyt, slayer of dragons", "\"Wurm really isn't a game about \"wilderness survival\". It's a game about starving to death in the wilderness, and then being eaten by wolves.\" - Malcola", "\"My stress is so much lower since I've given up hope\" - Torgen", "\"I don't care who you are. Only what you're becoming\" - Vynoran Educator", "\"There is no dark side in the moon, really. Matter of fact it's all dark. The only thing that makes it look light is the sun\" - Gerry O'Driscoll", "\"There is a queen of six sevens and nines\" - Papa Legba", "\"There is a king that will steal your soul\" - Papa Legba", "\"It's a sin that somehow light is changing to shadow\" - On The Turning Away", "\"We all started from the bottom.\" - Troll King", "\"That's not a knife, this is a knife!\" - Sandyar, the weaponsmith", "\"Once a tiny innocent tree, today a mighty forest.\" - Ent", "\"They're loyal, but pretty dumb.\" - The Skeleton Necromancer", "\"So you thought you seen it all.\" - A deed builder", "\"Here you can sail the 12 seas!\" - Pirate", "\"Ever seen a twofaced man?\" - Nogump", "\"Baaa\" - Zcul", "\"Bridges will be in by xmas\" - Rolf 2006", "\"Wondering if you can take that pig in a fight? Check 'Animals' on Wurmpedia.com\"", "\"Welcome to Wurm, in a few hours you will be lost, confused, hungry, thirsty, probably half dead, and yet strangely addicted.\"", "\"Tip: Standing above an enemy while fighting provides an offensive bonus!\"", "\"Tip: Keep your items secure on Freedom in locked chests and buildings or within guarded settlements!\"", "\"Tip: The Wurmpedia is your friend, so use it wisely! You can access it by pressing H and typing the item name.\"", "\"Tip: Actions taking longer than usual? Make sure to keep your food and water bars high so you can regain stamina quickly!\"", "\"Tip: Fire went out? Make sure to keep fires fuelled with wood or peat!\"", "\"Tip: Wounds won't heal? Make sure to bandage them with cotton, or treat them with healing covers or salves!\"", "\"Tip: Moving too slow? Make sure you're not encumbered, climbing, out of stamina or wounded!\"", "\"Tip: Do you have a suggestion or idea for the game? Tell us on the forum!\"", "\"Tip: Keep up to date with what the team is doing via twitter, the team blog, the website and the forum!\"", "\"Tip: Life is easier when in a village, you don't have to do everything for yourself.\"", "\"Tip: Some aggressive creatures do not swim, if things go badly you could escape.\"", "\"Tip: Swimming requires stamina, once your stamina is gone you will start to drown. Always start with full stamina.\"", "\"Tip: Actions take less time as you get more skilled or use higher quality tools. \"", "\"Tip: When travelling inland, take a container of water.\"", "\"Tip: Traders will barter items as well as sell items for coins.\"", "\"Tip: Type /help in a chat window to see some useful commands.\"", "\"Tip: Type help in local chat to make kingdom guards attack aggressive creatures.\"", "\"Tip: You gain more thievery skill if you do it at larger risk such as with guards around.\"", "\"Tip: Use a practice doll to get to 20 fighting skill easily.\"", "\"Tip: Almost drowning? Right-click the body option and select Last Gasp.\"", "\"Tip: Cross-Server PM not working?  Right-click the body option and select profile.\"", "\"Tip: Be certain to attach locks to your vehicles in order to manage permissions for their use.\"", "\"Tip: Death is not the end. Find your corpse soon after and you can recover your items!\"", "\"If wurm was easy I wouldn't play it - Duce\"" };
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
/* 125 */   private final TextFont text = TextFont.getText();
/*     */   
/* 127 */   private final TextFont motdText = TextFont.getItalicText();
/*     */ 
/*     */   
/*     */   private ImageTexture splashImageTexture;
/*     */ 
/*     */   
/*     */   private static final int phaseCount = 4;
/*     */   
/*     */   private static final float phaseSize = 0.25F;
/*     */   
/* 137 */   private int currentPhase = -1;
/*     */   
/*     */   private float phaseProgress;
/*     */   
/* 141 */   private String startupMessage = "";
/*     */   
/*     */   private final String startupQuote;
/*     */   
/*     */   private String[] quoteLines;
/*     */   
/*     */   private String[] messageLines;
/*     */   
/* 149 */   private int activeLineWidth = -1;
/*     */   
/*     */   private int splashWidth;
/*     */   
/*     */   private int splashHeight;
/*     */   
/*     */   private int logoWidth;
/*     */   
/*     */   private int logoHeight;
/*     */   
/*     */   private boolean isReconnect;
/*     */   
/*     */   private boolean retryRequested;
/*     */   
/*     */   private int xButtonReconnect;
/*     */   
/*     */   private int xButtonQuit;
/*     */   
/*     */   private int wButton;
/*     */   
/*     */   private int yButton;
/*     */   
/*     */   private int hButton;
/*     */   
/*     */   private Pipeline pipeline;
/*     */   private Queue queue;
/*     */   private Primitive rectBackground;
/*     */   private Primitive rectLogotype;
/*     */   private Primitive buttonRetry;
/*     */   private Primitive buttonRetryOutline;
/*     */   private Primitive buttonQuit;
/*     */   private Primitive buttonQuitOutline;
/*     */   private Primitive progressBarDone;
/*     */   private Primitive progressBarNotDone;
/*     */   private Primitive progressBarOutline;
/* 184 */   private final Matrix modelMatrix = new Matrix();
/*     */ 
/*     */   
/*     */   public StartupRenderer(int width, int height) {
/* 188 */     BufferedImage defaultSplash = WurmClientBase.getResourceManager().getResourceAsImage("img.startup.splash");
/* 189 */     if (defaultSplash == null) {
/*     */       
/* 191 */       System.out.println("Could not load fallback splash image, this is impossible!");
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 196 */       assignSplash(defaultSplash, width, height);
/*     */     } 
/*     */     
/* 199 */     this.startupQuote = possibleMotds[(new Random()).nextInt(possibleMotds.length)];
/*     */     
/* 201 */     setupPipeline();
/* 202 */     createPrimitives();
/*     */   }
/*     */ 
/*     */   
/*     */   private void assignSplash(BufferedImage rawImage, int glWidth, int glHeight) {
/* 207 */     int rawWidth = rawImage.getWidth();
/* 208 */     int rawHeight = rawImage.getHeight();
/*     */     
/* 210 */     if (glWidth < rawWidth || glHeight < rawHeight) {
/*     */ 
/*     */       
/* 213 */       float widthFraction = glWidth / rawWidth;
/* 214 */       float heightFraction = glHeight / rawHeight;
/*     */       
/* 216 */       if (widthFraction > heightFraction)
/*     */       {
/*     */         
/* 219 */         this.splashWidth = (int)(rawWidth * heightFraction);
/* 220 */         this.splashHeight = glHeight;
/*     */       
/*     */       }
/*     */       else
/*     */       {
/* 225 */         this.splashWidth = glWidth;
/* 226 */         this.splashHeight = (int)(rawHeight * widthFraction);
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 233 */       this.splashWidth = rawWidth;
/* 234 */       this.splashHeight = rawHeight;
/*     */     } 
/*     */     
/* 237 */     this.splashImageTexture = ImageTextureLoader.loadLinearMegaTexture(rawImage, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(int width, int height) {
/* 242 */     this.pipeline.setViewport(0, 0, width, height);
/* 243 */     this.pipeline.clear(true, true, Color.BLACK, 1.0F);
/*     */     
/* 245 */     this.queue.getProjectionMatrix().orthoProjection(0.0F, width, 0.0F, height, -1.0F, 1.0F);
/* 246 */     this.queue.setViewMatrix(null);
/*     */     
/* 248 */     this.queue.clear();
/*     */ 
/*     */     
/* 251 */     int x = (width - this.splashWidth) / 2;
/* 252 */     int i = (height - this.splashHeight) / 2;
/* 253 */     this.modelMatrix.scaleAndTranslate2D(x, i, this.splashWidth, this.splashHeight);
/* 254 */     this.queue.queue(this.rectBackground, this.modelMatrix);
/*     */ 
/*     */     
/* 257 */     int w = this.logoWidth;
/* 258 */     int h = this.logoHeight;
/* 259 */     int xo = (width - w) / 2;
/* 260 */     yo = (height - h) / 2 - 64;
/* 261 */     this.modelMatrix.scaleAndTranslate2D(xo, yo, w, h);
/* 262 */     this.queue.queue(this.rectLogotype, this.modelMatrix);
/*     */ 
/*     */     
/* 265 */     if (this.activeLineWidth != width) {
/*     */       
/* 267 */       this.activeLineWidth = width;
/* 268 */       this.messageLines = null;
/* 269 */       this.quoteLines = null;
/*     */     } 
/* 271 */     if (this.messageLines == null)
/*     */     {
/* 273 */       this.messageLines = cutString(this.startupMessage, this.activeLineWidth, 0);
/*     */     }
/* 275 */     if (this.quoteLines == null)
/*     */     {
/* 277 */       this.quoteLines = cutString(this.startupQuote, this.activeLineWidth, 0);
/*     */     }
/*     */     
/* 280 */     int messageHeight = this.messageLines.length * this.text.getHeight();
/* 281 */     int y = (height - messageHeight) / 2 + 128;
/*     */     
/* 283 */     this.modelMatrix.scaleAndTranslate2D(0.0F, y, width * this.phaseProgress, messageHeight);
/* 284 */     this.queue.queue(this.progressBarDone, this.modelMatrix);
/*     */     
/* 286 */     this.modelMatrix.scaleAndTranslate2D(width * this.phaseProgress, y, width * (1.0F - this.phaseProgress), messageHeight);
/* 287 */     this.queue.queue(this.progressBarNotDone, this.modelMatrix);
/*     */     
/* 289 */     this.modelMatrix.scaleAndTranslate2D(0.0F, y, width, messageHeight);
/* 290 */     this.queue.queue(this.progressBarOutline, this.modelMatrix);
/*     */     
/* 292 */     for (String line : this.messageLines) {
/*     */       
/* 294 */       y += this.text.getHeight();
/* 295 */       this.text.moveTo((width - this.text.getWidth(line)) / 2, y - 1);
/* 296 */       this.text.paint(this.queue, line, 0.0F, 0.0F, 0.0F, 0.5F);
/* 297 */       this.text.moveTo((width - this.text.getWidth(line)) / 2, y);
/* 298 */       this.text.paint(this.queue, line, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */     } 
/*     */ 
/*     */     
/* 302 */     y += 20;
/*     */     
/* 304 */     for (String line : this.quoteLines) {
/*     */       
/* 306 */       y += this.motdText.getHeight() + this.motdText.getDescent();
/* 307 */       this.motdText.moveTo((width - this.motdText.getWidth(line)) / 2, y - 1);
/* 308 */       this.motdText.paint(this.queue, line, 0.0F, 0.0F, 0.0F, 0.5F);
/* 309 */       this.motdText.moveTo((width - this.motdText.getWidth(line)) / 2, y);
/* 310 */       this.motdText.paint(this.queue, line, 1.0F, 0.9764706F, 0.7254902F, 1.0F);
/*     */     } 
/*     */ 
/*     */     
/* 314 */     if (this.isReconnect) {
/*     */       
/* 316 */       y += 20;
/*     */       
/* 318 */       String retryButtonText = "Retry connection";
/*     */ 
/*     */       
/* 321 */       this.wButton = this.text.getWidth("Retry connection") + 20;
/* 322 */       this.hButton = this.text.getHeight() + this.text.getDescent() * 2;
/* 323 */       this.yButton = y;
/*     */       
/* 325 */       int xCenter = width / 2;
/* 326 */       int xOffset = 100;
/* 327 */       this.xButtonReconnect = xCenter - 100 - this.wButton;
/* 328 */       this.xButtonQuit = xCenter + 100;
/*     */       
/* 330 */       drawButton("Retry connection", this.buttonRetry, this.buttonRetryOutline, this.xButtonReconnect, y, this.wButton, this.hButton);
/* 331 */       drawButton("Quit game", this.buttonQuit, this.buttonQuitOutline, this.xButtonQuit, y, this.wButton, this.hButton);
/*     */     } 
/*     */     
/* 334 */     this.pipeline.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   private void drawButton(String str, Primitive button, Primitive outline, int x, int y, int width, int height) {
/* 339 */     this.modelMatrix.scaleAndTranslate2D(x, y, width, height);
/* 340 */     this.queue.queue(button, this.modelMatrix);
/*     */     
/* 342 */     this.modelMatrix.scaleAndTranslate2D(x + 0.5F, y + 0.5F, width, height);
/* 343 */     this.queue.queue(outline, this.modelMatrix);
/*     */     
/* 345 */     int textWidth = this.text.getWidth(str);
/* 346 */     this.text.moveTo(x + (width - textWidth) / 2, y + this.text.getHeight() + this.text.getDescent());
/* 347 */     this.text.paint(this.queue, str, 1.0F, 1.0F, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setProgress(float aProgress) {
/* 352 */     this.phaseProgress = (this.currentPhase + aProgress) * 0.25F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMessage(String aMessage) {
/* 357 */     this.startupMessage = aMessage;
/* 358 */     this.messageLines = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void nextPhase(String aMessage) {
/* 363 */     this.currentPhase++;
/* 364 */     setProgress(0.0F);
/* 365 */     setMessage(aMessage);
/*     */   }
/*     */   
/*     */   private String[] cutString(String str, int width, int depth) {
/*     */     String[] res;
/* 370 */     if (width <= 0) {
/* 371 */       return new String[] { str };
/*     */     }
/*     */     
/* 374 */     String message = str;
/* 375 */     String remainder = "";
/*     */     
/* 377 */     message = message.trim();
/* 378 */     while (this.text.getWidth(message) > width) {
/*     */       
/* 380 */       int i = message.lastIndexOf(' ');
/*     */       
/* 382 */       if (i <= 0) {
/* 383 */         i = message.length() - 1;
/*     */       }
/* 385 */       if (i <= 0) {
/*     */         
/* 387 */         remainder = message.substring(1) + remainder;
/* 388 */         message = message.substring(0, 1);
/*     */         
/*     */         break;
/*     */       } 
/* 392 */       remainder = message.substring(i) + remainder;
/* 393 */       message = message.substring(0, i);
/*     */     } 
/* 395 */     message = message.trim();
/*     */ 
/*     */     
/* 398 */     if (remainder.trim().length() != 0) {
/*     */       
/* 400 */       res = cutString(remainder, width, depth + 1);
/*     */     }
/*     */     else {
/*     */       
/* 404 */       res = new String[depth + 1];
/*     */     } 
/*     */     
/* 407 */     res[depth] = message;
/*     */     
/* 409 */     return res;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsReconnect(boolean isReconnect) {
/* 414 */     this.isReconnect = isReconnect;
/* 415 */     this.retryRequested = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkMouseClick(int xMouse, int yMouse) {
/* 420 */     if (!this.isReconnect) {
/*     */       return;
/*     */     }
/* 423 */     if (yMouse < this.yButton || yMouse > this.yButton + this.hButton) {
/*     */       return;
/*     */     }
/* 426 */     if (xMouse >= this.xButtonReconnect && xMouse <= this.xButtonReconnect + this.wButton)
/*     */     {
/* 428 */       this.retryRequested = true;
/*     */     }
/*     */     
/* 431 */     if (xMouse >= this.xButtonQuit && xMouse <= this.xButtonQuit + this.wButton)
/*     */     {
/* 433 */       WurmClientBase.performShutdown();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRetryRequested() {
/* 439 */     return this.retryRequested;
/*     */   }
/*     */ 
/*     */   
/*     */   private void setupPipeline() {
/* 444 */     this.pipeline = new Pipeline((Target)new BackBuffer());
/* 445 */     this.queue = new Queue(512, false);
/*     */     
/* 447 */     this.pipeline.addQueue(0, this.queue);
/*     */   }
/*     */ 
/*     */   
/*     */   private void createPrimitives() {
/* 452 */     int sort = 0;
/*     */     
/* 454 */     this.rectBackground = Primitive.createSquare2D();
/* 455 */     this.rectLogotype = Primitive.createSquare2D();
/*     */     
/* 457 */     this.rectLogotype.setBlendMode(Primitive.BlendMode.ALPHABLEND);
/*     */ 
/*     */     
/* 460 */     this.rectBackground.setBlendMode(Primitive.BlendMode.OPAQUE);
/* 461 */     this.rectBackground.setTexture(0, (Texture)this.splashImageTexture);
/*     */     
/* 463 */     if (Options.guiSkins.value() == 1) {
/* 464 */       this.buttonRetry = Primitive.createColoredSquare2D(new Color(0.33F, 0.28F, 0.2F, 0.6F));
/*     */     } else {
/* 466 */       this.buttonRetry = Primitive.createColoredSquare2D(new Color(0.6F, 0.4F, 1.0F, 0.5F));
/* 467 */     }  this.buttonRetry.statesort = ++sort;
/*     */     
/* 469 */     this.buttonRetryOutline = new Primitive();
/*     */     
/* 471 */     this.buttonRetryOutline.type = Primitive.Type.LINELOOP;
/* 472 */     this.buttonRetryOutline.num = 4;
/* 473 */     this.buttonRetryOutline.index = IndexBuffer.create(4, false, false);
/* 474 */     IntBuffer idata = this.buttonRetryOutline.index.lock();
/* 475 */     idata.put(new int[] { 0, 1, 2, 3 });
/*     */ 
/*     */     
/* 478 */     this.buttonRetryOutline.index.unlock();
/* 479 */     this.buttonRetryOutline.vertex = VertexBuffer.create(VertexBuffer.Usage.GUI, 4, true, false, false, true, false, 2, 0, false, false);
/* 480 */     FloatBuffer vdata = this.buttonRetryOutline.vertex.lock();
/* 481 */     vdata.put(new float[] { 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 487 */     this.buttonRetryOutline.vertex.unlock();
/* 488 */     this.buttonRetryOutline.texture[0] = BuiltinTexture.getWhite();
/*     */ 
/*     */     
/* 491 */     this.buttonRetryOutline.setType(Primitive.Type.LINELOOP);
/*     */     
/* 493 */     this.buttonQuit = this.buttonRetry.clone();
/* 494 */     this.buttonQuit.statesort = ++sort;
/* 495 */     this.buttonQuitOutline = this.buttonRetryOutline.clone();
/*     */     
/* 497 */     this.progressBarDone = this.buttonRetry.clone();
/* 498 */     this.progressBarDone.setBlendMode(Primitive.BlendMode.ALPHABLEND);
/*     */     
/* 500 */     this.progressBarNotDone = Primitive.createColoredSquare2D(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 501 */     this.progressBarNotDone.setBlendMode(Primitive.BlendMode.ALPHABLEND);
/*     */     
/* 503 */     this.progressBarOutline = this.buttonRetryOutline.clone();
/*     */   }
/*     */ 
/*     */   
/*     */   public void freeResources() {
/* 508 */     this.queue = null;
/* 509 */     if (this.splashImageTexture != null)
/* 510 */       ImageTextureLoader.deleteTexture(this.splashImageTexture);  this.splashImageTexture = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\splash\StartupRenderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */