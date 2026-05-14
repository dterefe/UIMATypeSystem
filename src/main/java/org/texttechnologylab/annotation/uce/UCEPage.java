package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEPage extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEPage";
  public static final int typeIndexID = JCasRegistry.register(UCEPage.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEPage() {}

  public UCEPage(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEPage(JCas jcas) { super(jcas); }

  public String getCorpusId() { return getStringFeature("corpusId"); }

  public void setCorpusId(String value) { setStringFeature("corpusId", value); }

  public String getDocumentId() { return getStringFeature("documentId"); }

  public void setDocumentId(String value) { setStringFeature("documentId", value); }

  public int getPageNumber() { return getIntFeature("pageNumber"); }

  public void setPageNumber(int value) { setIntFeature("pageNumber", value); }
}
