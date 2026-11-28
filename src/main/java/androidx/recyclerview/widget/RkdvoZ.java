package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ extends RecyclerView.NUIvmoc {
    static final float MILLISECONDS_PER_INCH = 100.0f;
    private Scroller mGravityScroller;
    RecyclerView mRecyclerView;
    private final RecyclerView.AXWzg4r mScrollListener = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends U080F {
        public AAnYcst(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return RkdvoZ.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.U080F, androidx.recyclerview.widget.RecyclerView.RkdvoZ
        public void onTargetFound(View view, RecyclerView.IMpOqqn iMpOqqn, RecyclerView.RkdvoZ.MY3jR mY3jR) {
            RkdvoZ rkdvoZ = RkdvoZ.this;
            RecyclerView recyclerView = rkdvoZ.mRecyclerView;
            if (recyclerView == null) {
                return;
            }
            int[] iArrCalculateDistanceToFinalSnap = rkdvoZ.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
            int i10 = iArrCalculateDistanceToFinalSnap[0];
            int i11 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iCalculateTimeForDeceleration > 0) {
                mY3jR.zDWsfFRp(i10, i11, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.AXWzg4r {
        public boolean eszJ2B0a = false;

        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0 && this.eszJ2B0a) {
                this.eszJ2B0a = false;
                RkdvoZ.this.snapToTargetExistingView();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.eszJ2B0a = true;
        }
    }

    public final void aXYSYCVY() {
        if (this.mRecyclerView.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.mRecyclerView.addOnScrollListener(this.mScrollListener);
        this.mRecyclerView.setOnFlingListener(this);
    }

    public void attachToRecyclerView(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            eszJ2B0a();
        }
        this.mRecyclerView = recyclerView;
        if (recyclerView != null) {
            aXYSYCVY();
            this.mGravityScroller = new Scroller(this.mRecyclerView.getContext(), new DecelerateInterpolator());
            snapToTargetExistingView();
        }
    }

    public abstract int[] calculateDistanceToFinalSnap(RecyclerView.VI3TfJlk vI3TfJlk, View view);

    public int[] calculateScrollDistance(int i10, int i11) {
        this.mGravityScroller.fling(0, 0, i10, i11, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
        return new int[]{this.mGravityScroller.getFinalX(), this.mGravityScroller.getFinalY()};
    }

    public RecyclerView.RkdvoZ createScroller(RecyclerView.VI3TfJlk vI3TfJlk) {
        return createSnapScroller(vI3TfJlk);
    }

    @Deprecated
    public U080F createSnapScroller(RecyclerView.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk instanceof RecyclerView.RkdvoZ.AAnYcst) {
            return new AAnYcst(this.mRecyclerView.getContext());
        }
        return null;
    }

    public final boolean eLbhX59K(RecyclerView.VI3TfJlk vI3TfJlk, int i10, int i11) {
        RecyclerView.RkdvoZ rkdvoZCreateScroller;
        int iFindTargetSnapPosition;
        if (!(vI3TfJlk instanceof RecyclerView.RkdvoZ.AAnYcst) || (rkdvoZCreateScroller = createScroller(vI3TfJlk)) == null || (iFindTargetSnapPosition = findTargetSnapPosition(vI3TfJlk, i10, i11)) == -1) {
            return false;
        }
        rkdvoZCreateScroller.setTargetPosition(iFindTargetSnapPosition);
        vI3TfJlk.startSmoothScroll(rkdvoZCreateScroller);
        return true;
    }

    public final void eszJ2B0a() {
        this.mRecyclerView.removeOnScrollListener(this.mScrollListener);
        this.mRecyclerView.setOnFlingListener(null);
    }

    public abstract View findSnapView(RecyclerView.VI3TfJlk vI3TfJlk);

    public abstract int findTargetSnapPosition(RecyclerView.VI3TfJlk vI3TfJlk, int i10, int i11);

    @Override // androidx.recyclerview.widget.RecyclerView.NUIvmoc
    public boolean onFling(int i10, int i11) {
        RecyclerView.VI3TfJlk layoutManager = this.mRecyclerView.getLayoutManager();
        if (layoutManager == null || this.mRecyclerView.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.mRecyclerView.getMinFlingVelocity();
        return (Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && eLbhX59K(layoutManager, i10, i11);
    }

    public void snapToTargetExistingView() {
        RecyclerView.VI3TfJlk layoutManager;
        View viewFindSnapView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewFindSnapView = findSnapView(layoutManager)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewFindSnapView);
        int i10 = iArrCalculateDistanceToFinalSnap[0];
        if (i10 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.mRecyclerView.smoothScrollBy(i10, iArrCalculateDistanceToFinalSnap[1]);
    }
}
