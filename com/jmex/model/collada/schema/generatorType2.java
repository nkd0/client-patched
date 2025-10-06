package com.jmex.model.collada.schema;

import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class generatorType2 extends Node {
  public generatorType2(generatorType2 paramgeneratorType2) {
    super(paramgeneratorType2);
  }
  
  public generatorType2(Node paramNode) {
    super(paramNode);
  }
  
  public generatorType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public generatorType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", node)) {
      internalAdjustPrefix(node, true);
      (new fx_annotate_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code", node)) {
      internalAdjustPrefix(node, true);
      (new fx_code_profile(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include", node)) {
      internalAdjustPrefix(node, true);
      (new fx_include_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name", node)) {
      internalAdjustPrefix(node, true);
      (new nameType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", node)) {
      internalAdjustPrefix(node, true);
      (new glsl_setparam_simple(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "generator");
  }
  
  public static int getannotateMinCount() {
    return 0;
  }
  
  public static int getannotateMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getannotateCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public boolean hasannotate() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public fx_annotate_common newannotate() {
    return new fx_annotate_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "annotate"));
  }
  
  public fx_annotate_common getannotateAt(int paramInt) throws Exception {
    return new fx_annotate_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt));
  }
  
  public Node getStartingannotateCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate");
  }
  
  public Node getAdvancedannotateCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramNode);
  }
  
  public fx_annotate_common getannotateValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_annotate_common(paramNode);
  }
  
  public fx_annotate_common getannotate() throws Exception {
    return getannotateAt(0);
  }
  
  public void removeannotateAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt);
  }
  
  public void removeannotate() {
    while (hasannotate())
      removeannotateAt(0); 
  }
  
  public Node addannotate(fx_annotate_common paramfx_annotate_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramfx_annotate_common);
  }
  
  public void insertannotateAt(fx_annotate_common paramfx_annotate_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt, paramfx_annotate_common);
  }
  
  public void replaceannotateAt(fx_annotate_common paramfx_annotate_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "annotate", paramInt, paramfx_annotate_common);
  }
  
  public static int getcodeMinCount() {
    return 1;
  }
  
  public static int getcodeMaxCount() {
    return 1;
  }
  
  public int getcodeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "code");
  }
  
  public boolean hascode() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code");
  }
  
  public fx_code_profile newcode() {
    return new fx_code_profile(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "code"));
  }
  
  public fx_code_profile getcodeAt(int paramInt) throws Exception {
    return new fx_code_profile(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "code", paramInt));
  }
  
  public Node getStartingcodeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code");
  }
  
  public Node getAdvancedcodeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "code", paramNode);
  }
  
  public fx_code_profile getcodeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_code_profile(paramNode);
  }
  
  public fx_code_profile getcode() throws Exception {
    return getcodeAt(0);
  }
  
  public void removecodeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "code", paramInt);
  }
  
  public void removecode() {
    removecodeAt(0);
  }
  
  public Node addcode(fx_code_profile paramfx_code_profile) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "code", paramfx_code_profile);
  }
  
  public void insertcodeAt(fx_code_profile paramfx_code_profile, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "code", paramInt, paramfx_code_profile);
  }
  
  public void replacecodeAt(fx_code_profile paramfx_code_profile, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "code", paramInt, paramfx_code_profile);
  }
  
  public static int getincludeMinCount() {
    return 1;
  }
  
  public static int getincludeMaxCount() {
    return 1;
  }
  
  public int getincludeCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "include");
  }
  
  public boolean hasinclude() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include");
  }
  
  public fx_include_common newinclude() {
    return new fx_include_common(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "include"));
  }
  
  public fx_include_common getincludeAt(int paramInt) throws Exception {
    return new fx_include_common(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "include", paramInt));
  }
  
  public Node getStartingincludeCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include");
  }
  
  public Node getAdvancedincludeCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "include", paramNode);
  }
  
  public fx_include_common getincludeValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new fx_include_common(paramNode);
  }
  
  public fx_include_common getinclude() throws Exception {
    return getincludeAt(0);
  }
  
  public void removeincludeAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "include", paramInt);
  }
  
  public void removeinclude() {
    removeincludeAt(0);
  }
  
  public Node addinclude(fx_include_common paramfx_include_common) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "include", paramfx_include_common);
  }
  
  public void insertincludeAt(fx_include_common paramfx_include_common, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "include", paramInt, paramfx_include_common);
  }
  
  public void replaceincludeAt(fx_include_common paramfx_include_common, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "include", paramInt, paramfx_include_common);
  }
  
  public static int getnameMinCount() {
    return 1;
  }
  
  public static int getnameMaxCount() {
    return 1;
  }
  
  public int getnameCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "name");
  }
  
  public boolean hasname() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name");
  }
  
  public nameType2 newname() {
    return new nameType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "name"));
  }
  
  public nameType2 getnameAt(int paramInt) throws Exception {
    return new nameType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "name", paramInt));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name", paramNode);
  }
  
  public nameType2 getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new nameType2(paramNode);
  }
  
  public nameType2 getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(nameType2 paramnameType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "name", paramnameType2);
  }
  
  public void insertnameAt(nameType2 paramnameType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "name", paramInt, paramnameType2);
  }
  
  public void replacenameAt(nameType2 paramnameType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "name", paramInt, paramnameType2);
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
  
  public glsl_setparam_simple newsetparam() {
    return new glsl_setparam_simple(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "setparam"));
  }
  
  public glsl_setparam_simple getsetparamAt(int paramInt) throws Exception {
    return new glsl_setparam_simple(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt));
  }
  
  public Node getStartingsetparamCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam");
  }
  
  public Node getAdvancedsetparamCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", paramNode);
  }
  
  public glsl_setparam_simple getsetparamValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_setparam_simple(paramNode);
  }
  
  public glsl_setparam_simple getsetparam() throws Exception {
    return getsetparamAt(0);
  }
  
  public void removesetparamAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt);
  }
  
  public void removesetparam() {
    while (hassetparam())
      removesetparamAt(0); 
  }
  
  public Node addsetparam(glsl_setparam_simple paramglsl_setparam_simple) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "setparam", paramglsl_setparam_simple);
  }
  
  public void insertsetparamAt(glsl_setparam_simple paramglsl_setparam_simple, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt, paramglsl_setparam_simple);
  }
  
  public void replacesetparamAt(glsl_setparam_simple paramglsl_setparam_simple, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "setparam", paramInt, paramglsl_setparam_simple);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\generatorType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */