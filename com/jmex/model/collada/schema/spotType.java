package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class spotType extends Node {
  public spotType(spotType paramspotType) {
    super(paramspotType);
  }
  
  public spotType(Node paramNode) {
    super(paramNode);
  }
  
  public spotType(Document paramDocument) {
    super(paramDocument);
  }
  
  public spotType(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat3(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", node)) {
      internalAdjustPrefix(node, true);
      (new TargetableFloat(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "spot");
  }
  
  public static int getcolorMinCount() {
    return 1;
  }
  
  public static int getcolorMaxCount() {
    return 1;
  }
  
  public int getcolorCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public boolean hascolor() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public TargetableFloat3 newcolor() {
    return new TargetableFloat3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "color"));
  }
  
  public TargetableFloat3 getcolorAt(int paramInt) throws Exception {
    return new TargetableFloat3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramInt));
  }
  
  public Node getStartingcolorCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color");
  }
  
  public Node getAdvancedcolorCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramNode);
  }
  
  public TargetableFloat3 getcolorValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat3(paramNode);
  }
  
  public TargetableFloat3 getcolor() throws Exception {
    return getcolorAt(0);
  }
  
  public void removecolorAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "color", paramInt);
  }
  
  public void removecolor() {
    removecolorAt(0);
  }
  
  public Node addcolor(TargetableFloat3 paramTargetableFloat3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "color", paramTargetableFloat3);
  }
  
  public void insertcolorAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color", paramInt, paramTargetableFloat3);
  }
  
  public void replacecolorAt(TargetableFloat3 paramTargetableFloat3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "color", paramInt, paramTargetableFloat3);
  }
  
  public static int getconstant_attenuationMinCount() {
    return 0;
  }
  
  public static int getconstant_attenuationMaxCount() {
    return 1;
  }
  
  public int getconstant_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation");
  }
  
  public boolean hasconstant_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation");
  }
  
  public TargetableFloat newconstant_attenuation() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation"));
  }
  
  public TargetableFloat getconstant_attenuationAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", paramInt));
  }
  
  public Node getStartingconstant_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation");
  }
  
  public Node getAdvancedconstant_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", paramNode);
  }
  
  public TargetableFloat getconstant_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getconstant_attenuation() throws Exception {
    return getconstant_attenuationAt(0);
  }
  
  public void removeconstant_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", paramInt);
  }
  
  public void removeconstant_attenuation() {
    removeconstant_attenuationAt(0);
  }
  
  public Node addconstant_attenuation(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", paramTargetableFloat);
  }
  
  public void insertconstant_attenuationAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", paramInt, paramTargetableFloat);
  }
  
  public void replaceconstant_attenuationAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "constant_attenuation", paramInt, paramTargetableFloat);
  }
  
  public static int getlinear_attenuationMinCount() {
    return 0;
  }
  
  public static int getlinear_attenuationMaxCount() {
    return 1;
  }
  
  public int getlinear_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation");
  }
  
  public boolean haslinear_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation");
  }
  
  public TargetableFloat newlinear_attenuation() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation"));
  }
  
  public TargetableFloat getlinear_attenuationAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", paramInt));
  }
  
  public Node getStartinglinear_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation");
  }
  
  public Node getAdvancedlinear_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", paramNode);
  }
  
  public TargetableFloat getlinear_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getlinear_attenuation() throws Exception {
    return getlinear_attenuationAt(0);
  }
  
  public void removelinear_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", paramInt);
  }
  
  public void removelinear_attenuation() {
    removelinear_attenuationAt(0);
  }
  
  public Node addlinear_attenuation(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", paramTargetableFloat);
  }
  
  public void insertlinear_attenuationAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", paramInt, paramTargetableFloat);
  }
  
  public void replacelinear_attenuationAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "linear_attenuation", paramInt, paramTargetableFloat);
  }
  
  public static int getquadratic_attenuationMinCount() {
    return 0;
  }
  
  public static int getquadratic_attenuationMaxCount() {
    return 1;
  }
  
  public int getquadratic_attenuationCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation");
  }
  
  public boolean hasquadratic_attenuation() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation");
  }
  
  public TargetableFloat newquadratic_attenuation() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation"));
  }
  
  public TargetableFloat getquadratic_attenuationAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", paramInt));
  }
  
  public Node getStartingquadratic_attenuationCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation");
  }
  
  public Node getAdvancedquadratic_attenuationCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", paramNode);
  }
  
  public TargetableFloat getquadratic_attenuationValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getquadratic_attenuation() throws Exception {
    return getquadratic_attenuationAt(0);
  }
  
  public void removequadratic_attenuationAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", paramInt);
  }
  
  public void removequadratic_attenuation() {
    removequadratic_attenuationAt(0);
  }
  
  public Node addquadratic_attenuation(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", paramTargetableFloat);
  }
  
  public void insertquadratic_attenuationAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", paramInt, paramTargetableFloat);
  }
  
  public void replacequadratic_attenuationAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "quadratic_attenuation", paramInt, paramTargetableFloat);
  }
  
  public static int getfalloff_angleMinCount() {
    return 0;
  }
  
  public static int getfalloff_angleMaxCount() {
    return 1;
  }
  
  public int getfalloff_angleCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle");
  }
  
  public boolean hasfalloff_angle() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle");
  }
  
  public TargetableFloat newfalloff_angle() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "falloff_angle"));
  }
  
  public TargetableFloat getfalloff_angleAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", paramInt));
  }
  
  public Node getStartingfalloff_angleCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle");
  }
  
  public Node getAdvancedfalloff_angleCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", paramNode);
  }
  
  public TargetableFloat getfalloff_angleValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getfalloff_angle() throws Exception {
    return getfalloff_angleAt(0);
  }
  
  public void removefalloff_angleAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", paramInt);
  }
  
  public void removefalloff_angle() {
    removefalloff_angleAt(0);
  }
  
  public Node addfalloff_angle(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", paramTargetableFloat);
  }
  
  public void insertfalloff_angleAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", paramInt, paramTargetableFloat);
  }
  
  public void replacefalloff_angleAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "falloff_angle", paramInt, paramTargetableFloat);
  }
  
  public static int getfalloff_exponentMinCount() {
    return 0;
  }
  
  public static int getfalloff_exponentMaxCount() {
    return 1;
  }
  
  public int getfalloff_exponentCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent");
  }
  
  public boolean hasfalloff_exponent() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent");
  }
  
  public TargetableFloat newfalloff_exponent() {
    return new TargetableFloat(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent"));
  }
  
  public TargetableFloat getfalloff_exponentAt(int paramInt) throws Exception {
    return new TargetableFloat(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", paramInt));
  }
  
  public Node getStartingfalloff_exponentCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent");
  }
  
  public Node getAdvancedfalloff_exponentCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", paramNode);
  }
  
  public TargetableFloat getfalloff_exponentValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new TargetableFloat(paramNode);
  }
  
  public TargetableFloat getfalloff_exponent() throws Exception {
    return getfalloff_exponentAt(0);
  }
  
  public void removefalloff_exponentAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", paramInt);
  }
  
  public void removefalloff_exponent() {
    removefalloff_exponentAt(0);
  }
  
  public Node addfalloff_exponent(TargetableFloat paramTargetableFloat) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", paramTargetableFloat);
  }
  
  public void insertfalloff_exponentAt(TargetableFloat paramTargetableFloat, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", paramInt, paramTargetableFloat);
  }
  
  public void replacefalloff_exponentAt(TargetableFloat paramTargetableFloat, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "falloff_exponent", paramInt, paramTargetableFloat);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\spotType.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */