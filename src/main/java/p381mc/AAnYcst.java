package p381mc;

import android.app.Activity;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final Activity eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean rjljd6i;
    public final String zDWsfFRp;
    public final boolean zPJpxWz;

    public AAnYcst(Activity activity, String uri, String from, String str, String appSource, String logLevel, String str2, String callTo, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(appSource, "appSource");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(callTo, "callTo");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = uri;
        this.eLbhX59K = from;
        this.zDWsfFRp = str;
        this.ivfTYNl = appSource;
        this.osx7Pl0E = logLevel;
        this.dUI84 = str2;
        this.oZ7qYn = callTo;
        this.rjljd6i = z10;
        this.zPJpxWz = z11;
    }

    public final boolean aXYSYCVY() {
        return this.rjljd6i;
    }

    public final boolean dUI84() {
        return this.zPJpxWz;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && this.rjljd6i == aAnYcst.rjljd6i && this.zPJpxWz == aAnYcst.zPJpxWz;
    }

    public final Activity eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31;
        String str2 = this.dUI84;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.oZ7qYn.hashCode()) * 31) + Boolean.hashCode(this.rjljd6i)) * 31) + Boolean.hashCode(this.zPJpxWz);
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final String oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final String rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "CallLaunchParams(activity=" + this.eszJ2B0a + ", uri=" + this.aXYSYCVY + ", from=" + this.eLbhX59K + ", ssoToken=" + this.zDWsfFRp + ", appSource=" + this.ivfTYNl + ", logLevel=" + this.osx7Pl0E + ", callerName=" + this.dUI84 + ", callTo=" + this.oZ7qYn + ", autoAnswer=" + this.rjljd6i + ", signalInitialised=" + this.zPJpxWz + ")";
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public /* synthetic */ AAnYcst(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, str, str2, str3, str4, str5, str6, str7, (i10 & 256) != 0 ? false : z10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z11);
    }
}
