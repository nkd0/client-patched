package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class glsl_surface_type extends fx_surface_common {
  public glsl_surface_type(glsl_surface_type paramglsl_surface_type) {
    super(paramglsl_surface_type);
  }
  
  public glsl_surface_type(Node paramNode) {
    super(paramNode);
  }
  
  public glsl_surface_type(Document paramDocument) {
    super(paramDocument);
  }
  
  public glsl_surface_type(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "generator"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "generator", node)) {
      internalAdjustPrefix(node, true);
      (new generatorType2(node)).adjustPrefix();
    } 
    super.adjustPrefix();
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "glsl_surface_type");
  }
  
  public static int getgeneratorMinCount() {
    return 0;
  }
  
  public static int getgeneratorMaxCount() {
    return 1;
  }
  
  public int getgeneratorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "generator");
  }
  
  public boolean hasgenerator() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "generator");
  }
  
  public generatorType2 newgenerator() {
    return new generatorType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "generator"));
  }
  
  public generatorType2 getgeneratorAt(int paramInt) throws Exception {
    return new generatorType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "generator", paramInt));
  }
  
  public Node getStartinggeneratorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "generator");
  }
  
  public Node getAdvancedgeneratorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "generator", paramNode);
  }
  
  public generatorType2 getgeneratorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new generatorType2(paramNode);
  }
  
  public generatorType2 getgenerator() throws Exception {
    return getgeneratorAt(0);
  }
  
  public void removegeneratorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "generator", paramInt);
  }
  
  public void removegenerator() {
    removegeneratorAt(0);
  }
  
  public Node addgenerator(generatorType2 paramgeneratorType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "generator", paramgeneratorType2);
  }
  
  public void insertgeneratorAt(generatorType2 paramgeneratorType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "generator", paramInt, paramgeneratorType2);
  }
  
  public void replacegeneratorAt(generatorType2 paramgeneratorType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "generator", paramInt, paramgeneratorType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\glsl_surface_type.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */