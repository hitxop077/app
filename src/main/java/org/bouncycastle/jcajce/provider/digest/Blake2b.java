package org.bouncycastle.jcajce.provider.digest;

import Er.MY3jR;
import easypay.manager.Constants;
import kotlin.io.ConstantsKt;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p181fs.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class Blake2b {

    public static class Blake2b160 extends BCMessageDigest implements Cloneable {
        public Blake2b160() {
            super(new MY3jR(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() throws CloneNotSupportedException {
            Blake2b160 blake2b160 = (Blake2b160) super.clone();
            blake2b160.digest = new MY3jR((MY3jR) this.digest);
            return blake2b160;
        }
    }

    public static class Blake2b256 extends BCMessageDigest implements Cloneable {
        public Blake2b256() {
            super(new MY3jR(256));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() throws CloneNotSupportedException {
            Blake2b256 blake2b256 = (Blake2b256) super.clone();
            blake2b256.digest = new MY3jR((MY3jR) this.digest);
            return blake2b256;
        }
    }

    public static class Blake2b384 extends BCMessageDigest implements Cloneable {
        public Blake2b384() {
            super(new MY3jR(384));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() throws CloneNotSupportedException {
            Blake2b384 blake2b384 = (Blake2b384) super.clone();
            blake2b384.digest = new MY3jR((MY3jR) this.digest);
            return blake2b384;
        }
    }

    public static class Blake2b512 extends BCMessageDigest implements Cloneable {
        public Blake2b512() {
            super(new MY3jR(ConstantsKt.MINIMUM_BLOCK_SIZE));
        }

        @Override // java.security.MessageDigest, java.security.MessageDigestSpi
        public Object clone() throws CloneNotSupportedException {
            Blake2b512 blake2b512 = (Blake2b512) super.clone();
            blake2b512.digest = new MY3jR((MY3jR) this.digest);
            return blake2b512;
        }
    }

    public static class Mappings extends DigestAlgorithmProvider {
        private static final String PREFIX = Blake2b.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$Blake2b512");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-512", sb2.toString());
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest." + RFQ3AA8.egsKh, "BLAKE2B-512");
            configurableProvider.addAlgorithm(lkIInf.RHtYekeK, str + "$Blake2b384");
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest." + RFQ3AA8.z3luKc, "BLAKE2B-384");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-256", str + "$Blake2b256");
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest." + RFQ3AA8.fk0tr, "BLAKE2B-256");
            configurableProvider.addAlgorithm("MessageDigest.BLAKE2B-160", str + "$Blake2b160");
            configurableProvider.addAlgorithm("Alg.Alias.MessageDigest." + RFQ3AA8.gA0EO, "BLAKE2B-160");
        }
    }

    private Blake2b() {
    }
}
