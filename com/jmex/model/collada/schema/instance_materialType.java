package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class instance_materialType extends Node {
  public instance_materialType(instance_materialType paraminstance_materialType) {
    super(paraminstance_materialType);
  }
  
  public instance_materialType(Node paramNode) {
    super(paramNode);
  }
  
  public instance_materialType(Document paramDocument) {
    super(paramDocument);
  }
  
  public instance_materialType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "symbol"); node != null; node = getDomNextChild(0, null, "symbol", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "target"); node != null; node = getDomNextChild(0, null, "target", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", node)) {
      internalAdjustPrefix(node, true);
      (new bindType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", node)) {
      internalAdjustPrefix(node, true);
      (new bind_vertex_inputType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "instance_material");
  }
  
  public static int getsymbolMinCount() {
    return 1;
  }
  
  public static int getsymbolMaxCount() {
    return 1;
  }
  
  public int getsymbolCount() {
    return getDomChildCount(0, null, "symbol");
  }
  
  public boolean hassymbol() {
    return hasDomChild(0, null, "symbol");
  }
  
  public SchemaNCName newsymbol() {
    return new SchemaNCName();
  }
  
  public SchemaNCName getsymbolAt(int paramInt) throws Exception {
    return new SchemaNCName(getDomNodeValue(getDomChildAt(0, null, "symbol", paramInt)));
  }
  
  public Node getStartingsymbolCursor() throws Exception {
    return getDomFirstChild(0, null, "symbol");
  }
  
  public Node getAdvancedsymbolCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "symbol", paramNode);
  }
  
  public SchemaNCName getsymbolValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNCName(getDomNodeValue(paramNode));
  }
  
  public SchemaNCName getsymbol() throws Exception {
    return getsymbolAt(0);
  }
  
  public void removesymbolAt(int paramInt) {
    removeDomChildAt(0, null, "symbol", paramInt);
  }
  
  public void removesymbol() {
    removesymbolAt(0);
  }
  
  public Node addsymbol(SchemaNCName paramSchemaNCName) {
    return paramSchemaNCName.isNull() ? null : appendDomChild(0, null, "symbol", paramSchemaNCName.toString());
  }
  
  public Node addsymbol(String paramString) throws Exception {
    return addsymbol(new SchemaNCName(paramString));
  }
  
  public void insertsymbolAt(SchemaNCName paramSchemaNCName, int paramInt) {
    insertDomChildAt(0, null, "symbol", paramInt, paramSchemaNCName.toString());
  }
  
  public void insertsymbolAt(String paramString, int paramInt) throws Exception {
    insertsymbolAt(new SchemaNCName(paramString), paramInt);
  }
  
  public void replacesymbolAt(SchemaNCName paramSchemaNCName, int paramInt) {
    replaceDomChildAt(0, null, "symbol", paramInt, paramSchemaNCName.toString());
  }
  
  public void replacesymbolAt(String paramString, int paramInt) throws Exception {
    replacesymbolAt(new SchemaNCName(paramString), paramInt);
  }
  
  public static int gettargetMinCount() {
    return 1;
  }
  
  public static int gettargetMaxCount() {
    return 1;
  }
  
  public int gettargetCount() {
    return getDomChildCount(0, null, "target");
  }
  
  public boolean hastarget() {
    return hasDomChild(0, null, "target");
  }
  
  public SchemaString newtarget() {
    return new SchemaString();
  }
  
  public SchemaString gettargetAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(0, null, "target", paramInt)));
  }
  
  public Node getStartingtargetCursor() throws Exception {
    return getDomFirstChild(0, null, "target");
  }
  
  public Node getAdvancedtargetCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "target", paramNode);
  }
  
  public SchemaString gettargetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString gettarget() throws Exception {
    return gettargetAt(0);
  }
  
  public void removetargetAt(int paramInt) {
    removeDomChildAt(0, null, "target", paramInt);
  }
  
  public void removetarget() {
    removetargetAt(0);
  }
  
  public Node addtarget(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(0, null, "target", paramSchemaString.toString());
  }
  
  public Node addtarget(String paramString) throws Exception {
    return addtarget(new SchemaString(paramString));
  }
  
  public void inserttargetAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(0, null, "target", paramInt, paramSchemaString.toString());
  }
  
  public void inserttargetAt(String paramString, int paramInt) throws Exception {
    inserttargetAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacetargetAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(0, null, "target", paramInt, paramSchemaString.toString());
  }
  
  public void replacetargetAt(String paramString, int paramInt) throws Exception {
    replacetargetAt(new SchemaString(paramString), paramInt);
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
  
  public static int getbindMinCount() {
    return 0;
  }
  
  public static int getbindMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getbindCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bind");
  }
  
  public boolean hasbind() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind");
  }
  
  public bindType newbind() {
    return new bindType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "bind"));
  }
  
  public bindType getbindAt(int paramInt) throws Exception {
    return new bindType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt));
  }
  
  public Node getStartingbindCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind");
  }
  
  public Node getAdvancedbindCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", paramNode);
  }
  
  public bindType getbindValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bindType(paramNode);
  }
  
  public bindType getbind() throws Exception {
    return getbindAt(0);
  }
  
  public void removebindAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt);
  }
  
  public void removebind() {
    while (hasbind())
      removebindAt(0); 
  }
  
  public Node addbind(bindType parambindType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "bind", parambindType);
  }
  
  public void insertbindAt(bindType parambindType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt, parambindType);
  }
  
  public void replacebindAt(bindType parambindType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt, parambindType);
  }
  
  public static int getbind_vertex_inputMinCount() {
    return 0;
  }
  
  public static int getbind_vertex_inputMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getbind_vertex_inputCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input");
  }
  
  public boolean hasbind_vertex_input() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input");
  }
  
  public bind_vertex_inputType newbind_vertex_input() {
    return new bind_vertex_inputType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input"));
  }
  
  public bind_vertex_inputType getbind_vertex_inputAt(int paramInt) throws Exception {
    return new bind_vertex_inputType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", paramInt));
  }
  
  public Node getStartingbind_vertex_inputCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input");
  }
  
  public Node getAdvancedbind_vertex_inputCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", paramNode);
  }
  
  public bind_vertex_inputType getbind_vertex_inputValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bind_vertex_inputType(paramNode);
  }
  
  public bind_vertex_inputType getbind_vertex_input() throws Exception {
    return getbind_vertex_inputAt(0);
  }
  
  public void removebind_vertex_inputAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", paramInt);
  }
  
  public void removebind_vertex_input() {
    while (hasbind_vertex_input())
      removebind_vertex_inputAt(0); 
  }
  
  public Node addbind_vertex_input(bind_vertex_inputType parambind_vertex_inputType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", parambind_vertex_inputType);
  }
  
  public void insertbind_vertex_inputAt(bind_vertex_inputType parambind_vertex_inputType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", paramInt, parambind_vertex_inputType);
  }
  
  public void replacebind_vertex_inputAt(bind_vertex_inputType parambind_vertex_inputType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind_vertex_input", paramInt, parambind_vertex_inputType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\instance_materialType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */