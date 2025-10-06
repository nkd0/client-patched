package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class instance_controllerType extends Node {
  public instance_controllerType(instance_controllerType paraminstance_controllerType) {
    super(paraminstance_controllerType);
  }
  
  public instance_controllerType(Node paramNode) {
    super(paramNode);
  }
  
  public instance_controllerType(Document paramDocument) {
    super(paramDocument);
  }
  
  public instance_controllerType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material", node)) {
      internalAdjustPrefix(node, true);
      (new bind_materialType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "instance_controller");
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
  
  public static int getskeletonMinCount() {
    return 0;
  }
  
  public static int getskeletonMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getskeletonCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton");
  }
  
  public boolean hasskeleton() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton");
  }
  
  public SchemaString newskeleton() {
    return new SchemaString();
  }
  
  public SchemaString getskeletonAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", paramInt)));
  }
  
  public Node getStartingskeletonCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton");
  }
  
  public Node getAdvancedskeletonCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", paramNode);
  }
  
  public SchemaString getskeletonValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getskeleton() throws Exception {
    return getskeletonAt(0);
  }
  
  public void removeskeletonAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", paramInt);
  }
  
  public void removeskeleton() {
    while (hasskeleton())
      removeskeletonAt(0); 
  }
  
  public Node addskeleton(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", paramSchemaString.toString());
  }
  
  public Node addskeleton(String paramString) throws Exception {
    return addskeleton(new SchemaString(paramString));
  }
  
  public void insertskeletonAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", paramInt, paramSchemaString.toString());
  }
  
  public void insertskeletonAt(String paramString, int paramInt) throws Exception {
    insertskeletonAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceskeletonAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skeleton", paramInt, paramSchemaString.toString());
  }
  
  public void replaceskeletonAt(String paramString, int paramInt) throws Exception {
    replaceskeletonAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getbind_materialMinCount() {
    return 0;
  }
  
  public static int getbind_materialMaxCount() {
    return 1;
  }
  
  public int getbind_materialCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material");
  }
  
  public boolean hasbind_material() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material");
  }
  
  public bind_materialType newbind_material() {
    return new bind_materialType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "bind_material"));
  }
  
  public bind_materialType getbind_materialAt(int paramInt) throws Exception {
    return new bind_materialType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material", paramInt));
  }
  
  public Node getStartingbind_materialCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material");
  }
  
  public Node getAdvancedbind_materialCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material", paramNode);
  }
  
  public bind_materialType getbind_materialValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bind_materialType(paramNode);
  }
  
  public bind_materialType getbind_material() throws Exception {
    return getbind_materialAt(0);
  }
  
  public void removebind_materialAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_material", paramInt);
  }
  
  public void removebind_material() {
    removebind_materialAt(0);
  }
  
  public Node addbind_material(bind_materialType parambind_materialType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "bind_material", parambind_materialType);
  }
  
  public void insertbind_materialAt(bind_materialType parambind_materialType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind_material", paramInt, parambind_materialType);
  }
  
  public void replacebind_materialAt(bind_materialType parambind_materialType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind_material", paramInt, parambind_materialType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\instance_controllerType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */