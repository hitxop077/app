package org.bouncycastle.jce.provider;

import Or.UvR31Td;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p211gr.VI3TfJlk;
import p273is.MY3jR;
import p547rs.XbU7b;
import p577ss.HicDZW;
import p577ss.Lx1jI;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class JCEElGamalPublicKey implements XbU7b, DHPublicKey {
    static final long serialVersionUID = 8712728417091216948L;
    private HicDZW elSpec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f4135y;

    public JCEElGamalPublicKey(UvR31Td uvR31Td) {
        this.f4135y = uvR31Td.eLbhX59K();
        this.elSpec = new HicDZW(uvR31Td.aXYSYCVY().eLbhX59K(), uvR31Td.aXYSYCVY().eszJ2B0a());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f4135y = (BigInteger) objectInputStream.readObject();
        this.elSpec = new HicDZW((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getY());
        objectOutputStream.writeObject(this.elSpec.aXYSYCVY());
        objectOutputStream.writeObject(this.elSpec.eszJ2B0a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new AAnYcst(p273is.AAnYcst.q1ORKN, new MY3jR(this.elSpec.aXYSYCVY(), this.elSpec.eszJ2B0a())), new VI3TfJlk(this.f4135y));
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
        return this.f4135y;
    }

    public JCEElGamalPublicKey(BigInteger bigInteger, HicDZW hicDZW) {
        this.f4135y = bigInteger;
        this.elSpec = hicDZW;
    }

    public JCEElGamalPublicKey(DHPublicKey dHPublicKey) {
        this.f4135y = dHPublicKey.getY();
        this.elSpec = new HicDZW(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    public JCEElGamalPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f4135y = dHPublicKeySpec.getY();
        this.elSpec = new HicDZW(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    public JCEElGamalPublicKey(XbU7b xbU7b) {
        this.f4135y = xbU7b.getY();
        this.elSpec = xbU7b.getParameters();
    }

    public JCEElGamalPublicKey(Lx1jI lx1jI) {
        throw null;
    }

    public JCEElGamalPublicKey(O0DWnU o0DWnU) {
        MY3jR mY3jRIvfTYNl = MY3jR.ivfTYNl(o0DWnU.zDWsfFRp().qLLw0g());
        try {
            this.f4135y = ((VI3TfJlk) o0DWnU.qLLw0g()).ceTXybVl();
            this.elSpec = new HicDZW(mY3jRIvfTYNl.dUI84(), mY3jRIvfTYNl.zDWsfFRp());
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }
}
