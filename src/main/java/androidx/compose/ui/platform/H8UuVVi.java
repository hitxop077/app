package androidx.compose.ui.platform;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi implements Comparator {
    public final /* synthetic */ Comparator njNibPNp;

    public H8UuVVi(Comparator comparator) {
        this.njNibPNp = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.njNibPNp.compare(obj, obj2);
        return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((androidx.compose.ui.semantics.SFMiYa) obj).yxejkub()), Integer.valueOf(((androidx.compose.ui.semantics.SFMiYa) obj2).yxejkub()));
    }
}
