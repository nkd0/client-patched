package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNCName;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class rigid_constraintType extends Node {
  public rigid_constraintType(rigid_constraintType paramrigid_constraintType) {
    super(paramrigid_constraintType);
  }
  
  public rigid_constraintType(Node paramNode) {
    super(paramNode);
  }
  
  public rigid_constraintType(Document paramDocument) {
    super(paramDocument);
  }
  
  public rigid_constraintType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "sid"); node != null; node = getDomNextChild(0, null, "sid", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(0, null, "name"); node != null; node = getDomNextChild(0, null, "name", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", node)) {
      internalAdjustPrefix(node, true);
      (new ref_attachmentType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment", node)) {
      internalAdjustPrefix(node, true);
      (new attachmentType(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", node)) {
      internalAdjustPrefix(node, true);
      (new technique_commonType8(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", node)) {
      internalAdjustPrefix(node, true);
      (new techniqueType5(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "extra", node)) {
      internalAdjustPrefix(node, true);
      (new extraType(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "rigid_constraint");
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
  
  public static int getref_attachmentMinCount() {
    return 1;
  }
  
  public static int getref_attachmentMaxCount() {
    return 1;
  }
  
  public int getref_attachmentCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment");
  }
  
  public boolean hasref_attachment() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment");
  }
  
  public ref_attachmentType newref_attachment() {
    return new ref_attachmentType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ref_attachment"));
  }
  
  public ref_attachmentType getref_attachmentAt(int paramInt) throws Exception {
    return new ref_attachmentType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", paramInt));
  }
  
  public Node getStartingref_attachmentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment");
  }
  
  public Node getAdvancedref_attachmentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", paramNode);
  }
  
  public ref_attachmentType getref_attachmentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new ref_attachmentType(paramNode);
  }
  
  public ref_attachmentType getref_attachment() throws Exception {
    return getref_attachmentAt(0);
  }
  
  public void removeref_attachmentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", paramInt);
  }
  
  public void removeref_attachment() {
    removeref_attachmentAt(0);
  }
  
  public Node addref_attachment(ref_attachmentType paramref_attachmentType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", paramref_attachmentType);
  }
  
  public void insertref_attachmentAt(ref_attachmentType paramref_attachmentType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", paramInt, paramref_attachmentType);
  }
  
  public void replaceref_attachmentAt(ref_attachmentType paramref_attachmentType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ref_attachment", paramInt, paramref_attachmentType);
  }
  
  public static int getattachmentMinCount() {
    return 1;
  }
  
  public static int getattachmentMaxCount() {
    return 1;
  }
  
  public int getattachmentCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment");
  }
  
  public boolean hasattachment() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment");
  }
  
  public attachmentType newattachment() {
    return new attachmentType(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "attachment"));
  }
  
  public attachmentType getattachmentAt(int paramInt) throws Exception {
    return new attachmentType(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment", paramInt));
  }
  
  public Node getStartingattachmentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment");
  }
  
  public Node getAdvancedattachmentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment", paramNode);
  }
  
  public attachmentType getattachmentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new attachmentType(paramNode);
  }
  
  public attachmentType getattachment() throws Exception {
    return getattachmentAt(0);
  }
  
  public void removeattachmentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "attachment", paramInt);
  }
  
  public void removeattachment() {
    removeattachmentAt(0);
  }
  
  public Node addattachment(attachmentType paramattachmentType) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "attachment", paramattachmentType);
  }
  
  public void insertattachmentAt(attachmentType paramattachmentType, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "attachment", paramInt, paramattachmentType);
  }
  
  public void replaceattachmentAt(attachmentType paramattachmentType, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "attachment", paramInt, paramattachmentType);
  }
  
  public static int gettechnique_commonMinCount() {
    return 1;
  }
  
  public static int gettechnique_commonMaxCount() {
    return 1;
  }
  
  public int gettechnique_commonCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public boolean hastechnique_common() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public technique_commonType8 newtechnique_common() {
    return new technique_commonType8(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique_common"));
  }
  
  public technique_commonType8 gettechnique_commonAt(int paramInt) throws Exception {
    return new technique_commonType8(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt));
  }
  
  public Node getStartingtechnique_commonCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common");
  }
  
  public Node getAdvancedtechnique_commonCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramNode);
  }
  
  public technique_commonType8 gettechnique_commonValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new technique_commonType8(paramNode);
  }
  
  public technique_commonType8 gettechnique_common() throws Exception {
    return gettechnique_commonAt(0);
  }
  
  public void removetechnique_commonAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt);
  }
  
  public void removetechnique_common() {
    removetechnique_commonAt(0);
  }
  
  public Node addtechnique_common(technique_commonType8 paramtechnique_commonType8) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramtechnique_commonType8);
  }
  
  public void inserttechnique_commonAt(technique_commonType8 paramtechnique_commonType8, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType8);
  }
  
  public void replacetechnique_commonAt(technique_commonType8 paramtechnique_commonType8, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique_common", paramInt, paramtechnique_commonType8);
  }
  
  public static int gettechniqueMinCount() {
    return 0;
  }
  
  public static int gettechniqueMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int gettechniqueCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public boolean hastechnique() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public techniqueType5 newtechnique() {
    return new techniqueType5(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "technique"));
  }
  
  public techniqueType5 gettechniqueAt(int paramInt) throws Exception {
    return new techniqueType5(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt));
  }
  
  public Node getStartingtechniqueCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique");
  }
  
  public Node getAdvancedtechniqueCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramNode);
  }
  
  public techniqueType5 gettechniqueValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new techniqueType5(paramNode);
  }
  
  public techniqueType5 gettechnique() throws Exception {
    return gettechniqueAt(0);
  }
  
  public void removetechniqueAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt);
  }
  
  public void removetechnique() {
    while (hastechnique())
      removetechniqueAt(0); 
  }
  
  public Node addtechnique(techniqueType5 paramtechniqueType5) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "technique", paramtechniqueType5);
  }
  
  public void inserttechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
  }
  
  public void replacetechniqueAt(techniqueType5 paramtechniqueType5, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "technique", paramInt, paramtechniqueType5);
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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\rigid_constraintType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */