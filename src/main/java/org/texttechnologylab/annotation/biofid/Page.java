package org.texttechnologylab.annotation.biofid;

import org.apache.uima.cas.impl.CASImpl;
import org.apache.uima.cas.impl.TypeImpl;
import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.texttechnologylab.annotation.domain.Domain;

public class Page extends Domain {
  public static final String _TypeName = "org.texttechnologylab.annotation.biofid.Page";
  public static final int typeIndexID = JCasRegistry.register(Page.class);
  public static final int type = typeIndexID;

  @Override
  public int getTypeIndexID() { return typeIndexID; }

  protected Page() {}

  public Page(TypeImpl type, CASImpl cas) { super(type, cas); }

  public Page(JCas jcas) { super(jcas); }

  public int getNumber() { return getIntFeature("number"); }

  public void setNumber(int value) { setIntFeature("number", value); }
}
