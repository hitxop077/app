package androidx.compose.runtime.snapshots;

import java.util.Set;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 implements Set, KMutableSet {
    public final H8UuVVi njNibPNp;

    public O5Z56VT6(H8UuVVi h8UuVVi) {
        this.njNibPNp = h8UuVVi;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.njNibPNp.clear();
    }

    public final H8UuVVi eLbhX59K() {
        return this.njNibPNp;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.njNibPNp.isEmpty();
    }

    public int ivfTYNl() {
        return this.njNibPNp.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return ivfTYNl();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return CollectionToArray.toArray(this, objArr);
    }
}
