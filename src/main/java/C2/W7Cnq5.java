package C2;

import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public final String aXYSYCVY;
    public final long dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Integer ivfTYNl;
    public final CPCSyncState oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final Boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(String str, String str2, String str3, Boolean bool, Integer num, String str4, long j10, CPCSyncState syncState, String str5) {
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = bool;
        this.ivfTYNl = num;
        this.osx7Pl0E = str4;
        this.dUI84 = j10;
        this.oZ7qYn = syncState;
        this.rjljd6i = str5;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final CPCSyncState dUI84() {
        return this.oZ7qYn;
    }

    public final String eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, w7Cnq5.osx7Pl0E) && this.dUI84 == w7Cnq5.dUI84 && this.oZ7qYn == w7Cnq5.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, w7Cnq5.rjljd6i);
    }

    public final long eszJ2B0a() {
        return this.dUI84;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.dUI84)) * 31) + this.oZ7qYn.hashCode()) * 31;
        String str5 = this.rjljd6i;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final Integer ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String oZ7qYn() {
        return this.eLbhX59K;
    }

    public final String osx7Pl0E() {
        return this.rjljd6i;
    }

    public final Boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "UIPaymentData(deepLink=" + this.eszJ2B0a + ", paymentMode=" + this.aXYSYCVY + ", txnId=" + this.eLbhX59K + ", isTappable=" + this.zDWsfFRp + ", paymentStatus=" + this.ivfTYNl + ", description=" + this.osx7Pl0E + ", createdAt=" + this.dUI84 + ", syncState=" + this.oZ7qYn + ", senderDesc=" + this.rjljd6i + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ W7Cnq5(String str, String str2, String str3, Boolean bool, Integer num, String str4, long j10, CPCSyncState cPCSyncState, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, bool, num, str4, j10, cPCSyncState, (i10 & 256) != 0 ? null : str5);
    }
}
