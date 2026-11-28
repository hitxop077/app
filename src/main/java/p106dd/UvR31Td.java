package p106dd;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class UvR31Td {
    public final Function0 aXYSYCVY;
    public final Integer dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final Integer oZ7qYn;
    public final int osx7Pl0E;
    public final Integer zDWsfFRp;

    public UvR31Td(String text, Function0 onClick, boolean z10, Integer num, int i10, int i11, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.eszJ2B0a = text;
        this.aXYSYCVY = onClick;
        this.eLbhX59K = z10;
        this.zDWsfFRp = num;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.dUI84 = num2;
        this.oZ7qYn = num3;
    }

    public static /* synthetic */ UvR31Td aXYSYCVY(UvR31Td uvR31Td, String str, Function0 function0, boolean z10, Integer num, int i10, int i11, Integer num2, Integer num3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = uvR31Td.eszJ2B0a;
        }
        if ((i12 & 2) != 0) {
            function0 = uvR31Td.aXYSYCVY;
        }
        if ((i12 & 4) != 0) {
            z10 = uvR31Td.eLbhX59K;
        }
        if ((i12 & 8) != 0) {
            num = uvR31Td.zDWsfFRp;
        }
        if ((i12 & 16) != 0) {
            i10 = uvR31Td.ivfTYNl;
        }
        if ((i12 & 32) != 0) {
            i11 = uvR31Td.osx7Pl0E;
        }
        if ((i12 & 64) != 0) {
            num2 = uvR31Td.dUI84;
        }
        if ((i12 & 128) != 0) {
            num3 = uvR31Td.oZ7qYn;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        int i13 = i10;
        int i14 = i11;
        return uvR31Td.eszJ2B0a(str, function0, z10, num, i13, i14, num4, num5);
    }

    public final Integer dUI84() {
        return this.oZ7qYn;
    }

    public final Integer eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UvR31Td)) {
            return false;
        }
        UvR31Td uvR31Td = (UvR31Td) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, uvR31Td.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, uvR31Td.aXYSYCVY) && this.eLbhX59K == uvR31Td.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, uvR31Td.zDWsfFRp) && this.ivfTYNl == uvR31Td.ivfTYNl && this.osx7Pl0E == uvR31Td.osx7Pl0E && Intrinsics.areEqual(this.dUI84, uvR31Td.dUI84) && Intrinsics.areEqual(this.oZ7qYn, uvR31Td.oZ7qYn);
    }

    public final UvR31Td eszJ2B0a(String text, Function0 onClick, boolean z10, Integer num, int i10, int i11, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new UvR31Td(text, onClick, z10, num, i10, i11, num2, num3);
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        Integer num = this.zDWsfFRp;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + Integer.hashCode(this.osx7Pl0E)) * 31;
        Integer num2 = this.dUI84;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.oZ7qYn;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final Integer ivfTYNl() {
        return this.dUI84;
    }

    public final int oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "PaytmBottomSheetAction(text=" + this.eszJ2B0a + ", onClick=" + this.aXYSYCVY + ", isEnabled=" + this.eLbhX59K + ", buttonType=" + this.zDWsfFRp + ", primaryButtonIconPosition=" + this.ivfTYNl + ", secondaryButtonIconPosition=" + this.osx7Pl0E + ", primaryButtonIconDrawable=" + this.dUI84 + ", secondaryButtonIconDrawable=" + this.oZ7qYn + ")";
    }

    public final Function0 zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final boolean zPJpxWz() {
        return this.eLbhX59K;
    }

    public /* synthetic */ UvR31Td(String str, Function0 function0, boolean z10, Integer num, int i10, int i11, Integer num2, Integer num3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function0, (i12 & 4) != 0 ? true : z10, (i12 & 8) != 0 ? null : num, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? null : num2, (i12 & 128) != 0 ? null : num3);
    }
}
