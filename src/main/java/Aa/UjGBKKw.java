package Aa;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class UjGBKKw extends DrXCNOo9 {
    final p269io.netty.util.LksRT6 leak;
    private final Bv3FS trackedByteBuf;

    public UjGBKKw(Bv3FS bv3FS, Bv3FS bv3FS2, p269io.netty.util.LksRT6 lksRT6) {
        super(bv3FS);
        this.trackedByteBuf = (Bv3FS) p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS2, "trackedByteBuf");
        this.leak = (p269io.netty.util.LksRT6) p269io.netty.util.internal.VVpVRy.eLbhX59K(lksRT6, "leak");
    }

    public static Bv3FS akPTh9t(Bv3FS bv3FS) {
        if (bv3FS instanceof O0DWnU) {
            do {
                bv3FS = bv3FS.unwrap();
            } while (bv3FS instanceof O0DWnU);
        }
        return bv3FS;
    }

    public final void bzHsCEa() {
        this.leak.aXYSYCVY(this.trackedByteBuf);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS duplicate() {
        return wZvYQ(super.duplicate());
    }

    public final UjGBKKw kOOHmYh(Bv3FS bv3FS, p269io.netty.util.LksRT6 lksRT6) {
        return newLeakAwareByteBuf(bv3FS, bv3FS, lksRT6);
    }

    public UjGBKKw newLeakAwareByteBuf(Bv3FS bv3FS, Bv3FS bv3FS2, p269io.netty.util.LksRT6 lksRT6) {
        return new UjGBKKw(bv3FS, bv3FS2, lksRT6);
    }

    public final Bv3FS oqgjooY(Bv3FS bv3FS) {
        Bv3FS bv3FSAkPTh9t = akPTh9t(bv3FS);
        if (!(bv3FSAkPTh9t instanceof LNd998w)) {
            return wZvYQ(bv3FS);
        }
        ((LNd998w) bv3FSAkPTh9t).pjLCAo(this);
        return kOOHmYh(bv3FS, MY3jR.dNE3s.yxejkub(bv3FS));
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        return order() == byteOrder ? this : wZvYQ(super.order(byteOrder));
    }

    @Override // Aa.DrXCNOo9, p269io.netty.util.JmXmcSi
    public boolean release() {
        if (!super.release()) {
            return false;
        }
        bzHsCEa();
        return true;
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return oqgjooY(super.retainedDuplicate());
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS slice() {
        return wZvYQ(super.slice());
    }

    public final UjGBKKw wZvYQ(Bv3FS bv3FS) {
        return newLeakAwareByteBuf(bv3FS, this.trackedByteBuf, this.leak);
    }

    @Override // Aa.DrXCNOo9, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return wZvYQ(super.slice(i10, i11));
    }

    @Override // Aa.DrXCNOo9, p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        if (!super.release(i10)) {
            return false;
        }
        bzHsCEa();
        return true;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch() {
        return this;
    }

    public UjGBKKw(Bv3FS bv3FS, p269io.netty.util.LksRT6 lksRT6) {
        this(bv3FS, bv3FS, lksRT6);
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch(Object obj) {
        return this;
    }
}
