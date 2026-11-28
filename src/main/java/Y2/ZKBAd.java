package Y2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZKBAd implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR dUI84 = new MY3jR(null);
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd eszJ2B0a() {
            return new ZKBAd(false, null, null, null, false, false, 63, null);
        }

        public MY3jR() {
        }
    }

    public ZKBAd(boolean z10, String str, String str2, String str3, boolean z11, boolean z12) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = z11;
        this.osx7Pl0E = z12;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        return this.eszJ2B0a == zKBAd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, zKBAd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, zKBAd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, zKBAd.zDWsfFRp) && this.ivfTYNl == zKBAd.ivfTYNl && this.osx7Pl0E == zKBAd.osx7Pl0E;
    }

    public final ZKBAd eszJ2B0a(boolean z10, String verifiedName, String address, String linkedBankName, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(verifiedName, "verifiedName");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(linkedBankName, "linkedBankName");
        return new ZKBAd(z10, verifiedName, address, linkedBankName, z11, z12);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "VerifiedDetails(showVerifiedName=" + this.eszJ2B0a + ", verifiedName=" + this.aXYSYCVY + ", address=" + this.eLbhX59K + ", linkedBankName=" + this.zDWsfFRp + ", isStoreOrVpamUser=" + this.ivfTYNl + ", isBankChat=" + this.osx7Pl0E + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ ZKBAd(boolean z10, String str, String str2, String str3, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? false : z12);
    }
}
