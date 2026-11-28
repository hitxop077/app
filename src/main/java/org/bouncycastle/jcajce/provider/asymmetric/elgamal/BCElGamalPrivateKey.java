package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import Or.QChIE25g;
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
import p211gr.JmXmcSi;
import p211gr.XbU7b;
import p273is.MY3jR;
import p486pr.VI3TfJlk;
import p547rs.Lx1jI;
import p547rs.N1vNRFSd;
import p577ss.HicDZW;
import p577ss.JQAVH;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class BCElGamalPrivateKey implements N1vNRFSd, DHPrivateKey, Lx1jI {
    static final long serialVersionUID = 4819350091141529678L;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient HicDZW elSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f4122x;

    public BCElGamalPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.elSpec = new HicDZW((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.elSpec.aXYSYCVY());
        objectOutputStream.writeObject(this.elSpec.eszJ2B0a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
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
            return new VI3TfJlk(new AAnYcst(p273is.AAnYcst.q1ORKN, new MY3jR(this.elSpec.aXYSYCVY(), this.elSpec.eszJ2B0a())), new p211gr.VI3TfJlk(getX())).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p547rs.N1vNRFSd, p547rs.LNd998w
    public HicDZW getParameters() {
        return this.elSpec;
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.aXYSYCVY(), this.elSpec.eszJ2B0a());
    }

    @Override // p547rs.N1vNRFSd, javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.f4122x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public BCElGamalPrivateKey(QChIE25g qChIE25g) {
        this.f4122x = qChIE25g.eLbhX59K();
        this.elSpec = new HicDZW(qChIE25g.aXYSYCVY().eLbhX59K(), qChIE25g.aXYSYCVY().eszJ2B0a());
    }

    public BCElGamalPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f4122x = dHPrivateKey.getX();
        this.elSpec = new HicDZW(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
    }

    public BCElGamalPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f4122x = dHPrivateKeySpec.getX();
        this.elSpec = new HicDZW(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    public BCElGamalPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        MY3jR mY3jRIvfTYNl = MY3jR.ivfTYNl(vI3TfJlk.qLLw0g().qLLw0g());
        this.f4122x = p211gr.VI3TfJlk.fk0tr(vI3TfJlk.c1pvtY()).ceTXybVl();
        this.elSpec = new HicDZW(mY3jRIvfTYNl.dUI84(), mY3jRIvfTYNl.zDWsfFRp());
    }

    public BCElGamalPrivateKey(N1vNRFSd n1vNRFSd) {
        this.f4122x = n1vNRFSd.getX();
        this.elSpec = n1vNRFSd.getParameters();
    }

    public BCElGamalPrivateKey(JQAVH jqavh) {
        throw null;
    }
}
