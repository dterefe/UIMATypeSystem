package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Reference extends Association {
  public static final String _TypeName = "org.texttechnologylab.annotation.domain.Reference";
  public static final int typeIndexID = JCasRegistry.register(Reference.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Reference() {}

  public Reference(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Reference(JCas jcas) { super(jcas); }

  public Domain getContext() { return getFeature("context"); }

  public void setContext(Domain value) { setFeature("context", value); }

  public Domain getReferent() { return getFeature("referent"); }

  public void setReferent(Domain value) { setFeature("referent", value); }

  public String getRole() { return getStringFeature("role"); }

  public void setRole(String value) { setStringFeature("role", value); }
}
