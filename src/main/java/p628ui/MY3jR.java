package p628ui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public static final C2283MY3jR zDWsfFRp = new C2283MY3jR(null);
    public static final MY3jR ivfTYNl = new MY3jR(null, null, null, 7, null);

    /* JADX INFO: renamed from: ui.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2283MY3jR {
        public /* synthetic */ C2283MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            return MY3jR.ivfTYNl;
        }

        public C2283MY3jR() {
        }
    }

    public MY3jR(String str, String str2, String str3) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean ivfTYNl() {
        String str;
        String str2;
        String str3 = this.eszJ2B0a;
        return (str3 == null || StringsKt.isBlank(str3) || (str = this.aXYSYCVY) == null || StringsKt.isBlank(str) || (str2 = this.eLbhX59K) == null || StringsKt.isBlank(str2)) ? false : true;
    }

    public String toString() {
        return "BioAuthCheckBalanceCompletion(accRefId=" + this.eszJ2B0a + ", requestId=" + this.aXYSYCVY + ", mpin=" + this.eLbhX59K + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
