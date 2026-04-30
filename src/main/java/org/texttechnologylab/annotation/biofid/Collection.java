package org.texttechnologylab.annotation.biofid;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.texttechnologylab.annotation.domain.Domain;

public class Collection extends Domain {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Collection.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }
  protected Collection() {}
  public Collection(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Collection(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}
}
