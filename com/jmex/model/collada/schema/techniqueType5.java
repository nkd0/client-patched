package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class techniqueType5 extends Node {
  public techniqueType5(techniqueType5 paramtechniqueType5) {
    super(paramtechniqueType5);
  }
  
  public techniqueType5(Node paramNode) {
    super(paramNode);
  }
  
  public techniqueType5(Document paramDocument) {
    super(paramDocument);
  }
  
  public techniqueType5(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    for (Node node = getDomFirstChild(0, null, "profile"); node != null; node = getDomNextChild(0, null, "profile", node))
      internalAdjustPrefix(node, false); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "technique");
  }
  
  public static int getprofileMinCount() {
    return 1;
  }
  
  public static int getprofileMaxCount() {
    return 1;
  }
  
  public int getprofileCount() {
    return getDomChildCount(0, null, "profile");
  }
  
  public boolean hasprofile() {
    return hasDomChild(0, null, "profile");
  }
  
  public SchemaNMToken newprofile() {
    return new SchemaNMToken();
  }
  
  public SchemaNMToken getprofileAt(int paramInt) throws Exception {
    return new SchemaNMToken(getDomNodeValue(getDomChildAt(0, null, "profile", paramInt)));
  }
  
  public Node getStartingprofileCursor() throws Exception {
    return getDomFirstChild(0, null, "profile");
  }
  
  public Node getAdvancedprofileCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "profile", paramNode);
  }
  
  public SchemaNMToken getprofileValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaNMToken(getDomNodeValue(paramNode));
  }
  
  public SchemaNMToken getprofile() throws Exception {
    return getprofileAt(0);
  }
  
  public void removeprofileAt(int paramInt) {
    removeDomChildAt(0, null, "profile", paramInt);
  }
  
  public void removeprofile() {
    removeprofileAt(0);
  }
  
  public Node addprofile(SchemaNMToken paramSchemaNMToken) {
    return paramSchemaNMToken.isNull() ? null : appendDomChild(0, null, "profile", paramSchemaNMToken.toString());
  }
  
  public Node addprofile(String paramString) throws Exception {
    return addprofile(new SchemaNMToken(paramString));
  }
  
  public void insertprofileAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    insertDomChildAt(0, null, "profile", paramInt, paramSchemaNMToken.toString());
  }
  
  public void insertprofileAt(String paramString, int paramInt) throws Exception {
    insertprofileAt(new SchemaNMToken(paramString), paramInt);
  }
  
  public void replaceprofileAt(SchemaNMToken paramSchemaNMToken, int paramInt) {
    replaceDomChildAt(0, null, "profile", paramInt, paramSchemaNMToken.toString());
  }
  
  public void replaceprofileAt(String paramString, int paramInt) throws Exception {
    replaceprofileAt(new SchemaNMToken(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\techniqueType5.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */