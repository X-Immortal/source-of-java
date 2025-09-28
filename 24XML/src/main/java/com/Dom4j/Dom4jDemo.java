package com.Dom4j;

import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

// 用dom4j解析xml
public class Dom4jDemo {
    public static void main(String[] args) throws DocumentException {
        ArrayList<User> list = new ArrayList<>();

        // 创建解析器对象
        SAXReader saxReader = new SAXReader();
        // 利用解析器读取xml文件，获得一个文档对象
        File file = new File("24XML\\src\\main\\resources\\parse\\users.xml");
        // 文档
        Document document = saxReader.read(file);
        // 获取根标签
        // 元素
        Element rootElement = document.getRootElement();
        // 逐层解析
        List<Element> elements = rootElement.elements();
        for (Element element : elements) {
            // 属性
            Attribute id = element.attribute("id");
            // 文本
            String idVal = id.getText();

            Element username = element.element("username");
            String usernameVal = username.getText();

            Element password = element.element("password");
            String passwordVal = password.getText();

            Element personID = element.element("personID");
            String personIDVal = personID.getText();

            Element phoneID = element.element("phoneID");
            String phoneIDVal = phoneID.getText();

            Element admin = element.element("admin");
            String adminVal = admin.getText();

            User user = new User(idVal, usernameVal, passwordVal, personIDVal, phoneIDVal, adminVal.equals("true"));
            list.add(user);
        }
        System.out.println(list);
    }
}
