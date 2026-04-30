package org.texttechnologylab.annotation.biofid;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.texttechnologylab.annotation.domain.Domain;

public class Volume extends Domain {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Volume.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }
  protected Volume() {}
  public Volume(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Volume(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}

  public String getNumber() {
    if (Volume_Type.featOkTst && ((Volume_Type) jcasType).casFeat_number == null)
      jcasType.jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Volume");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Volume_Type) jcasType).casFeatCode_number);
  }

  public void setNumber(String v) {
    if (Volume_Type.featOkTst && ((Volume_Type) jcasType).casFeat_number == null)
      jcasType.jcas.throwFeatMissing("number", "org.texttechnologylab.annotation.biofid.Volume");
    jcasType.ll_cas.ll_setStringValue(addr, ((Volume_Type) jcasType).casFeatCode_number, v);
  }

  public String getYear() {
    if (Volume_Type.featOkTst && ((Volume_Type) jcasType).casFeat_year == null)
      jcasType.jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Volume");
    return jcasType.ll_cas.ll_getStringValue(addr, ((Volume_Type) jcasType).casFeatCode_year);
  }

  public void setYear(String v) {
    if (Volume_Type.featOkTst && ((Volume_Type) jcasType).casFeat_year == null)
      jcasType.jcas.throwFeatMissing("year", "org.texttechnologylab.annotation.biofid.Volume");
    jcasType.ll_cas.ll_setStringValue(addr, ((Volume_Type) jcasType).casFeatCode_year, v);
  }
}
