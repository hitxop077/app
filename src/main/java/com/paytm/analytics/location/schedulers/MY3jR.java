package com.paytm.analytics.location.schedulers;

import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.taskpilot.JQAVH;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(long j10, com.paytm.paicommon.schedulers.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon scheduleLocationJob start  >>> ", new Object[0]);
        jobScheduler.eLbhX59K(LocationJob.class, "get_location_tag", p376m7.MY3jR.GET_LOCATION, p345l7.MY3jR.KEEP, 1000L, SprintConfig.DEFAULT_CACHE_TIMEOUT, true, null, null);
    }

    public final void eLbhX59K(com.paytm.paicommon.schedulers.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon stopLocationJob start  >>> ", new Object[0]);
            JQAVH jqavhAXYSYCVY = jobScheduler.aXYSYCVY();
            if (jqavhAXYSYCVY != null) {
                jqavhAXYSYCVY.eLbhX59K("get_location_tag");
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.SIGNAL).eLbhX59K(e10);
        }
    }

    public final void eszJ2B0a(com.paytm.paicommon.schedulers.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon cancelAllJobs start  >>> ", new Object[0]);
            JQAVH jqavhAXYSYCVY = jobScheduler.aXYSYCVY();
            if (jqavhAXYSYCVY != null) {
                jqavhAXYSYCVY.eLbhX59K("signal_sync_events_tag");
            }
            JQAVH jqavhAXYSYCVY2 = jobScheduler.aXYSYCVY();
            if (jqavhAXYSYCVY2 != null) {
                jqavhAXYSYCVY2.eLbhX59K("signal_sync_periodic_events_tag");
            }
            JQAVH jqavhAXYSYCVY3 = jobScheduler.aXYSYCVY();
            if (jqavhAXYSYCVY3 != null) {
                jqavhAXYSYCVY3.eLbhX59K("get_location_tag");
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.SIGNAL).eLbhX59K(e10);
        }
    }
}
