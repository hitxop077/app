package H2;

import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {
    public String aXYSYCVY;
    public String eLbhX59K;
    public CPCSyncState eszJ2B0a;
    public String zDWsfFRp;

    public MY3jR(CPCSyncState syncState, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        this.eszJ2B0a = syncState;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final void dUI84(String str) {
        this.zDWsfFRp = str;
    }

    public final CPCSyncState eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public String ivfTYNl() {
        String str;
        String str2 = this.aXYSYCVY;
        if (str2 == null || (str = this.eLbhX59K) == null) {
            String str3 = this.zDWsfFRp;
            Intrinsics.checkNotNull(str3);
            return str3;
        }
        return str2 + "_" + str;
    }

    public final void oZ7qYn(CPCSyncState cPCSyncState) {
        Intrinsics.checkNotNullParameter(cPCSyncState, "<set-?>");
        this.eszJ2B0a = cPCSyncState;
    }

    public final void osx7Pl0E(String str) {
        this.eLbhX59K = str;
    }

    public final void rjljd6i(String str) {
        this.aXYSYCVY = str;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
