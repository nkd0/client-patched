package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class unitType extends Node {
  public unitType(unitType paramunitType) {
    super(paramunitType);
  }
  
  public unitType(Node paramNode) {
    super(paramNode);
  }
  
  public unitType(Document paramDocument) {
    super(paramDocument);
  }
  
  public unitType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "meter"); node != null; node = getDomNextChild(0, null, "meter", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "unit");
  }
  
  public static int getmeterMinCount() {
    return 0;
  }
  
  public static int getmeterMaxCount() {
    return 1;
  }
  
  public int getmeterCount() {
    return getDomChildCount(0, null, "meter");
  }
  
  public boolean hasmeter() {
    return hasDomChild(0, null, "meter");
  }
  
  public float2 newmeter() {
    return new float2();
  }
  
  public float2 getmeterAt(int paramInt) throws Exception {
    return new float2(getDomNodeValue(getDomChildAt(0, null, "meter", paramInt)));
  }
  
  public Node getStartingmeterCursor() throws Exception {
    return getDomFirstChild(0, null, "meter");
  }
  
  public Node getAdvancedmeterCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "meter", paramNode);
  }
  
  public float2 getmeterValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new float2(getDomNodeValue(paramNode));
  }
  
  public float2 getmeter() throws Exception {
    return getmeterAt(0);
  }
  
  public void removemeterAt(int paramInt) {
    removeDomChildAt(0, null, "meter", paramInt);
  }
  
  public void removemeter() {
    removemeterAt(0);
  }
  
  public Node addmeter(float2 paramfloat2) {
    return paramfloat2.isNull() ? null : appendDomChild(0, null, "meter", paramfloat2.toString());
  }
  
  public Node addmeter(String paramString) throws Exception {
    return addmeter(new float2(paramString));
  }
  
  public void insertmeterAt(float2 paramfloat2, int paramInt) {
    insertDomChildAt(0, null, "meter", paramInt, paramfloat2.toString());
  }
  
  public void insertmeterAt(String paramString, int paramInt) throws Exception {
    insertmeterAt(new float2(paramString), paramInt);
  }
  
  public void replacemeterAt(float2 paramfloat2, int paramInt) {
    replaceDomChildAt(0, null, "meter", paramInt, paramfloat2.toString());
  }
  
  public void replacemeterAt(String paramString, int paramInt) throws Exception {
    replacemeterAt(new float2(paramString), paramInt);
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
  
  public SchemaNMToken newname() {
    return new SchemaNMToken();
  }
  
  public SchemaNMToken getnameAt(int paramInt) throws Exception {
    return new SchemaNMToken(getDomNodeValue(getDomChildAt(0, null, "name", paramInt)));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(0, null, "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "name", paramNode);
  }
  
  public SchemaNMToken getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNMToken(getDomNodeValue(paramNode));
  }
  
  public SchemaNMToken getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(0, null, "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(SchemaNMToken paramSchemaNMToken) {
    return paramSchemaNMToken.isNull() ? null : appendDomChild(0, null, "name", paramSchemaNMToken.toString());
  }
  
  public Node addname(String paramString) throws Exception {
    return addname(new SchemaNMToken(paramString));
  }
  
  public void insertnameAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    insertDomChildAt(0, null, "name", paramInt, paramSchemaNMToken.toString());
  }
  
  public void insertnameAt(String paramString, int paramInt) throws Exception {
    insertnameAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public void replacenameAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    replaceDomChildAt(0, null, "name", paramInt, paramSchemaNMToken.toString());
  }
  
  public void replacenameAt(String paramString, int paramInt) throws Exception {
    replacenameAt(new SchemaNMToken(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schem\\unitType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */