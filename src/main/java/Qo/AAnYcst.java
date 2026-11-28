package Qo;

import androidx.recyclerview.widget.JQAVH;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst extends JQAVH.AAnYcst {
    public final List aXYSYCVY;
    public final List eszJ2B0a;

    public AAnYcst(List oldList, List newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.eszJ2B0a = oldList;
        this.aXYSYCVY = newList;
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areContentsTheSame(int i10, int i11) {
        return Intrinsics.areEqual(((MY3jR) this.eszJ2B0a.get(i10)).eszJ2B0a(), ((MY3jR) this.eszJ2B0a.get(i10)).eszJ2B0a());
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public boolean areItemsTheSame(int i10, int i11) {
        return ((MY3jR) this.eszJ2B0a.get(i10)).hashCode() == ((MY3jR) this.aXYSYCVY.get(i11)).hashCode();
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public Object getChangePayload(int i10, int i11) {
        return super.getChangePayload(i10, i11);
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getNewListSize() {
        return this.aXYSYCVY.size();
    }

    @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
    public int getOldListSize() {
        return this.eszJ2B0a.size();
    }
}
