package net.one97.paytm.vipcashback.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AAnYcst extends RecyclerView.GU39Hcg {
    public boolean dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public final RecyclerView njNibPNp;
    public final int pz7TsV;
    public RecyclerView.AXWzg4r vo5p9AUA;
    public Function0 vskcqLTQ;
    public int xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.adapter.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C2085AAnYcst extends RecyclerView.GMtmhHQ {
        public LottieAnimationView njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2085AAnYcst(AAnYcst aAnYcst, View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.vo5p9AUA = aAnYcst;
            this.njNibPNp = (LottieAnimationView) v10.findViewById(Mp.W7Cnq5.loader);
        }

        public final LottieAnimationView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.AXWzg4r {
        public final /* synthetic */ LinearLayoutManager aXYSYCVY;

        public MY3jR(LinearLayoutManager linearLayoutManager) {
            this.aXYSYCVY = linearLayoutManager;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i10 > 0 || i11 > 0) {
                AAnYcst.this.xINpNt2d = this.aXYSYCVY.getItemCount();
                AAnYcst.this.zYD7SXW6 = this.aXYSYCVY.findLastVisibleItemPosition();
                if (AAnYcst.this.bsO5Vo() || AAnYcst.this.xINpNt2d > AAnYcst.this.zYD7SXW6 + AAnYcst.this.rtsRj()) {
                    return;
                }
                AAnYcst.this.eImdmIyv(true);
                Function0 function0 = AAnYcst.this.vskcqLTQ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public AAnYcst(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.njNibPNp = recyclerView;
        this.gmzPK = 5;
        this.pz7TsV = -1;
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            this.vo5p9AUA = new MY3jR((LinearLayoutManager) layoutManager);
        }
    }

    public static /* synthetic */ void n84TFkA9(AAnYcst aAnYcst, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideLoading");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        aAnYcst.oyaOvpOs(z10);
    }

    public final boolean bsO5Vo() {
        return this.fdmP9GD;
    }

    public abstract RecyclerView.GMtmhHQ c1pvtY(ViewGroup viewGroup, int i10);

    public final void eImdmIyv(boolean z10) {
        this.fdmP9GD = z10;
    }

    public final void eTQUrp(int i10) {
        this.gmzPK = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final int getItemCount() {
        return !this.dNE3s ? mTWLV() : mTWLV() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final int getItemViewType(int i10) {
        return mTWLV() == i10 ? this.pz7TsV : rJCQt16(i10);
    }

    public int jAM6dcNA() {
        return Kc.RFQ3AA8.white;
    }

    public final void mK94T(Function0 function0) {
        this.vskcqLTQ = function0;
        if (function0 == null) {
            RecyclerView.AXWzg4r aXWzg4r = this.vo5p9AUA;
            if (aXWzg4r != null) {
                this.njNibPNp.removeOnScrollListener(aXWzg4r);
                return;
            }
            return;
        }
        RecyclerView.AXWzg4r aXWzg4r2 = this.vo5p9AUA;
        if (aXWzg4r2 != null) {
            this.njNibPNp.addOnScrollListener(aXWzg4r2);
        }
    }

    public abstract int mTWLV();

    public final void nyeBEo() {
        this.dNE3s = true;
        notifyItemInserted(getItemCount() + 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C2085AAnYcst) {
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(((C2085AAnYcst) holder).n84TFkA9());
        } else {
            sMxPLer(holder, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i10 != this.pz7TsV) {
            return c1pvtY(viewGroup, i10);
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(Mp.GU39Hcg.progressbar_item, viewGroup, false);
        ((RelativeLayout) viewInflate.findViewById(Mp.W7Cnq5.main_content)).setBackgroundColor(viewInflate.getContext().getResources().getColor(jAM6dcNA()));
        if (this.njNibPNp.getLayoutManager() instanceof LinearLayoutManager) {
            RecyclerView.VI3TfJlk layoutManager = this.njNibPNp.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).getOrientation() == 0) {
                viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
                LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(Mp.W7Cnq5.loader);
                ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(13, -1);
                lottieAnimationView.setLayoutParams(layoutParams2);
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        return new C2085AAnYcst(this, viewInflate);
    }

    public final void oyaOvpOs(boolean z10) {
        this.dNE3s = false;
        this.fdmP9GD = z10;
        notifyItemRemoved(getItemCount());
    }

    public abstract int rJCQt16(int i10);

    public final int rtsRj() {
        return this.gmzPK;
    }

    public abstract void sMxPLer(RecyclerView.GMtmhHQ gMtmhHQ, int i10);
}
