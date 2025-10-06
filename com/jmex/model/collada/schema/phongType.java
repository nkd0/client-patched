package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class phongType extends Node {
  public phongType(phongType paramphongType) {
    super(paramphongType);
  }
  
  public phongType(Node paramNode) {
    super(paramNode);
  }
  
  public phongType(Document paramDocument) {
    super(paramDocument);
  }
  
  public phongType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "emission"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "emission", node)) {
      internalAdjustPrefix(node, true);
      (new common_color_or_texture_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", node)) {
      internalAdjustPrefix(node, true);
      (new common_color_or_texture_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse", node)) {
      internalAdjustPrefix(node, true);
      (new common_color_or_texture_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "specular"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "specular", node)) {
      internalAdjustPrefix(node, true);
      (new common_color_or_texture_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess", node)) {
      internalAdjustPrefix(node, true);
      (new common_float_or_param_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective", node)) {
      internalAdjustPrefix(node, true);
      (new common_color_or_texture_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity", node)) {
      internalAdjustPrefix(node, true);
      (new common_float_or_param_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent", node)) {
      internalAdjustPrefix(node, true);
      (new common_transparent_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency", node)) {
      internalAdjustPrefix(node, true);
      (new common_float_or_param_type(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", node)) {
      internalAdjustPrefix(node, true);
      (new common_float_or_param_type(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "phong");
  }
  
  public static int getemissionMinCount() {
    return 0;
  }
  
  public static int getemissionMaxCount() {
    return 1;
  }
  
  public int getemissionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "emission");
  }
  
  public boolean hasemission() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "emission");
  }
  
  public common_color_or_texture_type newemission() {
    return new common_color_or_texture_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "emission"));
  }
  
  public common_color_or_texture_type getemissionAt(int paramInt) throws Exception {
    return new common_color_or_texture_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "emission", paramInt));
  }
  
  public Node getStartingemissionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "emission");
  }
  
  public Node getAdvancedemissionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "emission", paramNode);
  }
  
  public common_color_or_texture_type getemissionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_color_or_texture_type(paramNode);
  }
  
  public common_color_or_texture_type getemission() throws Exception {
    return getemissionAt(0);
  }
  
  public void removeemissionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "emission", paramInt);
  }
  
  public void removeemission() {
    removeemissionAt(0);
  }
  
  public Node addemission(common_color_or_texture_type paramcommon_color_or_texture_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "emission", paramcommon_color_or_texture_type);
  }
  
  public void insertemissionAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "emission", paramInt, paramcommon_color_or_texture_type);
  }
  
  public void replaceemissionAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "emission", paramInt, paramcommon_color_or_texture_type);
  }
  
  public static int getambientMinCount() {
    return 0;
  }
  
  public static int getambientMaxCount() {
    return 1;
  }
  
  public int getambientCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient");
  }
  
  public boolean hasambient() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient");
  }
  
  public common_color_or_texture_type newambient() {
    return new common_color_or_texture_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "ambient"));
  }
  
  public common_color_or_texture_type getambientAt(int paramInt) throws Exception {
    return new common_color_or_texture_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt));
  }
  
  public Node getStartingambientCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient");
  }
  
  public Node getAdvancedambientCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", paramNode);
  }
  
  public common_color_or_texture_type getambientValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_color_or_texture_type(paramNode);
  }
  
  public common_color_or_texture_type getambient() throws Exception {
    return getambientAt(0);
  }
  
  public void removeambientAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt);
  }
  
  public void removeambient() {
    removeambientAt(0);
  }
  
  public Node addambient(common_color_or_texture_type paramcommon_color_or_texture_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "ambient", paramcommon_color_or_texture_type);
  }
  
  public void insertambientAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt, paramcommon_color_or_texture_type);
  }
  
  public void replaceambientAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "ambient", paramInt, paramcommon_color_or_texture_type);
  }
  
  public static int getdiffuseMinCount() {
    return 0;
  }
  
  public static int getdiffuseMaxCount() {
    return 1;
  }
  
  public int getdiffuseCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse");
  }
  
  public boolean hasdiffuse() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse");
  }
  
  public common_color_or_texture_type newdiffuse() {
    return new common_color_or_texture_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "diffuse"));
  }
  
  public common_color_or_texture_type getdiffuseAt(int paramInt) throws Exception {
    return new common_color_or_texture_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse", paramInt));
  }
  
  public Node getStartingdiffuseCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse");
  }
  
  public Node getAdvanceddiffuseCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse", paramNode);
  }
  
  public common_color_or_texture_type getdiffuseValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_color_or_texture_type(paramNode);
  }
  
  public common_color_or_texture_type getdiffuse() throws Exception {
    return getdiffuseAt(0);
  }
  
  public void removediffuseAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "diffuse", paramInt);
  }
  
  public void removediffuse() {
    removediffuseAt(0);
  }
  
  public Node adddiffuse(common_color_or_texture_type paramcommon_color_or_texture_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "diffuse", paramcommon_color_or_texture_type);
  }
  
  public void insertdiffuseAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "diffuse", paramInt, paramcommon_color_or_texture_type);
  }
  
  public void replacediffuseAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "diffuse", paramInt, paramcommon_color_or_texture_type);
  }
  
  public static int getspecularMinCount() {
    return 0;
  }
  
  public static int getspecularMaxCount() {
    return 1;
  }
  
  public int getspecularCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "specular");
  }
  
  public boolean hasspecular() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "specular");
  }
  
  public common_color_or_texture_type newspecular() {
    return new common_color_or_texture_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "specular"));
  }
  
  public common_color_or_texture_type getspecularAt(int paramInt) throws Exception {
    return new common_color_or_texture_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "specular", paramInt));
  }
  
  public Node getStartingspecularCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "specular");
  }
  
  public Node getAdvancedspecularCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "specular", paramNode);
  }
  
  public common_color_or_texture_type getspecularValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_color_or_texture_type(paramNode);
  }
  
  public common_color_or_texture_type getspecular() throws Exception {
    return getspecularAt(0);
  }
  
  public void removespecularAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "specular", paramInt);
  }
  
  public void removespecular() {
    removespecularAt(0);
  }
  
  public Node addspecular(common_color_or_texture_type paramcommon_color_or_texture_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "specular", paramcommon_color_or_texture_type);
  }
  
  public void insertspecularAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "specular", paramInt, paramcommon_color_or_texture_type);
  }
  
  public void replacespecularAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "specular", paramInt, paramcommon_color_or_texture_type);
  }
  
  public static int getshininessMinCount() {
    return 0;
  }
  
  public static int getshininessMaxCount() {
    return 1;
  }
  
  public int getshininessCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess");
  }
  
  public boolean hasshininess() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess");
  }
  
  public common_float_or_param_type newshininess() {
    return new common_float_or_param_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "shininess"));
  }
  
  public common_float_or_param_type getshininessAt(int paramInt) throws Exception {
    return new common_float_or_param_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess", paramInt));
  }
  
  public Node getStartingshininessCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess");
  }
  
  public Node getAdvancedshininessCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess", paramNode);
  }
  
  public common_float_or_param_type getshininessValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_float_or_param_type(paramNode);
  }
  
  public common_float_or_param_type getshininess() throws Exception {
    return getshininessAt(0);
  }
  
  public void removeshininessAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "shininess", paramInt);
  }
  
  public void removeshininess() {
    removeshininessAt(0);
  }
  
  public Node addshininess(common_float_or_param_type paramcommon_float_or_param_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "shininess", paramcommon_float_or_param_type);
  }
  
  public void insertshininessAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shininess", paramInt, paramcommon_float_or_param_type);
  }
  
  public void replaceshininessAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "shininess", paramInt, paramcommon_float_or_param_type);
  }
  
  public static int getreflectiveMinCount() {
    return 0;
  }
  
  public static int getreflectiveMaxCount() {
    return 1;
  }
  
  public int getreflectiveCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective");
  }
  
  public boolean hasreflective() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective");
  }
  
  public common_color_or_texture_type newreflective() {
    return new common_color_or_texture_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "reflective"));
  }
  
  public common_color_or_texture_type getreflectiveAt(int paramInt) throws Exception {
    return new common_color_or_texture_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective", paramInt));
  }
  
  public Node getStartingreflectiveCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective");
  }
  
  public Node getAdvancedreflectiveCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective", paramNode);
  }
  
  public common_color_or_texture_type getreflectiveValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_color_or_texture_type(paramNode);
  }
  
  public common_color_or_texture_type getreflective() throws Exception {
    return getreflectiveAt(0);
  }
  
  public void removereflectiveAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "reflective", paramInt);
  }
  
  public void removereflective() {
    removereflectiveAt(0);
  }
  
  public Node addreflective(common_color_or_texture_type paramcommon_color_or_texture_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "reflective", paramcommon_color_or_texture_type);
  }
  
  public void insertreflectiveAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "reflective", paramInt, paramcommon_color_or_texture_type);
  }
  
  public void replacereflectiveAt(common_color_or_texture_type paramcommon_color_or_texture_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "reflective", paramInt, paramcommon_color_or_texture_type);
  }
  
  public static int getreflectivityMinCount() {
    return 0;
  }
  
  public static int getreflectivityMaxCount() {
    return 1;
  }
  
  public int getreflectivityCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity");
  }
  
  public boolean hasreflectivity() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity");
  }
  
  public common_float_or_param_type newreflectivity() {
    return new common_float_or_param_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "reflectivity"));
  }
  
  public common_float_or_param_type getreflectivityAt(int paramInt) throws Exception {
    return new common_float_or_param_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity", paramInt));
  }
  
  public Node getStartingreflectivityCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity");
  }
  
  public Node getAdvancedreflectivityCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity", paramNode);
  }
  
  public common_float_or_param_type getreflectivityValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_float_or_param_type(paramNode);
  }
  
  public common_float_or_param_type getreflectivity() throws Exception {
    return getreflectivityAt(0);
  }
  
  public void removereflectivityAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "reflectivity", paramInt);
  }
  
  public void removereflectivity() {
    removereflectivityAt(0);
  }
  
  public Node addreflectivity(common_float_or_param_type paramcommon_float_or_param_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "reflectivity", paramcommon_float_or_param_type);
  }
  
  public void insertreflectivityAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "reflectivity", paramInt, paramcommon_float_or_param_type);
  }
  
  public void replacereflectivityAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "reflectivity", paramInt, paramcommon_float_or_param_type);
  }
  
  public static int gettransparentMinCount() {
    return 0;
  }
  
  public static int gettransparentMaxCount() {
    return 1;
  }
  
  public int gettransparentCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent");
  }
  
  public boolean hastransparent() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent");
  }
  
  public common_transparent_type newtransparent() {
    return new common_transparent_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "transparent"));
  }
  
  public common_transparent_type gettransparentAt(int paramInt) throws Exception {
    return new common_transparent_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent", paramInt));
  }
  
  public Node getStartingtransparentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent");
  }
  
  public Node getAdvancedtransparentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent", paramNode);
  }
  
  public common_transparent_type gettransparentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_transparent_type(paramNode);
  }
  
  public common_transparent_type gettransparent() throws Exception {
    return gettransparentAt(0);
  }
  
  public void removetransparentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "transparent", paramInt);
  }
  
  public void removetransparent() {
    removetransparentAt(0);
  }
  
  public Node addtransparent(common_transparent_type paramcommon_transparent_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "transparent", paramcommon_transparent_type);
  }
  
  public void inserttransparentAt(common_transparent_type paramcommon_transparent_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "transparent", paramInt, paramcommon_transparent_type);
  }
  
  public void replacetransparentAt(common_transparent_type paramcommon_transparent_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "transparent", paramInt, paramcommon_transparent_type);
  }
  
  public static int gettransparencyMinCount() {
    return 0;
  }
  
  public static int gettransparencyMaxCount() {
    return 1;
  }
  
  public int gettransparencyCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency");
  }
  
  public boolean hastransparency() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency");
  }
  
  public common_float_or_param_type newtransparency() {
    return new common_float_or_param_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "transparency"));
  }
  
  public common_float_or_param_type gettransparencyAt(int paramInt) throws Exception {
    return new common_float_or_param_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency", paramInt));
  }
  
  public Node getStartingtransparencyCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency");
  }
  
  public Node getAdvancedtransparencyCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency", paramNode);
  }
  
  public common_float_or_param_type gettransparencyValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_float_or_param_type(paramNode);
  }
  
  public common_float_or_param_type gettransparency() throws Exception {
    return gettransparencyAt(0);
  }
  
  public void removetransparencyAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "transparency", paramInt);
  }
  
  public void removetransparency() {
    removetransparencyAt(0);
  }
  
  public Node addtransparency(common_float_or_param_type paramcommon_float_or_param_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "transparency", paramcommon_float_or_param_type);
  }
  
  public void inserttransparencyAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "transparency", paramInt, paramcommon_float_or_param_type);
  }
  
  public void replacetransparencyAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "transparency", paramInt, paramcommon_float_or_param_type);
  }
  
  public static int getindex_of_refractionMinCount() {
    return 0;
  }
  
  public static int getindex_of_refractionMaxCount() {
    return 1;
  }
  
  public int getindex_of_refractionCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction");
  }
  
  public boolean hasindex_of_refraction() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction");
  }
  
  public common_float_or_param_type newindex_of_refraction() {
    return new common_float_or_param_type(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction"));
  }
  
  public common_float_or_param_type getindex_of_refractionAt(int paramInt) throws Exception {
    return new common_float_or_param_type(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", paramInt));
  }
  
  public Node getStartingindex_of_refractionCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction");
  }
  
  public Node getAdvancedindex_of_refractionCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", paramNode);
  }
  
  public common_float_or_param_type getindex_of_refractionValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new common_float_or_param_type(paramNode);
  }
  
  public common_float_or_param_type getindex_of_refraction() throws Exception {
    return getindex_of_refractionAt(0);
  }
  
  public void removeindex_of_refractionAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", paramInt);
  }
  
  public void removeindex_of_refraction() {
    removeindex_of_refractionAt(0);
  }
  
  public Node addindex_of_refraction(common_float_or_param_type paramcommon_float_or_param_type) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", paramcommon_float_or_param_type);
  }
  
  public void insertindex_of_refractionAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", paramInt, paramcommon_float_or_param_type);
  }
  
  public void replaceindex_of_refractionAt(common_float_or_param_type paramcommon_float_or_param_type, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "index_of_refraction", paramInt, paramcommon_float_or_param_type);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\phongType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */