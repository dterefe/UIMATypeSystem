package org.texttechnologylab.annotation.domain;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

public class Membership extends Association {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Membership.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Membership() {}
  public Membership(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Membership(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public Domain getWhole() {
    if (Membership_Type.featOkTst && ((Membership_Type) jcasType).casFeat_whole == null)
      jcasType.jcas.throwFeatMissing("whole", "org.texttechnologylab.annotation.domain.Membership");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Membership_Type) jcasType).casFeatCode_whole)));
  }

  public void setWhole(Domain v) {
    if (Membership_Type.featOkTst && ((Membership_Type) jcasType).casFeat_whole == null)
      jcasType.jcas.throwFeatMissing("whole", "org.texttechnologylab.annotation.domain.Membership");
    jcasType.ll_cas.ll_setRefValue(addr, ((Membership_Type) jcasType).casFeatCode_whole, jcasType.ll_cas.ll_getFSRef(v));
  }

  public Domain getPart() {
    if (Membership_Type.featOkTst && ((Membership_Type) jcasType).casFeat_part == null)
      jcasType.jcas.throwFeatMissing("part", "org.texttechnologylab.annotation.domain.Membership");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Membership_Type) jcasType).casFeatCode_part)));
  }

  public void setPart(Domain v) {
    if (Membership_Type.featOkTst && ((Membership_Type) jcasType).casFeat_part == null)
      jcasType.jcas.throwFeatMissing("part", "org.texttechnologylab.annotation.domain.Membership");
    jcasType.ll_cas.ll_setRefValue(addr, ((Membership_Type) jcasType).casFeatCode_part, jcasType.ll_cas.ll_getFSRef(v));
  }

  public int getOrder() {
    if (Membership_Type.featOkTst && ((Membership_Type) jcasType).casFeat_order == null)
      jcasType.jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Membership");
    return jcasType.ll_cas.ll_getIntValue(addr, ((Membership_Type) jcasType).casFeatCode_order);
  }

  public void setOrder(int v) {
    if (Membership_Type.featOkTst && ((Membership_Type) jcasType).casFeat_order == null)
      jcasType.jcas.throwFeatMissing("order", "org.texttechnologylab.annotation.domain.Membership");
    jcasType.ll_cas.ll_setIntValue(addr, ((Membership_Type) jcasType).casFeatCode_order, v);
  }
}
