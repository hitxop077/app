package net.one97.paytm.v2.features.offerdetail.ui;

import Z1.RXa.UMYqOM;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.vipcashback.GameOfferDetailModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
import net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\tJ\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004JE\u0010#\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0017¢\u0006\u0004\b,\u0010\u0004J\u0015\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0007¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0005¢\u0006\u0004\b0\u0010\u0004J)\u00106\u001a\u00020\u00052\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\b\u00105\u001a\u0004\u0018\u000104H\u0014¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010GR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010GR\u0016\u0010^\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010GR\u0016\u0010`\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010GR\u0016\u0010b\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010GR\u0016\u0010d\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010GR\u0016\u0010f\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010GR\u0016\u0010h\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010GR\u0016\u0010j\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010GR\u0016\u0010l\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010GR\u0016\u0010o\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010nR\u0016\u0010s\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010nR\u0016\u0010u\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010nR\u0016\u0010w\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010GR\u0016\u0010y\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010G¨\u0006z"}, d2 = {"Lnet/one97/paytm/v2/features/offerdetail/ui/CashBackOfferDetailActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initUI", "", "dUMDR3", "()Z", "rIHX3", "Lnc/MY3jR;", "qfNLGfG", "()Lnc/MY3jR;", "rVVCuD", "", "iKLSkMU1", "()Ljava/lang/String;", "xDFeab8G", "offerData", "fUgw8K", "(Lnc/MY3jR;)V", "rNBr2J6", "jjhZYMmG", "gWHlGdCk", "utI2b6", "v5dmPkk", "Landroid/content/Context;", "context", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "Ljava/util/ArrayList;", "eventLabels", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "qOG2riO", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "onBackPressed", "show", "showLoader", "(Z)V", "wF4dOnYr", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "xINpNt2d", "Lnet/one97/paytm/v2/features/offerdetail/viewmodel/GameCampainViewModel;", "mViewModel", "fdmP9GD", "Ljava/lang/String;", "mDeepLink", "vskcqLTQ", "campaingId", "Landroid/widget/TextView;", "pz7TsV", "Landroid/widget/TextView;", "voucherCopyCode", "dNE3s", "pinCopyCode", "Landroid/widget/Button;", "i2VlO", "Landroid/widget/Button;", "payButton", "Landroidx/core/widget/NestedScrollView;", "zigsCJW", "Landroidx/core/widget/NestedScrollView;", "scrollView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ca3iT", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bottomLayout", "Lcom/airbnb/lottie/LottieAnimationView;", "bBHqyf", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "xnFvJEz", "winningTextView", "cOkM2", "cashbackText", "sRtu3PUY", "validity", "ytgMq", "voucherCodeText", "lw3QOa", "voucherCodeLabel", "qLTwSRg", "pinCodeLabel", "kEFka3", "pinCodeText", "nhkrxQ", "tvHowToRedeemText", "gzG2nSGx", "tvHowToRedeem", "aunfN", "Landroid/view/View;", "seperator5", "lxTJQA", "seperator3", "c7YX1WU9", "seperator4", "unpHX", "seperator2", "jac3rpKK", "tvTncLabel", "egwiL", "tvTncText", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashBackOfferDetailActivity extends AJRCashBackBaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public View seperator5;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public LottieAnimationView loader;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public View seperator4;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView cashbackText;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public ConstraintLayout bottomLayout;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView pinCopyCode;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public TextView tvTncText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String mDeepLink;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public TextView tvHowToRedeem;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Button payButton;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public TextView tvTncLabel;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public TextView pinCodeText;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView voucherCodeLabel;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public View seperator3;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public TextView tvHowToRedeemText;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView voucherCopyCode;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public TextView pinCodeLabel;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView validity;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public View seperator2;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String campaingId = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public GameCampainViewModel mViewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView winningTextView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView voucherCodeText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public NestedScrollView scrollView;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $eventAction;
        final /* synthetic */ String $eventCategory;
        final /* synthetic */ ArrayList<String> $eventLabels;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, String str, String str2, ArrayList<String> arrayList, String str3, String str4, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$eventCategory = str;
            this.$eventAction = str2;
            this.$eventLabels = arrayList;
            this.$screenName = str3;
            this.$verticalId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, this.$screenName, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$context, this.$eventCategory, this.$eventAction, this.$eventLabels, null, this.$screenName, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public final /* synthetic */ androidx.lifecycle.ZKBAd vo5p9AUA;

        public MY3jR(androidx.lifecycle.ZKBAd zKBAd) {
            this.vo5p9AUA = zKBAd;
        }

        @Override // androidx.lifecycle.RNKsLmd
        public void onChanged(Object t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            if (t10 instanceof p411nc.Jg4Z0Io9) {
                Intent intent = new Intent(CashBackOfferDetailActivity.this, (Class<?>) CashbackCompaignGameDetail.class);
                intent.putExtra("supercashGame", (Serializable) t10);
                intent.putExtra("isActivated", true);
                if (CashBackOfferDetailActivity.this.xDFeab8G().length() > 0) {
                    intent.putExtra("activityName", CashBackOfferDetailActivity.this.xDFeab8G());
                }
                CashBackOfferDetailActivity.this.startActivityForResult(intent, 105);
            }
            androidx.lifecycle.ZKBAd zKBAd = this.vo5p9AUA;
            if (zKBAd != null) {
                zKBAd.removeObserver(this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ClickableSpan {
        public RFQ3AA8() {
        }

        public static final void aXYSYCVY(CashBackOfferDetailActivity cashBackOfferDetailActivity) {
            NestedScrollView nestedScrollView = cashBackOfferDetailActivity.scrollView;
            TextView textView = null;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                nestedScrollView = null;
            }
            TextView textView2 = cashBackOfferDetailActivity.validity;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("validity");
            } else {
                textView = textView2;
            }
            nestedScrollView.scrollTo(0, textView.getBottom());
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            CommonMethods.eszJ2B0a.jdF33N(textView);
            NestedScrollView nestedScrollView = CashBackOfferDetailActivity.this.scrollView;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                nestedScrollView = null;
            }
            final CashBackOfferDetailActivity cashBackOfferDetailActivity = CashBackOfferDetailActivity.this;
            nestedScrollView.post(new Runnable() { // from class: net.one97.paytm.v2.features.offerdetail.ui.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    CashBackOfferDetailActivity.RFQ3AA8.aXYSYCVY(cashBackOfferDetailActivity);
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(CashBackOfferDetailActivity.this.getApplicationContext(), CashBackOfferDetailActivity.this.utI2b6() ? Mp.LNd998w.color_1576DB : Mp.LNd998w.color_00b9f5));
        }
    }

    public static final void e6J7pX(CashBackOfferDetailActivity cashBackOfferDetailActivity, p411nc.MY3jR mY3jR) {
        cashBackOfferDetailActivity.showLoader(false);
        Intrinsics.checkNotNull(mY3jR);
        cashBackOfferDetailActivity.fUgw8K(mY3jR);
    }

    public static final Unit fuOP47Cb(CashBackOfferDetailActivity cashBackOfferDetailActivity) {
        cashBackOfferDetailActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void initUI() {
        this.voucherCopyCode = (TextView) findViewById(Mp.W7Cnq5.voucherCopyCode);
        this.pinCopyCode = (TextView) findViewById(Mp.W7Cnq5.pinCopyCode);
        this.payButton = (Button) findViewById(Mp.W7Cnq5.payButton);
        this.scrollView = (NestedScrollView) findViewById(Mp.W7Cnq5.scrollView);
        this.bottomLayout = (ConstraintLayout) findViewById(Mp.W7Cnq5.bottomLayout);
        this.loader = (LottieAnimationView) findViewById(Mp.W7Cnq5.loader);
        this.winningTextView = (TextView) findViewById(Mp.W7Cnq5.winningTextView);
        this.cashbackText = (TextView) findViewById(Mp.W7Cnq5.cashbackText);
        this.validity = (TextView) findViewById(Mp.W7Cnq5.validity);
        this.voucherCodeText = (TextView) findViewById(Mp.W7Cnq5.voucherCodeText);
        this.voucherCodeLabel = (TextView) findViewById(Mp.W7Cnq5.voucherCodeLabel);
        this.pinCodeLabel = (TextView) findViewById(Mp.W7Cnq5.pinCodeLabel);
        this.pinCodeText = (TextView) findViewById(Mp.W7Cnq5.pinCodeText);
        this.tvHowToRedeemText = (TextView) findViewById(Mp.W7Cnq5.tv_how_to_redeem_text);
        this.tvHowToRedeem = (TextView) findViewById(Mp.W7Cnq5.tv_how_to_redeem);
        this.seperator5 = findViewById(Mp.W7Cnq5.seperator5);
        this.tvTncLabel = (TextView) findViewById(Mp.W7Cnq5.tv_tnc_label);
        this.tvTncText = (TextView) findViewById(Mp.W7Cnq5.tv_tnc_text);
        this.seperator3 = findViewById(Mp.W7Cnq5.seperator3);
        this.seperator4 = findViewById(Mp.W7Cnq5.seperator4);
        this.seperator2 = findViewById(Mp.W7Cnq5.seperator2);
    }

    public static final Unit j22Ow9vN(CashBackOfferDetailActivity cashBackOfferDetailActivity) {
        cashBackOfferDetailActivity.onBackPressed();
        return Unit.INSTANCE;
    }

    public static final Unit lMYBjm1Z(CashBackOfferDetailActivity cashBackOfferDetailActivity, String str) {
        if (Intrinsics.areEqual(str, Zp.RFQ3AA8.GU39Hcg.eszJ2B0a.oZ7qYn())) {
            net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
            new net.one97.paytm.vipcashback.helper.H8UuVVi().rtsRj(null, CommonUtility.eszJ2B0a.rrOpSI(), null, cashBackOfferDetailActivity);
        }
        return Unit.INSTANCE;
    }

    public static final void pJRO5(CashBackOfferDetailActivity cashBackOfferDetailActivity, String str) {
        TextView textView = cashBackOfferDetailActivity.tvTncLabel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView3 = cashBackOfferDetailActivity.tvTncText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = cashBackOfferDetailActivity.tvTncText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
            textView4 = null;
        }
        Spanned spannedFromHtml = Html.fromHtml(str, 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        textView4.setText(StringsKt.trim(spannedFromHtml));
        TextView textView5 = cashBackOfferDetailActivity.tvTncText;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
        } else {
            textView2 = textView5;
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        cashBackOfferDetailActivity.rNBr2J6();
    }

    public static final void pLwVUFgf(CashBackOfferDetailActivity cashBackOfferDetailActivity, GameOfferDetailModel gameOfferDetailModel) {
        if (gameOfferDetailModel != null) {
            cashBackOfferDetailActivity.showLoader(false);
            if (gameOfferDetailModel.isGameCampaign) {
                GameCampainViewModel gameCampainViewModel = cashBackOfferDetailActivity.mViewModel;
                androidx.lifecycle.ZKBAd zKBAdUeK9oLv = gameCampainViewModel != null ? gameCampainViewModel.ueK9oLv() : null;
                if (zKBAdUeK9oLv != null) {
                    zKBAdUeK9oLv.observe(cashBackOfferDetailActivity, cashBackOfferDetailActivity.new MY3jR(zKBAdUeK9oLv));
                }
            }
        }
    }

    private final void qOG2riO(Context context, String eventCategory, String eventAction, ArrayList eventLabels, String screenName, String verticalId) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new LNd998w(context, eventCategory, eventAction, eventLabels, screenName, verticalId, null), 2, null);
    }

    public static final void rpQQ1bZ(final CashBackOfferDetailActivity cashBackOfferDetailActivity, CJRCommonNetworkCall cJRCommonNetworkCall) {
        cashBackOfferDetailActivity.showLoader(false);
        CommonMethods.eszJ2B0a.h50zL1N(cashBackOfferDetailActivity, new Function0() { // from class: net.one97.paytm.v2.features.offerdetail.ui.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CashBackOfferDetailActivity.j22Ow9vN(this.njNibPNp);
            }
        });
    }

    public static final void t6vEnjR(final CashBackOfferDetailActivity cashBackOfferDetailActivity, NetworkCustomError networkCustomError) {
        cashBackOfferDetailActivity.showLoader(false);
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(networkCustomError);
        companion.qCP0O(networkCustomError, cashBackOfferDetailActivity, Boolean.FALSE, new Function0() { // from class: net.one97.paytm.v2.features.offerdetail.ui.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CashBackOfferDetailActivity.fuOP47Cb(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean utI2b6() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void vuQglJb(CashBackOfferDetailActivity cashBackOfferDetailActivity, p411nc.MY3jR mY3jR, View view) {
        String string;
        GameCampainViewModel gameCampainViewModel;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Intrinsics.checkNotNull(view);
        companion.jdF33N(view);
        ArrayList arrayList = new ArrayList();
        String str = cashBackOfferDetailActivity.campaingId;
        if (str != null) {
            arrayList.add(str);
        }
        cashBackOfferDetailActivity.qOG2riO(cashBackOfferDetailActivity, "cashback_offers", "activate_offers_clicked", arrayList, "/offer-details", CommonUtility.eszJ2B0a.bzHsCEa());
        if (mY3jR == null || (string = Integer.valueOf(mY3jR.getId()).toString()) == null || (gameCampainViewModel = cashBackOfferDetailActivity.mViewModel) == null) {
            return;
        }
        gameCampainViewModel.mdZSo(true, string);
    }

    public final boolean dUMDR3() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getBooleanExtra("showHomeOnBack", false);
        }
        return false;
    }

    public final void gWHlGdCk() {
        if (this.payButton == null) {
            return;
        }
        int i10 = utI2b6() ? Mp.LNd998w.color_006FBF : Mp.LNd998w.color_004299;
        Button button = this.payButton;
        View view = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
            button = null;
        }
        button.setBackgroundTintList(null);
        Button button2 = this.payButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
            button2 = null;
        }
        float f10 = 4.0f * button2.getResources().getDisplayMetrics().density;
        Button button3 = this.payButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payButton");
        } else {
            view = button3;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, i10));
        gradientDrawable.setCornerRadius(f10);
        view.setBackground(gradientDrawable);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final String iKLSkMU1() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID, "")) == null) ? "" : string;
    }

    public final void jjhZYMmG() {
        Pair pair = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.winningTextView), Integer.valueOf(Kc.LNd998w.dimen_24sp));
        Integer numValueOf = Integer.valueOf(Mp.W7Cnq5.cashbackText);
        int i10 = Mp.N1vNRFSd.dimen_14sp;
        Pair pair2 = TuplesKt.to(numValueOf, Integer.valueOf(i10));
        Pair pair3 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.validity), Integer.valueOf(i10));
        Integer numValueOf2 = Integer.valueOf(Mp.W7Cnq5.voucherCodeLabel);
        int i11 = Kc.LNd998w.dimen_10sp;
        Pair pair4 = TuplesKt.to(numValueOf2, Integer.valueOf(i11));
        Pair pair5 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.voucherCodeText), Integer.valueOf(i10));
        Pair pair6 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.voucherCopyCode), Integer.valueOf(i10));
        Pair pair7 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.pinCodeLabel), Integer.valueOf(i11));
        Pair pair8 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.pinCodeText), Integer.valueOf(i10));
        Pair pair9 = TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.pinCopyCode), Integer.valueOf(i10));
        Integer numValueOf3 = Integer.valueOf(Mp.W7Cnq5.tv_your_payment_details);
        int i12 = Mp.N1vNRFSd.dimen_16sp;
        try {
            for (Pair pair10 : CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, TuplesKt.to(numValueOf3, Integer.valueOf(i12)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_how_to_redeem), Integer.valueOf(i12)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_how_to_redeem_text), Integer.valueOf(i10)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_tnc_label), Integer.valueOf(Kc.LNd998w.dimen_12sp)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_tnc_text), Integer.valueOf(i10)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.payButton), Integer.valueOf(i12)), TuplesKt.to(Integer.valueOf(Mp.W7Cnq5.tv_agree_term_condition), Integer.valueOf(i10))})) {
                int iIntValue = ((Number) pair10.component1()).intValue();
                int iIntValue2 = ((Number) pair10.component2()).intValue();
                try {
                    TextView textView = (TextView) findViewById(iIntValue);
                    if (textView != null) {
                        textView.setTextSize(0, getResources().getDimension(iIntValue2));
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        } catch (Exception unused2) {
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 105) {
            setResult(-1, getIntent());
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (dUMDR3()) {
            CommonMethods.eszJ2B0a.cNOKsX(this);
        } else {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            int id2 = view.getId();
            if (id2 == Mp.W7Cnq5.back_arrow) {
                onBackPressed();
                return;
            }
            if (id2 == Mp.W7Cnq5.payButton) {
                CommonMethods.eszJ2B0a.jdF33N(view);
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(this, this.mDeepLink);
                net.one97.paytm.vipcashback.utils.LksRT6.eszJ2B0a.eLbhX59K(true);
                ArrayList arrayList = new ArrayList();
                String str = this.campaingId;
                if (str != null) {
                    arrayList.add(str);
                }
                qOG2riO(this, "cashback_offers", "transaction_cta_clicked", arrayList, "/offer-details", "cashback");
            }
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AfGFIA activateOfferDetailModel;
        AfGFIA gameOfferDetail;
        AfGFIA campaignResponse;
        androidx.lifecycle.ZKBAd zKBAdPYrsb;
        androidx.lifecycle.ZKBAd zKBAdP5ixf7A;
        AfGFIA tncData;
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Uc.AAnYcst.qLLw0g(this, hicDZWELbhX59K != null ? hicDZWELbhX59K.isDarkModeEnabled() : false);
        super.onCreate(savedInstanceState);
        nimiGA(Kc.RFQ3AA8.color_002d90);
        setContentView(Mp.GU39Hcg.layout_voucher_detail);
        initUI();
        rNBr2J6();
        int i10 = Mp.W7Cnq5.back_arrow;
        ((ImageView) findViewById(i10)).setOnClickListener(this);
        net.one97.paytm.vipcashback.utils.RNKsLmd rNKsLmd = net.one97.paytm.vipcashback.utils.RNKsLmd.eszJ2B0a;
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        net.one97.paytm.vipcashback.utils.RNKsLmd.eLbhX59K(rNKsLmd, viewFindViewById, 0, 2, null);
        Bp.RFQ3AA8 rfq3aa8EszJ2B0a = Bp.MY3jR.eszJ2B0a().aXYSYCVY(new p752yp.JQAVH(this)).eLbhX59K(new Cp.MY3jR(this)).eszJ2B0a();
        GameCampainViewModel gameCampainViewModelDUI84 = rfq3aa8EszJ2B0a.dUI84();
        this.mViewModel = gameCampainViewModelDUI84;
        if (gameCampainViewModelDUI84 != null) {
            rfq3aa8EszJ2B0a.osx7Pl0E(gameCampainViewModelDUI84);
        }
        wF4dOnYr();
        GameCampainViewModel gameCampainViewModel = this.mViewModel;
        if (gameCampainViewModel != null && (tncData = gameCampainViewModel.getTncData()) != null) {
            tncData.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashBackOfferDetailActivity.pJRO5(this.njNibPNp, (String) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel2 = this.mViewModel;
        if (gameCampainViewModel2 != null && (zKBAdP5ixf7A = gameCampainViewModel2.p5ixf7A()) != null) {
            zKBAdP5ixf7A.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashBackOfferDetailActivity.t6vEnjR(this.njNibPNp, (NetworkCustomError) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel3 = this.mViewModel;
        if (gameCampainViewModel3 != null && (zKBAdPYrsb = gameCampainViewModel3.pYrsb()) != null) {
            zKBAdPYrsb.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.RFQ3AA8
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashBackOfferDetailActivity.rpQQ1bZ(this.njNibPNp, (CJRCommonNetworkCall) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel4 = this.mViewModel;
        if (gameCampainViewModel4 != null && (campaignResponse = gameCampainViewModel4.getCampaignResponse()) != null) {
            campaignResponse.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.LNd998w
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashBackOfferDetailActivity.e6J7pX(this.njNibPNp, (p411nc.MY3jR) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel5 = this.mViewModel;
        if (gameCampainViewModel5 != null && (gameOfferDetail = gameCampainViewModel5.getGameOfferDetail()) != null) {
            gameOfferDetail.observe(this, new RNKsLmd() { // from class: net.one97.paytm.v2.features.offerdetail.ui.N1vNRFSd
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    CashBackOfferDetailActivity.pLwVUFgf(this.njNibPNp, (GameOfferDetailModel) obj);
                }
            });
        }
        GameCampainViewModel gameCampainViewModel6 = this.mViewModel;
        if (gameCampainViewModel6 == null || (activateOfferDetailModel = gameCampainViewModel6.getActivateOfferDetailModel()) == null) {
            return;
        }
        activateOfferDetailModel.observe(this, new AAnYcst(new Function1() { // from class: net.one97.paytm.v2.features.offerdetail.ui.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CashBackOfferDetailActivity.lMYBjm1Z(this.njNibPNp, (String) obj);
            }
        }));
    }

    public final p411nc.MY3jR qfNLGfG() {
        Bundle extras;
        Intent intent = getIntent();
        Serializable serializable = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getSerializable("campaign");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.cashback.posttxn.Campaign");
        return (p411nc.MY3jR) serializable;
    }

    public final boolean rIHX3() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.containsKey("campaign");
    }

    public final void rNBr2J6() {
        gWHlGdCk();
        jjhZYMmG();
        if (utI2b6()) {
            try {
                View viewFindViewById = findViewById(Mp.W7Cnq5.layout_voucher_detail_parent);
                Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                Intrinsics.checkNotNull(viewFindViewById);
                int iELbhX59K = xbU7b.eLbhX59K(viewFindViewById, Mp.RFQ3AA8.surface4);
                int iELbhX59K2 = xbU7b.eLbhX59K(viewFindViewById, Mp.RFQ3AA8.textNeutralStrong);
                int iELbhX59K3 = xbU7b.eLbhX59K(viewFindViewById, Mp.RFQ3AA8.textNeutralMedium);
                int iELbhX59K4 = xbU7b.eLbhX59K(viewFindViewById, Mp.RFQ3AA8.borderNeutralWeak);
                int iELbhX59K5 = xbU7b.eLbhX59K(viewFindViewById, Mp.RFQ3AA8.iconNeutralStrong);
                viewFindViewById.setBackgroundColor(iELbhX59K);
                NestedScrollView nestedScrollView = this.scrollView;
                TextView textView = null;
                if (nestedScrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    nestedScrollView = null;
                }
                View childAt = nestedScrollView.getChildAt(0);
                if (childAt == null) {
                    childAt = null;
                }
                if (childAt != null) {
                    childAt.setBackgroundColor(iELbhX59K);
                }
                ConstraintLayout constraintLayout = this.bottomLayout;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                    constraintLayout = null;
                }
                constraintLayout.setBackgroundColor(iELbhX59K);
                TextView textView2 = this.winningTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("winningTextView");
                    textView2 = null;
                }
                textView2.setTextColor(iELbhX59K2);
                TextView textView3 = this.cashbackText;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cashbackText");
                    textView3 = null;
                }
                textView3.setTextColor(iELbhX59K3);
                TextView textView4 = this.validity;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("validity");
                    textView4 = null;
                }
                textView4.setTextColor(iELbhX59K2);
                TextView textView5 = this.validity;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("validity");
                    textView5 = null;
                }
                Drawable[] compoundDrawables = textView5.getCompoundDrawables();
                Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
                Iterator it2 = ArraysKt.filterNotNull(compoundDrawables).iterator();
                while (it2.hasNext()) {
                    ((Drawable) it2.next()).mutate().setColorFilter(iELbhX59K5, PorterDuff.Mode.SRC_IN);
                }
                TextView textView6 = this.voucherCodeLabel;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                    textView6 = null;
                }
                textView6.setTextColor(iELbhX59K3);
                TextView textView7 = this.pinCodeLabel;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinCodeLabel");
                    textView7 = null;
                }
                textView7.setTextColor(iELbhX59K3);
                TextView textView8 = this.tvHowToRedeem;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeem");
                    textView8 = null;
                }
                textView8.setTextColor(iELbhX59K2);
                TextView textView9 = this.tvHowToRedeemText;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
                    textView9 = null;
                }
                textView9.setTextColor(iELbhX59K3);
                TextView textView10 = this.tvTncLabel;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                    textView10 = null;
                }
                textView10.setTextColor(iELbhX59K3);
                TextView textView11 = this.tvTncText;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTncText");
                } else {
                    textView = textView11;
                }
                textView.setTextColor(iELbhX59K2);
                TextView textView12 = (TextView) findViewById(Mp.W7Cnq5.tv_agree_term_condition);
                if (textView12 != null) {
                    textView12.setTextColor(iELbhX59K3);
                }
                ImageView imageView = (ImageView) findViewById(Mp.W7Cnq5.back_arrow);
                if (imageView != null) {
                    imageView.clearColorFilter();
                    imageView.setImageResource(Mp.XbU7b.ic_back_arrow_cashback_dark);
                }
                Iterator it3 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(Mp.W7Cnq5.seperator1), Integer.valueOf(Mp.W7Cnq5.seperator2), Integer.valueOf(Mp.W7Cnq5.seperator3), Integer.valueOf(Mp.W7Cnq5.seperator4), Integer.valueOf(Mp.W7Cnq5.seperator5)}).iterator();
                while (it3.hasNext()) {
                    View viewFindViewById2 = findViewById(((Number) it3.next()).intValue());
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setBackgroundColor(iELbhX59K4);
                    }
                }
                Window window = getWindow();
                if (window != null) {
                    window.setStatusBarColor(iELbhX59K);
                }
                View viewFindViewById3 = findViewById(getStatusBarId());
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setBackgroundColor(iELbhX59K);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final boolean rVVCuD() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.containsKey(p497q7.SFMiYa.CASHBACK_CAMPAIGN_ID);
    }

    public final void showLoader(boolean show) {
        LottieAnimationView lottieAnimationView = null;
        if (show) {
            LottieAnimationView lottieAnimationView2 = this.loader;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loader");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
            return;
        }
        LottieAnimationView lottieAnimationView3 = this.loader;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loader");
        } else {
            lottieAnimationView = lottieAnimationView3;
        }
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
    }

    public final void v5dmPkk() {
        String string = getString(Mp.HicDZW.cashback_term_and_condition);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Mp.HicDZW.cashback_agree_term_and_condition);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2 + " " + string);
        spannableString.setSpan(new RFQ3AA8(), spannableString.length() - string.length(), spannableString.length(), 33);
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.tv_agree_term_condition);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void wF4dOnYr() {
        if (!rVVCuD()) {
            if (rIHX3()) {
                fUgw8K(qfNLGfG());
            }
        } else {
            showLoader(true);
            String strIKLSkMU1 = iKLSkMU1();
            GameCampainViewModel gameCampainViewModel = this.mViewModel;
            if (gameCampainViewModel != null) {
                gameCampainViewModel.n40GqHTQ(strIKLSkMU1);
            }
        }
    }

    public final void fUgw8K(final p411nc.MY3jR offerData) {
        String progressScreenCta;
        String deeplinkUrl;
        String validUpto;
        String tnc;
        String tnc2;
        String shortDescription;
        String offerTextOverride;
        ArrayList arrayList = new ArrayList();
        if (rVVCuD()) {
            String strIKLSkMU1 = iKLSkMU1();
            if (strIKLSkMU1 != null && strIKLSkMU1.length() != 0) {
                arrayList.add(strIKLSkMU1);
            }
        } else if (rIHX3()) {
            p411nc.MY3jR mY3jRQfNLGfG = qfNLGfG();
            String strValueOf = String.valueOf(mY3jRQfNLGfG.getId());
            if (strValueOf != null && strValueOf.length() != 0) {
                arrayList.add(String.valueOf(mY3jRQfNLGfG.getId()));
            }
        }
        qOG2riO(this, "cashback_offers", "screenview", arrayList, "/offer-details", "cashback");
        NestedScrollView nestedScrollView = this.scrollView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView = null;
        }
        nestedScrollView.setVisibility(0);
        Unit unit = Unit.INSTANCE;
        ConstraintLayout constraintLayout = this.bottomLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(0);
        if (offerData != null) {
            this.campaingId = String.valueOf(offerData.getId());
        }
        if (offerData != null && (offerTextOverride = offerData.getOfferTextOverride()) != null) {
            TextView textView = this.winningTextView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("winningTextView");
                textView = null;
            }
            textView.setText(offerTextOverride);
        }
        if (offerData != null && (shortDescription = offerData.getShortDescription()) != null) {
            TextView textView2 = this.cashbackText;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cashbackText");
                textView2 = null;
            }
            textView2.setText(shortDescription);
        }
        if (offerData != null) {
            String deeplinkUrl2 = offerData.getDeeplinkUrl();
            if (deeplinkUrl2 != null) {
                this.mDeepLink = deeplinkUrl2;
            }
            String backgroundImageUrl = offerData.getBackgroundImageUrl();
            if (backgroundImageUrl != null && backgroundImageUrl.length() != 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), backgroundImageUrl, null, 2, null), (ImageView) findViewById(Mp.W7Cnq5.cardImage), null, 2, null);
            }
            TextView textView3 = this.pinCodeLabel;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeLabel");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.pinCodeText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCodeText");
                textView4 = null;
            }
            textView4.setVisibility(8);
            TextView textView5 = this.pinCopyCode;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinCopyCode");
                textView5 = null;
            }
            textView5.setVisibility(8);
            TextView textView6 = this.voucherCodeText;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeText");
                textView6 = null;
            }
            textView6.setVisibility(8);
            TextView textView7 = this.voucherCodeLabel;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCodeLabel");
                textView7 = null;
            }
            textView7.setVisibility(8);
            TextView textView8 = this.voucherCopyCode;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voucherCopyCode");
                textView8 = null;
            }
            textView8.setVisibility(8);
            View view = this.seperator3;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator3");
                view = null;
            }
            view.setVisibility(8);
            View view2 = this.seperator4;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator4");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        TextView textView9 = this.tvHowToRedeemText;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeemText");
            textView9 = null;
        }
        textView9.setVisibility(8);
        TextView textView10 = this.tvHowToRedeem;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvHowToRedeem");
            textView10 = null;
        }
        textView10.setVisibility(8);
        View view3 = this.seperator5;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seperator5");
            view3 = null;
        }
        view3.setVisibility(8);
        if (offerData != null && (tnc2 = offerData.getTnc()) != null) {
            GameCampainViewModel gameCampainViewModel = this.mViewModel;
            if (gameCampainViewModel != null) {
                gameCampainViewModel.t6NhO2(tnc2);
            }
            TextView textView11 = this.tvTncLabel;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTncLabel");
                textView11 = null;
            }
            textView11.setVisibility(8);
            TextView textView12 = this.tvTncText;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(UMYqOM.obm);
                textView12 = null;
            }
            textView12.setVisibility(8);
        }
        if (offerData != null && ((tnc = offerData.getTnc()) == null || tnc.length() == 0)) {
            View view4 = this.seperator3;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator3");
                view4 = null;
            }
            view4.setVisibility(8);
            View view5 = this.seperator4;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seperator4");
                view5 = null;
            }
            view5.setVisibility(8);
        }
        if (offerData != null && (validUpto = offerData.getValidUpto()) != null && validUpto.length() != 0) {
            TextView textView13 = this.validity;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("validity");
                textView13 = null;
            }
            if (textView13 != null) {
                textView13.setText(getString(Mp.HicDZW.valid_upto, CommonMethods.eszJ2B0a.eTQUrp("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "dd MMM yyyy", validUpto)));
            }
        }
        if (!offerData.isAutoActivate()) {
            Button button = this.payButton;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button = null;
            }
            button.setVisibility(0);
            Button button2 = this.payButton;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button2 = null;
            }
            Resources resources = getResources();
            button2.setText(resources != null ? resources.getString(Mp.HicDZW.activate_offer) : null);
            Button button3 = this.payButton;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button3 = null;
            }
            button3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.offerdetail.ui.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    CashBackOfferDetailActivity.vuQglJb(this.njNibPNp, offerData, view6);
                }
            });
        } else if (!offerData.getDeepLink().booleanValue() || (progressScreenCta = offerData.getProgressScreenCta()) == null || progressScreenCta.length() == 0 || (deeplinkUrl = offerData.getDeeplinkUrl()) == null || deeplinkUrl.length() == 0) {
            ConstraintLayout constraintLayout2 = this.bottomLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                constraintLayout2 = null;
            }
            constraintLayout2.setVisibility(8);
        } else {
            Button button4 = this.payButton;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button4 = null;
            }
            button4.setVisibility(0);
            ConstraintLayout constraintLayout3 = this.bottomLayout;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                constraintLayout3 = null;
            }
            constraintLayout3.setVisibility(0);
            Button button5 = this.payButton;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button5 = null;
            }
            button5.setText(offerData.getProgressScreenCta());
            Button button6 = this.payButton;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payButton");
                button6 = null;
            }
            button6.setOnClickListener(this);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this), offerData.getNewOffersImageUrl(), null, 2, null).aB0u11(Integer.valueOf(Mp.XbU7b.cashback_bg_place_holder)), (ImageView) findViewById(Mp.W7Cnq5.cardOfferImage), null, 2, null);
        v5dmPkk();
        rNBr2J6();
    }

    public final String xDFeab8G() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        String str = pJAFbdR.ZMGqlIDB;
        if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("activityName", str)) != null) {
            return string;
        }
        return str;
    }
}
