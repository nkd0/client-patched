/*     */ package com.wurmonline.client.options;
/*     */ 
/*     */ import com.wurmonline.client.launcherfx.WurmMain;
/*     */ import com.wurmonline.client.renderer.OutlineColors;
/*     */ import com.wurmonline.client.renderer.cell.CellRenderable;
/*     */ import com.wurmonline.client.util.GLHelper;
/*     */ import java.awt.RenderingHints;
/*     */ import java.io.PrintStream;
/*     */ import java.util.Arrays;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import org.lwjgl.opengl.GL11;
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
/*     */ public final class Options
/*     */ {
/*  29 */   public static final boolean USE_DEV_DEBUG = !WurmMain.IS_RELEASE;
/*     */ 
/*     */   
/*     */   public static final int SHOW_BBOX = 0;
/*     */ 
/*     */   
/*  35 */   public static boolean SHOW_COLLISION_DATA = USE_DEV_DEBUG;
/*     */   
/*  37 */   public static boolean SHOW_SURFACE_WATER = USE_DEV_DEBUG; public static final boolean SHOW_MODEL_LOADING = false;
/*     */   
/*     */   static {
/*  40 */     if (USE_DEV_DEBUG);
/*     */   } public static final boolean SHOW_BOUNDING_BOXES = false;
/*     */   static {
/*  43 */     if (USE_DEV_DEBUG);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean SHOW_GRAPHICS_DEBUG = false;
/*     */   
/*  49 */   static final Map<String, Option> allOptions = new LinkedHashMap<>();
/*     */ 
/*     */   
/*  52 */   private static final Set<Option> dynamicOptions = new HashSet<>();
/*     */   
/*  54 */   private static final Set<Option> aaOptions = new HashSet<>();
/*     */   
/*  56 */   private static final Set<Option> anisoOptions = new HashSet<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  61 */   private static final Set<Option> readonlyOptions = new HashSet<>();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  66 */   private static final Set<Option> deadOptions = new HashSet<>();
/*     */ 
/*     */ 
/*     */   
/*  70 */   private static final Set<Option> partialOptions = new HashSet<>();
/*     */ 
/*     */ 
/*     */   
/*  74 */   private static final Set<Option> unreadyOptions = new HashSet<>();
/*     */ 
/*     */   
/*  77 */   public static final LongOption settingsVersion = new LongOption("settings_version", readonlyOptions, 9L);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  82 */   public static final DisplayOption screenSettings = new DisplayOption("display_settings", readonlyOptions);
/*     */   
/*  84 */   public static final FloatRangeOption screenBrightness = new FloatRangeOption("screen_brightness", dynamicOptions, 0.0F, -1.0F, 1.0F);
/*     */ 
/*     */   
/*  87 */   public static final BooleanOption debugMode = new BooleanOption("debug_mode", readonlyOptions, false);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  93 */   public static final MultiOption waterDetail = new MultiOption("water_detail", dynamicOptions, 2, new String[] { "Low", "Medium", "High" });
/*     */ 
/*     */ 
/*     */   
/*  97 */   public static final MultiOption reflections = new MultiOption("reflections", dynamicOptions, 2, new String[] { "Disabled", "Sky", "Sky & Terrain", "Sky, Terrain & Trees", "Almost Everything" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 104 */   public static final MultiOption terrainDetail = new MultiOption("terrain_res", readonlyOptions, 2, new String[] { "Low", "Medium", "High" });
/*     */   
/* 106 */   public static final MultiOption treeRenderingDistance = new MultiOption("trees", dynamicOptions, 3, new String[] { "Very Short", "Short", "Medium", "Far", "Extreme" });
/*     */   
/* 108 */   public static final MultiOption structureRenderingDistance = new MultiOption("structure_render_distance", dynamicOptions, 3, new String[] { "Very Short", "Short", "Medium", "Far", "Extreme" });
/*     */ 
/*     */   
/* 111 */   public static final MultiOption itemCreatureRenderingDistance = new MultiOption("item_creature_render_distance", dynamicOptions, 3, new String[] { "Very Short", "Short", "Medium", "Far", "Extreme" });
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 116 */   public static final MultiOption tileDecorations = new MultiOption("tiledecorations", unreadyOptions, 2, new String[] { "Very Sparse", "Sparse", "Medium", "Dense", "Extreme" });
/*     */   
/* 118 */   public static final MultiOption caveDetail = new MultiOption("cavedetail", dynamicOptions, 2, new String[] { "Low", "Medium", "High" });
/*     */ 
/*     */   
/* 121 */   public static final MultiOption skyDetail = new MultiOption("skydetail", unreadyOptions, 1, new String[] { "Low", "Medium", "High" });
/*     */ 
/*     */   
/* 124 */   public static final BooleanOption renderDistant = new BooleanOption("render_distant_terrain", unreadyOptions, true);
/* 125 */   public static final BooleanOption normalMapping = new BooleanOption("normal_maps", readonlyOptions, false);
/*     */ 
/*     */ 
/*     */   
/* 129 */   public static final BooleanOption fastYield = new BooleanOption("fast_yield", dynamicOptions, false);
/*     */ 
/*     */   
/* 132 */   public static final BooleanOption useCompressedTexture = new BooleanOption("compressed_textures", unreadyOptions, false);
/*     */   
/* 134 */   public static final BooleanOption useCompressedTextureS3TC = new BooleanOption("compressed_textures_S3TC", unreadyOptions, true);
/*     */ 
/*     */ 
/*     */   
/* 138 */   public static final MultiOption screenshotFileFormat = new MultiOption("screenshot_file_format", dynamicOptions, 1, new String[] { "PNG", "JPG" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 146 */   public static final MultiOption fogCoordSrc = new MultiOption("fog_coord_src", unreadyOptions, 0, new String[] { "Ignore", "Current Fog Coordinate (Faster)", "Current Fragment Depth (Nicer)" });
/*     */ 
/*     */ 
/*     */   
/* 150 */   public static final MultiOption enableFontSmoothing = new MultiOption("font_antialias", readonlyOptions, 2, new String[] { "Off", "Dynamic", "On" });
/*     */ 
/*     */   
/* 153 */   public static final MultiOption antialiasSampleLevel = new MultiOption("use_antialiasing", readonlyOptions, 1, new String[] { "0", "2", "4", "8", "16" });
/*     */ 
/*     */   
/* 156 */   public static final MultiOption anisotropicFilteringLevel = new MultiOption("use_anisotropic_filtering", anisoOptions, 4, new String[] { "1", "2", "4", "8", "16" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 163 */   public static final MultiOption modelLoaderThreadCount = new MultiOption("model_loading_threads", readonlyOptions, 3, new String[] { "1", "2", "3", "4", "8" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 170 */   public static final BooleanOption useFastClockWorkAround = new BooleanOption("use_fast_clock_work_around", readonlyOptions, true);
/*     */ 
/*     */   
/* 173 */   public static final MultiOption gameClientThreadPriority = new MultiOption("game_client_thread_priority", readonlyOptions, 2, new String[] { "Minimum", "Low", "Normal", "High", "Very High" });
/*     */ 
/*     */ 
/*     */   
/* 177 */   public static final MultiOption modelLoaderThreadPriority = new MultiOption("model_loader_thread_priority", readonlyOptions, 2, new String[] { "Minimum", "Low", "Normal", "High", "Very High" });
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
/* 193 */   public static final MultiOption maxTextureSize = new MultiOption("max_texture_size", partialOptions, 2, new String[] { "Low", "Medium", "High", "Very High" });
/*     */ 
/*     */   
/* 196 */   public static final MultiOption playerTextureSize = new MultiOption("player_texture_size", readonlyOptions, 2, new String[] { "256", "512", "1024", "2048" });
/*     */ 
/*     */   
/* 199 */   public static final MultiOption reflectionTextureSize = new MultiOption("reflection_texture_size", dynamicOptions, 2, new String[] { "Low", "Medium", "High" });
/*     */ 
/*     */ 
/*     */   
/* 203 */   public static final MultiOption offscreenTextureSize = new MultiOption("offscreen_texture_size", dynamicOptions, 2, new String[] { "Low", "Medium", "High", "Very High" });
/*     */ 
/*     */ 
/*     */   
/* 207 */   public static final MultiOption megaTextureSize = new MultiOption("mega_texture_size", readonlyOptions, 6, new String[] { "256", "512", "1024", "2048", "4096", "8192", "No Limit" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 217 */   public static final MultiOption textureScalingHint = new MultiOption("hint_texture_scaling", partialOptions, 2, new String[] { "Nearest Neighbour (Fastest)", "Bilinear", "Bicubic (Nicest)" });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 225 */   public static final MultiOption selfAnimationplayback = new MultiOption("animation_playback_self", dynamicOptions, 0, new String[] { "All", "Walking Only", "None" });
/*     */ 
/*     */ 
/*     */   
/* 229 */   public static final MultiOption colladaAnimations = new MultiOption("collada_animations", readonlyOptions, 3, new String[] { "None", "Low", "Medium", "High", "Extreme" });
/*     */ 
/*     */ 
/*     */   
/* 233 */   public static final BooleanOption enableContributionCulling = new BooleanOption("enable_contribution_culling", dynamicOptions, false);
/*     */   
/* 235 */   public static final RangeOption contributionCullingStatic = new RangeOption("contribution_culling", dynamicOptions, 200, 0, 200);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 241 */   public static final BooleanOption enableLod = new BooleanOption("enable_lod", dynamicOptions, true);
/* 242 */   public static final MultiOption lod = new MultiOption("lod", dynamicOptions, 1, new String[] { "Short", "Normal", "Far" });
/*     */ 
/*     */   
/* 245 */   public static final BooleanOption tileTransitions = new BooleanOption("tile_transitions", dynamicOptions, true);
/*     */   
/* 247 */   public static final BooleanOption renderSunGlare = new BooleanOption("render_sun_glare", dynamicOptions, false);
/* 248 */   public static final BooleanOption prettyTrees = new BooleanOption("use_tree_models", dynamicOptions, true);
/* 249 */   public static final BooleanOption limitDynamicLights = new BooleanOption("limit_dynamic_lights", dynamicOptions, true);
/* 250 */   public static final RangeOption maxDynamicLights = new RangeOption("max_dynamic_lights", dynamicOptions, 8, 1, 16);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 255 */   public static final BooleanOption phobiaModels = new BooleanOption("use_phobia_models", readonlyOptions, false);
/*     */ 
/*     */   
/* 258 */   public static final BooleanOption prettyWeather = new BooleanOption("use_weather_particles", dynamicOptions, true);
/* 259 */   public static final BooleanOption useNonAlphaParticles = new BooleanOption("use_non_alpha_particles", dynamicOptions, true);
/* 260 */   public static final BooleanOption useAlphaParticles = new BooleanOption("use_alpha_particles", dynamicOptions, true);
/*     */   
/* 262 */   public static final BooleanOption rememberPassword = new BooleanOption("remember_password", readonlyOptions, true);
/* 263 */   public static final BooleanOption updateOptionalPacks = new BooleanOption("update_optional", deadOptions, true);
/* 264 */   public static final BooleanOption readEula = new BooleanOption("has_read_eula", readonlyOptions, false);
/* 265 */   public static final BooleanOption startDedicatedServer = new BooleanOption("start_dedicated_server", readonlyOptions, false);
/* 266 */   public static final MultiOption sendClientData = new MultiOption("submit_client_data", readonlyOptions, 0, new String[] { "Ask Every Time", "Always Submit", "Never Submit" });
/*     */ 
/*     */ 
/*     */   
/* 270 */   public static final MultiOption soundEngine = new MultiOption("sound_engine", readonlyOptions, 2, new String[] { "Disable", "Software", "Hardware (OpenAL)" });
/*     */ 
/*     */ 
/*     */   
/* 274 */   public static final BooleanOption eigcPushToTalkEnabled = new BooleanOption("togglePushToTalk", dynamicOptions, true);
/* 275 */   public static final BooleanOption cacheSounds = new BooleanOption("sound_cache_enabled", dynamicOptions, true);
/*     */   
/* 277 */   public static final BooleanOption soundDoppler = new BooleanOption("sound_doppler_enabled", dynamicOptions, false);
/* 278 */   public static final BooleanOption playMusic = new BooleanOption("sound_play_music", unreadyOptions, true);
/* 279 */   public static final BooleanOption playFootsteps = new BooleanOption("sound_play_footsteps", unreadyOptions, true);
/* 280 */   public static final BooleanOption playCombat = new BooleanOption("sound_play_combat", dynamicOptions, true);
/* 281 */   public static final BooleanOption playDoor = new BooleanOption("sound_play_door", dynamicOptions, true);
/* 282 */   public static final BooleanOption playEmotes = new BooleanOption("sound_play_emotes", dynamicOptions, true);
/* 283 */   public static final BooleanOption playWork = new BooleanOption("sound_play_work", dynamicOptions, true);
/* 284 */   public static final BooleanOption playAmbients = new BooleanOption("sound_play_ambients", unreadyOptions, true);
/* 285 */   public static final BooleanOption playBuzz = new BooleanOption("sound_play_buzz", unreadyOptions, true);
/* 286 */   public static final BooleanOption playWeather = new BooleanOption("sound_play_weather", unreadyOptions, true);
/* 287 */   public static final BooleanOption playPMAlert = new BooleanOption("sound_play_PMAlert", dynamicOptions, false);
/* 288 */   public static final RangeOption buzzLevel = new RangeOption("sound_buzzlevel", unreadyOptions, 2, 0, 20);
/* 289 */   public static final RangeOption footStepsLevel = new RangeOption("sound_footstepslevel", unreadyOptions, 10, 0, 20);
/* 290 */   public static final RangeOption musicsLevel = new RangeOption("sound_music_level", unreadyOptions, 5, 0, 10);
/*     */   
/* 292 */   public static final RangeOption soundAlGain = new RangeOption("sound_al_gain", dynamicOptions, 15, 0, 30);
/*     */   
/* 294 */   public static final MultiOption guiTransparancy = new MultiOption("gui_opacity", dynamicOptions, 3, new String[] { "0% (Transparent)", "25%", "50%", "75%", "100% (Opaque)" });
/*     */   
/* 296 */   public static final MultiOption guiSkins = new MultiOption("gui_skin", dynamicOptions, 1, new String[] { "Classic", "Ironwood", "Classic Light" });
/*     */ 
/*     */ 
/*     */   
/* 300 */   public static final RangeOption freeLookModeSensitivity = new RangeOption("free_look_mode_sensitivity", dynamicOptions, 10, 1, 21);
/* 301 */   public static final BooleanOption freeLookModeDisableOnOpenComponent = new BooleanOption("free_look_mode_disable_on_open_component", dynamicOptions, false);
/* 302 */   public static final BooleanOption freeLookModeDisableOnCloseComponent = new BooleanOption("free_look_mode_disable_on_close_component", dynamicOptions, false);
/* 303 */   public static final BooleanOption freeLookModeDisableOnCombat = new BooleanOption("free_look_mode_disable_on_combat", dynamicOptions, false);
/*     */   
/* 305 */   public static final BooleanOption bobView = new BooleanOption("viewport_bob", deadOptions, true);
/* 306 */   public static final BooleanOption chatCensor = new BooleanOption("censor_chat", dynamicOptions, true);
/* 307 */   public static final BooleanOption timestamps = new BooleanOption("setting_timestamps", dynamicOptions, true);
/* 308 */   public static final BooleanOption markTextRead = new BooleanOption("mark_text_read", dynamicOptions, true);
/* 309 */   public static final BooleanOption silentFriends = new BooleanOption("silent_friends_update", dynamicOptions, false);
/* 310 */   public static final BooleanOption localInEvent = new BooleanOption("local_list_in_event", readonlyOptions, false);
/* 311 */   public static final BooleanOption isExtraTileData = new BooleanOption("send_extra_tile_data", readonlyOptions, false);
/* 312 */   public static final BooleanOption disableSelectAllShortcut = new BooleanOption("disable_select_all_shortcut", dynamicOptions, 
/* 313 */       Locale.getDefault().equals(Locale.forLanguageTag("pl-PL")));
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 318 */   public static final GLOption useGLSL = new GLOption("glsl_enabled", readonlyOptions, true);
/*     */   
/* 320 */   public static final GLOption useVBO = new GLOption("vbo_enabled", readonlyOptions, false);
/*     */   
/* 322 */   public static final GLOption useFBO = new GLOption("fbo_enabled", readonlyOptions, true);
/*     */   
/* 324 */   public static final GLOption useMultiDraw = new GLOption("multidraw_enabled", readonlyOptions, false);
/*     */   
/* 326 */   public static final GLOption useNonPowerOfTwo = new GLOption("non_power_of_two", readonlyOptions, false);
/*     */ 
/*     */ 
/*     */   
/* 330 */   public static final GLOption useAutoMipMaps = new GLOption("auto_mipmaps_enabled", readonlyOptions, false);
/* 331 */   public static final GLOption useOcclusionQueries = new GLOption("occlusion_queries_enabled", readonlyOptions, true);
/*     */   
/* 333 */   public static final GLOption useDepthClamping = new GLOption("depth_clamp_enabled", readonlyOptions, true);
/*     */   
/* 335 */   public static final BooleanOption renderPicked = new BooleanOption("outline_picking", dynamicOptions, true);
/*     */   
/* 337 */   public static final MultiOption shadowMapSize = new MultiOption("shadow_mapsize", dynamicOptions, 1, new String[] { "Small", "Medium", "Large", "Huge" });
/*     */   
/* 339 */   public static final MultiOption shadowLevel = new MultiOption("shadow_level", dynamicOptions, 0, new String[] { "Disabled", "Simple Objects", "Objects", "Objects & Structures", "Everything" });
/*     */ 
/*     */ 
/*     */   
/* 343 */   public static final MultiOption rendererType = new MultiOption("renderer_type", dynamicOptions, 1, new String[] { "Legacy", "Modern" });
/*     */ 
/*     */   
/* 346 */   public static final MultiOption resolutionScale = new MultiOption("supersampling", dynamicOptions, 0, new String[] { "100%", "125%", "150%", "175%", "200%" });
/*     */   
/* 348 */   public static final BooleanOption useBloom = new BooleanOption("render_bloom", dynamicOptions, false);
/* 349 */   public static final BooleanOption useVignette = new BooleanOption("render_vignette", dynamicOptions, false);
/* 350 */   public static final BooleanOption useFXAA = new BooleanOption("render_fxaa", dynamicOptions, false);
/*     */ 
/*     */ 
/*     */   
/* 354 */   public static final BooleanOption logExtraErrors = new BooleanOption("log_extra_errors", dynamicOptions, false);
/*     */   
/* 356 */   public static final BooleanOption inverseMouse = new BooleanOption("inverse_mouse", dynamicOptions, false);
/*     */   
/* 358 */   public static final RangeOption fontSizeStatic = new RangeOption("font_static", readonlyOptions, 11, 10, 26);
/* 359 */   public static final RangeOption fontSizeDefault = new RangeOption("font_default", readonlyOptions, 11, 10, 26);
/* 360 */   public static final RangeOption fontSizeItalian = new RangeOption("font_italian", deadOptions, 11, 10, 26);
/* 361 */   public static final RangeOption fontSizeBold = new RangeOption("font_bold", deadOptions, 11, 10, 26);
/* 362 */   public static final RangeOption fontSizeHeader = new RangeOption("font_header", readonlyOptions, 24, 10, 36);
/* 363 */   public static final RangeOption fontSizeMonospaced = new RangeOption("font_monospaced", deadOptions, 11, 10, 26);
/*     */   
/* 365 */   public static final BooleanOption saveSkillsOnExit = new BooleanOption("save_skills_on_quit", dynamicOptions, false);
/* 366 */   public static final BooleanOption impColumn = new BooleanOption("impColumn", partialOptions, true);
/* 367 */   public static final BooleanOption showKChat = new BooleanOption("showKChat", deadOptions, true);
/* 368 */   public static final MultiOption eventLogRotation = new MultiOption("event_log_rotation", readonlyOptions, 2, new String[] { "Disable", "Single File", "Monthly Files", "Daily Files" });
/*     */   
/* 370 */   public static final MultiOption ircLogRotation = new MultiOption("irc_log_rotation", readonlyOptions, 2, new String[] { "Disable", "Single File", "Monthly Files", "Daily Files" });
/*     */   
/* 372 */   public static final MultiOption otherLogRotation = new MultiOption("other_log_rotation", readonlyOptions, 2, new String[] { "Disable", "Single File", "Monthly Files", "Daily Files" });
/*     */   
/* 374 */   public static final MultiOption keyboardLayout = new MultiOption("keyboard_layout", dynamicOptions, 0, new String[] { "Default", "Cyrillic", "Greek" });
/*     */ 
/*     */   
/* 377 */   public static final MultiOption ircNotifications = new MultiOption("irc_notif", dynamicOptions, 0, new String[] { "Everything", "Messages", "Messages With My Name" });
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
/* 401 */   public static final MultiOption customTimerSource = new MultiOption("custim_timer_source", readonlyOptions, 1, new String[] { "Profile Folder", "Player Folder" });
/*     */   
/* 403 */   public static final StringOption customTimer1 = new StringOption("customTimer1", dynamicOptions, "-1|-1");
/* 404 */   public static final StringOption customTimer2 = new StringOption("customTimer2", dynamicOptions, "-1|-1");
/* 405 */   public static final StringOption customTimer3 = new StringOption("customTimer3", dynamicOptions, "-1|-1");
/* 406 */   public static final StringOption customTimer4 = new StringOption("customTimer4", dynamicOptions, "-1|-1");
/* 407 */   public static final StringOption customTimer5 = new StringOption("customTimer5", dynamicOptions, "-1|-1");
/*     */   
/* 409 */   public static final StringOption connectByIpIp = new StringOption("connectByIpIp", dynamicOptions, "127.0.0.1");
/* 410 */   public static final StringOption connectByIpPort = new StringOption("connectByIpport", dynamicOptions, "3724");
/*     */ 
/*     */   
/* 413 */   public static final MultiOption keybindingsSource = new MultiOption("key_bindings_source", readonlyOptions, 0, new String[] { "Profile Folder", "Player Folder" });
/*     */ 
/*     */   
/* 416 */   public static final MultiOption autorunSource = new MultiOption("auto_run_source", readonlyOptions, 0, new String[] { "Profile Folder", "Player Folder" });
/*     */ 
/*     */   
/* 419 */   public static final MultiOption execSource = new MultiOption("exec_source", dynamicOptions, 0, new String[] { "Profile Folder", "Player Folder" });
/*     */ 
/*     */ 
/*     */   
/* 423 */   public static final BooleanOption mountRotation = new BooleanOption("mount_rotation", dynamicOptions, false);
/*     */   
/* 425 */   public static final BooleanOption cameraBob = new BooleanOption("head_bob", dynamicOptions, true);
/*     */ 
/*     */   
/* 428 */   public static final ColorOption colorNeutralOutline = new ColorOption("color_outline_neutral", dynamicOptions, OutlineColors.NEUTRAL.array());
/* 429 */   public static final ColorOption colorAllyOutline = new ColorOption("color_outline_ally", dynamicOptions, OutlineColors.ALLY.array());
/* 430 */   public static final ColorOption colorFriendOutline = new ColorOption("color_outline_friend", dynamicOptions, OutlineColors.FRIEND.array());
/* 431 */   public static final ColorOption colorHostileOutline = new ColorOption("color_outline_hostile", dynamicOptions, OutlineColors.HOSTILE.array());
/*     */   
/* 433 */   public static final MultiOption multiColorUsage = new MultiOption("multicolor_usage", dynamicOptions, 1, new String[] { "None", "Combat", "Event", "Combat and Event" });
/*     */ 
/*     */   
/* 436 */   private static final float[] colorSystemDefault = new float[] { 0.5F, 1.0F, 0.5F };
/*     */   
/* 438 */   public static final ColorOption colorSystem = new ColorOption("color_system", dynamicOptions, colorSystemDefault);
/* 439 */   private static final float[] colorErrorDefault = new float[] { 1.0F, 0.3F, 0.3F };
/*     */   
/* 441 */   public static final ColorOption colorError = new ColorOption("color_error", dynamicOptions, colorErrorDefault);
/* 442 */   private static final float[] colorWhiteDefault = new float[] { 1.0F, 1.0F, 1.0F };
/*     */   
/* 444 */   public static final ColorOption colorWhite = new ColorOption("color_white", dynamicOptions, colorWhiteDefault);
/* 445 */   private static final float[] colorBlackDefault = new float[] { 0.0F, 0.0F, 0.0F };
/*     */   
/* 447 */   public static final ColorOption colorBlack = new ColorOption("color_black", dynamicOptions, colorBlackDefault);
/* 448 */   private static final float[] colorNavyBlueDefault = new float[] { 0.23F, 0.39F, 1.0F };
/*     */   
/* 450 */   public static final ColorOption colorNavyBlue = new ColorOption("color_navy_blue", dynamicOptions, colorNavyBlueDefault);
/* 451 */   private static final float[] colorGreenDefault = new float[] { 0.4F, 0.72F, 0.47F };
/*     */   
/* 453 */   public static final ColorOption colorGreen = new ColorOption("color_green", dynamicOptions, colorGreenDefault);
/* 454 */   private static final float[] colorRedDefault = new float[] { 1.0F, 0.0F, 0.0F };
/*     */   
/* 456 */   public static final ColorOption colorRed = new ColorOption("color_red", dynamicOptions, colorRedDefault);
/* 457 */   private static final float[] colorMaroonDefault = new float[] { 0.5F, 0.0F, 0.0F };
/*     */   
/* 459 */   public static final ColorOption colorMaroon = new ColorOption("color_maroon", dynamicOptions, colorMaroonDefault);
/* 460 */   private static final float[] colorPurpleDefault = new float[] { 0.5F, 0.0F, 0.5F };
/*     */   
/* 462 */   public static final ColorOption colorPurple = new ColorOption("color_purple", dynamicOptions, colorPurpleDefault);
/* 463 */   private static final float[] colorOrangeDefault = new float[] { 1.0F, 0.58F, 0.04F };
/*     */   
/* 465 */   public static final ColorOption colorOrange = new ColorOption("color_orange", dynamicOptions, colorOrangeDefault);
/* 466 */   private static final float[] colorYellowDefault = new float[] { 1.0F, 1.0F, 0.0F };
/*     */   
/* 468 */   public static final ColorOption colorYellow = new ColorOption("color_yellow", dynamicOptions, colorYellowDefault);
/* 469 */   private static final float[] colorLimeDefault = new float[] { 0.5F, 1.0F, 0.5F };
/*     */   
/* 471 */   public static final ColorOption colorLime = new ColorOption("color_lime", dynamicOptions, colorLimeDefault);
/* 472 */   private static final float[] colorTealDefault = new float[] { 0.0F, 0.5F, 0.5F };
/*     */   
/* 474 */   public static final ColorOption colorTeal = new ColorOption("color_teal", dynamicOptions, colorTealDefault);
/* 475 */   private static final float[] colorCyanDefault = new float[] { 0.0F, 1.0F, 1.0F };
/*     */   
/* 477 */   public static final ColorOption colorCyan = new ColorOption("color_cyan", dynamicOptions, colorCyanDefault);
/* 478 */   private static final float[] colorRoyalBlueDefault = new float[] { 0.5F, 0.5F, 1.0F };
/*     */   
/* 480 */   public static final ColorOption colorRoyalBlue = new ColorOption("color_royal_blue", dynamicOptions, colorRoyalBlueDefault);
/* 481 */   private static final float[] colorFuchsiaDefault = new float[] { 1.0F, 0.0F, 1.0F };
/*     */   
/* 483 */   public static final ColorOption colorFuchsia = new ColorOption("color_fuchsia", dynamicOptions, colorFuchsiaDefault);
/* 484 */   private static final float[] colorGreyDefault = new float[] { 0.5F, 0.75F, 1.0F };
/*     */   
/* 486 */   public static final ColorOption colorGrey = new ColorOption("color_grey", dynamicOptions, colorGreyDefault);
/* 487 */   private static final float[] colorSilverDefault = new float[] { 0.75F, 0.75F, 0.75F };
/*     */   
/* 489 */   public static final ColorOption colorSilver = new ColorOption("color_silver", dynamicOptions, colorSilverDefault);
/* 490 */   private static final float[] colorEnchantNameDefault = new float[] { 0.0F, 0.5F, 0.5F };
/* 491 */   public static final ColorOption colorEnchantName = new ColorOption("color_enchant_name", dynamicOptions, colorEnchantNameDefault);
/* 492 */   private static final float[] colorEnchantDescDefault = new float[] { 0.5F, 0.5F, 1.0F };
/* 493 */   public static final ColorOption colorEnchantDesc = new ColorOption("color_enchant_desc", dynamicOptions, colorEnchantDescDefault);
/* 494 */   private static final float[] colorEnchantPowerDefault = new float[] { 0.0F, 1.0F, 1.0F };
/* 495 */   public static final ColorOption colorEnchantPower = new ColorOption("color_enchant_power", dynamicOptions, colorEnchantPowerDefault);
/* 496 */   private static final float[] colorAcidDefault = new float[] { 1.0F, 1.0F, 0.0F };
/* 497 */   public static final ColorOption colorAcid = new ColorOption("color_salve_acid", dynamicOptions, colorAcidDefault);
/* 498 */   private static final float[] colorFireDefault = new float[] { 1.0F, 0.0F, 0.0F };
/* 499 */   public static final ColorOption colorFire = new ColorOption("color_salve_fire", dynamicOptions, colorFireDefault);
/* 500 */   private static final float[] colorFrostDefault = new float[] { 0.0F, 0.0F, 1.0F };
/* 501 */   public static final ColorOption colorFrost = new ColorOption("color_salve_frost", dynamicOptions, colorFrostDefault);
/*     */   
/* 503 */   public static final BooleanOption loadInventoryStartup = new BooleanOption("loadInventoryStartup", dynamicOptions, true);
/* 504 */   public static final BooleanOption colorItemsDamage = new BooleanOption("colorItemsDamage", readonlyOptions, true);
/*     */   
/* 506 */   public static final BooleanOption enableQuickKeybinds = new BooleanOption("quick_keybinds", readonlyOptions, true);
/*     */   
/* 508 */   public static final BooleanOption thirdPersonCamera = new BooleanOption("thirdPerson", dynamicOptions, false);
/* 509 */   public static final RangeOption fovHorizontal = new RangeOption("fov_horizontal", readonlyOptions, 80, 60, 110);
/* 510 */   public static final RangeOption fpsLimitBackground = new RangeOption("fps_limit_background", dynamicOptions, 30, 5, 60);
/* 511 */   public static final RangeOption fpsLimit = new RangeOption("fps_limit", dynamicOptions, 60, 15, 120);
/* 512 */   public static final BooleanOption fpsLimitEnabled = new BooleanOption("fps_limit_enabled", dynamicOptions, true);
/* 513 */   public static final BooleanOption useNanoTimer = new BooleanOption("use_nano_timer", readonlyOptions, false);
/*     */   
/* 515 */   public static final BooleanOption hidePersonalGoalOnStarup = new BooleanOption("hide_personal_goal", dynamicOptions, false);
/* 516 */   public static final BooleanOption hideOnScreenInfoMessages = new BooleanOption("hide_onscreen_info_messages", dynamicOptions, false);
/* 517 */   public static final BooleanOption hideOnScreenFailMessages = new BooleanOption("hide_onscreen_fail_messages", dynamicOptions, false);
/* 518 */   public static final BooleanOption hideOnScreenHostileMessages = new BooleanOption("hide_onscreen_hostile_messages", dynamicOptions, false);
/* 519 */   public static final BooleanOption hideMenuExamine = new BooleanOption("hide_menu_examine", dynamicOptions, false);
/* 520 */   public static final BooleanOption hideMenuSpamMode = new BooleanOption("hide_menu_spam_mode", dynamicOptions, true);
/* 521 */   public static final BooleanOption hideMenuNoTarget = new BooleanOption("hide_menu_no_target", dynamicOptions, false);
/* 522 */   public static final BooleanOption hideMenuStop = new BooleanOption("hide_menu_stop", dynamicOptions, false);
/* 523 */   public static final BooleanOption showBodyInInventory = new BooleanOption("show_body_in_inventory", readonlyOptions, false);
/* 524 */   public static final BooleanOption showOldQuickbarButtons = new BooleanOption("show_old_quickbar", readonlyOptions, false);
/* 525 */   public static final BooleanOption treeListOutline = new BooleanOption("treelist_outline", dynamicOptions, true);
/*     */   
/* 527 */   public static final BooleanOption highResBinoculars = new BooleanOption("high_res_binoculars", dynamicOptions, true);
/* 528 */   public static final MultiOption skillgainMinimum = new MultiOption("skillgain_minimum", dynamicOptions, 1, new String[] { "Never", "Per 1.0 Increase", "Per 0.1 Increase", "Per 0.01 Increase", "Per 0.001 Increase", "Always" });
/*     */   
/* 530 */   public static final BooleanOption hideAlignmentSkillgain = new BooleanOption("skillgain_no_alignment", dynamicOptions, true);
/* 531 */   public static final BooleanOption hideFavorSkillgain = new BooleanOption("skillgain_no_favor", dynamicOptions, true);
/* 532 */   public static final BooleanOption noWorldRender = new BooleanOption("no_world_render", dynamicOptions, false);
/* 533 */   public static final BooleanOption noTerrainRender = new BooleanOption("no_terrain_render", dynamicOptions, false);
/* 534 */   public static final BooleanOption noBrightness = new BooleanOption("no_brightness", dynamicOptions, false);
/* 535 */   public static final BooleanOption modelsAreResident = new BooleanOption("resident_models", readonlyOptions, false);
/* 536 */   public static final LongOption testMode = new LongOption("test_mode", dynamicOptions, 0L);
/* 537 */   public static final BooleanOption attachEquipment = new BooleanOption("test_attach_equipment", dynamicOptions, false);
/* 538 */   public static final BooleanOption materialAsSuffix = new BooleanOption("material_as_suffix", readonlyOptions, true);
/* 539 */   public static final BooleanOption shiftDragEnabled = new BooleanOption("enable_shift_drag", dynamicOptions, false);
/* 540 */   public static final BooleanOption hideInactiveFriendsFromList = new BooleanOption("hide_inactive_friends", readonlyOptions, false);
/*     */   
/* 542 */   public static final RangeOption shiftDragDefault = new RangeOption("shift_drag_default", dynamicOptions, 10, 1, 100);
/* 543 */   public static final BooleanOption vsyncEnabled = new BooleanOption("enable_vsync", readonlyOptions, false);
/* 544 */   public static final BooleanOption logGLErrors = new BooleanOption("log_gl_errors", dynamicOptions, false);
/* 545 */   public static final BooleanOption debugsEnabled = new BooleanOption("enable_debugs", dynamicOptions, false);
/* 546 */   public static final RangeOption seasonOverride = new RangeOption("season_override", readonlyOptions, 0, 0, 4);
/*     */ 
/*     */   
/* 549 */   public static final BooleanOption gpuSkinning = new BooleanOption("gpu_skinning", dynamicOptions, true);
/*     */ 
/*     */   
/* 552 */   public static final BooleanOption glslDebugLoading = new BooleanOption("glsl_debug_loading", dynamicOptions, false);
/*     */   
/* 554 */   public static final RangeOption maxShaderLights = new RangeOption("max_shader_lights", readonlyOptions, 8, 2, 8);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean debugsEnabledThisFrame;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void dumpOptionValues() {
/* 574 */     dumpOptionValues(System.out, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void dumpOptionValues(PrintStream dst, String separator) {
/* 585 */     Option[] options = (Option[])allOptions.values().toArray((Object[])new Option[0]);
/* 586 */     Arrays.sort(options, new Comparator<Option>()
/*     */         {
/*     */           
/*     */           public int compare(Option o1, Option o2)
/*     */           {
/* 591 */             return o1.key.compareTo(o2.key);
/*     */           }
/*     */         });
/*     */     
/* 595 */     if (separator == null) {
/*     */       
/* 597 */       for (Option opt : options) {
/* 598 */         dst.println(opt);
/*     */       }
/*     */     } else {
/*     */       
/* 602 */       dst.print(options[0]);
/* 603 */       for (int i = 1; i < options.length; i++) {
/*     */         
/* 605 */         dst.print(separator);
/* 606 */         dst.print(options[i]);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public static interface OptionsCheckCallback {
/*     */     void showMessageDialog(String param1String);
/*     */     
/*     */     boolean showConfirmDialog(String param1String); }
/*     */   
/*     */   public static void saveAllOptions() {
/* 616 */     for (Option opt : allOptions.values()) {
/* 617 */       opt.saveValue();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void touchAllOptions() {
/* 625 */     for (Option opt : allOptions.values()) {
/* 626 */       opt.loadValue();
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
/*     */   public static int convertWurmOptionToThreadPriority(MultiOption option) {
/* 641 */     int priority = 5;
/*     */     
/* 643 */     if (option != null)
/*     */     
/* 645 */     { switch (option.value())
/*     */       
/*     */       { case 0:
/* 648 */           priority = 1;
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
/* 667 */           return priority;case 1: priority = 3; return priority;case 2: priority = 5; return priority;case 3: priority = 7; return priority;case 4: priority = 9; return priority; }  System.out.println("Unexpected Thread priority value so going to use NORM_PRIORITY."); priority = 5; }  return priority;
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
/*     */ 
/*     */   
/*     */   public static final void applyFogCoordinateSourceOption() {
/* 684 */     if (fogCoordSrc.value() != 0) {
/*     */       
/* 686 */       if (fogCoordSrc.value() == 1) {
/* 687 */         GL11.glFogi(33872, 33873);
/* 688 */       } else if (fogCoordSrc.value() == 2) {
/* 689 */         GL11.glFogi(33872, 33874);
/*     */       } 
/* 691 */       if (USE_DEV_DEBUG)
/*     */       {
/*     */         
/* 694 */         GLHelper.checkGlError("WARNING: The was an error while applying Fog Coordinate Source Option");
/*     */       }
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
/*     */ 
/*     */   
/*     */   public static final Object getTextureScalingHint() {
/* 713 */     switch (textureScalingHint.value())
/*     */     
/*     */     { case 0:
/* 716 */         hint = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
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
/* 729 */         return hint;case 1: hint = RenderingHints.VALUE_INTERPOLATION_BILINEAR; return hint;case 2: hint = RenderingHints.VALUE_INTERPOLATION_BICUBIC; return hint; }  Object hint = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR; return hint;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int getTextureSize(MultiOption option) {
/* 737 */     switch (option.value()) {
/*     */       
/*     */       case 0:
/* 740 */         return 256;
/*     */       case 1:
/* 742 */         return 512;
/*     */       case 2:
/* 744 */         return 1024;
/*     */       case 3:
/* 746 */         return 2048;
/*     */       case 4:
/* 748 */         return 4096;
/*     */       case 5:
/* 750 */         return 8192;
/*     */     } 
/* 752 */     return 16384;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final float getLODMultiplier() {
/* 758 */     float optionsLodMultiplier = 1.0F;
/* 759 */     switch (lod.value())
/*     */     
/*     */     { case 0:
/* 762 */         optionsLodMultiplier = 0.5F;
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
/* 775 */         return optionsLodMultiplier;case 1: optionsLodMultiplier = 1.0F; return optionsLodMultiplier;case 2: optionsLodMultiplier = 2.0F; return optionsLodMultiplier; }  optionsLodMultiplier = 1.0F; return optionsLodMultiplier;
/*     */   }
/*     */ 
/*     */   
/*     */   public static final float getResolutionModifier() {
/* 780 */     switch (resolutionScale.value()) {
/*     */       
/*     */       case 0:
/* 783 */         return 1.0F;
/*     */       case 1:
/* 785 */         return 1.25F;
/*     */       case 2:
/* 787 */         return 1.5F;
/*     */       case 3:
/* 789 */         return 1.75F;
/*     */       case 4:
/* 791 */         return 2.0F;
/*     */     } 
/* 793 */     return 1.0F;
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
/*     */   
/*     */   public static final String getScreenshotFileFomat() {
/* 809 */     switch (screenshotFileFormat.value())
/*     */     
/*     */     { case 0:
/* 812 */         fileFormat = "png";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 822 */         return fileFormat;case 1: fileFormat = "jpg"; return fileFormat; }  String fileFormat = "jpg"; return fileFormat;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void findOptionValue(String key) {
/* 827 */     Option exact = allOptions.get(key);
/* 828 */     if (exact != null) {
/*     */       
/* 830 */       System.out.println(exact);
/*     */       
/*     */       return;
/*     */     } 
/* 834 */     System.out.println("Looking for options matching '" + key + "':");
/* 835 */     boolean found = false;
/* 836 */     for (String candidate : allOptions.keySet()) {
/*     */       
/* 838 */       if (candidate.indexOf(key) != -1) {
/*     */         
/* 840 */         System.out.println(allOptions.get(candidate));
/* 841 */         found = true;
/*     */       } 
/*     */     } 
/* 844 */     if (!found)
/*     */     {
/* 846 */       System.out.println("No matches found.");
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
/*     */   public static void setOptionValue(String key, String value) {
/* 861 */     Option option = allOptions.get(key);
/* 862 */     if (option == null) {
/*     */       
/* 864 */       System.out.println("No such option '" + key + "'");
/*     */       
/*     */       return;
/*     */     } 
/* 868 */     setOptionValue(option, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setOptionValue(Option option, String value) {
/* 873 */     if (dynamicOptions.contains(option)) {
/*     */       
/* 875 */       option.setString(value);
/* 876 */       option.notifyListeners();
/* 877 */       System.out.println(option.key + " now has value " + option.valueString());
/*     */ 
/*     */       
/* 880 */       CellRenderable.world.setWantsRefresh(true);
/*     */       
/*     */       return;
/*     */     } 
/* 884 */     if (aaOptions.contains(option)) {
/*     */       
/* 886 */       option.setString(value);
/* 887 */       System.out.println(option.key + " now has value " + option.valueString());
/*     */       
/*     */       return;
/*     */     } 
/* 891 */     if (anisoOptions.contains(option)) {
/*     */       
/* 893 */       option.setString(value);
/* 894 */       System.out.println(option.key + " now has value " + option.valueString());
/*     */       
/*     */       return;
/*     */     } 
/* 898 */     if (readonlyOptions.contains(option)) {
/*     */       
/* 900 */       System.out.println(option.key + " cannot be changed while playing.");
/*     */       
/*     */       return;
/*     */     } 
/* 904 */     if (deadOptions.contains(option)) {
/*     */       
/* 906 */       System.out.println(option.key + " has no effect.");
/*     */       
/*     */       return;
/*     */     } 
/* 910 */     if (partialOptions.contains(option)) {
/*     */       
/* 912 */       option.setString(value);
/* 913 */       System.out.println("[Experimental] " + option.key + " now has value " + option.valueString());
/*     */       
/*     */       return;
/*     */     } 
/* 917 */     if (unreadyOptions.contains(option)) {
/*     */       
/* 919 */       System.out.println(option.key + " does not support changing yet.");
/*     */       
/*     */       return;
/*     */     } 
/* 923 */     System.out.println("Error: No change handler for " + option);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static boolean isDynamic(Option option) {
/* 929 */     if (readonlyOptions.contains(option) || deadOptions.contains(option) || unreadyOptions.contains(option))
/*     */     {
/* 931 */       return false;
/*     */     }
/* 933 */     return true;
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
/*     */   public static final void checkOptionsVersion() {
/* 945 */     switch ((int)settingsVersion.value()) {
/*     */ 
/*     */       
/*     */       default:
/* 949 */         System.out.println("Options up-to-date!");
/*     */         return;
/*     */       
/*     */       case 0:
/*     */       case 1:
/*     */       case 2:
/* 955 */         useAutoMipMaps.setInCore();
/* 956 */         useFBO.setInCore();
/* 957 */         useGLSL.setInCore();
/* 958 */         useMultiDraw.setInCore();
/* 959 */         useNonPowerOfTwo.setInCore();
/* 960 */         useOcclusionQueries.setInCore();
/* 961 */         useVBO.setInCore();
/*     */ 
/*     */       
/*     */       case 3:
/* 965 */         limitDynamicLights.set(true);
/* 966 */         maxDynamicLights.set(8);
/* 967 */         vsyncEnabled.set(false);
/*     */       
/*     */       case 4:
/* 970 */         useFBO.set(useFBO.value() - 1);
/* 971 */         useVBO.set(useVBO.value() - 1);
/*     */       
/*     */       case 5:
/* 974 */         useFBO.set(useFBO.value() + 1);
/*     */       
/*     */       case 6:
/* 977 */         readEula.set(false);
/*     */       
/*     */       case 7:
/* 980 */         enableContributionCulling.set(true);
/* 981 */         contributionCullingStatic.set(200);
/* 982 */         maxDynamicLights.set(7); break;
/*     */       case 8:
/*     */         break;
/* 985 */     }  if (WurmMain.USES_TEST_SERVER) {
/* 986 */       normalMapping.set(true);
/*     */     }
/*     */     
/* 989 */     settingsVersion.setString("Intentionally resetting settings version.");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\options\Options.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */