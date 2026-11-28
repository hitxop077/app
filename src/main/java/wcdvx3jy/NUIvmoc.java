package wcdvx3jy;

import java.util.Iterator;
import kotlin.collections.AbstractCollection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc extends AbstractCollection implements ltl6b3m.AAnYcst {
    public final LNd998w njNibPNp;

    public NUIvmoc(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.njNibPNp.containsValue(obj);
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.njNibPNp.size();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new O5Z56VT6(this.njNibPNp.qLLw0g());
    }
}
