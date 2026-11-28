package org.bouncycastle.jce.provider;

import Or.O5Z56VT6;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.ROakya;
import p211gr.VI3TfJlk;
import p211gr.XbU7b;
import p696wr.AAnYcst;
import p696wr.Gyx10a;
import p696wr.O0DWnU;
import p725xr.SFMiYa;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class JDKDSAPublicKey implements DSAPublicKey {
    private static final long serialVersionUID = 1752452449903495175L;
    private DSAParams dsaSpec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f4137y;

    public JDKDSAPublicKey(O5Z56VT6 o5z56vt6) {
        this.f4137y = o5z56vt6.eLbhX59K();
        this.dsaSpec = new DSAParameterSpec(o5z56vt6.aXYSYCVY().aXYSYCVY(), o5z56vt6.aXYSYCVY().eLbhX59K(), o5z56vt6.aXYSYCVY().eszJ2B0a());
    }

    private boolean isNotNull(XbU7b xbU7b) {
        return (xbU7b == null || ROakya.vo5p9AUA.yxejkub(xbU7b)) ? false : true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f4137y = (BigInteger) objectInputStream.readObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.f4137y);
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        return getY().equals(dSAPublicKey.getY()) && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            DSAParams dSAParams = this.dsaSpec;
            return dSAParams == null ? new O0DWnU(new AAnYcst(SFMiYa.pVONR3), new VI3TfJlk(this.f4137y)).eLbhX59K(ASN1Encoding.DER) : new O0DWnU(new AAnYcst(SFMiYa.pVONR3, new Gyx10a(dSAParams.getP(), this.dsaSpec.getQ(), this.dsaSpec.getG())), new VI3TfJlk(this.f4137y)).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.dsaSpec;
    }

    @Override // java.security.interfaces.DSAPublicKey
    public BigInteger getY() {
        return this.f4137y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("DSA Public Key");
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(strZDWsfFRp);
        return stringBuffer.toString();
    }

    public JDKDSAPublicKey(BigInteger bigInteger, DSAParameterSpec dSAParameterSpec) {
        this.f4137y = bigInteger;
        this.dsaSpec = dSAParameterSpec;
    }

    public JDKDSAPublicKey(DSAPublicKey dSAPublicKey) {
        this.f4137y = dSAPublicKey.getY();
        this.dsaSpec = dSAPublicKey.getParams();
    }

    public JDKDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec) {
        this.f4137y = dSAPublicKeySpec.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
    }

    public JDKDSAPublicKey(O0DWnU o0DWnU) {
        try {
            this.f4137y = ((VI3TfJlk) o0DWnU.qLLw0g()).ceTXybVl();
            if (isNotNull(o0DWnU.zDWsfFRp().qLLw0g())) {
                Gyx10a gyx10aIvfTYNl = Gyx10a.ivfTYNl(o0DWnU.zDWsfFRp().qLLw0g());
                this.dsaSpec = new DSAParameterSpec(gyx10aIvfTYNl.dUI84(), gyx10aIvfTYNl.qLLw0g(), gyx10aIvfTYNl.zDWsfFRp());
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }
}
