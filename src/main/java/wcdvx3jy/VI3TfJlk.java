package wcdvx3jy;

import java.util.Iterator;
import kotlin.collections.AbstractSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk extends AbstractSet implements ltl6b3m.LNd998w {
    public final LNd998w njNibPNp;

    public VI3TfJlk(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.njNibPNp.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.njNibPNp.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new Gyx10a(this.njNibPNp.qLLw0g());
    }
}
