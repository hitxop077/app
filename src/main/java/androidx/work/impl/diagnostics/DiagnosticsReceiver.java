package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.H8UuVVi;
import androidx.work.IMpOqqn;
import androidx.work.YcaGN;
import androidx.work.impl.workers.DiagnosticsWorker;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String eszJ2B0a = H8UuVVi.rjljd6i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Requesting diagnostics");
        try {
            YcaGN.uYRSwDm(context).rjljd6i(IMpOqqn.ivfTYNl(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            H8UuVVi.ivfTYNl().zDWsfFRp(eszJ2B0a, pJAFbdR.qOIwgjZL, e10);
        }
    }
}
