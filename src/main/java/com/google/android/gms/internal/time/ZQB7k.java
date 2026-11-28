package com.google.android.gms.internal.time;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZQB7k {
    public final AtomicLong aXYSYCVY = new AtomicLong(-1);
    public final f5zilcb.Gyx10a eszJ2B0a;

    public ZQB7k(Context context, String str) {
        this.eszJ2B0a = f5zilcb.VI3TfJlk.aXYSYCVY(context, f5zilcb.NUIvmoc.eszJ2B0a().aXYSYCVY("trusted_time").eszJ2B0a());
    }

    public static /* synthetic */ void aXYSYCVY(ZQB7k zQB7k, long j10, Exception exc) {
        ConnectionResult connectionResultQLLw0g;
        if ((exc instanceof ApiException) && (connectionResultQLLw0g = ((ApiException) exc).getStatus().qLLw0g()) != null && connectionResultQLLw0g.q1ORKN() == 24) {
            zQB7k.aXYSYCVY.set(j10);
        }
    }

    public static ZQB7k eszJ2B0a(Context context) {
        return new ZQB7k(context, "trusted_time");
    }

    public final synchronized void eLbhX59K(int i10, int i11, long j10, long j11, int i12) {
        AtomicLong atomicLong = this.aXYSYCVY;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() == -1 || jElapsedRealtime - this.aXYSYCVY.get() > TimeUnit.MINUTES.toMillis(30L)) {
            f5zilcb.Gyx10a gyx10a = this.eszJ2B0a;
            if (gyx10a != null) {
                gyx10a.osx7Pl0E(new TelemetryData(0, Arrays.asList(new MethodInvocation(i10, i11, 0, j10, j11, null, null, 0, i12)))).ivfTYNl(new OnFailureListener() { // from class: com.google.android.gms.internal.time.ZTkvew3
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        ZQB7k.aXYSYCVY(this.eszJ2B0a, jElapsedRealtime, exc);
                    }
                });
            }
        }
    }
}
