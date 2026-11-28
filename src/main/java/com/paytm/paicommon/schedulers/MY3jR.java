package com.paytm.paicommon.schedulers;

import android.content.Context;
import androidx.work.LksRT6;
import androidx.work.N1vNRFSd;
import androidx.work.XbU7b;
import com.google.gson.Gson;
import com.paytm.taskpilot.JQAVH;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C1186MY3jR zDWsfFRp = new C1186MY3jR(null);
    public final LNd998w.MY3jR aXYSYCVY;
    public JQAVH eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.paicommon.schedulers.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1186MY3jR {
        public /* synthetic */ C1186MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1186MY3jR() {
        }
    }

    public MY3jR(Context context, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = context;
        this.aXYSYCVY = sdkType;
    }

    public final JQAVH aXYSYCVY() {
        if (this.eLbhX59K == null) {
            try {
                this.eLbhX59K = JQAVH.eszJ2B0a.eszJ2B0a(this.eszJ2B0a);
            } catch (Exception e10) {
                Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")", new Object[0]);
            }
        }
        return this.eLbhX59K;
    }

    public final synchronized p191g7.AAnYcst eLbhX59K(Class jobClass, String jobTag, p376m7.MY3jR jobRegistry, p345l7.MY3jR workPolicy, long j10, long j11, boolean z10, String str, String str2) {
        p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY;
        JQAVH jqavhAXYSYCVY;
        try {
            Intrinsics.checkNotNullParameter(jobClass, "jobClass");
            Intrinsics.checkNotNullParameter(jobTag, "jobTag");
            Intrinsics.checkNotNullParameter(jobRegistry, "jobRegistry");
            Intrinsics.checkNotNullParameter(workPolicy, "workPolicy");
            Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).oZ7qYn("(" + LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ") Onetime Job scheduled tag : " + jobTag, new Object[0]);
            if (j10 < 10000) {
                j10 = 10000;
            }
            p437o7.MY3jR.C2138MY3jR c2138MY3jR = new p437o7.MY3jR.C2138MY3jR(jobClass);
            androidx.work.MY3jR mY3jR = androidx.work.MY3jR.EXPONENTIAL;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            p437o7.MY3jR.C2138MY3jR c2138MY3jREszJ2B0a = c2138MY3jR.q1ORKN(mY3jR, j10, timeUnit).eszJ2B0a(jobTag);
            if (j11 > 0) {
                c2138MY3jREszJ2B0a.mTWLV(j11, timeUnit);
            } else {
                c2138MY3jREszJ2B0a.mTWLV(1L, timeUnit);
            }
            if (z10) {
                c2138MY3jREszJ2B0a.uYRSwDm(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a());
            }
            if (str == null || str2 == null) {
                c2138MY3jRAXYSYCVY = c2138MY3jREszJ2B0a.aXYSYCVY();
            } else {
                XbU7b.MY3jR mY3jR2 = new XbU7b.MY3jR();
                mY3jR2.q1ORKN(str, str2);
                c2138MY3jRAXYSYCVY = c2138MY3jREszJ2B0a.rJCQt16(mY3jR2.eszJ2B0a()).aXYSYCVY();
            }
            jqavhAXYSYCVY = aXYSYCVY();
        } catch (Throwable th2) {
            throw th2;
        }
        return jqavhAXYSYCVY != null ? jqavhAXYSYCVY.osx7Pl0E(jobRegistry, workPolicy, c2138MY3jRAXYSYCVY) : null;
    }

    public final synchronized void eszJ2B0a(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            JQAVH jqavhAXYSYCVY = aXYSYCVY();
            if (jqavhAXYSYCVY != null) {
                jqavhAXYSYCVY.eLbhX59K(tag);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void zDWsfFRp(long j10, LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        try {
            String json = new Gson().toJson(sdkType);
            LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
            eLbhX59K(SyncEventJob.class, sdkType == mY3jR ? "push_signal_sync_events_tag" : "signal_sync_events_tag", sdkType == mY3jR ? p376m7.MY3jR.PUSH_SIGNAL_SYNC : p376m7.MY3jR.SIGNAL_SYNC, p345l7.MY3jR.KEEP, 30000L, j10, true, "SYNC_EVENT_JOB_DATA_KEY", json);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(sdkType).zDWsfFRp(e10, "(" + LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")", new Object[0]);
        }
    }
}
