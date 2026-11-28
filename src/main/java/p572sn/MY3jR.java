package p572sn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final Boolean osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(String eventCategory, String eventAction, String screenName, String eventLabel1, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventLabel1, "eventLabel1");
        this.eszJ2B0a = eventCategory;
        this.aXYSYCVY = eventAction;
        this.eLbhX59K = screenName;
        this.zDWsfFRp = eventLabel1;
        this.ivfTYNl = str;
        this.osx7Pl0E = bool;
    }

    public final String aXYSYCVY() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
        String str = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.osx7Pl0E;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "SmsPulseEvent(eventCategory=" + this.eszJ2B0a + ", eventAction=" + this.aXYSYCVY + ", screenName=" + this.eLbhX59K + ", eventLabel1=" + this.zDWsfFRp + ", eventLabel2=" + this.ivfTYNl + ", eventLabel3=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, String str5, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : bool);
    }
}
