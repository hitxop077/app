package Sl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CJRCircleImageViewV8;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeInvoiceAndUtilityOptionsView;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseRechargeOrderPaymentDetailsView;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargeFooterPaytmTrustView;
import net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargePromotionalBannerView;
import net.one97.paytm.recharge.ordersummary.widget.CJROtherRechargeItemsWidget;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFInterface;
import p298jm.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Needs to be merged with FJRSuccessRechargeOrderSummaryFragmentV8")
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 \u0093\u00012\u00020\u00012\u00020\u0002:\u0002\u0094\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\tJ1\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\"\u0010!J!\u0010#\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b%\u0010\tJ\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b(\u0010\tJ\u0019\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b,\u0010-J\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b3\u00104J\u001b\u00105\u001a\u0004\u0018\u00010+2\b\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b5\u00104J\u000f\u00107\u001a\u000206H\u0014¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0004¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b<\u0010=J?\u0010B\u001a\u00020\u00072\u0016\u0010@\u001a\u0012\u0012\u0004\u0012\u00020+0>j\b\u0012\u0004\u0012\u00020+`?2\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u0002060>j\b\u0012\u0004\u0012\u000206`?H\u0014¢\u0006\u0004\bB\u0010CJO\u0010G\u001a\u00020\u00072\u0006\u0010E\u001a\u00020D2\u0016\u0010@\u001a\u0012\u0012\u0004\u0012\u00020+0>j\b\u0012\u0004\u0012\u00020+`?2\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u0002060>j\b\u0012\u0004\u0012\u000206`?2\u0006\u0010F\u001a\u00020\u0002H\u0014¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\bI\u0010\tJ\u0019\u0010K\u001a\u00020\u00072\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bK\u0010\tJ\u0019\u0010L\u001a\u00020\u00072\b\u0010J\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bL\u0010\tJ\u000f\u0010M\u001a\u000206H\u0015¢\u0006\u0004\bM\u00108J\u000f\u0010N\u001a\u000200H\u0014¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\bP\u0010\tJ\r\u0010Q\u001a\u00020\u0007¢\u0006\u0004\bQ\u0010\u0004J\u0017\u0010S\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u0005H\u0014¢\u0006\u0004\bS\u0010\tJ\u0015\u0010T\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u0005¢\u0006\u0004\bT\u0010\tJ\u0019\u0010U\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bU\u0010\tJ=\u0010\\\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010V\u001a\u0002062\b\u0010W\u001a\u0004\u0018\u00010\n2\u0006\u0010Y\u001a\u00020X2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0014¢\u0006\u0004\b\\\u0010]R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR$\u0010k\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010e\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\tR\u0018\u0010m\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010eR\"\u0010u\u001a\u00020n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010pR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010/\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0015\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u0010:R*\u0010\u008a\u0001\u001a\u00030\u0083\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R,\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0095\u0001"}, d2 = {"LSl/GU39Hcg;", "Lhm/AAnYcst;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "rootView", "", "eeNMl", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "container", "Landroid/graphics/Rect;", "scrollBounds", "ii763sXT", "(Landroid/view/ViewGroup;Landroid/graphics/Rect;)Landroid/view/View;", "ujRx4Hw0", SFConstants.VIEW, "bPMWP", "imgRechargeAmount", "needHelpView", "paymentReminderView", "Landroid/widget/LinearLayout;", "containerDetails", "dtqdTx", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/widget/LinearLayout;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "lJbmTkk", "nXpFZpm", "(Landroid/view/View;Landroid/os/Bundle;)V", "r3XKhbvb", "rVUZ0kT", "onResume", "hTBFqFPh", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", Ac.RFQ3AA8.GTM_KEY_PRODUCT_DETAIL_ECOMMERCE_EVENT, "", "nixfT0", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "Landroid/text/SpannableString;", "bbm3Ae8Q", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Landroid/text/SpannableString;", "egPsQi", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/lang/String;", "b2Rm3GCi", "", "xUx1Ru", "()I", "k5jtefQd", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "v", "oBgel", "(Landroid/view/View;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "options", "optionIcons", "verQq", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "Landroid/content/Context;", "context", "optionsViewOnClickListener", "l67YuttP", "(Landroid/content/Context;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroid/view/View$OnClickListener;)V", "yx4qN1St", "viewDetailsBtn", "aIDER", "s6YWl", "aDAs2Wj", "zHXKq7", "()Landroid/text/SpannableString;", "yuVF0a", "yCg4C59z", "bannerView", "ag50RLn1", "kNsovV", "onClick", "index", "parentLayout", "Landroid/widget/LinearLayout$LayoutParams;", "layoutParams", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "mFloatingBarWidgetHandler", "jMuFaJ", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ILandroid/view/ViewGroup;Landroid/widget/LinearLayout$LayoutParams;Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;)V", "cOkM2", "Landroid/graphics/Rect;", "zqnm7T", "()Landroid/graphics/Rect;", "hYBrF", "(Landroid/graphics/Rect;)V", "sRtu3PUY", "Landroid/view/View;", "viewDetailsBtnView", "ytgMq", "wfoNLtWI", "()Landroid/view/View;", "hmKWj3", "bannerStatusView", "lw3QOa", "firstInvisibleView", "", "qLTwSRg", "Z", "qCGxj", "()Z", "vpxfL5", "(Z)V", "isShowingStatusBanner", "kEFka3", "isShowingViewDetailsBtn", "nhkrxQ", "Landroid/widget/LinearLayout;", "iQdQxA", "()Landroid/widget/LinearLayout;", "bglEEIR", "(Landroid/widget/LinearLayout;)V", "gzG2nSGx", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "eLTtT", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "qi41xwp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "aunfN", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "gPR8wSDL", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "ydWkWRd", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "viewModel", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeInvoiceAndUtilityOptionsView;", "lxTJQA", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeInvoiceAndUtilityOptionsView;", "getMUtilityOptionsView", "()Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeInvoiceAndUtilityOptionsView;", "setMUtilityOptionsView", "(Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeInvoiceAndUtilityOptionsView;)V", "mUtilityOptionsView", "c7YX1WU9", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GU39Hcg extends p237hm.AAnYcst implements View.OnClickListener {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Rect scrollBounds;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public CJROrderedCart orderedCart;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean isShowingViewDetailsBtn;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public View firstInvisibleView;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public CJRBaseRechargeInvoiceAndUtilityOptionsView mUtilityOptionsView;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public LinearLayout containerDetails;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean isShowingStatusBanner;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public View viewDetailsBtnView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public View bannerStatusView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view) {
            this.eszJ2B0a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ObjectAnimator.ofFloat(this.eszJ2B0a, (Property<View, Float>) View.TRANSLATION_Y, 0.0f).start();
        }
    }

    /* JADX INFO: renamed from: Sl.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0183GU39Hcg extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;

        public C0183GU39Hcg(View view) {
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            GU39Hcg.this.isShowingViewDetailsBtn = true;
            View view = this.aXYSYCVY;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;

        public LNd998w(View view) {
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.aXYSYCVY.setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            GU39Hcg gU39Hcg = GU39Hcg.this;
            gU39Hcg.s6YWl(gU39Hcg.viewDetailsBtnView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;

        public N1vNRFSd(View view) {
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            View view = this.aXYSYCVY;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            GU39Hcg.this.isShowingViewDetailsBtn = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ LinearLayout eLbhX59K;
        public final /* synthetic */ View eszJ2B0a;
        public final /* synthetic */ GU39Hcg ivfTYNl;
        public final /* synthetic */ View zDWsfFRp;

        public RFQ3AA8(View view, View view2, LinearLayout linearLayout, View view3, GU39Hcg gU39Hcg) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = view2;
            this.eLbhX59K = linearLayout;
            this.zDWsfFRp = view3;
            this.ivfTYNl = gU39Hcg;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (this.ivfTYNl.getScrollBounds() != null) {
                GU39Hcg gU39Hcg = this.ivfTYNl;
                LinearLayout linearLayout = this.eLbhX59K;
                Rect scrollBounds = gU39Hcg.getScrollBounds();
                Intrinsics.checkNotNull(scrollBounds);
                if (gU39Hcg.ujRx4Hw0(linearLayout, scrollBounds) == null) {
                    GU39Hcg gU39Hcg2 = this.ivfTYNl;
                    gU39Hcg2.aIDER(gU39Hcg2.viewDetailsBtnView);
                    return;
                }
            }
            GU39Hcg gU39Hcg3 = this.ivfTYNl;
            gU39Hcg3.s6YWl(gU39Hcg3.viewDetailsBtnView);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setVisibility(0);
            this.aXYSYCVY.setVisibility(0);
            this.eLbhX59K.setVisibility(0);
            View view = this.zDWsfFRp;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AnimatorListenerAdapter {
        public final /* synthetic */ GU39Hcg aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public W7Cnq5(View view, GU39Hcg gU39Hcg) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = gU39Hcg;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            GU39Hcg gU39Hcg = this.aXYSYCVY;
            gU39Hcg.aIDER(gU39Hcg.viewDetailsBtnView);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View gmzPK;
        public final /* synthetic */ ScrollView njNibPNp;
        public final /* synthetic */ GU39Hcg vo5p9AUA;

        public XbU7b(ScrollView scrollView, GU39Hcg gU39Hcg, View view) {
            this.njNibPNp = scrollView;
            this.vo5p9AUA = gU39Hcg;
            this.gmzPK = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = this.njNibPNp.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            this.vo5p9AUA.hYBrF(new Rect());
            this.njNibPNp.getHitRect(this.vo5p9AUA.getScrollBounds());
            int[] iArr = {0, 0};
            this.njNibPNp.getLocationOnScreen(iArr);
            Rect scrollBounds = this.vo5p9AUA.getScrollBounds();
            if (scrollBounds != null) {
                scrollBounds.left = iArr[0];
            }
            Rect scrollBounds2 = this.vo5p9AUA.getScrollBounds();
            if (scrollBounds2 != null) {
                scrollBounds2.top = iArr[1];
            }
            this.vo5p9AUA.yuVF0a(this.gmzPK);
            GU39Hcg gU39Hcg = this.vo5p9AUA;
            ScrollView scrollView = this.njNibPNp;
            Rect scrollBounds3 = gU39Hcg.getScrollBounds();
            Intrinsics.checkNotNull(scrollBounds3);
            gU39Hcg.firstInvisibleView = gU39Hcg.ii763sXT(scrollView, scrollBounds3);
        }
    }

    public static final void bnJzqfq(GU39Hcg gU39Hcg) {
        View view = gU39Hcg.viewDetailsBtnView;
        View viewFindViewById = view != null ? view.findViewById(VVpVRy.container_btn) : null;
        Intrinsics.checkNotNull(viewFindViewById);
        gU39Hcg.bPMWP(viewFindViewById);
    }

    public static final void hKDYFgjB(GU39Hcg gU39Hcg, TextView textView) {
        Rect rect = gU39Hcg.scrollBounds;
        if (rect != null) {
            if (!textView.getLocalVisibleRect(rect) && !gU39Hcg.isShowingStatusBanner) {
                gU39Hcg.isShowingStatusBanner = true;
                View view = gU39Hcg.bannerStatusView;
                Intrinsics.checkNotNull(view);
                gU39Hcg.ag50RLn1(view);
            } else if (textView.getLocalVisibleRect(gU39Hcg.scrollBounds) && gU39Hcg.isShowingStatusBanner) {
                gU39Hcg.isShowingStatusBanner = false;
                View view2 = gU39Hcg.bannerStatusView;
                Intrinsics.checkNotNull(view2);
                gU39Hcg.kNsovV(view2);
            }
            if (gU39Hcg.viewDetailsBtnView != null) {
                LinearLayout linearLayout = gU39Hcg.containerDetails;
                Intrinsics.checkNotNull(linearLayout);
                Rect rect2 = gU39Hcg.scrollBounds;
                Intrinsics.checkNotNull(rect2);
                if (gU39Hcg.ujRx4Hw0(linearLayout, rect2) == null) {
                    gU39Hcg.aIDER(gU39Hcg.viewDetailsBtnView);
                } else {
                    gU39Hcg.s6YWl(gU39Hcg.viewDetailsBtnView);
                }
            }
        }
    }

    public static final void l9JoL(View view) {
        view.setEnabled(true);
    }

    public static final void o5jRF(GU39Hcg gU39Hcg, ScrollView scrollView, final View view) {
        view.setEnabled(false);
        view.postDelayed(new Runnable() { // from class: Sl.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                GU39Hcg.l9JoL(view);
            }
        }, 200L);
        int[] iArr = {0, 0};
        View view2 = gU39Hcg.firstInvisibleView;
        if (view2 != null) {
            view2.getLocationOnScreen(iArr);
        }
        scrollView.smoothScrollTo(0, iArr[1]);
    }

    public static final void oTNo2(GU39Hcg gU39Hcg, CJROrderedCart cJROrderedCart, View v10) {
        CJROrderSummaryProductDetail productDetail;
        Intrinsics.checkNotNullParameter(v10, "v");
        if (v10.getId() != gU39Hcg.xUx1Ru()) {
            gU39Hcg.oBgel(v10, cJROrderedCart);
            return;
        }
        Bv3FS.MY3jR.eszJ2B0a(gU39Hcg.gPR8wSDL(), "pay_another_bill_clicked", Ac.RFQ3AA8.GTM_VALUE_BOTTOM_HOME_WIDGET_EVENT_CATEGORY, null, null, 12, null);
        String strValueOf = String.valueOf((cJROrderedCart == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : Long.valueOf(productDetail.getCategoryId()));
        if (!gU39Hcg.gPR8wSDL().getIsFromPostPaymentScreen()) {
            AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity = gU39Hcg.getMBaseOrderSummaryActivity();
            if (mBaseOrderSummaryActivity != null) {
                Intrinsics.checkNotNull(cJROrderedCart);
                CJRBaseOrderSummaryActivity.iKLSkMU1(mBaseOrderSummaryActivity, cJROrderedCart, true, false, false, 12, null);
                return;
            }
            return;
        }
        if (!CJRRechargeUtilities.INSTANCE.getCategoryIdUrl().containsKey(strValueOf)) {
            AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity2 = gU39Hcg.getMBaseOrderSummaryActivity();
            if (mBaseOrderSummaryActivity2 != null) {
                mBaseOrderSummaryActivity2.dUMDR3(null, true);
                return;
            }
            return;
        }
        AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity3 = gU39Hcg.getMBaseOrderSummaryActivity();
        if (mBaseOrderSummaryActivity3 != null) {
            Intrinsics.checkNotNull(cJROrderedCart);
            CJRBaseOrderSummaryActivity.iKLSkMU1(mBaseOrderSummaryActivity3, cJROrderedCart, true, false, false, 12, null);
        }
    }

    public static final void zLvhw(GU39Hcg gU39Hcg, View view) {
        ArrayList<CJROrderedCart> orderedCartList;
        try {
            Intrinsics.checkNotNull(view);
            CJROrderSummary mOrderSummary = gU39Hcg.getMOrderSummary();
            gU39Hcg.oBgel(view, (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(0));
        } catch (IndexOutOfBoundsException e10) {
            e10.getMessage();
        } catch (NullPointerException e11) {
            e11.getMessage();
        }
    }

    public int aDAs2Wj() {
        return gPR8wSDL().baBvqf(false);
    }

    public void aIDER(View viewDetailsBtn) {
        if (this.viewDetailsBtnView == null || !this.isShowingViewDetailsBtn) {
            return;
        }
        int[] iArr = {0, 0};
        if (viewDetailsBtn != null) {
            viewDetailsBtn.getLocationOnScreen(iArr);
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewDetailsBtn, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 1.0f, 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 0.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.addListener(new N1vNRFSd(viewDetailsBtn));
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void ag50RLn1(View bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bannerView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.addListener(new W7Cnq5(bannerView, this));
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public String b2Rm3GCi(CJROrderedCart orderedCart) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        if (gPR8wSDL().getIsFromPostPaymentScreen()) {
            if (StringsKt.equals("postpaid", (orderedCart == null || (productDetail2 = orderedCart.getProductDetail()) == null || (attributes2 = productDetail2.getAttributes()) == null) ? null : attributes2.getPaytype(), true)) {
                Context context = getContext();
                if (context != null) {
                    return context.getString(Gyx10a.extra_option_pay_another_bill);
                }
                return null;
            }
            Context context2 = getContext();
            if (context2 != null) {
                return context2.getString(Gyx10a.extra_option_do_another_recharge);
            }
            return null;
        }
        if (StringsKt.equals("postpaid", (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getPaytype(), true)) {
            Context context3 = getContext();
            if (context3 != null) {
                return context3.getString(Gyx10a.extra_option_pay_again);
            }
            return null;
        }
        Context context4 = getContext();
        if (context4 != null) {
            return context4.getString(Gyx10a.extra_option_recharge_again);
        }
        return null;
    }

    public final void bPMWP(View view) {
        view.getY();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, -Lx1jI.bsO5Vo(10), 0.0f);
        objectAnimatorOfFloat.setDuration(700L);
        objectAnimatorOfFloat.setRepeatCount(3);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new AAnYcst(view));
        objectAnimatorOfFloat.start();
    }

    public SpannableString bbm3Ae8Q(CJROrderedCart orderedCart) {
        String operatorDisplayLabel;
        String rechargeNumber;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String str = "";
        if (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) {
            operatorDisplayLabel = "";
        }
        StringBuilder sb2 = new StringBuilder(operatorDisplayLabel);
        sb2.append(TextUtils.isEmpty(operatorDisplayLabel) ? "" : " - ");
        if (orderedCart != null && (rechargeNumber = orderedCart.getRechargeNumber()) != null) {
            str = rechargeNumber;
        }
        sb2.append(str);
        return new SpannableString(sb2.toString());
    }

    public final void bglEEIR(LinearLayout linearLayout) {
        this.containerDetails = linearLayout;
    }

    public final void dtqdTx(View imgRechargeAmount, View needHelpView, View paymentReminderView, LinearLayout containerDetails) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder;
        imgRechargeAmount.setVisibility(8);
        needHelpView.setVisibility(4);
        if (paymentReminderView != null) {
            paymentReminderView.setVisibility(4);
        }
        containerDetails.setVisibility(4);
        Property property = View.ALPHA;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f, 1.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(imgRechargeAmount, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2, PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new BounceInterpolator());
        objectAnimatorOfPropertyValuesHolder2.setDuration(1000L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(needHelpView, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder3.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder3.setDuration(700L);
        if (paymentReminderView != null) {
            objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(paymentReminderView, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 0.0f, 1.0f));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfPropertyValuesHolder.setDuration(700L);
        } else {
            objectAnimatorOfPropertyValuesHolder = null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(containerDetails, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property3, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder4.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder4.setDuration(700L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new RFQ3AA8(imgRechargeAmount, needHelpView, containerDetails, paymentReminderView, this));
        ArrayList arrayList = new ArrayList();
        arrayList.add(objectAnimatorOfPropertyValuesHolder2);
        arrayList.add(objectAnimatorOfPropertyValuesHolder3);
        arrayList.add(objectAnimatorOfPropertyValuesHolder4);
        if (paymentReminderView != null) {
            Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
            arrayList.add(objectAnimatorOfPropertyValuesHolder);
        }
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    public final CJROrderedCart eLTtT() {
        CJROrderedCart cJROrderedCart = this.orderedCart;
        if (cJROrderedCart != null) {
            return cJROrderedCart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderedCart");
        return null;
    }

    public final void eeNMl(View rootView) {
        String aggregateItemPrice;
        CJROrderedCart cJROrderedCart;
        View viewFindViewById = rootView.findViewById(VVpVRy.container_details);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        View viewFindViewById2 = rootView.findViewById(VVpVRy.logo);
        CJRCircleImageViewV8 cJRCircleImageViewV8 = viewFindViewById2 instanceof CJRCircleImageViewV8 ? (CJRCircleImageViewV8) viewFindViewById2 : null;
        View viewFindViewById3 = rootView.findViewById(VVpVRy.img_default);
        ImageView imageView = viewFindViewById3 instanceof ImageView ? (ImageView) viewFindViewById3 : null;
        View viewFindViewById4 = rootView.findViewById(VVpVRy.txt_recharge_status);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(VVpVRy.txt_recharge_amount);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(VVpVRy.txt_order_date_time);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById6;
        CJROrderSummary mOrderSummary = getMOrderSummary();
        Intrinsics.checkNotNull(mOrderSummary);
        ArrayList<CJROrderedCart> orderedCartList = mOrderSummary.getOrderedCartList();
        Intrinsics.checkNotNull(orderedCartList);
        CJROrderedCart cJROrderedCart2 = orderedCartList.get(0);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart2 != null ? cJROrderedCart2.getProductDetail() : null;
        CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
        Intrinsics.checkNotNull(cJROrderedCart2);
        String strYxejkub = cJROrderSummaryViewModelGPR8wSDL.yxejkub(cJROrderedCart2);
        if (!TextUtils.isEmpty(strYxejkub)) {
            if (cJRCircleImageViewV8 != null) {
                cJRCircleImageViewV8.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (cJRCircleImageViewV8 != null) {
                try {
                    ExtensionsKt.eLbhX59K(cJRCircleImageViewV8, strYxejkub);
                } catch (Exception unused) {
                }
            }
        } else if (!Lx1jI.eGN7m5(getContext())) {
            if (cJRCircleImageViewV8 != null) {
                cJRCircleImageViewV8.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
        textView.setText(nixfT0(productDetail));
        int i10 = Gyx10a.rupee_re;
        ArrayList<CJROrderedCart> orderedCartList2 = pLwVUFgf().getOrderedCartList();
        if (orderedCartList2 == null || (cJROrderedCart = orderedCartList2.get(0)) == null || (aggregateItemPrice = cJROrderedCart.getAggregateItemPrice()) == null) {
            aggregateItemPrice = "";
        }
        textView2.setText(getString(i10, Lx1jI.gA0EO(aggregateItemPrice)));
        CJROrderSummary mOrderSummary2 = getMOrderSummary();
        String strELbhX59K = Qq2TyU2J.eLbhX59K(mOrderSummary2 != null ? mOrderSummary2.getCreatedAt() : null, "hh:mm a, dd MMM yyyy");
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getFormattedOrderDate(...)");
        textView3.setText(StringsKt.replace$default(StringsKt.replace$default(strELbhX59K, "PM", "pm", false, 4, (Object) null), "AM", "am", false, 4, (Object) null));
    }

    public String egPsQi(CJROrderedCart orderedCart) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String operatorDisplayLabel;
        return (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) ? "" : operatorDisplayLabel;
    }

    public final CJROrderSummaryViewModel gPR8wSDL() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        if (cJROrderSummaryViewModel != null) {
            return cJROrderSummaryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public void hTBFqFPh(View rootView) {
        ArrayList<CJROrderedCart> orderedCartList;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(VVpVRy.container_details);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(VVpVRy.img_recharge_amount);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(VVpVRy.txt_recharge_number);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(VVpVRy.txt_recharge_operator);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(VVpVRy.txt_help);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById5;
        CJROrderSummary mOrderSummary = getMOrderSummary();
        CJROrderedCart cJROrderedCart = (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(0);
        textView.setText(bbm3Ae8Q(cJROrderedCart));
        textView2.setText(getString(Gyx10a.recharge_operator, egPsQi(cJROrderedCart), ""));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: Sl.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.zLvhw(this.njNibPNp, view);
            }
        });
        dtqdTx(imageView, textView3, null, linearLayout);
    }

    public final void hYBrF(Rect rect) {
        this.scrollBounds = rect;
    }

    public final void hmKWj3(View view) {
        this.bannerStatusView = view;
    }

    /* JADX INFO: renamed from: iQdQxA, reason: from getter */
    public final LinearLayout getContainerDetails() {
        return this.containerDetails;
    }

    public final View ii763sXT(ViewGroup container, Rect scrollBounds) {
        int childCount = container.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = container.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                Intrinsics.checkNotNull(childAt);
                if (!childAt.getLocalVisibleRect(scrollBounds)) {
                    return childAt;
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (viewGroup.getId() == VVpVRy.container_details || viewGroup.getId() == VVpVRy.container_main) {
                        return ii763sXT(viewGroup, scrollBounds);
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public void jMuFaJ(CJROrderedCart orderedCart, int index, ViewGroup parentLayout, LinearLayout.LayoutParams layoutParams, net.one97.paytm.recharge.ordersummary.widget.AAnYcst mFloatingBarWidgetHandler) {
        String string;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummaryProductDetail productDetail2;
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        int categoryId = (orderedCart == null || (productDetail2 = orderedCart.getProductDetail()) == null) ? 0 : (int) productDetail2.getCategoryId();
        if (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (string = Long.valueOf(productDetail.getVerticalId()).toString()) == null) {
            string = "";
        }
        String str = string;
        int iYxejkub = AL02fFI.yxejkub(categoryId);
        if (getActivity() != null) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            CJROrderSummary mOrderSummary = getMOrderSummary();
            String id2 = mOrderSummary != null ? mOrderSummary.getId() : null;
            CJROrderSummary mOrderSummary2 = getMOrderSummary();
            View postTxnCashBackView = cJRRechargeUtilities.getPostTxnCashBackView(activity, null, str, iYxejkub, id2, "order", mOrderSummary2 != null ? mOrderSummary2.getPaymentInfo() : null, mFloatingBarWidgetHandler != null ? mFloatingBarWidgetHandler.zDWsfFRp() : null);
            if (gPR8wSDL().cSo0B() && postTxnCashBackView != null) {
                if (parentLayout != null) {
                    parentLayout.addView(postTxnCashBackView, index, layoutParams);
                }
            } else if (gPR8wSDL().cSo0B()) {
                p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
                aAnYcstRtsRj.jAM6dcNA("loadCashbackOffersView postTxnView is null");
                aAnYcstRtsRj.rtsRj(p451om.N1vNRFSd.UI_DESCRIPTION);
                p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
                if (lNd998wRjljd6i != null) {
                    lNd998wRjljd6i.zPJpxWz("OS_CASHBACK_OFFERS");
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcstRtsRj);
            }
        }
    }

    public final void k5jtefQd(final CJROrderedCart orderedCart) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        verQq(arrayList, arrayList2);
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        l67YuttP(context, arrayList, arrayList2, new View.OnClickListener() { // from class: Sl.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.oTNo2(this.njNibPNp, orderedCart, view);
            }
        });
    }

    public final void kNsovV(View bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bannerView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 1.0f, 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 0.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(200L);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.addListener(new LNd998w(bannerView));
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void l67YuttP(Context context, ArrayList options, ArrayList optionIcons, View.OnClickListener optionsViewOnClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(optionIcons, "optionIcons");
        Intrinsics.checkNotNullParameter(optionsViewOnClickListener, "optionsViewOnClickListener");
        LinearLayout linearLayout = this.containerDetails;
        if (linearLayout != null) {
            CJRBaseRechargeInvoiceAndUtilityOptionsView cJRBaseRechargeInvoiceAndUtilityOptionsView = new CJRBaseRechargeInvoiceAndUtilityOptionsView(context, options, optionIcons, optionsViewOnClickListener);
            this.mUtilityOptionsView = cJRBaseRechargeInvoiceAndUtilityOptionsView;
            linearLayout.addView(cJRBaseRechargeInvoiceAndUtilityOptionsView);
        }
    }

    public void lJbmTkk(Bundle savedInstanceState) {
        if (getContext() instanceof p298jm.VVpVRy) {
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
            ((p298jm.VVpVRy) context).t6NhO2(true, this);
        }
        if (getContext() instanceof AJRechargeOrderSummaryActivity) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = (AJRechargeOrderSummaryActivity) context2;
            aJRechargeOrderSummaryActivity.jbJcSKo(0);
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
    }

    public void nXpFZpm(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(VVpVRy.container_details);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.containerDetails = (LinearLayout) viewFindViewById;
        eeNMl(view);
        hTBFqFPh(view);
        rVUZ0kT(view);
        r3XKhbvb(view);
    }

    public String nixfT0(CJROrderSummaryProductDetail productDetail) {
        String payTypeDisplayLabel;
        CJRAttributes attributes;
        int i10 = Gyx10a.recharge_order_status_success;
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (payTypeDisplayLabel = attributes.getPayTypeDisplayLabel()) == null) {
            payTypeDisplayLabel = "";
        }
        String string = getString(i10, payTypeDisplayLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p237hm.AAnYcst
    public void oBgel(View v10, CJROrderedCart orderedCart) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        Intrinsics.checkNotNullParameter(v10, "v");
        super.oBgel(v10, orderedCart);
        String operatorName = null;
        if (StringsKt.equals((orderedCart == null || (productDetail2 = orderedCart.getProductDetail()) == null || (attributes2 = productDetail2.getAttributes()) == null) ? null : attributes2.getService(), SFMiYa.URL_TYPE_METRO, true)) {
            if (orderedCart != null && (productDetail = orderedCart.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null) {
                operatorName = attributes.getOperatorName();
            }
            operatorName = "operator_name = " + operatorName;
        }
        String str = operatorName;
        int id2 = v10.getId();
        if (id2 == VVpVRy.txt_help || id2 == net.one97.paytm.recharge.Bv3FS.ic_help || id2 == VVpVRy.need_help) {
            Bv3FS.MY3jR.eszJ2B0a(gPR8wSDL(), "help_clicked", str, null, null, 12, null);
            return;
        }
        if (id2 == net.one97.paytm.recharge.Bv3FS.ic_recharge_download_invoice) {
            Bv3FS.MY3jR.eszJ2B0a(gPR8wSDL(), "download_invoice_clicked", str, null, null, 12, null);
            return;
        }
        if ((id2 == net.one97.paytm.recharge.Bv3FS.ic_book_again || id2 == net.one97.paytm.recharge.Bv3FS.ic_recharge_another_recharge) && orderedCart != null) {
            if (gPR8wSDL().bsO5Vo(orderedCart) || gPR8wSDL().bYzRfh(orderedCart)) {
                Bv3FS.MY3jR.eszJ2B0a(gPR8wSDL(), "try_again_clicked", null, null, null, 14, null);
            } else {
                Bv3FS.MY3jR.eszJ2B0a(gPR8wSDL(), "pay_another_bill_clicked", Ac.RFQ3AA8.GTM_VALUE_BOTTOM_HOME_WIDGET_EVENT_CATEGORY, null, null, 12, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String id2;
        super.onActivityCreated(savedInstanceState);
        if (getMBaseOrderSummaryActivity() == null) {
            CJRRechargeUtilities.INSTANCE.debugLog("FJRSuccessRechargeOrderSummaryFragment no implementation to get viewModel: Default returning to home");
            AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity = getMBaseOrderSummaryActivity();
            if (mBaseOrderSummaryActivity != null) {
                mBaseOrderSummaryActivity.dUMDR3(null, true);
                return;
            }
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("FJRSuccessRechargeOrderSummaryFragment get viewModel from Activity");
        AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity2 = getMBaseOrderSummaryActivity();
        Intrinsics.checkNotNull(mBaseOrderSummaryActivity2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
        ydWkWRd(mBaseOrderSummaryActivity2.baBvqf());
        tGEOvI2(gPR8wSDL().getOrderSummary());
        CJROrderedCart cJROrderedCartZnIff = gPR8wSDL().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        qi41xwp(cJROrderedCartZnIff);
        CJROrderedCart cJROrderedCartELTtT = eLTtT();
        CJROrderSummary mOrderSummary = getMOrderSummary();
        cJROrderedCartELTtT.setOrderId(mOrderSummary != null ? mOrderSummary.getId() : null);
        lJbmTkk(savedInstanceState);
        if (getView() != null) {
            View view = getView();
            Intrinsics.checkNotNull(view);
            nXpFZpm(view, savedInstanceState);
        }
        if (getActivity() == null || !gPR8wSDL().getIsFromPostPaymentScreen() || !StringsKt.equals("7", eLTtT().getItemStatus(), true) || gPR8wSDL().getIsStoreFrontEventNotify()) {
            return;
        }
        CJROrderSummary mOrderSummary2 = getMOrderSummary();
        if (TextUtils.isEmpty(mOrderSummary2 != null ? mOrderSummary2.getId() : null)) {
            return;
        }
        try {
            SFInterface sFInterface = SFInterface.INSTANCE;
            CJROrderSummary mOrderSummary3 = getMOrderSummary();
            if (mOrderSummary3 == null || (id2 = mOrderSummary3.getId()) == null) {
                id2 = "";
            }
            sFInterface.notifySuccessTransaction(id2);
            gPR8wSDL().mpAwBV(true);
            CJROrderSummary mOrderSummary4 = getMOrderSummary();
            if (mOrderSummary4 != null) {
                mOrderSummary4.getId();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        String name;
        ArrayList<CJROrderedCart> orderedCartList2;
        CJROrderedCart cJROrderedCart2;
        CJROrderSummaryProductDetail productDetail;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.share;
        if (numValueOf != null && numValueOf.intValue() == i10 && (getContext() instanceof p298jm.VVpVRy)) {
            CJROrderSummary mOrderSummary = getMOrderSummary();
            CJRAttributes attributes = (mOrderSummary == null || (orderedCartList2 = mOrderSummary.getOrderedCartList()) == null || (cJROrderedCart2 = orderedCartList2.get(0)) == null || (productDetail = cJROrderedCart2.getProductDetail()) == null) ? null : productDetail.getAttributes();
            String str = "";
            if (StringsKt.equals(Ac.RFQ3AA8.VERTICAL_CREDIT_CARD, attributes != null ? attributes.getPaytype() : null, true)) {
                try {
                    Ql.AAnYcst.eszJ2B0a.eLbhX59K(getContext(), Ac.RFQ3AA8.GTM_EVENT_CREDIT_CARD_SHARE_CLICKED, "");
                } catch (Throwable unused) {
                }
            }
            if (StringsKt.equals(attributes != null ? attributes.getService() : null, SFMiYa.URL_TYPE_METRO, true)) {
                try {
                    Bv3FS.MY3jR.eszJ2B0a(gPR8wSDL(), "metro_qr_share_click", "operator_name = " + (attributes != null ? attributes.getOperatorName() : null), null, null, 12, null);
                } catch (Throwable unused2) {
                }
            }
            Object context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
            p298jm.VVpVRy vVpVRy = (p298jm.VVpVRy) context;
            CJROrderSummary mOrderSummary2 = getMOrderSummary();
            if (mOrderSummary2 != null && (orderedCartList = mOrderSummary2.getOrderedCartList()) != null && (cJROrderedCart = orderedCartList.get(0)) != null && (name = cJROrderedCart.getName()) != null) {
                str = name;
            }
            View view = getView();
            vVpVRy.jwHWK(str, view != null ? view.findViewById(VVpVRy.container_main) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_success_recharge_order_summary, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AJRechargeOrderSummaryActivity mBaseOrderSummaryActivity = getMBaseOrderSummaryActivity();
        if (mBaseOrderSummaryActivity != null) {
            mBaseOrderSummaryActivity.gYrer6();
        }
    }

    /* JADX INFO: renamed from: qCGxj, reason: from getter */
    public final boolean getIsShowingStatusBanner() {
        return this.isShowingStatusBanner;
    }

    public final void qi41xwp(CJROrderedCart cJROrderedCart) {
        Intrinsics.checkNotNullParameter(cJROrderedCart, "<set-?>");
        this.orderedCart = cJROrderedCart;
    }

    public void r3XKhbvb(View view) {
        CardView cardView;
        Intrinsics.checkNotNullParameter(view, "view");
        final ScrollView scrollView = (ScrollView) view;
        ViewTreeObserver viewTreeObserver = scrollView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new XbU7b(scrollView, this, view));
        }
        final TextView textView = (TextView) view.findViewById(VVpVRy.txt_recharge_status);
        scrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: Sl.N1vNRFSd
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                GU39Hcg.hKDYFgjB(this.njNibPNp, textView);
            }
        });
        View view2 = this.viewDetailsBtnView;
        if (view2 == null || (cardView = (CardView) view2.findViewById(VVpVRy.container_btn)) == null) {
            return;
        }
        cardView.setOnClickListener(new View.OnClickListener() { // from class: Sl.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                GU39Hcg.o5jRF(this.njNibPNp, scrollView, view3);
            }
        });
    }

    public void rVUZ0kT(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        k5jtefQd(eLTtT());
        LinearLayout linearLayout = this.containerDetails;
        if (linearLayout != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            linearLayout.addView(new CJRBaseRechargeOrderPaymentDetailsView(context, gPR8wSDL(), eLTtT(), true, true, false));
        }
        LinearLayout linearLayout2 = this.containerDetails;
        if (linearLayout2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            linearLayout2.addView(new CJROtherRechargeItemsWidget(context2, gPR8wSDL(), CJROtherRechargeItemsWidget.INSTANCE.eszJ2B0a(), 2, null, this, 16, null));
        }
        LinearLayout linearLayout3 = this.containerDetails;
        if (linearLayout3 != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            linearLayout3.addView(new CJROtherRechargeItemsWidget(context3, gPR8wSDL(), CJROtherRechargeItemsWidget.INSTANCE.zDWsfFRp(), 2, null, this, 16, null));
        }
        LinearLayout linearLayout4 = this.containerDetails;
        if (linearLayout4 != null) {
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4);
            linearLayout4.addView(new CJROtherRechargeItemsWidget(context4, gPR8wSDL(), CJROtherRechargeItemsWidget.INSTANCE.aXYSYCVY(), 2, null, this, 16, null));
        }
        LinearLayout linearLayout5 = this.containerDetails;
        Intrinsics.checkNotNull(linearLayout5);
        Context context5 = getContext();
        Intrinsics.checkNotNull(context5);
        linearLayout5.addView(new CJROtherRechargeItemsWidget(context5, gPR8wSDL(), CJROtherRechargeItemsWidget.INSTANCE.ivfTYNl(), 2, null, this, 16, null));
        if (gPR8wSDL().getIsFromPostPaymentScreen()) {
            LinearLayout linearLayout6 = this.containerDetails;
            if (linearLayout6 != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                linearLayout6.addView(new CJRBaseRechargePromotionalBannerView(activity, gPR8wSDL(), eLTtT(), this));
            }
            yx4qN1St(view);
        }
        LinearLayout linearLayout7 = this.containerDetails;
        if (linearLayout7 != null) {
            Context context6 = getContext();
            Intrinsics.checkNotNull(context6);
            linearLayout7.addView(new CJRBaseRechargeFooterPaytmTrustView(context6));
        }
    }

    public void s6YWl(View viewDetailsBtn) {
        LinearLayout linearLayout;
        if (this.viewDetailsBtnView == null || (linearLayout = this.containerDetails) == null || this.scrollBounds == null || this.isShowingViewDetailsBtn || this.isShowingStatusBanner) {
            return;
        }
        Intrinsics.checkNotNull(linearLayout);
        Rect rect = this.scrollBounds;
        Intrinsics.checkNotNull(rect);
        if (ujRx4Hw0(linearLayout, rect) != null) {
            int[] iArr = {0, 0};
            if (viewDetailsBtn != null) {
                viewDetailsBtn.getLocationOnScreen(iArr);
            }
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewDetailsBtn, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.0f, 1.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder.setDuration(200L);
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfPropertyValuesHolder.addListener(new C0183GU39Hcg(viewDetailsBtn));
            objectAnimatorOfPropertyValuesHolder.start();
        }
    }

    public final View ujRx4Hw0(ViewGroup container, Rect scrollBounds) {
        int childCount = container.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return null;
            }
            View childAt = container.getChildAt(childCount);
            if (childAt.getVisibility() == 0) {
                Intrinsics.checkNotNull(childAt);
                if (!childAt.getLocalVisibleRect(scrollBounds)) {
                    return childAt;
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (viewGroup.getId() == VVpVRy.container_details || viewGroup.getId() == VVpVRy.container_main) {
                        return ujRx4Hw0(viewGroup, scrollBounds);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public void verQq(ArrayList options, ArrayList optionIcons) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(optionIcons, "optionIcons");
        String strB2Rm3GCi = b2Rm3GCi(eLTtT());
        int iXUx1Ru = xUx1Ru();
        if (strB2Rm3GCi != null && strB2Rm3GCi.length() != 0) {
            optionIcons.add(Integer.valueOf(iXUx1Ru));
            Intrinsics.checkNotNull(strB2Rm3GCi);
            options.add(strB2Rm3GCi);
        }
        if (TextUtils.isEmpty(fNlKEW8())) {
            return;
        }
        optionIcons.add(Integer.valueOf(net.one97.paytm.recharge.Bv3FS.ic_recharge_download_invoice));
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        options.add(context.getString(Gyx10a.download_invoice));
    }

    public final void vpxfL5(boolean z10) {
        this.isShowingStatusBanner = z10;
    }

    /* JADX INFO: renamed from: wfoNLtWI, reason: from getter */
    public final View getBannerStatusView() {
        return this.bannerStatusView;
    }

    public int xUx1Ru() {
        return net.one97.paytm.recharge.Bv3FS.ic_recharge_another_recharge;
    }

    public final void yCg4C59z() {
        View view = this.bannerStatusView;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.bannerStatusView);
        }
    }

    public final void ydWkWRd(CJROrderSummaryViewModel cJROrderSummaryViewModel) {
        Intrinsics.checkNotNullParameter(cJROrderSummaryViewModel, "<set-?>");
        this.viewModel = cJROrderSummaryViewModel;
    }

    public void yuVF0a(View view) {
        Window window;
        View decorView;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        this.bannerStatusView = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewWithTag(Integer.valueOf(VVpVRy.txt_banner_recharge_status));
        if (getContext() == null || this.bannerStatusView != null) {
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(aDAs2Wj(), (ViewGroup) null);
        this.bannerStatusView = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        int i10 = VVpVRy.txt_banner_recharge_status;
        viewInflate.setTag(Integer.valueOf(i10));
        View view2 = this.bannerStatusView;
        Intrinsics.checkNotNull(view2);
        View viewFindViewById = view2.findViewById(i10);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(zHXKq7());
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.addContentView(this.bannerStatusView, new ViewGroup.LayoutParams(-1, -2));
        }
        View view3 = this.bannerStatusView;
        if (view3 != null) {
            view3.setPivotY(0.0f);
        }
        View view4 = this.bannerStatusView;
        if (view4 != null) {
            view4.setPivotX(0.0f);
        }
        View view5 = this.bannerStatusView;
        if (view5 != null) {
            Rect rect = this.scrollBounds;
            view5.setX(rect != null ? rect.left : 0.0f);
        }
        View view6 = this.bannerStatusView;
        if (view6 != null) {
            Rect rect2 = this.scrollBounds;
            view6.setY((rect2 != null ? rect2.top : 0.0f) - Lx1jI.bsO5Vo(30));
        }
    }

    public final void yx4qN1St(View rootView) {
        WindowManager windowManager;
        Display defaultDisplay;
        Window window;
        View decorView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        FragmentActivity activity = getActivity();
        View viewFindViewById = (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewById(VVpVRy.container_view_details);
        this.viewDetailsBtnView = viewFindViewById;
        if (viewFindViewById == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_btn_view_details_order_summary, (ViewGroup) null);
            this.viewDetailsBtnView = viewInflate;
            if (viewInflate != null) {
                viewInflate.setTag(Integer.valueOf(VVpVRy.container_view_details));
            }
            View view = this.viewDetailsBtnView;
            if (view != null) {
                view.setVisibility(8);
            }
            this.isShowingViewDetailsBtn = false;
            View view2 = this.viewDetailsBtnView;
            Intrinsics.checkNotNull(view2 != null ? (ImageView) view2.findViewById(VVpVRy.img_view_details) : null, "null cannot be cast to non-null type android.widget.ImageView");
            String strAjI4U = GTMLoader.eszJ2B0a.ajI4U();
            if (strAjI4U != null) {
                View view3 = this.viewDetailsBtnView;
                TextView textView = view3 != null ? (TextView) view3.findViewById(VVpVRy.txt_view_details) : null;
                Intrinsics.checkNotNull(textView, "null cannot be cast to non-null type android.widget.TextView");
                textView.setText(strAjI4U);
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (windowManager = activity2.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.addContentView(this.viewDetailsBtnView, new ViewGroup.LayoutParams(-1, -2));
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            View view4 = this.viewDetailsBtnView;
            if (view4 != null) {
                view4.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            View view5 = this.viewDetailsBtnView;
            if (view5 != null) {
                view5.setX(0.0f);
            }
            View view6 = this.viewDetailsBtnView;
            if (view6 != null) {
                int iBsO5Vo = displayMetrics.heightPixels - Lx1jI.bsO5Vo(48);
                View view7 = this.viewDetailsBtnView;
                view6.setY(iBsO5Vo - (view7 != null ? view7.getMeasuredHeight() : 0));
            }
            View view8 = this.viewDetailsBtnView;
            if (view8 != null) {
                view8.postDelayed(new Runnable() { // from class: Sl.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        GU39Hcg.bnJzqfq(this.njNibPNp);
                    }
                }, 200L);
            }
        }
    }

    public SpannableString zHXKq7() {
        CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return cJROrderSummaryViewModelGPR8wSDL.sgXstV(context, false, eLTtT(), false);
    }

    /* JADX INFO: renamed from: zqnm7T, reason: from getter */
    public final Rect getScrollBounds() {
        return this.scrollBounds;
    }
}
