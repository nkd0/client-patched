package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class shapeType2 extends Node {
  public shapeType2(shapeType2 paramshapeType2) {
    super(paramshapeType2);
  }
  
  public shapeType2(Node paramNode) {
    super(paramNode);
  }
  
  public shapeType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public shapeType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow", node)) {
      internalAdjustPrefix(node, true);
      (new hollowType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "density"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "density", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material", node)) {
      internalAdjustPrefix(node, true);
      (new physics_materialType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", node)) {
      internalAdjustPrefix(node, true);
      (new instance_geometryType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "plane"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "plane", node)) {
      internalAdjustPrefix(node, true);
      (new planeType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "box"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "box", node)) {
      internalAdjustPrefix(node, true);
      (new boxType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere", node)) {
      internalAdjustPrefix(node, true);
      (new sphereType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder", node)) {
      internalAdjustPrefix(node, true);
      (new cylinderType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", node)) {
      internalAdjustPrefix(node, true);
      (new tapered_cylinderType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule", node)) {
      internalAdjustPrefix(node, true);
      (new capsuleType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", node)) {
      internalAdjustPrefix(node, true);
      (new tapered_capsuleType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", node)) {
      internalAdjustPrefix(node, true);
      (new rotateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "shape");
  }
  
  public static int gethollowMinCount() {
    return 0;
  }
  
  public static int gethollowMaxCount() {
    return 1;
  }
  
  public int gethollowCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow");
  }
  
  public boolean hashollow() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow");
  }
  
  public hollowType2 newhollow() {
    return new hollowType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "hollow"));
  }
  
  public hollowType2 gethollowAt(int paramInt) throws Exception {
    return new hollowType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow", paramInt));
  }
  
  public Node getStartinghollowCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow");
  }
  
  public Node getAdvancedhollowCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow", paramNode);
  }
  
  public hollowType2 gethollowValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new hollowType2(paramNode);
  }
  
  public hollowType2 gethollow() throws Exception {
    return gethollowAt(0);
  }
  
  public void removehollowAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "hollow", paramInt);
  }
  
  public void removehollow() {
    removehollowAt(0);
  }
  
  public Node addhollow(hollowType2 paramhollowType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "hollow", paramhollowType2);
  }
  
  public void inserthollowAt(hollowType2 paramhollowType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "hollow", paramInt, paramhollowType2);
  }
  
  public void replacehollowAt(hollowType2 paramhollowType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "hollow", paramInt, paramhollowType2);
  }
  
  public static int getmassMinCount() {
    return 0;
  }
  
  public static int getmassMaxCount() {
    return 1;
  }
  
  public int getmassCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mass");
  }
  
  public boolean hasmass() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass");
  }
  
  public TargetableFloat newmass() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mass"));
  }
  
  public TargetableFloat getmassAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mass", paramInt));
  }
  
  public Node getStartingmassCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass");
  }
  
  public Node getAdvancedmassCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass", paramNode);
  }
  
  public TargetableFloat getmassValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getmass() throws Exception {
    return getmassAt(0);
  }
  
  public void removemassAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mass", paramInt);
  }
  
  public void removemass() {
    removemassAt(0);
  }
  
  public Node addmass(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mass", paramTargetableFloat);
  }
  
  public void insertmassAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mass", paramInt, paramTargetableFloat);
  }
  
  public void replacemassAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mass", paramInt, paramTargetableFloat);
  }
  
  public static int getdensityMinCount() {
    return 0;
  }
  
  public static int getdensityMaxCount() {
    return 1;
  }
  
  public int getdensityCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "density");
  }
  
  public boolean hasdensity() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "density");
  }
  
  public TargetableFloat newdensity() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "density"));
  }
  
  public TargetableFloat getdensityAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "density", paramInt));
  }
  
  public Node getStartingdensityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "density");
  }
  
  public Node getAdvanceddensityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "density", paramNode);
  }
  
  public TargetableFloat getdensityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getdensity() throws Exception {
    return getdensityAt(0);
  }
  
  public void removedensityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "density", paramInt);
  }
  
  public void removedensity() {
    removedensityAt(0);
  }
  
  public Node adddensity(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "density", paramTargetableFloat);
  }
  
  public void insertdensityAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "density", paramInt, paramTargetableFloat);
  }
  
  public void replacedensityAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "density", paramInt, paramTargetableFloat);
  }
  
  public static int getinstance_physics_materialMinCount() {
    return 1;
  }
  
  public static int getinstance_physics_materialMaxCount() {
    return 1;
  }
  
  public int getinstance_physics_materialCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material");
  }
  
  public boolean hasinstance_physics_material() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material");
  }
  
  public InstanceWithExtra newinstance_physics_material() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material"));
  }
  
  public InstanceWithExtra getinstance_physics_materialAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", paramInt));
  }
  
  public Node getStartinginstance_physics_materialCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material");
  }
  
  public Node getAdvancedinstance_physics_materialCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", paramNode);
  }
  
  public InstanceWithExtra getinstance_physics_materialValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_physics_material() throws Exception {
    return getinstance_physics_materialAt(0);
  }
  
  public void removeinstance_physics_materialAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", paramInt);
  }
  
  public void removeinstance_physics_material() {
    removeinstance_physics_materialAt(0);
  }
  
  public Node addinstance_physics_material(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", paramInstanceWithExtra);
  }
  
  public void insertinstance_physics_materialAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_physics_materialAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", paramInt, paramInstanceWithExtra);
  }
  
  public static int getphysics_materialMinCount() {
    return 1;
  }
  
  public static int getphysics_materialMaxCount() {
    return 1;
  }
  
  public int getphysics_materialCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material");
  }
  
  public boolean hasphysics_material() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material");
  }
  
  public physics_materialType newphysics_material() {
    return new physics_materialType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "physics_material"));
  }
  
  public physics_materialType getphysics_materialAt(int paramInt) throws Exception {
    return new physics_materialType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material", paramInt));
  }
  
  public Node getStartingphysics_materialCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material");
  }
  
  public Node getAdvancedphysics_materialCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material", paramNode);
  }
  
  public physics_materialType getphysics_materialValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new physics_materialType(paramNode);
  }
  
  public physics_materialType getphysics_material() throws Exception {
    return getphysics_materialAt(0);
  }
  
  public void removephysics_materialAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material", paramInt);
  }
  
  public void removephysics_material() {
    removephysics_materialAt(0);
  }
  
  public Node addphysics_material(physics_materialType paramphysics_materialType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "physics_material", paramphysics_materialType);
  }
  
  public void insertphysics_materialAt(physics_materialType paramphysics_materialType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "physics_material", paramInt, paramphysics_materialType);
  }
  
  public void replacephysics_materialAt(physics_materialType paramphysics_materialType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "physics_material", paramInt, paramphysics_materialType);
  }
  
  public static int getinstance_geometryMinCount() {
    return 1;
  }
  
  public static int getinstance_geometryMaxCount() {
    return 1;
  }
  
  public int getinstance_geometryCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry");
  }
  
  public boolean hasinstance_geometry() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry");
  }
  
  public instance_geometryType newinstance_geometry() {
    return new instance_geometryType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry"));
  }
  
  public instance_geometryType getinstance_geometryAt(int paramInt) throws Exception {
    return new instance_geometryType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt));
  }
  
  public Node getStartinginstance_geometryCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry");
  }
  
  public Node getAdvancedinstance_geometryCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramNode);
  }
  
  public instance_geometryType getinstance_geometryValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_geometryType(paramNode);
  }
  
  public instance_geometryType getinstance_geometry() throws Exception {
    return getinstance_geometryAt(0);
  }
  
  public void removeinstance_geometryAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt);
  }
  
  public void removeinstance_geometry() {
    removeinstance_geometryAt(0);
  }
  
  public Node addinstance_geometry(instance_geometryType paraminstance_geometryType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paraminstance_geometryType);
  }
  
  public void insertinstance_geometryAt(instance_geometryType paraminstance_geometryType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt, paraminstance_geometryType);
  }
  
  public void replaceinstance_geometryAt(instance_geometryType paraminstance_geometryType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt, paraminstance_geometryType);
  }
  
  public static int getplaneMinCount() {
    return 1;
  }
  
  public static int getplaneMaxCount() {
    return 1;
  }
  
  public int getplaneCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "plane");
  }
  
  public boolean hasplane() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "plane");
  }
  
  public planeType newplane() {
    return new planeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "plane"));
  }
  
  public planeType getplaneAt(int paramInt) throws Exception {
    return new planeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "plane", paramInt));
  }
  
  public Node getStartingplaneCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "plane");
  }
  
  public Node getAdvancedplaneCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "plane", paramNode);
  }
  
  public planeType getplaneValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new planeType(paramNode);
  }
  
  public planeType getplane() throws Exception {
    return getplaneAt(0);
  }
  
  public void removeplaneAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "plane", paramInt);
  }
  
  public void removeplane() {
    removeplaneAt(0);
  }
  
  public Node addplane(planeType paramplaneType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "plane", paramplaneType);
  }
  
  public void insertplaneAt(planeType paramplaneType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "plane", paramInt, paramplaneType);
  }
  
  public void replaceplaneAt(planeType paramplaneType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "plane", paramInt, paramplaneType);
  }
  
  public static int getboxMinCount() {
    return 1;
  }
  
  public static int getboxMaxCount() {
    return 1;
  }
  
  public int getboxCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "box");
  }
  
  public boolean hasbox() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "box");
  }
  
  public boxType newbox() {
    return new boxType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "box"));
  }
  
  public boxType getboxAt(int paramInt) throws Exception {
    return new boxType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "box", paramInt));
  }
  
  public Node getStartingboxCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "box");
  }
  
  public Node getAdvancedboxCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "box", paramNode);
  }
  
  public boxType getboxValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new boxType(paramNode);
  }
  
  public boxType getbox() throws Exception {
    return getboxAt(0);
  }
  
  public void removeboxAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "box", paramInt);
  }
  
  public void removebox() {
    removeboxAt(0);
  }
  
  public Node addbox(boxType paramboxType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "box", paramboxType);
  }
  
  public void insertboxAt(boxType paramboxType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "box", paramInt, paramboxType);
  }
  
  public void replaceboxAt(boxType paramboxType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "box", paramInt, paramboxType);
  }
  
  public static int getsphereMinCount() {
    return 1;
  }
  
  public static int getsphereMaxCount() {
    return 1;
  }
  
  public int getsphereCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere");
  }
  
  public boolean hassphere() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere");
  }
  
  public sphereType newsphere() {
    return new sphereType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "sphere"));
  }
  
  public sphereType getsphereAt(int paramInt) throws Exception {
    return new sphereType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere", paramInt));
  }
  
  public Node getStartingsphereCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere");
  }
  
  public Node getAdvancedsphereCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere", paramNode);
  }
  
  public sphereType getsphereValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new sphereType(paramNode);
  }
  
  public sphereType getsphere() throws Exception {
    return getsphereAt(0);
  }
  
  public void removesphereAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "sphere", paramInt);
  }
  
  public void removesphere() {
    removesphereAt(0);
  }
  
  public Node addsphere(sphereType paramsphereType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "sphere", paramsphereType);
  }
  
  public void insertsphereAt(sphereType paramsphereType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sphere", paramInt, paramsphereType);
  }
  
  public void replacesphereAt(sphereType paramsphereType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "sphere", paramInt, paramsphereType);
  }
  
  public static int getcylinderMinCount() {
    return 1;
  }
  
  public static int getcylinderMaxCount() {
    return 1;
  }
  
  public int getcylinderCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder");
  }
  
  public boolean hascylinder() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder");
  }
  
  public cylinderType newcylinder() {
    return new cylinderType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "cylinder"));
  }
  
  public cylinderType getcylinderAt(int paramInt) throws Exception {
    return new cylinderType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder", paramInt));
  }
  
  public Node getStartingcylinderCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder");
  }
  
  public Node getAdvancedcylinderCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder", paramNode);
  }
  
  public cylinderType getcylinderValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new cylinderType(paramNode);
  }
  
  public cylinderType getcylinder() throws Exception {
    return getcylinderAt(0);
  }
  
  public void removecylinderAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "cylinder", paramInt);
  }
  
  public void removecylinder() {
    removecylinderAt(0);
  }
  
  public Node addcylinder(cylinderType paramcylinderType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "cylinder", paramcylinderType);
  }
  
  public void insertcylinderAt(cylinderType paramcylinderType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cylinder", paramInt, paramcylinderType);
  }
  
  public void replacecylinderAt(cylinderType paramcylinderType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "cylinder", paramInt, paramcylinderType);
  }
  
  public static int gettapered_cylinderMinCount() {
    return 1;
  }
  
  public static int gettapered_cylinderMaxCount() {
    return 1;
  }
  
  public int gettapered_cylinderCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder");
  }
  
  public boolean hastapered_cylinder() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder");
  }
  
  public tapered_cylinderType newtapered_cylinder() {
    return new tapered_cylinderType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder"));
  }
  
  public tapered_cylinderType gettapered_cylinderAt(int paramInt) throws Exception {
    return new tapered_cylinderType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", paramInt));
  }
  
  public Node getStartingtapered_cylinderCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder");
  }
  
  public Node getAdvancedtapered_cylinderCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", paramNode);
  }
  
  public tapered_cylinderType gettapered_cylinderValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new tapered_cylinderType(paramNode);
  }
  
  public tapered_cylinderType gettapered_cylinder() throws Exception {
    return gettapered_cylinderAt(0);
  }
  
  public void removetapered_cylinderAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", paramInt);
  }
  
  public void removetapered_cylinder() {
    removetapered_cylinderAt(0);
  }
  
  public Node addtapered_cylinder(tapered_cylinderType paramtapered_cylinderType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", paramtapered_cylinderType);
  }
  
  public void inserttapered_cylinderAt(tapered_cylinderType paramtapered_cylinderType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", paramInt, paramtapered_cylinderType);
  }
  
  public void replacetapered_cylinderAt(tapered_cylinderType paramtapered_cylinderType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "tapered_cylinder", paramInt, paramtapered_cylinderType);
  }
  
  public static int getcapsuleMinCount() {
    return 1;
  }
  
  public static int getcapsuleMaxCount() {
    return 1;
  }
  
  public int getcapsuleCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule");
  }
  
  public boolean hascapsule() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule");
  }
  
  public capsuleType newcapsule() {
    return new capsuleType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "capsule"));
  }
  
  public capsuleType getcapsuleAt(int paramInt) throws Exception {
    return new capsuleType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule", paramInt));
  }
  
  public Node getStartingcapsuleCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule");
  }
  
  public Node getAdvancedcapsuleCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule", paramNode);
  }
  
  public capsuleType getcapsuleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new capsuleType(paramNode);
  }
  
  public capsuleType getcapsule() throws Exception {
    return getcapsuleAt(0);
  }
  
  public void removecapsuleAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "capsule", paramInt);
  }
  
  public void removecapsule() {
    removecapsuleAt(0);
  }
  
  public Node addcapsule(capsuleType paramcapsuleType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "capsule", paramcapsuleType);
  }
  
  public void insertcapsuleAt(capsuleType paramcapsuleType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "capsule", paramInt, paramcapsuleType);
  }
  
  public void replacecapsuleAt(capsuleType paramcapsuleType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "capsule", paramInt, paramcapsuleType);
  }
  
  public static int gettapered_capsuleMinCount() {
    return 1;
  }
  
  public static int gettapered_capsuleMaxCount() {
    return 1;
  }
  
  public int gettapered_capsuleCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule");
  }
  
  public boolean hastapered_capsule() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule");
  }
  
  public tapered_capsuleType newtapered_capsule() {
    return new tapered_capsuleType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule"));
  }
  
  public tapered_capsuleType gettapered_capsuleAt(int paramInt) throws Exception {
    return new tapered_capsuleType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", paramInt));
  }
  
  public Node getStartingtapered_capsuleCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule");
  }
  
  public Node getAdvancedtapered_capsuleCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", paramNode);
  }
  
  public tapered_capsuleType gettapered_capsuleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new tapered_capsuleType(paramNode);
  }
  
  public tapered_capsuleType gettapered_capsule() throws Exception {
    return gettapered_capsuleAt(0);
  }
  
  public void removetapered_capsuleAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", paramInt);
  }
  
  public void removetapered_capsule() {
    removetapered_capsuleAt(0);
  }
  
  public Node addtapered_capsule(tapered_capsuleType paramtapered_capsuleType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", paramtapered_capsuleType);
  }
  
  public void inserttapered_capsuleAt(tapered_capsuleType paramtapered_capsuleType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", paramInt, paramtapered_capsuleType);
  }
  
  public void replacetapered_capsuleAt(tapered_capsuleType paramtapered_capsuleType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "tapered_capsule", paramInt, paramtapered_capsuleType);
  }
  
  public static int gettranslateMinCount() {
    return 1;
  }
  
  public static int gettranslateMaxCount() {
    return 1;
  }
  
  public int gettranslateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public boolean hastranslate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public TargetableFloat3 newtranslate() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "translate"));
  }
  
  public TargetableFloat3 gettranslateAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt));
  }
  
  public Node getStartingtranslateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public Node getAdvancedtranslateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramNode);
  }
  
  public TargetableFloat3 gettranslateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 gettranslate() throws Exception {
    return gettranslateAt(0);
  }
  
  public void removetranslateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt);
  }
  
  public void removetranslate() {
    removetranslateAt(0);
  }
  
  public Node addtranslate(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "translate", paramTargetableFloat3);
  }
  
  public void inserttranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public void replacetranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public static int getrotateMinCount() {
    return 1;
  }
  
  public static int getrotateMaxCount() {
    return 1;
  }
  
  public int getrotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public boolean hasrotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public rotateType newrotate() {
    return new rotateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rotate"));
  }
  
  public rotateType getrotateAt(int paramInt) throws Exception {
    return new rotateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt));
  }
  
  public Node getStartingrotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public Node getAdvancedrotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramNode);
  }
  
  public rotateType getrotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rotateType(paramNode);
  }
  
  public rotateType getrotate() throws Exception {
    return getrotateAt(0);
  }
  
  public void removerotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt);
  }
  
  public void removerotate() {
    removerotateAt(0);
  }
  
  public Node addrotate(rotateType paramrotateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramrotateType);
  }
  
  public void insertrotateAt(rotateType paramrotateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
  }
  
  public void replacerotateAt(rotateType paramrotateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\shapeType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */