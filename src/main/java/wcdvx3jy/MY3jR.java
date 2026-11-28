package wcdvx3jy;

import java.util.Map;
import kotlin.collections.AbstractMutableSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends AbstractMutableSet {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry) obj);
        }
        return false;
    }

    public abstract boolean containsEntry(Map.Entry entry);

    public abstract boolean eLbhX59K(Map.Entry entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            return remove((Map.Entry) obj);
        }
        return false;
    }

    public final boolean contains(Map.Entry entry) {
        if ((entry != null ? entry : null) == null) {
            return false;
        }
        return containsEntry(entry);
    }

    public final boolean remove(Map.Entry entry) {
        if ((entry != null ? entry : null) == null) {
            return false;
        }
        return eLbhX59K(entry);
    }
}
