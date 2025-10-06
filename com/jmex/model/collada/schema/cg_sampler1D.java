package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class cg_sampler1D extends fx_sampler1D_common {
  public cg_sampler1D(cg_sampler1D paramcg_sampler1D) {
    super(paramcg_sampler1D);
  }
  
  public cg_sampler1D(Node paramNode) {
    super(paramNode);
  }
  
  public cg_sampler1D(Document paramDocument) {
    super(paramDocument);
  }
  
  public cg_sampler1D(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    super.adjustPrefix();
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "cg_sampler1D");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\cg_sampler1D.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */