package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEOperation extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEOperation";
  public static final int typeIndexID = JCasRegistry.register(UCEOperation.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEOperation() {}

  public UCEOperation(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEOperation(JCas jcas) { super(jcas); }

  public String getOperationName() { return getStringFeature("operationName"); }

  public void setOperationName(String value) { setStringFeature("operationName", value); }

  public String getStatus() { return getStringFeature("status"); }

  public void setStatus(String value) { setStringFeature("status", value); }

  public int getRetries() { return getIntFeature("retries"); }

  public void setRetries(int value) { setIntFeature("retries", value); }

  public String getError() { return getStringFeature("error"); }

  public void setError(String value) { setStringFeature("error", value); }
}
