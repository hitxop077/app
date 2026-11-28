package p263ii;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public int eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public String zDWsfFRp;

    public LNd998w(String openSource) {
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        this.eszJ2B0a = openSource;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.aXYSYCVY = string;
        this.zDWsfFRp = "success";
        this.ivfTYNl = BgOcqi.eszJ2B0a.eszJ2B0a();
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void dUI84(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zDWsfFRp = str;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final long eszJ2B0a() {
        return BgOcqi.eszJ2B0a.eszJ2B0a() - this.ivfTYNl;
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final void osx7Pl0E(int i10) {
        this.eLbhX59K = i10;
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
