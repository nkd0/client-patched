package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaDateTime;
import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class assetType extends Node {
  public assetType(assetType paramassetType) {
    super(paramassetType);
  }
  
  public assetType(Node paramNode) {
    super(paramNode);
  }
  
  public assetType(Document paramDocument) {
    super(paramDocument);
  }
  
  public assetType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor", node)) {
      internalAdjustPrefix(node, true);
      (new contributorType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "created"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "created", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modified"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "revision"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "subject"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "title"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "title", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "unit"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "unit", node)) {
      internalAdjustPrefix(node, true);
      (new unitType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", node))
      internalAdjustPrefix(node, true); 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "asset");
  }
  
  public static int getcontributorMinCount() {
    return 0;
  }
  
  public static int getcontributorMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getcontributorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor");
  }
  
  public boolean hascontributor() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor");
  }
  
  public contributorType newcontributor() {
    return new contributorType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "contributor"));
  }
  
  public contributorType getcontributorAt(int paramInt) throws Exception {
    return new contributorType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor", paramInt));
  }
  
  public Node getStartingcontributorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor");
  }
  
  public Node getAdvancedcontributorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor", paramNode);
  }
  
  public contributorType getcontributorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new contributorType(paramNode);
  }
  
  public contributorType getcontributor() throws Exception {
    return getcontributorAt(0);
  }
  
  public void removecontributorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "contributor", paramInt);
  }
  
  public void removecontributor() {
    while (hascontributor())
      removecontributorAt(0); 
  }
  
  public Node addcontributor(contributorType paramcontributorType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "contributor", paramcontributorType);
  }
  
  public void insertcontributorAt(contributorType paramcontributorType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "contributor", paramInt, paramcontributorType);
  }
  
  public void replacecontributorAt(contributorType paramcontributorType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "contributor", paramInt, paramcontributorType);
  }
  
  public static int getcreatedMinCount() {
    return 1;
  }
  
  public static int getcreatedMaxCount() {
    return 1;
  }
  
  public int getcreatedCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "created");
  }
  
  public boolean hascreated() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "created");
  }
  
  public SchemaDateTime newcreated() {
    return new SchemaDateTime();
  }
  
  public SchemaDateTime getcreatedAt(int paramInt) throws Exception {
    return new SchemaDateTime(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "created", paramInt)));
  }
  
  public Node getStartingcreatedCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "created");
  }
  
  public Node getAdvancedcreatedCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "created", paramNode);
  }
  
  public SchemaDateTime getcreatedValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaDateTime(getDomNodeValue(paramNode));
  }
  
  public SchemaDateTime getcreated() throws Exception {
    return getcreatedAt(0);
  }
  
  public void removecreatedAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "created", paramInt);
  }
  
  public void removecreated() {
    removecreatedAt(0);
  }
  
  public Node addcreated(SchemaDateTime paramSchemaDateTime) {
    return paramSchemaDateTime.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "created", paramSchemaDateTime.toString());
  }
  
  public Node addcreated(String paramString) throws Exception {
    return addcreated(new SchemaDateTime(paramString));
  }
  
  public void insertcreatedAt(SchemaDateTime paramSchemaDateTime, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "created", paramInt, paramSchemaDateTime.toString());
  }
  
  public void insertcreatedAt(String paramString, int paramInt) throws Exception {
    insertcreatedAt(new SchemaDateTime(paramString), paramInt);
  }
  
  public void replacecreatedAt(SchemaDateTime paramSchemaDateTime, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "created", paramInt, paramSchemaDateTime.toString());
  }
  
  public void replacecreatedAt(String paramString, int paramInt) throws Exception {
    replacecreatedAt(new SchemaDateTime(paramString), paramInt);
  }
  
  public static int getkeywordsMinCount() {
    return 0;
  }
  
  public static int getkeywordsMaxCount() {
    return 1;
  }
  
  public int getkeywordsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords");
  }
  
  public boolean haskeywords() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords");
  }
  
  public SchemaString newkeywords() {
    return new SchemaString();
  }
  
  public SchemaString getkeywordsAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", paramInt)));
  }
  
  public Node getStartingkeywordsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords");
  }
  
  public Node getAdvancedkeywordsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", paramNode);
  }
  
  public SchemaString getkeywordsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getkeywords() throws Exception {
    return getkeywordsAt(0);
  }
  
  public void removekeywordsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", paramInt);
  }
  
  public void removekeywords() {
    removekeywordsAt(0);
  }
  
  public Node addkeywords(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", paramSchemaString.toString());
  }
  
  public Node addkeywords(String paramString) throws Exception {
    return addkeywords(new SchemaString(paramString));
  }
  
  public void insertkeywordsAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", paramInt, paramSchemaString.toString());
  }
  
  public void insertkeywordsAt(String paramString, int paramInt) throws Exception {
    insertkeywordsAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacekeywordsAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "keywords", paramInt, paramSchemaString.toString());
  }
  
  public void replacekeywordsAt(String paramString, int paramInt) throws Exception {
    replacekeywordsAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getmodifiedMinCount() {
    return 1;
  }
  
  public static int getmodifiedMaxCount() {
    return 1;
  }
  
  public int getmodifiedCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "modified");
  }
  
  public boolean hasmodified() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modified");
  }
  
  public SchemaDateTime newmodified() {
    return new SchemaDateTime();
  }
  
  public SchemaDateTime getmodifiedAt(int paramInt) throws Exception {
    return new SchemaDateTime(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", paramInt)));
  }
  
  public Node getStartingmodifiedCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modified");
  }
  
  public Node getAdvancedmodifiedCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", paramNode);
  }
  
  public SchemaDateTime getmodifiedValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaDateTime(getDomNodeValue(paramNode));
  }
  
  public SchemaDateTime getmodified() throws Exception {
    return getmodifiedAt(0);
  }
  
  public void removemodifiedAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", paramInt);
  }
  
  public void removemodified() {
    removemodifiedAt(0);
  }
  
  public Node addmodified(SchemaDateTime paramSchemaDateTime) {
    return paramSchemaDateTime.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", paramSchemaDateTime.toString());
  }
  
  public Node addmodified(String paramString) throws Exception {
    return addmodified(new SchemaDateTime(paramString));
  }
  
  public void insertmodifiedAt(SchemaDateTime paramSchemaDateTime, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", paramInt, paramSchemaDateTime.toString());
  }
  
  public void insertmodifiedAt(String paramString, int paramInt) throws Exception {
    insertmodifiedAt(new SchemaDateTime(paramString), paramInt);
  }
  
  public void replacemodifiedAt(SchemaDateTime paramSchemaDateTime, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "modified", paramInt, paramSchemaDateTime.toString());
  }
  
  public void replacemodifiedAt(String paramString, int paramInt) throws Exception {
    replacemodifiedAt(new SchemaDateTime(paramString), paramInt);
  }
  
  public static int getrevisionMinCount() {
    return 0;
  }
  
  public static int getrevisionMaxCount() {
    return 1;
  }
  
  public int getrevisionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "revision");
  }
  
  public boolean hasrevision() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "revision");
  }
  
  public SchemaString newrevision() {
    return new SchemaString();
  }
  
  public SchemaString getrevisionAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", paramInt)));
  }
  
  public Node getStartingrevisionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "revision");
  }
  
  public Node getAdvancedrevisionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", paramNode);
  }
  
  public SchemaString getrevisionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getrevision() throws Exception {
    return getrevisionAt(0);
  }
  
  public void removerevisionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", paramInt);
  }
  
  public void removerevision() {
    removerevisionAt(0);
  }
  
  public Node addrevision(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", paramSchemaString.toString());
  }
  
  public Node addrevision(String paramString) throws Exception {
    return addrevision(new SchemaString(paramString));
  }
  
  public void insertrevisionAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", paramInt, paramSchemaString.toString());
  }
  
  public void insertrevisionAt(String paramString, int paramInt) throws Exception {
    insertrevisionAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacerevisionAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "revision", paramInt, paramSchemaString.toString());
  }
  
  public void replacerevisionAt(String paramString, int paramInt) throws Exception {
    replacerevisionAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getsubjectMinCount() {
    return 0;
  }
  
  public static int getsubjectMaxCount() {
    return 1;
  }
  
  public int getsubjectCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "subject");
  }
  
  public boolean hassubject() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "subject");
  }
  
  public SchemaString newsubject() {
    return new SchemaString();
  }
  
  public SchemaString getsubjectAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", paramInt)));
  }
  
  public Node getStartingsubjectCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "subject");
  }
  
  public Node getAdvancedsubjectCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", paramNode);
  }
  
  public SchemaString getsubjectValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getsubject() throws Exception {
    return getsubjectAt(0);
  }
  
  public void removesubjectAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", paramInt);
  }
  
  public void removesubject() {
    removesubjectAt(0);
  }
  
  public Node addsubject(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", paramSchemaString.toString());
  }
  
  public Node addsubject(String paramString) throws Exception {
    return addsubject(new SchemaString(paramString));
  }
  
  public void insertsubjectAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", paramInt, paramSchemaString.toString());
  }
  
  public void insertsubjectAt(String paramString, int paramInt) throws Exception {
    insertsubjectAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacesubjectAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "subject", paramInt, paramSchemaString.toString());
  }
  
  public void replacesubjectAt(String paramString, int paramInt) throws Exception {
    replacesubjectAt(new SchemaString(paramString), paramInt);
  }
  
  public static int gettitleMinCount() {
    return 0;
  }
  
  public static int gettitleMaxCount() {
    return 1;
  }
  
  public int gettitleCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "title");
  }
  
  public boolean hastitle() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "title");
  }
  
  public SchemaString newtitle() {
    return new SchemaString();
  }
  
  public SchemaString gettitleAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "title", paramInt)));
  }
  
  public Node getStartingtitleCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "title");
  }
  
  public Node getAdvancedtitleCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "title", paramNode);
  }
  
  public SchemaString gettitleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString gettitle() throws Exception {
    return gettitleAt(0);
  }
  
  public void removetitleAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "title", paramInt);
  }
  
  public void removetitle() {
    removetitleAt(0);
  }
  
  public Node addtitle(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "title", paramSchemaString.toString());
  }
  
  public Node addtitle(String paramString) throws Exception {
    return addtitle(new SchemaString(paramString));
  }
  
  public void inserttitleAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "title", paramInt, paramSchemaString.toString());
  }
  
  public void inserttitleAt(String paramString, int paramInt) throws Exception {
    inserttitleAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacetitleAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "title", paramInt, paramSchemaString.toString());
  }
  
  public void replacetitleAt(String paramString, int paramInt) throws Exception {
    replacetitleAt(new SchemaString(paramString), paramInt);
  }
  
  public static int getunitMinCount() {
    return 0;
  }
  
  public static int getunitMaxCount() {
    return 1;
  }
  
  public int getunitCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "unit");
  }
  
  public boolean hasunit() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "unit");
  }
  
  public unitType newunit() {
    return new unitType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "unit"));
  }
  
  public unitType getunitAt(int paramInt) throws Exception {
    return new unitType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "unit", paramInt));
  }
  
  public Node getStartingunitCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "unit");
  }
  
  public Node getAdvancedunitCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "unit", paramNode);
  }
  
  public unitType getunitValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new unitType(paramNode);
  }
  
  public unitType getunit() throws Exception {
    return getunitAt(0);
  }
  
  public void removeunitAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "unit", paramInt);
  }
  
  public void removeunit() {
    removeunitAt(0);
  }
  
  public Node addunit(unitType paramunitType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "unit", paramunitType);
  }
  
  public void insertunitAt(unitType paramunitType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "unit", paramInt, paramunitType);
  }
  
  public void replaceunitAt(unitType paramunitType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "unit", paramInt, paramunitType);
  }
  
  public static int getup_axisMinCount() {
    return 0;
  }
  
  public static int getup_axisMaxCount() {
    return 1;
  }
  
  public int getup_axisCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis");
  }
  
  public boolean hasup_axis() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis");
  }
  
  public UpAxisType newup_axis() {
    return new UpAxisType();
  }
  
  public UpAxisType getup_axisAt(int paramInt) throws Exception {
    return new UpAxisType(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", paramInt)));
  }
  
  public Node getStartingup_axisCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis");
  }
  
  public Node getAdvancedup_axisCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", paramNode);
  }
  
  public UpAxisType getup_axisValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new UpAxisType(getDomNodeValue(paramNode));
  }
  
  public UpAxisType getup_axis() throws Exception {
    return getup_axisAt(0);
  }
  
  public void removeup_axisAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", paramInt);
  }
  
  public void removeup_axis() {
    removeup_axisAt(0);
  }
  
  public Node addup_axis(UpAxisType paramUpAxisType) {
    return paramUpAxisType.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", paramUpAxisType.toString());
  }
  
  public Node addup_axis(String paramString) throws Exception {
    return addup_axis(new UpAxisType(paramString));
  }
  
  public void insertup_axisAt(UpAxisType paramUpAxisType, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", paramInt, paramUpAxisType.toString());
  }
  
  public void insertup_axisAt(String paramString, int paramInt) throws Exception {
    insertup_axisAt(new UpAxisType(paramString), paramInt);
  }
  
  public void replaceup_axisAt(UpAxisType paramUpAxisType, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "up_axis", paramInt, paramUpAxisType.toString());
  }
  
  public void replaceup_axisAt(String paramString, int paramInt) throws Exception {
    replaceup_axisAt(new UpAxisType(paramString), paramInt);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\assetType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */