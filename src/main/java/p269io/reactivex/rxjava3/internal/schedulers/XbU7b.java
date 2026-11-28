package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b extends Gyx10a {
    public static final GU39Hcg zDWsfFRp = new GU39Hcg("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));
    public final ThreadFactory eLbhX59K;

    public XbU7b() {
        this(zDWsfFRp);
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new W7Cnq5(this.eLbhX59K);
    }

    public XbU7b(ThreadFactory threadFactory) {
        this.eLbhX59K = threadFactory;
    }
}
