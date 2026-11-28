package com.paytmbank.walletnew.passbook.refresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.BUkEd;
import com.paytmbank.walletnew.GAJbYy;
import com.paytmbank.walletnew.ZSCv5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b$\u0010\"J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u0012J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u0012J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020.2\u0006\u00101\u001a\u00020.H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00102\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u00104J\u000f\u00105\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u0010\u0012J\u000f\u00106\u001a\u00020\u000eH\u0002¢\u0006\u0004\b6\u0010\u0012J\u000f\u00107\u001a\u00020\u000eH\u0002¢\u0006\u0004\b7\u0010\u0012J\u0017\u0010:\u001a\u00020\t2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010>J#\u0010@\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020\t2\b\b\u0002\u0010?\u001a\u00020\u0017H\u0002¢\u0006\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010V\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010QR\u0016\u0010X\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010NR\u0016\u0010Z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010QR\u0016\u0010\\\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010N¨\u0006]"}, d2 = {"Lcom/paytmbank/walletnew/passbook/refresh/PBSwipeRefreshLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/paytmbank/walletnew/BUkEd;", "listener", "", "setListener", "(Lcom/paytmbank/walletnew/BUkEd;)V", "onFinishInflate", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", GAUtil.EVENT, "onTouchEvent", "Lcom/paytmbank/walletnew/GAJbYy;", "refreshListener", "setOnRefreshListener", "(Lcom/paytmbank/walletnew/GAJbYy;)V", "setSuccess", "setCancelled", "can", "setCanRefresh", "(Z)V", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "p", "generateLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "osx7Pl0E", "ivfTYNl", "aXYSYCVY", "", "diffY", "eszJ2B0a", "(F)I", "diff", "eLbhX59K", "(I)V", "isAnimate", "zDWsfFRp", "(IZ)V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "mTargetView", "Lcom/paytmbank/walletnew/ZSCv5;", "vo5p9AUA", "Lcom/paytmbank/walletnew/ZSCv5;", "refreshState", "gmzPK", "Z", "canRefresh", "zYD7SXW6", "F", "rawY", "xINpNt2d", "I", "oldHeight", "fdmP9GD", "widthRatio", "vskcqLTQ", "heightRatio", "pz7TsV", "heightMultiplier", "dNE3s", "targetViewWidth", "i2VlO", "refreshingViewHeight", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBSwipeRefreshLayout extends ViewGroup {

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
    public ZSCv5 refreshState;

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
            int[] iArr = new int[ZSCv5.values().length];
            try {
                iArr[ZSCv5.DOWNPULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ZSCv5.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ZSCv5.REFRESHING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public PBSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public final void eLbhX59K(int diff) {
        if (this.mTargetView == null) {
            return;
        }
        if (diff == 0 && this.refreshState == ZSCv5.REFRESHING) {
            return;
        }
        zDWsfFRp(diff, false);
    }

    public final int eszJ2B0a(float diffY) {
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

    public final void ivfTYNl() {
        float f10 = this.refreshingViewHeight;
        View view = this.mTargetView;
        zDWsfFRp(Lx1jI.mTWLV(f10, view != null ? view.getContext() : null), true);
        this.refreshState = ZSCv5.REFRESHING;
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
            osx7Pl0E();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int iEszJ2B0a;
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
            iEszJ2B0a = eszJ2B0a(Math.abs(event.getRawY() - this.rawY));
            i10 = MY3jR.eszJ2B0a[this.refreshState.ordinal()];
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (iEszJ2B0a > ((double) this.oldHeight) * 0.6d) {
                ivfTYNl();
            } else {
                this.refreshState = ZSCv5.DEFAULT;
                eLbhX59K(0);
                aXYSYCVY();
            }
        } else if (action == 2) {
            float rawY = event.getRawY() - this.rawY;
            int iEszJ2B0a2 = eszJ2B0a(rawY);
            if (iEszJ2B0a2 > this.oldHeight) {
                return super.onTouchEvent(event);
            }
            ZSCv5 zSCv5 = this.refreshState;
            int[] iArr = MY3jR.eszJ2B0a;
            int i11 = iArr[zSCv5.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    eLbhX59K(eszJ2B0a(rawY));
                    ZSCv5 zSCv6 = rawY >= 0.0f ? ZSCv5.DOWNPULL : ZSCv5.DEFAULT;
                    this.refreshState = zSCv6;
                    int i12 = iArr[zSCv6.ordinal()];
                    if (i12 != 1 && i12 != 2 && i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (rawY >= 0.0f) {
                eLbhX59K(iEszJ2B0a2);
            } else {
                eLbhX59K(0);
                this.rawY = event.getRawY();
            }
        } else if (action == 3) {
            iEszJ2B0a = eszJ2B0a(Math.abs(event.getRawY() - this.rawY));
            i10 = MY3jR.eszJ2B0a[this.refreshState.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (iEszJ2B0a > ((double) this.oldHeight) * 0.6d) {
                ivfTYNl();
            } else {
                this.refreshState = ZSCv5.DEFAULT;
                eLbhX59K(0);
                aXYSYCVY();
            }
        }
        return super.onTouchEvent(event);
    }

    public final void osx7Pl0E() {
        int i10 = this.targetViewWidth;
        if (i10 > 0) {
            this.oldHeight = (int) (((i10 * this.heightRatio) / this.widthRatio) * this.heightMultiplier);
        }
    }

    public final void setCanRefresh(boolean can) {
        this.canRefresh = can;
    }

    public final void setListener(BUkEd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void setOnRefreshListener(GAJbYy refreshListener) {
        Intrinsics.checkNotNullParameter(refreshListener, "refreshListener");
    }

    public final void zDWsfFRp(int diff, boolean isAnimate) {
        View view = this.mTargetView;
        if (view != null) {
            if (isAnimate) {
                Intrinsics.checkNotNull(view.animate().setDuration(300L).translationY(diff));
            } else {
                view.setTranslationY(diff);
            }
        }
    }

    public PBSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return new ViewGroup.MarginLayoutParams(getContext(), attrs);
    }

    public PBSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.refreshState = ZSCv5.DEFAULT;
        this.canRefresh = true;
        this.widthRatio = 750;
        this.heightRatio = 252;
        this.heightMultiplier = 1.5f;
        this.refreshingViewHeight = 40.0f;
    }

    public final void aXYSYCVY() {
    }

    public final void setCancelled() {
    }

    public final void setSuccess() {
    }
}
