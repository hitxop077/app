package Kq;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public final boolean aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final String eszJ2B0a;
    public long zDWsfFRp;

    public MY3jR(String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = name;
        this.aXYSYCVY = z10;
        this.zDWsfFRp = -1L;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void dUI84(long j10) {
        this.zDWsfFRp = j10;
    }

    public final long eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void ivfTYNl(RFQ3AA8 queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 == queue) {
            return;
        }
        if (rfq3aa8 != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.eLbhX59K = queue;
    }

    public abstract long osx7Pl0E();

    public String toString() {
        return this.eszJ2B0a;
    }

    public final RFQ3AA8 zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ MY3jR(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
