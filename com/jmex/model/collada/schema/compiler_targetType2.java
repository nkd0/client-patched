package com.jmex.model.collada.schema;

import com.jmex.xml.types.SchemaNMToken;
import com.jmex.xml.types.SchemaType;
import com.jmex.xml.xml.Document;
import com.jmex.xml.xml.Node;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class compiler_targetType2 extends Node {
  public compiler_targetType2(compiler_targetType2 paramcompiler_targetType2) {
    super(paramcompiler_targetType2);
  }
  
  public compiler_targetType2(Node paramNode) {
    super(paramNode);
  }
  
  public compiler_targetType2(Document paramDocument) {
    super(paramDocument);
  }
  
  public compiler_targetType2(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    super(paramDocument, paramString1, paramString2, paramString3);
  }
  
  public SchemaNMToken getValue() {
    return new SchemaNMToken(getDomNodeValue(this.domNode));
  }
  
  public void setValue(SchemaType paramSchemaType) {
    setDomNodeValue(this.domNode, paramSchemaType.toString());
  }
  
  public void assign(SchemaType paramSchemaType) {
    setValue(paramSchemaType);
  }
  
  public void adjustPrefix() {}
  
  public void setXsiType() {
    Element element = (Element)this.domNode;
    element.setAttributeNS("http://www.w3.org/2001/XMLSchema-instance", "xsi:type", "compiler_target");
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\model\collada\schema\compiler_targetType2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */