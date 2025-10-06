package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class sceneType extends Node {
  public sceneType(sceneType paramsceneType) {
    super(paramsceneType);
  }
  
  public sceneType(Node paramNode) {
    super(paramNode);
  }
  
  public sceneType(Document paramDocument) {
    super(paramDocument);
  }
  
  public sceneType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "scene");
  }
  
  public static int getinstance_physics_sceneMinCount() {
    return 0;
  }
  
  public static int getinstance_physics_sceneMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_physics_sceneCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene");
  }
  
  public boolean hasinstance_physics_scene() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene");
  }
  
  public InstanceWithExtra newinstance_physics_scene() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene"));
  }
  
  public InstanceWithExtra getinstance_physics_sceneAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", paramInt));
  }
  
  public Node getStartinginstance_physics_sceneCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene");
  }
  
  public Node getAdvancedinstance_physics_sceneCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", paramNode);
  }
  
  public InstanceWithExtra getinstance_physics_sceneValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_physics_scene() throws Exception {
    return getinstance_physics_sceneAt(0);
  }
  
  public void removeinstance_physics_sceneAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", paramInt);
  }
  
  public void removeinstance_physics_scene() {
    while (hasinstance_physics_scene())
      removeinstance_physics_sceneAt(0); 
  }
  
  public Node addinstance_physics_scene(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", paramInstanceWithExtra);
  }
  
  public void insertinstance_physics_sceneAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_physics_sceneAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_scene", paramInt, paramInstanceWithExtra);
  }
  
  public static int getinstance_visual_sceneMinCount() {
    return 0;
  }
  
  public static int getinstance_visual_sceneMaxCount() {
    return 1;
  }
  
  public int getinstance_visual_sceneCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene");
  }
  
  public boolean hasinstance_visual_scene() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene");
  }
  
  public InstanceWithExtra newinstance_visual_scene() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene"));
  }
  
  public InstanceWithExtra getinstance_visual_sceneAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", paramInt));
  }
  
  public Node getStartinginstance_visual_sceneCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene");
  }
  
  public Node getAdvancedinstance_visual_sceneCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", paramNode);
  }
  
  public InstanceWithExtra getinstance_visual_sceneValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_visual_scene() throws Exception {
    return getinstance_visual_sceneAt(0);
  }
  
  public void removeinstance_visual_sceneAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", paramInt);
  }
  
  public void removeinstance_visual_scene() {
    removeinstance_visual_sceneAt(0);
  }
  
  public Node addinstance_visual_scene(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", paramInstanceWithExtra);
  }
  
  public void insertinstance_visual_sceneAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_visual_sceneAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_visual_scene", paramInt, paramInstanceWithExtra);
  }
  
  public static int getextraMinCount() {
    return 0;
  }
  
  public static int getextraMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getextraCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public boolean hasextra() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public extraType newextra() {
    return new extraType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "extra"));
  }
  
  public extraType getextraAt(int paramInt) throws Exception {
    return new extraType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt));
  }
  
  public Node getStartingextraCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra");
  }
  
  public Node getAdvancedextraCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramNode);
  }
  
  public extraType getextraValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new extraType(paramNode);
  }
  
  public extraType getextra() throws Exception {
    return getextraAt(0);
  }
  
  public void removeextraAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt);
  }
  
  public void removeextra() {
    while (hasextra())
      removeextraAt(0); 
  }
  
  public Node addextra(extraType paramextraType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "extra", paramextraType);
  }
  
  public void insertextraAt(extraType paramextraType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt, paramextraType);
  }
  
  public void replaceextraAt(extraType paramextraType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "extra", paramInt, paramextraType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\sceneType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */