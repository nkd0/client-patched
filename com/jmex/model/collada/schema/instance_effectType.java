package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class instance_effectType extends Node {
  public instance_effectType(instance_effectType paraminstance_effectType) {
    super(paraminstance_effectType);
  }
  
  public instance_effectType(Node paramNode) {
    super(paramNode);
  }
  
  public instance_effectType(Document paramDocument) {
    super(paramDocument);
  }
  
  public instance_effectType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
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
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint", node)) {
      internalAdjustPrefix(node, true);
      (new technique_hintType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", node)) {
      internalAdjustPrefix(node, true);
      (new setparamType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "instance_effect");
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
  
  public static int gettechnique_hintMinCount() {
    return 0;
  }
  
  public static int gettechnique_hintMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int gettechnique_hintCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint");
  }
  
  public boolean hastechnique_hint() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint");
  }
  
  public technique_hintType newtechnique_hint() {
    return new technique_hintType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique_hint"));
  }
  
  public technique_hintType gettechnique_hintAt(int paramInt) throws Exception {
    return new technique_hintType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint", paramInt));
  }
  
  public Node getStartingtechnique_hintCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint");
  }
  
  public Node getAdvancedtechnique_hintCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint", paramNode);
  }
  
  public technique_hintType gettechnique_hintValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new technique_hintType(paramNode);
  }
  
  public technique_hintType gettechnique_hint() throws Exception {
    return gettechnique_hintAt(0);
  }
  
  public void removetechnique_hintAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_hint", paramInt);
  }
  
  public void removetechnique_hint() {
    while (hastechnique_hint())
      removetechnique_hintAt(0); 
  }
  
  public Node addtechnique_hint(technique_hintType paramtechnique_hintType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique_hint", paramtechnique_hintType);
  }
  
  public void inserttechnique_hintAt(technique_hintType paramtechnique_hintType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_hint", paramInt, paramtechnique_hintType);
  }
  
  public void replacetechnique_hintAt(technique_hintType paramtechnique_hintType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_hint", paramInt, paramtechnique_hintType);
  }
  
  public static int getsetparamMinCount() {
    return 0;
  }
  
  public static int getsetparamMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getsetparamCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam");
  }
  
  public boolean hassetparam() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam");
  }
  
  public setparamType newsetparam() {
    return new setparamType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "setparam"));
  }
  
  public setparamType getsetparamAt(int paramInt) throws Exception {
    return new setparamType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt));
  }
  
  public Node getStartingsetparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam");
  }
  
  public Node getAdvancedsetparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", paramNode);
  }
  
  public setparamType getsetparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new setparamType(paramNode);
  }
  
  public setparamType getsetparam() throws Exception {
    return getsetparamAt(0);
  }
  
  public void removesetparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt);
  }
  
  public void removesetparam() {
    while (hassetparam())
      removesetparamAt(0); 
  }
  
  public Node addsetparam(setparamType paramsetparamType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "setparam", paramsetparamType);
  }
  
  public void insertsetparamAt(setparamType paramsetparamType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt, paramsetparamType);
  }
  
  public void replacesetparamAt(setparamType paramsetparamType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt, paramsetparamType);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\instance_effectType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */