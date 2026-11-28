package net.one97.paytm.home_refresh;

import Ah.AAnYcst;
import Ah.RFQ3AA8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010\"J\u001d\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u000e¢\u0006\u0004\b-\u0010\u0012J\r\u0010.\u001a\u00020\u000e¢\u0006\u0004\b.\u0010\u0012J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0017¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0014¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002022\u0006\u00105\u001a\u000202H\u0014¢\u0006\u0004\b6\u00107J\u0017\u00106\u001a\u0002022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00108J\u000f\u00109\u001a\u00020\u000eH\u0002¢\u0006\u0004\b9\u0010\u0012J\u000f\u0010:\u001a\u00020\u000eH\u0002¢\u0006\u0004\b:\u0010\u0012J\u000f\u0010;\u001a\u00020\u000eH\u0002¢\u0006\u0004\b;\u0010\u0012J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020%H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\u000e2\b\b\u0002\u0010?\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010AJ#\u0010C\u001a\u00020\u000e2\b\b\u0002\u0010?\u001a\u00020\t2\b\b\u0002\u0010B\u001a\u00020\u0017H\u0002¢\u0006\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010TR\u0016\u0010[\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010QR\u0016\u0010]\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010TR\u0016\u0010_\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010Q¨\u0006`"}, d2 = {"Lnet/one97/paytm/home_refresh/HomeSwipeRefreshLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LAh/AAnYcst;", "listener", "", "setListener", "(LAh/AAnYcst;)V", "onFinishInflate", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", GAUtil.EVENT, "onTouchEvent", "", "dp", "aXYSYCVY", "(FLandroid/content/Context;)I", "LAh/MY3jR;", "refreshListener", "setOnRefreshListener", "(LAh/MY3jR;)V", "setSuccess", "setCancelled", "can", "setCanRefresh", "(Z)V", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "p", "generateLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "dUI84", "zDWsfFRp", "eszJ2B0a", "diffY", "eLbhX59K", "(F)I", "diff", "ivfTYNl", "(I)V", "isAnimate", "osx7Pl0E", "(IZ)V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "mTargetView", "LAh/RFQ3AA8;", "vo5p9AUA", "LAh/RFQ3AA8;", "homeRefreshState", "gmzPK", "Z", "canRefresh", "zYD7SXW6", "F", "rawY", "xINpNt2d", "I", "oldHeight", "fdmP9GD", "widthRatio", "vskcqLTQ", "heightRatio", "pz7TsV", "heightMultiplier", "dNE3s", "targetViewWidth", "i2VlO", "refreshingViewHeight", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeSwipeRefreshLayout extends ViewGroup {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int targetViewWidth;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int widthRatio;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean canRefresh;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float refreshingViewHeight;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mTargetView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public float heightMultiplier;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 homeRefreshState;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int heightRatio;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int oldHeight;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public float rawY;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.DOWNPULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RFQ3AA8.REFRESHING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public HomeSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public final int aXYSYCVY(float dp2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) (dp2 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final void dUI84() {
        int i10 = this.targetViewWidth;
        if (i10 > 0) {
            this.oldHeight = (int) (((i10 * this.heightRatio) / this.widthRatio) * this.heightMultiplier);
        }
    }

    public final int eLbhX59K(float diffY) {
        return (int) diffY;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p10) {
        Intrinsics.checkNotNullParameter(p10, "p");
        return new ViewGroup.MarginLayoutParams(p10);
    }

    public final void ivfTYNl(int diff) {
        if (this.mTargetView == null) {
            return;
        }
        if (diff == 0 && this.homeRefreshState == RFQ3AA8.REFRESHING) {
            return;
        }
        osx7Pl0E(diff, false);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        View childAt;
        super.onFinishInflate();
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i10 = 0;
            while (true) {
                childAt = getChildAt(i10);
                if ((childAt instanceof CoordinatorLayout) || (childAt instanceof RecyclerView)) {
                    break;
                } else if (i10 == childCount) {
                    return;
                } else {
                    i10++;
                }
            }
            this.mTargetView = childAt;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.canRefresh) {
            return super.onInterceptTouchEvent(ev);
        }
        int action = ev.getAction();
        if (action == 0) {
            this.rawY = ev.getRawY();
        } else if (action == 2) {
            return ev.getRawY() - this.rawY > 10.0f;
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        View view = this.mTargetView;
        if (view != null) {
            view.layout(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        View view = this.mTargetView;
        if (view != null) {
            measureChildWithMargins(view, widthMeasureSpec, 0, heightMeasureSpec, 0);
            this.targetViewWidth = view.getMeasuredWidth();
            dUI84();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int iELbhX59K;
        int i10;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.canRefresh) {
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action == 0) {
            this.rawY = event.getRawY();
            return true;
        }
        if (action == 1) {
            iELbhX59K = eLbhX59K(Math.abs(event.getRawY() - this.rawY));
            i10 = MY3jR.eszJ2B0a[this.homeRefreshState.ordinal()];
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (iELbhX59K > ((double) this.oldHeight) * 0.6d) {
                zDWsfFRp();
            } else {
                this.homeRefreshState = RFQ3AA8.DEFAULT;
                ivfTYNl(0);
                eszJ2B0a();
            }
        } else if (action == 2) {
            float rawY = event.getRawY() - this.rawY;
            int iELbhX59K2 = eLbhX59K(rawY);
            if (iELbhX59K2 > this.oldHeight) {
                return super.onTouchEvent(event);
            }
            RFQ3AA8 rfq3aa8 = this.homeRefreshState;
            int[] iArr = MY3jR.eszJ2B0a;
            int i11 = iArr[rfq3aa8.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    ivfTYNl(eLbhX59K(rawY));
                    RFQ3AA8 rfq3aa9 = rawY >= 0.0f ? RFQ3AA8.DOWNPULL : RFQ3AA8.DEFAULT;
                    this.homeRefreshState = rfq3aa9;
                    int i12 = iArr[rfq3aa9.ordinal()];
                    if (i12 != 1 && i12 != 2 && i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (rawY >= 0.0f) {
                ivfTYNl(iELbhX59K2);
            } else {
                ivfTYNl(0);
                this.rawY = event.getRawY();
            }
        } else if (action == 3) {
            iELbhX59K = eLbhX59K(Math.abs(event.getRawY() - this.rawY));
            i10 = MY3jR.eszJ2B0a[this.homeRefreshState.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (iELbhX59K > ((double) this.oldHeight) * 0.6d) {
                zDWsfFRp();
            } else {
                this.homeRefreshState = RFQ3AA8.DEFAULT;
                ivfTYNl(0);
                eszJ2B0a();
            }
        }
        return super.onTouchEvent(event);
    }

    public final void osx7Pl0E(int diff, boolean isAnimate) {
        View view = this.mTargetView;
        if (view != null) {
            if (isAnimate) {
                Intrinsics.checkNotNull(view.animate().setDuration(300L).translationY(diff));
            } else {
                view.setTranslationY(diff);
            }
        }
    }

    public final void setCanRefresh(boolean can) {
        this.canRefresh = can;
    }

    public final void setListener(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void setOnRefreshListener(Ah.MY3jR refreshListener) {
        Intrinsics.checkNotNullParameter(refreshListener, "refreshListener");
    }

    public final void zDWsfFRp() {
        Context context;
        View view = this.mTargetView;
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        osx7Pl0E(aXYSYCVY(this.refreshingViewHeight, context), true);
        this.homeRefreshState = RFQ3AA8.REFRESHING;
    }

    public HomeSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new ViewGroup.MarginLayoutParams(getContext(), attrs);
    }

    public HomeSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.homeRefreshState = RFQ3AA8.DEFAULT;
        this.canRefresh = true;
        this.widthRatio = 750;
        this.heightRatio = 252;
        this.heightMultiplier = 1.5f;
        this.refreshingViewHeight = 40.0f;
    }

    public final void eszJ2B0a() {
    }

    public final void setCancelled() {
    }

    public final void setSuccess() {
    }
}
