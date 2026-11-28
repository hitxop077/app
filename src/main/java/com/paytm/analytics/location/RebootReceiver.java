package com.paytm.analytics.location;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.paytm.analytics.location.RebootReceiver;
import com.paytm.paicommon.HicDZW;
import com.paytm.paicommon.JmXmcSi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p096d2.MY3jR;
import p282j6.Bv3FS;
import p466p6.LNd998w;
import p466p6.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/paytm/analytics/location/RebootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "paytmanalytics_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RebootReceiver extends BroadcastReceiver {
    public static final void aXYSYCVY(HicDZW hicDZW, Context context) {
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("Device is Rebooted", new Object[0]);
        if (hicDZW.pXVfQS()) {
            RFQ3AA8 rfq3aa8AXYSYCVY = hicDZW.kOOHmYh().eLbhX59K().aXYSYCVY();
            if (rfq3aa8AXYSYCVY != null ? Intrinsics.areEqual(rfq3aa8AXYSYCVY.getIsLocationEnable(), Boolean.TRUE) : false) {
                MY3jR mY3jR2 = MY3jR.eszJ2B0a;
                if (mY3jR2.aXYSYCVY(context)) {
                    if (!mY3jR2.eszJ2B0a(context)) {
                        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("Rebooted - no bg permission so stopping any Location Job ", new Object[0]);
                        hicDZW.yiLiUsMh().eszJ2B0a();
                        return;
                    }
                    Boolean isLocationOnForegroundOnly = hicDZW.kOOHmYh().eLbhX59K().aXYSYCVY().getIsLocationOnForegroundOnly();
                    if (isLocationOnForegroundOnly != null ? isLocationOnForegroundOnly.booleanValue() : false) {
                        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("Rebooted - isLocationOnForegroundOnly is false so not running any location job", new Object[0]);
                        return;
                    } else {
                        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("Rebooted - Starting Location Job from RebootReceiver", new Object[0]);
                        hicDZW.yiLiUsMh().rjljd6i();
                        return;
                    }
                }
            }
        }
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("Location is disabled", new Object[0]);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        final HicDZW hicDZWOsx7Pl0E = Bv3FS.eszJ2B0a.osx7Pl0E(LNd998w.MY3jR.SIGNAL);
        if (hicDZWOsx7Pl0E == null) {
            return;
        }
        JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: d2.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RebootReceiver.aXYSYCVY(hicDZWOsx7Pl0E, context);
            }
        });
    }
}
