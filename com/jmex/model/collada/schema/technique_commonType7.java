package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType7 extends Node {
  public technique_commonType7(technique_commonType7 paramtechnique_commonType7) {
    super(paramtechnique_commonType7);
  }
  
  public technique_commonType7(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType7(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType7(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", node)) {
      internalAdjustPrefix(node, true);
      (new dynamicType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", node)) {
      internalAdjustPrefix(node, true);
      (new mass_frameType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_material", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "physics_material", node)) {
      internalAdjustPrefix(node, true);
      (new physics_materialType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", node)) {
      internalAdjustPrefix(node, true);
      (new shapeType2(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getdynamicMinCount() {
    return 0;
  }
  
  public static int getdynamicMaxCount() {
    return 1;
  }
  
  public int getdynamicCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic");
  }
  
  public boolean hasdynamic() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic");
  }
  
  public dynamicType2 newdynamic() {
    return new dynamicType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dynamic"));
  }
  
  public dynamicType2 getdynamicAt(int paramInt) throws Exception {
    return new dynamicType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt));
  }
  
  public Node getStartingdynamicCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic");
  }
  
  public Node getAdvanceddynamicCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramNode);
  }
  
  public dynamicType2 getdynamicValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new dynamicType2(paramNode);
  }
  
  public dynamicType2 getdynamic() throws Exception {
    return getdynamicAt(0);
  }
  
  public void removedynamicAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt);
  }
  
  public void removedynamic() {
    removedynamicAt(0);
  }
  
  public Node adddynamic(dynamicType2 paramdynamicType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramdynamicType2);
  }
  
  public void insertdynamicAt(dynamicType2 paramdynamicType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt, paramdynamicType2);
  }
  
  public void replacedynamicAt(dynamicType2 paramdynamicType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt, paramdynamicType2);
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
  
  public static int getmass_frameMinCount() {
    return 0;
  }
  
  public static int getmass_frameMaxCount() {
    return 1;
  }
  
  public int getmass_frameCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame");
  }
  
  public boolean hasmass_frame() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame");
  }
  
  public mass_frameType2 newmass_frame() {
    return new mass_frameType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mass_frame"));
  }
  
  public mass_frameType2 getmass_frameAt(int paramInt) throws Exception {
    return new mass_frameType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt));
  }
  
  public Node getStartingmass_frameCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame");
  }
  
  public Node getAdvancedmass_frameCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramNode);
  }
  
  public mass_frameType2 getmass_frameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new mass_frameType2(paramNode);
  }
  
  public mass_frameType2 getmass_frame() throws Exception {
    return getmass_frameAt(0);
  }
  
  public void removemass_frameAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt);
  }
  
  public void removemass_frame() {
    removemass_frameAt(0);
  }
  
  public Node addmass_frame(mass_frameType2 parammass_frameType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mass_frame", parammass_frameType2);
  }
  
  public void insertmass_frameAt(mass_frameType2 parammass_frameType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt, parammass_frameType2);
  }
  
  public void replacemass_frameAt(mass_frameType2 parammass_frameType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt, parammass_frameType2);
  }
  
  public static int getinertiaMinCount() {
    return 0;
  }
  
  public static int getinertiaMaxCount() {
    return 1;
  }
  
  public int getinertiaCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia");
  }
  
  public boolean hasinertia() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia");
  }
  
  public TargetableFloat3 newinertia() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "inertia"));
  }
  
  public TargetableFloat3 getinertiaAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia", paramInt));
  }
  
  public Node getStartinginertiaCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia");
  }
  
  public Node getAdvancedinertiaCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia", paramNode);
  }
  
  public TargetableFloat3 getinertiaValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getinertia() throws Exception {
    return getinertiaAt(0);
  }
  
  public void removeinertiaAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "inertia", paramInt);
  }
  
  public void removeinertia() {
    removeinertiaAt(0);
  }
  
  public Node addinertia(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "inertia", paramTargetableFloat3);
  }
  
  public void insertinertiaAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "inertia", paramInt, paramTargetableFloat3);
  }
  
  public void replaceinertiaAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "inertia", paramInt, paramTargetableFloat3);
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
  
  public static int getshapeMinCount() {
    return 1;
  }
  
  public static int getshapeMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getshapeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "shape");
  }
  
  public boolean hasshape() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape");
  }
  
  public shapeType2 newshape() {
    return new shapeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "shape"));
  }
  
  public shapeType2 getshapeAt(int paramInt) throws Exception {
    return new shapeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt));
  }
  
  public Node getStartingshapeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape");
  }
  
  public Node getAdvancedshapeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", paramNode);
  }
  
  public shapeType2 getshapeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new shapeType2(paramNode);
  }
  
  public shapeType2 getshape() throws Exception {
    return getshapeAt(0);
  }
  
  public void removeshapeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt);
  }
  
  public void removeshape() {
    while (hasshape())
      removeshapeAt(0); 
  }
  
  public Node addshape(shapeType2 paramshapeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "shape", paramshapeType2);
  }
  
  public void insertshapeAt(shapeType2 paramshapeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt, paramshapeType2);
  }
  
  public void replaceshapeAt(shapeType2 paramshapeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt, paramshapeType2);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType7.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */