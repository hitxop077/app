package net.one97.paytm.design.element;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.design.element.util.OverflowMenuAnchor;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002£\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\t*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ%\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010\u0012J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\u0015\u0010&\u001a\n %*\u0004\u0018\u00010$0$¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0007¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\tH\u0007¢\u0006\u0004\b)\u0010\u000bJ!\u0010,\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010+\u001a\u00020\u001cH\u0017¢\u0006\u0004\b,\u0010-J+\u0010,\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010+\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b,\u00100J\u0017\u00102\u001a\u00020\t2\u0006\u00101\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u00103J\u0019\u0010,\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b,\u0010\u0012J#\u0010,\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b,\u00104J)\u0010,\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001cH\u0017¢\u0006\u0004\b,\u00107J\u0019\u00109\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b9\u0010\u0012J\u000f\u0010:\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010\u000bJ\u0017\u0010;\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u001cH\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010?\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u001cH\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bA\u0010\u0012J\u001f\u0010B\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\u001cH\u0016¢\u0006\u0004\bB\u0010@J\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bD\u0010<J\u0019\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u00020\t2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u001cH\u0016¢\u0006\u0004\bN\u0010<J\u0019\u0010Q\u001a\u00020\t2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0019\u0010S\u001a\u00020\t2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bS\u0010LJ\u0017\u0010U\u001a\u00020\t2\u0006\u0010T\u001a\u00020\u001cH\u0016¢\u0006\u0004\bU\u0010<J\u0017\u0010W\u001a\u00020\t2\u0006\u0010V\u001a\u00020\u001cH\u0016¢\u0006\u0004\bW\u0010<J\r\u0010X\u001a\u00020\u001c¢\u0006\u0004\bX\u0010\u001eJ\r\u0010Y\u001a\u00020\u001c¢\u0006\u0004\bY\u0010\u001eJ\r\u0010Z\u001a\u00020\u001c¢\u0006\u0004\bZ\u0010\u001eJ\u0015\u0010\\\u001a\u00020\t2\u0006\u0010[\u001a\u00020\u001c¢\u0006\u0004\b\\\u0010<J\r\u0010]\u001a\u00020\u001c¢\u0006\u0004\b]\u0010\u001eJ\r\u0010^\u001a\u00020\u001c¢\u0006\u0004\b^\u0010\u001eJ\u0015\u0010`\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u001c¢\u0006\u0004\b`\u0010<J\u0015\u0010a\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u001c¢\u0006\u0004\ba\u0010<J\u0015\u0010b\u001a\u00020\t2\u0006\u0010M\u001a\u00020\u001c¢\u0006\u0004\bb\u0010<J\u001f\u0010f\u001a\u00020\t2\b\b\u0001\u0010c\u001a\u00020\u001c2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR#\u0010q\u001a\n %*\u0004\u0018\u00010l0l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR#\u0010v\u001a\n %*\u0004\u0018\u00010r0r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010n\u001a\u0004\bt\u0010uR#\u0010y\u001a\n %*\u0004\u0018\u00010$0$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010n\u001a\u0004\bx\u0010'R#\u0010~\u001a\n %*\u0004\u0018\u00010z0z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010n\u001a\u0004\b|\u0010}R\u001e\u0010\u0082\u0001\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010n\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0087\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R\u0017\u0010\u0089\u0001\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0084\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0084\u0001R\u0017\u0010\u008e\u0001\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0017\u0010\u0093\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R1\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R1\u0010¢\u0001\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010\u0099\u0001\u001a\u0006\b \u0001\u0010\u009b\u0001\"\u0006\b¡\u0001\u0010\u009d\u0001¨\u0006¤\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmOverflowMenu;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/LksRT6;", "Landroid/content/Context;", "parentContext", "Lnet/one97/paytm/design/element/PaytmOverflowMenu$MY3jR;", "builder", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/design/element/PaytmOverflowMenu$MY3jR;)V", "", "jAM6dcNA", "()V", "", "getMinArrowPosition", "()F", "Landroid/view/View;", "baseView", "n84TFkA9", "(Landroid/view/View;)V", "Landroid/widget/PopupWindow;", "uYRSwDm", "(Landroid/widget/PopupWindow;)V", "qLLw0g", "getArrowConstraintPositionX", "Lkotlin/Function0;", "block", "mK94T", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "", "getPopupWindowMeasuredWidth", "()I", "maxAvailableHeight", "rJCQt16", "(I)I", "eImdmIyv", "yxejkub", "Landroidx/recyclerview/widget/RecyclerView;", "kotlin.jvm.PlatformType", "getOverflowMenuRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "onPause", "onDestroy", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "elevation", "setElevation", "(F)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "removeViewAt", "(I)V", "start", "count", "removeViews", "(II)V", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "Landroid/graphics/PorterDuff$Mode;", "tintMode", "setBackgroundTintMode", "(Landroid/graphics/PorterDuff$Mode;)V", "setBackgroundDrawable", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "getOverflowMenuOrientation", "getOverflowMenuMinWidth", "getOverflowMenuMaxWidth", "dimen", "setOverflowWidth", "getAnchorHeight", "getAnchorWidth", "orientation", "setOverFlowMenuOrientation", "setArrowColor", "setPopupBackground", "imageRes", "", "text", "setToolTipData", "(ILjava/lang/String;)V", "njNibPNp", "Landroid/content/Context;", "vo5p9AUA", "Lnet/one97/paytm/design/element/PaytmOverflowMenu$MY3jR;", "Lnet/one97/paytm/design/element/util/OverflowMenuAnchor;", "gmzPK", "Lkotlin/Lazy;", "getAnchorView", "()Lnet/one97/paytm/design/element/util/OverflowMenuAnchor;", "anchorView", "Lcom/google/android/material/card/MaterialCardView;", "zYD7SXW6", "getCardView", "()Lcom/google/android/material/card/MaterialCardView;", "cardView", "xINpNt2d", "getRecyclerView", "recyclerView", "Landroid/widget/LinearLayout;", "fdmP9GD", "getLayoutPopUp", "()Landroid/widget/LinearLayout;", "layoutPopUp", "vskcqLTQ", "getDisplayStatus", "()Ljava/lang/String;", "displayStatus", "pz7TsV", "I", "overflowMenuMinWidth", "dNE3s", "overflowMenuMaxWidth", "i2VlO", "anchorHeight", "zigsCJW", "anchorWidth", "ca3iT", "F", "anchorHalfWidth", "bBHqyf", "alignAnchorPaddingRatio", "xnFvJEz", "Landroid/widget/PopupWindow;", "popupWindow", "", "cOkM2", "Z", "isContainerDestroyed", "sRtu3PUY", "Lkotlin/jvm/functions/Function0;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "setOnDismiss", "(Lkotlin/jvm/functions/Function0;)V", "onDismiss", "ytgMq", "getOnTooltipClick", "setOnTooltipClick", "onTooltipClick", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmOverflowMenu extends FrameLayout implements androidx.lifecycle.LksRT6 {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public float alignAnchorPaddingRatio;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isContainerDestroyed;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final float anchorHalfWidth;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int overflowMenuMaxWidth;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy layoutPopUp;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy anchorView;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final int anchorHeight;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context parentContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int overflowMenuMinWidth;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Function0 onDismiss;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final MY3jR builder;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy displayStatus;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy recyclerView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final PopupWindow popupWindow;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public Function0 onTooltipClick;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy cardView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final int anchorWidth;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public int aXYSYCVY;
        public Pc.N1vNRFSd eLbhX59K;
        public final Context eszJ2B0a;

        public MY3jR(Context parentContext) {
            Intrinsics.checkNotNullParameter(parentContext, "parentContext");
            this.eszJ2B0a = parentContext;
        }

        public final Pc.N1vNRFSd aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final PaytmOverflowMenu eszJ2B0a() {
            return new PaytmOverflowMenu(this.eszJ2B0a, this, null);
        }

        public final MY3jR ivfTYNl(int i10) {
            this.aXYSYCVY = i10;
            return this;
        }

        public final MY3jR zDWsfFRp(Pc.N1vNRFSd onOverflowMenuDisplayStatusListener) {
            Intrinsics.checkNotNullParameter(onOverflowMenuDisplayStatusListener, "onOverflowMenuDisplayStatusListener");
            this.eLbhX59K = onOverflowMenuDisplayStatusListener;
            return this;
        }
    }

    public /* synthetic */ PaytmOverflowMenu(Context context, MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mY3jR);
    }

    public static final void bsO5Vo(PaytmOverflowMenu paytmOverflowMenu, View view, OverflowMenuAnchor overflowMenuAnchor) {
        paytmOverflowMenu.qLLw0g(view);
        int iELbhX59K = paytmOverflowMenu.builder.eLbhX59K();
        if (iELbhX59K == 0 || iELbhX59K == 1) {
            overflowMenuAnchor.setRotation(0.0f);
            overflowMenuAnchor.setX(paytmOverflowMenu.getArrowConstraintPositionX());
            overflowMenuAnchor.setY(paytmOverflowMenu.getCardView().getY() - paytmOverflowMenu.anchorHeight);
        } else if (iELbhX59K == 2 || iELbhX59K == 3) {
            overflowMenuAnchor.setRotation(180.0f);
            overflowMenuAnchor.setX(paytmOverflowMenu.getArrowConstraintPositionX());
            overflowMenuAnchor.setY(paytmOverflowMenu.getCardView().getY() + paytmOverflowMenu.getCardView().getHeight());
        }
    }

    public static final void c1pvtY(PaytmOverflowMenu paytmOverflowMenu, View view) {
        Function0 function0 = paytmOverflowMenu.onTooltipClick;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final Unit eTQUrp(View view, PaytmOverflowMenu paytmOverflowMenu) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int iELbhX59K = paytmOverflowMenu.builder.eLbhX59K();
        if (iELbhX59K == 0) {
            PopupWindow popupWindow = paytmOverflowMenu.popupWindow;
            int i10 = rect.right;
            int i11 = rect.left;
            popupWindow.showAsDropDown(view, (int) (((((i10 + i11) / 2) - i11) - ((int) paytmOverflowMenu.getMinArrowPosition())) - paytmOverflowMenu.anchorHalfWidth), 0, 8388611);
        } else if (iELbhX59K == 1) {
            PopupWindow popupWindow2 = paytmOverflowMenu.popupWindow;
            int i12 = rect.right;
            popupWindow2.showAsDropDown(view, (int) ((((-(i12 - ((rect.left + i12) / 2))) + ((int) paytmOverflowMenu.getMinArrowPosition())) + paytmOverflowMenu.anchorWidth) - paytmOverflowMenu.anchorHalfWidth), 0, 8388613);
        } else if (iELbhX59K == 2) {
            PopupWindow popupWindow3 = paytmOverflowMenu.popupWindow;
            int i13 = rect.right;
            int i14 = rect.left;
            popupWindow3.showAsDropDown(view, (int) (((((i13 + i14) / 2) - i14) - ((int) paytmOverflowMenu.getMinArrowPosition())) - paytmOverflowMenu.anchorHalfWidth), 0, 8388611);
        } else if (iELbhX59K == 3) {
            PopupWindow popupWindow4 = paytmOverflowMenu.popupWindow;
            int i15 = rect.right;
            popupWindow4.showAsDropDown(view, (int) (((-(i15 - ((rect.left + i15) / 2))) + (paytmOverflowMenu.getMinArrowPosition() + paytmOverflowMenu.anchorWidth)) - paytmOverflowMenu.anchorHalfWidth), 0, 8388613);
        }
        paytmOverflowMenu.uYRSwDm(paytmOverflowMenu.popupWindow);
        return Unit.INSTANCE;
    }

    private final OverflowMenuAnchor getAnchorView() {
        return (OverflowMenuAnchor) this.anchorView.getValue();
    }

    private final float getArrowConstraintPositionX() {
        float minArrowPosition = getMinArrowPosition();
        float popupWindowMeasuredWidth = (getPopupWindowMeasuredWidth() - this.anchorWidth) - minArrowPosition;
        int iELbhX59K = this.builder.eLbhX59K();
        return (iELbhX59K == 1 || iELbhX59K == 3) ? popupWindowMeasuredWidth : minArrowPosition;
    }

    private final MaterialCardView getCardView() {
        return (MaterialCardView) this.cardView.getValue();
    }

    private final String getDisplayStatus() {
        return (String) this.displayStatus.getValue();
    }

    private final LinearLayout getLayoutPopUp() {
        return (LinearLayout) this.layoutPopUp.getValue();
    }

    private final float getMinArrowPosition() {
        return this.anchorWidth * this.alignAnchorPaddingRatio;
    }

    private final int getPopupWindowMeasuredWidth() {
        return RangesKt.coerceIn(getRootView().getMeasuredWidth(), this.overflowMenuMinWidth, this.overflowMenuMaxWidth);
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue();
    }

    public static final String mTWLV() {
        return "There is not enough room on screen to show the overflow menu, the specified orientation is ignored and the overflow menu will anchor itself such that it is visible.";
    }

    public static final LinearLayout oyaOvpOs(PaytmOverflowMenu paytmOverflowMenu) {
        return (LinearLayout) paytmOverflowMenu.findViewById(Kc.W7Cnq5.layoutPopUp);
    }

    public static final OverflowMenuAnchor q1ORKN(PaytmOverflowMenu paytmOverflowMenu) {
        return (OverflowMenuAnchor) paytmOverflowMenu.findViewById(Kc.W7Cnq5.overflowMenuAnchor);
    }

    public static final void rtsRj(PaytmOverflowMenu paytmOverflowMenu) {
        Function0 function0 = paytmOverflowMenu.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final RecyclerView sMxPLer(PaytmOverflowMenu paytmOverflowMenu) {
        return (RecyclerView) paytmOverflowMenu.findViewById(Kc.W7Cnq5.overflowMenuRecyclerView);
    }

    public static final MaterialCardView uTIfLNK0(PaytmOverflowMenu paytmOverflowMenu) {
        return (MaterialCardView) paytmOverflowMenu.findViewById(Kc.W7Cnq5.overflowMenuCard);
    }

    public final void eImdmIyv(final View baseView) {
        Intrinsics.checkNotNullParameter(baseView, "baseView");
        mK94T(baseView, new Function0() { // from class: net.one97.paytm.design.element.EmRtIy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmOverflowMenu.eTQUrp(baseView, this);
            }
        });
    }

    public final int getAnchorHeight() {
        return this.anchorHeight;
    }

    public final int getAnchorWidth() {
        return this.anchorWidth;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function0<Unit> getOnTooltipClick() {
        return this.onTooltipClick;
    }

    public final int getOverflowMenuMaxWidth() {
        return this.overflowMenuMaxWidth;
    }

    public final int getOverflowMenuMinWidth() {
        return this.overflowMenuMinWidth;
    }

    public final int getOverflowMenuOrientation() {
        return this.builder.eLbhX59K();
    }

    public final RecyclerView getOverflowMenuRecyclerView() {
        return getRecyclerView();
    }

    public final void jAM6dcNA() {
        PopupWindow popupWindow = this.popupWindow;
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: net.one97.paytm.design.element.TYys0Y
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                PaytmOverflowMenu.rtsRj(this.njNibPNp);
            }
        });
    }

    public final void mK94T(View baseView, Function0 block) {
        if (this.popupWindow.isShowing() || this.isContainerDestroyed) {
            return;
        }
        Context context = this.parentContext;
        if (!((context instanceof Activity) && ((Activity) context).isFinishing()) && this.popupWindow.getContentView().getParent() == null && androidx.core.view.B7egvu.hOK23P5(baseView)) {
            getRootView().measure(0, 0);
            this.popupWindow.setWidth(getPopupWindowMeasuredWidth());
            this.popupWindow.setHeight(rJCQt16(this.popupWindow.getMaxAvailableHeight(baseView)));
            n84TFkA9(baseView);
            block.invoke();
        }
    }

    public final void n84TFkA9(final View baseView) {
        final OverflowMenuAnchor anchorView = getAnchorView();
        getCardView().post(new Runnable() { // from class: net.one97.paytm.design.element.LoLNhIF
            @Override // java.lang.Runnable
            public final void run() {
                PaytmOverflowMenu.bsO5Vo(this.njNibPNp, baseView, anchorView);
            }
        });
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        this.isContainerDestroyed = true;
        yxejkub();
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE)
    public final void onPause() {
        yxejkub();
    }

    public final void qLLw0g(View baseView) {
        Rect rect = new Rect();
        baseView.getGlobalVisibleRect(rect);
        int[] iArr = {0, 0};
        this.popupWindow.getContentView().getLocationOnScreen(iArr);
        if (this.builder.eLbhX59K() == 0 && iArr[1] < rect.bottom) {
            this.builder.ivfTYNl(2);
            Pc.N1vNRFSd n1vNRFSdAXYSYCVY = this.builder.aXYSYCVY();
            if (n1vNRFSdAXYSYCVY != null) {
                n1vNRFSdAXYSYCVY.eszJ2B0a(getDisplayStatus());
                return;
            }
            return;
        }
        if (this.builder.eLbhX59K() == 1 && iArr[1] < rect.bottom) {
            this.builder.ivfTYNl(3);
            Pc.N1vNRFSd n1vNRFSdAXYSYCVY2 = this.builder.aXYSYCVY();
            if (n1vNRFSdAXYSYCVY2 != null) {
                n1vNRFSdAXYSYCVY2.eszJ2B0a(getDisplayStatus());
                return;
            }
            return;
        }
        if (this.builder.eLbhX59K() == 3 && iArr[1] > rect.top) {
            this.builder.ivfTYNl(1);
            Pc.N1vNRFSd n1vNRFSdAXYSYCVY3 = this.builder.aXYSYCVY();
            if (n1vNRFSdAXYSYCVY3 != null) {
                n1vNRFSdAXYSYCVY3.eszJ2B0a(getDisplayStatus());
                return;
            }
            return;
        }
        if (this.builder.eLbhX59K() != 2 || iArr[1] <= rect.top) {
            return;
        }
        this.builder.ivfTYNl(0);
        Pc.N1vNRFSd n1vNRFSdAXYSYCVY4 = this.builder.aXYSYCVY();
        if (n1vNRFSdAXYSYCVY4 != null) {
            n1vNRFSdAXYSYCVY4.eszJ2B0a(getDisplayStatus());
        }
    }

    public final int rJCQt16(int maxAvailableHeight) {
        return RangesKt.coerceAtMost(getMeasuredHeight(), maxAvailableHeight);
    }

    public final void setArrowColor(int color) {
        getAnchorView().setAnchorColor(color);
    }

    public final void setOnDismiss(Function0<Unit> function0) {
        this.onDismiss = function0;
    }

    public final void setOnTooltipClick(Function0<Unit> function0) {
        this.onTooltipClick = function0;
    }

    public final void setOverFlowMenuOrientation(int orientation) {
        this.builder.ivfTYNl(orientation);
    }

    public final void setOverflowWidth(int dimen) {
        this.overflowMenuMinWidth = dimen;
        this.overflowMenuMaxWidth = dimen;
    }

    public final void setPopupBackground(int color) {
        getCardView().setCardBackgroundColor(color);
    }

    public final void setToolTipData(int imageRes, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout layoutPopUp = getLayoutPopUp();
        if (layoutPopUp != null) {
            layoutPopUp.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(Kc.W7Cnq5.image_icon);
        PaytmTextView paytmTextView = (PaytmTextView) findViewById(Kc.W7Cnq5.tv_label);
        imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), imageRes));
        paytmTextView.setText(text);
        LinearLayout layoutPopUp2 = getLayoutPopUp();
        if (layoutPopUp2 != null) {
            layoutPopUp2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.design.element.ZwLPSrZ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaytmOverflowMenu.c1pvtY(this.njNibPNp, view);
                }
            });
        }
    }

    public final void uYRSwDm(PopupWindow popupWindow) {
        View rootView = popupWindow.getContentView().getRootView();
        Object systemService = popupWindow.getContentView().getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.flags |= 2;
        layoutParams2.dimAmount = this.popupWindow.isShowing() ? 0.3f : 0.0f;
        windowManager.updateViewLayout(rootView, layoutParams2);
    }

    public final void yxejkub() {
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaytmOverflowMenu(Context context, MY3jR mY3jR) {
        super(context);
        this.parentContext = context;
        this.builder = mY3jR;
        this.anchorView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.PUGL0nwi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmOverflowMenu.q1ORKN(this.njNibPNp);
            }
        });
        this.cardView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Uax1Qkb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmOverflowMenu.uTIfLNK0(this.njNibPNp);
            }
        });
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.WEiZIW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmOverflowMenu.sMxPLer(this.njNibPNp);
            }
        });
        this.layoutPopUp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.JmDWKvbs
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmOverflowMenu.oyaOvpOs(this.njNibPNp);
            }
        });
        this.displayStatus = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.XHtY1tQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmOverflowMenu.mTWLV();
            }
        });
        this.overflowMenuMinWidth = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.overflow_menu_min_width);
        this.overflowMenuMaxWidth = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.overflow_menu_max_width);
        this.anchorHeight = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.anchor_height);
        int iAXYSYCVY = Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.anchor_width);
        this.anchorWidth = iAXYSYCVY;
        this.anchorHalfWidth = iAXYSYCVY * 0.5f;
        this.alignAnchorPaddingRatio = 1.2f;
        this.popupWindow = new PopupWindow(getRootView(), -2, -2);
        LayoutInflater.from(context).inflate(Kc.GU39Hcg.paytm_overflow_menu, this);
        setFitsSystemWindows(false);
        jAM6dcNA();
        if (context instanceof androidx.lifecycle.RkdvoZ) {
            ((androidx.lifecycle.RkdvoZ) context).getLifecycle().eszJ2B0a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if ((child instanceof MaterialCardView) || (child instanceof OverflowMenuAnchor)) {
            super.addView(child, index, params);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        if ((child instanceof MaterialCardView) || (child instanceof OverflowMenuAnchor)) {
            super.addView(child, params);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode tintMode) {
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }
}
