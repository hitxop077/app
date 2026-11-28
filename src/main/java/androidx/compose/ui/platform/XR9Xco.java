package androidx.compose.ui.platform;

import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco implements Comparator {
    public final /* synthetic */ Comparator njNibPNp;
    public final /* synthetic */ Comparator vo5p9AUA;

    public XR9Xco(Comparator comparator, Comparator comparator2) {
        this.njNibPNp = comparator;
        this.vo5p9AUA = comparator2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.njNibPNp.compare(obj, obj2);
        return iCompare != 0 ? iCompare : this.vo5p9AUA.compare(((androidx.compose.ui.semantics.SFMiYa) obj).rJCQt16(), ((androidx.compose.ui.semantics.SFMiYa) obj2).rJCQt16());
    }
}
