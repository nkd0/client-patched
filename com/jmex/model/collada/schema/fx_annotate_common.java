package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_annotate_common extends Node {
  public fx_annotate_common(fx_annotate_common paramfx_annotate_common) {
    super(paramfx_annotate_common);
  }
  
  public fx_annotate_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_annotate_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_annotate_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "string"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "string", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_annotate_common");
  }
  
  public static int getnameMinCount() {
    return 1;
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
  
  public static int getboolMinCount() {
    return 1;
  }
  
  public static int getboolMaxCount() {
    return 1;
  }
  
  public int getboolCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public boolean hasbool() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public bool newbool() {
    return new bool();
  }
  
  public bool getboolAt(int paramInt) throws Exception {
    return new bool(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt)));
  }
  
  public Node getStartingboolCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool");
  }
  
  public Node getAdvancedboolCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramNode);
  }
  
  public bool getboolValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool(getDomNodeValue(paramNode));
  }
  
  public bool getbool() throws Exception {
    return getboolAt(0);
  }
  
  public void removeboolAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt);
  }
  
  public void removebool() {
    removeboolAt(0);
  }
  
  public Node addbool(bool parambool) {
    return parambool.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", parambool.toString());
  }
  
  public Node addbool(String paramString) throws Exception {
    return addbool(new bool(paramString));
  }
  
  public void insertboolAt(bool parambool, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt, parambool.toString());
  }
  
  public void insertboolAt(String paramString, int paramInt) throws Exception {
    insertboolAt(new bool(paramString), paramInt);
  }
  
  public void replaceboolAt(bool parambool, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool", paramInt, parambool.toString());
  }
  
  public void replaceboolAt(String paramString, int paramInt) throws Exception {
    replaceboolAt(new bool(paramString), paramInt);
  }
  
  public static int getbool2MinCount() {
    return 1;
  }
  
  public static int getbool2MaxCount() {
    return 1;
  }
  
  public int getbool2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public boolean hasbool2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public bool2 newbool2() {
    return new bool2();
  }
  
  public bool2 getbool2At(int paramInt) throws Exception {
    return new bool2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt)));
  }
  
  public Node getStartingbool2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2");
  }
  
  public Node getAdvancedbool2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramNode);
  }
  
  public bool2 getbool2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool2(getDomNodeValue(paramNode));
  }
  
  public bool2 getbool2() throws Exception {
    return getbool2At(0);
  }
  
  public void removebool2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt);
  }
  
  public void removebool2() {
    removebool2At(0);
  }
  
  public Node addbool2(bool2 parambool2) {
    return parambool2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", parambool2.toString());
  }
  
  public Node addbool2(String paramString) throws Exception {
    return addbool2(new bool2(paramString));
  }
  
  public void insertbool2At(bool2 parambool2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt, parambool2.toString());
  }
  
  public void insertbool2At(String paramString, int paramInt) throws Exception {
    insertbool2At(new bool2(paramString), paramInt);
  }
  
  public void replacebool2At(bool2 parambool2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool2", paramInt, parambool2.toString());
  }
  
  public void replacebool2At(String paramString, int paramInt) throws Exception {
    replacebool2At(new bool2(paramString), paramInt);
  }
  
  public static int getbool3MinCount() {
    return 1;
  }
  
  public static int getbool3MaxCount() {
    return 1;
  }
  
  public int getbool3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public boolean hasbool3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public bool3 newbool3() {
    return new bool3();
  }
  
  public bool3 getbool3At(int paramInt) throws Exception {
    return new bool3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt)));
  }
  
  public Node getStartingbool3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3");
  }
  
  public Node getAdvancedbool3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramNode);
  }
  
  public bool3 getbool3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool3(getDomNodeValue(paramNode));
  }
  
  public bool3 getbool3() throws Exception {
    return getbool3At(0);
  }
  
  public void removebool3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt);
  }
  
  public void removebool3() {
    removebool3At(0);
  }
  
  public Node addbool3(bool3 parambool3) {
    return parambool3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", parambool3.toString());
  }
  
  public Node addbool3(String paramString) throws Exception {
    return addbool3(new bool3(paramString));
  }
  
  public void insertbool3At(bool3 parambool3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt, parambool3.toString());
  }
  
  public void insertbool3At(String paramString, int paramInt) throws Exception {
    insertbool3At(new bool3(paramString), paramInt);
  }
  
  public void replacebool3At(bool3 parambool3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool3", paramInt, parambool3.toString());
  }
  
  public void replacebool3At(String paramString, int paramInt) throws Exception {
    replacebool3At(new bool3(paramString), paramInt);
  }
  
  public static int getbool4MinCount() {
    return 1;
  }
  
  public static int getbool4MaxCount() {
    return 1;
  }
  
  public int getbool4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public boolean hasbool4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public bool4 newbool4() {
    return new bool4();
  }
  
  public bool4 getbool4At(int paramInt) throws Exception {
    return new bool4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt)));
  }
  
  public Node getStartingbool4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4");
  }
  
  public Node getAdvancedbool4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramNode);
  }
  
  public bool4 getbool4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bool4(getDomNodeValue(paramNode));
  }
  
  public bool4 getbool4() throws Exception {
    return getbool4At(0);
  }
  
  public void removebool4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt);
  }
  
  public void removebool4() {
    removebool4At(0);
  }
  
  public Node addbool4(bool4 parambool4) {
    return parambool4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", parambool4.toString());
  }
  
  public Node addbool4(String paramString) throws Exception {
    return addbool4(new bool4(paramString));
  }
  
  public void insertbool4At(bool4 parambool4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt, parambool4.toString());
  }
  
  public void insertbool4At(String paramString, int paramInt) throws Exception {
    insertbool4At(new bool4(paramString), paramInt);
  }
  
  public void replacebool4At(bool4 parambool4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bool4", paramInt, parambool4.toString());
  }
  
  public void replacebool4At(String paramString, int paramInt) throws Exception {
    replacebool4At(new bool4(paramString), paramInt);
  }
  
  public static int getint2MinCount() {
    return 1;
  }
  
  public static int getint2MaxCount() {
    return 1;
  }
  
  public int getint2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public boolean hasint2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public int2 newint2() {
    return new int2();
  }
  
  public int2 getint2At(int paramInt) throws Exception {
    return new int2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt)));
  }
  
  public Node getStartingint2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int");
  }
  
  public Node getAdvancedint2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramNode);
  }
  
  public int2 getint2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int2(getDomNodeValue(paramNode));
  }
  
  public int2 getint2() throws Exception {
    return getint2At(0);
  }
  
  public void removeint2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt);
  }
  
  public void removeint2() {
    removeint2At(0);
  }
  
  public Node addint2(int2 paramint2) {
    return paramint2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramint2.toString());
  }
  
  public Node addint2(String paramString) throws Exception {
    return addint2(new int2(paramString));
  }
  
  public void insertint2At(int2 paramint2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt, paramint2.toString());
  }
  
  public void insertint2At(String paramString, int paramInt) throws Exception {
    insertint2At(new int2(paramString), paramInt);
  }
  
  public void replaceint2At(int2 paramint2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int", paramInt, paramint2.toString());
  }
  
  public void replaceint2At(String paramString, int paramInt) throws Exception {
    replaceint2At(new int2(paramString), paramInt);
  }
  
  public static int getint22MinCount() {
    return 1;
  }
  
  public static int getint22MaxCount() {
    return 1;
  }
  
  public int getint22Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public boolean hasint22() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public int22 newint22() {
    return new int22();
  }
  
  public int22 getint22At(int paramInt) throws Exception {
    return new int22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt)));
  }
  
  public Node getStartingint22Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2");
  }
  
  public Node getAdvancedint22Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramNode);
  }
  
  public int22 getint22ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int22(getDomNodeValue(paramNode));
  }
  
  public int22 getint22() throws Exception {
    return getint22At(0);
  }
  
  public void removeint22At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt);
  }
  
  public void removeint22() {
    removeint22At(0);
  }
  
  public Node addint22(int22 paramint22) {
    return paramint22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramint22.toString());
  }
  
  public Node addint22(String paramString) throws Exception {
    return addint22(new int22(paramString));
  }
  
  public void insertint22At(int22 paramint22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt, paramint22.toString());
  }
  
  public void insertint22At(String paramString, int paramInt) throws Exception {
    insertint22At(new int22(paramString), paramInt);
  }
  
  public void replaceint22At(int22 paramint22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int2", paramInt, paramint22.toString());
  }
  
  public void replaceint22At(String paramString, int paramInt) throws Exception {
    replaceint22At(new int22(paramString), paramInt);
  }
  
  public static int getint3MinCount() {
    return 1;
  }
  
  public static int getint3MaxCount() {
    return 1;
  }
  
  public int getint3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public boolean hasint3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public int3 newint3() {
    return new int3();
  }
  
  public int3 getint3At(int paramInt) throws Exception {
    return new int3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt)));
  }
  
  public Node getStartingint3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3");
  }
  
  public Node getAdvancedint3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramNode);
  }
  
  public int3 getint3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int3(getDomNodeValue(paramNode));
  }
  
  public int3 getint3() throws Exception {
    return getint3At(0);
  }
  
  public void removeint3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt);
  }
  
  public void removeint3() {
    removeint3At(0);
  }
  
  public Node addint3(int3 paramint3) {
    return paramint3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramint3.toString());
  }
  
  public Node addint3(String paramString) throws Exception {
    return addint3(new int3(paramString));
  }
  
  public void insertint3At(int3 paramint3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt, paramint3.toString());
  }
  
  public void insertint3At(String paramString, int paramInt) throws Exception {
    insertint3At(new int3(paramString), paramInt);
  }
  
  public void replaceint3At(int3 paramint3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int3", paramInt, paramint3.toString());
  }
  
  public void replaceint3At(String paramString, int paramInt) throws Exception {
    replaceint3At(new int3(paramString), paramInt);
  }
  
  public static int getint4MinCount() {
    return 1;
  }
  
  public static int getint4MaxCount() {
    return 1;
  }
  
  public int getint4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public boolean hasint4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public int4 newint4() {
    return new int4();
  }
  
  public int4 getint4At(int paramInt) throws Exception {
    return new int4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt)));
  }
  
  public Node getStartingint4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4");
  }
  
  public Node getAdvancedint4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramNode);
  }
  
  public int4 getint4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new int4(getDomNodeValue(paramNode));
  }
  
  public int4 getint4() throws Exception {
    return getint4At(0);
  }
  
  public void removeint4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt);
  }
  
  public void removeint4() {
    removeint4At(0);
  }
  
  public Node addint4(int4 paramint4) {
    return paramint4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramint4.toString());
  }
  
  public Node addint4(String paramString) throws Exception {
    return addint4(new int4(paramString));
  }
  
  public void insertint4At(int4 paramint4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt, paramint4.toString());
  }
  
  public void insertint4At(String paramString, int paramInt) throws Exception {
    insertint4At(new int4(paramString), paramInt);
  }
  
  public void replaceint4At(int4 paramint4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "int4", paramInt, paramint4.toString());
  }
  
  public void replaceint4At(String paramString, int paramInt) throws Exception {
    replaceint4At(new int4(paramString), paramInt);
  }
  
  public static int getfloat2MinCount() {
    return 1;
  }
  
  public static int getfloat2MaxCount() {
    return 1;
  }
  
  public int getfloat2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public boolean hasfloat2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public float2 newfloat2() {
    return new float2();
  }
  
  public float2 getfloat2At(int paramInt) throws Exception {
    return new float2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt)));
  }
  
  public Node getStartingfloat2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float");
  }
  
  public Node getAdvancedfloat2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramNode);
  }
  
  public float2 getfloat2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2(getDomNodeValue(paramNode));
  }
  
  public float2 getfloat2() throws Exception {
    return getfloat2At(0);
  }
  
  public void removefloat2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt);
  }
  
  public void removefloat2() {
    removefloat2At(0);
  }
  
  public Node addfloat2(float2 paramfloat2) {
    return paramfloat2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramfloat2.toString());
  }
  
  public Node addfloat2(String paramString) throws Exception {
    return addfloat2(new float2(paramString));
  }
  
  public void insertfloat2At(float2 paramfloat2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramfloat2.toString());
  }
  
  public void insertfloat2At(String paramString, int paramInt) throws Exception {
    insertfloat2At(new float2(paramString), paramInt);
  }
  
  public void replacefloat2At(float2 paramfloat2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float", paramInt, paramfloat2.toString());
  }
  
  public void replacefloat2At(String paramString, int paramInt) throws Exception {
    replacefloat2At(new float2(paramString), paramInt);
  }
  
  public static int getfloat22MinCount() {
    return 1;
  }
  
  public static int getfloat22MaxCount() {
    return 1;
  }
  
  public int getfloat22Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public boolean hasfloat22() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public float22 newfloat22() {
    return new float22();
  }
  
  public float22 getfloat22At(int paramInt) throws Exception {
    return new float22(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt)));
  }
  
  public Node getStartingfloat22Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2");
  }
  
  public Node getAdvancedfloat22Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramNode);
  }
  
  public float22 getfloat22ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float22(getDomNodeValue(paramNode));
  }
  
  public float22 getfloat22() throws Exception {
    return getfloat22At(0);
  }
  
  public void removefloat22At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt);
  }
  
  public void removefloat22() {
    removefloat22At(0);
  }
  
  public Node addfloat22(float22 paramfloat22) {
    return paramfloat22.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramfloat22.toString());
  }
  
  public Node addfloat22(String paramString) throws Exception {
    return addfloat22(new float22(paramString));
  }
  
  public void insertfloat22At(float22 paramfloat22, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt, paramfloat22.toString());
  }
  
  public void insertfloat22At(String paramString, int paramInt) throws Exception {
    insertfloat22At(new float22(paramString), paramInt);
  }
  
  public void replacefloat22At(float22 paramfloat22, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2", paramInt, paramfloat22.toString());
  }
  
  public void replacefloat22At(String paramString, int paramInt) throws Exception {
    replacefloat22At(new float22(paramString), paramInt);
  }
  
  public static int getfloat3MinCount() {
    return 1;
  }
  
  public static int getfloat3MaxCount() {
    return 1;
  }
  
  public int getfloat3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public boolean hasfloat3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public float3 newfloat3() {
    return new float3();
  }
  
  public float3 getfloat3At(int paramInt) throws Exception {
    return new float3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt)));
  }
  
  public Node getStartingfloat3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3");
  }
  
  public Node getAdvancedfloat3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramNode);
  }
  
  public float3 getfloat3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3(getDomNodeValue(paramNode));
  }
  
  public float3 getfloat3() throws Exception {
    return getfloat3At(0);
  }
  
  public void removefloat3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt);
  }
  
  public void removefloat3() {
    removefloat3At(0);
  }
  
  public Node addfloat3(float3 paramfloat3) {
    return paramfloat3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramfloat3.toString());
  }
  
  public Node addfloat3(String paramString) throws Exception {
    return addfloat3(new float3(paramString));
  }
  
  public void insertfloat3At(float3 paramfloat3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt, paramfloat3.toString());
  }
  
  public void insertfloat3At(String paramString, int paramInt) throws Exception {
    insertfloat3At(new float3(paramString), paramInt);
  }
  
  public void replacefloat3At(float3 paramfloat3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3", paramInt, paramfloat3.toString());
  }
  
  public void replacefloat3At(String paramString, int paramInt) throws Exception {
    replacefloat3At(new float3(paramString), paramInt);
  }
  
  public static int getfloat4MinCount() {
    return 1;
  }
  
  public static int getfloat4MaxCount() {
    return 1;
  }
  
  public int getfloat4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public boolean hasfloat4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public float4 newfloat4() {
    return new float4();
  }
  
  public float4 getfloat4At(int paramInt) throws Exception {
    return new float4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt)));
  }
  
  public Node getStartingfloat4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4");
  }
  
  public Node getAdvancedfloat4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramNode);
  }
  
  public float4 getfloat4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4(getDomNodeValue(paramNode));
  }
  
  public float4 getfloat4() throws Exception {
    return getfloat4At(0);
  }
  
  public void removefloat4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt);
  }
  
  public void removefloat4() {
    removefloat4At(0);
  }
  
  public Node addfloat4(float4 paramfloat4) {
    return paramfloat4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramfloat4.toString());
  }
  
  public Node addfloat4(String paramString) throws Exception {
    return addfloat4(new float4(paramString));
  }
  
  public void insertfloat4At(float4 paramfloat4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt, paramfloat4.toString());
  }
  
  public void insertfloat4At(String paramString, int paramInt) throws Exception {
    insertfloat4At(new float4(paramString), paramInt);
  }
  
  public void replacefloat4At(float4 paramfloat4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4", paramInt, paramfloat4.toString());
  }
  
  public void replacefloat4At(String paramString, int paramInt) throws Exception {
    replacefloat4At(new float4(paramString), paramInt);
  }
  
  public static int getfloat2x2MinCount() {
    return 1;
  }
  
  public static int getfloat2x2MaxCount() {
    return 1;
  }
  
  public int getfloat2x2Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public boolean hasfloat2x2() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public float2x2 newfloat2x2() {
    return new float2x2();
  }
  
  public float2x2 getfloat2x2At(int paramInt) throws Exception {
    return new float2x2(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt)));
  }
  
  public Node getStartingfloat2x2Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2");
  }
  
  public Node getAdvancedfloat2x2Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramNode);
  }
  
  public float2x2 getfloat2x2ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2x2(getDomNodeValue(paramNode));
  }
  
  public float2x2 getfloat2x2() throws Exception {
    return getfloat2x2At(0);
  }
  
  public void removefloat2x2At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt);
  }
  
  public void removefloat2x2() {
    removefloat2x2At(0);
  }
  
  public Node addfloat2x2(float2x2 paramfloat2x2) {
    return paramfloat2x2.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramfloat2x2.toString());
  }
  
  public Node addfloat2x2(String paramString) throws Exception {
    return addfloat2x2(new float2x2(paramString));
  }
  
  public void insertfloat2x2At(float2x2 paramfloat2x2, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt, paramfloat2x2.toString());
  }
  
  public void insertfloat2x2At(String paramString, int paramInt) throws Exception {
    insertfloat2x2At(new float2x2(paramString), paramInt);
  }
  
  public void replacefloat2x2At(float2x2 paramfloat2x2, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float2x2", paramInt, paramfloat2x2.toString());
  }
  
  public void replacefloat2x2At(String paramString, int paramInt) throws Exception {
    replacefloat2x2At(new float2x2(paramString), paramInt);
  }
  
  public static int getfloat3x3MinCount() {
    return 1;
  }
  
  public static int getfloat3x3MaxCount() {
    return 1;
  }
  
  public int getfloat3x3Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public boolean hasfloat3x3() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public float3x3 newfloat3x3() {
    return new float3x3();
  }
  
  public float3x3 getfloat3x3At(int paramInt) throws Exception {
    return new float3x3(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt)));
  }
  
  public Node getStartingfloat3x3Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3");
  }
  
  public Node getAdvancedfloat3x3Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramNode);
  }
  
  public float3x3 getfloat3x3ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float3x3(getDomNodeValue(paramNode));
  }
  
  public float3x3 getfloat3x3() throws Exception {
    return getfloat3x3At(0);
  }
  
  public void removefloat3x3At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt);
  }
  
  public void removefloat3x3() {
    removefloat3x3At(0);
  }
  
  public Node addfloat3x3(float3x3 paramfloat3x3) {
    return paramfloat3x3.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramfloat3x3.toString());
  }
  
  public Node addfloat3x3(String paramString) throws Exception {
    return addfloat3x3(new float3x3(paramString));
  }
  
  public void insertfloat3x3At(float3x3 paramfloat3x3, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt, paramfloat3x3.toString());
  }
  
  public void insertfloat3x3At(String paramString, int paramInt) throws Exception {
    insertfloat3x3At(new float3x3(paramString), paramInt);
  }
  
  public void replacefloat3x3At(float3x3 paramfloat3x3, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float3x3", paramInt, paramfloat3x3.toString());
  }
  
  public void replacefloat3x3At(String paramString, int paramInt) throws Exception {
    replacefloat3x3At(new float3x3(paramString), paramInt);
  }
  
  public static int getfloat4x4MinCount() {
    return 1;
  }
  
  public static int getfloat4x4MaxCount() {
    return 1;
  }
  
  public int getfloat4x4Count() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public boolean hasfloat4x4() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public float4x4 newfloat4x4() {
    return new float4x4();
  }
  
  public float4x4 getfloat4x4At(int paramInt) throws Exception {
    return new float4x4(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt)));
  }
  
  public Node getStartingfloat4x4Cursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4");
  }
  
  public Node getAdvancedfloat4x4Cursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramNode);
  }
  
  public float4x4 getfloat4x4ValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float4x4(getDomNodeValue(paramNode));
  }
  
  public float4x4 getfloat4x4() throws Exception {
    return getfloat4x4At(0);
  }
  
  public void removefloat4x4At(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt);
  }
  
  public void removefloat4x4() {
    removefloat4x4At(0);
  }
  
  public Node addfloat4x4(float4x4 paramfloat4x4) {
    return paramfloat4x4.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramfloat4x4.toString());
  }
  
  public Node addfloat4x4(String paramString) throws Exception {
    return addfloat4x4(new float4x4(paramString));
  }
  
  public void insertfloat4x4At(float4x4 paramfloat4x4, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt, paramfloat4x4.toString());
  }
  
  public void insertfloat4x4At(String paramString, int paramInt) throws Exception {
    insertfloat4x4At(new float4x4(paramString), paramInt);
  }
  
  public void replacefloat4x4At(float4x4 paramfloat4x4, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "float4x4", paramInt, paramfloat4x4.toString());
  }
  
  public void replacefloat4x4At(String paramString, int paramInt) throws Exception {
    replacefloat4x4At(new float4x4(paramString), paramInt);
  }
  
  public static int getstringMinCount() {
    return 1;
  }
  
  public static int getstringMaxCount() {
    return 1;
  }
  
  public int getstringCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "string");
  }
  
  public boolean hasstring() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "string");
  }
  
  public SchemaString newstring() {
    return new SchemaString();
  }
  
  public SchemaString getstringAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "string", paramInt)));
  }
  
  public Node getStartingstringCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "string");
  }
  
  public Node getAdvancedstringCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "string", paramNode);
  }
  
  public SchemaString getstringValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getstring() throws Exception {
    return getstringAt(0);
  }
  
  public void removestringAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "string", paramInt);
  }
  
  public void removestring() {
    removestringAt(0);
  }
  
  public Node addstring(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "string", paramSchemaString.toString());
  }
  
  public Node addstring(String paramString) throws Exception {
    return addstring(new SchemaString(paramString));
  }
  
  public void insertstringAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "string", paramInt, paramSchemaString.toString());
  }
  
  public void insertstringAt(String paramString, int paramInt) throws Exception {
    insertstringAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacestringAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "string", paramInt, paramSchemaString.toString());
  }
  
  public void replacestringAt(String paramString, int paramInt) throws Exception {
    replacestringAt(new SchemaString(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_annotate_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */