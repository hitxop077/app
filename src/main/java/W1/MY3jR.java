package W1;

import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final List aXYSYCVY;
    public final V1.MY3jR.InterfaceC0206MY3jR eLbhX59K;
    public final String eszJ2B0a;
    public final WeakReference ivfTYNl;
    public final S1.MY3jR osx7Pl0E;
    public final V1.MY3jR.RFQ3AA8 zDWsfFRp;

    public MY3jR(String adId, List impressionUrls, V1.MY3jR.InterfaceC0206MY3jR adImpressionCallback, V1.MY3jR.RFQ3AA8 impressionType, WeakReference view, S1.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(impressionUrls, "impressionUrls");
        Intrinsics.checkNotNullParameter(adImpressionCallback, "adImpressionCallback");
        Intrinsics.checkNotNullParameter(impressionType, "impressionType");
        Intrinsics.checkNotNullParameter(view, "view");
        this.eszJ2B0a = adId;
        this.aXYSYCVY = impressionUrls;
        this.eLbhX59K = adImpressionCallback;
        this.zDWsfFRp = impressionType;
        this.ivfTYNl = view;
        this.osx7Pl0E = mY3jR;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final V1.MY3jR.InterfaceC0206MY3jR eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E);
    }

    public final S1.MY3jR eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
        S1.MY3jR mY3jR = this.osx7Pl0E;
        return iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode());
    }

    public final WeakReference ivfTYNl() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "PaytmAdInstance(adId=" + this.eszJ2B0a + ", impressionUrls=" + this.aXYSYCVY + ", adImpressionCallback=" + this.eLbhX59K + ", impressionType=" + this.zDWsfFRp + ", view=" + this.ivfTYNl + ", adEntity=" + this.osx7Pl0E + ")";
    }

    public final V1.MY3jR.RFQ3AA8 zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
