package com.XPath;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;

import java.io.File;
import java.util.List;

public class XPathDemo {
    public static void main(String[] args) throws DocumentException {
        SAXReader saxReader = new SAXReader();
        Document document = saxReader.read(new File("24XML\\src\\main\\resources\\search\\person.xml"));

        // 按绝对路径查找
        // 查找所有符合条件的节点
        List<Node> nodes = document.selectNodes("/persons/person/name");
        for (Node node : nodes) {
            System.out.println(node.getText());
        }
        // 多个重名节点，取第一个
        System.out.println(document.selectSingleNode("/persons/person/name").getText());


        // 按相对路径查找，以当前方法的调用者为根节点
        Element rootElement = document.getRootElement();
        Element element = (Element) rootElement.selectSingleNode("./person/age");
        System.out.println(element.getText());


        // 全文检索
        // 双杠，不论位置
        List<Node> list = document.selectNodes("//name");
        for (Node node : list) {
            System.out.println(node.getText());
        }
        // 查找所有包含"person/name"这一路径的节点
        List<Node> list1 = document.selectNodes("//person/name");
        for (Node node : list1) {
            System.out.println(node.getText());
        }
        // 查找所有person节点下的所有节点
        List<Node> list2 = document.selectNodes("//person//name");
        for (Node node : list2) {
            System.out.println(node.getText());
        }
        // 单杠为单级路径，双杠为多级路径


        // 按属性查找
        // 查找属性
        List<Node> list3 = document.selectNodes("//@id");
        list3.forEach(node -> {
            System.out.println(node.getText());
        });
        // 查找带指定属性的标签
        List<Node> list4 = document.selectNodes("//person[@id]");
        System.out.println(list4.size());
        // 查找带指定属性值的标签
        List<Node> list5 = document.selectNodes("//person[@id='1']");
        System.out.println(list5.size());
    }
}
