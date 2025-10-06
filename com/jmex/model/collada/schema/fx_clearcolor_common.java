package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaInteger;
import com.jmex.xml.types.SchemaType;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_clearcolor_common extends Node {
  public fx_clearcolor_common(fx_clearcolor_common paramfx_clearcolor_common) {
    super(paramfx_clearcolor_common);
  }
  
  public fx_clearcolor_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_clearcolor_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_clearcolor_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public fx_color_common getValue() {
    return new fx_color_common(getDomNodeValue(this.domNode));
  }
  
  public void setValue(SchemaType paramSchemaType) {
    setDomNodeValue(this.domNode, paramSchemaType.toString());
  }
  
  public void assign(SchemaType paramSchemaType) {
    setValue(paramSchemaType);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(0, null, "index"); node != null; node = getDomNextChild(0, null, "index", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_clearcolor_common");
  }
  
  public static int getindexMinCount() {
    return 0;
  }
  
  public static int getindexMaxCount() {
    return 1;
  }
  
  public int getindexCount() {
    return getDomChildCount(0, null, "index");
  }
  
  public boolean hasindex() {
    return hasDomChild(0, null, "index");
  }
  
  public SchemaInteger newindex() {
    return new SchemaInteger();
  }
  
  public SchemaInteger getindexAt(int paramInt) throws Exception {
    return new SchemaInteger(getDomNodeValue(getDomChildAt(0, null, "index", paramInt)));
  }
  
  public Node getStartingindexCursor() throws Exception {
    return getDomFirstChild(0, null, "index");
  }
  
  public Node getAdvancedindexCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "index", paramNode);
  }
  
  public SchemaInteger getindexValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaInteger(getDomNodeValue(paramNode));
  }
  
  public SchemaInteger getindex() throws Exception {
    return getindexAt(0);
  }
  
  public void removeindexAt(int paramInt) {
    removeDomChildAt(0, null, "index", paramInt);
  }
  
  public void removeindex() {
    removeindexAt(0);
  }
  
  public Node addindex(SchemaInteger paramSchemaInteger) {
    return paramSchemaInteger.isNull() ? null : appendDomChild(0, null, "index", paramSchemaInteger.toString());
  }
  
  public Node addindex(String paramString) throws Exception {
    return addindex(new SchemaInteger(paramString));
  }
  
  public void insertindexAt(SchemaInteger paramSchemaInteger, int paramInt) {
    insertDomChildAt(0, null, "index", paramInt, paramSchemaInteger.toString());
  }
  
  public void insertindexAt(String paramString, int paramInt) throws Exception {
    insertindexAt(new SchemaInteger(paramString), paramInt);
  }
  
  public void replaceindexAt(SchemaInteger paramSchemaInteger, int paramInt) {
    replaceDomChildAt(0, null, "index", paramInt, paramSchemaInteger.toString());
  }
  
  public void replaceindexAt(String paramString, int paramInt) throws Exception {
    replaceindexAt(new SchemaInteger(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_clearcolor_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */