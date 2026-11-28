package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import Or.AliKj1I;
import Or.XR9Xco;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.AAnYcst;
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p547rs.RFQ3AA8;
import p576sr.LNd998w;
import p576sr.MY3jR;
import p576sr.XbU7b;
import p577ss.N1vNRFSd;
import p577ss.W7Cnq5;
import p638us.HicDZW;
import p696wr.O0DWnU;
import p725xr.GU39Hcg;
import p725xr.JQAVH;

/* JADX INFO: loaded from: classes5.dex */
public class BCDSTU4145PublicKey implements ECPublicKey, RFQ3AA8 {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient LNd998w dstuParams;
    private transient AliKj1I ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCDSTU4145PublicKey(String str, AliKj1I aliKj1I) {
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, XR9Xco xR9Xco) {
        return new ECParameterSpec(ellipticCurve, EC5Util.convertPoint(xR9Xco.aXYSYCVY()), xR9Xco.ivfTYNl(), xR9Xco.eLbhX59K().intValue());
    }

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        N1vNRFSd n1vNRFSd;
        GU39Hcg gU39HcgQLLw0g;
        ECParameterSpec eCParameterSpecConvertToSpec;
        AAnYcst aAnYcstDUI84 = o0DWnU.dUI84();
        this.algorithm = "DSTU4145";
        try {
            byte[] bArrEgsKh = ((Jg4Z0Io9) RkdvoZ.sMxPLer(aAnYcstDUI84.wtGiK9b())).egsKh();
            JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
            JmXmcSi jmXmcSi = XbU7b.aXYSYCVY;
            if (jmXmcSiZDWsfFRp.mTWLV(jmXmcSi)) {
                reverseBytes(bArrEgsKh);
            }
            p211gr.AliKj1I aliKj1IEgsKh = p211gr.AliKj1I.egsKh(o0DWnU.zDWsfFRp().qLLw0g());
            if (aliKj1IEgsKh.ceTXybVl(0) instanceof VI3TfJlk) {
                gU39HcgQLLw0g = GU39Hcg.qLLw0g(aliKj1IEgsKh);
                n1vNRFSd = new N1vNRFSd(gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.ivfTYNl(), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84(), gU39HcgQLLw0g.yxejkub());
            } else {
                LNd998w lNd998wQLLw0g = LNd998w.qLLw0g(aliKj1IEgsKh);
                this.dstuParams = lNd998wQLLw0g;
                if (lNd998wQLLw0g.yxejkub()) {
                    JmXmcSi jmXmcSiQ1ORKN = this.dstuParams.q1ORKN();
                    XR9Xco xR9XcoEszJ2B0a = p576sr.RFQ3AA8.eszJ2B0a(jmXmcSiQ1ORKN);
                    n1vNRFSd = new p577ss.RFQ3AA8(jmXmcSiQ1ORKN.d3penA(), xR9XcoEszJ2B0a.eszJ2B0a(), xR9XcoEszJ2B0a.aXYSYCVY(), xR9XcoEszJ2B0a.ivfTYNl(), xR9XcoEszJ2B0a.eLbhX59K(), xR9XcoEszJ2B0a.osx7Pl0E());
                } else {
                    p576sr.AAnYcst aAnYcstDUI85 = this.dstuParams.dUI84();
                    byte[] bArrIvfTYNl = aAnYcstDUI85.ivfTYNl();
                    if (o0DWnU.zDWsfFRp().zDWsfFRp().mTWLV(jmXmcSi)) {
                        reverseBytes(bArrIvfTYNl);
                    }
                    MY3jR mY3jRDUI84 = aAnYcstDUI85.dUI84();
                    p638us.N1vNRFSd.C2289N1vNRFSd c2289N1vNRFSd = new p638us.N1vNRFSd.C2289N1vNRFSd(mY3jRDUI84.q1ORKN(), mY3jRDUI84.ivfTYNl(), mY3jRDUI84.dUI84(), mY3jRDUI84.qLLw0g(), aAnYcstDUI85.zDWsfFRp(), new BigInteger(1, bArrIvfTYNl), (BigInteger) null, (BigInteger) null);
                    byte[] bArrQLLw0g = aAnYcstDUI85.qLLw0g();
                    if (o0DWnU.zDWsfFRp().zDWsfFRp().mTWLV(jmXmcSi)) {
                        reverseBytes(bArrQLLw0g);
                    }
                    n1vNRFSd = new N1vNRFSd(c2289N1vNRFSd, p576sr.N1vNRFSd.eszJ2B0a(c2289N1vNRFSd, bArrQLLw0g), aAnYcstDUI85.yxejkub());
                }
                gU39HcgQLLw0g = null;
            }
            p638us.N1vNRFSd n1vNRFSdEszJ2B0a = n1vNRFSd.eszJ2B0a();
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(n1vNRFSdEszJ2B0a, n1vNRFSd.ivfTYNl());
            if (this.dstuParams != null) {
                ECPoint eCPointConvertPoint = EC5Util.convertPoint(n1vNRFSd.aXYSYCVY());
                if (this.dstuParams.yxejkub()) {
                    this.ecSpec = new p577ss.LNd998w(this.dstuParams.q1ORKN().d3penA(), ellipticCurveConvertCurve, eCPointConvertPoint, n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K());
                } else {
                    eCParameterSpecConvertToSpec = new ECParameterSpec(ellipticCurveConvertCurve, eCPointConvertPoint, n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K().intValue());
                }
                this.ecPublicKey = new AliKj1I(p576sr.N1vNRFSd.eszJ2B0a(n1vNRFSdEszJ2B0a, bArrEgsKh), EC5Util.getDomainParameters(null, this.ecSpec));
            }
            eCParameterSpecConvertToSpec = EC5Util.convertToSpec(gU39HcgQLLw0g);
            this.ecSpec = eCParameterSpecConvertToSpec;
            this.ecPublicKey = new AliKj1I(p576sr.N1vNRFSd.eszJ2B0a(n1vNRFSdEszJ2B0a, bArrEgsKh), EC5Util.getDomainParameters(null, this.ecSpec));
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(O0DWnU.ivfTYNl(RkdvoZ.sMxPLer((byte[]) objectInputStream.readObject())));
    }

    private void reverseBytes(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length / 2; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[(bArr.length - 1) - i10];
            bArr[(bArr.length - 1) - i10] = b10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AliKj1I engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        return this.ecPublicKey.eLbhX59K().ivfTYNl(bCDSTU4145PublicKey.ecPublicKey.eLbhX59K()) && engineGetSpec().equals(bCDSTU4145PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        p211gr.XbU7b xbU7b = this.dstuParams;
        if (xbU7b == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof p577ss.LNd998w) {
                xbU7b = new LNd998w(new JmXmcSi(((p577ss.LNd998w) this.ecSpec).eLbhX59K()));
            } else {
                p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                xbU7b = new p725xr.XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, this.ecSpec.getGenerator()), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        try {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new O0DWnU(new p696wr.AAnYcst(XbU7b.eLbhX59K, xbU7b), new BcXKTU(p576sr.N1vNRFSd.aXYSYCVY(this.ecPublicKey.eLbhX59K()))));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p547rs.RFQ3AA8, p547rs.MY3jR
    public N1vNRFSd getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    @Override // p547rs.RFQ3AA8
    public HicDZW getQ() {
        HicDZW hicDZWELbhX59K = this.ecPublicKey.eLbhX59K();
        return this.ecSpec == null ? hicDZWELbhX59K.qLLw0g() : hicDZWELbhX59K;
    }

    public byte[] getSbox() {
        LNd998w lNd998w = this.dstuParams;
        return lNd998w != null ? lNd998w.zDWsfFRp() : LNd998w.ivfTYNl();
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return EC5Util.convertPoint(this.ecPublicKey.eLbhX59K());
    }

    public int hashCode() {
        return this.ecPublicKey.eLbhX59K().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return ECUtil.publicKeyToString(this.algorithm, this.ecPublicKey.eLbhX59K(), engineGetSpec());
    }

    public BCDSTU4145PublicKey(String str, AliKj1I aliKj1I, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCDSTU4145PublicKey(String str, AliKj1I aliKj1I, N1vNRFSd n1vNRFSd) {
        this.algorithm = "DSTU4145";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecSpec = n1vNRFSd == null ? createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY) : EC5Util.convertSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), n1vNRFSd);
        this.ecPublicKey = aliKj1I;
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "DSTU4145";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(null, this.ecSpec));
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        this.algorithm = "DSTU4145";
        this.ecPublicKey = bCDSTU4145PublicKey.ecPublicKey;
        this.ecSpec = bCDSTU4145PublicKey.ecSpec;
        this.withCompression = bCDSTU4145PublicKey.withCompression;
        this.dstuParams = bCDSTU4145PublicKey.dstuParams;
    }

    public BCDSTU4145PublicKey(W7Cnq5 w7Cnq5, ProviderConfiguration providerConfiguration) {
        this.algorithm = "DSTU4145";
        if (w7Cnq5.eszJ2B0a() == null) {
            this.ecPublicKey = new AliKj1I(providerConfiguration.getEcImplicitlyCa().eszJ2B0a().oZ7qYn(w7Cnq5.aXYSYCVY().osx7Pl0E().oyaOvpOs(), w7Cnq5.aXYSYCVY().dUI84().oyaOvpOs()), EC5Util.getDomainParameters(providerConfiguration, null));
            this.ecSpec = null;
        } else {
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(w7Cnq5.eszJ2B0a().eszJ2B0a(), w7Cnq5.eszJ2B0a().ivfTYNl());
            this.ecPublicKey = new AliKj1I(w7Cnq5.aXYSYCVY(), ECUtil.getDomainParameters(providerConfiguration, w7Cnq5.eszJ2B0a()));
            this.ecSpec = EC5Util.convertSpec(ellipticCurveConvertCurve, w7Cnq5.eszJ2B0a());
        }
    }

    public BCDSTU4145PublicKey(O0DWnU o0DWnU) {
        this.algorithm = "DSTU4145";
        populateFromPubKeyInfo(o0DWnU);
    }
}
