package net.one97.paytm.passbook.refresh;

import Ah.LNd998w;
import Ah.N1vNRFSd;
import Ah.XbU7b;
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
import net.one97.paytm.passbook.utility.Lx1jI;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010#\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b*\u0010(J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u000e¢\u0006\u0004\b/\u0010\u0012J\r\u00100\u001a\u00020\u000e¢\u0006\u0004\b0\u0010\u0012J\r\u00101\u001a\u00020\u000e¢\u0006\u0004\b1\u0010\u0012J\u0015\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001d¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0014¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002052\u0006\u00108\u001a\u000205H\u0014¢\u0006\u0004\b9\u0010:J\u0017\u00109\u001a\u0002052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010;J\u000f\u0010<\u001a\u00020\u000eH\u0002¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u000eH\u0002¢\u0006\u0004\b=\u0010\u0012J\u000f\u0010>\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u0010\u0012J\u0017\u0010A\u001a\u00020\t2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u000e2\b\b\u0002\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010EJ#\u0010G\u001a\u00020\u000e2\b\b\u0002\u0010C\u001a\u00020\t2\b\b\u0002\u0010F\u001a\u00020\u001dH\u0002¢\u0006\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010]R\u0016\u0010\u0019\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010XR\u0016\u0010c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010]R\u0016\u0010\u001a\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010X¨\u0006e"}, d2 = {"Lnet/one97/paytm/passbook/refresh/PBSwipeRefreshLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "LAh/N1vNRFSd;", "listener", "", "setListener", "(LAh/N1vNRFSd;)V", "onFinishInflate", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "widthRatio", "heightRatio", "heightMultiplier", "refreshingViewHeight", "dUI84", "(IIII)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", GAUtil.EVENT, "onTouchEvent", "LAh/LNd998w;", "refreshListener", "setOnRefreshListener", "(LAh/LNd998w;)V", "setSuccess", "setCancelled", "osx7Pl0E", "can", "setCanRefresh", "(Z)V", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "p", "generateLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;", "oZ7qYn", "eLbhX59K", "eszJ2B0a", "", "diffY", "aXYSYCVY", "(F)I", "diff", "zDWsfFRp", "(I)V", "isAnimate", "ivfTYNl", "(IZ)V", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "mTargetView", "vo5p9AUA", "LAh/N1vNRFSd;", "mRefreshCall", "LAh/XbU7b;", "gmzPK", "LAh/XbU7b;", "refreshState", "zYD7SXW6", "Z", "canRefresh", "xINpNt2d", "F", "rawY", "fdmP9GD", "LAh/LNd998w;", "vskcqLTQ", "I", "oldHeight", "pz7TsV", "dNE3s", "i2VlO", "zigsCJW", "targetViewWidth", "ca3iT", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBSwipeRefreshLayout extends ViewGroup {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public float refreshingViewHeight;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int heightRatio;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public LNd998w refreshListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public XbU7b refreshState;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public float heightMultiplier;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View mTargetView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int widthRatio;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public N1vNRFSd mRefreshCall;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int oldHeight;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float rawY;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean canRefresh;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int targetViewWidth;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            try {
                iArr[XbU7b.DOWNPULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XbU7b.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XbU7b.REFRESHING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public PBSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public final int aXYSYCVY(float diffY) {
        return (int) diffY;
    }

    public final void dUI84(int widthRatio, int heightRatio, int heightMultiplier, int refreshingViewHeight) {
        this.widthRatio = widthRatio;
        this.heightRatio = heightRatio;
        this.heightMultiplier = heightMultiplier / 100;
        this.refreshingViewHeight = refreshingViewHeight;
        oZ7qYn();
    }

    public final void eLbhX59K() {
        Context context;
        View view = this.mTargetView;
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        ivfTYNl(Lx1jI.eszJ2B0a.eszJ2B0a(this.refreshingViewHeight, context), true);
        this.refreshState = XbU7b.REFRESHING;
        N1vNRFSd n1vNRFSd = this.mRefreshCall;
        if (n1vNRFSd != null) {
            n1vNRFSd.ivfTYNl();
        }
        LNd998w lNd998w = this.refreshListener;
        if (lNd998w != null) {
            lNd998w.gOqrBax();
        }
    }

    public final void eszJ2B0a() {
        N1vNRFSd n1vNRFSd = this.mRefreshCall;
        if (n1vNRFSd != null) {
            n1vNRFSd.eLbhX59K();
        }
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

    public final void ivfTYNl(int diff, boolean isAnimate) {
        View view = this.mTargetView;
        if (view != null) {
            if (isAnimate) {
                Intrinsics.checkNotNull(view.animate().setDuration(300L).translationY(diff));
            } else {
                view.setTranslationY(diff);
            }
        }
    }

    public final void oZ7qYn() {
        int i10 = this.targetViewWidth;
        if (i10 > 0) {
            this.oldHeight = (int) (((i10 * this.heightRatio) / this.widthRatio) * this.heightMultiplier);
        }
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
            oZ7qYn();
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int iAXYSYCVY;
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
            iAXYSYCVY = aXYSYCVY(Math.abs(event.getRawY() - this.rawY));
            i10 = MY3jR.eszJ2B0a[this.refreshState.ordinal()];
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (iAXYSYCVY > ((double) this.oldHeight) * 0.6d) {
                eLbhX59K();
            } else {
                this.refreshState = XbU7b.DEFAULT;
                zDWsfFRp(0);
                eszJ2B0a();
            }
        } else if (action == 2) {
            float rawY = event.getRawY() - this.rawY;
            int iAXYSYCVY2 = aXYSYCVY(rawY);
            if (iAXYSYCVY2 > this.oldHeight) {
                return super.onTouchEvent(event);
            }
            XbU7b xbU7b = this.refreshState;
            int[] iArr = MY3jR.eszJ2B0a;
            int i11 = iArr[xbU7b.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    zDWsfFRp(aXYSYCVY(rawY));
                    XbU7b xbU7b2 = rawY >= 0.0f ? XbU7b.DOWNPULL : XbU7b.DEFAULT;
                    this.refreshState = xbU7b2;
                    int i12 = iArr[xbU7b2.ordinal()];
                    if (i12 == 1) {
                        N1vNRFSd n1vNRFSd = this.mRefreshCall;
                        if (n1vNRFSd != null) {
                            n1vNRFSd.zDWsfFRp(this.oldHeight);
                        }
                        N1vNRFSd n1vNRFSd2 = this.mRefreshCall;
                        if (n1vNRFSd2 != null) {
                            n1vNRFSd2.osx7Pl0E(iAXYSYCVY2, this.oldHeight);
                        }
                    } else if (i12 != 2 && i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (rawY >= 0.0f) {
                zDWsfFRp(iAXYSYCVY2);
                N1vNRFSd n1vNRFSd3 = this.mRefreshCall;
                if (n1vNRFSd3 != null) {
                    n1vNRFSd3.osx7Pl0E(iAXYSYCVY2, this.oldHeight);
                }
            } else {
                zDWsfFRp(0);
                this.rawY = event.getRawY();
            }
        } else if (action == 3) {
            iAXYSYCVY = aXYSYCVY(Math.abs(event.getRawY() - this.rawY));
            i10 = MY3jR.eszJ2B0a[this.refreshState.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (iAXYSYCVY > ((double) this.oldHeight) * 0.6d) {
                eLbhX59K();
            } else {
                this.refreshState = XbU7b.DEFAULT;
                zDWsfFRp(0);
                eszJ2B0a();
            }
        }
        return super.onTouchEvent(event);
    }

    public final void osx7Pl0E() {
        N1vNRFSd n1vNRFSd;
        if (this.refreshState == XbU7b.DOWNPULL && (n1vNRFSd = this.mRefreshCall) != null) {
            n1vNRFSd.aXYSYCVY();
        }
        this.refreshState = XbU7b.DEFAULT;
        ivfTYNl(0, true);
    }

    public final void setCanRefresh(boolean can) {
        this.canRefresh = can;
    }

    public final void setCancelled() {
        N1vNRFSd n1vNRFSd = this.mRefreshCall;
        if (n1vNRFSd != null) {
            n1vNRFSd.eLbhX59K();
        }
    }

    public final void setListener(N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mRefreshCall = listener;
    }

    public final void setOnRefreshListener(LNd998w refreshListener) {
        Intrinsics.checkNotNullParameter(refreshListener, "refreshListener");
        this.refreshListener = refreshListener;
    }

    public final void setSuccess() {
        N1vNRFSd n1vNRFSd = this.mRefreshCall;
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a();
        }
    }

    public final void zDWsfFRp(int diff) {
        if (this.mTargetView == null) {
            return;
        }
        if (diff == 0 && this.refreshState == XbU7b.REFRESHING) {
            return;
        }
        ivfTYNl(diff, false);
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
        this.refreshState = XbU7b.DEFAULT;
        this.canRefresh = true;
        this.widthRatio = 750;
        this.heightRatio = 252;
        this.heightMultiplier = 1.5f;
        this.refreshingViewHeight = 40.0f;
    }
}
