package org.texttechnologylab.annotation.biofid;

import org.apache.uima.jcas.JCas;
import org.apache.uima.jcas.JCasRegistry;
import org.apache.uima.jcas.cas.TOP_Type;
import org.texttechnologylab.annotation.domain.Domain;

public class Journal extends Domain {
  @SuppressWarnings("hiding")
  public final static int typeIndexID = JCasRegistry.register(Journal.class);
  @SuppressWarnings("hiding")
  public final static int type = typeIndexID;
  @Override
  public int getTypeIndexID() { return typeIndexID; }
  protected Journal() {}
  public Journal(int addr, TOP_Type type) { super(addr, type); readObject(); }
  public Journal(JCas jcas) { super(jcas); readObject(); }
  private void readObject() {}
}
