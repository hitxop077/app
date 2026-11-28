package wcdvx3jy;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements Iterator, KMutableIterator {
    public final W7Cnq5 njNibPNp;

    public HicDZW(XbU7b xbU7b) {
        JmXmcSi[] jmXmcSiArr = new JmXmcSi[8];
        for (int i10 = 0; i10 < 8; i10++) {
            jmXmcSiArr[i10] = new LksRT6(this);
        }
        this.njNibPNp = new W7Cnq5(xbU7b, jmXmcSiArr);
    }

    public final void eLbhX59K(Object obj, Object obj2) {
        this.njNibPNp.q1ORKN(obj, obj2);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        return (Map.Entry) this.njNibPNp.next();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.njNibPNp.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.njNibPNp.remove();
    }
}
