package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEType extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEType";
  public static final int typeIndexID = JCasRegistry.register(UCEType.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEType() {}

  public UCEType(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEType(JCas jcas) { super(jcas); }

  public String getTypeName() { return getStringFeature("typeName"); }

  public void setTypeName(String value) { setStringFeature("typeName", value); }

  public String getSuperTypeName() { return getStringFeature("superTypeName"); }

  public void setSuperTypeName(String value) { setStringFeature("superTypeName", value); }
}
