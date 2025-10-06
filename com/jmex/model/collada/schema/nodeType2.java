package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaID;
import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class nodeType2 extends Node {
  public nodeType2(nodeType2 paramnodeType2) {
    super(paramnodeType2);
  }
  
  public nodeType2(Node paramNode) {
    super(paramNode);
  }
  
  public nodeType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public nodeType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "id"); node != null; node = getDomNextChild(0, null, "id", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "type"); node != null; node = getDomNextChild(0, null, "type", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "layer"); node != null; node = getDomNextChild(0, null, "layer", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", node)) {
      internalAdjustPrefix(node, true);
      (new assetType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat", node)) {
      internalAdjustPrefix(node, true);
      (new lookatType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix", node)) {
      internalAdjustPrefix(node, true);
      (new matrixType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", node)) {
      internalAdjustPrefix(node, true);
      (new rotateType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scale"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scale", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skew"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skew", node)) {
      internalAdjustPrefix(node, true);
      (new skewType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller", node)) {
      internalAdjustPrefix(node, true);
      (new instance_controllerType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", node)) {
      internalAdjustPrefix(node, true);
      (new instance_geometryType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node", node)) {
      internalAdjustPrefix(node, true);
      (new InstanceWithExtra(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "node"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "node", node)) {
      internalAdjustPrefix(node, true);
      (new nodeType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "node");
  }
  
  public static int getidMinCount() {
    return 0;
  }
  
  public static int getidMaxCount() {
    return 1;
  }
  
  public int getidCount() {
    return getDomChildCount(0, null, "id");
  }
  
  public boolean hasid() {
    return hasDomChild(0, null, "id");
  }
  
  public SchemaID newid() {
    return new SchemaID();
  }
  
  public SchemaID getidAt(int paramInt) throws Exception {
    return new SchemaID(getDomNodeValue(getDomChildAt(0, null, "id", paramInt)));
  }
  
  public Node getStartingidCursor() throws Exception {
    return getDomFirstChild(0, null, "id");
  }
  
  public Node getAdvancedidCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "id", paramNode);
  }
  
  public SchemaID getidValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaID(getDomNodeValue(paramNode));
  }
  
  public SchemaID getid() throws Exception {
    return getidAt(0);
  }
  
  public void removeidAt(int paramInt) {
    removeDomChildAt(0, null, "id", paramInt);
  }
  
  public void removeid() {
    removeidAt(0);
  }
  
  public Node addid(SchemaID paramSchemaID) {
    return paramSchemaID.isNull() ? null : appendDomChild(0, null, "id", paramSchemaID.toString());
  }
  
  public Node addid(String paramString) throws Exception {
    return addid(new SchemaID(paramString));
  }
  
  public void insertidAt(SchemaID paramSchemaID, int paramInt) {
    insertDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void insertidAt(String paramString, int paramInt) throws Exception {
    insertidAt(new SchemaID(paramString), paramInt);
  }
  
  public void replaceidAt(SchemaID paramSchemaID, int paramInt) {
    replaceDomChildAt(0, null, "id", paramInt, paramSchemaID.toString());
  }
  
  public void replaceidAt(String paramString, int paramInt) throws Exception {
    replaceidAt(new SchemaID(paramString), paramInt);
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
  
  public static int gettypeMinCount() {
    return 0;
  }
  
  public static int gettypeMaxCount() {
    return 1;
  }
  
  public int gettypeCount() {
    return getDomChildCount(0, null, "type");
  }
  
  public boolean hastype() {
    return hasDomChild(0, null, "type");
  }
  
  public NodeType newtype() {
    return new NodeType();
  }
  
  public NodeType gettypeAt(int paramInt) throws Exception {
    return new NodeType(getDomNodeValue(getDomChildAt(0, null, "type", paramInt)));
  }
  
  public Node getStartingtypeCursor() throws Exception {
    return getDomFirstChild(0, null, "type");
  }
  
  public Node getAdvancedtypeCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "type", paramNode);
  }
  
  public NodeType gettypeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new NodeType(getDomNodeValue(paramNode));
  }
  
  public NodeType gettype() throws Exception {
    return gettypeAt(0);
  }
  
  public void removetypeAt(int paramInt) {
    removeDomChildAt(0, null, "type", paramInt);
  }
  
  public void removetype() {
    removetypeAt(0);
  }
  
  public Node addtype(NodeType paramNodeType) {
    return paramNodeType.isNull() ? null : appendDomChild(0, null, "type", paramNodeType.toString());
  }
  
  public Node addtype(String paramString) throws Exception {
    return addtype(new NodeType(paramString));
  }
  
  public void inserttypeAt(NodeType paramNodeType, int paramInt) {
    insertDomChildAt(0, null, "type", paramInt, paramNodeType.toString());
  }
  
  public void inserttypeAt(String paramString, int paramInt) throws Exception {
    inserttypeAt(new NodeType(paramString), paramInt);
  }
  
  public void replacetypeAt(NodeType paramNodeType, int paramInt) {
    replaceDomChildAt(0, null, "type", paramInt, paramNodeType.toString());
  }
  
  public void replacetypeAt(String paramString, int paramInt) throws Exception {
    replacetypeAt(new NodeType(paramString), paramInt);
  }
  
  public static int getlayerMinCount() {
    return 0;
  }
  
  public static int getlayerMaxCount() {
    return 1;
  }
  
  public int getlayerCount() {
    return getDomChildCount(0, null, "layer");
  }
  
  public boolean haslayer() {
    return hasDomChild(0, null, "layer");
  }
  
  public ListOfNames newlayer() {
    return new ListOfNames();
  }
  
  public ListOfNames getlayerAt(int paramInt) throws Exception {
    return new ListOfNames(getDomNodeValue(getDomChildAt(0, null, "layer", paramInt)));
  }
  
  public Node getStartinglayerCursor() throws Exception {
    return getDomFirstChild(0, null, "layer");
  }
  
  public Node getAdvancedlayerCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "layer", paramNode);
  }
  
  public ListOfNames getlayerValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ListOfNames(getDomNodeValue(paramNode));
  }
  
  public ListOfNames getlayer() throws Exception {
    return getlayerAt(0);
  }
  
  public void removelayerAt(int paramInt) {
    removeDomChildAt(0, null, "layer", paramInt);
  }
  
  public void removelayer() {
    removelayerAt(0);
  }
  
  public Node addlayer(ListOfNames paramListOfNames) {
    return paramListOfNames.isNull() ? null : appendDomChild(0, null, "layer", paramListOfNames.toString());
  }
  
  public Node addlayer(String paramString) throws Exception {
    return addlayer(new ListOfNames(paramString));
  }
  
  public void insertlayerAt(ListOfNames paramListOfNames, int paramInt) {
    insertDomChildAt(0, null, "layer", paramInt, paramListOfNames.toString());
  }
  
  public void insertlayerAt(String paramString, int paramInt) throws Exception {
    insertlayerAt(new ListOfNames(paramString), paramInt);
  }
  
  public void replacelayerAt(ListOfNames paramListOfNames, int paramInt) {
    replaceDomChildAt(0, null, "layer", paramInt, paramListOfNames.toString());
  }
  
  public void replacelayerAt(String paramString, int paramInt) throws Exception {
    replacelayerAt(new ListOfNames(paramString), paramInt);
  }
  
  public static int getassetMinCount() {
    return 0;
  }
  
  public static int getassetMaxCount() {
    return 1;
  }
  
  public int getassetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public boolean hasasset() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public assetType newasset() {
    return new assetType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "asset"));
  }
  
  public assetType getassetAt(int paramInt) throws Exception {
    return new assetType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt));
  }
  
  public Node getStartingassetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset");
  }
  
  public Node getAdvancedassetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramNode);
  }
  
  public assetType getassetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new assetType(paramNode);
  }
  
  public assetType getasset() throws Exception {
    return getassetAt(0);
  }
  
  public void removeassetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt);
  }
  
  public void removeasset() {
    removeassetAt(0);
  }
  
  public Node addasset(assetType paramassetType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "asset", paramassetType);
  }
  
  public void insertassetAt(assetType paramassetType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public void replaceassetAt(assetType paramassetType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "asset", paramInt, paramassetType);
  }
  
  public static int getlookatMinCount() {
    return 1;
  }
  
  public static int getlookatMaxCount() {
    return 1;
  }
  
  public int getlookatCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat");
  }
  
  public boolean haslookat() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat");
  }
  
  public lookatType newlookat() {
    return new lookatType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "lookat"));
  }
  
  public lookatType getlookatAt(int paramInt) throws Exception {
    return new lookatType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat", paramInt));
  }
  
  public Node getStartinglookatCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat");
  }
  
  public Node getAdvancedlookatCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat", paramNode);
  }
  
  public lookatType getlookatValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new lookatType(paramNode);
  }
  
  public lookatType getlookat() throws Exception {
    return getlookatAt(0);
  }
  
  public void removelookatAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "lookat", paramInt);
  }
  
  public void removelookat() {
    removelookatAt(0);
  }
  
  public Node addlookat(lookatType paramlookatType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "lookat", paramlookatType);
  }
  
  public void insertlookatAt(lookatType paramlookatType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lookat", paramInt, paramlookatType);
  }
  
  public void replacelookatAt(lookatType paramlookatType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "lookat", paramInt, paramlookatType);
  }
  
  public static int getmatrixMinCount() {
    return 1;
  }
  
  public static int getmatrixMaxCount() {
    return 1;
  }
  
  public int getmatrixCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix");
  }
  
  public boolean hasmatrix() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix");
  }
  
  public matrixType newmatrix() {
    return new matrixType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "matrix"));
  }
  
  public matrixType getmatrixAt(int paramInt) throws Exception {
    return new matrixType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix", paramInt));
  }
  
  public Node getStartingmatrixCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix");
  }
  
  public Node getAdvancedmatrixCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix", paramNode);
  }
  
  public matrixType getmatrixValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new matrixType(paramNode);
  }
  
  public matrixType getmatrix() throws Exception {
    return getmatrixAt(0);
  }
  
  public void removematrixAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "matrix", paramInt);
  }
  
  public void removematrix() {
    removematrixAt(0);
  }
  
  public Node addmatrix(matrixType parammatrixType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "matrix", parammatrixType);
  }
  
  public void insertmatrixAt(matrixType parammatrixType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "matrix", paramInt, parammatrixType);
  }
  
  public void replacematrixAt(matrixType parammatrixType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "matrix", paramInt, parammatrixType);
  }
  
  public static int getrotateMinCount() {
    return 1;
  }
  
  public static int getrotateMaxCount() {
    return 1;
  }
  
  public int getrotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public boolean hasrotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public rotateType newrotate() {
    return new rotateType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "rotate"));
  }
  
  public rotateType getrotateAt(int paramInt) throws Exception {
    return new rotateType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt));
  }
  
  public Node getStartingrotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate");
  }
  
  public Node getAdvancedrotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramNode);
  }
  
  public rotateType getrotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new rotateType(paramNode);
  }
  
  public rotateType getrotate() throws Exception {
    return getrotateAt(0);
  }
  
  public void removerotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt);
  }
  
  public void removerotate() {
    removerotateAt(0);
  }
  
  public Node addrotate(rotateType paramrotateType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramrotateType);
  }
  
  public void insertrotateAt(rotateType paramrotateType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
  }
  
  public void replacerotateAt(rotateType paramrotateType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "rotate", paramInt, paramrotateType);
  }
  
  public static int getscaleMinCount() {
    return 1;
  }
  
  public static int getscaleMaxCount() {
    return 1;
  }
  
  public int getscaleCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "scale");
  }
  
  public boolean hasscale() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scale");
  }
  
  public TargetableFloat3 newscale() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "scale"));
  }
  
  public TargetableFloat3 getscaleAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scale", paramInt));
  }
  
  public Node getStartingscaleCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scale");
  }
  
  public Node getAdvancedscaleCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "scale", paramNode);
  }
  
  public TargetableFloat3 getscaleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getscale() throws Exception {
    return getscaleAt(0);
  }
  
  public void removescaleAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "scale", paramInt);
  }
  
  public void removescale() {
    removescaleAt(0);
  }
  
  public Node addscale(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "scale", paramTargetableFloat3);
  }
  
  public void insertscaleAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scale", paramInt, paramTargetableFloat3);
  }
  
  public void replacescaleAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "scale", paramInt, paramTargetableFloat3);
  }
  
  public static int getskewMinCount() {
    return 1;
  }
  
  public static int getskewMaxCount() {
    return 1;
  }
  
  public int getskewCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "skew");
  }
  
  public boolean hasskew() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skew");
  }
  
  public skewType newskew() {
    return new skewType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "skew"));
  }
  
  public skewType getskewAt(int paramInt) throws Exception {
    return new skewType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skew", paramInt));
  }
  
  public Node getStartingskewCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skew");
  }
  
  public Node getAdvancedskewCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "skew", paramNode);
  }
  
  public skewType getskewValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new skewType(paramNode);
  }
  
  public skewType getskew() throws Exception {
    return getskewAt(0);
  }
  
  public void removeskewAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "skew", paramInt);
  }
  
  public void removeskew() {
    removeskewAt(0);
  }
  
  public Node addskew(skewType paramskewType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "skew", paramskewType);
  }
  
  public void insertskewAt(skewType paramskewType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "skew", paramInt, paramskewType);
  }
  
  public void replaceskewAt(skewType paramskewType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "skew", paramInt, paramskewType);
  }
  
  public static int gettranslateMinCount() {
    return 1;
  }
  
  public static int gettranslateMaxCount() {
    return 1;
  }
  
  public int gettranslateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public boolean hastranslate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public TargetableFloat3 newtranslate() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "translate"));
  }
  
  public TargetableFloat3 gettranslateAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt));
  }
  
  public Node getStartingtranslateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate");
  }
  
  public Node getAdvancedtranslateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramNode);
  }
  
  public TargetableFloat3 gettranslateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 gettranslate() throws Exception {
    return gettranslateAt(0);
  }
  
  public void removetranslateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt);
  }
  
  public void removetranslate() {
    removetranslateAt(0);
  }
  
  public Node addtranslate(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "translate", paramTargetableFloat3);
  }
  
  public void inserttranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public void replacetranslateAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "translate", paramInt, paramTargetableFloat3);
  }
  
  public static int getinstance_cameraMinCount() {
    return 0;
  }
  
  public static int getinstance_cameraMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_cameraCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera");
  }
  
  public boolean hasinstance_camera() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera");
  }
  
  public InstanceWithExtra newinstance_camera() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_camera"));
  }
  
  public InstanceWithExtra getinstance_cameraAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera", paramInt));
  }
  
  public Node getStartinginstance_cameraCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera");
  }
  
  public Node getAdvancedinstance_cameraCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera", paramNode);
  }
  
  public InstanceWithExtra getinstance_cameraValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_camera() throws Exception {
    return getinstance_cameraAt(0);
  }
  
  public void removeinstance_cameraAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_camera", paramInt);
  }
  
  public void removeinstance_camera() {
    while (hasinstance_camera())
      removeinstance_cameraAt(0); 
  }
  
  public Node addinstance_camera(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_camera", paramInstanceWithExtra);
  }
  
  public void insertinstance_cameraAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_camera", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_cameraAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_camera", paramInt, paramInstanceWithExtra);
  }
  
  public static int getinstance_controllerMinCount() {
    return 0;
  }
  
  public static int getinstance_controllerMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_controllerCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller");
  }
  
  public boolean hasinstance_controller() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller");
  }
  
  public instance_controllerType newinstance_controller() {
    return new instance_controllerType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_controller"));
  }
  
  public instance_controllerType getinstance_controllerAt(int paramInt) throws Exception {
    return new instance_controllerType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller", paramInt));
  }
  
  public Node getStartinginstance_controllerCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller");
  }
  
  public Node getAdvancedinstance_controllerCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller", paramNode);
  }
  
  public instance_controllerType getinstance_controllerValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_controllerType(paramNode);
  }
  
  public instance_controllerType getinstance_controller() throws Exception {
    return getinstance_controllerAt(0);
  }
  
  public void removeinstance_controllerAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_controller", paramInt);
  }
  
  public void removeinstance_controller() {
    while (hasinstance_controller())
      removeinstance_controllerAt(0); 
  }
  
  public Node addinstance_controller(instance_controllerType paraminstance_controllerType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_controller", paraminstance_controllerType);
  }
  
  public void insertinstance_controllerAt(instance_controllerType paraminstance_controllerType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_controller", paramInt, paraminstance_controllerType);
  }
  
  public void replaceinstance_controllerAt(instance_controllerType paraminstance_controllerType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_controller", paramInt, paraminstance_controllerType);
  }
  
  public static int getinstance_geometryMinCount() {
    return 0;
  }
  
  public static int getinstance_geometryMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_geometryCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry");
  }
  
  public boolean hasinstance_geometry() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry");
  }
  
  public instance_geometryType newinstance_geometry() {
    return new instance_geometryType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry"));
  }
  
  public instance_geometryType getinstance_geometryAt(int paramInt) throws Exception {
    return new instance_geometryType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt));
  }
  
  public Node getStartinginstance_geometryCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry");
  }
  
  public Node getAdvancedinstance_geometryCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramNode);
  }
  
  public instance_geometryType getinstance_geometryValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new instance_geometryType(paramNode);
  }
  
  public instance_geometryType getinstance_geometry() throws Exception {
    return getinstance_geometryAt(0);
  }
  
  public void removeinstance_geometryAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt);
  }
  
  public void removeinstance_geometry() {
    while (hasinstance_geometry())
      removeinstance_geometryAt(0); 
  }
  
  public Node addinstance_geometry(instance_geometryType paraminstance_geometryType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paraminstance_geometryType);
  }
  
  public void insertinstance_geometryAt(instance_geometryType paraminstance_geometryType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt, paraminstance_geometryType);
  }
  
  public void replaceinstance_geometryAt(instance_geometryType paraminstance_geometryType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_geometry", paramInt, paraminstance_geometryType);
  }
  
  public static int getinstance_lightMinCount() {
    return 0;
  }
  
  public static int getinstance_lightMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_lightCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light");
  }
  
  public boolean hasinstance_light() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light");
  }
  
  public InstanceWithExtra newinstance_light() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_light"));
  }
  
  public InstanceWithExtra getinstance_lightAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light", paramInt));
  }
  
  public Node getStartinginstance_lightCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light");
  }
  
  public Node getAdvancedinstance_lightCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light", paramNode);
  }
  
  public InstanceWithExtra getinstance_lightValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_light() throws Exception {
    return getinstance_lightAt(0);
  }
  
  public void removeinstance_lightAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_light", paramInt);
  }
  
  public void removeinstance_light() {
    while (hasinstance_light())
      removeinstance_lightAt(0); 
  }
  
  public Node addinstance_light(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_light", paramInstanceWithExtra);
  }
  
  public void insertinstance_lightAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_light", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_lightAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_light", paramInt, paramInstanceWithExtra);
  }
  
  public static int getinstance_nodeMinCount() {
    return 0;
  }
  
  public static int getinstance_nodeMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getinstance_nodeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node");
  }
  
  public boolean hasinstance_node() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node");
  }
  
  public InstanceWithExtra newinstance_node() {
    return new InstanceWithExtra(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "instance_node"));
  }
  
  public InstanceWithExtra getinstance_nodeAt(int paramInt) throws Exception {
    return new InstanceWithExtra(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node", paramInt));
  }
  
  public Node getStartinginstance_nodeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node");
  }
  
  public Node getAdvancedinstance_nodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node", paramNode);
  }
  
  public InstanceWithExtra getinstance_nodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new InstanceWithExtra(paramNode);
  }
  
  public InstanceWithExtra getinstance_node() throws Exception {
    return getinstance_nodeAt(0);
  }
  
  public void removeinstance_nodeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "instance_node", paramInt);
  }
  
  public void removeinstance_node() {
    while (hasinstance_node())
      removeinstance_nodeAt(0); 
  }
  
  public Node addinstance_node(InstanceWithExtra paramInstanceWithExtra) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "instance_node", paramInstanceWithExtra);
  }
  
  public void insertinstance_nodeAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_node", paramInt, paramInstanceWithExtra);
  }
  
  public void replaceinstance_nodeAt(InstanceWithExtra paramInstanceWithExtra, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "instance_node", paramInt, paramInstanceWithExtra);
  }
  
  public static int getnodeMinCount() {
    return 0;
  }
  
  public static int getnodeMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getnodeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "node");
  }
  
  public boolean hasnode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "node");
  }
  
  public nodeType2 newnode() {
    return new nodeType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "node"));
  }
  
  public nodeType2 getnodeAt(int paramInt) throws Exception {
    return new nodeType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "node", paramInt));
  }
  
  public Node getStartingnodeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "node");
  }
  
  public Node getAdvancednodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "node", paramNode);
  }
  
  public nodeType2 getnodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new nodeType2(paramNode);
  }
  
  public nodeType2 getnode() throws Exception {
    return getnodeAt(0);
  }
  
  public void removenodeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "node", paramInt);
  }
  
  public void removenode() {
    while (hasnode())
      removenodeAt(0); 
  }
  
  public Node addnode(nodeType2 paramnodeType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "node", paramnodeType2);
  }
  
  public void insertnodeAt(nodeType2 paramnodeType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "node", paramInt, paramnodeType2);
  }
  
  public void replacenodeAt(nodeType2 paramnodeType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "node", paramInt, paramnodeType2);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\nodeType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */