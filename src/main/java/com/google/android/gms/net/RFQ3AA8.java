package com.google.android.gms.net;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.OnFailureListener;
import f5zilcb.Gyx10a;
import f5zilcb.NUIvmoc;
import f5zilcb.VI3TfJlk;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static volatile RFQ3AA8 eLbhX59K;
    public static final Object zDWsfFRp = new Object();
    public final AtomicLong aXYSYCVY = new AtomicLong(-1);
    public final Gyx10a eszJ2B0a;

    public RFQ3AA8(Context context) {
        Gyx10a gyx10aAXYSYCVY = VI3TfJlk.aXYSYCVY(context, NUIvmoc.eszJ2B0a().aXYSYCVY("module:cronet_dynamite").eszJ2B0a());
        Objects.requireNonNull(gyx10aAXYSYCVY);
        this.eszJ2B0a = gyx10aAXYSYCVY;
    }

    public static RFQ3AA8 eszJ2B0a(Context context) {
        if (eLbhX59K == null) {
            synchronized (zDWsfFRp) {
                try {
                    if (eLbhX59K == null) {
                        eLbhX59K = new RFQ3AA8(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eLbhX59K;
    }

    public final synchronized void aXYSYCVY(int i10, int i11, long j10, long j11, int i12) {
        AtomicLong atomicLong = this.aXYSYCVY;
        if (atomicLong.get() != -1 && SystemClock.uptimeMillis() - atomicLong.get() <= 1800000) {
            return;
        }
        this.eszJ2B0a.osx7Pl0E(new TelemetryData(0, Arrays.asList(new MethodInvocation(i10, i11, -1, j10, j11, null, null, 368, i12)))).ivfTYNl(new OnFailureListener() { // from class: com.google.android.gms.net.AAnYcst
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final /* synthetic */ void onFailure(Exception exc) {
                ConnectionResult connectionResultQLLw0g;
                if ((exc instanceof ApiException) && (connectionResultQLLw0g = ((ApiException) exc).getStatus().qLLw0g()) != null && connectionResultQLLw0g.q1ORKN() == 24) {
                    this.eszJ2B0a.aXYSYCVY.set(SystemClock.elapsedRealtime());
                }
            }
        });
    }
}
