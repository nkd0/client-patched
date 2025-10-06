/*     */ package com.wurmonline.client.plugins.deedexport;
/*     */ 
/*     */ import com.wurmonline.client.WurmClientBase;
/*     */ import com.wurmonline.client.game.NearTerrainDataBuffer;
/*     */ import com.wurmonline.client.game.World;
/*     */ import com.wurmonline.client.renderer.structures.FenceData;
/*     */ import com.wurmonline.client.renderer.structures.FloorData;
/*     */ import com.wurmonline.client.renderer.structures.RoofData;
/*     */ import com.wurmonline.client.renderer.structures.StructureData;
/*     */ import com.wurmonline.client.renderer.structures.WallData;
/*     */ import com.wurmonline.mesh.BushData;
/*     */ import com.wurmonline.mesh.FoliageAge;
/*     */ import com.wurmonline.mesh.Tiles;
/*     */ import com.wurmonline.mesh.TreeData;
/*     */ import com.wurmonline.shared.constants.StructureConstants;
/*     */ import com.wurmonline.shared.constants.StructureConstantsEnum;
/*     */ import java.io.OutputStream;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Random;
/*     */ import javax.xml.parsers.DocumentBuilder;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import javax.xml.parsers.ParserConfigurationException;
/*     */ import javax.xml.transform.Transformer;
/*     */ import javax.xml.transform.TransformerException;
/*     */ import javax.xml.transform.TransformerFactory;
/*     */ import javax.xml.transform.dom.DOMSource;
/*     */ import javax.xml.transform.stream.StreamResult;
/*     */ import org.w3c.dom.Document;
/*     */ import org.w3c.dom.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeedPlannerExporter
/*     */   extends DeedExporter
/*     */ {
/*  40 */   private final String[][] objectPositions = new String[][] { { "TOP_LEFT", "TOP_CENTER", "TOP_RIGHT" }, { "MIDDLE_LEFT", "MIDDLE_CENTER", "MIDDLE_RIGHT" }, { "BOTTOM_LEFT", "BOTTOM_CENTER", "BOTTOM_RIGHT" } };
/*     */   
/*     */   private final Map<Tiles.Tile, String> groundTypesMap;
/*     */   
/*     */   private final Map<TreeData.TreeType, String> treeTypesMap;
/*     */   
/*     */   private final Map<BushData.BushType, String> bushTypesMap;
/*     */   
/*     */   private final Map<StructureConstantsEnum, String> wallTypesMap;
/*     */   
/*     */   private final Map<StructureConstantsEnum, String> fenceTypesMap;
/*     */   private final Map<StructureConstants.FloorMaterial, String> floorMaterialsMap;
/*     */   private final Map<StructureConstants.FloorType, String> floorTypesMap;
/*     */   private final Map<StructureConstants.FloorType, String> standaloneFloorsMap;
/*     */   private final Map<StructureConstants.FloorMaterial, String> roofTypesMap;
/*     */   
/*     */   public DeedPlannerExporter() {
/*  57 */     super("DeedPlanner 2", "MAP");
/*  58 */     this.random = new Random();
/*     */     
/*  60 */     this.groundTypesMap = new HashMap<>();
/*  61 */     this.groundTypesMap.put(Tiles.Tile.TILE_GRASS, "gr");
/*  62 */     this.groundTypesMap.put(Tiles.Tile.TILE_DIRT, "di");
/*  63 */     this.groundTypesMap.put(Tiles.Tile.TILE_DIRT_PACKED, "pd");
/*  64 */     this.groundTypesMap.put(Tiles.Tile.TILE_SAND, "sa");
/*  65 */     this.groundTypesMap.put(Tiles.Tile.TILE_MARSH, "ma");
/*  66 */     this.groundTypesMap.put(Tiles.Tile.TILE_STEPPE, "st");
/*  67 */     this.groundTypesMap.put(Tiles.Tile.TILE_TUNDRA, "tu");
/*  68 */     this.groundTypesMap.put(Tiles.Tile.TILE_FIELD, "fi");
/*  69 */     this.groundTypesMap.put(Tiles.Tile.TILE_FIELD2, "fi");
/*  70 */     this.groundTypesMap.put(Tiles.Tile.TILE_GRAVEL, "gv");
/*  71 */     this.groundTypesMap.put(Tiles.Tile.TILE_COBBLESTONE, "cs");
/*  72 */     this.groundTypesMap.put(Tiles.Tile.TILE_COBBLESTONE_ROUGH, "rcs");
/*  73 */     this.groundTypesMap.put(Tiles.Tile.TILE_COBBLESTONE_ROUND, "csr");
/*  74 */     this.groundTypesMap.put(Tiles.Tile.TILE_STONE_SLABS, "sl");
/*  75 */     this.groundTypesMap.put(Tiles.Tile.TILE_MARBLE_SLABS, "msl");
/*  76 */     this.groundTypesMap.put(Tiles.Tile.TILE_MARBLE_BRICKS, "mb");
/*  77 */     this.groundTypesMap.put(Tiles.Tile.TILE_SLATE_SLABS, "ssl2");
/*  78 */     this.groundTypesMap.put(Tiles.Tile.TILE_SLATE_BRICKS, "ssl");
/*  79 */     this.groundTypesMap.put(Tiles.Tile.TILE_PLANKS, "pl");
/*  80 */     this.groundTypesMap.put(Tiles.Tile.TILE_PLANKS_TARRED, "pl");
/*  81 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE, "ef");
/*  82 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_APPLE, "ef");
/*  83 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_BIRCH, "ef");
/*  84 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_CEDAR, "ef");
/*  85 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_CHERRY, "ef");
/*  86 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_CHESTNUT, "ef");
/*  87 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_FIR, "ef");
/*  88 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_LEMON, "ef");
/*  89 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_LINDEN, "ef");
/*  90 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_MAPLE, "ef");
/*  91 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_OAK, "ef");
/*  92 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_OLIVE, "ef");
/*  93 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_PINE, "ef");
/*  94 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_WALNUT, "ef");
/*  95 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_WILLOW, "ef");
/*  96 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_TREE_ORANGE, "ef");
/*  97 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH, "ef");
/*  98 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_CAMELLIA, "ef");
/*  99 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_GRAPE, "ef");
/* 100 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_LAVENDER, "ef");
/* 101 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_OLEANDER, "ef");
/* 102 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_ROSE, "ef");
/* 103 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_THORN, "ef");
/* 104 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_HAZELNUT, "ef");
/* 105 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_BLUEBERRY, "ef");
/* 106 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_BUSH_RASPBERRY, "ef");
/* 107 */     this.groundTypesMap.put(Tiles.Tile.TILE_ENCHANTED_GRASS, "eg");
/* 108 */     this.groundTypesMap.put(Tiles.Tile.TILE_LAWN, "lw");
/* 109 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE, "fm");
/* 110 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_APPLE, "fm");
/* 111 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_BIRCH, "fm");
/* 112 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_CEDAR, "fm");
/* 113 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_CHERRY, "fm");
/* 114 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_CHESTNUT, "fm");
/* 115 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_FIR, "fm");
/* 116 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_LEMON, "fm");
/* 117 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_LINDEN, "fm");
/* 118 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_MAPLE, "fm");
/* 119 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_OAK, "fm");
/* 120 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_OLIVE, "fm");
/* 121 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_PINE, "fm");
/* 122 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_WALNUT, "fm");
/* 123 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_WILLOW, "fm");
/* 124 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_TREE_ORANGE, "fm");
/* 125 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH, "fm");
/* 126 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_CAMELLIA, "fm");
/* 127 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_GRAPE, "fm");
/* 128 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_LAVENDER, "fm");
/* 129 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_OLEANDER, "fm");
/* 130 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_ROSE, "fm");
/* 131 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_THORN, "fm");
/* 132 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_BLUEBERRY, "fm");
/* 133 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM_BUSH_RASPBERRY, "fm");
/* 134 */     this.groundTypesMap.put(Tiles.Tile.TILE_MYCELIUM, "my");
/* 135 */     this.groundTypesMap.put(Tiles.Tile.TILE_HOLE, "wcaDoor");
/* 136 */     this.groundTypesMap.put(Tiles.Tile.TILE_ROCK, "ro");
/* 137 */     this.groundTypesMap.put(Tiles.Tile.TILE_CLIFF, "cl");
/* 138 */     this.groundTypesMap.put(Tiles.Tile.TILE_LAVA, "la");
/* 139 */     this.groundTypesMap.put(Tiles.Tile.TILE_CLAY, "cy");
/* 140 */     this.groundTypesMap.put(Tiles.Tile.TILE_MOSS, "mo");
/* 141 */     this.groundTypesMap.put(Tiles.Tile.TILE_PEAT, "pe");
/* 142 */     this.groundTypesMap.put(Tiles.Tile.TILE_TAR, "ta");
/* 143 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE, "gr");
/* 144 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_APPLE, "gr");
/* 145 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_BIRCH, "gr");
/* 146 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_CEDAR, "gr");
/* 147 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_CHERRY, "gr");
/* 148 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_CHESTNUT, "gr");
/* 149 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_FIR, "gr");
/* 150 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_LEMON, "gr");
/* 151 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_LINDEN, "gr");
/* 152 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_MAPLE, "gr");
/* 153 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_OAK, "gr");
/* 154 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_OLIVE, "gr");
/* 155 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_PINE, "gr");
/* 156 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_WALNUT, "gr");
/* 157 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_WILLOW, "gr");
/* 158 */     this.groundTypesMap.put(Tiles.Tile.TILE_TREE_ORANGE, "gr");
/* 159 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH, "gr");
/* 160 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_CAMELLIA, "gr");
/* 161 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_GRAPE, "gr");
/* 162 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_LAVENDER, "gr");
/* 163 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_OLEANDER, "gr");
/* 164 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_ROSE, "gr");
/* 165 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_THORN, "gr");
/* 166 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_BLUEBERRY, "gr");
/* 167 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_RASPBERRYE, "gr");
/* 168 */     this.groundTypesMap.put(Tiles.Tile.TILE_BUSH_LINGONBERRY, "tu");
/*     */     
/* 170 */     this.treeTypesMap = new HashMap<>();
/* 171 */     this.treeTypesMap.put(TreeData.TreeType.WILLOW, "will");
/* 172 */     this.treeTypesMap.put(TreeData.TreeType.PINE, "pine");
/* 173 */     this.treeTypesMap.put(TreeData.TreeType.OAK, "oak");
/* 174 */     this.treeTypesMap.put(TreeData.TreeType.MAPLE, "maple");
/* 175 */     this.treeTypesMap.put(TreeData.TreeType.CEDAR, "cedar");
/* 176 */     this.treeTypesMap.put(TreeData.TreeType.BIRCH, "birch");
/* 177 */     this.treeTypesMap.put(TreeData.TreeType.WALNUT, "walnut");
/* 178 */     this.treeTypesMap.put(TreeData.TreeType.LINDEN, "linden");
/* 179 */     this.treeTypesMap.put(TreeData.TreeType.FIR, "fir");
/* 180 */     this.treeTypesMap.put(TreeData.TreeType.CHESTNUT, "chestnut");
/* 181 */     this.treeTypesMap.put(TreeData.TreeType.APPLE, "app");
/* 182 */     this.treeTypesMap.put(TreeData.TreeType.CHERRY, "cherry");
/* 183 */     this.treeTypesMap.put(TreeData.TreeType.LEMON, "lemon");
/* 184 */     this.treeTypesMap.put(TreeData.TreeType.OLIVE, "olive");
/* 185 */     this.treeTypesMap.put(TreeData.TreeType.ORANGE, "orange");
/*     */     
/* 187 */     this.bushTypesMap = new HashMap<>();
/* 188 */     this.bushTypesMap.put(BushData.BushType.CAMELLIA, "cam");
/* 189 */     this.bushTypesMap.put(BushData.BushType.GRAPE, "grape");
/* 190 */     this.bushTypesMap.put(BushData.BushType.LAVENDER, "laven");
/* 191 */     this.bushTypesMap.put(BushData.BushType.ROSE, "rose");
/* 192 */     this.bushTypesMap.put(BushData.BushType.OLEANDER, "olea");
/*     */     
/* 194 */     this.wallTypesMap = new HashMap<>();
/* 195 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_WOODEN, "wWall");
/* 196 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_WOODEN, "wWindow");
/* 197 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_WIDE_WOODEN, "wwWindow");
/* 198 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_ARCHED_WOODEN, "wArch");
/* 199 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_WOODEN, "wtArch");
/* 200 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_WOODEN, "wlArch");
/* 201 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_WOODEN, "wrArch");
/* 202 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_WOODEN, "wDoor");
/* 203 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_CANOPY_WOODEN, "wCanopy");
/* 204 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_WOODEN, "wdDoor");
/*     */     
/* 206 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_STONE_DECORATED, "sWall");
/* 207 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_STONE_DECORATED, "sWindow");
/* 208 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_ARCHED_STONE_DECORATED, "sArch");
/* 209 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_STONE_DECORATED, "stArch");
/* 210 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_STONE_DECORATED, "slArch");
/* 211 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_STONE_DECORATED, "srArch");
/* 212 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_STONE_DECORATED, "sDoor");
/* 213 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_STONE_DECORATED, "sPort");
/* 214 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_STONE_DECORATED, "sdDoor");
/* 215 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_STONE_DECORATED, "sOriel");
/*     */     
/* 217 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_STONE, "psWall");
/* 218 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_STONE, "psWindow");
/* 219 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PLAIN_NARROW_WINDOW, "psnWindow");
/* 220 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_ARCHED_STONE, "psArch");
/* 221 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_STONE, "pstArch");
/* 222 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_STONE, "pslArch");
/* 223 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_STONE, "psrArch");
/* 224 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_STONE, "psDoor");
/* 225 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_STONE, "psPort");
/* 226 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_STONE, "psdDoor");
/* 227 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_STONE, "psBars");
/* 228 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_STONE_PLAIN, "psOriel");
/*     */     
/* 230 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_TIMBER_FRAMED, "tWall");
/* 231 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_TIMBER_FRAMED, "tWindow");
/* 232 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_ARCHED_TIMBER_FRAMED, "tArch");
/* 233 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_TIMBER_FRAMED, "ttArch");
/* 234 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_TIMBER_FRAMED, "tlArch");
/* 235 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_TIMBER_FRAMED, "trArch");
/* 236 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_TIMBER_FRAMED, "tDoor");
/* 237 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_TIMBER_FRAMED, "tdDoor");
/* 238 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_JETTY_TIMBER_FRAMED, "tJetty");
/* 239 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BALCONY_TIMBER_FRAMED, "tBalcony");
/*     */     
/* 241 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_MARBLE, "mbWall");
/* 242 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_MARBLE, "mbWindow");
/* 243 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_NARROW_WINDOW_MARBLE, "mbnWindow");
/* 244 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ARCHED_MARBLE, "mbArch");
/* 245 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_MARBLE, "mbtArch");
/* 246 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_MARBLE, "mblArch");
/* 247 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_MARBLE, "mbrArch");
/* 248 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_MARBLE, "mbDoor");
/* 249 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_MARBLE, "mbPort");
/* 250 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_MARBLE, "mbdDoor");
/* 251 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_MARBLE, "mbBars");
/* 252 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_MARBLE, "mbOriel");
/*     */     
/* 254 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_SLATE, "dsWall");
/* 255 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_SLATE, "dsWindow");
/* 256 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_NARROW_WINDOW_SLATE, "dsnWindow");
/* 257 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ARCHED_SLATE, "dsArch");
/* 258 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_SLATE, "dstArch");
/* 259 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_SLATE, "dslArch");
/* 260 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_SLATE, "dsrArch");
/* 261 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_SLATE, "dsDoor");
/* 262 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_SLATE, "dsPort");
/* 263 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_SLATE, "dsdDoor");
/* 264 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_SLATE, "dsBars");
/* 265 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_SLATE, "dsOriel");
/*     */     
/* 267 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_SANDSTONE, "sbWall");
/* 268 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_SANDSTONE, "sbWindow");
/* 269 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_NARROW_WINDOW_SANDSTONE, "sbnWindow");
/* 270 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ARCHED_SANDSTONE, "sbArch");
/* 271 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_SANDSTONE, "sbtArch");
/* 272 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_SANDSTONE, "sblArch");
/* 273 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_SANDSTONE, "sbrArch");
/* 274 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_SANDSTONE, "sbDoor");
/* 275 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_SANDSTONE, "sbPort");
/* 276 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_SANDSTONE, "sbdDoor");
/* 277 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_SANDSTONE, "sbBars");
/* 278 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_SANDSTONE, "sbOriel");
/*     */     
/* 280 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_POTTERY, "pbWall");
/* 281 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_POTTERY, "pbWindow");
/* 282 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_NARROW_WINDOW_POTTERY, "pbnWindow");
/* 283 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ARCHED_POTTERY, "pbArch");
/* 284 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_POTTERY, "pbtArch");
/* 285 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_POTTERY, "pblArch");
/* 286 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_POTTERY, "pbrArch");
/* 287 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_POTTERY, "pbDoor");
/* 288 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_POTTERY, "pbPort");
/* 289 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_POTTERY, "pbdDoor");
/* 290 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_POTTERY, "pbBars");
/* 291 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_POTTERY, "pbOriel");
/*     */     
/* 293 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_ROUNDED_STONE, "rsWall");
/* 294 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_ROUNDED_STONE, "rsWindow");
/* 295 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_NARROW_WINDOW_ROUNDED_STONE, "rsnWindow");
/* 296 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ARCHED_ROUNDED_STONE, "rsArch");
/* 297 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_ROUNDED_STONE, "rstArch");
/* 298 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_ROUNDED_STONE, "rslArch");
/* 299 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_ROUNDED_STONE, "rsrArch");
/* 300 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_ROUNDED_STONE, "rsDoor");
/* 301 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_ROUNDED_STONE, "rsPort");
/* 302 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_ROUNDED_STONE, "rsdDoor");
/* 303 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_ROUNDED_STONE, "rsBars");
/* 304 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_ROUNDED_STONE, "rsOriel");
/*     */     
/* 306 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_SOLID_RENDERED, "rWall");
/* 307 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_WINDOW_RENDERED, "rWindow");
/* 308 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_NARROW_WINDOW_RENDERED, "rnWindow");
/* 309 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ARCHED_RENDERED, "rArch");
/* 310 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_T_ARCH_RENDERED, "rtArch");
/* 311 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_LEFT_ARCH_RENDERED, "rlArch");
/* 312 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_RIGHT_ARCH_RENDERED, "rrArch");
/* 313 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOOR_RENDERED, "rDoor");
/* 314 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_PORTCULLIS_RENDERED, "rPort");
/* 315 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_DOUBLE_DOOR_RENDERED, "rdDoor");
/* 316 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_BARRED_RENDERED, "rBars");
/* 317 */     this.wallTypesMap.put(StructureConstantsEnum.WALL_ORIEL_RENDERED, "rOriel");
/*     */     
/* 319 */     this.fenceTypesMap = new HashMap<>();
/* 320 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_STONEWALL, "lsFence");
/* 321 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_STONEWALL_HIGH, "tsFence");
/* 322 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_STONE, "stFence");
/* 323 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_PORTCULLIS, "tsPort");
/* 324 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_PALISADE, "pFence");
/* 325 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_WOODEN_PARAPET, "wPar");
/* 326 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_STONE_PARAPET, "sPar");
/* 327 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_STONE_IRON_PARAPET, "siPar");
/* 328 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_WOODEN_CRUDE, "cwFence");
/* 329 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_WOODEN_CRUDE_GATE, "cwFenceG");
/* 330 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_GARDESGARD_LOW, "gFence");
/* 331 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_GARDESGARD_GATE, "gFenceG");
/* 332 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_GARDESGARD_HIGH, "hgFence");
/* 333 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_WOODEN, "wFence");
/* 334 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_WOODEN_GATE, "wFenceG");
/* 335 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_IRON, "iFence");
/* 336 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_IRON_GATE, "iFenceG");
/* 337 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_IRON_HIGH, "hiFence");
/* 338 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_IRON_GATE_HIGH, "hiFenceG");
/* 339 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MEDIUM_CHAIN, "icFence");
/* 340 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_CURB, "curb");
/* 341 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_WOVEN, "wovFence");
/* 342 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROPE_LOW, "rFence");
/* 343 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROPE_HIGH, "hrFence");
/* 344 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_BLUE, "bFlowerbed");
/* 345 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_WHITE_DOTTED, "dFlowerbed");
/* 346 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_GREENISH_YELLOW, "gFlowerbed");
/* 347 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_ORANGE_RED, "oFlowerbed");
/* 348 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_PURPLE, "pFlowerbed");
/* 349 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_WHITE, "wFlowerbed");
/* 350 */     this.fenceTypesMap.put(StructureConstantsEnum.FLOWERBED_YELLOW, "yFlowerbed");
/*     */     
/* 352 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER1_LOW, "llHedge");
/* 353 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER2_LOW, "lHedge");
/* 354 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER2_MEDIUM, "mHedge");
/* 355 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER2_HIGH, "hHedge");
/* 356 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER3_LOW, "lHedge");
/* 357 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER3_MEDIUM, "mHedge");
/* 358 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER3_HIGH, "hHedge");
/* 359 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER4_LOW, "lHedge");
/* 360 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER4_MEDIUM, "mHedge");
/* 361 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER4_HIGH, "hHedge");
/* 362 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER5_LOW, "lHedge");
/* 363 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER5_MEDIUM, "mHedge");
/* 364 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER5_HIGH, "hHedge");
/* 365 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER6_LOW, "lHedge");
/* 366 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER6_MEDIUM, "mHedge");
/* 367 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER6_HIGH, "hHedge");
/* 368 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER7_LOW, "lmHedge");
/* 369 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER7_MEDIUM, "mmHedge");
/* 370 */     this.fenceTypesMap.put(StructureConstantsEnum.HEDGE_FLOWER7_HIGH, "hmHedge");
/*     */     
/* 372 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE, "mstFence");
/* 373 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_IRON, "miFence");
/* 374 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_IRON_GATE, "miFenceG");
/* 375 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_HIGH_IRON_FENCE, "mhiFence");
/* 376 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_HIGH_IRON_FENCE_GATE, "mhiFenceG");
/* 377 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_CHAIN_FENCE, "micFence");
/* 378 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_PORTCULLIS, "mbPort");
/* 379 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_STONE_PARAPET, "msPar");
/* 380 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_MARBLE_TALL_STONE_WALL, "mtsFence");
/*     */     
/* 382 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE, "sstFence");
/* 383 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_IRON, "seiFence");
/* 384 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_IRON_GATE, "seiFenceG");
/* 385 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_HIGH_IRON_FENCE, "sehiFence");
/* 386 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_HIGH_IRON_FENCE_GATE, "sehiFenceG");
/* 387 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_CHAIN_FENCE, "sicFence");
/* 388 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_PORTCULLIS, "dsPort");
/* 389 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_STONE_PARAPET, "ssPar");
/* 390 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SLATE_TALL_STONE_WALL, "stsFence");
/*     */     
/* 392 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE, "sastFence");
/* 393 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_IRON, "siFence");
/* 394 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_IRON_GATE, "siFenceG");
/* 395 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_HIGH_IRON_FENCE, "shiFence");
/* 396 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_HIGH_IRON_FENCE_GATE, "shiFenceG");
/* 397 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_CHAIN_FENCE, "saicFence");
/* 398 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_PORTCULLIS, "sbPort");
/* 399 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_STONE_PARAPET, "sasPar");
/* 400 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_SANDSTONE_TALL_STONE_WALL, "satsFence");
/*     */     
/* 402 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY, "pstFence");
/* 403 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_IRON, "pbiFence");
/* 404 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_IRON_GATE, "pbiFenceG");
/* 405 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_HIGH_IRON_FENCE, "pbhiFence");
/* 406 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_HIGH_IRON_FENCE_GATE, "pbhiFenceG");
/* 407 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_CHAIN_FENCE, "picFence");
/* 408 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_PORTCULLIS, "pbPort");
/* 409 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_STONE_PARAPET, "psPar");
/* 410 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_POTTERY_TALL_STONE_WALL, "ptsFence");
/*     */     
/* 412 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE, "rstFence");
/* 413 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_IRON, "rsiFence");
/* 414 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_IRON_GATE, "rsiFenceG");
/* 415 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_HIGH_IRON_FENCE, "rshiFence");
/* 416 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_HIGH_IRON_FENCE_GATE, "rshiFenceG");
/* 417 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_CHAIN_FENCE, "ricFence");
/* 418 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_PORTCULLIS, "rsPort");
/* 419 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_STONE_PARAPET, "rsPar");
/* 420 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_ROUNDED_STONE_TALL_STONE_WALL, "rtsFence");
/*     */     
/* 422 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED, "restFence");
/* 423 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_IRON, "reFence");
/* 424 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_IRON_GATE, "reFenceG");
/* 425 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_HIGH_IRON_FENCE, "rehiFence");
/* 426 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_HIGH_IRON_FENCE_GATE, "rehiFenceG");
/* 427 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_CHAIN_FENCE, "reicFence");
/* 428 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_PORTCULLIS, "rPort");
/* 429 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_STONE_PARAPET, "resPar");
/* 430 */     this.fenceTypesMap.put(StructureConstantsEnum.FENCE_RENDERED_TALL_STONE_WALL, "retsFence");
/*     */     
/* 432 */     this.floorMaterialsMap = new HashMap<>();
/* 433 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.STANDALONE, "st*");
/* 434 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.WOOD, "w*");
/* 435 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.STONE_BRICK, "sb*");
/* 436 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.CLAY_BRICK, "pb*");
/* 437 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.MARBLE_SLAB, "m*");
/* 438 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.SLATE_SLAB, "s*");
/* 439 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.STONE_SLAB, "s*3");
/* 440 */     this.floorMaterialsMap.put(StructureConstants.FloorMaterial.SANDSTONE_SLAB, "s*2");
/*     */     
/* 442 */     this.floorTypesMap = new HashMap<>();
/* 443 */     this.floorTypesMap.put(StructureConstants.FloorType.FLOOR, "Floor");
/* 444 */     this.floorTypesMap.put(StructureConstants.FloorType.OPENING, "Open");
/* 445 */     this.floorTypesMap.put(StructureConstants.FloorType.STAIRCASE, "Stair");
/* 446 */     this.floorTypesMap.put(StructureConstants.FloorType.LEFT_STAIRCASE, "lStair");
/* 447 */     this.floorTypesMap.put(StructureConstants.FloorType.RIGHT_STAIRCASE, "rStair");
/*     */     
/* 449 */     this.standaloneFloorsMap = new HashMap<>();
/* 450 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.STAIRCASE, "stStair");
/* 451 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.LEFT_STAIRCASE, "stlStair");
/* 452 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.RIGHT_STAIRCASE, "strStair");
/* 453 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.WIDE_STAIRCASE, "wsStair");
/* 454 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.WIDE_STAIRCASE_BOTH, "wsbStair");
/* 455 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.WIDE_STAIRCASE_LEFT, "wslStair");
/* 456 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.WIDE_STAIRCASE_RIGHT, "wsrStair");
/* 457 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.CLOCKWISE_STAIRCASE, "spStair");
/* 458 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.CLOCKWISE_STAIRCASE_WITH, "spbStair");
/* 459 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE, "spccStair");
/* 460 */     this.standaloneFloorsMap.put(StructureConstants.FloorType.ANTICLOCKWISE_STAIRCASE_WITH, "spbccStair");
/*     */     
/* 462 */     this.roofTypesMap = new HashMap<>();
/* 463 */     this.roofTypesMap.put(StructureConstants.FloorMaterial.WOOD, "wRoof");
/* 464 */     this.roofTypesMap.put(StructureConstants.FloorMaterial.SLATE_SLAB, "sRoof");
/* 465 */     this.roofTypesMap.put(StructureConstants.FloorMaterial.CLAY_BRICK, "pRoof");
/* 466 */     this.roofTypesMap.put(StructureConstants.FloorMaterial.THATCH, "tRoof");
/*     */   }
/*     */ 
/*     */   
/*     */   private final Random random;
/*     */   
/*     */   private NearTerrainDataBuffer nearTerrain;
/*     */   
/*     */   private StructureData[] structures;
/*     */   
/*     */   private int startX;
/*     */   
/*     */   private int startY;
/*     */   private int endX;
/*     */   private int endY;
/*     */   private int tokenX;
/*     */   private int tokenY;
/*     */   private int perimSize;
/*     */   
/*     */   public void export(OutputStream out, World world, String villageName, int startX, int startY, int endX, int endY, int tokenX, int tokenY, int perimSize) {
/*     */     try {
/* 487 */       tryExport(out, world, startX, startY, endX, endY, tokenX, tokenY, perimSize);
/* 488 */     } catch (Exception e) {
/* 489 */       WurmClientBase.processError(e, "Failed to save DeedPlanner plan");
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tryExport(OutputStream out, World world, int startX, int startY, int endX, int endY, int tokenX, int tokenY, int perimSize) throws ParserConfigurationException, TransformerException {
/* 494 */     this.startX = startX;
/* 495 */     this.startY = startY;
/* 496 */     this.endX = endX;
/* 497 */     this.endY = endY;
/* 498 */     this.tokenX = tokenX;
/* 499 */     this.tokenY = tokenY;
/* 500 */     this.perimSize = perimSize;
/*     */     
/* 502 */     this.nearTerrain = world.getNearTerrainBuffer();
/* 503 */     this.structures = DeedExportUtils.getStructures(world);
/*     */     
/* 505 */     DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
/* 506 */     DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
/* 507 */     Document doc = dBuilder.newDocument();
/*     */     
/* 509 */     createMap(doc);
/*     */     
/* 511 */     TransformerFactory transformerFactory = TransformerFactory.newInstance();
/* 512 */     Transformer transformer = transformerFactory.newTransformer();
/* 513 */     transformer.setOutputProperty("indent", "yes");
/* 514 */     transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
/* 515 */     DOMSource source = new DOMSource(doc);
/* 516 */     StreamResult result = new StreamResult(out);
/* 517 */     transformer.transform(source, result);
/*     */   }
/*     */   private void createMap(Document doc) {
/*     */     int heightMod;
/* 521 */     this.startX--;
/* 522 */     this.endX++;
/* 523 */     this.startY--;
/* 524 */     this.endY++;
/*     */     
/* 526 */     Element main = doc.createElement("map");
/* 527 */     main.setAttribute("width", Integer.toString(this.endX - this.startX + 1));
/* 528 */     main.setAttribute("height", Integer.toString(this.endY - this.startY + 1));
/* 529 */     doc.appendChild(main);
/*     */     
/* 531 */     int lowestHeight = getMinimumSlope();
/*     */     
/* 533 */     if (lowestHeight <= 0) {
/* 534 */       heightMod = 0;
/*     */     } else {
/*     */       
/* 537 */       heightMod = -lowestHeight + 5;
/*     */     } 
/*     */     
/* 540 */     for (int i = this.startX; i <= this.endX + 1; i++) {
/* 541 */       int deedX = i - this.startX;
/* 542 */       for (int i2 = this.startY - 1; i2 <= this.endY; i2++) {
/* 543 */         int deedY = this.endY - i2;
/* 544 */         createTile(doc, main, deedX, deedY, i, i2, heightMod);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void createTile(Document doc, Element root, int deedX, int deedY, int mapX, int mapY, int heightMod) {
/* 550 */     Element tile = doc.createElement("tile");
/* 551 */     tile.setAttribute("x", Integer.toString(deedX));
/* 552 */     tile.setAttribute("y", Integer.toString(deedY));
/* 553 */     tile.setAttribute("height", Float.toString(this.nearTerrain.getHeight(mapX, mapY + 1) * 10.0F + heightMod));
/*     */     
/* 555 */     createGround(doc, tile, mapX, mapY);
/*     */     
/* 557 */     Element level0 = doc.createElement("level");
/* 558 */     level0.setAttribute("value", "0");
/* 559 */     tile.appendChild(level0);
/*     */     
/* 561 */     createToken(doc, level0, mapX, mapY);
/* 562 */     createTree(doc, level0, mapX, mapY);
/* 563 */     createBush(doc, level0, mapX, mapY);
/* 564 */     createDeedBorder(doc, level0, mapX, mapY);
/*     */     
/* 566 */     for (int i = 0; i < 16; i++) {
/*     */       RoofData roofData;
/* 568 */       WallData horizontalWall = DeedExportUtils.getHorizontalWall(this.structures, mapX, mapY + 1, (byte)0, i);
/* 569 */       WallData verticalWall = DeedExportUtils.getVerticalWall(this.structures, mapX, mapY, (byte)0, i);
/* 570 */       FenceData horizontalFence = DeedExportUtils.getHorizontalFence(this.structures, mapX, mapY + 1, (byte)0, i);
/* 571 */       FenceData verticalFence = DeedExportUtils.getVerticalFence(this.structures, mapX, mapY, (byte)0, i);
/* 572 */       FloorData floorData = DeedExportUtils.getFloor(this.structures, mapX, mapY, (byte)0, i);
/* 573 */       if (floorData == null) {
/* 574 */         roofData = DeedExportUtils.getRoof(this.structures, mapX, mapY, (byte)0, i);
/*     */       }
/*     */       
/* 577 */       if (horizontalWall != null || verticalWall != null || horizontalFence != null || verticalFence != null || roofData != null) {
/*     */         Element level;
/*     */ 
/*     */ 
/*     */         
/* 582 */         if (i == 0) {
/* 583 */           level = level0;
/*     */         } else {
/*     */           
/* 586 */           level = doc.createElement("level");
/* 587 */           level.setAttribute("value", Integer.toString(i));
/* 588 */           tile.appendChild(level);
/*     */         } 
/*     */         
/* 591 */         createWall(doc, level, horizontalWall, horizontalFence, true);
/* 592 */         createWall(doc, level, verticalWall, verticalFence, false);
/* 593 */         createFloor(doc, level, (StructureData)roofData);
/* 594 */         createRoof(doc, level, (StructureData)roofData);
/*     */       } 
/*     */     } 
/* 597 */     root.appendChild(tile);
/*     */   }
/*     */   
/*     */   private void createToken(Document doc, Element root, int mapX, int mapY) {
/* 601 */     if (mapX != this.tokenX || mapY != this.tokenY) {
/*     */       return;
/*     */     }
/*     */     
/* 605 */     Element tokenElement = doc.createElement("object");
/* 606 */     tokenElement.setAttribute("position", this.objectPositions[1][1]);
/* 607 */     tokenElement.setAttribute("id", "token");
/* 608 */     tokenElement.setAttribute("rotation", Double.toString(0.0D));
/*     */     
/* 610 */     root.appendChild(tokenElement);
/*     */   }
/*     */   
/*     */   private void createGround(Document doc, Element root, int mapX, int mapY) {
/* 614 */     Tiles.Tile terrainData = this.nearTerrain.getTileType(mapX, mapY);
/* 615 */     String groundType = this.groundTypesMap.get(terrainData);
/* 616 */     if (groundType == null) {
/* 617 */       groundType = "gr";
/*     */     }
/* 619 */     Element ground = doc.createElement("ground");
/* 620 */     ground.setAttribute("id", groundType);
/* 621 */     root.appendChild(ground);
/*     */   }
/*     */   
/*     */   private void createTree(Document doc, Element root, int mapX, int mapY) {
/* 625 */     Tiles.Tile terrainData = this.nearTerrain.getTileType(mapX, mapY);
/* 626 */     byte data = this.nearTerrain.getData(mapX, mapY);
/* 627 */     if (!terrainData.isTree()) {
/*     */       return;
/*     */     }
/* 630 */     String age = FoliageAge.getFoliageAge(data).getAgeName();
/* 631 */     String id = this.treeTypesMap.get(terrainData.getTreeType(data));
/* 632 */     if (id == null) {
/*     */       return;
/*     */     }
/* 635 */     if (age.contains("young")) {
/* 636 */       id = id + "S";
/*     */     }
/* 638 */     else if (age.contains("very old") || age.contains("overraged")) {
/* 639 */       id = id + "B";
/*     */     } 
/*     */     
/* 642 */     Element treeElement = doc.createElement("object");
/* 643 */     if (TreeData.isCentre(terrainData.getTreeType(data).getTypeId())) {
/* 644 */       treeElement.setAttribute("position", this.objectPositions[1][1]);
/*     */     } else {
/*     */       
/* 647 */       treeElement.setAttribute("position", this.objectPositions[this.random.nextInt(3)][this.random.nextInt(3)]);
/*     */     } 
/*     */     
/* 650 */     treeElement.setAttribute("id", id);
/* 651 */     treeElement.setAttribute("rotation", Double.toString(this.random.nextDouble() * Math.PI * 2.0D));
/*     */     
/* 653 */     root.appendChild(treeElement);
/*     */   }
/*     */   
/*     */   private void createBush(Document doc, Element root, int mapX, int mapY) {
/* 657 */     Tiles.Tile terrainData = this.nearTerrain.getTileType(mapX, mapY);
/* 658 */     byte data = this.nearTerrain.getData(mapX, mapY);
/* 659 */     if (!terrainData.isBush()) {
/*     */       return;
/*     */     }
/* 662 */     String id = this.bushTypesMap.get(terrainData.getBushType(data));
/* 663 */     if (id == null) {
/*     */       return;
/*     */     }
/*     */     
/* 667 */     Element bushElement = doc.createElement("object");
/* 668 */     if (TreeData.isCentre(terrainData.getTreeType(data).getTypeId())) {
/* 669 */       bushElement.setAttribute("position", this.objectPositions[1][1]);
/*     */     } else {
/*     */       
/* 672 */       bushElement.setAttribute("position", this.objectPositions[this.random.nextInt(3)][this.random.nextInt(3)]);
/*     */     } 
/*     */     
/* 675 */     bushElement.setAttribute("id", id);
/* 676 */     bushElement.setAttribute("rotation", Double.toString(this.random.nextDouble() * Math.PI * 2.0D));
/*     */     
/* 678 */     root.appendChild(bushElement);
/*     */   }
/*     */   
/*     */   private void createDeedBorder(Document doc, Element root, int mapX, int mapY) {
/* 682 */     int distFromStartX = mapX - this.startX - 1;
/* 683 */     int distFromStartY = mapY - this.startY;
/* 684 */     int distFromEndX = this.endX - mapX;
/* 685 */     int distFromEndY = this.endY - mapY - 1;
/* 686 */     boolean xDeedBorder = (distFromStartX == this.perimSize || distFromEndX == this.perimSize);
/* 687 */     boolean yDeedBorder = (distFromStartY == this.perimSize || distFromEndY == this.perimSize);
/*     */     
/* 689 */     if (xDeedBorder && distFromStartY > this.perimSize && distFromEndY >= this.perimSize) {
/* 690 */       Element borderXElement = doc.createElement("vBorder");
/* 691 */       borderXElement.setAttribute("id", "bkdl");
/*     */       
/* 693 */       root.appendChild(borderXElement);
/*     */     } 
/* 695 */     if (yDeedBorder && distFromStartX >= this.perimSize && distFromEndX > this.perimSize) {
/* 696 */       Element borderYElement = doc.createElement("hBorder");
/* 697 */       borderYElement.setAttribute("id", "bkdl");
/*     */       
/* 699 */       root.appendChild(borderYElement);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void createWall(Document doc, Element root, WallData wall, FenceData fence, boolean horizontal) {
/* 704 */     if (wall != null) {
/*     */       Element wallElement;
/* 706 */       if (horizontal) {
/* 707 */         wallElement = doc.createElement("hWall");
/*     */       } else {
/*     */         
/* 710 */         wallElement = doc.createElement("vWall");
/*     */       } 
/*     */       
/* 713 */       String wallName = this.wallTypesMap.get(wall.getType());
/*     */       
/* 715 */       if (wallName == null && wall.isComplete()) {
/* 716 */         wallName = "wArch";
/*     */       }
/* 718 */       else if (wallName == null && !wall.isComplete()) {
/* 719 */         wallName = "wPlan";
/*     */       } 
/*     */       
/* 722 */       wallElement.setAttribute("id", wallName);
/* 723 */       if ((!wall.isReversed() && horizontal) || (wall.isReversed() && !horizontal)) {
/* 724 */         wallElement.setAttribute("reversed", "true");
/*     */       }
/*     */       
/* 727 */       root.appendChild(wallElement);
/*     */     } 
/*     */     
/* 730 */     if (fence != null) {
/*     */       Element fenceElement;
/* 732 */       if (horizontal) {
/* 733 */         fenceElement = doc.createElement("hWall");
/*     */       } else {
/*     */         
/* 736 */         fenceElement = doc.createElement("vWall");
/*     */       } 
/*     */       
/* 739 */       String fenceName = this.fenceTypesMap.get(fence.getType());
/* 740 */       if (fenceName == null) {
/* 741 */         fenceName = "wFence";
/*     */       }
/*     */       
/* 744 */       fenceElement.setAttribute("id", fenceName);
/*     */       
/* 746 */       root.appendChild(fenceElement);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void createFloor(Document doc, Element root, StructureData floor) {
/* 752 */     if (floor == null || !(floor instanceof FloorData)) {
/*     */       return;
/*     */     }
/*     */     
/* 756 */     FloorData floorData = (FloorData)floor;
/* 757 */     StructureConstants.FloorMaterial floorMaterial = floorData.getMaterial();
/* 758 */     StructureConstants.FloorType floorType = floorData.getType();
/*     */     
/* 760 */     String floorName = null;
/*     */     
/* 762 */     if (floorMaterial == StructureConstants.FloorMaterial.STANDALONE || (floorType.isStair() && floorType != StructureConstants.FloorType.STAIRCASE && floorMaterial == StructureConstants.FloorMaterial.WOOD)) {
/* 763 */       floorName = this.standaloneFloorsMap.get(floorType);
/*     */     } else {
/*     */       
/* 766 */       String materialString = this.floorMaterialsMap.get(floorMaterial);
/* 767 */       String typeString = this.floorTypesMap.get(floorType);
/* 768 */       if (materialString != null && typeString != null) {
/* 769 */         floorName = materialString.replace("*", typeString);
/*     */       } else {
/*     */         
/* 772 */         System.out.println("Missing mapping for floor: " + floorType + " " + floorMaterial);
/*     */       } 
/*     */     } 
/*     */     
/* 776 */     if (floorName == null) {
/* 777 */       floorName = "wFloor";
/*     */     }
/*     */     
/* 780 */     Element floorElement = doc.createElement("floor");
/* 781 */     floorElement.setAttribute("id", floorName);
/* 782 */     floorElement.setAttribute("orientation", getFloorOrientationString(((FloorData)floor).getDir()));
/* 783 */     root.appendChild(floorElement);
/*     */   }
/*     */   
/*     */   private void createRoof(Document doc, Element root, StructureData floor) {
/* 787 */     if (floor == null || !(floor instanceof RoofData)) {
/*     */       return;
/*     */     }
/*     */     
/* 791 */     String roofName = this.roofTypesMap.get(((RoofData)floor).getMaterial());
/* 792 */     if (roofName == null) {
/* 793 */       roofName = "wRoof";
/*     */     }
/*     */     
/* 796 */     Element roofElement = doc.createElement("roof");
/* 797 */     roofElement.setAttribute("id", roofName);
/* 798 */     root.appendChild(roofElement);
/*     */   }
/*     */   
/*     */   private String getFloorOrientationString(int dir) {
/* 802 */     if (dir == 1) {
/* 803 */       return "UP";
/*     */     }
/* 805 */     if (dir == 2) {
/* 806 */       return "LEFT";
/*     */     }
/* 808 */     if (dir == 3) {
/* 809 */       return "DOWN";
/*     */     }
/*     */     
/* 812 */     return "RIGHT";
/*     */   }
/*     */   
/*     */   private int getMinimumSlope() {
/* 816 */     float currentMinimum = Float.MAX_VALUE;
/*     */     
/* 818 */     for (int x = this.startX; x <= this.endX + 1; x++) {
/* 819 */       for (int y = this.startY; y <= this.endY + 1; y++) {
/* 820 */         float tileHeight = this.nearTerrain.getHeight(x, y);
/* 821 */         if (currentMinimum > tileHeight) {
/* 822 */           currentMinimum = tileHeight;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 827 */     return (int)(currentMinimum * 10.0F);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\plugins\deedexport\DeedPlannerExporter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */