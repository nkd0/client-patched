package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class COLLADAType extends Node {
  public COLLADAType(COLLADAType paramCOLLADAType) {
    super(paramCOLLADAType);
  }
  
  public COLLADAType(Node paramNode) {
    super(paramNode);
  }
  
  public COLLADAType(Document paramDocument) {
    super(paramDocument);
  }
  
  public COLLADAType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "version"); node != null; node = getDomNextChild(0, null, "version", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, "http://www.w3.org/XML/1998/namespace", "base"); node != null; node = getDomNextChild(0, "http://www.w3.org/XML/1998/namespace", "base", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations", node)) {
      internalAdjustPrefix(node, true);
      (new library_animationsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", node)) {
      internalAdjustPrefix(node, true);
      (new library_animation_clipsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras", node)) {
      internalAdjustPrefix(node, true);
      (new library_camerasType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers", node)) {
      internalAdjustPrefix(node, true);
      (new library_controllersType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries", node)) {
      internalAdjustPrefix(node, true);
      (new library_geometriesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects", node)) {
      internalAdjustPrefix(node, true);
      (new library_effectsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", node)) {
      internalAdjustPrefix(node, true);
      (new library_force_fieldsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images", node)) {
      internalAdjustPrefix(node, true);
      (new library_imagesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights", node)) {
      internalAdjustPrefix(node, true);
      (new library_lightsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials", node)) {
      internalAdjustPrefix(node, true);
      (new library_materialsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes", node)) {
      internalAdjustPrefix(node, true);
      (new library_nodesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", node)) {
      internalAdjustPrefix(node, true);
      (new library_physics_materialsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", node)) {
      internalAdjustPrefix(node, true);
      (new library_physics_modelsType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", node)) {
      internalAdjustPrefix(node, true);
      (new library_physics_scenesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", node)) {
      internalAdjustPrefix(node, true);
      (new library_visual_scenesType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scene"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scene", node)) {
      internalAdjustPrefix(node, true);
      (new sceneType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "COLLADA");
  }
  
  public static int getversionMinCount() {
    return 1;
  }
  
  public static int getversionMaxCount() {
    return 1;
  }
  
  public int getversionCount() {
    return getDomChildCount(0, null, "version");
  }
  
  public boolean hasversion() {
    return hasDomChild(0, null, "version");
  }
  
  public VersionType newversion() {
    return new VersionType();
  }
  
  public VersionType getversionAt(int paramInt) throws Exception {
    return new VersionType(getDomNodeValue(getDomChildAt(0, null, "version", paramInt)));
  }
  
  public Node getStartingversionCursor() throws Exception {
    return getDomFirstChild(0, null, "version");
  }
  
  public Node getAdvancedversionCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "version", paramNode);
  }
  
  public VersionType getversionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new VersionType(getDomNodeValue(paramNode));
  }
  
  public VersionType getversion() throws Exception {
    return getversionAt(0);
  }
  
  public void removeversionAt(int paramInt) {
    removeDomChildAt(0, null, "version", paramInt);
  }
  
  public void removeversion() {
    removeversionAt(0);
  }
  
  public Node addversion(VersionType paramVersionType) {
    return paramVersionType.isNull() ? null : appendDomChild(0, null, "version", paramVersionType.toString());
  }
  
  public Node addversion(String paramString) throws Exception {
    return addversion(new VersionType(paramString));
  }
  
  public void insertversionAt(VersionType paramVersionType, int paramInt) {
    insertDomChildAt(0, null, "version", paramInt, paramVersionType.toString());
  }
  
  public void insertversionAt(String paramString, int paramInt) throws Exception {
    insertversionAt(new VersionType(paramString), paramInt);
  }
  
  public void replaceversionAt(VersionType paramVersionType, int paramInt) {
    replaceDomChildAt(0, null, "version", paramInt, paramVersionType.toString());
  }
  
  public void replaceversionAt(String paramString, int paramInt) throws Exception {
    replaceversionAt(new VersionType(paramString), paramInt);
  }
  
  public static int getbaseMinCount() {
    return 0;
  }
  
  public static int getbaseMaxCount() {
    return 1;
  }
  
  public int getbaseCount() {
    return getDomChildCount(0, "http://www.w3.org/XML/1998/namespace", "base");
  }
  
  public boolean hasbase() {
    return hasDomChild(0, "http://www.w3.org/XML/1998/namespace", "base");
  }
  
  public SchemaString newbase() {
    return new SchemaString();
  }
  
  public SchemaString getbaseAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, "http://www.w3.org/XML/1998/namespace", "base", paramInt)));
  }
  
  public Node getStartingbaseCursor() throws Exception {
    return getDomFirstChild(0, "http://www.w3.org/XML/1998/namespace", "base");
  }
  
  public Node getAdvancedbaseCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, "http://www.w3.org/XML/1998/namespace", "base", paramNode);
  }
  
  public SchemaString getbaseValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getbase() throws Exception {
    return getbaseAt(0);
  }
  
  public void removebaseAt(int paramInt) {
    removeDomChildAt(0, "http://www.w3.org/XML/1998/namespace", "base", paramInt);
  }
  
  public void removebase() {
    removebaseAt(0);
  }
  
  public Node addbase(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, "http://www.w3.org/XML/1998/namespace", "base", paramSchemaString.toString());
  }
  
  public Node addbase(String paramString) throws Exception {
    return addbase(new SchemaString(paramString));
  }
  
  public void insertbaseAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, "http://www.w3.org/XML/1998/namespace", "base", paramInt, paramSchemaString.toString());
  }
  
  public void insertbaseAt(String paramString, int paramInt) throws Exception {
    insertbaseAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacebaseAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, "http://www.w3.org/XML/1998/namespace", "base", paramInt, paramSchemaString.toString());
  }
  
  public void replacebaseAt(String paramString, int paramInt) throws Exception {
    replacebaseAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getassetMinCount() {
    return 1;
  }
  
  public static int getassetMaxCount() {
    return 1;
  }
  
  public int getassetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public boolean hasasset() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public assetType newasset() {
    return new assetType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "asset"));
  }
  
  public assetType getassetAt(int paramInt) throws Exception {
    return new assetType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt));
  }
  
  public Node getStartingassetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public Node getAdvancedassetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramNode);
  }
  
  public assetType getassetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new assetType(paramNode);
  }
  
  public assetType getasset() throws Exception {
    return getassetAt(0);
  }
  
  public void removeassetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt);
  }
  
  public void removeasset() {
    removeassetAt(0);
  }
  
  public Node addasset(assetType paramassetType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "asset", paramassetType);
  }
  
  public void insertassetAt(assetType paramassetType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public void replaceassetAt(assetType paramassetType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public static int getlibrary_animationsMinCount() {
    return 1;
  }
  
  public static int getlibrary_animationsMaxCount() {
    return 1;
  }
  
  public int getlibrary_animationsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations");
  }
  
  public boolean haslibrary_animations() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations");
  }
  
  public library_animationsType newlibrary_animations() {
    return new library_animationsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_animations"));
  }
  
  public library_animationsType getlibrary_animationsAt(int paramInt) throws Exception {
    return new library_animationsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations", paramInt));
  }
  
  public Node getStartinglibrary_animationsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations");
  }
  
  public Node getAdvancedlibrary_animationsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations", paramNode);
  }
  
  public library_animationsType getlibrary_animationsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_animationsType(paramNode);
  }
  
  public library_animationsType getlibrary_animations() throws Exception {
    return getlibrary_animationsAt(0);
  }
  
  public void removelibrary_animationsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animations", paramInt);
  }
  
  public void removelibrary_animations() {
    removelibrary_animationsAt(0);
  }
  
  public Node addlibrary_animations(library_animationsType paramlibrary_animationsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_animations", paramlibrary_animationsType);
  }
  
  public void insertlibrary_animationsAt(library_animationsType paramlibrary_animationsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_animations", paramInt, paramlibrary_animationsType);
  }
  
  public void replacelibrary_animationsAt(library_animationsType paramlibrary_animationsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_animations", paramInt, paramlibrary_animationsType);
  }
  
  public static int getlibrary_animation_clipsMinCount() {
    return 1;
  }
  
  public static int getlibrary_animation_clipsMaxCount() {
    return 1;
  }
  
  public int getlibrary_animation_clipsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips");
  }
  
  public boolean haslibrary_animation_clips() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips");
  }
  
  public library_animation_clipsType newlibrary_animation_clips() {
    return new library_animation_clipsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips"));
  }
  
  public library_animation_clipsType getlibrary_animation_clipsAt(int paramInt) throws Exception {
    return new library_animation_clipsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", paramInt));
  }
  
  public Node getStartinglibrary_animation_clipsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips");
  }
  
  public Node getAdvancedlibrary_animation_clipsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", paramNode);
  }
  
  public library_animation_clipsType getlibrary_animation_clipsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_animation_clipsType(paramNode);
  }
  
  public library_animation_clipsType getlibrary_animation_clips() throws Exception {
    return getlibrary_animation_clipsAt(0);
  }
  
  public void removelibrary_animation_clipsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", paramInt);
  }
  
  public void removelibrary_animation_clips() {
    removelibrary_animation_clipsAt(0);
  }
  
  public Node addlibrary_animation_clips(library_animation_clipsType paramlibrary_animation_clipsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", paramlibrary_animation_clipsType);
  }
  
  public void insertlibrary_animation_clipsAt(library_animation_clipsType paramlibrary_animation_clipsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", paramInt, paramlibrary_animation_clipsType);
  }
  
  public void replacelibrary_animation_clipsAt(library_animation_clipsType paramlibrary_animation_clipsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_animation_clips", paramInt, paramlibrary_animation_clipsType);
  }
  
  public static int getlibrary_camerasMinCount() {
    return 1;
  }
  
  public static int getlibrary_camerasMaxCount() {
    return 1;
  }
  
  public int getlibrary_camerasCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras");
  }
  
  public boolean haslibrary_cameras() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras");
  }
  
  public library_camerasType newlibrary_cameras() {
    return new library_camerasType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_cameras"));
  }
  
  public library_camerasType getlibrary_camerasAt(int paramInt) throws Exception {
    return new library_camerasType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras", paramInt));
  }
  
  public Node getStartinglibrary_camerasCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras");
  }
  
  public Node getAdvancedlibrary_camerasCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras", paramNode);
  }
  
  public library_camerasType getlibrary_camerasValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_camerasType(paramNode);
  }
  
  public library_camerasType getlibrary_cameras() throws Exception {
    return getlibrary_camerasAt(0);
  }
  
  public void removelibrary_camerasAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_cameras", paramInt);
  }
  
  public void removelibrary_cameras() {
    removelibrary_camerasAt(0);
  }
  
  public Node addlibrary_cameras(library_camerasType paramlibrary_camerasType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_cameras", paramlibrary_camerasType);
  }
  
  public void insertlibrary_camerasAt(library_camerasType paramlibrary_camerasType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_cameras", paramInt, paramlibrary_camerasType);
  }
  
  public void replacelibrary_camerasAt(library_camerasType paramlibrary_camerasType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_cameras", paramInt, paramlibrary_camerasType);
  }
  
  public static int getlibrary_controllersMinCount() {
    return 1;
  }
  
  public static int getlibrary_controllersMaxCount() {
    return 1;
  }
  
  public int getlibrary_controllersCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers");
  }
  
  public boolean haslibrary_controllers() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers");
  }
  
  public library_controllersType newlibrary_controllers() {
    return new library_controllersType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_controllers"));
  }
  
  public library_controllersType getlibrary_controllersAt(int paramInt) throws Exception {
    return new library_controllersType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers", paramInt));
  }
  
  public Node getStartinglibrary_controllersCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers");
  }
  
  public Node getAdvancedlibrary_controllersCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers", paramNode);
  }
  
  public library_controllersType getlibrary_controllersValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_controllersType(paramNode);
  }
  
  public library_controllersType getlibrary_controllers() throws Exception {
    return getlibrary_controllersAt(0);
  }
  
  public void removelibrary_controllersAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_controllers", paramInt);
  }
  
  public void removelibrary_controllers() {
    removelibrary_controllersAt(0);
  }
  
  public Node addlibrary_controllers(library_controllersType paramlibrary_controllersType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_controllers", paramlibrary_controllersType);
  }
  
  public void insertlibrary_controllersAt(library_controllersType paramlibrary_controllersType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_controllers", paramInt, paramlibrary_controllersType);
  }
  
  public void replacelibrary_controllersAt(library_controllersType paramlibrary_controllersType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_controllers", paramInt, paramlibrary_controllersType);
  }
  
  public static int getlibrary_geometriesMinCount() {
    return 1;
  }
  
  public static int getlibrary_geometriesMaxCount() {
    return 1;
  }
  
  public int getlibrary_geometriesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries");
  }
  
  public boolean haslibrary_geometries() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries");
  }
  
  public library_geometriesType newlibrary_geometries() {
    return new library_geometriesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_geometries"));
  }
  
  public library_geometriesType getlibrary_geometriesAt(int paramInt) throws Exception {
    return new library_geometriesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries", paramInt));
  }
  
  public Node getStartinglibrary_geometriesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries");
  }
  
  public Node getAdvancedlibrary_geometriesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries", paramNode);
  }
  
  public library_geometriesType getlibrary_geometriesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_geometriesType(paramNode);
  }
  
  public library_geometriesType getlibrary_geometries() throws Exception {
    return getlibrary_geometriesAt(0);
  }
  
  public void removelibrary_geometriesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_geometries", paramInt);
  }
  
  public void removelibrary_geometries() {
    removelibrary_geometriesAt(0);
  }
  
  public Node addlibrary_geometries(library_geometriesType paramlibrary_geometriesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_geometries", paramlibrary_geometriesType);
  }
  
  public void insertlibrary_geometriesAt(library_geometriesType paramlibrary_geometriesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_geometries", paramInt, paramlibrary_geometriesType);
  }
  
  public void replacelibrary_geometriesAt(library_geometriesType paramlibrary_geometriesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_geometries", paramInt, paramlibrary_geometriesType);
  }
  
  public static int getlibrary_effectsMinCount() {
    return 1;
  }
  
  public static int getlibrary_effectsMaxCount() {
    return 1;
  }
  
  public int getlibrary_effectsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects");
  }
  
  public boolean haslibrary_effects() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects");
  }
  
  public library_effectsType newlibrary_effects() {
    return new library_effectsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_effects"));
  }
  
  public library_effectsType getlibrary_effectsAt(int paramInt) throws Exception {
    return new library_effectsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects", paramInt));
  }
  
  public Node getStartinglibrary_effectsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects");
  }
  
  public Node getAdvancedlibrary_effectsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects", paramNode);
  }
  
  public library_effectsType getlibrary_effectsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_effectsType(paramNode);
  }
  
  public library_effectsType getlibrary_effects() throws Exception {
    return getlibrary_effectsAt(0);
  }
  
  public void removelibrary_effectsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_effects", paramInt);
  }
  
  public void removelibrary_effects() {
    removelibrary_effectsAt(0);
  }
  
  public Node addlibrary_effects(library_effectsType paramlibrary_effectsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_effects", paramlibrary_effectsType);
  }
  
  public void insertlibrary_effectsAt(library_effectsType paramlibrary_effectsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_effects", paramInt, paramlibrary_effectsType);
  }
  
  public void replacelibrary_effectsAt(library_effectsType paramlibrary_effectsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_effects", paramInt, paramlibrary_effectsType);
  }
  
  public static int getlibrary_force_fieldsMinCount() {
    return 1;
  }
  
  public static int getlibrary_force_fieldsMaxCount() {
    return 1;
  }
  
  public int getlibrary_force_fieldsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields");
  }
  
  public boolean haslibrary_force_fields() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields");
  }
  
  public library_force_fieldsType newlibrary_force_fields() {
    return new library_force_fieldsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_force_fields"));
  }
  
  public library_force_fieldsType getlibrary_force_fieldsAt(int paramInt) throws Exception {
    return new library_force_fieldsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", paramInt));
  }
  
  public Node getStartinglibrary_force_fieldsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields");
  }
  
  public Node getAdvancedlibrary_force_fieldsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", paramNode);
  }
  
  public library_force_fieldsType getlibrary_force_fieldsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_force_fieldsType(paramNode);
  }
  
  public library_force_fieldsType getlibrary_force_fields() throws Exception {
    return getlibrary_force_fieldsAt(0);
  }
  
  public void removelibrary_force_fieldsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", paramInt);
  }
  
  public void removelibrary_force_fields() {
    removelibrary_force_fieldsAt(0);
  }
  
  public Node addlibrary_force_fields(library_force_fieldsType paramlibrary_force_fieldsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", paramlibrary_force_fieldsType);
  }
  
  public void insertlibrary_force_fieldsAt(library_force_fieldsType paramlibrary_force_fieldsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", paramInt, paramlibrary_force_fieldsType);
  }
  
  public void replacelibrary_force_fieldsAt(library_force_fieldsType paramlibrary_force_fieldsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_force_fields", paramInt, paramlibrary_force_fieldsType);
  }
  
  public static int getlibrary_imagesMinCount() {
    return 1;
  }
  
  public static int getlibrary_imagesMaxCount() {
    return 1;
  }
  
  public int getlibrary_imagesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images");
  }
  
  public boolean haslibrary_images() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images");
  }
  
  public library_imagesType newlibrary_images() {
    return new library_imagesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_images"));
  }
  
  public library_imagesType getlibrary_imagesAt(int paramInt) throws Exception {
    return new library_imagesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images", paramInt));
  }
  
  public Node getStartinglibrary_imagesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images");
  }
  
  public Node getAdvancedlibrary_imagesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images", paramNode);
  }
  
  public library_imagesType getlibrary_imagesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_imagesType(paramNode);
  }
  
  public library_imagesType getlibrary_images() throws Exception {
    return getlibrary_imagesAt(0);
  }
  
  public void removelibrary_imagesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_images", paramInt);
  }
  
  public void removelibrary_images() {
    removelibrary_imagesAt(0);
  }
  
  public Node addlibrary_images(library_imagesType paramlibrary_imagesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_images", paramlibrary_imagesType);
  }
  
  public void insertlibrary_imagesAt(library_imagesType paramlibrary_imagesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_images", paramInt, paramlibrary_imagesType);
  }
  
  public void replacelibrary_imagesAt(library_imagesType paramlibrary_imagesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_images", paramInt, paramlibrary_imagesType);
  }
  
  public static int getlibrary_lightsMinCount() {
    return 1;
  }
  
  public static int getlibrary_lightsMaxCount() {
    return 1;
  }
  
  public int getlibrary_lightsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights");
  }
  
  public boolean haslibrary_lights() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights");
  }
  
  public library_lightsType newlibrary_lights() {
    return new library_lightsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_lights"));
  }
  
  public library_lightsType getlibrary_lightsAt(int paramInt) throws Exception {
    return new library_lightsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights", paramInt));
  }
  
  public Node getStartinglibrary_lightsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights");
  }
  
  public Node getAdvancedlibrary_lightsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights", paramNode);
  }
  
  public library_lightsType getlibrary_lightsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_lightsType(paramNode);
  }
  
  public library_lightsType getlibrary_lights() throws Exception {
    return getlibrary_lightsAt(0);
  }
  
  public void removelibrary_lightsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_lights", paramInt);
  }
  
  public void removelibrary_lights() {
    removelibrary_lightsAt(0);
  }
  
  public Node addlibrary_lights(library_lightsType paramlibrary_lightsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_lights", paramlibrary_lightsType);
  }
  
  public void insertlibrary_lightsAt(library_lightsType paramlibrary_lightsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_lights", paramInt, paramlibrary_lightsType);
  }
  
  public void replacelibrary_lightsAt(library_lightsType paramlibrary_lightsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_lights", paramInt, paramlibrary_lightsType);
  }
  
  public static int getlibrary_materialsMinCount() {
    return 1;
  }
  
  public static int getlibrary_materialsMaxCount() {
    return 1;
  }
  
  public int getlibrary_materialsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials");
  }
  
  public boolean haslibrary_materials() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials");
  }
  
  public library_materialsType newlibrary_materials() {
    return new library_materialsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_materials"));
  }
  
  public library_materialsType getlibrary_materialsAt(int paramInt) throws Exception {
    return new library_materialsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials", paramInt));
  }
  
  public Node getStartinglibrary_materialsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials");
  }
  
  public Node getAdvancedlibrary_materialsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials", paramNode);
  }
  
  public library_materialsType getlibrary_materialsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_materialsType(paramNode);
  }
  
  public library_materialsType getlibrary_materials() throws Exception {
    return getlibrary_materialsAt(0);
  }
  
  public void removelibrary_materialsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_materials", paramInt);
  }
  
  public void removelibrary_materials() {
    removelibrary_materialsAt(0);
  }
  
  public Node addlibrary_materials(library_materialsType paramlibrary_materialsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_materials", paramlibrary_materialsType);
  }
  
  public void insertlibrary_materialsAt(library_materialsType paramlibrary_materialsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_materials", paramInt, paramlibrary_materialsType);
  }
  
  public void replacelibrary_materialsAt(library_materialsType paramlibrary_materialsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_materials", paramInt, paramlibrary_materialsType);
  }
  
  public static int getlibrary_nodesMinCount() {
    return 1;
  }
  
  public static int getlibrary_nodesMaxCount() {
    return 1;
  }
  
  public int getlibrary_nodesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes");
  }
  
  public boolean haslibrary_nodes() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes");
  }
  
  public library_nodesType newlibrary_nodes() {
    return new library_nodesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_nodes"));
  }
  
  public library_nodesType getlibrary_nodesAt(int paramInt) throws Exception {
    return new library_nodesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes", paramInt));
  }
  
  public Node getStartinglibrary_nodesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes");
  }
  
  public Node getAdvancedlibrary_nodesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes", paramNode);
  }
  
  public library_nodesType getlibrary_nodesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_nodesType(paramNode);
  }
  
  public library_nodesType getlibrary_nodes() throws Exception {
    return getlibrary_nodesAt(0);
  }
  
  public void removelibrary_nodesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_nodes", paramInt);
  }
  
  public void removelibrary_nodes() {
    removelibrary_nodesAt(0);
  }
  
  public Node addlibrary_nodes(library_nodesType paramlibrary_nodesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_nodes", paramlibrary_nodesType);
  }
  
  public void insertlibrary_nodesAt(library_nodesType paramlibrary_nodesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_nodes", paramInt, paramlibrary_nodesType);
  }
  
  public void replacelibrary_nodesAt(library_nodesType paramlibrary_nodesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_nodes", paramInt, paramlibrary_nodesType);
  }
  
  public static int getlibrary_physics_materialsMinCount() {
    return 1;
  }
  
  public static int getlibrary_physics_materialsMaxCount() {
    return 1;
  }
  
  public int getlibrary_physics_materialsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials");
  }
  
  public boolean haslibrary_physics_materials() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials");
  }
  
  public library_physics_materialsType newlibrary_physics_materials() {
    return new library_physics_materialsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials"));
  }
  
  public library_physics_materialsType getlibrary_physics_materialsAt(int paramInt) throws Exception {
    return new library_physics_materialsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", paramInt));
  }
  
  public Node getStartinglibrary_physics_materialsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials");
  }
  
  public Node getAdvancedlibrary_physics_materialsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", paramNode);
  }
  
  public library_physics_materialsType getlibrary_physics_materialsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_physics_materialsType(paramNode);
  }
  
  public library_physics_materialsType getlibrary_physics_materials() throws Exception {
    return getlibrary_physics_materialsAt(0);
  }
  
  public void removelibrary_physics_materialsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", paramInt);
  }
  
  public void removelibrary_physics_materials() {
    removelibrary_physics_materialsAt(0);
  }
  
  public Node addlibrary_physics_materials(library_physics_materialsType paramlibrary_physics_materialsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", paramlibrary_physics_materialsType);
  }
  
  public void insertlibrary_physics_materialsAt(library_physics_materialsType paramlibrary_physics_materialsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", paramInt, paramlibrary_physics_materialsType);
  }
  
  public void replacelibrary_physics_materialsAt(library_physics_materialsType paramlibrary_physics_materialsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_physics_materials", paramInt, paramlibrary_physics_materialsType);
  }
  
  public static int getlibrary_physics_modelsMinCount() {
    return 1;
  }
  
  public static int getlibrary_physics_modelsMaxCount() {
    return 1;
  }
  
  public int getlibrary_physics_modelsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models");
  }
  
  public boolean haslibrary_physics_models() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models");
  }
  
  public library_physics_modelsType newlibrary_physics_models() {
    return new library_physics_modelsType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_physics_models"));
  }
  
  public library_physics_modelsType getlibrary_physics_modelsAt(int paramInt) throws Exception {
    return new library_physics_modelsType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", paramInt));
  }
  
  public Node getStartinglibrary_physics_modelsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models");
  }
  
  public Node getAdvancedlibrary_physics_modelsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", paramNode);
  }
  
  public library_physics_modelsType getlibrary_physics_modelsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_physics_modelsType(paramNode);
  }
  
  public library_physics_modelsType getlibrary_physics_models() throws Exception {
    return getlibrary_physics_modelsAt(0);
  }
  
  public void removelibrary_physics_modelsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", paramInt);
  }
  
  public void removelibrary_physics_models() {
    removelibrary_physics_modelsAt(0);
  }
  
  public Node addlibrary_physics_models(library_physics_modelsType paramlibrary_physics_modelsType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", paramlibrary_physics_modelsType);
  }
  
  public void insertlibrary_physics_modelsAt(library_physics_modelsType paramlibrary_physics_modelsType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", paramInt, paramlibrary_physics_modelsType);
  }
  
  public void replacelibrary_physics_modelsAt(library_physics_modelsType paramlibrary_physics_modelsType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_physics_models", paramInt, paramlibrary_physics_modelsType);
  }
  
  public static int getlibrary_physics_scenesMinCount() {
    return 1;
  }
  
  public static int getlibrary_physics_scenesMaxCount() {
    return 1;
  }
  
  public int getlibrary_physics_scenesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes");
  }
  
  public boolean haslibrary_physics_scenes() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes");
  }
  
  public library_physics_scenesType newlibrary_physics_scenes() {
    return new library_physics_scenesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes"));
  }
  
  public library_physics_scenesType getlibrary_physics_scenesAt(int paramInt) throws Exception {
    return new library_physics_scenesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", paramInt));
  }
  
  public Node getStartinglibrary_physics_scenesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes");
  }
  
  public Node getAdvancedlibrary_physics_scenesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", paramNode);
  }
  
  public library_physics_scenesType getlibrary_physics_scenesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_physics_scenesType(paramNode);
  }
  
  public library_physics_scenesType getlibrary_physics_scenes() throws Exception {
    return getlibrary_physics_scenesAt(0);
  }
  
  public void removelibrary_physics_scenesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", paramInt);
  }
  
  public void removelibrary_physics_scenes() {
    removelibrary_physics_scenesAt(0);
  }
  
  public Node addlibrary_physics_scenes(library_physics_scenesType paramlibrary_physics_scenesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", paramlibrary_physics_scenesType);
  }
  
  public void insertlibrary_physics_scenesAt(library_physics_scenesType paramlibrary_physics_scenesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", paramInt, paramlibrary_physics_scenesType);
  }
  
  public void replacelibrary_physics_scenesAt(library_physics_scenesType paramlibrary_physics_scenesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_physics_scenes", paramInt, paramlibrary_physics_scenesType);
  }
  
  public static int getlibrary_visual_scenesMinCount() {
    return 1;
  }
  
  public static int getlibrary_visual_scenesMaxCount() {
    return 1;
  }
  
  public int getlibrary_visual_scenesCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes");
  }
  
  public boolean haslibrary_visual_scenes() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes");
  }
  
  public library_visual_scenesType newlibrary_visual_scenes() {
    return new library_visual_scenesType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes"));
  }
  
  public library_visual_scenesType getlibrary_visual_scenesAt(int paramInt) throws Exception {
    return new library_visual_scenesType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", paramInt));
  }
  
  public Node getStartinglibrary_visual_scenesCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes");
  }
  
  public Node getAdvancedlibrary_visual_scenesCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", paramNode);
  }
  
  public library_visual_scenesType getlibrary_visual_scenesValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new library_visual_scenesType(paramNode);
  }
  
  public library_visual_scenesType getlibrary_visual_scenes() throws Exception {
    return getlibrary_visual_scenesAt(0);
  }
  
  public void removelibrary_visual_scenesAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", paramInt);
  }
  
  public void removelibrary_visual_scenes() {
    removelibrary_visual_scenesAt(0);
  }
  
  public Node addlibrary_visual_scenes(library_visual_scenesType paramlibrary_visual_scenesType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", paramlibrary_visual_scenesType);
  }
  
  public void insertlibrary_visual_scenesAt(library_visual_scenesType paramlibrary_visual_scenesType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", paramInt, paramlibrary_visual_scenesType);
  }
  
  public void replacelibrary_visual_scenesAt(library_visual_scenesType paramlibrary_visual_scenesType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "library_visual_scenes", paramInt, paramlibrary_visual_scenesType);
  }
  
  public static int getsceneMinCount() {
    return 0;
  }
  
  public static int getsceneMaxCount() {
    return 1;
  }
  
  public int getsceneCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "scene");
  }
  
  public boolean hasscene() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scene");
  }
  
  public sceneType newscene() {
    return new sceneType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "scene"));
  }
  
  public sceneType getsceneAt(int paramInt) throws Exception {
    return new sceneType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scene", paramInt));
  }
  
  public Node getStartingsceneCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scene");
  }
  
  public Node getAdvancedsceneCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scene", paramNode);
  }
  
  public sceneType getsceneValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sceneType(paramNode);
  }
  
  public sceneType getscene() throws Exception {
    return getsceneAt(0);
  }
  
  public void removesceneAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scene", paramInt);
  }
  
  public void removescene() {
    removesceneAt(0);
  }
  
  public Node addscene(sceneType paramsceneType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "scene", paramsceneType);
  }
  
  public void insertsceneAt(sceneType paramsceneType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scene", paramInt, paramsceneType);
  }
  
  public void replacesceneAt(sceneType paramsceneType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scene", paramInt, paramsceneType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\COLLADAType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */