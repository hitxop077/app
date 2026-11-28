package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bcbyb2.Qq2TyU2J;
import bcbyb2.RwTuuqnz;
import com.google.android.gms.internal.measurement.LIN30P;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzr extends BroadcastReceiver {
    public final RwTuuqnz eszJ2B0a;

    public zzr(RwTuuqnz rwTuuqnz) {
        this.eszJ2B0a = rwTuuqnz;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.eszJ2B0a.dUI84().d3penA().eszJ2B0a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.eszJ2B0a.dUI84().d3penA().eszJ2B0a("App receiver called with null action");
            return;
        }
        if (!action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            this.eszJ2B0a.dUI84().d3penA().eszJ2B0a("App receiver called with unknown action");
            return;
        }
        final RwTuuqnz rwTuuqnz = this.eszJ2B0a;
        if (LIN30P.eszJ2B0a() && rwTuuqnz.c1pvtY().egsKh(null, Qq2TyU2J.pfHToxF)) {
            rwTuuqnz.dUI84().ceTXybVl().eszJ2B0a("App receiver notified triggers are available");
            rwTuuqnz.qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.XVyQ5
                @Override // java.lang.Runnable
                public final void run() {
                    RwTuuqnz rwTuuqnz2 = rwTuuqnz;
                    if (!rwTuuqnz2.d3penA().rxiMtKDl()) {
                        rwTuuqnz2.dUI84().d3penA().eszJ2B0a("registerTrigger called but app not eligible");
                        return;
                    }
                    final QFe8e qFe8eFk0tr = rwTuuqnz2.fk0tr();
                    Objects.requireNonNull(qFe8eFk0tr);
                    new Thread(new Runnable() { // from class: bcbyb2.R8q743X
                        @Override // java.lang.Runnable
                        public final void run() {
                            qFe8eFk0tr.nZaGFW();
                        }
                    }).start();
                }
            });
        }
    }
}
