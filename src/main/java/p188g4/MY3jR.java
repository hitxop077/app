package p188g4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends RecyclerView.GU39Hcg {

    /* JADX INFO: renamed from: g4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C1376MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1376MY3jR(MY3jR mY3jR, View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp = mY3jR;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(VVpVRy.mte_row_space_0_dp, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C1376MY3jR(this, viewInflate);
    }
}
