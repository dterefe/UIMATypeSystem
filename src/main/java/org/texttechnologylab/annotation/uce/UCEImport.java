package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEImport extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEImport";
  public static final int typeIndexID = JCasRegistry.register(UCEImport.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEImport() {}

  public UCEImport(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEImport(JCas jcas) { super(jcas); }

  public String getStatus() { return getStringFeature("status"); }

  public void setStatus(String value) { setStringFeature("status", value); }

  public String getStartedAt() { return getStringFeature("startedAt"); }

  public void setStartedAt(String value) { setStringFeature("startedAt", value); }

  public String getFinishedAt() { return getStringFeature("finishedAt"); }

  public void setFinishedAt(String value) { setStringFeature("finishedAt", value); }
}
