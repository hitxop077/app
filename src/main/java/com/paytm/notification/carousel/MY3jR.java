package com.paytm.notification.carousel;

import android.content.Context;
import com.paytm.notification.models.PushMessage;
import com.paytm.taskpilot.JQAVH;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(Context context, PushMessage pushMessage, int i10, int i11, int i12) {
        N1vNRFSd.eszJ2B0a.dUI84(context, pushMessage, i10, i11, i12, (448 & 32) != 0, (448 & 64) != 0 ? false : false, (448 & 128) != 0 ? false : false, (448 & 256) != 0 ? false : false);
    }

    public final void eLbhX59K(Context context, PushMessage pushMessage, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        if (i13 >= 1) {
            aXYSYCVY(context, pushMessage, i10, i11, i12);
            return;
        }
        int i14 = (i11 + 1) % i12;
        if (i14 == 0) {
            i13++;
        }
        if (RFQ3AA8.eszJ2B0a.eszJ2B0a(i10) == null) {
            Unit unit = Unit.INSTANCE;
        }
        JQAVH.eszJ2B0a.eszJ2B0a(context).osx7Pl0E(p376m7.MY3jR.NOTIFICATION_CAROUSEL_WORKER, p345l7.MY3jR.PARALLEL, new p437o7.MY3jR.C2138MY3jR(PaytmCarouselAutoScrollWorker.class).mTWLV(3L, TimeUnit.SECONDS).rJCQt16(new androidx.work.XbU7b.MY3jR().rjljd6i("notification_id", i10).rjljd6i("current_index", i11).rjljd6i("next_index", i14).rjljd6i("total_images", i12).rjljd6i("current_round", i13).eszJ2B0a()).eszJ2B0a("carousel_auto_" + i10).aXYSYCVY());
    }

    public final void eszJ2B0a(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        JQAVH.eszJ2B0a.eszJ2B0a(context).eLbhX59K("carousel_auto_" + i10);
    }

    public final void zDWsfFRp(Context context, PushMessage pushMessage, int i10, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        eLbhX59K(context, pushMessage, i10, 0, i11, 0);
    }
}
