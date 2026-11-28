package wcdvx3jy;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa extends AbstractSet implements ltl6b3m.LNd998w {
    public final LNd998w njNibPNp;

    public SFMiYa(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return ivfTYNl((Map.Entry) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.njNibPNp.size();
    }

    @Override // kotlin.collections.AbstractSet, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new U080F(this.njNibPNp.qLLw0g());
    }

    public boolean ivfTYNl(Map.Entry entry) {
        if (entry == null) {
            return false;
        }
        Object obj = this.njNibPNp.get(entry.getKey());
        if (obj != null) {
            return Intrinsics.areEqual(obj, entry.getValue());
        }
        return entry.getValue() == null && this.njNibPNp.containsKey(entry.getKey());
    }
}
