package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class common_transparent_type extends common_color_or_texture_type {
  public common_transparent_type(common_transparent_type paramcommon_transparent_type) {
    super(paramcommon_transparent_type);
  }
  
  public common_transparent_type(Node paramNode) {
    super(paramNode);
  }
  
  public common_transparent_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public common_transparent_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(0, null, "opaque"); node != null; node = getDomNextChild(0, null, "opaque", node))
      internalAdjustPrefix(node, false); 
    super.adjustPrefix();
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "common_transparent_type");
  }
  
  public static int getopaqueMinCount() {
    return 0;
  }
  
  public static int getopaqueMaxCount() {
    return 1;
  }
  
  public int getopaqueCount() {
    return getDomChildCount(0, null, "opaque");
  }
  
  public boolean hasopaque() {
    return hasDomChild(0, null, "opaque");
  }
  
  public fx_opaque_enum newopaque() {
    return new fx_opaque_enum();
  }
  
  public fx_opaque_enum getopaqueAt(int paramInt) throws Exception {
    return new fx_opaque_enum(getDomNodeValue(getDomChildAt(0, null, "opaque", paramInt)));
  }
  
  public Node getStartingopaqueCursor() throws Exception {
    return getDomFirstChild(0, null, "opaque");
  }
  
  public Node getAdvancedopaqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "opaque", paramNode);
  }
  
  public fx_opaque_enum getopaqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_opaque_enum(getDomNodeValue(paramNode));
  }
  
  public fx_opaque_enum getopaque() throws Exception {
    return getopaqueAt(0);
  }
  
  public void removeopaqueAt(int paramInt) {
    removeDomChildAt(0, null, "opaque", paramInt);
  }
  
  public void removeopaque() {
    removeopaqueAt(0);
  }
  
  public Node addopaque(fx_opaque_enum paramfx_opaque_enum) {
    return paramfx_opaque_enum.isNull() ? null : appendDomChild(0, null, "opaque", paramfx_opaque_enum.toString());
  }
  
  public Node addopaque(String paramString) throws Exception {
    return addopaque(new fx_opaque_enum(paramString));
  }
  
  public void insertopaqueAt(fx_opaque_enum paramfx_opaque_enum, int paramInt) {
    insertDomChildAt(0, null, "opaque", paramInt, paramfx_opaque_enum.toString());
  }
  
  public void insertopaqueAt(String paramString, int paramInt) throws Exception {
    insertopaqueAt(new fx_opaque_enum(paramString), paramInt);
  }
  
  public void replaceopaqueAt(fx_opaque_enum paramfx_opaque_enum, int paramInt) {
    replaceDomChildAt(0, null, "opaque", paramInt, paramfx_opaque_enum.toString());
  }
  
  public void replaceopaqueAt(String paramString, int paramInt) throws Exception {
    replaceopaqueAt(new fx_opaque_enum(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\common_transparent_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */