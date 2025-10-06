package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_include_common extends Node {
  public fx_include_common(fx_include_common paramfx_include_common) {
    super(paramfx_include_common);
  }
  
  public fx_include_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_include_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_include_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "url"); node != null; node = getDomNextChild(0, null, "url", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_include_common");
  }
  
  public static int getsidMinCount() {
    return 1;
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
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_include_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */