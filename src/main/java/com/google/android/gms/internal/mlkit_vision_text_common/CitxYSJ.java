package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CitxYSJ {
    public final AtomicLong aXYSYCVY = new AtomicLong(-1);
    public final f5zilcb.Gyx10a eszJ2B0a;

    public CitxYSJ(Context context, String str) {
        this.eszJ2B0a = f5zilcb.VI3TfJlk.aXYSYCVY(context, f5zilcb.NUIvmoc.eszJ2B0a().aXYSYCVY("mlkit:vision").eszJ2B0a());
    }

    public static CitxYSJ eszJ2B0a(Context context) {
        return new CitxYSJ(context, "mlkit:vision");
    }

    public final /* synthetic */ void aXYSYCVY(long j10, Exception exc) {
        this.aXYSYCVY.set(j10);
    }

    public final synchronized void eLbhX59K(int i10, int i11, long j10, long j11) {
        AtomicLong atomicLong = this.aXYSYCVY;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.aXYSYCVY.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.eszJ2B0a.osx7Pl0E(new TelemetryData(0, Arrays.asList(new MethodInvocation(i10, i11, 0, j10, j11, null, null, 0, -1)))).ivfTYNl(new OnFailureListener() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.TnIq6a
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.eszJ2B0a.aXYSYCVY(jElapsedRealtime, exc);
            }
        });
    }
}
