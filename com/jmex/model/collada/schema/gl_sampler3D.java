package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gl_sampler3D extends fx_sampler3D_common {
  public gl_sampler3D(gl_sampler3D paramgl_sampler3D) {
    super(paramgl_sampler3D);
  }
  
  public gl_sampler3D(Node paramNode) {
    super(paramNode);
  }
  
  public gl_sampler3D(Document paramDocument) {
    super(paramDocument);
  }
  
  public gl_sampler3D(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    super.adjustPrefix();
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gl_sampler3D");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_sampler3D.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */