package org.bouncycastle.jce.provider;

import Or.NUIvmoc;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.JmXmcSi;
import p211gr.XbU7b;
import p486pr.VI3TfJlk;
import p547rs.Lx1jI;
import p696wr.AAnYcst;
import p696wr.Gyx10a;
import p725xr.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class JDKDSAPrivateKey implements DSAPrivateKey, Lx1jI {
    private static final long serialVersionUID = -4677259546958385734L;
    private PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    DSAParams dsaSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    BigInteger f4136x;

    public JDKDSAPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.f4136x = (BigInteger) objectInputStream.readObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        PKCS12BagAttributeCarrierImpl pKCS12BagAttributeCarrierImpl = new PKCS12BagAttributeCarrierImpl();
        this.attrCarrier = pKCS12BagAttributeCarrierImpl;
        pKCS12BagAttributeCarrierImpl.readObject(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.f4136x);
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
        this.attrCarrier.writeObject(objectOutputStream);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPrivateKey)) {
            return false;
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) obj;
        return getX().equals(dSAPrivateKey.getX()) && getParams().getG().equals(dSAPrivateKey.getParams().getG()) && getParams().getP().equals(dSAPrivateKey.getParams().getP()) && getParams().getQ().equals(dSAPrivateKey.getParams().getQ());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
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
            return new VI3TfJlk(new AAnYcst(SFMiYa.pVONR3, new Gyx10a(this.dsaSpec.getP(), this.dsaSpec.getQ(), this.dsaSpec.getG())), new p211gr.VI3TfJlk(getX())).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.dsaSpec;
    }

    @Override // java.security.interfaces.DSAPrivateKey
    public BigInteger getX() {
        return this.f4136x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public JDKDSAPrivateKey(NUIvmoc nUIvmoc) {
        this.f4136x = nUIvmoc.eLbhX59K();
        this.dsaSpec = new DSAParameterSpec(nUIvmoc.aXYSYCVY().aXYSYCVY(), nUIvmoc.aXYSYCVY().eLbhX59K(), nUIvmoc.aXYSYCVY().eszJ2B0a());
    }

    public JDKDSAPrivateKey(DSAPrivateKey dSAPrivateKey) {
        this.f4136x = dSAPrivateKey.getX();
        this.dsaSpec = dSAPrivateKey.getParams();
    }

    public JDKDSAPrivateKey(DSAPrivateKeySpec dSAPrivateKeySpec) {
        this.f4136x = dSAPrivateKeySpec.getX();
        this.dsaSpec = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
    }

    public JDKDSAPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        Gyx10a gyx10aIvfTYNl = Gyx10a.ivfTYNl(vI3TfJlk.qLLw0g().qLLw0g());
        this.f4136x = p211gr.VI3TfJlk.fk0tr(vI3TfJlk.c1pvtY()).ceTXybVl();
        this.dsaSpec = new DSAParameterSpec(gyx10aIvfTYNl.dUI84(), gyx10aIvfTYNl.qLLw0g(), gyx10aIvfTYNl.zDWsfFRp());
    }
}
