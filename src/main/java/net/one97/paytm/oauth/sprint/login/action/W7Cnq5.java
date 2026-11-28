package net.one97.paytm.oauth.sprint.login.action;

import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.oauth.OauthModule;
import p475pg.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 {
    public static long aXYSYCVY;
    public static long eLbhX59K;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final int zDWsfFRp = 8;

    public final void aXYSYCVY() {
        aXYSYCVY = SystemClock.elapsedRealtime();
        eLbhX59K = System.currentTimeMillis();
    }

    public final void eLbhX59K() {
        long j10 = aXYSYCVY;
        if (j10 <= 0) {
            return;
        }
        try {
            OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("login_landing_to_h5", "/login_signup", String.valueOf(SystemClock.elapsedRealtime() - j10), "", (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final long eszJ2B0a() {
        long j10 = aXYSYCVY;
        if (j10 <= 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - j10;
    }

    public final double zDWsfFRp() {
        long j10 = eLbhX59K;
        if (j10 <= 0) {
            return 0.0d;
        }
        return (System.currentTimeMillis() - j10) / 1000.0d;
    }
}
