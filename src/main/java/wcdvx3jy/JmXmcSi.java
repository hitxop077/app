package wcdvx3jy;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi implements Iterator, KMappedMarker {
    public int gmzPK;
    public Object[] njNibPNp = AXWzg4r.ivfTYNl.eszJ2B0a().mTWLV();
    public int vo5p9AUA;

    public final boolean dUI84() {
        return this.gmzPK < this.vo5p9AUA;
    }

    public final AXWzg4r eLbhX59K() {
        bb5cu.MY3jR.eszJ2B0a(oZ7qYn());
        Object obj = this.njNibPNp[this.gmzPK];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (AXWzg4r) obj;
    }

    public final Object eszJ2B0a() {
        bb5cu.MY3jR.eszJ2B0a(dUI84());
        return this.njNibPNp[this.gmzPK];
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return dUI84();
    }

    public final Object[] ivfTYNl() {
        return this.njNibPNp;
    }

    public final boolean oZ7qYn() {
        bb5cu.MY3jR.eszJ2B0a(this.gmzPK >= this.vo5p9AUA);
        return this.gmzPK < this.njNibPNp.length;
    }

    public final int osx7Pl0E() {
        return this.gmzPK;
    }

    public final void q1ORKN(Object[] objArr, int i10, int i11) {
        this.njNibPNp = objArr;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
    }

    public final void qLLw0g(Object[] objArr, int i10) {
        q1ORKN(objArr, i10, 0);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void rjljd6i() {
        bb5cu.MY3jR.eszJ2B0a(dUI84());
        this.gmzPK += 2;
    }

    public final void uTIfLNK0(int i10) {
        this.gmzPK = i10;
    }

    public final void zPJpxWz() {
        bb5cu.MY3jR.eszJ2B0a(oZ7qYn());
        this.gmzPK++;
    }
}
