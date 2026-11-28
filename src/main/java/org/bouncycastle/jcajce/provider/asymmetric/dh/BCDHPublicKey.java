package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Or.Bv3FS;
import Or.JQAVH;
import Or.VVpVRy;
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
import p428ns.AAnYcst;
import p486pr.LNd998w;
import p486pr.SFMiYa;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class BCDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private transient Bv3FS dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient O0DWnU info;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f4111y;

    public BCDHPublicKey(Bv3FS bv3FS) {
        this.f4111y = bv3FS.eLbhX59K();
        this.dhSpec = new AAnYcst(bv3FS.aXYSYCVY());
        this.dhPublicKey = bv3FS;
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

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public Bv3FS engineGetKeyParameters() {
        return this.dhPublicKey;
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
        return "DH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        O0DWnU o0DWnU = this.info;
        if (o0DWnU != null) {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(o0DWnU);
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (!(dHParameterSpec instanceof AAnYcst) || ((AAnYcst) dHParameterSpec).aXYSYCVY() == null) {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new p696wr.AAnYcst(SFMiYa.gOqrBax, new LNd998w(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).toASN1Primitive()), new VI3TfJlk(this.f4111y));
        }
        JQAVH jqavhEszJ2B0a = ((AAnYcst) this.dhSpec).eszJ2B0a();
        VVpVRy vVpVRyOZ7qYn = jqavhEszJ2B0a.oZ7qYn();
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new p696wr.AAnYcst(p725xr.SFMiYa.csdTuPIG, new p725xr.AAnYcst(jqavhEszJ2B0a.osx7Pl0E(), jqavhEszJ2B0a.aXYSYCVY(), jqavhEszJ2B0a.dUI84(), jqavhEszJ2B0a.eLbhX59K(), vVpVRyOZ7qYn != null ? new p725xr.LNd998w(vVpVRyOZ7qYn.aXYSYCVY(), vVpVRyOZ7qYn.eszJ2B0a()) : null).toASN1Primitive()), new VI3TfJlk(this.f4111y));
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
        return this.f4111y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public String toString() {
        return DHUtil.publicKeyToString("DH", this.f4111y, new JQAVH(this.dhSpec.getP(), this.dhSpec.getG()));
    }

    public BCDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f4111y = bigInteger;
        this.dhSpec = dHParameterSpec;
        this.dhPublicKey = dHParameterSpec instanceof AAnYcst ? new Bv3FS(bigInteger, ((AAnYcst) dHParameterSpec).eszJ2B0a()) : new Bv3FS(bigInteger, new JQAVH(dHParameterSpec.getP(), dHParameterSpec.getG()));
    }

    public BCDHPublicKey(DHPublicKey dHPublicKey) {
        this.f4111y = dHPublicKey.getY();
        DHParameterSpec params = dHPublicKey.getParams();
        this.dhSpec = params;
        if (params instanceof AAnYcst) {
            this.dhPublicKey = new Bv3FS(this.f4111y, ((AAnYcst) params).eszJ2B0a());
        } else {
            this.dhPublicKey = new Bv3FS(this.f4111y, new JQAVH(this.dhSpec.getP(), this.dhSpec.getG()));
        }
    }

    public BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f4111y = dHPublicKeySpec.getY();
        DHParameterSpec dHParameterSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        this.dhSpec = dHParameterSpec;
        if (dHParameterSpec instanceof AAnYcst) {
            this.dhPublicKey = new Bv3FS(this.f4111y, ((AAnYcst) dHParameterSpec).eszJ2B0a());
        } else {
            this.dhPublicKey = new Bv3FS(this.f4111y, new JQAVH(dHPublicKeySpec.getP(), dHPublicKeySpec.getG()));
        }
    }

    public BCDHPublicKey(O0DWnU o0DWnU) {
        this.info = o0DWnU;
        try {
            this.f4111y = ((VI3TfJlk) o0DWnU.qLLw0g()).ceTXybVl();
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(o0DWnU.zDWsfFRp().qLLw0g());
            JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
            if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax) || isPKCSParam(aliKj1IEgsKh)) {
                LNd998w lNd998wIvfTYNl = LNd998w.ivfTYNl(aliKj1IEgsKh);
                if (lNd998wIvfTYNl.dUI84() != null) {
                    this.dhSpec = new DHParameterSpec(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp(), lNd998wIvfTYNl.dUI84().intValue());
                    this.dhPublicKey = new Bv3FS(this.f4111y, new JQAVH(this.dhSpec.getP(), this.dhSpec.getG(), null, this.dhSpec.getL()));
                    return;
                } else {
                    this.dhSpec = new DHParameterSpec(lNd998wIvfTYNl.qLLw0g(), lNd998wIvfTYNl.zDWsfFRp());
                    this.dhPublicKey = new Bv3FS(this.f4111y, new JQAVH(this.dhSpec.getP(), this.dhSpec.getG()));
                    return;
                }
            }
            if (!jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.csdTuPIG)) {
                throw new IllegalArgumentException("unknown algorithm type: " + jmXmcSiZDWsfFRp);
            }
            p725xr.AAnYcst aAnYcstIvfTYNl = p725xr.AAnYcst.ivfTYNl(aliKj1IEgsKh);
            p725xr.LNd998w lNd998wMTWLV = aAnYcstIvfTYNl.mTWLV();
            if (lNd998wMTWLV != null) {
                this.dhPublicKey = new Bv3FS(this.f4111y, new JQAVH(aAnYcstIvfTYNl.q1ORKN(), aAnYcstIvfTYNl.zDWsfFRp(), aAnYcstIvfTYNl.yxejkub(), aAnYcstIvfTYNl.dUI84(), new VVpVRy(lNd998wMTWLV.dUI84(), lNd998wMTWLV.ivfTYNl().intValue())));
            } else {
                this.dhPublicKey = new Bv3FS(this.f4111y, new JQAVH(aAnYcstIvfTYNl.q1ORKN(), aAnYcstIvfTYNl.zDWsfFRp(), aAnYcstIvfTYNl.yxejkub(), aAnYcstIvfTYNl.dUI84(), null));
            }
            this.dhSpec = new AAnYcst(this.dhPublicKey.aXYSYCVY());
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }
}
