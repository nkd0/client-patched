package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class instance_physics_modelType extends Node {
  public instance_physics_modelType(instance_physics_modelType paraminstance_physics_modelType) {
    super(paraminstance_physics_modelType);
  }
  
  public instance_physics_modelType(Node paramNode) {
    super(paramNode);
  }
  
  public instance_physics_modelType(Document paramDocument) {
    super(paramDocument);
  }
  
  public instance_physics_modelType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "url"); node != null; node = getDomNextChild(0, null, "url", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "parent"); node != null; node = getDomNextChild(0, null, "parent", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_force_field", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", node)) {
      internalAdjustPrefix(node, true);
      (new instance_rigid_bodyType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", node)) {
      internalAdjustPrefix(node, true);
      (new instance_rigid_constraintType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "instance_physics_model");
  }
  
  public static int geturlMinCount() {
    return 1;
  }
  
  public static int geturlMaxCount() {
    return 1;
  }
  
  public int geturlCount() {
    return getDomChildCount(0, null, "url");
  }
  
  public boolean hasurl() {
    return hasDomChild(0, null, "url");
  }
  
  public SchemaString newurl() {
    return new SchemaString();
  }
  
  public SchemaString geturlAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "url", paramInt)));
  }
  
  public Node getStartingurlCursor() throws Exception {
    return getDomFirstChild(0, null, "url");
  }
  
  public Node getAdvancedurlCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "url", paramNode);
  }
  
  public SchemaString geturlValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString geturl() throws Exception {
    return geturlAt(0);
  }
  
  public void removeurlAt(int paramInt) {
    removeDomChildAt(0, null, "url", paramInt);
  }
  
  public void removeurl() {
    removeurlAt(0);
  }
  
  public Node addurl(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "url", paramSchemaString.toString());
  }
  
  public Node addurl(String paramString) throws Exception {
    return addurl(new SchemaString(paramString));
  }
  
  public void inserturlAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "url", paramInt, paramSchemaString.toString());
  }
  
  public void inserturlAt(String paramString, int paramInt) throws Exception {
    inserturlAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceurlAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "url", paramInt, paramSchemaString.toString());
  }
  
  public void replaceurlAt(String paramString, int paramInt) throws Exception {
    replaceurlAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getsidMinCount() {
    return 0;
  }
  
  public static int getsidMaxCount() {
    return 1;
  }
  
  public int getsidCount() {
    return getDomChildCount(0, null, "sid");
  }
  
  public boolean hassid() {
    return hasDomChild(0, null, "sid");
  }
  
  public SchemaNCName newsid() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsidAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "sid", paramInt)));
  }
  
  public Node getStartingsidCursor() throws Exception {
    return getDomFirstChild(0, null, "sid");
  }
  
  public Node getAdvancedsidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "sid", paramNode);
  }
  
  public SchemaNCName getsidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsid() throws Exception {
    return getsidAt(0);
  }
  
  public void removesidAt(int paramInt) {
    removeDomChildAt(0, null, "sid", paramInt);
  }
  
  public void removesid() {
    removesidAt(0);
  }
  
  public Node addsid(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "sid", paramSchemaNCName.toString());
  }
  
  public Node addsid(String paramString) throws Exception {
    return addsid(new SchemaNCName(paramString));
  }
  
  public void insertsidAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "sid", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsidAt(String paramString, int paramInt) throws Exception {
    insertsidAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesidAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "sid", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesidAt(String paramString, int paramInt) throws Exception {
    replacesidAt(new SchemaNCName(paramString), paramInt);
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
  
  public static int getparentMinCount() {
    return 0;
  }
  
  public static int getparentMaxCount() {
    return 1;
  }
  
  public int getparentCount() {
    return getDomChildCount(0, null, "parent");
  }
  
  public boolean hasparent() {
    return hasDomChild(0, null, "parent");
  }
  
  public SchemaString newparent() {
    return new SchemaString();
  }
  
  public SchemaString getparentAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "parent", paramInt)));
  }
  
  public Node getStartingparentCursor() throws Exception {
    return getDomFirstChild(0, null, "parent");
  }
  
  public Node getAdvancedparentCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "parent", paramNode);
  }
  
  public SchemaString getparentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getparent() throws Exception {
    return getparentAt(0);
  }
  
  public void removeparentAt(int paramInt) {
    removeDomChildAt(0, null, "parent", paramInt);
  }
  
  public void removeparent() {
    removeparentAt(0);
  }
  
  public Node addparent(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "parent", paramSchemaString.toString());
  }
  
  public Node addparent(String paramString) throws Exception {
    return addparent(new SchemaString(paramString));
  }
  
  public void insertparentAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "parent", paramInt, paramSchemaString.toString());
  }
  
  public void insertparentAt(String paramString, int paramInt) throws Exception {
    insertparentAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceparentAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "parent", paramInt, paramSchemaString.toString());
  }
  
  public void replaceparentAt(String paramString, int paramInt) throws Exception {
    replaceparentAt(new SchemaString(paramString), paramInt);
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
  
  public static int getinstance_rigid_bodyMinCount() {
    return 0;
  }
  
  public static int getinstance_rigid_bodyMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_rigid_bodyCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body");
  }
  
  public boolean hasinstance_rigid_body() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body");
  }
  
  public instance_rigid_bodyType newinstance_rigid_body() {
    return new instance_rigid_bodyType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body"));
  }
  
  public instance_rigid_bodyType getinstance_rigid_bodyAt(int paramInt) throws Exception {
    return new instance_rigid_bodyType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", paramInt));
  }
  
  public Node getStartinginstance_rigid_bodyCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body");
  }
  
  public Node getAdvancedinstance_rigid_bodyCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", paramNode);
  }
  
  public instance_rigid_bodyType getinstance_rigid_bodyValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_rigid_bodyType(paramNode);
  }
  
  public instance_rigid_bodyType getinstance_rigid_body() throws Exception {
    return getinstance_rigid_bodyAt(0);
  }
  
  public void removeinstance_rigid_bodyAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", paramInt);
  }
  
  public void removeinstance_rigid_body() {
    while (hasinstance_rigid_body())
      removeinstance_rigid_bodyAt(0); 
  }
  
  public Node addinstance_rigid_body(instance_rigid_bodyType paraminstance_rigid_bodyType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", paraminstance_rigid_bodyType);
  }
  
  public void insertinstance_rigid_bodyAt(instance_rigid_bodyType paraminstance_rigid_bodyType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", paramInt, paraminstance_rigid_bodyType);
  }
  
  public void replaceinstance_rigid_bodyAt(instance_rigid_bodyType paraminstance_rigid_bodyType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_body", paramInt, paraminstance_rigid_bodyType);
  }
  
  public static int getinstance_rigid_constraintMinCount() {
    return 0;
  }
  
  public static int getinstance_rigid_constraintMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_rigid_constraintCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint");
  }
  
  public boolean hasinstance_rigid_constraint() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint");
  }
  
  public instance_rigid_constraintType newinstance_rigid_constraint() {
    return new instance_rigid_constraintType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint"));
  }
  
  public instance_rigid_constraintType getinstance_rigid_constraintAt(int paramInt) throws Exception {
    return new instance_rigid_constraintType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", paramInt));
  }
  
  public Node getStartinginstance_rigid_constraintCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint");
  }
  
  public Node getAdvancedinstance_rigid_constraintCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", paramNode);
  }
  
  public instance_rigid_constraintType getinstance_rigid_constraintValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_rigid_constraintType(paramNode);
  }
  
  public instance_rigid_constraintType getinstance_rigid_constraint() throws Exception {
    return getinstance_rigid_constraintAt(0);
  }
  
  public void removeinstance_rigid_constraintAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", paramInt);
  }
  
  public void removeinstance_rigid_constraint() {
    while (hasinstance_rigid_constraint())
      removeinstance_rigid_constraintAt(0); 
  }
  
  public Node addinstance_rigid_constraint(instance_rigid_constraintType paraminstance_rigid_constraintType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", paraminstance_rigid_constraintType);
  }
  
  public void insertinstance_rigid_constraintAt(instance_rigid_constraintType paraminstance_rigid_constraintType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", paramInt, paraminstance_rigid_constraintType);
  }
  
  public void replaceinstance_rigid_constraintAt(instance_rigid_constraintType paraminstance_rigid_constraintType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_rigid_constraint", paramInt, paraminstance_rigid_constraintType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\instance_physics_modelType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */