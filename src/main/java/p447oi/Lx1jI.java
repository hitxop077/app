package p447oi;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Lx1jI {
    public RecyclerView aXYSYCVY;
    public p418ni.MY3jR eLbhX59K;
    public MY3jR eszJ2B0a;
    public View osx7Pl0E;
    public FrameLayout zDWsfFRp;
    public int ivfTYNl = -1;
    public final RecyclerView.AXWzg4r dUI84 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.AXWzg4r {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            Lx1jI.this.zPJpxWz();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        int aXYSYCVY(int i10);

        boolean eLbhX59K(int i10);
    }

    public static final void qLLw0g(Lx1jI lx1jI) {
        lx1jI.oZ7qYn();
    }

    public static final void uYRSwDm(Lx1jI lx1jI) {
        lx1jI.q1ORKN();
        lx1jI.oZ7qYn();
    }

    public final void dUI84() {
        RecyclerView recyclerView = this.aXYSYCVY;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.removeOnScrollListener(this.dUI84);
        osx7Pl0E();
    }

    public final void ivfTYNl(MY3jR listener, RecyclerView recyclerView, p418ni.MY3jR adapter, View view) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        this.eszJ2B0a = listener;
        this.aXYSYCVY = recyclerView;
        this.eLbhX59K = adapter;
        rjljd6i(view);
        osx7Pl0E();
        zPJpxWz();
    }

    public final void oZ7qYn() {
        RecyclerView recyclerView = this.aXYSYCVY;
        MY3jR mY3jR = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iFindFirstVisibleItemPosition = linearLayoutManager != null ? linearLayoutManager.findFirstVisibleItemPosition() : 0;
        if (iFindFirstVisibleItemPosition == -1) {
            q1ORKN();
            return;
        }
        MY3jR mY3jR2 = this.eszJ2B0a;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            mY3jR2 = null;
        }
        int iAXYSYCVY = mY3jR2.aXYSYCVY(iFindFirstVisibleItemPosition);
        MY3jR mY3jR3 = this.eszJ2B0a;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        } else {
            mY3jR = mY3jR3;
        }
        if (mY3jR.eLbhX59K(iAXYSYCVY)) {
            zDWsfFRp(iAXYSYCVY);
        } else {
            q1ORKN();
        }
    }

    public final void osx7Pl0E() {
        this.osx7Pl0E = null;
        this.ivfTYNl = -1;
        FrameLayout frameLayout = this.zDWsfFRp;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    public final void q1ORKN() {
        if (this.osx7Pl0E != null) {
            FrameLayout frameLayout = this.zDWsfFRp;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            this.osx7Pl0E = null;
            this.ivfTYNl = -1;
        }
    }

    public final void rjljd6i(View view) {
        this.zDWsfFRp = (FrameLayout) view.findViewById(U080F.sticky_header_container);
        RecyclerView recyclerView = this.aXYSYCVY;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(this.dUI84);
    }

    public final void uTIfLNK0() {
        RecyclerView recyclerView = this.aXYSYCVY;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: oi.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.uYRSwDm(this.njNibPNp);
            }
        });
    }

    public final void zDWsfFRp(int i10) {
        if (this.ivfTYNl == i10) {
            return;
        }
        FrameLayout frameLayout = this.zDWsfFRp;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = this.zDWsfFRp;
        if (frameLayout2 != null) {
            p418ni.MY3jR mY3jR = this.eLbhX59K;
            p418ni.MY3jR mY3jR2 = null;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mY3jR = null;
            }
            p418ni.MY3jR mY3jR3 = this.eLbhX59K;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mY3jR3 = null;
            }
            RecyclerView.GMtmhHQ gMtmhHQCreateViewHolder = mY3jR.createViewHolder(frameLayout2, mY3jR3.getItemViewType(i10));
            Intrinsics.checkNotNullExpressionValue(gMtmhHQCreateViewHolder, "createViewHolder(...)");
            p418ni.MY3jR mY3jR4 = this.eLbhX59K;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                mY3jR2 = mY3jR4;
            }
            mY3jR2.zPJpxWz(gMtmhHQCreateViewHolder, i10);
            View itemView = gMtmhHQCreateViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            itemView.setTag(Integer.valueOf(i10));
            frameLayout2.addView(itemView, -1, -2);
            this.osx7Pl0E = itemView;
            this.ivfTYNl = i10;
        }
    }

    public final void zPJpxWz() {
        RecyclerView recyclerView = this.aXYSYCVY;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.post(new Runnable() { // from class: oi.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.qLLw0g(this.njNibPNp);
            }
        });
    }
}
