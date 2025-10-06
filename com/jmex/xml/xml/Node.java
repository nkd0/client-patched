package com.jmex.xml.xml;

import java.io.Serializable;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;

public abstract class Node implements Serializable {
  protected static final short Attribute = 0;
  
  protected static final short Element = 1;
  
  protected static final short Text = 2;
  
  protected static final short CData = 3;
  
  protected static final short Comment = 4;
  
  protected static final short ProcessingInstruction = 5;
  
  protected org.w3c.dom.Node domNode = null;
  
  public Node(Node paramNode) {
    this.domNode = paramNode.domNode;
  }
  
  public Node(org.w3c.dom.Node paramNode) {
    this.domNode = paramNode;
  }
  
  public Node(Document paramDocument) {
    this.domNode = paramDocument.getDocumentElement();
  }
  
  public Node(Document paramDocument, String paramString1, String paramString2, String paramString3) {
    this.domNode = paramDocument.createRootElement(paramString1, paramString3);
    mapPrefix(paramString2, paramString1);
    paramDocument.declareNamespaces(this);
  }
  
  public org.w3c.dom.Node getDomNode() {
    return this.domNode;
  }
  
  public void copyOf(Node paramNode) {
    org.w3c.dom.Node node = this.domNode.getOwnerDocument().importNode(paramNode.domNode, true);
    if (this.domNode.getParentNode() != null)
      this.domNode.getParentNode().replaceChild(node, this.domNode); 
    this.domNode = node;
  }
  
  public static String getDomNodeValue(org.w3c.dom.Node paramNode) {
    if (paramNode == null)
      return null; 
    String str = paramNode.getNodeValue();
    return (str != null) ? str : getInnerText(paramNode);
  }
  
  protected static String getInnerText(org.w3c.dom.Node paramNode) {
    NodeList nodeList = paramNode.getChildNodes();
    int i = nodeList.getLength();
    StringBuffer stringBuffer = new StringBuffer();
    for (byte b = 0; b < i; b++) {
      org.w3c.dom.Node node = nodeList.item(b);
      if (node.getNodeType() == 3) {
        stringBuffer.append(node.getNodeValue());
      } else if (node.getNodeType() == 1) {
        stringBuffer.append(getInnerText(node));
      } else if (node.getNodeType() == 4) {
        stringBuffer.append(node.getNodeValue());
      } 
    } 
    return stringBuffer.toString();
  }
  
  public static String getNodeTextValue(org.w3c.dom.Node paramNode) {
    return getDomNodeValue(paramNode);
  }
  
  protected static void setDomNodeValue(org.w3c.dom.Node paramNode, String paramString) {
    if (paramNode == null)
      return; 
    if (paramNode.getNodeValue() != null) {
      paramNode.setNodeValue(paramString);
      return;
    } 
    org.w3c.dom.Node node = paramNode.getFirstChild();
    if (node == null || node.getNodeType() != 3) {
      paramNode.appendChild(paramNode.getOwnerDocument().createTextNode(paramString));
      return;
    } 
  }
  
  public void mapPrefix(String paramString1, String paramString2) {
    if (paramString2 == null || paramString2.equals(""))
      return; 
    Element element = (Element)this.domNode;
    if (paramString1 == null || paramString1.equals("")) {
      element.setAttribute("xmlns", paramString2);
    } else {
      element.setAttribute("xmlns:" + paramString1, paramString2);
    } 
  }
  
  public void assign(Node paramNode) {
    setDomNodeValue(this.domNode, getDomNodeValue(paramNode.domNode).toString());
  }
  
  protected void declareNamespace(String paramString1, String paramString2) {
    if (paramString2 == null || paramString2.equals(""))
      return; 
    Element element = this.domNode.getOwnerDocument().getDocumentElement();
    NamedNodeMap namedNodeMap = element.getAttributes();
    if (namedNodeMap != null)
      for (byte b = 0; b < namedNodeMap.getLength(); b++) {
        Attr attr = (Attr)namedNodeMap.item(b);
        if (attr.getValue().equals(paramString2) && attr.getName().startsWith("xmlns"))
          return; 
      }  
    if (paramString1.equals("xml") && paramString2.equals("http://www.w3.org/XML/1998/namespace"))
      return; 
    if (paramString1 == null || paramString1.equals("")) {
      element.setAttribute("xmlns", paramString2);
    } else {
      element.setAttribute("xmlns:" + paramString1, paramString2);
    } 
  }
  
  protected org.w3c.dom.Node appendDomChild(int paramInt, String paramString1, String paramString2, String paramString3) {
    Attr attr;
    Element element;
    Text text;
    CDATASection cDATASection;
    Comment comment;
    ProcessingInstruction processingInstruction;
    switch (paramInt) {
      case 0:
        attr = this.domNode.getOwnerDocument().createAttributeNS(paramString1, paramString2);
        attr.setNodeValue(paramString3);
        this.domNode.getAttributes().setNamedItemNS(attr);
        return attr;
      case 1:
        element = this.domNode.getOwnerDocument().createElementNS(paramString1, paramString2);
        if (paramString3 != null && paramString3.length() != 0)
          element.appendChild(this.domNode.getOwnerDocument().createTextNode(paramString3)); 
        this.domNode.appendChild(element);
        return element;
      case 2:
        text = this.domNode.getOwnerDocument().createTextNode(paramString3);
        this.domNode.appendChild(text);
        return text;
      case 3:
        cDATASection = this.domNode.getOwnerDocument().createCDATASection(paramString3);
        this.domNode.appendChild(cDATASection);
        return cDATASection;
      case 4:
        comment = this.domNode.getOwnerDocument().createComment(paramString3);
        this.domNode.appendChild(comment);
        return comment;
      case 5:
        processingInstruction = this.domNode.getOwnerDocument().createProcessingInstruction(paramString2, paramString3);
        this.domNode.appendChild(processingInstruction);
        return processingInstruction;
    } 
    throw new XmlException("Unknown type");
  }
  
  public static boolean domNodeNameEquals(org.w3c.dom.Node paramNode, String paramString1, String paramString2) {
    if (paramNode == null)
      return false; 
    if (paramString2 == null)
      return true; 
    String str1 = (paramNode.getNamespaceURI() == null) ? "" : paramNode.getNamespaceURI();
    String str2 = (paramNode.getLocalName() == null) ? "" : paramNode.getLocalName();
    if (paramString1 == null)
      paramString1 = ""; 
    return (str1.equals(paramString1) && str2.equals(paramString2));
  }
  
  protected int getDomChildCount(int paramInt, String paramString1, String paramString2) {
    NodeList nodeList;
    int i;
    byte b1;
    byte b2;
    switch (paramInt) {
      case 0:
        try {
          return ((Element)this.domNode).hasAttributeNS(paramString1, paramString2) ? 1 : 0;
        } catch (Exception exception) {
          return 0;
        } 
      case 1:
        nodeList = this.domNode.getChildNodes();
        i = nodeList.getLength();
        b1 = 0;
        for (b2 = 0; b2 < i; b2++) {
          org.w3c.dom.Node node = nodeList.item(b2);
          if (domNodeNameEquals(node, paramString1, paramString2))
            b1++; 
        } 
        return b1;
    } 
    throw new XmlException("Unknown type");
  }
  
  protected boolean hasDomChild(int paramInt, String paramString1, String paramString2) {
    NodeList nodeList;
    int i;
    byte b;
    switch (paramInt) {
      case 0:
        return ((Element)this.domNode).hasAttributeNS(paramString1, paramString2);
      case 1:
        nodeList = this.domNode.getChildNodes();
        i = nodeList.getLength();
        for (b = 0; b < i; b++) {
          if (domNodeNameEquals(nodeList.item(b), paramString1, paramString2))
            return true; 
        } 
        return false;
    } 
    throw new XmlException("Unknown type");
  }
  
  protected org.w3c.dom.Node getDomChildAt(int paramInt1, String paramString1, String paramString2, int paramInt2) {
    int i;
    NodeList nodeList;
    byte b2;
    byte b1 = 0;
    switch (paramInt1) {
      case 0:
        return this.domNode.getAttributes().getNamedItemNS(paramString1, paramString2);
      case 1:
        nodeList = this.domNode.getChildNodes();
        i = nodeList.getLength();
        for (b2 = 0; b2 < i; b2++) {
          org.w3c.dom.Node node = nodeList.item(b2);
          if (domNodeNameEquals(node, paramString1, paramString2) && b1++ == paramInt2)
            return node; 
        } 
        throw new XmlException("Index out of range");
    } 
    throw new XmlException("Unknown type");
  }
  
  protected org.w3c.dom.Node getDomFirstChild(int paramInt, String paramString1, String paramString2) {
    org.w3c.dom.Node node;
    boolean bool = false;
    switch (paramInt) {
      case 0:
        return !((Element)this.domNode).hasAttributeNS(paramString1, paramString2) ? null : this.domNode.getAttributes().getNamedItemNS(paramString1, paramString2);
      case 1:
        if (!this.domNode.hasChildNodes())
          return null; 
        for (node = this.domNode.getFirstChild(); node != null; node = node.getNextSibling()) {
          if (node.getNodeType() == 1 && domNodeNameEquals(node, paramString1, paramString2)) {
            org.w3c.dom.Node node1 = node;
            node = null;
            return node1;
          } 
        } 
        return null;
    } 
    throw new XmlException("Unknown type");
  }
  
  protected org.w3c.dom.Node getDomNextChild(int paramInt, String paramString1, String paramString2, org.w3c.dom.Node paramNode) {
    org.w3c.dom.Node node;
    boolean bool = false;
    switch (paramInt) {
      case 0:
        return null;
      case 1:
        node = paramNode;
        if (node != null)
          node = node.getNextSibling(); 
        while (node != null) {
          if (domNodeNameEquals(node, paramString1, paramString2))
            return node; 
          node = node.getNextSibling();
        } 
        return null;
    } 
    throw new XmlException("Unknown type");
  }
  
  protected org.w3c.dom.Node getDomChild(int paramInt, String paramString1, String paramString2) {
    return getDomChildAt(paramInt, paramString1, paramString2, 0);
  }
  
  protected org.w3c.dom.Node insertDomChildAt(int paramInt1, String paramString1, String paramString2, int paramInt2, String paramString3) {
    if (paramInt1 == 0)
      return appendDomChild(paramInt1, paramString1, paramString2, paramString3); 
    Element element = this.domNode.getOwnerDocument().createElementNS(paramString1, paramString2);
    element.appendChild(this.domNode.getOwnerDocument().createTextNode(paramString3));
    return this.domNode.insertBefore(element, getDomChildAt(1, paramString1, paramString2, paramInt2));
  }
  
  protected org.w3c.dom.Node insertDomElementAt(String paramString1, String paramString2, int paramInt, Node paramNode) {
    paramNode.domNode = this.domNode.insertBefore(cloneDomElementAs(paramString1, paramString2, paramNode), getDomChildAt(1, paramString1, paramString2, paramInt));
    return paramNode.domNode;
  }
  
  protected org.w3c.dom.Node replaceDomChildAt(int paramInt1, String paramString1, String paramString2, int paramInt2, String paramString3) {
    if (paramInt1 == 0)
      return appendDomChild(paramInt1, paramString1, paramString2, paramString3); 
    Element element = this.domNode.getOwnerDocument().createElementNS(paramString1, paramString2);
    element.appendChild(this.domNode.getOwnerDocument().createTextNode(paramString3));
    return this.domNode.replaceChild(element, getDomChildAt(1, paramString1, paramString2, paramInt2));
  }
  
  protected org.w3c.dom.Node replaceDomElementAt(String paramString1, String paramString2, int paramInt, Node paramNode) {
    paramNode.domNode = this.domNode.replaceChild(cloneDomElementAs(paramString1, paramString2, paramNode), getDomChildAt(1, paramString1, paramString2, paramInt));
    return paramNode.domNode;
  }
  
  protected org.w3c.dom.Node setDomChildAt(int paramInt1, String paramString1, String paramString2, String paramString3, int paramInt2) {
    int i;
    Attr attr;
    NodeList nodeList;
    byte b2;
    byte b1 = 0;
    switch (paramInt1) {
      case 0:
        attr = ((Element)this.domNode).getAttributeNodeNS(paramString1, paramString2);
        ((Element)this.domNode).setAttributeNS(paramString1, paramString2, paramString3);
        return attr;
      case 1:
        nodeList = this.domNode.getChildNodes();
        i = nodeList.getLength();
        for (b2 = 0; b2 < i; b2++) {
          org.w3c.dom.Node node = nodeList.item(b2);
          if (domNodeNameEquals(node, paramString1, paramString2) && b1++ == paramInt2)
            return node.replaceChild(node.getOwnerDocument().createTextNode(paramString3), node.getFirstChild()); 
        } 
        throw new XmlException("Index out of range");
    } 
    throw new XmlException("Unknown type");
  }
  
  protected org.w3c.dom.Node setDomChild(int paramInt, String paramString1, String paramString2, String paramString3) {
    if (paramInt == 0 || getDomChildCount(paramInt, paramString1, paramString2) > 0)
      return setDomChildAt(paramInt, paramString1, paramString2, paramString3, 0); 
    appendDomChild(paramInt, paramString1, paramString2, paramString3);
    return null;
  }
  
  protected org.w3c.dom.Node removeDomChildAt(int paramInt1, String paramString1, String paramString2, int paramInt2) {
    int i;
    NodeList nodeList;
    byte b2;
    byte b1 = 0;
    switch (paramInt1) {
      case 0:
        return this.domNode.getAttributes().removeNamedItemNS(paramString1, paramString2);
      case 1:
        nodeList = this.domNode.getChildNodes();
        i = nodeList.getLength();
        for (b2 = 0; b2 < i; b2++) {
          org.w3c.dom.Node node = nodeList.item(b2);
          if (domNodeNameEquals(node, paramString1, paramString2) && b1++ == paramInt2)
            return this.domNode.removeChild(node); 
        } 
        throw new XmlException("Index out of range");
    } 
    throw new XmlException("Unknown type");
  }
  
  protected org.w3c.dom.Node appendDomElement(String paramString1, String paramString2, Node paramNode) {
    paramNode.domNode = this.domNode.appendChild(cloneDomElementAs(paramString1, paramString2, paramNode));
    return paramNode.domNode;
  }
  
  protected Element cloneDomElementAs(String paramString1, String paramString2, Node paramNode) {
    Element element1 = this.domNode.getOwnerDocument().createElementNS(paramString1, paramString2);
    Element element2 = (Element)paramNode.domNode;
    Document document = element1.getOwnerDocument();
    NodeList nodeList = element2.getChildNodes();
    int i = nodeList.getLength();
    for (byte b1 = 0; b1 < i; b1++)
      element1.appendChild(document.importNode(nodeList.item(b1), true)); 
    NamedNodeMap namedNodeMap1 = element2.getAttributes();
    NamedNodeMap namedNodeMap2 = element1.getAttributes();
    i = namedNodeMap1.getLength();
    for (byte b2 = 0; b2 < i; b2++)
      namedNodeMap2.setNamedItemNS(document.importNode(namedNodeMap1.item(b2), false)); 
    return element1;
  }
  
  protected void cloneInto(Element paramElement) {
    while (this.domNode.getFirstChild() != null) {
      org.w3c.dom.Node node = paramElement.getOwnerDocument().importNode(this.domNode.getFirstChild(), true);
      paramElement.appendChild(node);
      this.domNode.removeChild(this.domNode.getFirstChild());
    } 
    NamedNodeMap namedNodeMap1 = ((Element)this.domNode).getAttributes();
    NamedNodeMap namedNodeMap2 = paramElement.getAttributes();
    while (namedNodeMap1.getLength() > 0) {
      org.w3c.dom.Node node = namedNodeMap1.item(0);
      namedNodeMap2.setNamedItem(paramElement.getOwnerDocument().importNode(node, true));
      namedNodeMap1.removeNamedItem(node.getNodeName());
    } 
    this.domNode = paramElement;
  }
  
  protected static String lookupPrefix(org.w3c.dom.Node paramNode, String paramString) {
    if (paramNode == null || paramString == null || paramString.equals(""))
      return null; 
    if (paramNode.getNodeType() == 1) {
      NamedNodeMap namedNodeMap = paramNode.getAttributes();
      if (namedNodeMap != null) {
        int i = namedNodeMap.getLength();
        for (byte b = 0; b < i; b++) {
          Attr attr = (Attr)namedNodeMap.item(b);
          String str1 = attr.getName();
          String str2 = attr.getValue();
          if (str2 != null && str2.equals(paramString) && str1.startsWith("xmlns:"))
            return str1.substring(6); 
        } 
      } 
      return lookupPrefix(paramNode.getParentNode(), paramString);
    } 
    return (paramNode.getNodeType() == 2) ? lookupPrefix(((Attr)paramNode).getOwnerElement(), paramString) : null;
  }
  
  protected static String lookupDefaultNamespace(org.w3c.dom.Node paramNode) {
    if (paramNode == null)
      return null; 
    if (paramNode.getNodeType() == 1) {
      Attr attr = ((Element)paramNode).getAttributeNode("xmlns");
      if (attr != null)
        return attr.getValue(); 
    } 
    return lookupDefaultNamespace(paramNode.getParentNode());
  }
  
  protected static void internalAdjustPrefix(org.w3c.dom.Node paramNode, boolean paramBoolean) {
    if (paramNode == null)
      return; 
    if (paramBoolean) {
      String str = lookupPrefix(paramNode, paramNode.getNamespaceURI());
      if (str != null)
        paramNode.setPrefix(str); 
    } else if (paramNode.getNodeType() == 1) {
      Element element = (Element)paramNode;
      if (lookupDefaultNamespace(element) != null)
        element.setAttribute("xmlns", ""); 
    } 
  }
  
  public abstract void adjustPrefix();
  
  public static org.w3c.dom.Node dereference(org.w3c.dom.Node paramNode) {
    if (paramNode.getNodeType() != 1)
      return paramNode; 
    String str = ((Element)paramNode).getAttribute("href");
    if (str == null || str.length() == 0)
      return paramNode; 
    str = str.substring(1);
    for (org.w3c.dom.Node node = paramNode.getOwnerDocument().getDocumentElement().getFirstChild().getNextSibling(); node != null; node = node.getNextSibling()) {
      if (node.getNodeType() == 1 && ((Element)node).getAttribute("id").equals(str))
        return node; 
    } 
    return paramNode;
  }
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\jmex\xml\xml\Node.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */