package org.texttechnologylab.annotation.domain;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;

public class Sequence extends Association {
  public static final String _TypeName = "org.texttechnologylab.annotation.domain.Sequence";
  public static final int typeIndexID = JCasRegistry.register(Sequence.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Sequence() {}

  public Sequence(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Sequence(JCas jcas) { super(jcas); }

  public Domain getPrevious() { return getFeature("previous"); }

  public void setPrevious(Domain value) { setFeature("previous", value); }

  public Domain getNext() { return getFeature("next"); }

  public void setNext(Domain value) { setFeature("next", value); }

  public int getOrder() { return getIntFeature("order"); }

  public void setOrder(int value) { setIntFeature("order", value); }
}
