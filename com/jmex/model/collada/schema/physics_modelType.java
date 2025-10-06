package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class physics_modelType extends Node {
  public physics_modelType(physics_modelType paramphysics_modelType) {
    super(paramphysics_modelType);
  }
  
  public physics_modelType(Node paramNode) {
    super(paramNode);
  }
  
  public physics_modelType(Document paramDocument) {
    super(paramDocument);
  }
  
  public physics_modelType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body", node)) {
      internalAdjustPrefix(node, true);
      (new rigid_bodyType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", node)) {
      internalAdjustPrefix(node, true);
      (new rigid_constraintType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_physics_model", node)) {
      internalAdjustPrefix(node, true);
      (new instance_physics_modelType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "physics_model");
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
  
  public static int getrigid_bodyMinCount() {
    return 0;
  }
  
  public static int getrigid_bodyMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getrigid_bodyCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body");
  }
  
  public boolean hasrigid_body() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body");
  }
  
  public rigid_bodyType newrigid_body() {
    return new rigid_bodyType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rigid_body"));
  }
  
  public rigid_bodyType getrigid_bodyAt(int paramInt) throws Exception {
    return new rigid_bodyType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body", paramInt));
  }
  
  public Node getStartingrigid_bodyCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body");
  }
  
  public Node getAdvancedrigid_bodyCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body", paramNode);
  }
  
  public rigid_bodyType getrigid_bodyValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rigid_bodyType(paramNode);
  }
  
  public rigid_bodyType getrigid_body() throws Exception {
    return getrigid_bodyAt(0);
  }
  
  public void removerigid_bodyAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_body", paramInt);
  }
  
  public void removerigid_body() {
    while (hasrigid_body())
      removerigid_bodyAt(0); 
  }
  
  public Node addrigid_body(rigid_bodyType paramrigid_bodyType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rigid_body", paramrigid_bodyType);
  }
  
  public void insertrigid_bodyAt(rigid_bodyType paramrigid_bodyType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rigid_body", paramInt, paramrigid_bodyType);
  }
  
  public void replacerigid_bodyAt(rigid_bodyType paramrigid_bodyType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rigid_body", paramInt, paramrigid_bodyType);
  }
  
  public static int getrigid_constraintMinCount() {
    return 0;
  }
  
  public static int getrigid_constraintMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getrigid_constraintCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint");
  }
  
  public boolean hasrigid_constraint() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint");
  }
  
  public rigid_constraintType newrigid_constraint() {
    return new rigid_constraintType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint"));
  }
  
  public rigid_constraintType getrigid_constraintAt(int paramInt) throws Exception {
    return new rigid_constraintType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", paramInt));
  }
  
  public Node getStartingrigid_constraintCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint");
  }
  
  public Node getAdvancedrigid_constraintCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", paramNode);
  }
  
  public rigid_constraintType getrigid_constraintValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rigid_constraintType(paramNode);
  }
  
  public rigid_constraintType getrigid_constraint() throws Exception {
    return getrigid_constraintAt(0);
  }
  
  public void removerigid_constraintAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", paramInt);
  }
  
  public void removerigid_constraint() {
    while (hasrigid_constraint())
      removerigid_constraintAt(0); 
  }
  
  public Node addrigid_constraint(rigid_constraintType paramrigid_constraintType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", paramrigid_constraintType);
  }
  
  public void insertrigid_constraintAt(rigid_constraintType paramrigid_constraintType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", paramInt, paramrigid_constraintType);
  }
  
  public void replacerigid_constraintAt(rigid_constraintType paramrigid_constraintType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rigid_constraint", paramInt, paramrigid_constraintType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\physics_modelType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */