package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p211gr.H8UuVVi;
import p211gr.JmXmcSi;
import p211gr.U080F;
import p211gr.XbU7b;
import p547rs.Lx1jI;

/* JADX INFO: loaded from: classes5.dex */
public class PKCS12BagAttributeCarrierImpl implements Lx1jI {
    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;

    public PKCS12BagAttributeCarrierImpl() {
        this(new Hashtable(), new Vector());
    }

    public Hashtable getAttributes() {
        return this.pkcs12Attributes;
    }

    @Override // p547rs.Lx1jI
    public XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return (XbU7b) this.pkcs12Attributes.get(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.pkcs12Ordering.elements();
    }

    public Vector getOrdering() {
        return this.pkcs12Ordering;
    }

    public void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object object = objectInputStream.readObject();
        if (object instanceof Hashtable) {
            this.pkcs12Attributes = (Hashtable) object;
            this.pkcs12Ordering = (Vector) objectInputStream.readObject();
        } else {
            U080F u080f = new U080F((byte[]) object);
            while (true) {
                JmXmcSi jmXmcSi = (JmXmcSi) u080f.uTIfLNK0();
                if (jmXmcSi == null) {
                    return;
                } else {
                    setBagAttribute(jmXmcSi, u080f.uTIfLNK0());
                }
            }
        }
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        if (this.pkcs12Attributes.containsKey(jmXmcSi)) {
            this.pkcs12Attributes.put(jmXmcSi, xbU7b);
        } else {
            this.pkcs12Attributes.put(jmXmcSi, xbU7b);
            this.pkcs12Ordering.addElement(jmXmcSi);
        }
    }

    public int size() {
        return this.pkcs12Ordering.size();
    }

    public void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object byteArray;
        if (this.pkcs12Ordering.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            byteArray = new Vector();
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            H8UuVVi h8UuVViEszJ2B0a = H8UuVVi.eszJ2B0a(byteArrayOutputStream);
            Enumeration bagAttributeKeys = getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(bagAttributeKeys.nextElement());
                h8UuVViEszJ2B0a.bsO5Vo(jmXmcSiSgXstV);
                h8UuVViEszJ2B0a.n84TFkA9((XbU7b) this.pkcs12Attributes.get(jmXmcSiSgXstV));
            }
            byteArray = byteArrayOutputStream.toByteArray();
        }
        objectOutputStream.writeObject(byteArray);
    }

    public PKCS12BagAttributeCarrierImpl(Hashtable hashtable, Vector vector) {
        this.pkcs12Attributes = hashtable;
        this.pkcs12Ordering = vector;
    }
}
