package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Or.BgOcqi;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.XbU7b;
import p334kr.MY3jR;
import p486pr.VI3TfJlk;
import p547rs.GU39Hcg;
import p547rs.HicDZW;
import p547rs.Lx1jI;
import p577ss.Bv3FS;
import p577ss.SFMiYa;
import p577ss.VVpVRy;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class BCGOST3410PrivateKey implements HicDZW, Lx1jI {
    static final long serialVersionUID = 8581661527592305464L;
    private transient Lx1jI attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient GU39Hcg gost3410Spec;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f4124x;

    public BCGOST3410PrivateKey() {
    }

    private boolean compareObj(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new Bv3FS(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        } else {
            this.gost3410Spec = new Bv3FS(new SFMiYa((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
            objectInputStream.readObject();
            objectInputStream.readObject();
        }
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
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
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return getX().equals(hicDZW.getX()) && getParameters().eszJ2B0a().equals(hicDZW.getParameters().eszJ2B0a()) && compareObj(getParameters().zDWsfFRp(), hicDZW.getParameters().zDWsfFRp()) && compareObj(getParameters().eLbhX59K(), hicDZW.getParameters().eLbhX59K());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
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
        byte[] byteArray = getX().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = byteArray[(byteArray.length - 1) - i10];
        }
        try {
            return (this.gost3410Spec instanceof Bv3FS ? new VI3TfJlk(new AAnYcst(MY3jR.q1ORKN, new p334kr.XbU7b(new JmXmcSi(this.gost3410Spec.aXYSYCVY()), new JmXmcSi(this.gost3410Spec.zDWsfFRp()))), new BcXKTU(bArr)) : new VI3TfJlk(new AAnYcst(MY3jR.q1ORKN), new BcXKTU(bArr))).eLbhX59K(ASN1Encoding.DER);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // p547rs.HicDZW
    public GU39Hcg getParameters() {
        return this.gost3410Spec;
    }

    @Override // p547rs.HicDZW
    public BigInteger getX() {
        return this.f4124x;
    }

    public int hashCode() {
        return getX().hashCode() ^ this.gost3410Spec.hashCode();
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    public String toString() {
        try {
            return GOSTUtil.privateKeyToString("GOST3410", this.f4124x, ((BgOcqi) GOST3410Util.generatePrivateKeyParameter(this)).aXYSYCVY());
        } catch (InvalidKeyException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public BCGOST3410PrivateKey(BgOcqi bgOcqi, Bv3FS bv3FS) {
        this.f4124x = bgOcqi.eLbhX59K();
        this.gost3410Spec = bv3FS;
        if (bv3FS == null) {
            throw new IllegalArgumentException("spec is null");
        }
    }

    public BCGOST3410PrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        BigInteger bigInteger;
        p334kr.XbU7b xbU7bDUI84 = p334kr.XbU7b.dUI84(vI3TfJlk.qLLw0g().qLLw0g());
        XbU7b xbU7bC1pvtY = vI3TfJlk.c1pvtY();
        if (xbU7bC1pvtY instanceof p211gr.VI3TfJlk) {
            bigInteger = p211gr.VI3TfJlk.fk0tr(xbU7bC1pvtY).egsKh();
        } else {
            byte[] bArrEgsKh = Jg4Z0Io9.fk0tr(vI3TfJlk.c1pvtY()).egsKh();
            byte[] bArr = new byte[bArrEgsKh.length];
            for (int i10 = 0; i10 != bArrEgsKh.length; i10++) {
                bArr[i10] = bArrEgsKh[(bArrEgsKh.length - 1) - i10];
            }
            bigInteger = new BigInteger(1, bArr);
        }
        this.f4124x = bigInteger;
        this.gost3410Spec = Bv3FS.ivfTYNl(xbU7bDUI84);
    }

    public BCGOST3410PrivateKey(HicDZW hicDZW) {
        this.f4124x = hicDZW.getX();
        this.gost3410Spec = hicDZW.getParameters();
    }

    public BCGOST3410PrivateKey(VVpVRy vVpVRy) {
        this.f4124x = vVpVRy.zDWsfFRp();
        this.gost3410Spec = new Bv3FS(new SFMiYa(vVpVRy.aXYSYCVY(), vVpVRy.eLbhX59K(), vVpVRy.eszJ2B0a()));
    }
}
