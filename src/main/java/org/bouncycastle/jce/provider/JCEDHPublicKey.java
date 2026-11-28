package org.bouncycastle.jce.provider;

import Or.Bv3FS;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.VI3TfJlk;
import p486pr.LNd998w;
import p486pr.SFMiYa;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class JCEDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private DHParameterSpec dhSpec;
    private O0DWnU info;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f4131y;

    public JCEDHPublicKey(Bv3FS bv3FS) {
        this.f4131y = bv3FS.eLbhX59K();
        this.dhSpec = new DHParameterSpec(bv3FS.aXYSYCVY().osx7Pl0E(), bv3FS.aXYSYCVY().aXYSYCVY(), bv3FS.aXYSYCVY().zDWsfFRp());
    }

    private boolean isPKCSParam(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            return true;
        }
        if (aliKj1I.size() > 3) {
            return false;
        }
        return VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(2)).ceTXybVl().compareTo(BigInteger.valueOf((long) VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).ceTXybVl().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f4131y = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getY());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        O0DWnU o0DWnU = this.info;
        return o0DWnU != null ? KeyUtil.getEncodedSubjectPublicKeyInfo(o0DWnU) : KeyUtil.getEncodedSubjectPublicKeyInfo(new AAnYcst(SFMiYa.gOqrBax, new LNd998w(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new VI3TfJlk(this.f4131y));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.f4131y;
    }

    public JCEDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f4131y = bigInteger;
        this.dhSpec = dHParameterSpec;
    }

    public JCEDHPublicKey(DHPublicKey dHPublicKey) {
        this.f4131y = dHPublicKey.getY();
        this.dhSpec = dHPublicKey.getParams();
    }

    public JCEDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f4131y = dHPublicKeySpec.getY();
        this.dhSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    public JCEDHPublicKey(O0DWnU o0DWnU) {
        DHParameterSpec dHParameterSpec;
        this.info = o0DWnU;
        try {
            this.f4131y = ((VI3TfJlk) o0DWnU.qLLw0g()).ceTXybVl();
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(o0DWnU.zDWsfFRp().qLLw0g());
            JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
            if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax) || isPKCSParam(aliKj1IEgsKh)) {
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
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }
}
