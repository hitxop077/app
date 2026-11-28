package com.paytmbank.bankmt.moneytransfer.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.GMtmhHQ;
import androidx.customview.view.AbsSavedState;
import g13xi.VVpVRy;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u0083\u0001*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\b\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ&\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u0000H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J,\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J,\u0010$\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010#\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J,\u0010(\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010'\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b(\u0010)J,\u0010*\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010'\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010)JD\u00100\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010,\u001a\u00020\u00012\u0006\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b0\u00101JL\u00106\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010-\u001a\u00020\u00012\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\n2\u0006\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J4\u00108\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010-\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J<\u0010<\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\b\u00028\u00002\u0006\u0010-\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\f2\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010\u000eJ\u0015\u0010A\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\f2\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010P\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010KR\u0016\u0010S\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\"\u0010X\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010R\u001a\u0004\bU\u0010V\"\u0004\bW\u0010BR\u001c\u0010[\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bY\u0010K\u0012\u0004\bZ\u0010\u0010R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010RR\u0016\u0010c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010KR\u0016\u0010e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010RR \u0010i\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR \u0010k\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\u0018\u0010n\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010KR\u0016\u0010v\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010KR\u0016\u0010x\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010RR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010\u007f\u001a\u0004\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8G@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u0010\u000e\u0082\u0002\u0004\n\u0002\b9¨\u0006\u0088\u0001"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/customview/BankMtTopSheetBehavior;", "Landroid/view/View;", "V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "state", "", "jAM6dcNA", "(I)V", "yxejkub", "()V", "child", "", "yvel", "", "oZ7qYn", "(Landroid/view/View;F)Z", SFConstants.VIEW, "eLbhX59K", "(Landroid/view/View;)Landroid/view/View;", SFConstants.TOP, "zDWsfFRp", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "Landroid/os/Parcelable;", "onSaveInstanceState", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;", "onRestoreInstanceState", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V", "layoutDirection", "onLayoutChild", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onInterceptTouchEvent", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "onTouchEvent", "coordinatorLayout", "directTargetChild", "target", "nestedScrollAxes", "type", "onStartNestedScroll", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "dx", "dy", "", "consumed", "onNestedPreScroll", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V", "onStopNestedScroll", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V", "velocityX", "velocityY", "onNestedPreFling", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z", "peekHeight", "qLLw0g", "hideable", "dUI84", "(Z)V", "Lcom/paytmbank/bankmt/moneytransfer/customview/BankMtTopSheetBehavior$RFQ3AA8;", "callback", "ivfTYNl", "(Lcom/paytmbank/bankmt/moneytransfer/customview/BankMtTopSheetBehavior$RFQ3AA8;)V", "njNibPNp", "F", "mMaximumVelocity", "vo5p9AUA", "I", "mPeekHeight", "gmzPK", "mMinOffset", "zYD7SXW6", "mMaxOffset", "xINpNt2d", "Z", "mHideable", "fdmP9GD", "getSkipCollapsed", "()Z", "setSkipCollapsed", "skipCollapsed", "vskcqLTQ", "getMState$annotations", "mState", "Ll3ox0gl/RFQ3AA8;", "pz7TsV", "Ll3ox0gl/RFQ3AA8;", "mViewDragHelper", "dNE3s", "mIgnoreEvents", "i2VlO", "mLastNestedScrollDy", "zigsCJW", "mNestedScrolled", "Ljava/lang/ref/WeakReference;", "ca3iT", "Ljava/lang/ref/WeakReference;", "mViewRef", "bBHqyf", "mNestedScrollingChildRef", "xnFvJEz", "Lcom/paytmbank/bankmt/moneytransfer/customview/BankMtTopSheetBehavior$RFQ3AA8;", "mCallback", "Landroid/view/VelocityTracker;", "cOkM2", "Landroid/view/VelocityTracker;", "mVelocityTracker", "sRtu3PUY", "mActivePointerId", "ytgMq", "mInitialY", "lw3QOa", "mTouchingScrollingChild", "Ll3ox0gl/RFQ3AA8$RFQ3AA8;", "qLTwSRg", "Ll3ox0gl/RFQ3AA8$RFQ3AA8;", "mDragCallback", "zPJpxWz", "()Ljava/lang/Float;", "yVelocity", "eszJ2B0a", "()I", "mTWLV", "kEFka3", "RFQ3AA8", "AAnYcst", "b", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMtTopSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public WeakReference mNestedScrollingChildRef;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public VelocityTracker mVelocityTracker;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public WeakReference mViewRef;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean mIgnoreEvents;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean skipCollapsed;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int mMinOffset;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public int mLastNestedScrollDy;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean mTouchingScrollingChild;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final float mMaximumVelocity;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public l3ox0gl.RFQ3AA8 mViewDragHelper;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 mDragCallback;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public int mActivePointerId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int mPeekHeight;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int mState;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean mHideable;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public RFQ3AA8 mCallback;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public int mInitialY;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int mMaxOffset;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean mNestedScrolled;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Runnable {
        public final /* synthetic */ BankMtTopSheetBehavior gmzPK;
        public final View njNibPNp;
        public final int vo5p9AUA;

        public AAnYcst(BankMtTopSheetBehavior bankMtTopSheetBehavior, View mView, int i10) {
            Intrinsics.checkNotNullParameter(mView, "mView");
            this.gmzPK = bankMtTopSheetBehavior;
            this.njNibPNp = mView;
            this.vo5p9AUA = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            l3ox0gl.RFQ3AA8 rfq3aa8;
            if (this.gmzPK.mViewDragHelper == null || (rfq3aa8 = this.gmzPK.mViewDragHelper) == null || !rfq3aa8.uYRSwDm(true)) {
                this.gmzPK.jAM6dcNA(this.vo5p9AUA);
            } else {
                B7egvu.oFBLnx7(this.njNibPNp, this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public LNd998w() {
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View child, int i10, int i11) {
            Intrinsics.checkNotNullParameter(child, "child");
            return BankMtTopSheetBehavior.INSTANCE.eszJ2B0a(i10, BankMtTopSheetBehavior.this.mHideable ? -child.getHeight() : BankMtTopSheetBehavior.this.mMinOffset, BankMtTopSheetBehavior.this.mMaxOffset);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View child, int i10, int i11) {
            Intrinsics.checkNotNullParameter(child, "child");
            return child.getLeft();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int ivfTYNl(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            return BankMtTopSheetBehavior.this.mHideable ? child.getHeight() : BankMtTopSheetBehavior.this.mMaxOffset - BankMtTopSheetBehavior.this.mMinOffset;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View releasedChild, float f10, float f11) {
            int i10;
            Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
            int i11 = 3;
            if (f11 > 0.0f) {
                i10 = BankMtTopSheetBehavior.this.mMaxOffset;
            } else if (BankMtTopSheetBehavior.this.mHideable && BankMtTopSheetBehavior.this.oZ7qYn(releasedChild, f11)) {
                WeakReference weakReference = BankMtTopSheetBehavior.this.mViewRef;
                Intrinsics.checkNotNull(weakReference);
                Object obj = weakReference.get();
                Intrinsics.checkNotNull(obj);
                i10 = -((View) obj).getHeight();
                i11 = 5;
            } else {
                if (f11 == 0.0f) {
                    int top = releasedChild.getTop();
                    if (Math.abs(top - BankMtTopSheetBehavior.this.mMinOffset) > Math.abs(top - BankMtTopSheetBehavior.this.mMaxOffset)) {
                        i10 = BankMtTopSheetBehavior.this.mMaxOffset;
                    } else {
                        i10 = BankMtTopSheetBehavior.this.mMinOffset;
                    }
                } else {
                    i10 = BankMtTopSheetBehavior.this.mMinOffset;
                }
                i11 = 4;
            }
            l3ox0gl.RFQ3AA8 rfq3aa8 = BankMtTopSheetBehavior.this.mViewDragHelper;
            if (rfq3aa8 == null || !rfq3aa8.fIz14cTt(releasedChild.getLeft(), i10)) {
                BankMtTopSheetBehavior.this.jAM6dcNA(i11);
            } else {
                BankMtTopSheetBehavior.this.jAM6dcNA(2);
                B7egvu.oFBLnx7(releasedChild, new AAnYcst(BankMtTopSheetBehavior.this, releasedChild, i11));
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View changedView, int i10, int i11, int i12, int i13) {
            Intrinsics.checkNotNullParameter(changedView, "changedView");
            BankMtTopSheetBehavior.this.zDWsfFRp(i11);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View child, int i10) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (BankMtTopSheetBehavior.this.mState == 1 || BankMtTopSheetBehavior.this.mTouchingScrollingChild) {
                return false;
            }
            if (BankMtTopSheetBehavior.this.mState == 3 && BankMtTopSheetBehavior.this.mActivePointerId == i10) {
                WeakReference weakReference = BankMtTopSheetBehavior.this.mNestedScrollingChildRef;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null && view.canScrollVertically(-1)) {
                    return false;
                }
            }
            if (BankMtTopSheetBehavior.this.mViewRef != null) {
                WeakReference weakReference2 = BankMtTopSheetBehavior.this.mViewRef;
                if ((weakReference2 != null ? (View) weakReference2.get() : null) == child) {
                    return true;
                }
            }
            return false;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            if (i10 == 1) {
                BankMtTopSheetBehavior.this.jAM6dcNA(1);
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.customview.BankMtTopSheetBehavior$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BankMtTopSheetBehavior aXYSYCVY(View view) {
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
                throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
            }
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (!(behavior instanceof BankMtTopSheetBehavior)) {
                throw new IllegalArgumentException("The view is not associated with BankMtTopSheetBehavior");
            }
            Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.customview.BankMtTopSheetBehavior<V of com.paytmbank.bankmt.moneytransfer.customview.BankMtTopSheetBehavior.Companion.from>");
            return (BankMtTopSheetBehavior) behavior;
        }

        public final int eszJ2B0a(int i10, int i11, int i12) {
            return i10 < i11 ? i11 : Math.min(i10, i12);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public abstract void aXYSYCVY(View view, int i10);

        public abstract void eszJ2B0a(View view, float f10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankMtTopSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mState = 4;
        this.mDragCallback = new LNd998w();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.BottomSheetBehavior_Layout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        qLLw0g(typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.BottomSheetBehavior_Layout_behavior_peekHeight, 0));
        dUI84(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_behavior_hideable, false));
        this.skipCollapsed = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_behavior_skipCollapsed, false);
        typedArrayObtainStyledAttributes.recycle();
        this.mMaximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void dUI84(boolean hideable) {
        this.mHideable = hideable;
    }

    public final View eLbhX59K(View view) {
        if (view instanceof GMtmhHQ) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            View viewELbhX59K = eLbhX59K(childAt);
            if (viewELbhX59K != null) {
                return viewELbhX59K;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final int getMState() {
        return this.mState;
    }

    public final void ivfTYNl(RFQ3AA8 callback) {
        this.mCallback = callback;
    }

    public final void jAM6dcNA(int state) {
        RFQ3AA8 rfq3aa8;
        if (this.mState == state) {
            return;
        }
        this.mState = state;
        WeakReference weakReference = this.mViewRef;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || (rfq3aa8 = this.mCallback) == null) {
            return;
        }
        rfq3aa8.aXYSYCVY(view, state);
    }

    public final void mTWLV(int i10) {
        int i11;
        if (i10 == this.mState) {
            return;
        }
        WeakReference weakReference = this.mViewRef;
        if (weakReference == null) {
            if (i10 == 4 || i10 == 3 || (this.mHideable && i10 == 5)) {
                this.mState = i10;
                return;
            }
            return;
        }
        View view = (View) weakReference.get();
        if (view == null) {
            return;
        }
        if (i10 == 4) {
            i11 = this.mMinOffset;
        } else if (i10 == 3) {
            i11 = this.mMaxOffset;
        } else {
            if (!this.mHideable || i10 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i10);
            }
            i11 = -view.getHeight();
        }
        jAM6dcNA(2);
        l3ox0gl.RFQ3AA8 rfq3aa8 = this.mViewDragHelper;
        if (rfq3aa8 == null || !rfq3aa8.m7KrVcu(view, view.getLeft(), i11)) {
            return;
        }
        B7egvu.oFBLnx7(view, new AAnYcst(this, view, i10));
    }

    public final boolean oZ7qYn(View child, float yvel) {
        return child.getTop() <= this.mMinOffset && Math.abs((((float) child.getTop()) + (yvel * 0.1f)) - ((float) this.mMinOffset)) / ((float) this.mPeekHeight) > 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, View child, MotionEvent event) {
        l3ox0gl.RFQ3AA8 rfq3aa8;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!child.isShown()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            yxejkub();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        if (actionMasked == 0) {
            int x10 = (int) event.getX();
            this.mInitialY = (int) event.getY();
            WeakReference weakReference = this.mNestedScrollingChildRef;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view != null && parent.isPointInChildBounds(view, x10, this.mInitialY)) {
                this.mActivePointerId = event.getPointerId(event.getActionIndex());
                this.mTouchingScrollingChild = true;
            }
            this.mIgnoreEvents = this.mActivePointerId == -1 && !parent.isPointInChildBounds(child, x10, this.mInitialY);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.mTouchingScrollingChild = false;
            this.mActivePointerId = -1;
            if (this.mIgnoreEvents) {
                this.mIgnoreEvents = false;
                return false;
            }
        }
        if (!this.mIgnoreEvents && (rfq3aa8 = this.mViewDragHelper) != null && rfq3aa8.sVizei(event)) {
            return true;
        }
        WeakReference weakReference2 = this.mNestedScrollingChildRef;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (actionMasked == 2 && view2 != null && !this.mIgnoreEvents && this.mState != 1 && !parent.isPointInChildBounds(view2, (int) event.getX(), (int) event.getY())) {
            float fAbs = Math.abs(this.mInitialY - event.getY());
            l3ox0gl.RFQ3AA8 rfq3aa9 = this.mViewDragHelper;
            Intrinsics.checkNotNull(rfq3aa9);
            if (fAbs > rfq3aa9.eTQUrp()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout parent, View child, int layoutDirection) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (B7egvu.sMxPLer(parent) && !B7egvu.sMxPLer(child)) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, layoutDirection);
        int iMax = Math.max(-child.getHeight(), -(child.getHeight() - this.mPeekHeight));
        this.mMinOffset = iMax;
        this.mMaxOffset = 0;
        int i10 = this.mState;
        if (i10 == 3) {
            B7egvu.akPTh9t(child, 0);
        } else if (this.mHideable && i10 == 5) {
            B7egvu.akPTh9t(child, -child.getHeight());
        } else if (i10 == 4) {
            B7egvu.akPTh9t(child, iMax);
        } else if (i10 == 1 || i10 == 2) {
            B7egvu.akPTh9t(child, top - child.getTop());
        }
        if (this.mViewDragHelper == null) {
            this.mViewDragHelper = l3ox0gl.RFQ3AA8.mTWLV(parent, this.mDragCallback);
        }
        this.mViewRef = new WeakReference(child);
        this.mNestedScrollingChildRef = new WeakReference(eLbhX59K(child));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View child, View target, float velocityX, float velocityY) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference weakReference = this.mNestedScrollingChildRef;
        if (target == (weakReference != null ? (View) weakReference.get() : null)) {
            return this.mState != 3 || super.onNestedPreFling(coordinatorLayout, child, target, velocityX, velocityY);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View child, View target, int dx, int dy, int[] consumed, int type) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        WeakReference weakReference = this.mNestedScrollingChildRef;
        if (target != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = child.getTop();
        int i10 = top - dy;
        if (dy > 0) {
            if (!target.canScrollVertically(1)) {
                int i11 = this.mMinOffset;
                if (i10 >= i11 || this.mHideable) {
                    consumed[1] = dy;
                    B7egvu.akPTh9t(child, -dy);
                    jAM6dcNA(1);
                } else {
                    int i12 = top - i11;
                    consumed[1] = i12;
                    B7egvu.akPTh9t(child, -i12);
                    jAM6dcNA(4);
                }
            }
        } else if (dy < 0) {
            int i13 = this.mMaxOffset;
            if (i10 < i13) {
                consumed[1] = dy;
                B7egvu.akPTh9t(child, -dy);
                jAM6dcNA(1);
            } else {
                int i14 = top - i13;
                consumed[1] = i14;
                B7egvu.akPTh9t(child, -i14);
                jAM6dcNA(3);
            }
        }
        zDWsfFRp(child.getTop());
        this.mLastNestedScrollDy = dy;
        this.mNestedScrolled = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout parent, View child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        b bVar = (b) state;
        bVar.getSuperState();
        Parcelable superState = bVar.getSuperState();
        if (superState != null) {
            super.onRestoreInstanceState(parent, child, superState);
        }
        this.mState = (bVar.eszJ2B0a() == 1 || bVar.eszJ2B0a() == 2) ? 4 : bVar.eszJ2B0a();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout parent, View child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (super.onSaveInstanceState(parent, child) == null) {
            return null;
        }
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(parent, child);
        Intrinsics.checkNotNull(parcelableOnSaveInstanceState);
        return new b(parcelableOnSaveInstanceState, this.mState);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View child, View directTargetChild, View target, int nestedScrollAxes, int type) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.mLastNestedScrollDy = 0;
        this.mNestedScrolled = false;
        return (nestedScrollAxes & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View child, View target, int type) {
        int i10;
        Float fZPJpxWz;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        int i11 = 3;
        if (child.getTop() == this.mMaxOffset) {
            jAM6dcNA(3);
            return;
        }
        WeakReference weakReference = this.mNestedScrollingChildRef;
        if (target == (weakReference != null ? (View) weakReference.get() : null) && this.mNestedScrolled) {
            if (this.mLastNestedScrollDy < 0) {
                i10 = this.mMaxOffset;
            } else if (this.mHideable && (fZPJpxWz = zPJpxWz()) != null && oZ7qYn(child, fZPJpxWz.floatValue())) {
                i10 = -child.getHeight();
                i11 = 5;
            } else {
                if (this.mLastNestedScrollDy == 0) {
                    int top = child.getTop();
                    if (Math.abs(top - this.mMinOffset) > Math.abs(top - this.mMaxOffset)) {
                        i10 = this.mMaxOffset;
                    } else {
                        i10 = this.mMinOffset;
                    }
                } else {
                    i10 = this.mMinOffset;
                }
                i11 = 4;
            }
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.mViewDragHelper;
            if (rfq3aa8 == null || !rfq3aa8.m7KrVcu(child, child.getLeft(), i10)) {
                jAM6dcNA(i11);
            } else {
                jAM6dcNA(2);
                B7egvu.oFBLnx7(child, new AAnYcst(this, child, i11));
            }
            this.mNestedScrolled = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout parent, View child, MotionEvent event) {
        l3ox0gl.RFQ3AA8 rfq3aa8;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!child.isShown()) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (this.mState == 1 && actionMasked == 0) {
            return true;
        }
        l3ox0gl.RFQ3AA8 rfq3aa9 = this.mViewDragHelper;
        if (rfq3aa9 != null) {
            rfq3aa9.z3luKc(event);
            if (actionMasked == 0) {
                yxejkub();
            }
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(event);
            }
            if (actionMasked == 2 && !this.mIgnoreEvents) {
                float fAbs = Math.abs(this.mInitialY - event.getY());
                l3ox0gl.RFQ3AA8 rfq3aa10 = this.mViewDragHelper;
                Integer numValueOf = rfq3aa10 != null ? Integer.valueOf(rfq3aa10.eTQUrp()) : null;
                Intrinsics.checkNotNull(numValueOf);
                if (fAbs > numValueOf.intValue() && (rfq3aa8 = this.mViewDragHelper) != null) {
                    rfq3aa8.eLbhX59K(child, event.getPointerId(event.getActionIndex()));
                }
            }
        }
        return !this.mIgnoreEvents;
    }

    public final void qLLw0g(int peekHeight) {
        this.mPeekHeight = Math.max(0, peekHeight);
        WeakReference weakReference = this.mViewRef;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        WeakReference weakReference2 = this.mViewRef;
        Intrinsics.checkNotNull(weakReference2);
        Object obj = weakReference2.get();
        Intrinsics.checkNotNull(obj);
        int i10 = -((View) obj).getHeight();
        WeakReference weakReference3 = this.mViewRef;
        Intrinsics.checkNotNull(weakReference3);
        Object obj2 = weakReference3.get();
        Intrinsics.checkNotNull(obj2);
        this.mMinOffset = Math.max(i10, -(((View) obj2).getHeight() - this.mPeekHeight));
    }

    public final void yxejkub() {
        this.mActivePointerId = -1;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public final void zDWsfFRp(int top) {
        RFQ3AA8 rfq3aa8;
        WeakReference weakReference = this.mViewRef;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || (rfq3aa8 = this.mCallback) == null) {
            return;
        }
        int i10 = this.mMinOffset;
        if (top < i10) {
            rfq3aa8.eszJ2B0a(view, (top - i10) / this.mPeekHeight);
        } else {
            rfq3aa8.eszJ2B0a(view, (top - i10) / (this.mMaxOffset - i10));
        }
    }

    public final Float zPJpxWz() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            return Float.valueOf(velocityTracker2.getYVelocity(this.mActivePointerId));
        }
        return null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class b extends AbsSavedState {
        public static final MY3jR CREATOR = new MY3jR(null);
        public int njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new b(parcel);
            }

            public MY3jR() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Parcel parcel) {
            super(parcel);
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.njNibPNp = 4;
            this.njNibPNp = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final int eszJ2B0a() {
            return this.njNibPNp;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int i10) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, i10);
            out.writeInt(this.njNibPNp);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Parcelable superState, int i10) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
            this.njNibPNp = i10;
        }
    }
}
