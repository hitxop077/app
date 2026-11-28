package p269io.netty.resolver.dns;

import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QLaNltKD extends Lx1jI {
    public static final AtomicIntegerFieldUpdater zDWsfFRp = AtomicIntegerFieldUpdater.newUpdater(QLaNltKD.class, "eLbhX59K");
    public volatile int eLbhX59K;

    public QLaNltKD(List list) {
        super("rotational", list);
    }

    @Override // p269io.netty.resolver.dns.ZKBAd
    public AliKj1I dUI84() {
        int i10;
        int i11;
        do {
            i10 = this.eLbhX59K;
            i11 = i10 + 1;
            if (i11 >= this.eszJ2B0a.size()) {
                i11 = 0;
            }
        } while (!zDWsfFRp.compareAndSet(this, i10, i11));
        return new YcaGN(this.eszJ2B0a, i10);
    }
}
