package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCECorpus extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCECorpus";
  public static final int typeIndexID = JCasRegistry.register(UCECorpus.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCECorpus() {}

  public UCECorpus(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCECorpus(JCas jcas) { super(jcas); }

  public String getConfigHash() { return getStringFeature("configHash"); }

  public void setConfigHash(String value) { setStringFeature("configHash", value); }

  public String getSourcePath() { return getStringFeature("sourcePath"); }

  public void setSourcePath(String value) { setStringFeature("sourcePath", value); }
}
