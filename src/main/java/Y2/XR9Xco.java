package Y2;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XR9Xco implements com.paytm.android.chat.base.JQAVH {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public final String aXYSYCVY;
    public final List dUI84;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final int ivfTYNl;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public final boolean qLLw0g;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XR9Xco eszJ2B0a() {
            return new XR9Xco(false, null, null, null, 0, 0, null, false, null, false, false, 2047, null);
        }

        public MY3jR() {
        }
    }

    public XR9Xco(boolean z10, String str, String str2, String str3, int i10, int i11, List list, boolean z11, String str4, boolean z12, boolean z13) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.dUI84 = list;
        this.oZ7qYn = z11;
        this.rjljd6i = str4;
        this.zPJpxWz = z12;
        this.qLLw0g = z13;
    }

    public static /* synthetic */ XR9Xco aXYSYCVY(XR9Xco xR9Xco, boolean z10, String str, String str2, String str3, int i10, int i11, List list, boolean z11, String str4, boolean z12, boolean z13, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = xR9Xco.eszJ2B0a;
        }
        if ((i12 & 2) != 0) {
            str = xR9Xco.aXYSYCVY;
        }
        if ((i12 & 4) != 0) {
            str2 = xR9Xco.eLbhX59K;
        }
        if ((i12 & 8) != 0) {
            str3 = xR9Xco.zDWsfFRp;
        }
        if ((i12 & 16) != 0) {
            i10 = xR9Xco.ivfTYNl;
        }
        if ((i12 & 32) != 0) {
            i11 = xR9Xco.osx7Pl0E;
        }
        if ((i12 & 64) != 0) {
            list = xR9Xco.dUI84;
        }
        if ((i12 & 128) != 0) {
            z11 = xR9Xco.oZ7qYn;
        }
        if ((i12 & 256) != 0) {
            str4 = xR9Xco.rjljd6i;
        }
        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z12 = xR9Xco.zPJpxWz;
        }
        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z13 = xR9Xco.qLLw0g;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        boolean z16 = z11;
        String str5 = str4;
        int i13 = i11;
        List list2 = list;
        int i14 = i10;
        String str6 = str2;
        return xR9Xco.eszJ2B0a(z10, str, str6, str3, i14, i13, list2, z16, str5, z14, z15);
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final List eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return this.eszJ2B0a == xR9Xco.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xR9Xco.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xR9Xco.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xR9Xco.zDWsfFRp) && this.ivfTYNl == xR9Xco.ivfTYNl && this.osx7Pl0E == xR9Xco.osx7Pl0E && Intrinsics.areEqual(this.dUI84, xR9Xco.dUI84) && this.oZ7qYn == xR9Xco.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, xR9Xco.rjljd6i) && this.zPJpxWz == xR9Xco.zPJpxWz && this.qLLw0g == xR9Xco.qLLw0g;
    }

    public final XR9Xco eszJ2B0a(boolean z10, String str, String str2, String str3, int i10, int i11, List list, boolean z11, String str4, boolean z12, boolean z13) {
        return new XR9Xco(z10, str, str2, str3, i10, i11, list, z11, str4, z12, z13);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + Integer.hashCode(this.osx7Pl0E)) * 31;
        List list = this.dUI84;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31;
        String str4 = this.rjljd6i;
        return ((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g);
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final int oZ7qYn() {
        return this.ivfTYNl;
    }

    public final String osx7Pl0E() {
        return this.rjljd6i;
    }

    public final boolean q1ORKN() {
        return this.oZ7qYn;
    }

    public final boolean qLLw0g() {
        return this.qLLw0g;
    }

    public final boolean rjljd6i() {
        return this.zPJpxWz;
    }

    public String toString() {
        return "ShareSplitState(isLoading=" + this.eszJ2B0a + ", splitCreatorDisplayName=" + this.aXYSYCVY + ", splitAmount=" + this.eLbhX59K + ", splitName=" + this.zDWsfFRp + ", totalMembersCount=" + this.ivfTYNl + ", paidMembersCount=" + this.osx7Pl0E + ", membersData=" + this.dUI84 + ", isSplitCreatedBySelf=" + this.oZ7qYn + ", splitCreatorSendbirdName=" + this.rjljd6i + ", isDisplayNameMaskedNumber=" + this.zPJpxWz + ", isShareSplitButtonClickable=" + this.qLLw0g + ")";
    }

    public final int zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final boolean zPJpxWz() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ XR9Xco(boolean z10, String str, String str2, String str3, int i10, int i11, List list, boolean z11, String str4, boolean z12, boolean z13, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? true : z10, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : str2, (i12 & 8) != 0 ? null : str3, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? null : list, (i12 & 128) != 0 ? false : z11, (i12 & 256) == 0 ? str4 : null, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? z12 : false, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z13);
    }
}
