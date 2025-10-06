package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class technique_commonType3 extends Node {
  public technique_commonType3(technique_commonType3 paramtechnique_commonType3) {
    super(paramtechnique_commonType3);
  }
  
  public technique_commonType3(Node paramNode) {
    super(paramNode);
  }
  
  public technique_commonType3(Document paramDocument) {
    super(paramDocument);
  }
  
  public technique_commonType3(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", node)) {
      internalAdjustPrefix(node, true);
      (new dynamicType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", node)) {
      internalAdjustPrefix(node, true);
      (new mass_frameType(node)).adjustPrefix();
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
      (new shapeType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique_common");
  }
  
  public static int getangular_velocityMinCount() {
    return 0;
  }
  
  public static int getangular_velocityMaxCount() {
    return 1;
  }
  
  public int getangular_velocityCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity");
  }
  
  public boolean hasangular_velocity() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity");
  }
  
  public float3 newangular_velocity() {
    return new float3();
  }
  
  public float3 getangular_velocityAt(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", paramInt)));
  }
  
  public Node getStartingangular_velocityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity");
  }
  
  public Node getAdvancedangular_velocityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", paramNode);
  }
  
  public float3 getangular_velocityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getangular_velocity() throws Exception {
    return getangular_velocityAt(0);
  }
  
  public void removeangular_velocityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", paramInt);
  }
  
  public void removeangular_velocity() {
    removeangular_velocityAt(0);
  }
  
  public Node addangular_velocity(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", paramfloat3.toString());
  }
  
  public Node addangular_velocity(String paramString) throws Exception {
    return addangular_velocity(new float3(paramString));
  }
  
  public void insertangular_velocityAt(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", paramInt, paramfloat3.toString());
  }
  
  public void insertangular_velocityAt(String paramString, int paramInt) throws Exception {
    insertangular_velocityAt(new float3(paramString), paramInt);
  }
  
  public void replaceangular_velocityAt(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "angular_velocity", paramInt, paramfloat3.toString());
  }
  
  public void replaceangular_velocityAt(String paramString, int paramInt) throws Exception {
    replaceangular_velocityAt(new float3(paramString), paramInt);
  }
  
  public static int getvelocityMinCount() {
    return 0;
  }
  
  public static int getvelocityMaxCount() {
    return 1;
  }
  
  public int getvelocityCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity");
  }
  
  public boolean hasvelocity() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity");
  }
  
  public float3 newvelocity() {
    return new float3();
  }
  
  public float3 getvelocityAt(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", paramInt)));
  }
  
  public Node getStartingvelocityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity");
  }
  
  public Node getAdvancedvelocityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", paramNode);
  }
  
  public float3 getvelocityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getvelocity() throws Exception {
    return getvelocityAt(0);
  }
  
  public void removevelocityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", paramInt);
  }
  
  public void removevelocity() {
    removevelocityAt(0);
  }
  
  public Node addvelocity(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", paramfloat3.toString());
  }
  
  public Node addvelocity(String paramString) throws Exception {
    return addvelocity(new float3(paramString));
  }
  
  public void insertvelocityAt(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", paramInt, paramfloat3.toString());
  }
  
  public void insertvelocityAt(String paramString, int paramInt) throws Exception {
    insertvelocityAt(new float3(paramString), paramInt);
  }
  
  public void replacevelocityAt(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "velocity", paramInt, paramfloat3.toString());
  }
  
  public void replacevelocityAt(String paramString, int paramInt) throws Exception {
    replacevelocityAt(new float3(paramString), paramInt);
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
  
  public dynamicType newdynamic() {
    return new dynamicType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "dynamic"));
  }
  
  public dynamicType getdynamicAt(int paramInt) throws Exception {
    return new dynamicType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt));
  }
  
  public Node getStartingdynamicCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic");
  }
  
  public Node getAdvanceddynamicCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramNode);
  }
  
  public dynamicType getdynamicValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new dynamicType(paramNode);
  }
  
  public dynamicType getdynamic() throws Exception {
    return getdynamicAt(0);
  }
  
  public void removedynamicAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt);
  }
  
  public void removedynamic() {
    removedynamicAt(0);
  }
  
  public Node adddynamic(dynamicType paramdynamicType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramdynamicType);
  }
  
  public void insertdynamicAt(dynamicType paramdynamicType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt, paramdynamicType);
  }
  
  public void replacedynamicAt(dynamicType paramdynamicType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "dynamic", paramInt, paramdynamicType);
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
  
  public mass_frameType newmass_frame() {
    return new mass_frameType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "mass_frame"));
  }
  
  public mass_frameType getmass_frameAt(int paramInt) throws Exception {
    return new mass_frameType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt));
  }
  
  public Node getStartingmass_frameCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame");
  }
  
  public Node getAdvancedmass_frameCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramNode);
  }
  
  public mass_frameType getmass_frameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new mass_frameType(paramNode);
  }
  
  public mass_frameType getmass_frame() throws Exception {
    return getmass_frameAt(0);
  }
  
  public void removemass_frameAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt);
  }
  
  public void removemass_frame() {
    removemass_frameAt(0);
  }
  
  public Node addmass_frame(mass_frameType parammass_frameType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "mass_frame", parammass_frameType);
  }
  
  public void insertmass_frameAt(mass_frameType parammass_frameType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt, parammass_frameType);
  }
  
  public void replacemass_frameAt(mass_frameType parammass_frameType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "mass_frame", paramInt, parammass_frameType);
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
    return 0;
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
  
  public shapeType newshape() {
    return new shapeType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "shape"));
  }
  
  public shapeType getshapeAt(int paramInt) throws Exception {
    return new shapeType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt));
  }
  
  public Node getStartingshapeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape");
  }
  
  public Node getAdvancedshapeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", paramNode);
  }
  
  public shapeType getshapeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new shapeType(paramNode);
  }
  
  public shapeType getshape() throws Exception {
    return getshapeAt(0);
  }
  
  public void removeshapeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt);
  }
  
  public void removeshape() {
    while (hasshape())
      removeshapeAt(0); 
  }
  
  public Node addshape(shapeType paramshapeType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "shape", paramshapeType);
  }
  
  public void insertshapeAt(shapeType paramshapeType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt, paramshapeType);
  }
  
  public void replaceshapeAt(shapeType paramshapeType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shape", paramInt, paramshapeType);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\technique_commonType3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */