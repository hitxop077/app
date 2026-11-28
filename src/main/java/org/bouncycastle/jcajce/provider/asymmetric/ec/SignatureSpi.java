package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Er.Jg4Z0Io9;
import Er.O5Z56VT6;
import Er.ZKBAd;
import Or.TPlO3;
import Sr.AAnYcst;
import Sr.AXWzg4r;
import Sr.Bv3FS;
import Sr.GU39Hcg;
import Sr.VI3TfJlk;
import Sr.XbU7b;
import Tr.MY3jR;
import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.jcajce.provider.asymmetric.util.DSABase;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureSpi extends DSABase {

    public static class ecCVCDSA extends SignatureSpi {
        public ecCVCDSA() {
            super(MY3jR.eLbhX59K(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA224 extends SignatureSpi {
        public ecCVCDSA224() {
            super(MY3jR.ivfTYNl(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA256 extends SignatureSpi {
        public ecCVCDSA256() {
            super(MY3jR.dUI84(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA384 extends SignatureSpi {
        public ecCVCDSA384() {
            super(MY3jR.rjljd6i(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA3_224 extends SignatureSpi {
        public ecCVCDSA3_224() {
            super(MY3jR.qLLw0g(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA3_256 extends SignatureSpi {
        public ecCVCDSA3_256() {
            super(MY3jR.uTIfLNK0(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA3_384 extends SignatureSpi {
        public ecCVCDSA3_384() {
            super(MY3jR.yxejkub(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA3_512 extends SignatureSpi {
        public ecCVCDSA3_512() {
            super(MY3jR.rJCQt16(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecCVCDSA512 extends SignatureSpi {
        public ecCVCDSA512() {
            super(MY3jR.rtsRj(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public static class ecDSA extends SignatureSpi {
        public ecDSA() {
            super(MY3jR.eLbhX59K(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSA224 extends SignatureSpi {
        public ecDSA224() {
            super(MY3jR.ivfTYNl(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSA256 extends SignatureSpi {
        public ecDSA256() {
            super(MY3jR.dUI84(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSA384 extends SignatureSpi {
        public ecDSA384() {
            super(MY3jR.rjljd6i(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSA512 extends SignatureSpi {
        public ecDSA512() {
            super(MY3jR.rtsRj(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSARipeMD160 extends SignatureSpi {
        public ecDSARipeMD160() {
            super(new Jg4Z0Io9(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSASha3_224 extends SignatureSpi {
        public ecDSASha3_224() {
            super(MY3jR.qLLw0g(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSASha3_256 extends SignatureSpi {
        public ecDSASha3_256() {
            super(MY3jR.uTIfLNK0(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSASha3_384 extends SignatureSpi {
        public ecDSASha3_384() {
            super(MY3jR.yxejkub(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSASha3_512 extends SignatureSpi {
        public ecDSASha3_512() {
            super(MY3jR.rJCQt16(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSAShake128 extends SignatureSpi {
        public ecDSAShake128() {
            super(new ZKBAd(128), new XbU7b(new Bv3FS(new ZKBAd(128))), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSAShake256 extends SignatureSpi {
        public ecDSAShake256() {
            super(new ZKBAd(256), new XbU7b(new Bv3FS(new ZKBAd(256))), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDSAnone extends SignatureSpi {
        public ecDSAnone() {
            super(new O5Z56VT6(), new XbU7b(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSA extends SignatureSpi {
        public ecDetDSA() {
            super(MY3jR.eLbhX59K(), new XbU7b(new Bv3FS(MY3jR.eLbhX59K())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSA224 extends SignatureSpi {
        public ecDetDSA224() {
            super(MY3jR.ivfTYNl(), new XbU7b(new Bv3FS(MY3jR.ivfTYNl())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSA256 extends SignatureSpi {
        public ecDetDSA256() {
            super(MY3jR.dUI84(), new XbU7b(new Bv3FS(MY3jR.dUI84())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSA384 extends SignatureSpi {
        public ecDetDSA384() {
            super(MY3jR.rjljd6i(), new XbU7b(new Bv3FS(MY3jR.rjljd6i())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSA512 extends SignatureSpi {
        public ecDetDSA512() {
            super(MY3jR.rtsRj(), new XbU7b(new Bv3FS(MY3jR.rtsRj())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSASha3_224 extends SignatureSpi {
        public ecDetDSASha3_224() {
            super(MY3jR.qLLw0g(), new XbU7b(new Bv3FS(MY3jR.qLLw0g())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSASha3_256 extends SignatureSpi {
        public ecDetDSASha3_256() {
            super(MY3jR.uTIfLNK0(), new XbU7b(new Bv3FS(MY3jR.uTIfLNK0())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSASha3_384 extends SignatureSpi {
        public ecDetDSASha3_384() {
            super(MY3jR.yxejkub(), new XbU7b(new Bv3FS(MY3jR.yxejkub())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecDetDSASha3_512 extends SignatureSpi {
        public ecDetDSASha3_512() {
            super(MY3jR.rJCQt16(), new XbU7b(new Bv3FS(MY3jR.rJCQt16())), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecNR extends SignatureSpi {
        public ecNR() {
            super(MY3jR.eLbhX59K(), new GU39Hcg(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecNR224 extends SignatureSpi {
        public ecNR224() {
            super(MY3jR.ivfTYNl(), new GU39Hcg(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecNR256 extends SignatureSpi {
        public ecNR256() {
            super(MY3jR.dUI84(), new GU39Hcg(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecNR384 extends SignatureSpi {
        public ecNR384() {
            super(MY3jR.rjljd6i(), new GU39Hcg(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecNR512 extends SignatureSpi {
        public ecNR512() {
            super(MY3jR.rtsRj(), new GU39Hcg(), AXWzg4r.eszJ2B0a);
        }
    }

    public static class ecPlainDSARP160 extends SignatureSpi {
        public ecPlainDSARP160() {
            super(new Jg4Z0Io9(), new XbU7b(), VI3TfJlk.eszJ2B0a);
        }
    }

    public SignatureSpi(LksRT6 lksRT6, org.bouncycastle.crypto.O5Z56VT6 o5z56vt6, AAnYcst aAnYcst) {
        super(lksRT6, o5z56vt6, aAnYcst);
    }

    @Override // java.security.SignatureSpi
    public AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // java.security.SignatureSpi
    public void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
        Or.AAnYcst aAnYcstGeneratePrivateKeyParameter = ECUtils.generatePrivateKeyParameter(privateKey);
        this.digest.reset();
        SecureRandom secureRandom = ((java.security.SignatureSpi) this).appRandom;
        if (secureRandom != null) {
            this.signer.init(true, new TPlO3(aAnYcstGeneratePrivateKeyParameter, secureRandom));
        } else {
            this.signer.init(true, aAnYcstGeneratePrivateKeyParameter);
        }
    }

    @Override // java.security.SignatureSpi
    public void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
        Or.AAnYcst aAnYcstGeneratePublicKeyParameter = ECUtils.generatePublicKeyParameter(publicKey);
        this.digest.reset();
        this.signer.init(false, aAnYcstGeneratePublicKeyParameter);
    }
}
