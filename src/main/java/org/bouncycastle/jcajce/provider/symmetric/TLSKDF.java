package org.bouncycastle.jcajce.provider.symmetric;

import Er.IMpOqqn;
import Er.ItX6BnZf;
import Er.PGzD6265;
import Jr.W7Cnq5;
import Or.VX4rr;
import Tr.MY3jR;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.crypto.ZKBAd;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p428ns.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class TLSKDF {

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX = TLSKDF.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$TLS10");
            configurableProvider.addAlgorithm("SecretKeyFactory.TLS10KDF", sb2.toString());
            configurableProvider.addAlgorithm("SecretKeyFactory.TLS11KDF", str + "$TLS11");
            configurableProvider.addAlgorithm("SecretKeyFactory.TLS12WITHSHA256KDF", str + "$TLS12withSHA256");
            configurableProvider.addAlgorithm("SecretKeyFactory.TLS12WITHSHA384KDF", str + "$TLS12withSHA384");
            configurableProvider.addAlgorithm("SecretKeyFactory.TLS12WITHSHA512KDF", str + "$TLS12withSHA512");
        }
    }

    public static final class TLS10 extends TLSKeyMaterialFactory {
        public TLS10() {
            super("TLS10KDF");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static final class TLS11 extends TLSKeyMaterialFactory {
        public TLS11() {
            super("TLS11KDF");
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static class TLS12 extends TLSKeyMaterialFactory {
        private final ZKBAd prf;

        public TLS12(String str, ZKBAd zKBAd) {
            super(str);
            this.prf = zKBAd;
        }

        private byte[] PRF(VI3TfJlk vI3TfJlk, ZKBAd zKBAd) {
            throw null;
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory, javax.crypto.SecretKeyFactorySpi
        public SecretKey engineGenerateSecret(KeySpec keySpec) throws InvalidKeySpecException {
            throw new InvalidKeySpecException("Invalid KeySpec");
        }
    }

    public static final class TLS12withSHA256 extends TLS12 {
        public TLS12withSHA256() {
            super("TLS12withSHA256KDF", new W7Cnq5(IMpOqqn.mTWLV()));
        }
    }

    public static final class TLS12withSHA384 extends TLS12 {
        public TLS12withSHA384() {
            super("TLS12withSHA384KDF", new W7Cnq5(new PGzD6265()));
        }
    }

    public static final class TLS12withSHA512 extends TLS12 {
        public TLS12withSHA512() {
            super("TLS12withSHA512KDF", new W7Cnq5(new ItX6BnZf()));
        }
    }

    public static class TLSKeyMaterialFactory extends BaseSecretKeyFactory {
        public TLSKeyMaterialFactory(String str) {
            super(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] PRF_legacy(VI3TfJlk vI3TfJlk) {
        new W7Cnq5(MY3jR.eszJ2B0a());
        new W7Cnq5(MY3jR.eLbhX59K());
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void hmac_hash(ZKBAd zKBAd, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        zKBAd.init(new VX4rr(bArr));
        int macSize = zKBAd.getMacSize();
        int length = ((bArr3.length + macSize) - 1) / macSize;
        int macSize2 = zKBAd.getMacSize();
        byte[] bArr4 = new byte[macSize2];
        byte[] bArr5 = new byte[zKBAd.getMacSize()];
        byte[] bArr6 = bArr2;
        int i10 = 0;
        while (i10 < length) {
            zKBAd.update(bArr6, 0, bArr6.length);
            zKBAd.doFinal(bArr4, 0);
            zKBAd.update(bArr4, 0, macSize2);
            zKBAd.update(bArr2, 0, bArr2.length);
            zKBAd.doFinal(bArr5, 0);
            int i11 = macSize * i10;
            System.arraycopy(bArr5, 0, bArr3, i11, Math.min(macSize, bArr3.length - i11));
            i10++;
            bArr6 = bArr4;
        }
    }
}
