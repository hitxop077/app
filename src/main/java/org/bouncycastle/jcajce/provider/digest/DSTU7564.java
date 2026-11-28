package org.bouncycastle.jcajce.provider.digest;

import Er.N1vNRFSd;
import Jr.LNd998w;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import p576sr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU7564 {

    public static class Digest256 extends DigestDSTU7564 {
        public Digest256() {
            super(256);
        }
    }

    public static class Digest384 extends DigestDSTU7564 {
        public Digest384() {
            super(384);
        }
    }

    public static class Digest512 extends DigestDSTU7564 {
        public Digest512() {
            super(ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class DigestDSTU7564 extends BCMessageDigest implements Cloneable {
        public DigestDSTU7564(int i10) {
            super(new N1vNRFSd(i10));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() throws CloneNotSupportedException {
            BCMessageDigest bCMessageDigest = (BCMessageDigest) super.clone();
            bCMessageDigest.digest = new N1vNRFSd((N1vNRFSd) this.digest);
            return bCMessageDigest;
        }
    }

    public static class HashMac256 extends BaseMac {
        public HashMac256() {
            super(new LNd998w(256));
        }
    }

    public static class HashMac384 extends BaseMac {
        public HashMac384() {
            super(new LNd998w(384));
        }
    }

    public static class HashMac512 extends BaseMac {
        public HashMac512() {
            super(new LNd998w(ConstantsKt.MINIMUM_BLOCK_SIZE));
        }
    }

    public static class KeyGenerator256 extends BaseKeyGenerator {
        public KeyGenerator256() {
            super("HMACDSTU7564-256", 256, new HicDZW());
        }
    }

    public static class KeyGenerator384 extends BaseKeyGenerator {
        public KeyGenerator384() {
            super("HMACDSTU7564-384", 384, new HicDZW());
        }
    }

    public static class KeyGenerator512 extends BaseKeyGenerator {
        public KeyGenerator512() {
            super("HMACDSTU7564-512", ConstantsKt.MINIMUM_BLOCK_SIZE, new HicDZW());
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX = DSTU7564.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$Digest256");
            configurableProvider.addAlgorithm("MessageDigest.DSTU7564-256", sb2.toString());
            configurableProvider.addAlgorithm("MessageDigest.DSTU7564-384", str + "$Digest384");
            configurableProvider.addAlgorithm("MessageDigest.DSTU7564-512", str + "$Digest512");
            configurableProvider.addAlgorithm("MessageDigest", XbU7b.zDWsfFRp, str + "$Digest256");
            configurableProvider.addAlgorithm("MessageDigest", XbU7b.ivfTYNl, str + "$Digest384");
            configurableProvider.addAlgorithm("MessageDigest", XbU7b.osx7Pl0E, str + "$Digest512");
            addHMACAlgorithm(configurableProvider, "DSTU7564-256", str + "$HashMac256", str + "$KeyGenerator256");
            addHMACAlgorithm(configurableProvider, "DSTU7564-384", str + "$HashMac384", str + "$KeyGenerator384");
            addHMACAlgorithm(configurableProvider, "DSTU7564-512", str + "$HashMac512", str + "$KeyGenerator512");
            addHMACAlias(configurableProvider, "DSTU7564-256", XbU7b.dUI84);
            addHMACAlias(configurableProvider, "DSTU7564-384", XbU7b.oZ7qYn);
            addHMACAlias(configurableProvider, "DSTU7564-512", XbU7b.rjljd6i);
        }
    }

    private DSTU7564() {
    }
}
