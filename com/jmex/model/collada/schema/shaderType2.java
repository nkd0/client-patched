package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaString;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import com.jmex.xml.xml.XmlException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class shaderType2 extends Node {
  public shaderType2(shaderType2 paramshaderType2) {
    super(paramshaderType2);
  }
  
  public shaderType2(Node paramNode) {
    super(paramNode);
  }
  
  public shaderType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public shaderType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public void adjustPrefix() {
    Node node;
    for (node = getDomFirstChild(0, null, "stage"); node != null; node = getDomNextChild(0, null, "stage", node))
      internalAdjustPrefix(node, false); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "annotate", node)) {
      internalAdjustPrefix(node, true);
      (new fx_annotate_common(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target", node)) {
      internalAdjustPrefix(node, true);
      (new compiler_targetType2(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", node))
      internalAdjustPrefix(node, true); 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name", node)) {
      internalAdjustPrefix(node, true);
      (new nameType4(node)).adjustPrefix();
    } 
    for (node = getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind"); node != null; node = getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", node)) {
      internalAdjustPrefix(node, true);
      (new bindType3(node)).adjustPrefix();
    } 
  }
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "shader");
  }
  
  public static int getstageMinCount() {
    return 0;
  }
  
  public static int getstageMaxCount() {
    return 1;
  }
  
  public int getstageCount() {
    return getDomChildCount(0, null, "stage");
  }
  
  public boolean hasstage() {
    return hasDomChild(0, null, "stage");
  }
  
  public glsl_pipeline_stage newstage() {
    return new glsl_pipeline_stage();
  }
  
  public glsl_pipeline_stage getstageAt(int paramInt) throws Exception {
    return new glsl_pipeline_stage(getDomNodeValue(getDomChildAt(0, null, "stage", paramInt)));
  }
  
  public Node getStartingstageCursor() throws Exception {
    return getDomFirstChild(0, null, "stage");
  }
  
  public Node getAdvancedstageCursor(Node paramNode) throws Exception {
    return getDomNextChild(0, null, "stage", paramNode);
  }
  
  public glsl_pipeline_stage getstageValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new glsl_pipeline_stage(getDomNodeValue(paramNode));
  }
  
  public glsl_pipeline_stage getstage() throws Exception {
    return getstageAt(0);
  }
  
  public void removestageAt(int paramInt) {
    removeDomChildAt(0, null, "stage", paramInt);
  }
  
  public void removestage() {
    removestageAt(0);
  }
  
  public Node addstage(glsl_pipeline_stage paramglsl_pipeline_stage) {
    return paramglsl_pipeline_stage.isNull() ? null : appendDomChild(0, null, "stage", paramglsl_pipeline_stage.toString());
  }
  
  public Node addstage(String paramString) throws Exception {
    return addstage(new glsl_pipeline_stage(paramString));
  }
  
  public void insertstageAt(glsl_pipeline_stage paramglsl_pipeline_stage, int paramInt) {
    insertDomChildAt(0, null, "stage", paramInt, paramglsl_pipeline_stage.toString());
  }
  
  public void insertstageAt(String paramString, int paramInt) throws Exception {
    insertstageAt(new glsl_pipeline_stage(paramString), paramInt);
  }
  
  public void replacestageAt(glsl_pipeline_stage paramglsl_pipeline_stage, int paramInt) {
    replaceDomChildAt(0, null, "stage", paramInt, paramglsl_pipeline_stage.toString());
  }
  
  public void replacestageAt(String paramString, int paramInt) throws Exception {
    replacestageAt(new glsl_pipeline_stage(paramString), paramInt);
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
  
  public static int getcompiler_targetMinCount() {
    return 1;
  }
  
  public static int getcompiler_targetMaxCount() {
    return 1;
  }
  
  public int getcompiler_targetCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target");
  }
  
  public boolean hascompiler_target() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target");
  }
  
  public compiler_targetType2 newcompiler_target() {
    return new compiler_targetType2(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "compiler_target"));
  }
  
  public compiler_targetType2 getcompiler_targetAt(int paramInt) throws Exception {
    return new compiler_targetType2(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target", paramInt));
  }
  
  public Node getStartingcompiler_targetCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target");
  }
  
  public Node getAdvancedcompiler_targetCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target", paramNode);
  }
  
  public compiler_targetType2 getcompiler_targetValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new compiler_targetType2(paramNode);
  }
  
  public compiler_targetType2 getcompiler_target() throws Exception {
    return getcompiler_targetAt(0);
  }
  
  public void removecompiler_targetAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_target", paramInt);
  }
  
  public void removecompiler_target() {
    removecompiler_targetAt(0);
  }
  
  public Node addcompiler_target(compiler_targetType2 paramcompiler_targetType2) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "compiler_target", paramcompiler_targetType2);
  }
  
  public void insertcompiler_targetAt(compiler_targetType2 paramcompiler_targetType2, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "compiler_target", paramInt, paramcompiler_targetType2);
  }
  
  public void replacecompiler_targetAt(compiler_targetType2 paramcompiler_targetType2, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "compiler_target", paramInt, paramcompiler_targetType2);
  }
  
  public static int getcompiler_optionsMinCount() {
    return 0;
  }
  
  public static int getcompiler_optionsMaxCount() {
    return 1;
  }
  
  public int getcompiler_optionsCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options");
  }
  
  public boolean hascompiler_options() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options");
  }
  
  public SchemaString newcompiler_options() {
    return new SchemaString();
  }
  
  public SchemaString getcompiler_optionsAt(int paramInt) throws Exception {
    return new SchemaString(getDomNodeValue(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", paramInt)));
  }
  
  public Node getStartingcompiler_optionsCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options");
  }
  
  public Node getAdvancedcompiler_optionsCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", paramNode);
  }
  
  public SchemaString getcompiler_optionsValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new SchemaString(getDomNodeValue(paramNode));
  }
  
  public SchemaString getcompiler_options() throws Exception {
    return getcompiler_optionsAt(0);
  }
  
  public void removecompiler_optionsAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", paramInt);
  }
  
  public void removecompiler_options() {
    removecompiler_optionsAt(0);
  }
  
  public Node addcompiler_options(SchemaString paramSchemaString) {
    return paramSchemaString.isNull() ? null : appendDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", paramSchemaString.toString());
  }
  
  public Node addcompiler_options(String paramString) throws Exception {
    return addcompiler_options(new SchemaString(paramString));
  }
  
  public void insertcompiler_optionsAt(SchemaString paramSchemaString, int paramInt) {
    insertDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", paramInt, paramSchemaString.toString());
  }
  
  public void insertcompiler_optionsAt(String paramString, int paramInt) throws Exception {
    insertcompiler_optionsAt(new SchemaString(paramString), paramInt);
  }
  
  public void replacecompiler_optionsAt(SchemaString paramSchemaString, int paramInt) {
    replaceDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "compiler_options", paramInt, paramSchemaString.toString());
  }
  
  public void replacecompiler_optionsAt(String paramString, int paramInt) throws Exception {
    replacecompiler_optionsAt(new SchemaString(paramString), paramInt);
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
  
  public nameType4 newname() {
    return new nameType4(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "name"));
  }
  
  public nameType4 getnameAt(int paramInt) throws Exception {
    return new nameType4(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "name", paramInt));
  }
  
  public Node getStartingnameCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name");
  }
  
  public Node getAdvancednameCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "name", paramNode);
  }
  
  public nameType4 getnameValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new nameType4(paramNode);
  }
  
  public nameType4 getname() throws Exception {
    return getnameAt(0);
  }
  
  public void removenameAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "name", paramInt);
  }
  
  public void removename() {
    removenameAt(0);
  }
  
  public Node addname(nameType4 paramnameType4) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "name", paramnameType4);
  }
  
  public void insertnameAt(nameType4 paramnameType4, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "name", paramInt, paramnameType4);
  }
  
  public void replacenameAt(nameType4 paramnameType4, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "name", paramInt, paramnameType4);
  }
  
  public static int getbindMinCount() {
    return 0;
  }
  
  public static int getbindMaxCount() {
    return Integer.MAX_VALUE;
  }
  
  public int getbindCount() {
    return getDomChildCount(1, "http://www.collada.org/2005/11/COLLADASchema", "bind");
  }
  
  public boolean hasbind() {
    return hasDomChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind");
  }
  
  public bindType3 newbind() {
    return new bindType3(this.domNode.getOwnerDocument().createElementNS("http://www.collada.org/2005/11/COLLADASchema", "bind"));
  }
  
  public bindType3 getbindAt(int paramInt) throws Exception {
    return new bindType3(getDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt));
  }
  
  public Node getStartingbindCursor() throws Exception {
    return getDomFirstChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind");
  }
  
  public Node getAdvancedbindCursor(Node paramNode) throws Exception {
    return getDomNextChild(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", paramNode);
  }
  
  public bindType3 getbindValueAtCursor(Node paramNode) throws Exception {
    if (paramNode == null)
      throw new XmlException("Out of range"); 
    return new bindType3(paramNode);
  }
  
  public bindType3 getbind() throws Exception {
    return getbindAt(0);
  }
  
  public void removebindAt(int paramInt) {
    removeDomChildAt(1, "http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt);
  }
  
  public void removebind() {
    while (hasbind())
      removebindAt(0); 
  }
  
  public Node addbind(bindType3 parambindType3) {
    return appendDomElement("http://www.collada.org/2005/11/COLLADASchema", "bind", parambindType3);
  }
  
  public void insertbindAt(bindType3 parambindType3, int paramInt) {
    insertDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt, parambindType3);
  }
  
  public void replacebindAt(bindType3 parambindType3, int paramInt) {
    replaceDomElementAt("http://www.collada.org/2005/11/COLLADASchema", "bind", paramInt, parambindType3);
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\shaderType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */