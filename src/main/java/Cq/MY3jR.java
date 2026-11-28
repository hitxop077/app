package Cq;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;
import p782zq.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public final Aq.MY3jR eszJ2B0a;

    public MY3jR(Aq.MY3jR persistenceStrategy) {
        Intrinsics.checkNotNullParameter(persistenceStrategy, "persistenceStrategy");
        this.eszJ2B0a = persistenceStrategy;
    }

    public void aXYSYCVY(AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eszJ2B0a.aXYSYCVY(event);
    }

    public abstract void eLbhX59K(Handler handler);

    public final Aq.MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
