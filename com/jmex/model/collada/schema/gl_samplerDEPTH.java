package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class gl_samplerDEPTH extends fx_samplerDEPTH_common {
  public gl_samplerDEPTH(gl_samplerDEPTH paramgl_samplerDEPTH) {
    super(paramgl_samplerDEPTH);
  }
  
  public gl_samplerDEPTH(Node paramNode) {
    super(paramNode);
  }
  
  public gl_samplerDEPTH(Document paramDocument) {
    super(paramDocument);
  }
  
  public gl_samplerDEPTH(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    super.adjustPrefix();
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "gl_samplerDEPTH");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\gl_samplerDEPTH.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */