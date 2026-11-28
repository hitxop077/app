package wt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements Gyx10a, Iterable {
    public Collection njNibPNp;

    public LNd998w(Collection collection) {
        this.njNibPNp = new ArrayList(collection);
    }

    @Override // wt.Gyx10a
    public Collection getMatches(VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk == null) {
            return new ArrayList(this.njNibPNp);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.njNibPNp) {
            if (vI3TfJlk.match(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return getMatches(null).iterator();
    }
}
