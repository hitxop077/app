package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class RNKsLmd extends org.bouncycastle.crypto.ItX6BnZf {
    public UjGBKKw eLbhX59K;

    public RNKsLmd(SecureRandom secureRandom, UjGBKKw ujGBKKw) {
        super(secureRandom, zDWsfFRp(ujGBKKw));
        this.eLbhX59K = ujGBKKw;
    }

    public static int zDWsfFRp(UjGBKKw ujGBKKw) {
        return ujGBKKw.aXYSYCVY() != 0 ? ujGBKKw.aXYSYCVY() : ujGBKKw.eLbhX59K().bitLength();
    }

    public UjGBKKw eLbhX59K() {
        return this.eLbhX59K;
    }
}
