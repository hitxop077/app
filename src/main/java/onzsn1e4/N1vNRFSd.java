package onzsn1e4;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd extends LNd998w {
    public final ReentrantLock dUI84;
    public final Map oZ7qYn;
    public final Map rjljd6i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(WindowLayoutComponent component, androidx.window.core.LNd998w adapter) {
        super(component, adapter);
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.dUI84 = new ReentrantLock();
        this.oZ7qYn = new LinkedHashMap();
        this.rjljd6i = new LinkedHashMap();
    }

    @Override // onzsn1e4.LNd998w, j55dy3h5.MY3jR
    public void aXYSYCVY(wodoxfe.MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            Context context = (Context) this.rjljd6i.get(callback);
            if (context == null) {
                return;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) this.oZ7qYn.get(context);
            if (gU39Hcg == null) {
                return;
            }
            gU39Hcg.zDWsfFRp(callback);
            this.rjljd6i.remove(callback);
            if (gU39Hcg.eLbhX59K()) {
                this.oZ7qYn.remove(context);
                eLbhX59K().removeWindowLayoutInfoListener(gU39Hcg);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // onzsn1e4.LNd998w, j55dy3h5.MY3jR
    public void eszJ2B0a(Context context, Executor executor, wodoxfe.MY3jR callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            GU39Hcg gU39Hcg = (GU39Hcg) this.oZ7qYn.get(context);
            if (gU39Hcg != null) {
                gU39Hcg.aXYSYCVY(callback);
                this.rjljd6i.put(callback, context);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                GU39Hcg gU39Hcg2 = new GU39Hcg(context);
                this.oZ7qYn.put(context, gU39Hcg2);
                this.rjljd6i.put(callback, context);
                gU39Hcg2.aXYSYCVY(callback);
                eLbhX59K().addWindowLayoutInfoListener(context, gU39Hcg2);
            }
            Unit unit2 = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
