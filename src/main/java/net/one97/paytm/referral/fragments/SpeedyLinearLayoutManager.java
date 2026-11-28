package net.one97.paytm.referral.fragments;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.U080F;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/referral/fragments/SpeedyLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "", "orientation", "", "reverseLayout", "<init>", "(Landroid/content/Context;IZ)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "position", "", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;I)V", "", "njNibPNp", "F", "yiLiUsMh", "()F", "gOqrBax", "(F)V", "MILLISECONDS_PER_INCH", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeedyLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public float MILLISECONDS_PER_INCH;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        public MY3jR(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            return SpeedyLinearLayoutManager.this.getMILLISECONDS_PER_INCH() / displayMetrics.densityDpi;
        }
    }

    public SpeedyLinearLayoutManager(Context context, int i10, boolean z10) {
        super(context, i10, z10);
        this.MILLISECONDS_PER_INCH = 10.0f;
    }

    public final void gOqrBax(float f10) {
        this.MILLISECONDS_PER_INCH = f10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.IMpOqqn state, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        MY3jR mY3jR = new MY3jR(recyclerView.getContext());
        mY3jR.setTargetPosition(position);
        startSmoothScroll(mY3jR);
    }

    /* JADX INFO: renamed from: yiLiUsMh, reason: from getter */
    public final float getMILLISECONDS_PER_INCH() {
        return this.MILLISECONDS_PER_INCH;
    }
}
