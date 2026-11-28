package p716xi;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.common.compose.H8UuVVi;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final Integer aXYSYCVY;
    public final Instrument eLbhX59K;
    public final H8UuVVi eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public MY3jR(H8UuVVi errorState, Integer num, Instrument instrument, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorState, "errorState");
        this.eszJ2B0a = errorState;
        this.aXYSYCVY = num;
        this.eLbhX59K = instrument;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
    }

    public final H8UuVVi aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Instrument instrument = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (instrument == null ? 0 : instrument.hashCode())) * 31;
        String str = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Integer ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ErrorBottomSheetData(errorState=" + this.eszJ2B0a + ", position=" + this.aXYSYCVY + ", instrument=" + this.eLbhX59K + ", failureSource=" + this.zDWsfFRp + ", errorCode=" + this.ivfTYNl + ")";
    }

    public final Instrument zDWsfFRp() {
        return this.eLbhX59K;
    }
}
