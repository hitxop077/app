package p206gm;

import Ml.RFQ3AA8;
import Z1.RXa.UMYqOM;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.VI3TfJlk;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CJRCircleImageViewV8;
import net.one97.paytm.recharge.common.widget.CJROverlappingImageView;
import net.one97.paytm.recharge.model.rechargeutility.CJRBrowsePlanProductList;
import net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment;
import net.one97.paytm.recharge.widgets.widget.CJRProceedWidgetV8;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p115dm.MY3jR;
import p360lm.GU39Hcg;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0016\u0018\u0000 \u009b\u00012\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0004\u009c\u0001\u009d\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u001a\u001a\u00020\f2\u001e\u0010\u0018\u001a\u001a\u0012\b\u0012\u00060\u0015R\u00020\u00160\u0014j\f\u0012\b\u0012\u00060\u0015R\u00020\u0016`\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u0006J\u0019\u0010,\u001a\u00020+2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J-\u00103\u001a\u0004\u0018\u0001022\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\f2\u0006\u00105\u001a\u0002022\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\f¢\u0006\u0004\b8\u0010\u0006J\u001f\u0010<\u001a\u00020\u00042\u0006\u00109\u001a\u0002002\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\f2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00020:H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020:H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010?\u001a\u00020:H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020:2\u0006\u0010?\u001a\u00020:H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\f2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\f2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bP\u0010OJ\u000f\u0010Q\u001a\u00020\fH\u0016¢\u0006\u0004\bQ\u0010\u0006J!\u0010U\u001a\u00020\f2\u0006\u0010S\u001a\u00020R2\b\u0010T\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]RB\u0010b\u001a.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070_\u0018\u00010\u0014j\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070_\u0018\u0001`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR2\u0010d\u001a\u001e\u0012\b\u0012\u00060\u0015R\u00020\u0016\u0018\u00010\u0014j\u000e\u0012\b\u0012\u00060\u0015R\u00020\u0016\u0018\u0001`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010g\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010jR\u0018\u0010s\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010jR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010jR\u0018\u0010|\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010~\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008c\u0001\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010jR\u001a\u0010\u008e\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010nR\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0085\u0001R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0081\u0001R\u0018\u0010\u0094\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010fR\u0018\u0010\u0096\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010fR\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0085\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009e\u0001"}, d2 = {"Lgm/Gyx10a;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "LMl/RFQ3AA8;", "Lim/W7Cnq5;", "<init>", "()V", "", "zECWbFJ", "()Ljava/lang/String;", "Lgm/Gyx10a$AAnYcst;", "secondaryCTAData", "", "eYV4OT", "(Lgm/Gyx10a$AAnYcst;)V", "", "isProceedButtonAvailable", "isSecondaryCtaAvailable", "nZA6mbkU", "(ZZ)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/recharge/model/rechargeutility/CJRBrowsePlanProductList$AddOnBenefit;", "Lnet/one97/paytm/recharge/model/rechargeutility/CJRBrowsePlanProductList;", "Lkotlin/collections/ArrayList;", "addOnList", "expandAddOnBenefits", "awwDYus", "(Ljava/util/ArrayList;Z)V", SFMiYa.INTENT_OFFER_LIST, "sxFvHXY", "(Ljava/util/ArrayList;)V", "shouldExpandView", "y2LsG", "(Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "cHqesYC", "parent", "", "viewType", "ncaY0ovd", "(Landroid/view/ViewGroup;I)Lim/W7Cnq5;", "holder", "position", "tGEOvI2", "(Lim/W7Cnq5;I)V", "getItemCount", "()I", "", "getItemId", "(I)J", "getItemViewType", "(I)I", "v", "onClick", "(Landroid/view/View;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "manager", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/content/DialogInterface$OnClickListener;", "njNibPNp", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "Landroid/content/DialogInterface$OnDismissListener;", "vo5p9AUA", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "Lkotlin/Pair;", "gmzPK", "Ljava/util/ArrayList;", "highlightedPlans", "zYD7SXW6", "addOnBenefitList", "xINpNt2d", "Z", "isOverlapping", "Landroid/widget/TextView;", "fdmP9GD", "Landroid/widget/TextView;", "addOnBenefitsTv", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "sheetCloseIv", "pz7TsV", "priceTextView", "dNE3s", "subHeaderTextView", "Lnet/one97/paytm/recharge/widgets/widget/CJRProceedWidgetV8;", "i2VlO", "Lnet/one97/paytm/recharge/widgets/widget/CJRProceedWidgetV8;", "proceedBtn", "zigsCJW", "secondaryCtaBtn", "ca3iT", "Ljava/lang/String;", "planAmount", "bBHqyf", "categoryName", "Landroidx/core/widget/NestedScrollView;", "xnFvJEz", "Landroidx/core/widget/NestedScrollView;", "offersScrollViewLayout", "Landroid/widget/LinearLayout;", "cOkM2", "Landroid/widget/LinearLayout;", "addOnBenefitsRevampContainer", "Lnet/one97/paytm/recharge/common/widget/CJROverlappingImageView;", "sRtu3PUY", "Lnet/one97/paytm/recharge/common/widget/CJROverlappingImageView;", "addOnBenefitsIcons", "ytgMq", "tvBenefitsHeader", "lw3QOa", "imgArrow", "qLTwSRg", "offersLLRevamp", "kEFka3", "offersNestedScrollViewRevamp", "nhkrxQ", "addOnBenefitsAvailable", "gzG2nSGx", "isAddOnBenefitsExpanded", "aunfN", "buttonsLL", "lxTJQA", "Lgm/Gyx10a$AAnYcst;", "c7YX1WU9", "MY3jR", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Gyx10a extends W7Cnq5 implements View.OnClickListener, RFQ3AA8 {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public LinearLayout buttonsLL;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String categoryName;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public LinearLayout addOnBenefitsRevampContainer;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String planAmount;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView subHeaderTextView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView addOnBenefitsTv;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ArrayList highlightedPlans;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public boolean isAddOnBenefitsExpanded = true;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public CJRProceedWidgetV8 proceedBtn;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public NestedScrollView offersNestedScrollViewRevamp;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ImageView imgArrow;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public AAnYcst secondaryCTAData;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean addOnBenefitsAvailable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public DialogInterface.OnClickListener dialogInterface;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView priceTextView;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public LinearLayout offersLLRevamp;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public CJROverlappingImageView addOnBenefitsIcons;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public DialogInterface.OnDismissListener dismissListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView sheetCloseIv;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isOverlapping;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public NestedScrollView offersScrollViewLayout;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView tvBenefitsHeader;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ArrayList addOnBenefitList;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public TextView secondaryCtaBtn;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst implements Serializable {
        private final String bgColor;
        private final String borderColor;
        private final int buttonText;
        private final float cornerRadius;
        private final int strokeWidthInDP;
        private final String textColor;

        public /* synthetic */ AAnYcst(String str, String str2, String str3, int i10, float f10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, i10, f10, i11);
        }

        public final String getBgColor() {
            return this.bgColor;
        }

        public final String getBorderColor() {
            return this.borderColor;
        }

        public final int getButtonText() {
            return this.buttonText;
        }

        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        public final int getStrokeWidthInDP() {
            return this.strokeWidthInDP;
        }

        public final String getTextColor() {
            return this.textColor;
        }

        private AAnYcst(String str, String str2, String str3, int i10, float f10, int i11) {
            this.bgColor = str;
            this.borderColor = str2;
            this.textColor = str3;
            this.strokeWidthInDP = i10;
            this.cornerRadius = f10;
            this.buttonText = i11;
        }

        public /* synthetic */ AAnYcst(String str, String str2, String str3, int i10, float f10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? "#FFFFFF" : str, (i12 & 2) != 0 ? "#FFFFFF" : str2, (i12 & 4) != 0 ? "#00B9FE" : str3, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? 0.0f : f10, i11, null);
        }
    }

    public static final void eKMa02P(Gyx10a gyx10a, View view) {
        if (gyx10a.isAddOnBenefitsExpanded) {
            gyx10a.y2LsG(false);
        } else {
            gyx10a.y2LsG(true);
        }
    }

    public static final void kizXFy(Gyx10a gyx10a, View view) {
        gyx10a.dismissAllowingStateLoss();
    }

    public static final void xdu68(Gyx10a gyx10a, View view) {
        gyx10a.getClass();
    }

    public static final void yhZm6(Gyx10a gyx10a) {
        Window window;
        Dialog dialog = gyx10a.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(JQAVH.color_translucent);
    }

    private final String zECWbFJ() {
        return "/" + this.categoryName + "/" + (getParentFragment() instanceof FJRMobileOrderDetailsFragment ? "summary" : "");
    }

    public static final void zQo6G(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(frameLayout);
        BottomSheetBehavior.from(frameLayout).setState(3);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0120 A[Catch: all -> 0x012b, TRY_LEAVE, TryCatch #0 {all -> 0x012b, blocks: (B:78:0x0113, B:80:0x0120), top: B:120:0x0113 }] */
    public final void awwDYus(ArrayList addOnList, boolean expandAddOnBenefits) {
        LinearLayout linearLayout = this.offersLLRevamp;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (addOnList.isEmpty()) {
            return;
        }
        NestedScrollView nestedScrollView = this.offersScrollViewLayout;
        ViewParent parent = nestedScrollView != null ? nestedScrollView.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.offersScrollViewLayout);
        }
        TextView textView = this.addOnBenefitsTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i10 = 1;
        this.addOnBenefitsAvailable = true;
        CJROverlappingImageView cJROverlappingImageView = this.addOnBenefitsIcons;
        if (cJROverlappingImageView != null) {
            cJROverlappingImageView.setupAddOnIcons(addOnList);
        }
        TextView textView2 = this.tvBenefitsHeader;
        if (textView2 != null) {
            textView2.setText(getResources().getQuantityString(VI3TfJlk.benefits_with_pack, addOnList.size(), Integer.valueOf(addOnList.size())));
        }
        LinearLayout linearLayout2 = this.addOnBenefitsRevampContainer;
        if (linearLayout2 != null) {
            ExtensionsKt.qLLw0g(linearLayout2);
        }
        LinearLayout linearLayout3 = this.buttonsLL;
        ViewGroup.LayoutParams layoutParams = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(8, VVpVRy.revamp_add_on_benefits_container_wrapper);
        }
        LinearLayout linearLayout4 = this.buttonsLL;
        if (linearLayout4 != null) {
            linearLayout4.setLayoutParams(layoutParams2);
        }
        Iterator it2 = addOnList.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            int i12 = i11 + 1;
            CJRBrowsePlanProductList.AddOnBenefit addOnBenefit = (CJRBrowsePlanProductList.AddOnBenefit) it2.next();
            View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.v5_content_item_add_on_benefit, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(VVpVRy.txt_add_on_title);
            TextView textView3 = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            View viewFindViewById2 = viewInflate.findViewById(VVpVRy.txt_add_on_description);
            TextView textView4 = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
            View viewFindViewById3 = viewInflate.findViewById(VVpVRy.img_add_on);
            CJRCircleImageViewV8 cJRCircleImageViewV8 = viewFindViewById3 instanceof CJRCircleImageViewV8 ? (CJRCircleImageViewV8) viewFindViewById3 : null;
            if (cJRCircleImageViewV8 != null) {
                ViewGroup.LayoutParams layoutParams3 = cJRCircleImageViewV8.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.setMarginStart(0);
                } else {
                    layoutParams4 = null;
                }
                cJRCircleImageViewV8.setLayoutParams(layoutParams4);
            }
            View viewFindViewById4 = viewInflate.findViewById(VVpVRy.divider);
            if (viewFindViewById4 == null) {
                viewFindViewById4 = null;
            }
            Context context = getContext();
            int i13 = i10;
            if (context != null) {
                if (cJRCircleImageViewV8 != null) {
                    cJRCircleImageViewV8.setBorderColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, JQAVH.color_21101010));
                }
                if (cJRCircleImageViewV8 != null) {
                    cJRCircleImageViewV8.setBorderWidth(Lx1jI.bsO5Vo(i13));
                }
            }
            if (textView3 != null) {
                try {
                    textView3.setText(Html.fromHtml(addOnBenefit.getTitle(), 0));
                    if (textView4 != null) {
                        textView4.setText(Html.fromHtml(addOnBenefit.getDescription(), 0));
                    }
                } catch (Throwable unused) {
                }
            } else if (textView4 != null) {
                textView4.setText(Html.fromHtml(addOnBenefit.getDescription(), 0));
            }
            String description = addOnBenefit.getDescription();
            if (description == null || StringsKt.isBlank(description)) {
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                ViewGroup.LayoutParams layoutParams5 = textView3 != null ? textView3.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.addRule(15, -1);
                }
                if (textView3 != null) {
                    textView3.setLayoutParams(layoutParams6);
                }
            } else if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (cJRCircleImageViewV8 != null) {
                String icon = addOnBenefit.getIcon();
                Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                ExtensionsKt.zDWsfFRp(cJRCircleImageViewV8, icon, Bv3FS.ic_green_tick_plan_highlights);
            }
            if (textView3 != null) {
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(i11 == 0 ? 8 : 0);
            }
            if (i11 == addOnList.size() - 1) {
                ZQB7k.eszJ2B0a.jdF33N(viewInflate, Lx1jI.bsO5Vo(4));
            }
            LinearLayout linearLayout5 = this.offersLLRevamp;
            if (linearLayout5 != null) {
                linearLayout5.addView(viewInflate);
            }
            i11 = i12;
            i10 = i13;
        }
        y2LsG(expandAddOnBenefits);
    }

    public final void cHqesYC() {
        CJRProceedWidgetV8 cJRProceedWidgetV8 = this.proceedBtn;
        if (cJRProceedWidgetV8 != null) {
            cJRProceedWidgetV8.osx7Pl0E();
        }
    }

    @Override // Ml.RFQ3AA8
    public int getItemCount() {
        ArrayList arrayList = this.highlightedPlans;
        if ((arrayList != null ? arrayList.size() : 0) > 2) {
            return 2;
        }
        ArrayList arrayList2 = this.highlightedPlans;
        if (arrayList2 != null) {
            return arrayList2.size();
        }
        return 0;
    }

    @Override // Ml.RFQ3AA8
    public long getItemId(int position) {
        return position;
    }

    public final void nZA6mbkU(boolean isProceedButtonAvailable, boolean isSecondaryCtaAvailable) {
        if (isProceedButtonAvailable && isSecondaryCtaAvailable) {
            LinearLayout linearLayout = this.addOnBenefitsRevampContainer;
            if (linearLayout != null) {
                ZQB7k.eszJ2B0a.jdF33N(linearLayout, Lx1jI.bsO5Vo(128));
            }
            NestedScrollView nestedScrollView = this.offersScrollViewLayout;
            if (nestedScrollView != null) {
                ZQB7k.eszJ2B0a.jdF33N(nestedScrollView, Lx1jI.bsO5Vo(128));
                return;
            }
            return;
        }
        if (isProceedButtonAvailable || isSecondaryCtaAvailable) {
            LinearLayout linearLayout2 = this.addOnBenefitsRevampContainer;
            if (linearLayout2 != null) {
                ZQB7k.eszJ2B0a.jdF33N(linearLayout2, Lx1jI.bsO5Vo(68));
            }
            NestedScrollView nestedScrollView2 = this.offersScrollViewLayout;
            if (nestedScrollView2 != null) {
                ZQB7k.eszJ2B0a.jdF33N(nestedScrollView2, Lx1jI.bsO5Vo(68));
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.addOnBenefitsRevampContainer;
        if (linearLayout3 != null) {
            linearLayout3.setPadding(0, 0, 0, 0);
        }
        NestedScrollView nestedScrollView3 = this.offersScrollViewLayout;
        if (nestedScrollView3 != null) {
            nestedScrollView3.setPadding(0, 0, 0, 0);
        }
    }

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: ncaY0ovd, reason: merged with bridge method [inline-methods] */
    public p267im.W7Cnq5 kbvYIwF(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.v5_content_item_plan_detail, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new p267im.W7Cnq5(viewInflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof DialogInterface.OnClickListener) {
            this.dialogInterface = (DialogInterface.OnClickListener) context;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        cHqesYC();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        DialogInterface.OnClickListener onClickListener;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.plan_proceed_btn;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = VVpVRy.positive_button;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                DialogInterface.OnClickListener onClickListener2 = this.dialogInterface;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(getDialog(), -1);
                }
            } else {
                int i12 = VVpVRy.negative_button;
                if (numValueOf != null && numValueOf.intValue() == i12 && (onClickListener = this.dialogInterface) != null) {
                    onClickListener.onClick(getDialog(), -2);
                }
            }
        }
        if (v10 == null || v10.getId() != i10) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, NUIvmoc.CustomOredrSummaryBottomSheetDialogTheme);
        if (getArguments() == null) {
            throw new IllegalStateException();
        }
        Context context = getContext();
        if (context != null) {
            Bundle arguments = getArguments();
            this.categoryName = arguments != null ? arguments.getString("getCategory", "") : null;
            getParentFragment();
            GU39Hcg gU39Hcg = new GU39Hcg(context);
            String str = this.categoryName;
            GU39Hcg.fk0tr(gU39Hcg, str == null ? "" : str, "plan_details_bottom_sheet_shown", zECWbFJ(), null, null, null, null, 120, null);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: gm.Bv3FS
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Gyx10a.zQo6G(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.isOverlapping) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.clearFlags(2);
            }
            new Handler().postDelayed(new Runnable() { // from class: gm.U080F
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.yhZm6(this.njNibPNp);
                }
            }, 300L);
        }
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.p3_dialog_plan_details, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.dismissListener = null;
        this.dialogInterface = null;
        this.highlightedPlans = null;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        cHqesYC();
        DialogInterface.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            if ((dialog != null ? dialog.getWindow() : null) == null || Build.VERSION.SDK_INT < 26) {
                return;
            }
            Dialog dialog2 = getDialog();
            Window window = dialog2 != null ? dialog2.getWindow() : null;
            View decorView = window != null ? window.getDecorView() : null;
            if (decorView != null) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        TextView textView;
        String string2;
        String string3;
        Unit unit;
        Intrinsics.checkNotNullParameter(view, "view");
        this.sheetCloseIv = (ImageView) view.findViewById(VVpVRy.sheet_cross_iv);
        this.priceTextView = (TextView) view.findViewById(VVpVRy.price_tv);
        this.proceedBtn = (CJRProceedWidgetV8) view.findViewById(VVpVRy.plan_proceed_btn);
        this.secondaryCtaBtn = (TextView) view.findViewById(VVpVRy.secondaryCtaTv);
        this.subHeaderTextView = (TextView) view.findViewById(VVpVRy.subHeader);
        this.addOnBenefitsIcons = (CJROverlappingImageView) view.findViewById(VVpVRy.addOnBenefitsIcons);
        this.offersScrollViewLayout = (NestedScrollView) view.findViewById(VVpVRy.offers_scroll_view);
        this.tvBenefitsHeader = (TextView) view.findViewById(VVpVRy.tvBenefitsHeader);
        this.imgArrow = (ImageView) view.findViewById(VVpVRy.imgArrow);
        this.offersLLRevamp = (LinearLayout) view.findViewById(VVpVRy.offersLLRevamp);
        this.buttonsLL = (LinearLayout) view.findViewById(VVpVRy.buttonsLL);
        this.offersNestedScrollViewRevamp = (NestedScrollView) view.findViewById(VVpVRy.offers_scroll_view_revamp);
        this.addOnBenefitsRevampContainer = (LinearLayout) view.findViewById(VVpVRy.revamp_add_on_benefits_container_wrapper);
        Bundle arguments = getArguments();
        this.planAmount = arguments != null ? arguments.getString("amount") : null;
        CJRProceedWidgetV8 cJRProceedWidgetV8 = this.proceedBtn;
        if (cJRProceedWidgetV8 != null) {
            ExtensionsKt.eszJ2B0a(cJRProceedWidgetV8);
        }
        NestedScrollView nestedScrollView = this.offersScrollViewLayout;
        if (nestedScrollView != null) {
            ZQB7k.eszJ2B0a.jdF33N(nestedScrollView, Lx1jI.bsO5Vo(16));
        }
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("secondary_cta") : null;
        AAnYcst aAnYcst = serializable instanceof AAnYcst ? (AAnYcst) serializable : null;
        this.secondaryCTAData = aAnYcst;
        if (aAnYcst != null) {
            TextView textView2 = this.secondaryCtaBtn;
            if (textView2 != null) {
                ExtensionsKt.qLLw0g(textView2);
            }
            AAnYcst aAnYcst2 = this.secondaryCTAData;
            Intrinsics.checkNotNull(aAnYcst2);
            eYV4OT(aAnYcst2);
        } else {
            TextView textView3 = this.secondaryCtaBtn;
            if (textView3 != null) {
                ExtensionsKt.eszJ2B0a(textView3);
            }
        }
        nZA6mbkU(false, this.secondaryCTAData != null);
        View viewFindViewById = view.findViewById(VVpVRy.title);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView4 = (TextView) viewFindViewById;
        Bundle arguments3 = getArguments();
        String str = "";
        if (arguments3 == null || (string = arguments3.getString("title")) == null) {
            string = "";
        }
        textView4.setText(string);
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string3 = arguments4.getString("subheader_text")) == null) {
            textView = this.subHeaderTextView;
            if (textView != null) {
                ExtensionsKt.eszJ2B0a(textView);
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            TextView textView5 = this.subHeaderTextView;
            if (textView5 != null) {
                textView5.setText(string3);
            }
            TextView textView6 = this.subHeaderTextView;
            if (textView6 != null) {
                ExtensionsKt.qLLw0g(textView6);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                textView = this.subHeaderTextView;
                if (textView != null) {
                    ExtensionsKt.eszJ2B0a(textView);
                    Unit unit3 = Unit.INSTANCE;
                }
            }
        }
        TextView textView7 = this.priceTextView;
        if (textView7 != null) {
            textView7.setText(getString(net.one97.paytm.recharge.Gyx10a.v3_recharge_rs, this.planAmount));
        }
        TextView textView8 = (TextView) view.findViewById(VVpVRy.add_on_benefits_tv);
        this.addOnBenefitsTv = textView8;
        if (textView8 != null) {
            textView8.setText(getString(net.one97.paytm.recharge.Gyx10a.v5_additional_benefits_text));
        }
        TextView textView9 = this.addOnBenefitsTv;
        if (textView9 != null) {
            textView9.setVisibility(8);
        }
        View viewFindViewById2 = view.findViewById(VVpVRy.description);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView10 = (TextView) viewFindViewById2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string2 = arguments5.getString("info.msg.1")) != null) {
            str = string2;
        }
        textView10.setText(str);
        if (!TextUtils.isEmpty(textView10.getText())) {
            textView10.setVisibility(0);
        }
        Bundle arguments6 = getArguments();
        Serializable serializable2 = arguments6 != null ? arguments6.getSerializable("extra_data") : null;
        this.addOnBenefitList = serializable2 instanceof ArrayList ? (ArrayList) serializable2 : null;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || !arguments7.containsKey("extra_data")) {
            Bundle arguments8 = getArguments();
            if (arguments8 != null && arguments8.containsKey("plan.subscription")) {
                Bundle arguments9 = getArguments();
                ArrayList<String> stringArrayList = arguments9 != null ? arguments9.getStringArrayList("plan.subscription") : null;
                Intrinsics.checkNotNull(stringArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                sxFvHXY(stringArrayList);
            }
        } else {
            Bundle arguments10 = getArguments();
            boolean z10 = arguments10 != null ? arguments10.getBoolean("additional_benefits_expanded", true) : true;
            ArrayList arrayList = this.addOnBenefitList;
            if (arrayList != null) {
                awwDYus(arrayList, z10);
                RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(VVpVRy.addOnsHeader);
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: gm.VVpVRy
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            Gyx10a.eKMa02P(this.njNibPNp, view2);
                        }
                    });
                }
            }
        }
        Bundle arguments11 = getArguments();
        Serializable serializable3 = arguments11 != null ? arguments11.getSerializable("list.data") : null;
        this.highlightedPlans = serializable3 instanceof ArrayList ? (ArrayList) serializable3 : null;
        View viewFindViewById3 = view.findViewById(VVpVRy.plan_highlights);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        ArrayList arrayList2 = this.highlightedPlans;
        if (arrayList2 != null && (!arrayList2.isEmpty())) {
            recyclerView.setVisibility(0);
            Context context = view.getContext();
            ArrayList arrayList3 = this.highlightedPlans;
            recyclerView.setLayoutManager(new GridLayoutManager(context, (arrayList3 == null || arrayList3.size() != 1) ? 2 : 1));
            recyclerView.setAdapter(new MY3jR(this));
        }
        ImageView imageView = this.sheetCloseIv;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: gm.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Gyx10a.kizXFy(this.njNibPNp, view2);
                }
            });
        }
        CJRProceedWidgetV8 cJRProceedWidgetV9 = this.proceedBtn;
        if (cJRProceedWidgetV9 != null) {
            cJRProceedWidgetV9.setOnClickListener(this);
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            manager.rtsRj().rtsRj(this).zPJpxWz();
            super.show(manager, tag);
        } catch (Exception unused) {
        }
    }

    public final void sxFvHXY(ArrayList offers) {
        View view = getView();
        LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(VVpVRy.offersLL) : null;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (offers.isEmpty()) {
            if (linearLayout != null) {
                ExtensionsKt.eszJ2B0a(linearLayout);
            }
            TextView textView = this.addOnBenefitsTv;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.addOnBenefitsTv;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        NestedScrollView nestedScrollView = this.offersScrollViewLayout;
        if (nestedScrollView != null) {
            ExtensionsKt.qLLw0g(nestedScrollView);
        }
        LinearLayout linearLayout2 = this.addOnBenefitsRevampContainer;
        ViewParent parent = linearLayout2 != null ? linearLayout2.getParent() : null;
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(this.addOnBenefitsRevampContainer);
        if (linearLayout != null) {
            ExtensionsKt.qLLw0g(linearLayout);
        }
        LinearLayout linearLayout3 = this.buttonsLL;
        ViewGroup.LayoutParams layoutParams = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(8, VVpVRy.offers_scroll_view);
        }
        LinearLayout linearLayout4 = this.buttonsLL;
        if (linearLayout4 != null) {
            linearLayout4.setLayoutParams(layoutParams2);
        }
        Iterator it2 = offers.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            int i11 = i10 + 1;
            String str = (String) it2.next();
            View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.v5_content_item_add_on_benefit, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(VVpVRy.txt_add_on_title);
            TextView textView3 = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            View viewFindViewById2 = viewInflate.findViewById(VVpVRy.txt_add_on_description);
            TextView textView4 = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
            if (textView3 != null) {
                try {
                    textView3.setText(Html.fromHtml(str, 0));
                } catch (Throwable unused) {
                }
            }
            if (textView3 != null) {
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
            }
            if (textView4 != null) {
                ExtensionsKt.eszJ2B0a(textView4);
            }
            ViewGroup.LayoutParams layoutParams3 = textView3 != null ? textView3.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.addRule(13, -1);
            }
            if (textView3 != null) {
                textView3.setLayoutParams(layoutParams4);
            }
            if (i10 == 0) {
                View viewFindViewById3 = viewInflate.findViewById(VVpVRy.divider);
                if (viewFindViewById3 == null) {
                    viewFindViewById3 = null;
                }
                if (viewFindViewById3 != null) {
                    ZQB7k.eszJ2B0a.wtGiK9b(viewFindViewById3, 0);
                }
            }
            if (i10 == offers.size() - 1) {
                ZQB7k.eszJ2B0a.jdF33N(viewInflate, Lx1jI.bsO5Vo(4));
            }
            if (linearLayout != null) {
                linearLayout.addView(viewInflate);
            }
            i10 = i11;
        }
    }

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: tGEOvI2, reason: merged with bridge method [inline-methods] */
    public void aYNvW(p267im.W7Cnq5 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList arrayList = this.highlightedPlans;
        Intrinsics.checkNotNull(arrayList);
        Object obj = arrayList.get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.n84TFkA9((Pair) obj);
    }

    public final void y2LsG(boolean shouldExpandView) {
        if (shouldExpandView) {
            if (this.addOnBenefitsAvailable) {
                CJROverlappingImageView cJROverlappingImageView = this.addOnBenefitsIcons;
                if (cJROverlappingImageView != null) {
                    ExtensionsKt.eszJ2B0a(cJROverlappingImageView);
                }
                NestedScrollView nestedScrollView = this.offersNestedScrollViewRevamp;
                if (nestedScrollView != null) {
                    ExtensionsKt.qLLw0g(nestedScrollView);
                }
                this.isAddOnBenefitsExpanded = true;
                ImageView imageView = this.imgArrow;
                if (imageView != null) {
                    imageView.setImageResource(Bv3FS.chevron_up_dark);
                    return;
                }
                return;
            }
            return;
        }
        if (shouldExpandView) {
            throw new NoWhenBranchMatchedException();
        }
        CJROverlappingImageView cJROverlappingImageView2 = this.addOnBenefitsIcons;
        if (cJROverlappingImageView2 != null) {
            ExtensionsKt.qLLw0g(cJROverlappingImageView2);
        }
        NestedScrollView nestedScrollView2 = this.offersNestedScrollViewRevamp;
        if (nestedScrollView2 != null) {
            ExtensionsKt.eszJ2B0a(nestedScrollView2);
        }
        this.isAddOnBenefitsExpanded = false;
        ImageView imageView2 = this.imgArrow;
        if (imageView2 != null) {
            imageView2.setImageResource(Bv3FS.chevron_down_dark);
        }
    }

    public final void eYV4OT(AAnYcst secondaryCTAData) {
        TextView textView = this.secondaryCtaBtn;
        if (textView != null) {
            String textColor = secondaryCTAData.getTextColor();
            String str = UMYqOM.hVuJquitjUqBa;
            textView.setTextColor(AL02fFI.jAM6dcNA(textColor, str));
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            float cornerRadius = secondaryCTAData.getCornerRadius();
            int iJAM6dcNA = AL02fFI.jAM6dcNA(secondaryCTAData.getBgColor(), "#FFFFFF");
            int strokeWidthInDP = secondaryCTAData.getStrokeWidthInDP();
            textView.setBackground(ZQB7k.dUI84(cornerRadius, Integer.valueOf(iJAM6dcNA), AL02fFI.jAM6dcNA(secondaryCTAData.getBorderColor(), str), strokeWidthInDP));
            textView.setText(getString(secondaryCTAData.getButtonText()));
            textView.setOnClickListener(new View.OnClickListener() { // from class: gm.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Gyx10a.xdu68(this.njNibPNp, view);
                }
            });
        }
    }

    @Override // Ml.RFQ3AA8
    public int getItemViewType(int position) {
        return position;
    }
}
