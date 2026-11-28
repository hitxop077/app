package androidx.paging;

import java.util.List;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco extends AbstractList {
    public final List gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;

    public XR9Xco(int i10, int i11, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = items;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 >= 0 && i10 < this.njNibPNp) {
            return null;
        }
        int i11 = this.njNibPNp;
        if (i10 < this.gmzPK.size() + i11 && i11 <= i10) {
            return this.gmzPK.get(i10 - this.njNibPNp);
        }
        int size = this.njNibPNp + this.gmzPK.size();
        if (i10 < size() && size <= i10) {
            return null;
        }
        throw new IndexOutOfBoundsException("Illegal attempt to access index " + i10 + " in ItemSnapshotList of size " + size());
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.njNibPNp + this.gmzPK.size() + this.vo5p9AUA;
    }

    public final List ivfTYNl() {
        return this.gmzPK;
    }
}
