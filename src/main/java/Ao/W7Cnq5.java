package Ao;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public W7Cnq5(String referrer, String referrerName) {
        Intrinsics.checkNotNullParameter(referrer, "referrer");
        Intrinsics.checkNotNullParameter(referrerName, "referrerName");
        this.eszJ2B0a = referrer;
        this.aXYSYCVY = referrerName;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "DeeplinkReferrerResult(referrer=" + this.eszJ2B0a + ", referrerName=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ W7Cnq5(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2);
    }
}
