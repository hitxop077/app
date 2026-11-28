package p535rg;

import android.os.SystemClock;
import android.os.Trace;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.sprint.login.host.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static volatile long eLbhX59K;
    public static volatile boolean osx7Pl0E;
    public static volatile long zDWsfFRp;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = "LoginNativeLandingPrepare";
    public static volatile String ivfTYNl = "";
    public static final int dUI84 = 8;

    public static final void aXYSYCVY(String reason, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        eszJ2B0a.eszJ2B0a(fragmentActivity, "failure", reason, 1L, false);
    }

    public static /* synthetic */ void dUI84(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        osx7Pl0E(str, str2);
    }

    public static final void eLbhX59K(FragmentActivity fragmentActivity, boolean z10) {
        eszJ2B0a.eszJ2B0a(fragmentActivity, "success", null, 0L, z10);
    }

    public static final boolean ivfTYNl() {
        return eLbhX59K > 0 && !osx7Pl0E;
    }

    public static final void oZ7qYn(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (eLbhX59K > 0) {
            return;
        }
        osx7Pl0E = false;
        ivfTYNl = origin;
        long jUptimeMillis = SystemClock.uptimeMillis();
        eLbhX59K = jUptimeMillis;
        zDWsfFRp = jUptimeMillis;
    }

    public static final void osx7Pl0E(String stage, String detail) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (detail.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" ");
            sb2.append(detail);
        }
        if (eLbhX59K <= 0) {
            return;
        }
        zDWsfFRp = SystemClock.uptimeMillis();
        eszJ2B0a.zDWsfFRp(stage);
        Trace.beginSection("oauth.login." + stage);
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eszJ2B0a(FragmentActivity fragmentActivity, String str, String str2, long j10, boolean z10) {
        String str3;
        if (!osx7Pl0E && eLbhX59K > 0) {
            osx7Pl0E = true;
            long jUptimeMillis = SystemClock.uptimeMillis() - eLbhX59K;
            if (str2 == null || StringsKt.isBlank(str2)) {
                str3 = "";
            } else {
                str3 = " reason=" + str2;
            }
            osx7Pl0E("session_end", "outcome=" + str + " durationMs=" + jUptimeMillis + str3);
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            mY3jR.aXYSYCVY();
            mY3jR.eszJ2B0a(jUptimeMillis, j10, z10, str2);
            eLbhX59K = 0L;
            zDWsfFRp = 0L;
            ivfTYNl = "";
            FsJiNjAN fsJiNjAN = fragmentActivity instanceof FsJiNjAN ? (FsJiNjAN) fragmentActivity : null;
            if (fsJiNjAN != null) {
                fsJiNjAN.ydGaB1bU();
            }
        }
    }

    public final boolean zDWsfFRp(String str) {
        return Intrinsics.areEqual(str, "session_end") || Intrinsics.areEqual(str, "sprint_bind_complete") || Intrinsics.areEqual(str, "loaders_finished") || Intrinsics.areEqual(str, "fragment_commit_end") || Intrinsics.areEqual(str, "paytm_fullscreen_loader_shown") || Intrinsics.areEqual(str, "page_loader_dismissed") || StringsKt.startsWith$default(str, "sprint_vm_", false, 2, (Object) null);
    }
}
