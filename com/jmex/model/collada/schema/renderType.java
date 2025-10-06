package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class renderType extends Node {
  public renderType(renderType paramrenderType) {
    super(paramrenderType);
  }
  
  public renderType(Node paramNode) {
    super(paramNode);
  }
  
  public renderType(Document paramDocument) {
    super(paramDocument);
  }
  
  public renderType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "camera_node"); node != null; node = getDomNextChild(0, null, "camera_node", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "layer"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect", node)) {
      internalAdjustPrefix(node, true);
      (new instance_effectType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "render");
  }
  
  public static int getcamera_nodeMinCount() {
    return 1;
  }
  
  public static int getcamera_nodeMaxCount() {
    return 1;
  }
  
  public int getcamera_nodeCount() {
    return getDomChildCount(0, null, "camera_node");
  }
  
  public boolean hascamera_node() {
    return hasDomChild(0, null, "camera_node");
  }
  
  public SchemaString newcamera_node() {
    return new SchemaString();
  }
  
  public SchemaString getcamera_nodeAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "camera_node", paramInt)));
  }
  
  public Node getStartingcamera_nodeCursor() throws Exception {
    return getDomFirstChild(0, null, "camera_node");
  }
  
  public Node getAdvancedcamera_nodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "camera_node", paramNode);
  }
  
  public SchemaString getcamera_nodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getcamera_node() throws Exception {
    return getcamera_nodeAt(0);
  }
  
  public void removecamera_nodeAt(int paramInt) {
    removeDomChildAt(0, null, "camera_node", paramInt);
  }
  
  public void removecamera_node() {
    removecamera_nodeAt(0);
  }
  
  public Node addcamera_node(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "camera_node", paramSchemaString.toString());
  }
  
  public Node addcamera_node(String paramString) throws Exception {
    return addcamera_node(new SchemaString(paramString));
  }
  
  public void insertcamera_nodeAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "camera_node", paramInt, paramSchemaString.toString());
  }
  
  public void insertcamera_nodeAt(String paramString, int paramInt) throws Exception {
    insertcamera_nodeAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacecamera_nodeAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "camera_node", paramInt, paramSchemaString.toString());
  }
  
  public void replacecamera_nodeAt(String paramString, int paramInt) throws Exception {
    replacecamera_nodeAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getlayerMinCount() {
    return 0;
  }
  
  public static int getlayerMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getlayerCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "layer");
  }
  
  public boolean haslayer() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "layer");
  }
  
  public SchemaNCName newlayer() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getlayerAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", paramInt)));
  }
  
  public Node getStartinglayerCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "layer");
  }
  
  public Node getAdvancedlayerCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", paramNode);
  }
  
  public SchemaNCName getlayerValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getlayer() throws Exception {
    return getlayerAt(0);
  }
  
  public void removelayerAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", paramInt);
  }
  
  public void removelayer() {
    while (haslayer())
      removelayerAt(0); 
  }
  
  public Node addlayer(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", paramSchemaNCName.toString());
  }
  
  public Node addlayer(String paramString) throws Exception {
    return addlayer(new SchemaNCName(paramString));
  }
  
  public void insertlayerAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertlayerAt(String paramString, int paramInt) throws Exception {
    insertlayerAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacelayerAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "layer", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacelayerAt(String paramString, int paramInt) throws Exception {
    replacelayerAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getinstance_effectMinCount() {
    return 0;
  }
  
  public static int getinstance_effectMaxCount() {
    return 1;
  }
  
  public int getinstance_effectCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect");
  }
  
  public boolean hasinstance_effect() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect");
  }
  
  public instance_effectType newinstance_effect() {
    return new instance_effectType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_effect"));
  }
  
  public instance_effectType getinstance_effectAt(int paramInt) throws Exception {
    return new instance_effectType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect", paramInt));
  }
  
  public Node getStartinginstance_effectCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect");
  }
  
  public Node getAdvancedinstance_effectCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect", paramNode);
  }
  
  public instance_effectType getinstance_effectValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_effectType(paramNode);
  }
  
  public instance_effectType getinstance_effect() throws Exception {
    return getinstance_effectAt(0);
  }
  
  public void removeinstance_effectAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_effect", paramInt);
  }
  
  public void removeinstance_effect() {
    removeinstance_effectAt(0);
  }
  
  public Node addinstance_effect(instance_effectType paraminstance_effectType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_effect", paraminstance_effectType);
  }
  
  public void insertinstance_effectAt(instance_effectType paraminstance_effectType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_effect", paramInt, paraminstance_effectType);
  }
  
  public void replaceinstance_effectAt(instance_effectType paraminstance_effectType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_effect", paramInt, paraminstance_effectType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\renderType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */