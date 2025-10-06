package com.wurmonline.client.renderer;

import com.wurmonline.client.renderer.backend.Queue;
import com.wurmonline.client.renderer.backend.RenderState;
import com.wurmonline.client.resources.textures.Texture;
import java.util.List;

public interface PickableUnit {
  void getHoverDescription(PickData paramPickData);
  
  String getHoverName();
  
  void renderPicked(Queue paramQueue, RenderState paramRenderState, Color paramColor);
  
  long getId();
  
  Color getOutlineColor();
  
  void pick(Queue paramQueue, boolean paramBoolean);
  
  boolean targetMatches(int paramInt);
  
  List<SubPickableUnit> getSubPickableUnitList();
  
  Texture getIconTexture();
  
  short getIconId();
  
  void preparePick();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\renderer\PickableUnit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */