package p489q;

import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final GMtmhHQ eszJ2B0a;

    public Gyx10a(Class cls, int i10, int i11) {
        this(GMtmhHQ.aXYSYCVY(cls), i10, i11);
    }

    public static String aXYSYCVY(int i10) {
        if (i10 == 0) {
            return "direct";
        }
        if (i10 == 1) {
            return "provider";
        }
        if (i10 == 2) {
            return DataProviderConfig.RENDER_MODE_DEFERRED;
        }
        throw new AssertionError("Unsupported injection: " + i10);
    }

    public static Gyx10a eszJ2B0a(Class cls) {
        return new Gyx10a(cls, 0, 2);
    }

    public static Gyx10a oZ7qYn(Class cls) {
        return new Gyx10a(cls, 0, 0);
    }

    public static Gyx10a q1ORKN(GMtmhHQ gMtmhHQ) {
        return new Gyx10a(gMtmhHQ, 1, 0);
    }

    public static Gyx10a qLLw0g(Class cls) {
        return new Gyx10a(cls, 1, 0);
    }

    public static Gyx10a rjljd6i(Class cls) {
        return new Gyx10a(cls, 0, 1);
    }

    public static Gyx10a uTIfLNK0(Class cls) {
        return new Gyx10a(cls, 1, 1);
    }

    public static Gyx10a uYRSwDm(GMtmhHQ gMtmhHQ) {
        return new Gyx10a(gMtmhHQ, 1, 1);
    }

    public static Gyx10a yxejkub(Class cls) {
        return new Gyx10a(cls, 2, 0);
    }

    public static Gyx10a zPJpxWz(GMtmhHQ gMtmhHQ) {
        return new Gyx10a(gMtmhHQ, 0, 1);
    }

    public boolean dUI84() {
        return this.aXYSYCVY == 2;
    }

    public GMtmhHQ eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Gyx10a) {
            Gyx10a gyx10a = (Gyx10a) obj;
            if (this.eszJ2B0a.equals(gyx10a.eszJ2B0a) && this.aXYSYCVY == gyx10a.aXYSYCVY && this.eLbhX59K == gyx10a.eLbhX59K) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K;
    }

    public boolean ivfTYNl() {
        return this.eLbhX59K == 0;
    }

    public boolean osx7Pl0E() {
        return this.aXYSYCVY == 1;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.eszJ2B0a);
        sb2.append(", type=");
        int i10 = this.aXYSYCVY;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : CJRConstants.KEY_ACTION_SET;
        }
        sb2.append(str);
        sb2.append(", injection=");
        sb2.append(aXYSYCVY(this.eLbhX59K));
        sb2.append("}");
        return sb2.toString();
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K == 2;
    }

    public Gyx10a(GMtmhHQ gMtmhHQ, int i10, int i11) {
        this.eszJ2B0a = (GMtmhHQ) ItX6BnZf.eLbhX59K(gMtmhHQ, "Null dependency anInterface.");
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }
}
