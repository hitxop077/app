package wcdvx3jy;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends MY3jR {
    public final XbU7b njNibPNp;

    public GU39Hcg(XbU7b xbU7b) {
        this.njNibPNp = xbU7b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.njNibPNp.clear();
    }

    @Override // wcdvx3jy.MY3jR
    public boolean containsEntry(Map.Entry entry) {
        Object obj = this.njNibPNp.get(entry.getKey());
        if (obj != null) {
            return Intrinsics.areEqual(obj, entry.getValue());
        }
        return entry.getValue() == null && this.njNibPNp.containsKey(entry.getKey());
    }

    @Override // wcdvx3jy.MY3jR
    public boolean eLbhX59K(Map.Entry entry) {
        return this.njNibPNp.remove(entry.getKey(), entry.getValue());
    }

    @Override // kotlin.collections.AbstractMutableSet
    public int getSize() {
        return this.njNibPNp.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new HicDZW(this.njNibPNp);
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Map.Entry entry) {
        throw new UnsupportedOperationException();
    }
}
