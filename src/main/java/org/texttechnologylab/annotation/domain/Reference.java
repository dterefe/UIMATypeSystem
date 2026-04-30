package org.texttechnologylab.annotation.domain;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;

public class Reference extends Association {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Reference.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Reference() {}
  public Reference(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Reference(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public Domain getContext() {
    if (Reference_Type.featOkTst && ((Reference_Type) jcasType).casFeat_context == null)
      jcasType.jcas.throwFeatMissing("context", "org.texttechnologylab.annotation.domain.Reference");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Reference_Type) jcasType).casFeatCode_context)));
  }

  public void setContext(Domain v) {
    if (Reference_Type.featOkTst && ((Reference_Type) jcasType).casFeat_context == null)
      jcasType.jcas.throwFeatMissing("context", "org.texttechnologylab.annotation.domain.Reference");
    jcasType.ll_cas.ll_setRefValue(addr, ((Reference_Type) jcasType).casFeatCode_context, jcasType.ll_cas.ll_getFSRef(v));
  }

  public Domain getReferent() {
    if (Reference_Type.featOkTst && ((Reference_Type) jcasType).casFeat_referent == null)
      jcasType.jcas.throwFeatMissing("referent", "org.texttechnologylab.annotation.domain.Reference");
    return (Domain) (jcasType.ll_cas.ll_getFSForRef(jcasType.ll_cas.ll_getRefValue(addr, ((Reference_Type) jcasType).casFeatCode_referent)));
  }

  public void setReferent(Domain v) {
    if (Reference_Type.featOkTst && ((Reference_Type) jcasType).casFeat_referent == null)
      jcasType.jcas.throwFeatMissing("referent", "org.texttechnologylab.annotation.domain.Reference");
    jcasType.ll_cas.ll_setRefValue(addr, ((Reference_Type) jcasType).casFeatCode_referent, jcasType.ll_cas.ll_getFSRef(v));
  }

  public String getRole() {
    if (Reference_Type.featOkTst && ((Reference_Type) jcasType).casFeat_role == null)
      jcasType.jcas.throwFeatMissing("role", "org.texttechnologylab.annotation.domain.Reference");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Reference_Type) jcasType).casFeatCode_role);
  }

  public void setRole(String v) {
    if (Reference_Type.featOkTst && ((Reference_Type) jcasType).casFeat_role == null)
      jcasType.jcas.throwFeatMissing("role", "org.texttechnologylab.annotation.domain.Reference");
    jcasType.ll_cas.ll_setStringValue(addr, ((Reference_Type) jcasType).casFeatCode_role, v);
  }
}
