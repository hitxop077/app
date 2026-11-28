package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Or.FsJiNjAN;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p211gr.BcXKTU;
import p211gr.JmXmcSi;
import p334kr.MY3jR;
import p334kr.XbU7b;
import p547rs.GU39Hcg;
import p547rs.JQAVH;
import p577ss.Bv3FS;
import p577ss.SFMiYa;
import p577ss.U080F;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class BCGOST3410PublicKey implements JQAVH {
    static final long serialVersionUID = -6251023343619275990L;
    private transient GU39Hcg gost3410Spec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f4125y;

    public BCGOST3410PublicKey(FsJiNjAN fsJiNjAN, Bv3FS bv3FS) {
        this.f4125y = fsJiNjAN.eLbhX59K();
        this.gost3410Spec = bv3FS;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new Bv3FS(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
            return;
        }
        this.gost3410Spec = new Bv3FS(new SFMiYa((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
        objectInputStream.readObject();
        objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object objEszJ2B0a;
        objectOutputStream.defaultWriteObject();
        if (this.gost3410Spec.aXYSYCVY() != null) {
            objEszJ2B0a = this.gost3410Spec.aXYSYCVY();
        } else {
            objectOutputStream.writeObject(null);
            objectOutputStream.writeObject(this.gost3410Spec.eszJ2B0a().aXYSYCVY());
            objectOutputStream.writeObject(this.gost3410Spec.eszJ2B0a().eLbhX59K());
            objEszJ2B0a = this.gost3410Spec.eszJ2B0a().eszJ2B0a();
        }
        objectOutputStream.writeObject(objEszJ2B0a);
        objectOutputStream.writeObject(this.gost3410Spec.zDWsfFRp());
        objectOutputStream.writeObject(this.gost3410Spec.eLbhX59K());
    }

    public boolean equals(Object obj) {
        if (obj instanceof BCGOST3410PublicKey) {
            BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
            if (this.f4125y.equals(bCGOST3410PublicKey.f4125y) && this.gost3410Spec.equals(bCGOST3410PublicKey.gost3410Spec)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] byteArray = getY().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = byteArray[(byteArray.length - 1) - i10];
        }
        try {
            GU39Hcg gU39Hcg = this.gost3410Spec;
            return KeyUtil.getEncodedSubjectPublicKeyInfo(gU39Hcg instanceof Bv3FS ? gU39Hcg.eLbhX59K() != null ? new O0DWnU(new AAnYcst(MY3jR.q1ORKN, new XbU7b(new JmXmcSi(this.gost3410Spec.aXYSYCVY()), new JmXmcSi(this.gost3410Spec.zDWsfFRp()), new JmXmcSi(this.gost3410Spec.eLbhX59K()))), new BcXKTU(bArr)) : new O0DWnU(new AAnYcst(MY3jR.q1ORKN, new XbU7b(new JmXmcSi(this.gost3410Spec.aXYSYCVY()), new JmXmcSi(this.gost3410Spec.zDWsfFRp()))), new BcXKTU(bArr)) : new O0DWnU(new AAnYcst(MY3jR.q1ORKN), new BcXKTU(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p547rs.JQAVH
    public GU39Hcg getParameters() {
        return this.gost3410Spec;
    }

    @Override // p547rs.JQAVH
    public BigInteger getY() {
        return this.f4125y;
    }

    public int hashCode() {
        return this.f4125y.hashCode() ^ this.gost3410Spec.hashCode();
    }

    public String toString() {
        try {
            return GOSTUtil.publicKeyToString("GOST3410", this.f4125y, ((FsJiNjAN) GOST3410Util.generatePublicKeyParameter(this)).aXYSYCVY());
        } catch (InvalidKeyException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public BCGOST3410PublicKey(BigInteger bigInteger, Bv3FS bv3FS) {
        this.f4125y = bigInteger;
        this.gost3410Spec = bv3FS;
    }

    public BCGOST3410PublicKey(JQAVH jqavh) {
        this.f4125y = jqavh.getY();
        this.gost3410Spec = jqavh.getParameters();
    }

    public BCGOST3410PublicKey(U080F u080f) {
        this.f4125y = u080f.zDWsfFRp();
        this.gost3410Spec = new Bv3FS(new SFMiYa(u080f.aXYSYCVY(), u080f.eLbhX59K(), u080f.eszJ2B0a()));
    }

    public BCGOST3410PublicKey(O0DWnU o0DWnU) {
        XbU7b xbU7bDUI84 = XbU7b.dUI84(o0DWnU.zDWsfFRp().qLLw0g());
        try {
            byte[] bArrEgsKh = ((BcXKTU) o0DWnU.qLLw0g()).egsKh();
            byte[] bArr = new byte[bArrEgsKh.length];
            for (int i10 = 0; i10 != bArrEgsKh.length; i10++) {
                bArr[i10] = bArrEgsKh[(bArrEgsKh.length - 1) - i10];
            }
            this.f4125y = new BigInteger(1, bArr);
            this.gost3410Spec = Bv3FS.ivfTYNl(xbU7bDUI84);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }
}
