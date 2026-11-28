package G3;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String q1ORKN;
    public final String qLLw0g;
    public final String rjljd6i;
    public final String zDWsfFRp;
    public final String zPJpxWz;

    public XbU7b(String category, String action, String screenName, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.eszJ2B0a = category;
        this.aXYSYCVY = action;
        this.eLbhX59K = screenName;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
        this.oZ7qYn = str5;
        this.rjljd6i = str6;
        this.zPJpxWz = str7;
        this.qLLw0g = str8;
        this.q1ORKN = str9;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String dUI84() {
        return this.oZ7qYn;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84) && Intrinsics.areEqual(this.oZ7qYn, xbU7b.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, xbU7b.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, xbU7b.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, xbU7b.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, xbU7b.q1ORKN);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dUI84;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.oZ7qYn;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.zPJpxWz;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.qLLw0g;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.q1ORKN;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final String oZ7qYn() {
        return this.rjljd6i;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public final String q1ORKN() {
        return this.q1ORKN;
    }

    public final String qLLw0g() {
        return this.qLLw0g;
    }

    public final String rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "PulseData(category=" + this.eszJ2B0a + ", action=" + this.aXYSYCVY + ", screenName=" + this.eLbhX59K + ", label1=" + this.zDWsfFRp + ", label2=" + this.ivfTYNl + ", label3=" + this.osx7Pl0E + ", label4=" + this.dUI84 + ", label5=" + this.oZ7qYn + ", label6=" + this.rjljd6i + ", value1=" + this.zPJpxWz + ", value2=" + this.qLLw0g + ", value3=" + this.q1ORKN + ")";
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final String zPJpxWz() {
        return this.zPJpxWz;
    }

    public /* synthetic */ XbU7b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12);
    }
}
