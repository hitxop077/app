package androidx.compose.runtime.snapshots;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ extends ItX6BnZf implements Iterator, KMutableIterator {
    public GMtmhHQ(H8UuVVi h8UuVVi, Iterator it2) {
        super(h8UuVVi, it2);
    }

    @Override // java.util.Iterator
    public Object next() {
        Map.Entry entryOZ7qYn = oZ7qYn();
        if (entryOZ7qYn == null) {
            throw new IllegalStateException();
        }
        ivfTYNl();
        return entryOZ7qYn.getKey();
    }
}
