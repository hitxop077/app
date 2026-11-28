package androidx.compose.runtime;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 implements Iterator, KMappedMarker {
    public int gmzPK;
    public final Xad7syi njNibPNp;
    public final int vo5p9AUA;
    public final int zYD7SXW6;

    public Kuh1mAB7(Xad7syi xad7syi, int i10, int i11) {
        this.njNibPNp = xad7syi;
        this.vo5p9AUA = i11;
        this.gmzPK = i10;
        this.zYD7SXW6 = xad7syi.ydGaB1bU();
        if (xad7syi.aNB31q()) {
            throw new ConcurrentModificationException();
        }
    }

    public final void eLbhX59K() {
        if (this.njNibPNp.ydGaB1bU() != this.zYD7SXW6) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ejcerpj.AAnYcst next() {
        eLbhX59K();
        int i10 = this.gmzPK;
        this.gmzPK = DuA2vx.ceTXybVl(this.njNibPNp.egsKh(), i10) + i10;
        return new MHwrO(this.njNibPNp, i10, this.zYD7SXW6);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.gmzPK < this.vo5p9AUA;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
