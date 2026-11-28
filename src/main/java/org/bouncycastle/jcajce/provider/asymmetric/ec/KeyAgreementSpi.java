package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Br.LNd998w;
import Br.N1vNRFSd;
import Br.XbU7b;
import Er.Jg4Z0Io9;
import Or.PGzD6265;
import Or.XR9Xco;
import Tr.MY3jR;
import com.aa.util.EncryptionUtil;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.generators.U080F;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p428ns.HicDZW;
import p428ns.RFQ3AA8;
import p547rs.AAnYcst;
import p725xr.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {
    private static final VVpVRy converter = new VVpVRy();
    private Object agreement;
    private RFQ3AA8 dheParameters;
    private String kaAlgorithm;
    private HicDZW mqvParameters;
    private XR9Xco parameters;
    private byte[] result;

    public static class CDHwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA1KDFAndSharedInfo() {
            super("ECCDHwithSHA1KDF", new LNd998w(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class CDHwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA224KDFAndSharedInfo() {
            super("ECCDHwithSHA224KDF", new LNd998w(), new U080F(MY3jR.ivfTYNl()));
        }
    }

    public static class CDHwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA256KDFAndSharedInfo() {
            super("ECCDHwithSHA256KDF", new LNd998w(), new U080F(MY3jR.dUI84()));
        }
    }

    public static class CDHwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA384KDFAndSharedInfo() {
            super("ECCDHwithSHA384KDF", new LNd998w(), new U080F(MY3jR.rjljd6i()));
        }
    }

    public static class CDHwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public CDHwithSHA512KDFAndSharedInfo() {
            super("ECCDHwithSHA512KDF", new LNd998w(), new U080F(MY3jR.rtsRj()));
        }
    }

    public static class DH extends KeyAgreementSpi {
        public DH() {
            super(EncryptionUtil.ECDH, new Br.RFQ3AA8(), (org.bouncycastle.crypto.XR9Xco) null);
        }
    }

    public static class DHC extends KeyAgreementSpi {
        public DHC() {
            super("ECDHC", new LNd998w(), (org.bouncycastle.crypto.XR9Xco) null);
        }
    }

    public static class DHUC extends KeyAgreementSpi {
        public DHUC() {
            super("ECCDHU", new N1vNRFSd(), (org.bouncycastle.crypto.XR9Xco) null);
        }
    }

    public static class DHUwithSHA1CKDF extends KeyAgreementSpi {
        public DHUwithSHA1CKDF() {
            super("ECCDHUwithSHA1CKDF", new N1vNRFSd(), new Cr.MY3jR(MY3jR.eLbhX59K()));
        }
    }

    public static class DHUwithSHA1KDF extends KeyAgreementSpi {
        public DHUwithSHA1KDF() {
            super("ECCDHUwithSHA1KDF", new N1vNRFSd(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class DHUwithSHA224CKDF extends KeyAgreementSpi {
        public DHUwithSHA224CKDF() {
            super("ECCDHUwithSHA224CKDF", new N1vNRFSd(), new Cr.MY3jR(MY3jR.ivfTYNl()));
        }
    }

    public static class DHUwithSHA224KDF extends KeyAgreementSpi {
        public DHUwithSHA224KDF() {
            super("ECCDHUwithSHA224KDF", new N1vNRFSd(), new U080F(MY3jR.ivfTYNl()));
        }
    }

    public static class DHUwithSHA256CKDF extends KeyAgreementSpi {
        public DHUwithSHA256CKDF() {
            super("ECCDHUwithSHA256CKDF", new N1vNRFSd(), new Cr.MY3jR(MY3jR.dUI84()));
        }
    }

    public static class DHUwithSHA256KDF extends KeyAgreementSpi {
        public DHUwithSHA256KDF() {
            super("ECCDHUwithSHA256KDF", new N1vNRFSd(), new U080F(MY3jR.dUI84()));
        }
    }

    public static class DHUwithSHA384CKDF extends KeyAgreementSpi {
        public DHUwithSHA384CKDF() {
            super("ECCDHUwithSHA384CKDF", new N1vNRFSd(), new Cr.MY3jR(MY3jR.rjljd6i()));
        }
    }

    public static class DHUwithSHA384KDF extends KeyAgreementSpi {
        public DHUwithSHA384KDF() {
            super("ECCDHUwithSHA384KDF", new N1vNRFSd(), new U080F(MY3jR.rjljd6i()));
        }
    }

    public static class DHUwithSHA512CKDF extends KeyAgreementSpi {
        public DHUwithSHA512CKDF() {
            super("ECCDHUwithSHA512CKDF", new N1vNRFSd(), new Cr.MY3jR(MY3jR.rtsRj()));
        }
    }

    public static class DHUwithSHA512KDF extends KeyAgreementSpi {
        public DHUwithSHA512KDF() {
            super("ECCDHUwithSHA512KDF", new N1vNRFSd(), new U080F(MY3jR.rtsRj()));
        }
    }

    public static class DHwithSHA1CKDF extends KeyAgreementSpi {
        public DHwithSHA1CKDF() {
            super("ECDHwithSHA1CKDF", new LNd998w(), new Cr.MY3jR(MY3jR.eLbhX59K()));
        }
    }

    public static class DHwithSHA1KDF extends KeyAgreementSpi {
        public DHwithSHA1KDF() {
            super("ECDHwithSHA1KDF", new Br.RFQ3AA8(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class DHwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA1KDFAndSharedInfo() {
            super("ECDHwithSHA1KDF", new Br.RFQ3AA8(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class DHwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA224KDFAndSharedInfo() {
            super("ECDHwithSHA224KDF", new Br.RFQ3AA8(), new U080F(MY3jR.ivfTYNl()));
        }
    }

    public static class DHwithSHA256CKDF extends KeyAgreementSpi {
        public DHwithSHA256CKDF() {
            super("ECDHwithSHA256CKDF", new LNd998w(), new Cr.MY3jR(MY3jR.dUI84()));
        }
    }

    public static class DHwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA256KDFAndSharedInfo() {
            super("ECDHwithSHA256KDF", new Br.RFQ3AA8(), new U080F(MY3jR.dUI84()));
        }
    }

    public static class DHwithSHA384CKDF extends KeyAgreementSpi {
        public DHwithSHA384CKDF() {
            super("ECDHwithSHA384CKDF", new LNd998w(), new Cr.MY3jR(MY3jR.rjljd6i()));
        }
    }

    public static class DHwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA384KDFAndSharedInfo() {
            super("ECDHwithSHA384KDF", new Br.RFQ3AA8(), new U080F(MY3jR.rjljd6i()));
        }
    }

    public static class DHwithSHA512CKDF extends KeyAgreementSpi {
        public DHwithSHA512CKDF() {
            super("ECDHwithSHA512CKDF", new LNd998w(), new Cr.MY3jR(MY3jR.rtsRj()));
        }
    }

    public static class DHwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public DHwithSHA512KDFAndSharedInfo() {
            super("ECDHwithSHA512KDF", new Br.RFQ3AA8(), new U080F(MY3jR.rtsRj()));
        }
    }

    public static class ECKAEGwithRIPEMD160KDF extends KeyAgreementSpi {
        public ECKAEGwithRIPEMD160KDF() {
            super("ECKAEGwithRIPEMD160KDF", new Br.RFQ3AA8(), new U080F(new Jg4Z0Io9()));
        }
    }

    public static class ECKAEGwithSHA1KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA1KDF() {
            super("ECKAEGwithSHA1KDF", new Br.RFQ3AA8(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class ECKAEGwithSHA224KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA224KDF() {
            super("ECKAEGwithSHA224KDF", new Br.RFQ3AA8(), new U080F(MY3jR.ivfTYNl()));
        }
    }

    public static class ECKAEGwithSHA256KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA256KDF() {
            super("ECKAEGwithSHA256KDF", new Br.RFQ3AA8(), new U080F(MY3jR.dUI84()));
        }
    }

    public static class ECKAEGwithSHA384KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA384KDF() {
            super("ECKAEGwithSHA384KDF", new Br.RFQ3AA8(), new U080F(MY3jR.rjljd6i()));
        }
    }

    public static class ECKAEGwithSHA512KDF extends KeyAgreementSpi {
        public ECKAEGwithSHA512KDF() {
            super("ECKAEGwithSHA512KDF", new Br.RFQ3AA8(), new U080F(MY3jR.rtsRj()));
        }
    }

    public static class MQV extends KeyAgreementSpi {
        public MQV() {
            super("ECMQV", new XbU7b(), (org.bouncycastle.crypto.XR9Xco) null);
        }
    }

    public static class MQVwithSHA1CKDF extends KeyAgreementSpi {
        public MQVwithSHA1CKDF() {
            super("ECMQVwithSHA1CKDF", new XbU7b(), new Cr.MY3jR(MY3jR.eLbhX59K()));
        }
    }

    public static class MQVwithSHA1KDF extends KeyAgreementSpi {
        public MQVwithSHA1KDF() {
            super("ECMQVwithSHA1KDF", new XbU7b(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class MQVwithSHA1KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA1KDFAndSharedInfo() {
            super("ECMQVwithSHA1KDF", new XbU7b(), new U080F(MY3jR.eLbhX59K()));
        }
    }

    public static class MQVwithSHA224CKDF extends KeyAgreementSpi {
        public MQVwithSHA224CKDF() {
            super("ECMQVwithSHA224CKDF", new XbU7b(), new Cr.MY3jR(MY3jR.ivfTYNl()));
        }
    }

    public static class MQVwithSHA224KDF extends KeyAgreementSpi {
        public MQVwithSHA224KDF() {
            super("ECMQVwithSHA224KDF", new XbU7b(), new U080F(MY3jR.ivfTYNl()));
        }
    }

    public static class MQVwithSHA224KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA224KDFAndSharedInfo() {
            super("ECMQVwithSHA224KDF", new XbU7b(), new U080F(MY3jR.ivfTYNl()));
        }
    }

    public static class MQVwithSHA256CKDF extends KeyAgreementSpi {
        public MQVwithSHA256CKDF() {
            super("ECMQVwithSHA256CKDF", new XbU7b(), new Cr.MY3jR(MY3jR.dUI84()));
        }
    }

    public static class MQVwithSHA256KDF extends KeyAgreementSpi {
        public MQVwithSHA256KDF() {
            super("ECMQVwithSHA256KDF", new XbU7b(), new U080F(MY3jR.dUI84()));
        }
    }

    public static class MQVwithSHA256KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA256KDFAndSharedInfo() {
            super("ECMQVwithSHA256KDF", new XbU7b(), new U080F(MY3jR.dUI84()));
        }
    }

    public static class MQVwithSHA384CKDF extends KeyAgreementSpi {
        public MQVwithSHA384CKDF() {
            super("ECMQVwithSHA384CKDF", new XbU7b(), new Cr.MY3jR(MY3jR.rjljd6i()));
        }
    }

    public static class MQVwithSHA384KDF extends KeyAgreementSpi {
        public MQVwithSHA384KDF() {
            super("ECMQVwithSHA384KDF", new XbU7b(), new U080F(MY3jR.rjljd6i()));
        }
    }

    public static class MQVwithSHA384KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA384KDFAndSharedInfo() {
            super("ECMQVwithSHA384KDF", new XbU7b(), new U080F(MY3jR.rjljd6i()));
        }
    }

    public static class MQVwithSHA512CKDF extends KeyAgreementSpi {
        public MQVwithSHA512CKDF() {
            super("ECMQVwithSHA512CKDF", new XbU7b(), new Cr.MY3jR(MY3jR.rtsRj()));
        }
    }

    public static class MQVwithSHA512KDF extends KeyAgreementSpi {
        public MQVwithSHA512KDF() {
            super("ECMQVwithSHA512KDF", new XbU7b(), new U080F(MY3jR.rtsRj()));
        }
    }

    public static class MQVwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
        public MQVwithSHA512KDFAndSharedInfo() {
            super("ECMQVwithSHA512KDF", new XbU7b(), new U080F(MY3jR.rtsRj()));
        }
    }

    public KeyAgreementSpi(String str, N1vNRFSd n1vNRFSd, org.bouncycastle.crypto.XR9Xco xR9Xco) {
        super(str, xR9Xco);
        this.kaAlgorithm = str;
        this.agreement = n1vNRFSd;
    }

    private static String getSimpleName(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    public byte[] bigIntToBytes(BigInteger bigInteger) {
        VVpVRy vVpVRy = converter;
        return vVpVRy.eLbhX59K(bigInteger, vVpVRy.eszJ2B0a(this.parameters.eszJ2B0a()));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] doCalcSecret() {
        return wt.MY3jR.oZ7qYn(this.result);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public void doInitFromKey(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
        }
        if (this.agreement instanceof XbU7b) {
            throw new InvalidAlgorithmParameterException(this.kaAlgorithm + " key agreement requires " + getSimpleName(HicDZW.class) + " for initialisation");
        }
        if (key instanceof PrivateKey) {
            PGzD6265 pGzD6265 = (PGzD6265) ECUtils.generatePrivateKeyParameter((PrivateKey) key);
            this.parameters = pGzD6265.aXYSYCVY();
            this.ukmParameters = null;
            ((org.bouncycastle.crypto.LNd998w) this.agreement).init(pGzD6265);
            return;
        }
        throw new InvalidKeyException(this.kaAlgorithm + " key agreement requires " + getSimpleName(AAnYcst.class) + " for initialisation");
    }

    @Override // javax.crypto.KeyAgreementSpi
    public Key engineDoPhase(Key key, boolean z10) throws IllegalStateException, InvalidKeyException {
        if (this.parameters == null) {
            throw new IllegalStateException(this.kaAlgorithm + " not initialised.");
        }
        if (!z10) {
            throw new IllegalStateException(this.kaAlgorithm + " can only be between two parties.");
        }
        Object obj = this.agreement;
        if (obj instanceof XbU7b) {
            throw null;
        }
        if (obj instanceof N1vNRFSd) {
            throw null;
        }
        if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException(this.kaAlgorithm + " key agreement requires " + getSimpleName(p547rs.RFQ3AA8.class) + " for doPhase");
        }
        Or.AAnYcst aAnYcstGeneratePublicKeyParameter = ECUtils.generatePublicKeyParameter((PublicKey) key);
        try {
            Object obj2 = this.agreement;
            if (obj2 instanceof org.bouncycastle.crypto.LNd998w) {
                this.result = bigIntToBytes(((org.bouncycastle.crypto.LNd998w) obj2).eszJ2B0a(aAnYcstGeneratePublicKeyParameter));
            } else {
                this.result = ((N1vNRFSd) obj2).eszJ2B0a(aAnYcstGeneratePublicKeyParameter);
            }
            return null;
        } catch (Exception e10) {
            throw new InvalidKeyException("calculation failed: " + e10.getMessage()) { // from class: org.bouncycastle.jcajce.provider.asymmetric.ec.KeyAgreementSpi.1
                @Override // java.lang.Throwable
                public Throwable getCause() {
                    return e10;
                }
            };
        }
    }

    public KeyAgreementSpi(String str, org.bouncycastle.crypto.LNd998w lNd998w, org.bouncycastle.crypto.XR9Xco xR9Xco) {
        super(str, xR9Xco);
        this.kaAlgorithm = str;
        this.agreement = lNd998w;
    }
}
