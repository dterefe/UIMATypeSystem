package org.texttechnologylab.annotation.biofid;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.texttechnologylab.annotation.domain.Domain;

public class Issue extends Domain {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Issue.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }
  protected Issue() {}
  public Issue(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Issue(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public String getNumber() {
    if (Issue_Type.featOkTst && ((Issue_Type) jcasType).casFeat_number == null)
      jcasType.jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Issue");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Issue_Type) jcasType).casFeatCode_number);
  }

  public void setNumber(String v) {
    if (Issue_Type.featOkTst && ((Issue_Type) jcasType).casFeat_number == null)
      jcasType.jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Issue");
    jcasType.ll_cas.ll_setStringValue(addr, ((Issue_Type) jcasType).casFeatCode_number, v);
  }

  public String getYear() {
    if (Issue_Type.featOkTst && ((Issue_Type) jcasType).casFeat_year == null)
      jcasType.jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Issue");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Issue_Type) jcasType).casFeatCode_year);
  }

  public void setYear(String v) {
    if (Issue_Type.featOkTst && ((Issue_Type) jcasType).casFeat_year == null)
      jcasType.jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Issue");
    jcasType.ll_cas.ll_setStringValue(addr, ((Issue_Type) jcasType).casFeatCode_year, v);
  }
}
