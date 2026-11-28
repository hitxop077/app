package net.one97.paytm.oauth.fragment;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Qq2TyU2J {
    public String aXYSYCVY;
    public int eLbhX59K;
    public String eszJ2B0a;

    public Qq2TyU2J(String imageUrl, String deepLink, int i10) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.eszJ2B0a = imageUrl;
        this.aXYSYCVY = deepLink;
        this.eLbhX59K = i10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Qq2TyU2J)) {
            return false;
        }
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, qq2TyU2J.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, qq2TyU2J.aXYSYCVY) && this.eLbhX59K == qq2TyU2J.eLbhX59K;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "SignUpModel(imageUrl=" + this.eszJ2B0a + ", deepLink=" + this.aXYSYCVY + ", resId=" + this.eLbhX59K + ")";
    }
}
