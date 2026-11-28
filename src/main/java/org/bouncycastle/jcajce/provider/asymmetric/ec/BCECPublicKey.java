package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Or.AliKj1I;
import Or.XR9Xco;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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
import p211gr.BcXKTU;
import p211gr.Jg4Z0Io9;
import p211gr.RkdvoZ;
import p547rs.RFQ3AA8;
import p577ss.W7Cnq5;
import p638us.HicDZW;
import p638us.N1vNRFSd;
import p696wr.AAnYcst;
import p696wr.O0DWnU;
import p725xr.JQAVH;
import p725xr.SFMiYa;
import p725xr.VVpVRy;
import p725xr.XbU7b;
import wt.MY3jR;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class BCECPublicKey implements ECPublicKey, RFQ3AA8 {
    static final long serialVersionUID = 2422789860422731812L;
    private String algorithm;
    private transient ProviderConfiguration configuration;
    private transient AliKj1I ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient byte[] encoding;
    private transient boolean oldPcSet;
    private boolean withCompression;

    public BCECPublicKey(String str, AliKj1I aliKj1I, ECParameterSpec eCParameterSpec, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY);
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.configuration = providerConfiguration;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, XR9Xco xR9Xco) {
        return new ECParameterSpec(ellipticCurve, EC5Util.convertPoint(xR9Xco.aXYSYCVY()), xR9Xco.ivfTYNl(), xR9Xco.eLbhX59K().intValue());
    }

    private void populateFromPubKeyInfo(O0DWnU o0DWnU) {
        byte b10;
        XbU7b xbU7bZDWsfFRp = XbU7b.zDWsfFRp(o0DWnU.zDWsfFRp().qLLw0g());
        N1vNRFSd curve = EC5Util.getCurve(this.configuration, xbU7bZDWsfFRp);
        this.ecSpec = EC5Util.convertToSpec(xbU7bZDWsfFRp, curve);
        byte[] bArrWtGiK9b = o0DWnU.dUI84().wtGiK9b();
        Jg4Z0Io9 bcXKTU = new BcXKTU(bArrWtGiK9b);
        if (bArrWtGiK9b[0] == 4 && bArrWtGiK9b[1] == bArrWtGiK9b.length - 2 && (((b10 = bArrWtGiK9b[2]) == 2 || b10 == 3) && new VVpVRy().eszJ2B0a(curve) >= bArrWtGiK9b.length - 3)) {
            try {
                bcXKTU = (Jg4Z0Io9) RkdvoZ.sMxPLer(bArrWtGiK9b);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        this.ecPublicKey = new AliKj1I(new JQAVH(curve, bcXKTU).zDWsfFRp(), ECUtil.getDomainParameters(this.configuration, xbU7bZDWsfFRp));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        byte[] bArr = (byte[]) objectInputStream.readObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPubKeyInfo(O0DWnU.ivfTYNl(RkdvoZ.sMxPLer(bArr)));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public AliKj1I engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    public p577ss.N1vNRFSd engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : this.configuration.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        if (obj instanceof BCECPublicKey) {
            BCECPublicKey bCECPublicKey = (BCECPublicKey) obj;
            return this.ecPublicKey.eLbhX59K().ivfTYNl(bCECPublicKey.ecPublicKey.eLbhX59K()) && engineGetSpec().equals(bCECPublicKey.engineGetSpec());
        }
        if (obj instanceof ECPublicKey) {
            return MY3jR.eLbhX59K(getEncoded(), ((ECPublicKey) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        boolean zZDWsfFRp = U080F.zDWsfFRp("org.bouncycastle.ec.enable_pc");
        if (this.encoding == null || this.oldPcSet != zZDWsfFRp) {
            boolean z10 = this.withCompression || zZDWsfFRp;
            this.encoding = KeyUtil.getEncodedSubjectPublicKeyInfo(new AAnYcst(SFMiYa.eeLOeo0r, ECUtils.getDomainParametersFromName(this.ecSpec, z10)), this.ecPublicKey.eLbhX59K().q1ORKN(z10));
            this.oldPcSet = zZDWsfFRp;
        }
        return MY3jR.oZ7qYn(this.encoding);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // p547rs.RFQ3AA8, p547rs.MY3jR
    public p577ss.N1vNRFSd getParameters() {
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

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return EC5Util.convertPoint(this.ecPublicKey.eLbhX59K());
    }

    public int hashCode() {
        return this.ecPublicKey.eLbhX59K().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
        this.encoding = null;
    }

    public String toString() {
        return ECUtil.publicKeyToString("EC", this.ecPublicKey.eLbhX59K(), engineGetSpec());
    }

    public BCECPublicKey(String str, AliKj1I aliKj1I, ProviderConfiguration providerConfiguration) {
        this.algorithm = str;
        this.ecPublicKey = aliKj1I;
        this.ecSpec = null;
        this.configuration = providerConfiguration;
    }

    public BCECPublicKey(String str, AliKj1I aliKj1I, p577ss.N1vNRFSd n1vNRFSd, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        this.algorithm = str;
        this.ecSpec = n1vNRFSd == null ? createSpec(EC5Util.convertCurve(xR9XcoAXYSYCVY.eszJ2B0a(), xR9XcoAXYSYCVY.osx7Pl0E()), xR9XcoAXYSYCVY) : EC5Util.convertSpec(EC5Util.convertCurve(n1vNRFSd.eszJ2B0a(), n1vNRFSd.ivfTYNl()), n1vNRFSd);
        this.ecPublicKey = aliKj1I;
        this.configuration = providerConfiguration;
    }

    public BCECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec, ProviderConfiguration providerConfiguration) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(providerConfiguration, eCPublicKeySpec.getParams()));
        this.configuration = providerConfiguration;
    }

    public BCECPublicKey(String str, BCECPublicKey bCECPublicKey) {
        this.algorithm = str;
        this.ecPublicKey = bCECPublicKey.ecPublicKey;
        this.ecSpec = bCECPublicKey.ecSpec;
        this.withCompression = bCECPublicKey.withCompression;
        this.configuration = bCECPublicKey.configuration;
    }

    public BCECPublicKey(String str, W7Cnq5 w7Cnq5, ProviderConfiguration providerConfiguration) {
        this.algorithm = str;
        if (w7Cnq5.eszJ2B0a() != null) {
            EllipticCurve ellipticCurveConvertCurve = EC5Util.convertCurve(w7Cnq5.eszJ2B0a().eszJ2B0a(), w7Cnq5.eszJ2B0a().ivfTYNl());
            this.ecPublicKey = new AliKj1I(w7Cnq5.aXYSYCVY(), ECUtil.getDomainParameters(providerConfiguration, w7Cnq5.eszJ2B0a()));
            this.ecSpec = EC5Util.convertSpec(ellipticCurveConvertCurve, w7Cnq5.eszJ2B0a());
        } else {
            this.ecPublicKey = new AliKj1I(providerConfiguration.getEcImplicitlyCa().eszJ2B0a().oZ7qYn(w7Cnq5.aXYSYCVY().osx7Pl0E().oyaOvpOs(), w7Cnq5.aXYSYCVY().dUI84().oyaOvpOs()), EC5Util.getDomainParameters(providerConfiguration, null));
            this.ecSpec = null;
        }
        this.configuration = providerConfiguration;
    }

    public BCECPublicKey(String str, O0DWnU o0DWnU, ProviderConfiguration providerConfiguration) {
        this.algorithm = str;
        this.configuration = providerConfiguration;
        populateFromPubKeyInfo(o0DWnU);
    }

    public BCECPublicKey(ECPublicKey eCPublicKey, ProviderConfiguration providerConfiguration) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new AliKj1I(EC5Util.convertPoint(params, eCPublicKey.getW()), EC5Util.getDomainParameters(providerConfiguration, eCPublicKey.getParams()));
        this.configuration = providerConfiguration;
    }
}
