package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.XbU7b;
import p486pr.LNd998w;
import p486pr.SFMiYa;
import p486pr.VI3TfJlk;
import p547rs.Lx1jI;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class JCEDHPrivateKey implements DHPrivateKey, Lx1jI {
    static final long serialVersionUID = 311058815616901812L;
    private Lx1jI attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private DHParameterSpec dhSpec;
    private VI3TfJlk info;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    BigInteger f4130x;

    public JCEDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f4130x = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // p547rs.Lx1jI
    public XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return this.attrCarrier.getBagAttribute(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            VI3TfJlk vI3TfJlk = this.info;
            if (vI3TfJlk == null) {
                vI3TfJlk = new VI3TfJlk(new AAnYcst(SFMiYa.gOqrBax, new LNd998w(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new p211gr.VI3TfJlk(getX()));
            }
            return vI3TfJlk.eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.f4130x;
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public JCEDHPrivateKey(Or.Lx1jI lx1jI) {
        this.f4130x = lx1jI.eLbhX59K();
        this.dhSpec = new DHParameterSpec(lx1jI.aXYSYCVY().osx7Pl0E(), lx1jI.aXYSYCVY().aXYSYCVY(), lx1jI.aXYSYCVY().zDWsfFRp());
    }

    public JCEDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f4130x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    public JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f4130x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public JCEDHPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        DHParameterSpec dHParameterSpec;
        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(vI3TfJlk.qLLw0g().qLLw0g());
        p211gr.VI3TfJlk vI3TfJlkFk0tr = p211gr.VI3TfJlk.fk0tr(vI3TfJlk.c1pvtY());
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        this.info = vI3TfJlk;
        this.f4130x = vI3TfJlkFk0tr.ceTXybVl();
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax)) {
            LNd998w lNd998wIvfTYNl = LNd998w.ivfTYNl(aliKj1IEgsKh);
            dHParameterSpec = lNd998wIvfTYNl.dUI84() != null ? new DHParameterSpec(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp(), lNd998wIvfTYNl.dUI84().intValue()) : new DHParameterSpec(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp());
        } else {
            if (!jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.csdTuPIG)) {
                throw new IllegalArgumentException("unknown algorithm type: " + jmXmcSiZDWsfFRp);
            }
            p725xr.AAnYcst aAnYcstIvfTYNl = p725xr.AAnYcst.ivfTYNl(aliKj1IEgsKh);
            dHParameterSpec = new DHParameterSpec(aAnYcstIvfTYNl.q1ORKN(), aAnYcstIvfTYNl.zDWsfFRp());
        }
        this.dhSpec = dHParameterSpec;
    }
}
