package org.texttechnologylab.annotation.uce;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class UCEView extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.uce.UCEView";
  public static final int typeIndexID = JCasRegistry.register(UCEView.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected UCEView() {}

  public UCEView(TypeImpl type, CASImpl cas) { super(type, cas); }

  public UCEView(JCas jcas) { super(jcas); }

  public String getViewName() { return getStringFeature("viewName"); }

  public void setViewName(String value) { setStringFeature("viewName", value); }
}
