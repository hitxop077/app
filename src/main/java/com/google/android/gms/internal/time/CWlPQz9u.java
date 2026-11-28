package com.google.android.gms.internal.time;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u extends BroadcastReceiver {
    public final /* synthetic */ wodoxfe.MY3jR eszJ2B0a;

    public CWlPQz9u(BgOcqi bgOcqi, wodoxfe.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AtomicInteger atomicInteger = BgOcqi.ivfTYNl;
        zzq zzqVar = (zzq) yp21t1.RFQ3AA8.aXYSYCVY(intent, "om.google.android.gms.time.TIME_SIGNAL_RESULT", zzq.CREATOR);
        if (zzqVar == null) {
            ((ANdw3bYe) Lx1jI.eszJ2B0a.eLbhX59K()).osx7Pl0E("Intent received=%s contains unexpectedly null time signal", intent);
            return;
        }
        wodoxfe.MY3jR mY3jR = this.eszJ2B0a;
        ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).aXYSYCVY("Intent received=%s containing time signal=%s", intent, zzqVar);
        mY3jR.accept(zzqVar);
    }
}
