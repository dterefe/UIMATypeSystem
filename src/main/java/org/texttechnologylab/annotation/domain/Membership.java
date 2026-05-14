package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Membership extends Association {
  public static final String _TypeName = "org.texttechnologylab.annotation.domain.Membership";
  public static final int typeIndexID = JCasRegistry.register(Membership.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Membership() {}

  public Membership(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Membership(JCas jcas) { super(jcas); }

  public Domain getWhole() { return getFeature("whole"); }

  public void setWhole(Domain value) { setFeature("whole", value); }

  public Domain getPart() { return getFeature("part"); }

  public void setPart(Domain value) { setFeature("part", value); }

  public int getOrder() { return getIntFeature("order"); }

  public void setOrder(int value) { setIntFeature("order", value); }
}
