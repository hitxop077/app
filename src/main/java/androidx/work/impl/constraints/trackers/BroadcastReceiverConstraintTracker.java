package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.H8UuVVi;
import k5en3m.AAnYcst;
import kotlin.jvm.internal.Intrinsics;
import v1rhqhyl.N1vNRFSd;
import v1rhqhyl.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker extends W7Cnq5 {
    public final BroadcastReceiver osx7Pl0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastReceiverConstraintTracker(Context context, AAnYcst taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.osx7Pl0E = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.eszJ2B0a.qLLw0g(intent);
            }
        };
    }

    @Override // v1rhqhyl.W7Cnq5
    public void oZ7qYn() {
        H8UuVVi.ivfTYNl().eszJ2B0a(N1vNRFSd.eszJ2B0a, getClass().getSimpleName() + ": registering receiver");
        zDWsfFRp().registerReceiver(this.osx7Pl0E, zPJpxWz());
    }

    public abstract void qLLw0g(Intent intent);

    @Override // v1rhqhyl.W7Cnq5
    public void rjljd6i() {
        H8UuVVi.ivfTYNl().eszJ2B0a(N1vNRFSd.eszJ2B0a, getClass().getSimpleName() + ": unregistering receiver");
        zDWsfFRp().unregisterReceiver(this.osx7Pl0E);
    }

    public abstract IntentFilter zPJpxWz();
}
