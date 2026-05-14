package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Equivalence extends Association {
  public static final String _TypeName = "org.texttechnologylab.annotation.domain.Equivalence";
  public static final int typeIndexID = JCasRegistry.register(Equivalence.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Equivalence() {}

  public Equivalence(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Equivalence(JCas jcas) { super(jcas); }

  public Domain getOne() { return getFeature("one"); }

  public void setOne(Domain value) { setFeature("one", value); }

  public Domain getOther() { return getFeature("other"); }

  public void setOther(Domain value) { setFeature("other", value); }

  public String getBasis() { return getStringFeature("basis"); }

  public void setBasis(String value) { setStringFeature("basis", value); }
}
