package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class contributorType extends Node {
  public contributorType(contributorType paramcontributorType) {
    super(paramcontributorType);
  }
  
  public contributorType(Node paramNode) {
    super(paramNode);
  }
  
  public contributorType(Document paramDocument) {
    super(paramDocument);
  }
  
  public contributorType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "author"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "author", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "comments"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "contributor");
  }
  
  public static int getauthorMinCount() {
    return 0;
  }
  
  public static int getauthorMaxCount() {
    return 1;
  }
  
  public int getauthorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "author");
  }
  
  public boolean hasauthor() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "author");
  }
  
  public SchemaString newauthor() {
    return new SchemaString();
  }
  
  public SchemaString getauthorAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "author", paramInt)));
  }
  
  public Node getStartingauthorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "author");
  }
  
  public Node getAdvancedauthorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "author", paramNode);
  }
  
  public SchemaString getauthorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getauthor() throws Exception {
    return getauthorAt(0);
  }
  
  public void removeauthorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "author", paramInt);
  }
  
  public void removeauthor() {
    removeauthorAt(0);
  }
  
  public Node addauthor(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "author", paramSchemaString.toString());
  }
  
  public Node addauthor(String paramString) throws Exception {
    return addauthor(new SchemaString(paramString));
  }
  
  public void insertauthorAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "author", paramInt, paramSchemaString.toString());
  }
  
  public void insertauthorAt(String paramString, int paramInt) throws Exception {
    insertauthorAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceauthorAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "author", paramInt, paramSchemaString.toString());
  }
  
  public void replaceauthorAt(String paramString, int paramInt) throws Exception {
    replaceauthorAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getauthoring_toolMinCount() {
    return 0;
  }
  
  public static int getauthoring_toolMaxCount() {
    return 1;
  }
  
  public int getauthoring_toolCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool");
  }
  
  public boolean hasauthoring_tool() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool");
  }
  
  public SchemaString newauthoring_tool() {
    return new SchemaString();
  }
  
  public SchemaString getauthoring_toolAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", paramInt)));
  }
  
  public Node getStartingauthoring_toolCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool");
  }
  
  public Node getAdvancedauthoring_toolCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", paramNode);
  }
  
  public SchemaString getauthoring_toolValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getauthoring_tool() throws Exception {
    return getauthoring_toolAt(0);
  }
  
  public void removeauthoring_toolAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", paramInt);
  }
  
  public void removeauthoring_tool() {
    removeauthoring_toolAt(0);
  }
  
  public Node addauthoring_tool(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", paramSchemaString.toString());
  }
  
  public Node addauthoring_tool(String paramString) throws Exception {
    return addauthoring_tool(new SchemaString(paramString));
  }
  
  public void insertauthoring_toolAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", paramInt, paramSchemaString.toString());
  }
  
  public void insertauthoring_toolAt(String paramString, int paramInt) throws Exception {
    insertauthoring_toolAt(new SchemaString(paramString), paramInt);
  }
  
  public void replaceauthoring_toolAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "authoring_tool", paramInt, paramSchemaString.toString());
  }
  
  public void replaceauthoring_toolAt(String paramString, int paramInt) throws Exception {
    replaceauthoring_toolAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getcommentsMinCount() {
    return 0;
  }
  
  public static int getcommentsMaxCount() {
    return 1;
  }
  
  public int getcommentsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "comments");
  }
  
  public boolean hascomments() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "comments");
  }
  
  public SchemaString newcomments() {
    return new SchemaString();
  }
  
  public SchemaString getcommentsAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", paramInt)));
  }
  
  public Node getStartingcommentsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "comments");
  }
  
  public Node getAdvancedcommentsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", paramNode);
  }
  
  public SchemaString getcommentsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getcomments() throws Exception {
    return getcommentsAt(0);
  }
  
  public void removecommentsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", paramInt);
  }
  
  public void removecomments() {
    removecommentsAt(0);
  }
  
  public Node addcomments(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", paramSchemaString.toString());
  }
  
  public Node addcomments(String paramString) throws Exception {
    return addcomments(new SchemaString(paramString));
  }
  
  public void insertcommentsAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", paramInt, paramSchemaString.toString());
  }
  
  public void insertcommentsAt(String paramString, int paramInt) throws Exception {
    insertcommentsAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacecommentsAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "comments", paramInt, paramSchemaString.toString());
  }
  
  public void replacecommentsAt(String paramString, int paramInt) throws Exception {
    replacecommentsAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getcopyrightMinCount() {
    return 0;
  }
  
  public static int getcopyrightMaxCount() {
    return 1;
  }
  
  public int getcopyrightCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright");
  }
  
  public boolean hascopyright() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright");
  }
  
  public SchemaString newcopyright() {
    return new SchemaString();
  }
  
  public SchemaString getcopyrightAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", paramInt)));
  }
  
  public Node getStartingcopyrightCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright");
  }
  
  public Node getAdvancedcopyrightCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", paramNode);
  }
  
  public SchemaString getcopyrightValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getcopyright() throws Exception {
    return getcopyrightAt(0);
  }
  
  public void removecopyrightAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", paramInt);
  }
  
  public void removecopyright() {
    removecopyrightAt(0);
  }
  
  public Node addcopyright(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", paramSchemaString.toString());
  }
  
  public Node addcopyright(String paramString) throws Exception {
    return addcopyright(new SchemaString(paramString));
  }
  
  public void insertcopyrightAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", paramInt, paramSchemaString.toString());
  }
  
  public void insertcopyrightAt(String paramString, int paramInt) throws Exception {
    insertcopyrightAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacecopyrightAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "copyright", paramInt, paramSchemaString.toString());
  }
  
  public void replacecopyrightAt(String paramString, int paramInt) throws Exception {
    replacecopyrightAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getsource_dataMinCount() {
    return 0;
  }
  
  public static int getsource_dataMaxCount() {
    return 1;
  }
  
  public int getsource_dataCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data");
  }
  
  public boolean hassource_data() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data");
  }
  
  public SchemaString newsource_data() {
    return new SchemaString();
  }
  
  public SchemaString getsource_dataAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", paramInt)));
  }
  
  public Node getStartingsource_dataCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data");
  }
  
  public Node getAdvancedsource_dataCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", paramNode);
  }
  
  public SchemaString getsource_dataValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getsource_data() throws Exception {
    return getsource_dataAt(0);
  }
  
  public void removesource_dataAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", paramInt);
  }
  
  public void removesource_data() {
    removesource_dataAt(0);
  }
  
  public Node addsource_data(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", paramSchemaString.toString());
  }
  
  public Node addsource_data(String paramString) throws Exception {
    return addsource_data(new SchemaString(paramString));
  }
  
  public void insertsource_dataAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", paramInt, paramSchemaString.toString());
  }
  
  public void insertsource_dataAt(String paramString, int paramInt) throws Exception {
    insertsource_dataAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacesource_dataAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "source_data", paramInt, paramSchemaString.toString());
  }
  
  public void replacesource_dataAt(String paramString, int paramInt) throws Exception {
    replacesource_dataAt(new SchemaString(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\contributorType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */