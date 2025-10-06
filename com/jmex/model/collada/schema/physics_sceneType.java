package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class physics_sceneType extends Node {
  public physics_sceneType(physics_sceneType paramphysics_sceneType) {
    super(paramphysics_sceneType);
  }
  
  public physics_sceneType(Node paramNode) {
    super(paramNode);
  }
  
  public physics_sceneType(Document paramDocument) {
    super(paramDocument);
  }
  
  public physics_sceneType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", node)) {
      internalAdjustPrefix(node, true);
      (new instance_physics_modelType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", node)) {
      internalAdjustPrefix(node, true);
      (new technique_commonType6(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", node)) {
      internalAdjustPrefix(node, true);
      (new techniqueType5(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "physics_scene");
  }
  
  public static int getidMinCount() {
    return 0;
  }
  
  public static int getidMaxCount() {
    return 1;
  }
  
  public int getidCount() {
    return getDomChildCount(0, null, "id");
  }
  
  public boolean hasid() {
    return hasDomChild(0, null, "id");
  }
  
  public SchemaID newid() {
    return new SchemaID();
  }
  
  public SchemaID getidAt(int paramInt) throws Exception {
    return new SchemaID(getDomNodeValue(getDomChildAt(0, null, "id", paramInt)));
  }
  
  public Node getStartingidCursor() throws Exception {
    return getDomFirstChild(0, null, "id");
  }
  
  public Node getAdvancedidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "id", paramNode);
  }
  
  public SchemaID getidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaID(getDomNodeValue(paramNode));
  }
  
  public SchemaID getid() throws Exception {
    return getidAt(0);
  }
  
  public void removeidAt(int paramInt) {
    removeDomChildAt(0, null, "id", paramInt);
  }
  
  public void removeid() {
    removeidAt(0);
  }
  
  public Node addid(SchemaID paramSchemaID) {
    return paramSchemaID.isNull() ? null : appendDomChild(0, null, "id", paramSchemaID.toString());
  }
  
  public Node addid(String paramString) throws Exception {
    return addid(new SchemaID(paramString));
  }
  
  public void insertidAt(SchemaID paramSchemaID, int paramInt) {
    insertDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void insertidAt(String paramString, int paramInt) throws Exception {
    insertidAt(new SchemaID(paramString), paramInt);
  }
  
  public void replaceidAt(SchemaID paramSchemaID, int paramInt) {
    replaceDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void replaceidAt(String paramString, int paramInt) throws Exception {
    replaceidAt(new SchemaID(paramString), paramInt);
  }
  
  public static int getnameMinCount() {
    return 0;
  }
  
  public static int getnameMaxCount() {
    return 1;
  }
  
  public int getnameCount() {
    return getDomChildCount(0, null, "name");
  }
  
  public boolean hasname() {
    return hasDomChild(0, null, "name");
  }
  
  public SchemaNCName newname() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getnameAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "name", paramInt)));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(0, null, "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "name", paramNode);
  }
  
  public SchemaNCName getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(0, null, "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "name", paramSchemaNCName.toString());
  }
  
  public Node addname(String paramString) throws Exception {
    return addname(new SchemaNCName(paramString));
  }
  
  public void insertnameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertnameAt(String paramString, int paramInt) throws Exception {
    insertnameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacenameAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "name", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacenameAt(String paramString, int paramInt) throws Exception {
    replacenameAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int getassetMinCount() {
    return 0;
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
  
  public static int getinstance_force_fieldMinCount() {
    return 0;
  }
  
  public static int getinstance_force_fieldMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_force_fieldCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field");
  }
  
  public boolean hasinstance_force_field() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field");
  }
  
  public InstanceWithExtra newinstance_force_field() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_force_field"));
  }
  
  public InstanceWithExtra getinstance_force_fieldAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", paramInt));
  }
  
  public Node getStartinginstance_force_fieldCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field");
  }
  
  public Node getAdvancedinstance_force_fieldCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", paramNode);
  }
  
  public InstanceWithExtra getinstance_force_fieldValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_force_field() throws Exception {
    return getinstance_force_fieldAt(0);
  }
  
  public void removeinstance_force_fieldAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", paramInt);
  }
  
  public void removeinstance_force_field() {
    while (hasinstance_force_field())
      removeinstance_force_fieldAt(0); 
  }
  
  public Node addinstance_force_field(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", paramInstanceWithExtra);
  }
  
  public void insertinstance_force_fieldAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_force_fieldAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", paramInt, paramInstanceWithExtra);
  }
  
  public static int getinstance_physics_modelMinCount() {
    return 0;
  }
  
  public static int getinstance_physics_modelMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_physics_modelCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model");
  }
  
  public boolean hasinstance_physics_model() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model");
  }
  
  public instance_physics_modelType newinstance_physics_model() {
    return new instance_physics_modelType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model"));
  }
  
  public instance_physics_modelType getinstance_physics_modelAt(int paramInt) throws Exception {
    return new instance_physics_modelType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", paramInt));
  }
  
  public Node getStartinginstance_physics_modelCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model");
  }
  
  public Node getAdvancedinstance_physics_modelCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", paramNode);
  }
  
  public instance_physics_modelType getinstance_physics_modelValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_physics_modelType(paramNode);
  }
  
  public instance_physics_modelType getinstance_physics_model() throws Exception {
    return getinstance_physics_modelAt(0);
  }
  
  public void removeinstance_physics_modelAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", paramInt);
  }
  
  public void removeinstance_physics_model() {
    while (hasinstance_physics_model())
      removeinstance_physics_modelAt(0); 
  }
  
  public Node addinstance_physics_model(instance_physics_modelType paraminstance_physics_modelType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", paraminstance_physics_modelType);
  }
  
  public void insertinstance_physics_modelAt(instance_physics_modelType paraminstance_physics_modelType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", paramInt, paraminstance_physics_modelType);
  }
  
  public void replaceinstance_physics_modelAt(instance_physics_modelType paraminstance_physics_modelType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", paramInt, paraminstance_physics_modelType);
  }
  
  public static int gettechnique_commonMinCount() {
    return 1;
  }
  
  public static int gettechnique_commonMaxCount() {
    return 1;
  }
  
  public int gettechnique_commonCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public boolean hastechnique_common() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public technique_commonType6 newtechnique_common() {
    return new technique_commonType6(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique_common"));
  }
  
  public technique_commonType6 gettechnique_commonAt(int paramInt) throws Exception {
    return new technique_commonType6(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt));
  }
  
  public Node getStartingtechnique_commonCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public Node getAdvancedtechnique_commonCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramNode);
  }
  
  public technique_commonType6 gettechnique_commonValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new technique_commonType6(paramNode);
  }
  
  public technique_commonType6 gettechnique_common() throws Exception {
    return gettechnique_commonAt(0);
  }
  
  public void removetechnique_commonAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt);
  }
  
  public void removetechnique_common() {
    removetechnique_commonAt(0);
  }
  
  public Node addtechnique_common(technique_commonType6 paramtechnique_commonType6) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramtechnique_commonType6);
  }
  
  public void inserttechnique_commonAt(technique_commonType6 paramtechnique_commonType6, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType6);
  }
  
  public void replacetechnique_commonAt(technique_commonType6 paramtechnique_commonType6, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType6);
  }
  
  public static int gettechniqueMinCount() {
    return 0;
  }
  
  public static int gettechniqueMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int gettechniqueCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public boolean hastechnique() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public techniqueType5 newtechnique() {
    return new techniqueType5(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique"));
  }
  
  public techniqueType5 gettechniqueAt(int paramInt) throws Exception {
    return new techniqueType5(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt));
  }
  
  public Node getStartingtechniqueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public Node getAdvancedtechniqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramNode);
  }
  
  public techniqueType5 gettechniqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new techniqueType5(paramNode);
  }
  
  public techniqueType5 gettechnique() throws Exception {
    return gettechniqueAt(0);
  }
  
  public void removetechniqueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt);
  }
  
  public void removetechnique() {
    while (hastechnique())
      removetechniqueAt(0); 
  }
  
  public Node addtechnique(techniqueType5 paramtechniqueType5) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique", paramtechniqueType5);
  }
  
  public void inserttechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
  }
  
  public void replacetechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\physics_sceneType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */