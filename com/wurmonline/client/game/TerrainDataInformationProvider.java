package com.wurmonline.client.game;

import com.wurmonline.mesh.Tiles;

public interface TerrainDataInformationProvider {
  TerrainDataInformation getTerrainInformation(int paramInt1, int paramInt2, int paramInt3);
  
  Tiles.Tile getTileType(int paramInt1, int paramInt2);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\game\TerrainDataInformationProvider.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */