package org.texttechnologylab.annotation.domain;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

public class Equivalence extends Association {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Equivalence.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Equivalence() {}
  public Equivalence(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Equivalence(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public Domain getOne() {
    if (Equivalence_Type.featOkTst && ((Equivalence_Type) jcasType).casFeat_one == null)
      jcasType.jcas.throwFeatMissing("one", "org.texttechnologylab.annotation.domain.Equivalence");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Equivalence_Type) jcasType).casFeatCode_one)));
  }

  public void setOne(Domain v) {
    if (Equivalence_Type.featOkTst && ((Equivalence_Type) jcasType).casFeat_one == null)
      jcasType.jcas.throwFeatMissing("one", "org.texttechnologylab.annotation.domain.Equivalence");
    jcasType.ll_cas.ll_setRefValue(addr, ((Equivalence_Type) jcasType).casFeatCode_one, jcasType.ll_cas.ll_getFSRef(v));
  }

  public Domain getOther() {
    if (Equivalence_Type.featOkTst && ((Equivalence_Type) jcasType).casFeat_other == null)
      jcasType.jcas.throwFeatMissing("other", "org.texttechnologylab.annotation.domain.Equivalence");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Equivalence_Type) jcasType).casFeatCode_other)));
  }

  public void setOther(Domain v) {
    if (Equivalence_Type.featOkTst && ((Equivalence_Type) jcasType).casFeat_other == null)
      jcasType.jcas.throwFeatMissing("other", "org.texttechnologylab.annotation.domain.Equivalence");
    jcasType.ll_cas.ll_setRefValue(addr, ((Equivalence_Type) jcasType).casFeatCode_other, jcasType.ll_cas.ll_getFSRef(v));
  }

  public String getBasis() {
    if (Equivalence_Type.featOkTst && ((Equivalence_Type) jcasType).casFeat_basis == null)
      jcasType.jcas.throwFeatMissing("basis", "org.texttechnologylab.annotation.domain.Equivalence");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Equivalence_Type) jcasType).casFeatCode_basis);
  }

  public void setBasis(String v) {
    if (Equivalence_Type.featOkTst && ((Equivalence_Type) jcasType).casFeat_basis == null)
      jcasType.jcas.throwFeatMissing("basis", "org.texttechnologylab.annotation.domain.Equivalence");
    jcasType.ll_cas.ll_setStringValue(addr, ((Equivalence_Type) jcasType).casFeatCode_basis, v);
  }
}
