package p190g6;

import com.paytm.notification.schedulers.jobs.FetchConfigJob;
import com.paytm.notification.schedulers.jobs.GetFCMTokenJob;
import com.paytm.notification.schedulers.jobs.LoginJob;
import com.paytm.notification.schedulers.jobs.LogoutJob;
import com.paytm.taskpilot.JQAVH;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final com.paytm.paicommon.schedulers.MY3jR eszJ2B0a;

    public MY3jR(com.paytm.paicommon.schedulers.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        this.eszJ2B0a = jobScheduler;
    }

    public final void aXYSYCVY(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.eszJ2B0a.eszJ2B0a(tag);
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.eLbhX59K(FetchConfigJob.class, FetchConfigJob.INSTANCE.eszJ2B0a(), p376m7.MY3jR.PUSH_FETCH_REMOTE_CONFIG, p345l7.MY3jR.REPLACE, 0L, 0L, true, null, null);
    }

    public final synchronized void eszJ2B0a() {
        try {
            try {
                JQAVH jqavhAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
                if (jqavhAXYSYCVY != null) {
                    jqavhAXYSYCVY.eLbhX59K("push_get_fcm_token");
                }
                JQAVH jqavhAXYSYCVY2 = this.eszJ2B0a.aXYSYCVY();
                if (jqavhAXYSYCVY2 != null) {
                    jqavhAXYSYCVY2.eLbhX59K(LogoutJob.INSTANCE.eszJ2B0a());
                }
                JQAVH jqavhAXYSYCVY3 = this.eszJ2B0a.aXYSYCVY();
                if (jqavhAXYSYCVY3 != null) {
                    jqavhAXYSYCVY3.eLbhX59K(LoginJob.INSTANCE.eszJ2B0a());
                }
                JQAVH jqavhAXYSYCVY4 = this.eszJ2B0a.aXYSYCVY();
                if (jqavhAXYSYCVY4 != null) {
                    jqavhAXYSYCVY4.eLbhX59K(FetchConfigJob.INSTANCE.eszJ2B0a());
                }
                JQAVH jqavhAXYSYCVY5 = this.eszJ2B0a.aXYSYCVY();
                if (jqavhAXYSYCVY5 != null) {
                    jqavhAXYSYCVY5.eLbhX59K("push_signal_sync_events_tag");
                }
                JQAVH jqavhAXYSYCVY6 = this.eszJ2B0a.aXYSYCVY();
                if (jqavhAXYSYCVY6 != null) {
                    jqavhAXYSYCVY6.eLbhX59K("push_signal_sync_periodic_events_tag");
                }
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void ivfTYNl() {
        this.eszJ2B0a.eLbhX59K(LoginJob.class, LoginJob.INSTANCE.eszJ2B0a(), p376m7.MY3jR.PUSH_LOGIN_JOB, p345l7.MY3jR.REPLACE, 10000L, 0L, true, null, null);
    }

    public final void osx7Pl0E() {
        this.eszJ2B0a.eLbhX59K(LogoutJob.class, LogoutJob.INSTANCE.eszJ2B0a(), p376m7.MY3jR.PUSH_LOGOUT_JOB, p345l7.MY3jR.REPLACE, 10000L, 0L, true, null, null);
    }

    public final void zDWsfFRp() {
        this.eszJ2B0a.eLbhX59K(GetFCMTokenJob.class, "push_get_fcm_token", p376m7.MY3jR.PUSH_GET_FCM_TOKEN, p345l7.MY3jR.KEEP, 10000L, 0L, true, null, null);
    }
}
