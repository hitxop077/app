package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import Or.UvR31Td;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.VI3TfJlk;
import p273is.MY3jR;
import p547rs.XbU7b;
import p577ss.HicDZW;
import p577ss.Lx1jI;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class BCElGamalPublicKey implements XbU7b, DHPublicKey {
    static final long serialVersionUID = 8712728417091216948L;
    private transient HicDZW elSpec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f4123y;

    public BCElGamalPublicKey(UvR31Td uvR31Td) {
        this.f4123y = uvR31Td.eLbhX59K();
        this.elSpec = new HicDZW(uvR31Td.aXYSYCVY().eLbhX59K(), uvR31Td.aXYSYCVY().eszJ2B0a());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.elSpec = new HicDZW((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.elSpec.aXYSYCVY());
        objectOutputStream.writeObject(this.elSpec.eszJ2B0a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new O0DWnU(new AAnYcst(p273is.AAnYcst.q1ORKN, new MY3jR(this.elSpec.aXYSYCVY(), this.elSpec.eszJ2B0a())), new VI3TfJlk(this.f4123y)).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p547rs.XbU7b, p547rs.LNd998w
    public HicDZW getParameters() {
        return this.elSpec;
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.aXYSYCVY(), this.elSpec.eszJ2B0a());
    }

    @Override // p547rs.XbU7b, javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.f4123y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public BCElGamalPublicKey(BigInteger bigInteger, HicDZW hicDZW) {
        this.f4123y = bigInteger;
        this.elSpec = hicDZW;
    }

    public BCElGamalPublicKey(DHPublicKey dHPublicKey) {
        this.f4123y = dHPublicKey.getY();
        this.elSpec = new HicDZW(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    public BCElGamalPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f4123y = dHPublicKeySpec.getY();
        this.elSpec = new HicDZW(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    public BCElGamalPublicKey(XbU7b xbU7b) {
        this.f4123y = xbU7b.getY();
        this.elSpec = xbU7b.getParameters();
    }

    public BCElGamalPublicKey(Lx1jI lx1jI) {
        throw null;
    }

    public BCElGamalPublicKey(O0DWnU o0DWnU) {
        MY3jR mY3jRIvfTYNl = MY3jR.ivfTYNl(o0DWnU.zDWsfFRp().qLLw0g());
        try {
            this.f4123y = ((VI3TfJlk) o0DWnU.qLLw0g()).ceTXybVl();
            this.elSpec = new HicDZW(mY3jRIvfTYNl.dUI84(), mY3jRIvfTYNl.zDWsfFRp());
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }
}
