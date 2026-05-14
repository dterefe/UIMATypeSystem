package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEDocument extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEDocument";
  public static final int typeIndexID = JCasRegistry.register(UCEDocument.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEDocument() {}

  public UCEDocument(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEDocument(JCas jcas) { super(jcas); }

  public String getCorpusId() { return getStringFeature("corpusId"); }

  public void setCorpusId(String value) { setStringFeature("corpusId", value); }

  public String getDocumentId() { return getStringFeature("documentId"); }

  public void setDocumentId(String value) { setStringFeature("documentId", value); }

  public String getSourcePath() { return getStringFeature("sourcePath"); }

  public void setSourcePath(String value) { setStringFeature("sourcePath", value); }
}
