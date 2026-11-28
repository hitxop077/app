package p658vi;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final List aXYSYCVY;
    public final W7Cnq5 eLbhX59K;
    public final List eszJ2B0a;
    public final Uri zDWsfFRp;

    public MY3jR(List list, List list2, W7Cnq5 w7Cnq5, Uri uri) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
        this.eLbhX59K = w7Cnq5;
        this.zDWsfFRp = uri;
    }

    public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, List list, List list2, W7Cnq5 w7Cnq5, Uri uri, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = mY3jR.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            list2 = mY3jR.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            w7Cnq5 = mY3jR.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            uri = mY3jR.zDWsfFRp;
        }
        return mY3jR.eszJ2B0a(list, list2, w7Cnq5, uri);
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public final MY3jR eszJ2B0a(List list, List list2, W7Cnq5 w7Cnq5, Uri uri) {
        return new MY3jR(list, list2, w7Cnq5, uri);
    }

    public int hashCode() {
        List list = this.eszJ2B0a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        W7Cnq5 w7Cnq5 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
        Uri uri = this.zDWsfFRp;
        return iHashCode3 + (uri != null ? uri.hashCode() : 0);
    }

    public final W7Cnq5 ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "CategoryWithTab(tabs=" + this.eszJ2B0a + ", instrumentList=" + this.aXYSYCVY + ", totalBalanceData=" + this.eLbhX59K + ", coinAudioUrl=" + this.zDWsfFRp + ")";
    }

    public final List zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ MY3jR(List list, List list2, W7Cnq5 w7Cnq5, Uri uri, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : w7Cnq5, (i10 & 8) != 0 ? null : uri);
    }
}
