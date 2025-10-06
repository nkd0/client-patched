package com.wurmonline.client.startup.packs;

import java.util.List;

public interface MultiPackListener {
  void updateProgress(String paramString);
  
  void updateFailed(String paramString);
  
  void updateComplete(String paramString, List<MultiPack> paramList);
  
  void setPackList(List<MultiPack> paramList);
  
  void setPackStatus(MultiPack paramMultiPack, String paramString1, String paramString2);
  
  void setPackProgress(MultiPack paramMultiPack, String paramString, long paramLong1, long paramLong2);
  
  void setPackTransfer(MultiPack paramMultiPack, long paramLong1, long paramLong2);
  
  void setPackFailed(MultiPack paramMultiPack, String paramString);
  
  void setPackComplete(MultiPack paramMultiPack, String paramString);
  
  void setPackChangelog(String paramString);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\startup\packs\MultiPackListener.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */