package org.texttechnologylab.annotation.domain;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

public class Sequence extends Association {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Sequence.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Sequence() {}
  public Sequence(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Sequence(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public Domain getPrevious() {
    if (Sequence_Type.featOkTst && ((Sequence_Type) jcasType).casFeat_previous == null)
      jcasType.jcas.throwFeatMissing("previous", "org.texttechnologylab.annotation.domain.Sequence");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Sequence_Type) jcasType).casFeatCode_previous)));
  }

  public void setPrevious(Domain v) {
    if (Sequence_Type.featOkTst && ((Sequence_Type) jcasType).casFeat_previous == null)
      jcasType.jcas.throwFeatMissing("previous", "org.texttechnologylab.annotation.domain.Sequence");
    jcasType.ll_cas.ll_setRefValue(addr, ((Sequence_Type) jcasType).casFeatCode_previous, jcasType.ll_cas.ll_getFSRef(v));
  }

  public Domain getNext() {
    if (Sequence_Type.featOkTst && ((Sequence_Type) jcasType).casFeat_next == null)
      jcasType.jcas.throwFeatMissing("next", "org.texttechnologylab.annotation.domain.Sequence");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Sequence_Type) jcasType).casFeatCode_next)));
  }

  public void setNext(Domain v) {
    if (Sequence_Type.featOkTst && ((Sequence_Type) jcasType).casFeat_next == null)
      jcasType.jcas.throwFeatMissing("next", "org.texttechnologylab.annotation.domain.Sequence");
    jcasType.ll_cas.ll_setRefValue(addr, ((Sequence_Type) jcasType).casFeatCode_next, jcasType.ll_cas.ll_getFSRef(v));
  }

  public int getOrder() {
    if (Sequence_Type.featOkTst && ((Sequence_Type) jcasType).casFeat_order == null)
      jcasType.jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Sequence");
    return jcasType.ll_cas.ll_getIntValue(addr, ((Sequence_Type) jcasType).casFeatCode_order);
  }

  public void setOrder(int v) {
    if (Sequence_Type.featOkTst && ((Sequence_Type) jcasType).casFeat_order == null)
      jcasType.jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Sequence");
    jcasType.ll_cas.ll_setIntValue(addr, ((Sequence_Type) jcasType).casFeatCode_order, v);
  }
}
