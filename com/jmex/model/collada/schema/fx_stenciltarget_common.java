package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaInteger;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaType;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class fx_stenciltarget_common extends Node {
  public fx_stenciltarget_common(fx_stenciltarget_common paramfx_stenciltarget_common) {
    super(paramfx_stenciltarget_common);
  }
  
  public fx_stenciltarget_common(Node paramNode) {
    super(paramNode);
  }
  
  public fx_stenciltarget_common(Document paramDocument) {
    super(paramDocument);
  }
  
  public fx_stenciltarget_common(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public SchemaNCName getValue() {
    return new SchemaNCName(getDomNodeValue(this.domNode));
  }
  
  public void setValue(SchemaType paramSchemaType) {
    setDomNodeValue(this.domNode, paramSchemaType.toString());
  }
  
  public void assign(SchemaType paramSchemaType) {
    setValue(paramSchemaType);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "index"); node != null; node = getDomNextChild(0, null, "index", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "face"); node != null; node = getDomNextChild(0, null, "face", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "mip"); node != null; node = getDomNextChild(0, null, "mip", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "slice"); node != null; node = getDomNextChild(0, null, "slice", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "fx_stenciltarget_common");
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
  
  public static int getfaceMinCount() {
    return 0;
  }
  
  public static int getfaceMaxCount() {
    return 1;
  }
  
  public int getfaceCount() {
    return getDomChildCount(0, null, "face");
  }
  
  public boolean hasface() {
    return hasDomChild(0, null, "face");
  }
  
  public fx_surface_face_enum newface() {
    return new fx_surface_face_enum();
  }
  
  public fx_surface_face_enum getfaceAt(int paramInt) throws Exception {
    return new fx_surface_face_enum(getDomNodeValue(getDomChildAt(0, null, "face", paramInt)));
  }
  
  public Node getStartingfaceCursor() throws Exception {
    return getDomFirstChild(0, null, "face");
  }
  
  public Node getAdvancedfaceCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "face", paramNode);
  }
  
  public fx_surface_face_enum getfaceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_surface_face_enum(getDomNodeValue(paramNode));
  }
  
  public fx_surface_face_enum getface() throws Exception {
    return getfaceAt(0);
  }
  
  public void removefaceAt(int paramInt) {
    removeDomChildAt(0, null, "face", paramInt);
  }
  
  public void removeface() {
    removefaceAt(0);
  }
  
  public Node addface(fx_surface_face_enum paramfx_surface_face_enum) {
    return paramfx_surface_face_enum.isNull() ? null : appendDomChild(0, null, "face", paramfx_surface_face_enum.toString());
  }
  
  public Node addface(String paramString) throws Exception {
    return addface(new fx_surface_face_enum(paramString));
  }
  
  public void insertfaceAt(fx_surface_face_enum paramfx_surface_face_enum, int paramInt) {
    insertDomChildAt(0, null, "face", paramInt, paramfx_surface_face_enum.toString());
  }
  
  public void insertfaceAt(String paramString, int paramInt) throws Exception {
    insertfaceAt(new fx_surface_face_enum(paramString), paramInt);
  }
  
  public void replacefaceAt(fx_surface_face_enum paramfx_surface_face_enum, int paramInt) {
    replaceDomChildAt(0, null, "face", paramInt, paramfx_surface_face_enum.toString());
  }
  
  public void replacefaceAt(String paramString, int paramInt) throws Exception {
    replacefaceAt(new fx_surface_face_enum(paramString), paramInt);
  }
  
  public static int getmipMinCount() {
    return 0;
  }
  
  public static int getmipMaxCount() {
    return 1;
  }
  
  public int getmipCount() {
    return getDomChildCount(0, null, "mip");
  }
  
  public boolean hasmip() {
    return hasDomChild(0, null, "mip");
  }
  
  public SchemaInteger newmip() {
    return new SchemaInteger();
  }
  
  public SchemaInteger getmipAt(int paramInt) throws Exception {
    return new SchemaInteger(getDomNodeValue(getDomChildAt(0, null, "mip", paramInt)));
  }
  
  public Node getStartingmipCursor() throws Exception {
    return getDomFirstChild(0, null, "mip");
  }
  
  public Node getAdvancedmipCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "mip", paramNode);
  }
  
  public SchemaInteger getmipValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaInteger(getDomNodeValue(paramNode));
  }
  
  public SchemaInteger getmip() throws Exception {
    return getmipAt(0);
  }
  
  public void removemipAt(int paramInt) {
    removeDomChildAt(0, null, "mip", paramInt);
  }
  
  public void removemip() {
    removemipAt(0);
  }
  
  public Node addmip(SchemaInteger paramSchemaInteger) {
    return paramSchemaInteger.isNull() ? null : appendDomChild(0, null, "mip", paramSchemaInteger.toString());
  }
  
  public Node addmip(String paramString) throws Exception {
    return addmip(new SchemaInteger(paramString));
  }
  
  public void insertmipAt(SchemaInteger paramSchemaInteger, int paramInt) {
    insertDomChildAt(0, null, "mip", paramInt, paramSchemaInteger.toString());
  }
  
  public void insertmipAt(String paramString, int paramInt) throws Exception {
    insertmipAt(new SchemaInteger(paramString), paramInt);
  }
  
  public void replacemipAt(SchemaInteger paramSchemaInteger, int paramInt) {
    replaceDomChildAt(0, null, "mip", paramInt, paramSchemaInteger.toString());
  }
  
  public void replacemipAt(String paramString, int paramInt) throws Exception {
    replacemipAt(new SchemaInteger(paramString), paramInt);
  }
  
  public static int getsliceMinCount() {
    return 0;
  }
  
  public static int getsliceMaxCount() {
    return 1;
  }
  
  public int getsliceCount() {
    return getDomChildCount(0, null, "slice");
  }
  
  public boolean hasslice() {
    return hasDomChild(0, null, "slice");
  }
  
  public SchemaInteger newslice() {
    return new SchemaInteger();
  }
  
  public SchemaInteger getsliceAt(int paramInt) throws Exception {
    return new SchemaInteger(getDomNodeValue(getDomChildAt(0, null, "slice", paramInt)));
  }
  
  public Node getStartingsliceCursor() throws Exception {
    return getDomFirstChild(0, null, "slice");
  }
  
  public Node getAdvancedsliceCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "slice", paramNode);
  }
  
  public SchemaInteger getsliceValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaInteger(getDomNodeValue(paramNode));
  }
  
  public SchemaInteger getslice() throws Exception {
    return getsliceAt(0);
  }
  
  public void removesliceAt(int paramInt) {
    removeDomChildAt(0, null, "slice", paramInt);
  }
  
  public void removeslice() {
    removesliceAt(0);
  }
  
  public Node addslice(SchemaInteger paramSchemaInteger) {
    return paramSchemaInteger.isNull() ? null : appendDomChild(0, null, "slice", paramSchemaInteger.toString());
  }
  
  public Node addslice(String paramString) throws Exception {
    return addslice(new SchemaInteger(paramString));
  }
  
  public void insertsliceAt(SchemaInteger paramSchemaInteger, int paramInt) {
    insertDomChildAt(0, null, "slice", paramInt, paramSchemaInteger.toString());
  }
  
  public void insertsliceAt(String paramString, int paramInt) throws Exception {
    insertsliceAt(new SchemaInteger(paramString), paramInt);
  }
  
  public void replacesliceAt(SchemaInteger paramSchemaInteger, int paramInt) {
    replaceDomChildAt(0, null, "slice", paramInt, paramSchemaInteger.toString());
  }
  
  public void replacesliceAt(String paramString, int paramInt) throws Exception {
    replacesliceAt(new SchemaInteger(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\fx_stenciltarget_common.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */