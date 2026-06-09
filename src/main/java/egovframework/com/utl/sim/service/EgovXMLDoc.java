/**
 *  Class Name : EgovXMLDoc.java
 *  Description : XML파일을 파싱하여 구조체 형태로 반환 또는 구조체 형태의 데이터를 XML파일로 저장하는 Business Interface class
 *  Modification Information
 *
 *     수정일         수정자                   수정내용
 *   -------    --------    ---------------------------
 *   2009.02.03    박지욱          최초 생성
 *   2022.11.11    김혜준          시큐어코딩 처리
 *   2024.10.29		LeeBaekHaeng	불필요 형변환 제거 (SndngMailDocument.Factory.parse(xmlFile);)
 *
 *  @author 공통 서비스 개발팀 박지욱
 *  @since 2009. 02. 03
 *  @version 1.0
 *  @see
 *
 *  Copyright (C) 2009 by MOPAS  All right reserved.
 */
package egovframework.com.utl.sim.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.io.FilenameUtils;
import org.apache.xmlbeans.XmlOptions;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.Text;

import egovframework.com.cmm.service.EgovProperties;
import egovframework.com.cmm.util.EgovResourceCloseHelper;
import noNamespace.SndngMailDocument;

public class EgovXMLDoc {

	// 파일구분자
	static final char FILE_SEPARATOR = File.separatorChar;
	
	static final String ACCESS_EXTERNAL_DTD = "http://javax.xml.XMLConstants/property/accessExternalDTD";
	static final String ACCESS_EXTERNAL_STYLESHEET = "http://javax.xml.XMLConstants/property/accessExternalStylesheet";
	static final String EXTERNAL_GENERAL_ENTITIES = "http://xml.org/sax/features/external-general-entities";
	static final String EXTERNAL_PARAMETER_ENTITIES = "http://xml.org/sax/features/external-parameter-entities";

	/**
	 * XML파일을 파싱하여 메일발송 클래스(임의)에 내용을 담아 반환
	 * @param file XML파일
	 * @return SndngMailDocument mailDoc 메일발송 클래스(XML스키마를 통해 생성된 자바클래스)
	 */
	public static SndngMailDocument getXMLToClass(String file) throws Exception {
		FileInputStream fis = null;
		SndngMailDocument mailDoc = null;

		String storePathString = EgovProperties.getProperty("Globals.fileStorePath");
		try {
			File xmlFile = new File(storePathString,FilenameUtils.getName(file));
			if (xmlFile.exists() && xmlFile.isFile()) {
				fis = new FileInputStream(xmlFile);
				mailDoc = SndngMailDocument.Factory.parse(xmlFile);

			}
		} finally {
			EgovResourceCloseHelper.close(fis);
		}

		return mailDoc;
	}

	/**
	 * XML데이터를 XML파일로 저장
	 * @param mailDoc 사용자 임의 클래스(XML스키마를 통해 생성된 자바클래스)
	 * @param file 저장될 파일
	 * @return boolean 저장여부 True / False
	 */
	public static boolean getClassToXML(SndngMailDocument mailDoc, String file) throws Exception {
		boolean result = false;

		FileOutputStream fos = null;
		String storePathString = EgovProperties.getProperty("Globals.fileStorePath");

		try {
			file = EgovFileTool.createNewFile(storePathString,FilenameUtils.getName(file));
			File xmlFile = new File(storePathString,FilenameUtils.getName(file));
			fos = new FileOutputStream(xmlFile);

			XmlOptions xmlOptions = new XmlOptions();
			xmlOptions.setSavePrettyPrint();
			xmlOptions.setSavePrettyPrintIndent(4);
			xmlOptions.setCharacterEncoding("UTF-8");
			String xmlStr = mailDoc.xmlText(xmlOptions);
			fos.write(xmlStr.getBytes(StandardCharsets.UTF_8));
			result = true;

		} finally {
			EgovResourceCloseHelper.close(fos);
		}

		return result;
	}

	/**
	 * XML 파일을 파싱하여 데이터를 조작할 수 있는 Document 객체를 반환
	 * @param xml XML파일
	 * @return Document document 문서객체
	 */
	public static Document getXMLDocument(String xml) throws Exception {
		Document xmlDoc = null;
		FileInputStream fis = null;
		String storePathString = EgovProperties.getProperty("Globals.fileStorePath");

		try {
			File srcFile = new File(storePathString,FilenameUtils.getName(xml));
			if (srcFile.exists() && srcFile.isFile()) {
				fis = new FileInputStream(srcFile);
				DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
				factory.setNamespaceAware(true);
				// XML 파서가 제한된 리소스 내에서 동작하도록 제한 : 무한 엔티티 확장 등 DoS 공격 방지
				factory.setFeature(EgovXMLConstants.FEATURE_SECURE_PROCESSING, true);
				// 일반 엔티티의 외부 참조 금지 : 외부 파일 읽기 시도 방지
				factory.setFeature(EXTERNAL_GENERAL_ENTITIES, false);
				// 파라미터 엔티티의 외부 참조 금지 : DTD를 통한 외부 참조 방지
				factory.setFeature(EXTERNAL_PARAMETER_ENTITIES, false);
				// 외부 DTD 접근 금지 (JAXP 1.5 이상)
				factory.setAttribute(ACCESS_EXTERNAL_DTD, "");
				// 외부 XSLT 접근 금지
				factory.setAttribute(ACCESS_EXTERNAL_STYLESHEET, "");
				// 엔티티 확장 방지 : 엔티티 기반 공격 차단
				factory.setExpandEntityReferences(false);
				DocumentBuilder builder;
				builder = factory.newDocumentBuilder();
				xmlDoc = builder.parse(fis);
			}
		} finally {
			EgovResourceCloseHelper.close(fis);
		}

		return xmlDoc;
	}

	/**
	 * Document의 최상의 Element로 이동
	 * @param document XML데이터
	 * @return Element root 루트
	 */
	public static Element getRootElement(Document document) throws Exception {
		return document.getDocumentElement();
	}

	/**
	 * 하위에 새로운 Elemenet를 생성
	 * @param document XML데이터
	 * @param rt 추가될위치
	 * @param id 생성될 Element의 ID
	 * @return Element element 추가된 Element
	 */
	public static Element insertElement(Document document, Element rt, String id) throws Exception {
		Element child;
		Element root;

		if (rt == null) {
			root = getRootElement(document);
		} else {
			root = rt;
		}
		child = document.createElement(id);
		root.appendChild(child);

		return child;
	}

	/**
	 * 하위에 문자열을 가지는 새로운 Elemenet를 생성
	 * @param document XML데이터
	 * @param rt 추가 위치
	 * @param id 생성될 Element의 ID
	 * @param text Element 하위에 들어갈 문자열
	 * @return Element element 추가된 Element
	 */
	public static Element insertElement(Document document, Element rt, String id, String text) throws Exception {
		Element echild;
		Text tchild;
		Element root;

		if (rt == null) {
			root = getRootElement(document);
		} else {
			root = rt;
		}
		echild = document.createElement(id);
		root.appendChild(echild);
		tchild = document.createTextNode(text);
		echild.appendChild(tchild);

		return echild;
	}

	/**
	 * 하위에 문자열을 추가
	 * @param document XML데이터
	 * @param rt 추가 위치
	 * @param text Element 하위에 들어갈 문자열
	 * @return Element element 추가된 Element
	 */
	public static Text insertText(Document document, Element rt, String text) throws Exception {
		Text tchild;
		Element root;

		if (rt == null) {
			root = getRootElement(document);
		} else {
			root = rt;
		}
		tchild = document.createTextNode(text);
		root.appendChild(tchild);

		return tchild;
	}

	/**
	 * 마지막으로 입력되었거나 참조된 XML Node의 상위 Element를 리턴
	 * @param current 현재노드
	 * @return Element parent 상위노드
	 */
	public static Element getParentNode(Element current) throws Exception {
		Node parent = current.getParentNode();
		return (Element) parent;
	}

	/**
	 * Document 객체를 XML파일로 저장
	 * @param document 문서객체
	 * @param file 저장될 파일
	 * @return boolean 저장여부 True / False
	 */
	public static boolean getXMLFile(Document document, String file) throws Exception {
		boolean retVal = false;
		String storePathString = EgovProperties.getProperty("Globals.fileStorePath");

		File srcFile = new File(storePathString,FilenameUtils.getName(file));
		if (srcFile.exists() && srcFile.isFile()) {
			Source source = new DOMSource(document);
			Result result = new StreamResult(srcFile);
			TransformerFactory factory = TransformerFactory.newInstance();
			factory.setFeature(EgovXMLConstants.FEATURE_SECURE_PROCESSING, true);
			factory.setAttribute(ACCESS_EXTERNAL_DTD, "");
			factory.setAttribute(ACCESS_EXTERNAL_STYLESHEET, "");
			Transformer transformer = factory.newTransformer();
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.setOutputProperty(OutputKeys.METHOD, "xml");
			transformer.setOutputProperty(OutputKeys.INDENT, "yes");
			transformer.transform(source, result);
		}

		return retVal;
	}

}
