package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class Issue extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.biofid.Issue";
  public static final int typeIndexID = JCasRegistry.register(Issue.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Issue() {}

  public Issue(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Issue(JCas jcas) { super(jcas); }

  public String getNumber() { return getStringFeature("number"); }

  public void setNumber(String value) { setStringFeature("number", value); }

  public String getYear() { return getStringFeature("year"); }

  public void setYear(String value) { setStringFeature("year", value); }
}
