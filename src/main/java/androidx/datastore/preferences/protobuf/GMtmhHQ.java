package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GMtmhHQ implements Iterator {
    public Iterator njNibPNp;

    public GMtmhHQ(Iterator it2) {
        this.njNibPNp = it2;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.njNibPNp.next();
        entry.getValue();
        return entry;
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
