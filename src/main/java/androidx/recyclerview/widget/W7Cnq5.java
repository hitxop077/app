package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends RecyclerView.GU39Hcg {
    public final GU39Hcg njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eLbhX59K = new MY3jR(true, EnumC0684MY3jR.NO_STABLE_IDS);
        public final EnumC0684MY3jR aXYSYCVY;
        public final boolean eszJ2B0a;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public enum EnumC0684MY3jR {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        public MY3jR(boolean z10, EnumC0684MY3jR enumC0684MY3jR) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = enumC0684MY3jR;
        }
    }

    public W7Cnq5(RecyclerView.GU39Hcg... gU39HcgArr) {
        this(MY3jR.eLbhX59K, gU39HcgArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int findRelativeAdapterPositionIn(RecyclerView.GU39Hcg gU39Hcg, RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        return this.njNibPNp.mTWLV(gU39Hcg, gMtmhHQ, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.rJCQt16();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return this.njNibPNp.uYRSwDm(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.njNibPNp.yxejkub(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.njNibPNp.bsO5Vo(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        this.njNibPNp.sMxPLer(gMtmhHQ, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return this.njNibPNp.c1pvtY(viewGroup, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.njNibPNp.eImdmIyv(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public boolean onFailedToRecycleView(RecyclerView.GMtmhHQ gMtmhHQ) {
        return this.njNibPNp.mK94T(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(RecyclerView.GMtmhHQ gMtmhHQ) {
        this.njNibPNp.eTQUrp(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewDetachedFromWindow(RecyclerView.GMtmhHQ gMtmhHQ) {
        this.njNibPNp.nyeBEo(gMtmhHQ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewRecycled(RecyclerView.GMtmhHQ gMtmhHQ) {
        this.njNibPNp.wtGiK9b(gMtmhHQ);
    }

    public boolean rjljd6i(RecyclerView.GU39Hcg gU39Hcg) {
        return this.njNibPNp.oZ7qYn(gU39Hcg);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void setStateRestorationPolicy(RecyclerView.GU39Hcg.MY3jR mY3jR) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }

    public void zPJpxWz(RecyclerView.GU39Hcg.MY3jR mY3jR) {
        super.setStateRestorationPolicy(mY3jR);
    }

    public W7Cnq5(MY3jR mY3jR, RecyclerView.GU39Hcg... gU39HcgArr) {
        this(mY3jR, Arrays.asList(gU39HcgArr));
    }

    public W7Cnq5(List list) {
        this(MY3jR.eLbhX59K, list);
    }

    public W7Cnq5(MY3jR mY3jR, List list) {
        this.njNibPNp = new GU39Hcg(this, mY3jR);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            rjljd6i((RecyclerView.GU39Hcg) it2.next());
        }
        super.setHasStableIds(this.njNibPNp.rtsRj());
    }
}
