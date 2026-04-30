package org.texttechnologylab.annotation.biofid;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.texttechnologylab.annotation.domain.Domain;

public class Page extends Domain {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Page.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }
  protected Page() {}
  public Page(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Page(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public int getNumber() {
    if (Page_Type.featOkTst && ((Page_Type) jcasType).casFeat_number == null)
      jcasType.jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Page");
    return jcasType.ll_cas.ll_getIntValue(addr, ((Page_Type) jcasType).casFeatCode_number);
  }

  public void setNumber(int v) {
    if (Page_Type.featOkTst && ((Page_Type) jcasType).casFeat_number == null)
      jcasType.jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Page");
    jcasType.ll_cas.ll_setIntValue(addr, ((Page_Type) jcasType).casFeatCode_number, v);
  }
}
