package p254i8;

import android.content.Context;
import androidx.work.IMpOqqn;
import androidx.work.LksRT6;
import androidx.work.Lx1jI;
import androidx.work.MY3jR;
import androidx.work.N1vNRFSd;
import androidx.work.YcaGN;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import com.paytmbank.erroranalytics.schedulers.jobs.PBHawkEyeSyncEventJob;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class I1KGSb0S {
    public static long ivfTYNl;
    public static final RNKsLmd zDWsfFRp = new RNKsLmd();
    public final XR9Xco aXYSYCVY;
    public final ZKBAd eLbhX59K;
    public final Context eszJ2B0a;

    public I1KGSb0S(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        try {
            XR9Xco xR9Xco = XR9Xco.eLbhX59K;
            if (xR9Xco == null) {
                throw new O5Z56VT6("You need to call initStoreFactory() at least once to create the singleton");
            }
            this.aXYSYCVY = xR9Xco;
            ZKBAd zKBAd = ZKBAd.aXYSYCVY;
            if (zKBAd == null) {
                throw new O5Z56VT6("You need to call initScheduler() at least once to create the singleton");
            }
            this.eLbhX59K = zKBAd;
        } catch (O5Z56VT6 e10) {
            if (e10.getMessage() != null) {
                e10.getMessage();
            }
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.getMessage();
            throw e10;
        }
    }

    public final int aXYSYCVY() {
        int eventUploadSchedulingTime = eszJ2B0a().getEventUploadSchedulingTime();
        long j10 = eventUploadSchedulingTime < 30 ? 120000L : ((long) eventUploadSchedulingTime) * 1000;
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        ZKBAd zKBAd = this.eLbhX59K;
        if (zKBAd == null) {
            return 0;
        }
        synchronized (zKBAd) {
            IMpOqqn.MY3jR mY3jR = new IMpOqqn.MY3jR(PBHawkEyeSyncEventJob.class);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            YcaGN.uYRSwDm(zKBAd.eszJ2B0a).q1ORKN("pb_sync_error_sdk_events_tag", Lx1jI.KEEP, (IMpOqqn) ((IMpOqqn.MY3jR) ((IMpOqqn.MY3jR) ((IMpOqqn.MY3jR) ((IMpOqqn.MY3jR) mY3jR.uTIfLNK0(j10, timeUnit)).rjljd6i(MY3jR.LINEAR, 30000L, timeUnit)).zPJpxWz(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eLbhX59K(true).eszJ2B0a())).eszJ2B0a("pb_sync_error_sdk_events_tag")).aXYSYCVY());
        }
        return 1;
    }

    public final PBHawkEyeConfigErrorSdk eszJ2B0a() {
        XR9Xco xR9Xco = this.aXYSYCVY;
        Intrinsics.checkNotNull(xR9Xco);
        xR9Xco.getClass();
        if (QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
            return QLaNltKD.eszJ2B0a(this.eszJ2B0a);
        }
        PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdkBuild = new PBHawkEyeConfigErrorSdk.Builder().build();
        Intrinsics.checkNotNullExpressionValue(pBHawkEyeConfigErrorSdkBuild, "build(...)");
        return pBHawkEyeConfigErrorSdkBuild;
    }
}
