package Ls;

import Jq.nWf.npHpAFFKC;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final int eszJ2B0a;
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8("dilithium2", 2, false);
    public static final RFQ3AA8 ivfTYNl = new RFQ3AA8("dilithium3", 3, false);
    public static final RFQ3AA8 osx7Pl0E = new RFQ3AA8(npHpAFFKC.iLsfKFeqlHTgX, 5, false);

    public RFQ3AA8(String str, int i10, boolean z10) {
        this.aXYSYCVY = str;
        this.eszJ2B0a = i10;
        this.eLbhX59K = z10;
    }

    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public MY3jR eszJ2B0a(SecureRandom secureRandom) {
        return new MY3jR(this.eszJ2B0a, secureRandom, this.eLbhX59K);
    }
}
