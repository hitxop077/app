package wodoxfe;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg extends W7Cnq5 {
    public final Object eLbhX59K;

    public GU39Hcg(int i10) {
        super(i10);
        this.eLbhX59K = new Object();
    }

    @Override // wodoxfe.W7Cnq5, wodoxfe.XbU7b
    public Object acquire() {
        Object objAcquire;
        synchronized (this.eLbhX59K) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }

    @Override // wodoxfe.W7Cnq5, wodoxfe.XbU7b
    public boolean eszJ2B0a(Object instance) {
        boolean zEszJ2B0a;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.eLbhX59K) {
            zEszJ2B0a = super.eszJ2B0a(instance);
        }
        return zEszJ2B0a;
    }
}
