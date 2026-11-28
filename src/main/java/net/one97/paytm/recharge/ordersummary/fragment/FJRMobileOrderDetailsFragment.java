package net.one97.paytm.recharge.ordersummary.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.RkdvoZ;
import androidx.transition.Transition;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.rechargeutility.CJRBrowsePlanProductList;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView;
import net.one97.paytm.recharge.widgets.widget.CJRRechargeLottieAnimationView;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p206gm.Gyx10a;
import p298jm.Bv3FS;
import p360lm.GU39Hcg;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J!\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001c\u0010\u0004J\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b$\u0010%R\"\u0010-\u001a\u00020&8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00109\u001a\u0002068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010@\u001a\u0002068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b=\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R\"\u0010D\u001a\u0002068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u00108\u001a\u0004\bB\u0010:\"\u0004\bC\u0010<R\"\u0010H\u001a\u0002068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u00108\u001a\u0004\bF\u0010:\"\u0004\bG\u0010<R$\u0010P\u001a\u0004\u0018\u00010I8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010KR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR$\u0010b\u001a\u0004\u0018\u00010[8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010i\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010q\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR$\u0010u\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\br\u0010l\u001a\u0004\bs\u0010n\"\u0004\bt\u0010pR$\u0010y\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bv\u0010l\u001a\u0004\bw\u0010n\"\u0004\bx\u0010pR$\u0010}\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bz\u0010l\u001a\u0004\b{\u0010n\"\u0004\b|\u0010pR&\u0010\u0081\u0001\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0013\n\u0004\b~\u0010l\u001a\u0004\b\u007f\u0010n\"\u0005\b\u0080\u0001\u0010pR(\u0010\u0085\u0001\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010l\u001a\u0005\b\u0083\u0001\u0010n\"\u0005\b\u0084\u0001\u0010pR(\u0010\u0089\u0001\u001a\u0004\u0018\u00010[8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010]\u001a\u0005\b\u0087\u0001\u0010_\"\u0005\b\u0088\u0001\u0010aR,\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R,\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R,\u0010¡\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R(\u0010¥\u0001\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010l\u001a\u0005\b£\u0001\u0010n\"\u0005\b¤\u0001\u0010pR,\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¦\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R(\u0010±\u0001\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010d\u001a\u0005\b¯\u0001\u0010f\"\u0005\b°\u0001\u0010hR\u001a\u0010³\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b²\u0001\u0010lR\u001c\u0010µ\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u009c\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0094\u0001R\u001a\u0010¹\u0001\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u0010l¨\u0006º\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/fragment/FJRMobileOrderDetailsFragment;", "Landroidx/fragment/app/Fragment;", "Ljm/SFMiYa;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", SFConstants.VIEW, "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedItem", "fNlKEW8", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "cHqesYC", "aIDER", "kNsovV", "", "", "getSharedElementMap", "()Ljava/util/Map;", "Lnet/one97/paytm/recharge/model/rechargeutility/CJRBrowsePlanProductList;", "selectedPlan", "categoryName", "gPR8wSDL", "(Lnet/one97/paytm/recharge/model/rechargeutility/CJRBrowsePlanProductList;Ljava/lang/String;)V", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "xdu68", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "zqnm7T", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "getOrderSummary", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "ii763sXT", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "orderSummary", "", "gmzPK", "Z", "isTransitionEnded", "()Z", "nixfT0", "(Z)V", "zYD7SXW6", "dxmdhl6", "verQq", "hasPostActionMsg", "xINpNt2d", "oXxpXY", "setHasSelectedPlanDisplayText", "hasSelectedPlanDisplayText", "fdmP9GD", "getShouldShowViewMoreOnDescription", "setShouldShowViewMoreOnDescription", "shouldShowViewMoreOnDescription", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "vskcqLTQ", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "oBgel", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "l67YuttP", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;)V", "itemActionsView", "pz7TsV", "verticalItemActionsView", "Lkotlin/text/Regex;", "dNE3s", "Lkotlin/text/Regex;", "NUMBER_ONLY_REGEX", "Lgm/Gyx10a;", "i2VlO", "Lgm/Gyx10a;", "planDetailBS", "Landroid/widget/ImageView;", "zigsCJW", "Landroid/widget/ImageView;", "zQo6G", "()Landroid/widget/ImageView;", "zHXKq7", "(Landroid/widget/ImageView;)V", "operatorLogoView", "ca3iT", "Landroid/view/View;", "mEx3H", "()Landroid/view/View;", "rVUZ0kT", "(Landroid/view/View;)V", "bg_operator_logo", "Landroid/widget/TextView;", "bBHqyf", "Landroid/widget/TextView;", "ncaY0ovd", "()Landroid/widget/TextView;", "iQdQxA", "(Landroid/widget/TextView;)V", "operatorName", "xnFvJEz", "kizXFy", "ujRx4Hw0", SFMiYa.FAV_RECHARGE_NUMBER, "cOkM2", "yhZm6", "wfoNLtWI", "operatorMessage", "sRtu3PUY", "eYV4OT", "bbm3Ae8Q", "smart_card_title", "ytgMq", "eKMa02P", "egPsQi", "rechargeOrderId", "lw3QOa", "nZA6mbkU", "eLTtT", "rechargeOrderTime", "qLTwSRg", "lF33E", "k5jtefQd", "divider_order_id", "Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "kEFka3", "Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "k1LND7E1", "()Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "bPMWP", "(Lnet/one97/paytm/recharge/common/widget/CJRAmountView;)V", "amountPaid", "Landroidx/constraintlayout/widget/Group;", "nhkrxQ", "Landroidx/constraintlayout/widget/Group;", "wPmIc", "()Landroidx/constraintlayout/widget/Group;", "oTNo2", "(Landroidx/constraintlayout/widget/Group;)V", "group_operator_message", "Landroid/widget/FrameLayout;", "gzG2nSGx", "Landroid/widget/FrameLayout;", "zECWbFJ", "()Landroid/widget/FrameLayout;", "dtqdTx", "(Landroid/widget/FrameLayout;)V", "lyt_actions", "aunfN", "tGEOvI2", "aDAs2Wj", "next", "Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "lxTJQA", "Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "sxFvHXY", "()Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "b2Rm3GCi", "(Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;)V", "recharging_avm_anim", "c7YX1WU9", "awwDYus", "xUx1Ru", "recharge_divider", "unpHX", "plan_details", "jac3rpKK", "lyt_vertical_actions", "egwiL", "group_plan_details", "hPPIn", "plan_details_title", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FJRMobileOrderDetailsFragment extends Fragment implements p298jm.SFMiYa {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public TextView next;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public TextView operatorName;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public View recharge_divider;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView operatorMessage;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public View bg_operator_logo;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Regex NUMBER_ONLY_REGEX = new Regex("-?\\d+(\\.\\d+)?");

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public Group group_plan_details;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean shouldShowViewMoreOnDescription;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isTransitionEnded;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public FrameLayout lyt_actions;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public TextView plan_details_title;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Gyx10a planDetailBS;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public FrameLayout lyt_vertical_actions;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public CJRAmountView amountPaid;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView rechargeOrderTime;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public CJRRechargeLottieAnimationView recharging_avm_anim;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Group group_operator_message;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CJRRechargeItemActionsListView verticalItemActionsView;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ImageView divider_order_id;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView smart_card_title;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public TextView plan_details;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJROrderSummary orderSummary;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CJRRechargeItemActionsListView itemActionsView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean hasSelectedPlanDisplayText;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView rechargeNumber;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView rechargeOrderId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean hasPostActionMsg;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ImageView operatorLogoView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends androidx.transition.AAnYcst {
        public AAnYcst() {
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            CJRRechargeUtilities.INSTANCE.debugLog("onTransitionStart startPostInflate " + FJRMobileOrderDetailsFragment.class.getName());
        }

        @Override // androidx.transition.AAnYcst, androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            CJRRechargeUtilities.INSTANCE.debugLog("onTransitionEnd " + FJRMobileOrderDetailsFragment.class.getName());
            FJRMobileOrderDetailsFragment.this.nixfT0(true);
            if (FJRMobileOrderDetailsFragment.this.getRechargeOrderId() != null) {
                FJRMobileOrderDetailsFragment.this.kNsovV();
            } else {
                FJRMobileOrderDetailsFragment.this.aIDER();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AnimatorListenerAdapter {
        public LNd998w() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            TextView rechargeOrderId = FJRMobileOrderDetailsFragment.this.getRechargeOrderId();
            if (rechargeOrderId != null) {
                rechargeOrderId.setVisibility(0);
            }
            TextView rechargeOrderTime = FJRMobileOrderDetailsFragment.this.getRechargeOrderTime();
            if (rechargeOrderTime != null) {
                rechargeOrderTime.setVisibility(0);
            }
            ImageView divider_order_id = FJRMobileOrderDetailsFragment.this.getDivider_order_id();
            if (divider_order_id != null) {
                divider_order_id.setVisibility(0);
            }
            if (FJRMobileOrderDetailsFragment.this.getHasPostActionMsg()) {
                View recharge_divider = FJRMobileOrderDetailsFragment.this.getRecharge_divider();
                if (recharge_divider != null) {
                    recharge_divider.setVisibility(0);
                }
                TextView operatorMessage = FJRMobileOrderDetailsFragment.this.getOperatorMessage();
                if (operatorMessage != null) {
                    operatorMessage.setVisibility(0);
                }
                Group group_operator_message = FJRMobileOrderDetailsFragment.this.getGroup_operator_message();
                if (group_operator_message != null) {
                    group_operator_message.setVisibility(0);
                }
            }
            if (FJRMobileOrderDetailsFragment.this.getHasSelectedPlanDisplayText()) {
                TextView textView = FJRMobileOrderDetailsFragment.this.plan_details_title;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = FJRMobileOrderDetailsFragment.this.plan_details;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public final /* synthetic */ CJROrderedCart gmzPK;
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ FJRMobileOrderDetailsFragment vo5p9AUA;

        public MY3jR(Ref.ObjectRef objectRef, FJRMobileOrderDetailsFragment fJRMobileOrderDetailsFragment, CJROrderedCart cJROrderedCart) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = fJRMobileOrderDetailsFragment;
            this.gmzPK = cJROrderedCart;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            CJRBrowsePlanProductList cJRBrowsePlanProductList = (CJRBrowsePlanProductList) this.njNibPNp.element;
            if (cJRBrowsePlanProductList != null) {
                FJRMobileOrderDetailsFragment fJRMobileOrderDetailsFragment = this.vo5p9AUA;
                CJROrderedCart cJROrderedCart = this.gmzPK;
                Bv3FS.MY3jR.eszJ2B0a(fJRMobileOrderDetailsFragment.xdu68(), GU39Hcg.xINpNt2d.yxejkub(), null, null, null, 14, null);
                fJRMobileOrderDetailsFragment.gPR8wSDL(cJRBrowsePlanProductList, fJRMobileOrderDetailsFragment.xdu68().k85yoboL(cJROrderedCart.getProductDetail().getCategoryMap()));
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            Fragment parentFragment = FJRMobileOrderDetailsFragment.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Fragment parentFragment = FJRMobileOrderDetailsFragment.this.getParentFragment();
            if (parentFragment != null) {
                parentFragment.startPostponedEnterTransition();
            }
        }
    }

    public final void aDAs2Wj(TextView textView) {
        this.next = textView;
    }

    public void aIDER() {
        TextView textView = this.rechargeOrderId;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.rechargeOrderTime;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView imageView = this.divider_order_id;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (this.hasPostActionMsg) {
            View view = this.recharge_divider;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView3 = this.operatorMessage;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            Group group = this.group_operator_message;
            if (group != null) {
                group.setVisibility(0);
            }
        }
        if (this.hasSelectedPlanDisplayText) {
            TextView textView4 = this.plan_details_title;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.plan_details;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            Group group2 = this.group_plan_details;
            if (group2 != null) {
                group2.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: awwDYus, reason: from getter */
    public final View getRecharge_divider() {
        return this.recharge_divider;
    }

    public final void b2Rm3GCi(CJRRechargeLottieAnimationView cJRRechargeLottieAnimationView) {
        this.recharging_avm_anim = cJRRechargeLottieAnimationView;
    }

    public final void bPMWP(CJRAmountView cJRAmountView) {
        this.amountPaid = cJRAmountView;
    }

    public final void bbm3Ae8Q(TextView textView) {
        this.smart_card_title = textView;
    }

    public void cHqesYC() {
        Fragment parentFragment = getParentFragment();
        Object sharedElementEnterTransition = parentFragment != null ? parentFragment.getSharedElementEnterTransition() : null;
        Transition transition = sharedElementEnterTransition instanceof Transition ? (Transition) sharedElementEnterTransition : null;
        if (transition != null) {
            transition.eLbhX59K(new AAnYcst());
        }
    }

    public final void dtqdTx(FrameLayout frameLayout) {
        this.lyt_actions = frameLayout;
    }

    /* JADX INFO: renamed from: dxmdhl6, reason: from getter */
    public final boolean getHasPostActionMsg() {
        return this.hasPostActionMsg;
    }

    /* JADX INFO: renamed from: eKMa02P, reason: from getter */
    public final TextView getRechargeOrderId() {
        return this.rechargeOrderId;
    }

    public final void eLTtT(TextView textView) {
        this.rechargeOrderTime = textView;
    }

    /* JADX INFO: renamed from: eYV4OT, reason: from getter */
    public final TextView getSmart_card_title() {
        return this.smart_card_title;
    }

    public final void egPsQi(TextView textView) {
        this.rechargeOrderId = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, net.one97.paytm.recharge.model.rechargeutility.CJRBrowsePlanProductList] */
    public void fNlKEW8(CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        try {
            String json = new Gson().toJson(orderedItem.getMetaDataResponse());
            JSONObject jSONObject = json != null ? new JSONObject(json) : null;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (jSONObject != null) {
                ?? cJRBrowsePlanProductList = new CJRBrowsePlanProductList();
                cJRBrowsePlanProductList.setAmountPlanDescription(jSONObject.optString("amount_plan_desc"));
                cJRBrowsePlanProductList.setProductId(jSONObject.optLong(SFMiYa.EMI_PLAN_ID));
                cJRBrowsePlanProductList.setProductType(jSONObject.optString("producttype"));
                cJRBrowsePlanProductList.setPrice(Double.valueOf(orderedItem.getPrice()));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("recharge_benefits");
                if (jSONObjectOptJSONObject != null) {
                    cJRBrowsePlanProductList.setDescription(jSONObjectOptJSONObject.optString("couponDescription"));
                    cJRBrowsePlanProductList.setData(jSONObjectOptJSONObject.optString("data"));
                    cJRBrowsePlanProductList.setSms(jSONObjectOptJSONObject.optString("sms"));
                    cJRBrowsePlanProductList.setTalktime(jSONObjectOptJSONObject.optString("talktime"));
                    cJRBrowsePlanProductList.setValidity(jSONObjectOptJSONObject.optString("validity"));
                    try {
                        Type type = new TypeToken<ArrayList<String>>() { // from class: net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment$addSelectedPlanDetails$1$1$1$addOnBenefitsType$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                        cJRBrowsePlanProductList.setAddOnsList((ArrayList) new Gson().fromJson(jSONObjectOptJSONObject.optString("addon_benefit"), type));
                        Type type2 = new TypeToken<ArrayList<CJRBrowsePlanProductList.AddOnBenefit>>() { // from class: net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment$addSelectedPlanDetails$1$1$1$addOnBenefitsV2Type$1
                        }.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                        cJRBrowsePlanProductList.setAddOnsListV2((ArrayList) new Gson().fromJson(jSONObjectOptJSONObject.optString("addon_benefit_v2"), type2));
                        if (ExtensionsKt.isNotNullNotEmpty(cJRBrowsePlanProductList.getAddOnsListV2())) {
                            this.shouldShowViewMoreOnDescription = true;
                        }
                    } catch (JsonParseException unused) {
                        this.shouldShowViewMoreOnDescription = false;
                    }
                } else {
                    String strOptString = jSONObject.optString("couponDescription");
                    String str = "";
                    if (strOptString == null && (strOptString = jSONObject.optString("PlanDescription")) == null) {
                        strOptString = "";
                    }
                    cJRBrowsePlanProductList.setDescription(strOptString);
                    String strOptString2 = jSONObject.optString("data");
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    cJRBrowsePlanProductList.setData(strOptString2);
                    String strOptString3 = jSONObject.optString("sms");
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    cJRBrowsePlanProductList.setSms(strOptString3);
                    String strOptString4 = jSONObject.optString("talktime");
                    if (strOptString4 == null && (strOptString4 = jSONObject.optString("Talktime")) == null) {
                        strOptString4 = "";
                    }
                    cJRBrowsePlanProductList.setTalktime(strOptString4);
                    String strOptString5 = jSONObject.optString("validity");
                    if (strOptString5 != null || (strOptString5 = jSONObject.optString(SDKConstants.KEY_VALIDITY)) != null) {
                        str = strOptString5;
                    }
                    cJRBrowsePlanProductList.setValidity(str);
                }
                objectRef.element = cJRBrowsePlanProductList;
            }
            SpannableStringBuilder spannableStringBuilderSMxPLer = AL02fFI.sMxPLer(getContext(), (CJRBrowsePlanProductList) objectRef.element);
            if (TextUtils.isEmpty(spannableStringBuilderSMxPLer)) {
                return;
            }
            this.hasSelectedPlanDisplayText = true;
            if (!this.shouldShowViewMoreOnDescription) {
                TextView textView = this.plan_details;
                if (textView != null) {
                    textView.setText(spannableStringBuilderSMxPLer);
                    return;
                }
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilderSMxPLer);
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) getString(net.one97.paytm.recharge.Gyx10a.plan_details_view_more));
            spannableStringBuilder.setSpan(new MY3jR(objectRef, this, orderedItem), length, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), JQAVH.color_00B8F5)), length, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(Lx1jI.bsO5Vo(12)), length, spannableStringBuilder.length(), 18);
            TextView textView2 = this.plan_details;
            if (textView2 != null) {
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            TextView textView3 = this.plan_details;
            if (textView3 != null) {
                textView3.setHighlightColor(0);
            }
            TextView textView4 = this.plan_details;
            if (textView4 != null) {
                textView4.setText(spannableStringBuilder);
            }
        } catch (Throwable unused2) {
        }
    }

    public void gPR8wSDL(CJRBrowsePlanProductList selectedPlan, String categoryName) {
        Intrinsics.checkNotNullParameter(selectedPlan, "selectedPlan");
        if (getContext() == null || !isAdded() || isDetached()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(selectedPlan.getParsedValidity())) {
            arrayList.add(new Pair(requireContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_selected_plan_validity), selectedPlan.getValidity()));
        }
        if (!TextUtils.isEmpty(selectedPlan.getParsedDataValue())) {
            arrayList.add(new Pair(requireContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_selected_plan_data), selectedPlan.getData()));
        }
        if (!TextUtils.isEmpty(selectedPlan.getParsedTalktime())) {
            String talktime = selectedPlan.getTalktime();
            String string = (talktime == null || !this.NUMBER_ONLY_REGEX.matches(talktime)) ? "" : requireContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_selected_plan_talktime);
            Intrinsics.checkNotNull(string);
            arrayList.add(new Pair(string, getString(net.one97.paytm.recharge.Gyx10a.v3_recharge_rs, p481pm.AAnYcst.eszJ2B0a.q1ORKN(selectedPlan.getTalktime()))));
        }
        if (!TextUtils.isEmpty(selectedPlan.getParsedSms())) {
            arrayList.add(new Pair("", selectedPlan.getSms()));
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", getString(net.one97.paytm.recharge.Gyx10a.v5_dialog_header_plans_details));
        bundle.putString("amount", p481pm.AAnYcst.eszJ2B0a.qLLw0g(selectedPlan.getPrice()));
        bundle.putString("info.msg.1", selectedPlan.getDescription());
        bundle.putSerializable("list.data", arrayList);
        ArrayList<String> addOnsList = selectedPlan.getAddOnsList();
        if (addOnsList == null) {
            addOnsList = new ArrayList<>();
        }
        bundle.putStringArrayList("plan.subscription", addOnsList);
        if (categoryName == null) {
            categoryName = "";
        }
        bundle.putString("getCategory", categoryName);
        if (ExtensionsKt.isNotNullNotEmpty(selectedPlan.getAddOnsListV2())) {
            ArrayList<CJRBrowsePlanProductList.AddOnBenefit> addOnsListV2 = selectedPlan.getAddOnsListV2();
            if (addOnsListV2 == null) {
                addOnsListV2 = new ArrayList<>();
            }
            bundle.putSerializable("extra_data", addOnsListV2);
        }
        Fragment fragmentEszJ2B0a = getChildFragmentManager().nZaGFW().eszJ2B0a(ClassLoader.getSystemClassLoader(), Gyx10a.class.getName());
        Gyx10a gyx10a = fragmentEszJ2B0a instanceof Gyx10a ? (Gyx10a) fragmentEszJ2B0a : null;
        this.planDetailBS = gyx10a;
        if (gyx10a != null) {
            gyx10a.setArguments(bundle);
        }
        Gyx10a gyx10a2 = this.planDetailBS;
        if (gyx10a2 != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            gyx10a2.show(childFragmentManager, Gyx10a.class.getSimpleName());
        }
    }

    public Map getSharedElementMap() {
        HashMap map = new HashMap(1);
        ImageView imageView = this.operatorLogoView;
        if (imageView != null) {
            Intrinsics.checkNotNull(imageView);
            String strCeTXybVl = B7egvu.ceTXybVl(imageView);
            if (strCeTXybVl != null) {
                ImageView imageView2 = this.operatorLogoView;
                Intrinsics.checkNotNull(imageView2);
                map.put(strCeTXybVl, imageView2);
            }
        }
        TextView textView = this.operatorName;
        if (textView != null) {
            Intrinsics.checkNotNull(textView);
            String strCeTXybVl2 = B7egvu.ceTXybVl(textView);
            if (strCeTXybVl2 != null) {
                TextView textView2 = this.operatorName;
                Intrinsics.checkNotNull(textView2);
                map.put(strCeTXybVl2, textView2);
            }
        }
        TextView textView3 = this.rechargeNumber;
        if (textView3 != null) {
            Intrinsics.checkNotNull(textView3);
            String strCeTXybVl3 = B7egvu.ceTXybVl(textView3);
            if (strCeTXybVl3 != null) {
                TextView textView4 = this.rechargeNumber;
                Intrinsics.checkNotNull(textView4);
                map.put(strCeTXybVl3, textView4);
            }
        }
        TextView textView5 = this.rechargeOrderId;
        if (textView5 != null) {
            Intrinsics.checkNotNull(textView5);
            String strCeTXybVl4 = B7egvu.ceTXybVl(textView5);
            if (strCeTXybVl4 != null) {
                TextView textView6 = this.rechargeOrderId;
                Intrinsics.checkNotNull(textView6);
                map.put(strCeTXybVl4, textView6);
            }
        }
        TextView textView7 = this.rechargeOrderTime;
        if (textView7 != null) {
            Intrinsics.checkNotNull(textView7);
            String strCeTXybVl5 = B7egvu.ceTXybVl(textView7);
            if (strCeTXybVl5 != null) {
                TextView textView8 = this.rechargeOrderTime;
                Intrinsics.checkNotNull(textView8);
                map.put(strCeTXybVl5, textView8);
            }
        }
        TextView textView9 = this.operatorMessage;
        if (textView9 != null) {
            Intrinsics.checkNotNull(textView9);
            String strCeTXybVl6 = B7egvu.ceTXybVl(textView9);
            if (strCeTXybVl6 != null) {
                TextView textView10 = this.operatorMessage;
                Intrinsics.checkNotNull(textView10);
                map.put(strCeTXybVl6, textView10);
            }
        }
        View view = this.bg_operator_logo;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            String strCeTXybVl7 = B7egvu.ceTXybVl(view);
            if (strCeTXybVl7 != null) {
                View view2 = this.bg_operator_logo;
                Intrinsics.checkNotNull(view2);
                map.put(strCeTXybVl7, view2);
            }
        }
        CJRRechargeItemActionsListView cJRRechargeItemActionsListView = this.itemActionsView;
        if (cJRRechargeItemActionsListView != null) {
            Intrinsics.checkNotNull(cJRRechargeItemActionsListView);
            map.putAll(cJRRechargeItemActionsListView.getSharedElementMap());
        }
        CJRRechargeItemActionsListView cJRRechargeItemActionsListView2 = this.verticalItemActionsView;
        if (cJRRechargeItemActionsListView2 != null) {
            Intrinsics.checkNotNull(cJRRechargeItemActionsListView2);
            map.putAll(cJRRechargeItemActionsListView2.getSharedElementMap());
        }
        return map;
    }

    public final void iQdQxA(TextView textView) {
        this.operatorName = textView;
    }

    public final void ii763sXT(CJROrderSummary cJROrderSummary) {
        Intrinsics.checkNotNullParameter(cJROrderSummary, "<set-?>");
        this.orderSummary = cJROrderSummary;
    }

    /* JADX INFO: renamed from: k1LND7E1, reason: from getter */
    public final CJRAmountView getAmountPaid() {
        return this.amountPaid;
    }

    public final void k5jtefQd(ImageView imageView) {
        this.divider_order_id = imageView;
    }

    public void kNsovV() {
        TextView textView = this.rechargeOrderId;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(textView, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this.divider_order_id, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(this.rechargeOrderTime, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder3, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(this.recharge_divider, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder4, "ofPropertyValuesHolder(...)");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder(this.group_plan_details, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder5, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(375L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new LNd998w());
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder2, objectAnimatorOfPropertyValuesHolder4, objectAnimatorOfPropertyValuesHolder5);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: kizXFy, reason: from getter */
    public final TextView getRechargeNumber() {
        return this.rechargeNumber;
    }

    public final void l67YuttP(CJRRechargeItemActionsListView cJRRechargeItemActionsListView) {
        this.itemActionsView = cJRRechargeItemActionsListView;
    }

    /* JADX INFO: renamed from: lF33E, reason: from getter */
    public final ImageView getDivider_order_id() {
        return this.divider_order_id;
    }

    /* JADX INFO: renamed from: mEx3H, reason: from getter */
    public final View getBg_operator_logo() {
        return this.bg_operator_logo;
    }

    /* JADX INFO: renamed from: nZA6mbkU, reason: from getter */
    public final TextView getRechargeOrderTime() {
        return this.rechargeOrderTime;
    }

    /* JADX INFO: renamed from: ncaY0ovd, reason: from getter */
    public final TextView getOperatorName() {
        return this.operatorName;
    }

    public final void nixfT0(boolean z10) {
        this.isTransitionEnded = z10;
    }

    /* JADX INFO: renamed from: oBgel, reason: from getter */
    public final CJRRechargeItemActionsListView getItemActionsView() {
        return this.itemActionsView;
    }

    public final void oTNo2(Group group) {
        this.group_operator_message = group;
    }

    /* JADX INFO: renamed from: oXxpXY, reason: from getter */
    public final boolean getHasSelectedPlanDisplayText() {
        return this.hasSelectedPlanDisplayText;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!(getActivity() instanceof AJRechargeOrderSummaryActivity)) {
            CJRRechargeUtilities.INSTANCE.debugLog("mobile-detail no implementation to get viewModel: Default returning to home");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        CJRRechargeUtilities.INSTANCE.debugLog("mobile-detail get viewModel from Activity");
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
        zqnm7T(((AJRechargeOrderSummaryActivity) activity2).baBvqf());
        CJROrderSummary orderSummary = xdu68().getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        ii763sXT(orderSummary);
        if (getView() != null) {
            if (savedInstanceState != null) {
                this.isTransitionEnded = savedInstanceState.getBoolean("isTransitionEnded", this.isTransitionEnded);
            }
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            y2LsG(viewRequireView, savedInstanceState);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_order_details_mobile, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("isTransitionEnded", this.isTransitionEnded);
        super.onSaveInstanceState(outState);
    }

    public final void rVUZ0kT(View view) {
        this.bg_operator_logo = view;
    }

    /* JADX INFO: renamed from: sxFvHXY, reason: from getter */
    public final CJRRechargeLottieAnimationView getRecharging_avm_anim() {
        return this.recharging_avm_anim;
    }

    /* JADX INFO: renamed from: tGEOvI2, reason: from getter */
    public final TextView getNext() {
        return this.next;
    }

    public final void ujRx4Hw0(TextView textView) {
        this.rechargeNumber = textView;
    }

    public final void verQq(boolean z10) {
        this.hasPostActionMsg = z10;
    }

    /* JADX INFO: renamed from: wPmIc, reason: from getter */
    public final Group getGroup_operator_message() {
        return this.group_operator_message;
    }

    public final void wfoNLtWI(TextView textView) {
        this.operatorMessage = textView;
    }

    public final void xUx1Ru(View view) {
        this.recharge_divider = view;
    }

    public final CJROrderSummaryViewModel xdu68() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        if (cJROrderSummaryViewModel != null) {
            return cJROrderSummaryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public void y2LsG(View view, Bundle savedInstanceState) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        if (xdu68().getIsFromPostPaymentScreen() && xdu68().cSo0B()) {
            cHqesYC();
        }
        this.operatorLogoView = (ImageView) view.findViewById(VVpVRy.operator_logo);
        this.operatorName = (TextView) view.findViewById(VVpVRy.operator_name);
        this.rechargeNumber = (TextView) view.findViewById(VVpVRy.recharge_number);
        this.operatorMessage = (TextView) view.findViewById(VVpVRy.operator_message);
        this.rechargeOrderId = (TextView) view.findViewById(VVpVRy.recharge_order_id);
        this.rechargeOrderTime = (TextView) view.findViewById(VVpVRy.recharge_order_time);
        this.divider_order_id = (ImageView) view.findViewById(VVpVRy.divider_order_id);
        this.group_operator_message = (Group) view.findViewById(VVpVRy.group_operator_message);
        this.lyt_actions = (FrameLayout) view.findViewById(VVpVRy.lyt_actions);
        this.amountPaid = (CJRAmountView) view.findViewById(VVpVRy.amount_paid);
        this.next = (TextView) view.findViewById(VVpVRy.next);
        this.recharging_avm_anim = (CJRRechargeLottieAnimationView) view.findViewById(VVpVRy.recharging_avm_anim);
        this.bg_operator_logo = view.findViewById(VVpVRy.bg_operator_logo);
        this.recharge_divider = view.findViewById(VVpVRy.recharge_divider);
        this.plan_details = (TextView) view.findViewById(VVpVRy.plan_details);
        this.lyt_vertical_actions = (FrameLayout) view.findViewById(VVpVRy.lyt_vertical_actions);
        this.group_plan_details = (Group) view.findViewById(VVpVRy.group_plan_details);
        this.plan_details_title = (TextView) view.findViewById(VVpVRy.plan_details_title);
        TextView textView = this.operatorName;
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelXdu68.sxIF4R1(contextRequireContext));
        }
        TextView textView2 = this.rechargeNumber;
        if (textView2 != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu69 = xdu68();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setText(cJROrderSummaryViewModelXdu69.oZuW0(contextRequireContext2));
        }
        TextView textView3 = this.rechargeOrderId;
        if (textView3 != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu610 = xdu68();
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            textView3.setText(cJROrderSummaryViewModelXdu610.oZ7qYn(contextRequireContext3));
        }
        TextView textView4 = this.rechargeOrderTime;
        if (textView4 != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu611 = xdu68();
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            textView4.setText(cJROrderSummaryViewModelXdu611.hFmLjv(contextRequireContext4));
        }
        CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) xdu68().getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCartZnIff.getId()));
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu612 = xdu68();
        Context contextRequireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        SpannableString spannableStringD3penA = cJROrderSummaryViewModelXdu612.d3penA(contextRequireContext5, cJROSActionResponseV2);
        if (!TextUtils.isEmpty(spannableStringD3penA)) {
            this.hasPostActionMsg = true;
            TextView textView5 = this.operatorMessage;
            if (textView5 != null) {
                textView5.setText(spannableStringD3penA);
            }
        }
        if (getParentFragment() != null && (getParentFragment() instanceof p298jm.RFQ3AA8)) {
            CJRRechargeItemActionsListView.Companion companion = CJRRechargeItemActionsListView.INSTANCE;
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu613 = xdu68();
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext6, 2, 3, cJROrderedCartZnIff, cJROrderSummaryViewModelXdu613, (p298jm.RFQ3AA8) parentFragment, false, false, 192, null);
            this.itemActionsView = cJRRechargeItemActionsListViewZDWsfFRp;
            if (cJRRechargeItemActionsListViewZDWsfFRp != null && (frameLayout = this.lyt_actions) != null) {
                frameLayout.addView(cJRRechargeItemActionsListViewZDWsfFRp);
            }
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelXdu614 = xdu68();
            RkdvoZ parentFragment2 = getParentFragment();
            Intrinsics.checkNotNull(parentFragment2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRFailedPendingActionListener");
            CJRRechargeItemActionsListView cJRRechargeItemActionsListViewZDWsfFRp2 = CJRRechargeItemActionsListView.Companion.zDWsfFRp(companion, contextRequireContext7, 2, 3, cJROrderedCartZnIff, cJROrderSummaryViewModelXdu614, (p298jm.RFQ3AA8) parentFragment2, false, true, 64, null);
            this.verticalItemActionsView = cJRRechargeItemActionsListViewZDWsfFRp2;
            if (cJRRechargeItemActionsListViewZDWsfFRp2 != null) {
                FrameLayout frameLayout2 = this.lyt_vertical_actions;
                if (frameLayout2 != null) {
                    net.one97.paytm.recharge.common.utils.ExtensionsKt.qLLw0g(frameLayout2);
                }
                FrameLayout frameLayout3 = this.lyt_vertical_actions;
                if (frameLayout3 != null) {
                    frameLayout3.addView(this.verticalItemActionsView);
                }
            }
        }
        fNlKEW8(cJROrderedCartZnIff);
        this.isTransitionEnded = true;
        aIDER();
        String strYxejkub = xdu68().yxejkub(cJROrderedCartZnIff);
        if (TextUtils.isEmpty(strYxejkub)) {
            Fragment parentFragment3 = getParentFragment();
            if (parentFragment3 != null) {
                parentFragment3.startPostponedEnterTransition();
                return;
            }
            return;
        }
        try {
            ImageView imageView = this.operatorLogoView;
            if (imageView != null) {
                net.one97.paytm.recharge.common.utils.ExtensionsKt.dUI84(imageView, strYxejkub, JQAVH.color_ffffff, (int) getResources().getDimension(net.one97.paytm.recharge.Lx1jI.dimen_34dp), 0, z7.RFQ3AA8.MY3jR.ALL, new RFQ3AA8());
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            Fragment parentFragment4 = getParentFragment();
            if (parentFragment4 != null) {
                parentFragment4.startPostponedEnterTransition();
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: yhZm6, reason: from getter */
    public final TextView getOperatorMessage() {
        return this.operatorMessage;
    }

    /* JADX INFO: renamed from: zECWbFJ, reason: from getter */
    public final FrameLayout getLyt_actions() {
        return this.lyt_actions;
    }

    public final void zHXKq7(ImageView imageView) {
        this.operatorLogoView = imageView;
    }

    /* JADX INFO: renamed from: zQo6G, reason: from getter */
    public final ImageView getOperatorLogoView() {
        return this.operatorLogoView;
    }

    public final void zqnm7T(CJROrderSummaryViewModel cJROrderSummaryViewModel) {
        Intrinsics.checkNotNullParameter(cJROrderSummaryViewModel, "<set-?>");
        this.viewModel = cJROrderSummaryViewModel;
    }
}
