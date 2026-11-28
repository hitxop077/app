package net.one97.paytm.recharge.ordersummary.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p237hm.I1KGSb0S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010 R\"\u0010*\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\"\u00102\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\u001a\u00108\u001a\u0002038\u0006X\u0086D¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R$\u0010@\u001a\u0004\u0018\u0001098\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010D\u001a\u0004\u0018\u0001098\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010;\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?¨\u0006E"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRProcessingOrderSummaryLayoutV8;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "Landroid/content/Context;", "mContext", "Landroid/view/ViewGroup;", "rootLayout", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "cart", "Ljm/Lx1jI;", "onSummaryRequired", "Landroid/view/View$OnClickListener;", "clickListener", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljm/Lx1jI;Landroid/view/View$OnClickListener;Ljm/Gyx10a;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "", "getLayoutResId", "()I", "", "uTIfLNK0", "()V", "uYRSwDm", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "mTWLV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "Lhm/I1KGSb0S$MY3jR;", "listener", "yxejkub", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lhm/I1KGSb0S$MY3jR;)V", "rJCQt16", "q1ORKN", "", "pz7TsV", "Ljava/lang/String;", "getPENDING_LOTTIE_JSON", "()Ljava/lang/String;", "setPENDING_LOTTIE_JSON", "(Ljava/lang/String;)V", "PENDING_LOTTIE_JSON", "dNE3s", "getFAILED_LOTTIE_JSON", "setFAILED_LOTTIE_JSON", "FAILED_LOTTIE_JSON", "i2VlO", "getSUCCESS_LOTTIE_JSON", "setSUCCESS_LOTTIE_JSON", "SUCCESS_LOTTIE_JSON", "", "zigsCJW", "J", "getDELAY_IN_MILLI_FINAL_STATE_TRANSITION", "()J", "DELAY_IN_MILLI_FINAL_STATE_TRANSITION", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRProcessingOrderSummaryChildLayoutV8;", "ca3iT", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRProcessingOrderSummaryChildLayoutV8;", "getPaymentProcessingView", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJRProcessingOrderSummaryChildLayoutV8;", "setPaymentProcessingView", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJRProcessingOrderSummaryChildLayoutV8;)V", "paymentProcessingView", "bBHqyf", "getRechargeProcessingView", "setRechargeProcessingView", "rechargeProcessingView", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRProcessingOrderSummaryLayoutV8 extends CJRProcessingOrderSummaryLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public CJRProcessingOrderSummaryChildLayoutV8 rechargeProcessingView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CJRProcessingOrderSummaryChildLayoutV8 paymentProcessingView;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String FAILED_LOTTIE_JSON;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String SUCCESS_LOTTIE_JSON;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String PENDING_LOTTIE_JSON;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final long DELAY_IN_MILLI_FINAL_STATE_TRANSITION;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ CJRProcessingOrderSummaryLayoutV8 aXYSYCVY;
        public final /* synthetic */ I1KGSb0S.MY3jR eLbhX59K;
        public final /* synthetic */ CJRProcessingOrderSummaryChildLayoutV8 eszJ2B0a;

        public AAnYcst(CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8, CJRProcessingOrderSummaryLayoutV8 cJRProcessingOrderSummaryLayoutV8, I1KGSb0S.MY3jR mY3jR) {
            this.eszJ2B0a = cJRProcessingOrderSummaryChildLayoutV8;
            this.aXYSYCVY = cJRProcessingOrderSummaryLayoutV8;
            this.eLbhX59K = mY3jR;
        }

        public static final void aXYSYCVY(I1KGSb0S.MY3jR mY3jR) {
            mY3jR.eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.q1ORKN(this.aXYSYCVY.getSUCCESS_LOTTIE_JSON());
            jm.Bv3FS.MY3jR.eszJ2B0a(this.aXYSYCVY.getViewModel(), p360lm.GU39Hcg.xINpNt2d.oZ7qYn(), null, null, null, 14, null);
            CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = this.eszJ2B0a;
            final I1KGSb0S.MY3jR mY3jR = this.eLbhX59K;
            cJRProcessingOrderSummaryChildLayoutV8.postDelayed(new Runnable() { // from class: net.one97.paytm.recharge.ordersummary.widget.U080F
                @Override // java.lang.Runnable
                public final void run() {
                    CJRProcessingOrderSummaryLayoutV8.AAnYcst.aXYSYCVY(mY3jR);
                }
            }, this.aXYSYCVY.getDELAY_IN_MILLI_FINAL_STATE_TRANSITION());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ CJROrderSummary aXYSYCVY;

        public MY3jR(CJROrderSummary cJROrderSummary) {
            this.aXYSYCVY = cJROrderSummary;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            View viewFindViewById = CJRProcessingOrderSummaryLayoutV8.this.getRootLayout().findViewById(net.one97.paytm.recharge.VVpVRy.child_container);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById;
            CJRProcessingOrderSummaryLayoutV8 cJRProcessingOrderSummaryLayoutV8 = CJRProcessingOrderSummaryLayoutV8.this;
            CJROrderSummary cJROrderSummary = this.aXYSYCVY;
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CJROrderSummaryViewModel viewModel = cJRProcessingOrderSummaryLayoutV8.getViewModel();
            Context context2 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strGGesuy64 = viewModel.gGesuy64(context2);
            CJROrderSummaryViewModel viewModel2 = cJRProcessingOrderSummaryLayoutV8.getViewModel();
            Context context3 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            String strJQ1un5PA = viewModel2.jQ1un5PA(context3);
            CJROrderSummaryViewModel viewModel3 = cJRProcessingOrderSummaryLayoutV8.getViewModel();
            Context context4 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            String strYRR2N = viewModel3.yRR2N(context4);
            CJROrderSummaryViewModel viewModel4 = cJRProcessingOrderSummaryLayoutV8.getViewModel();
            Context context5 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            cJRProcessingOrderSummaryLayoutV8.setRechargeProcessingView(new CJRProcessingOrderSummaryChildLayoutV8(context, strGGesuy64, strJQ1un5PA, strYRR2N, viewModel4.iqeJCB(context5), cJRProcessingOrderSummaryLayoutV8.qLLw0g(cJROrderSummary), net.one97.paytm.recharge.SFMiYa.processing_order_summary_child_v8));
            linearLayout.addView(cJRProcessingOrderSummaryLayoutV8.getRechargeProcessingView());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ CJRProcessingOrderSummaryLayoutV8 aXYSYCVY;
        public final /* synthetic */ CJROrderSummary eLbhX59K;
        public final /* synthetic */ CJRProcessingOrderSummaryChildLayoutV8 eszJ2B0a;
        public final /* synthetic */ I1KGSb0S.MY3jR zDWsfFRp;

        public RFQ3AA8(CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8, CJRProcessingOrderSummaryLayoutV8 cJRProcessingOrderSummaryLayoutV8, CJROrderSummary cJROrderSummary, I1KGSb0S.MY3jR mY3jR) {
            this.eszJ2B0a = cJRProcessingOrderSummaryChildLayoutV8;
            this.aXYSYCVY = cJRProcessingOrderSummaryLayoutV8;
            this.eLbhX59K = cJROrderSummary;
            this.zDWsfFRp = mY3jR;
        }

        public static final void aXYSYCVY(I1KGSb0S.MY3jR mY3jR) {
            mY3jR.eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.q1ORKN(this.aXYSYCVY.getSUCCESS_LOTTIE_JSON());
            this.aXYSYCVY.rtsRj(this.eLbhX59K, p360lm.GU39Hcg.xINpNt2d.uTIfLNK0());
            CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = this.eszJ2B0a;
            final I1KGSb0S.MY3jR mY3jR = this.zDWsfFRp;
            cJRProcessingOrderSummaryChildLayoutV8.postDelayed(new Runnable() { // from class: net.one97.paytm.recharge.ordersummary.widget.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    CJRProcessingOrderSummaryLayoutV8.RFQ3AA8.aXYSYCVY(mY3jR);
                }
            }, this.aXYSYCVY.getDELAY_IN_MILLI_FINAL_STATE_TRANSITION());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRProcessingOrderSummaryLayoutV8(Context mContext, ViewGroup rootLayout, CJRRechargeCart cJRRechargeCart, p298jm.Lx1jI lx1jI, View.OnClickListener onClickListener, p298jm.Gyx10a gyx10a, CJROrderSummaryViewModel viewModel) {
        super(mContext, rootLayout, cJRRechargeCart, lx1jI, onClickListener, gyx10a, viewModel, null, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.PENDING_LOTTIE_JSON = "pending_animation.json";
        this.FAILED_LOTTIE_JSON = "cancel_animation.json";
        this.SUCCESS_LOTTIE_JSON = "success_animation.json";
        this.DELAY_IN_MILLI_FINAL_STATE_TRANSITION = 700L;
    }

    public static final void eImdmIyv(I1KGSb0S.MY3jR mY3jR) {
        mY3jR.eszJ2B0a();
    }

    public static final void mK94T(I1KGSb0S.MY3jR mY3jR) {
        mY3jR.eszJ2B0a();
    }

    public final long getDELAY_IN_MILLI_FINAL_STATE_TRANSITION() {
        return this.DELAY_IN_MILLI_FINAL_STATE_TRANSITION;
    }

    public final String getFAILED_LOTTIE_JSON() {
        return this.FAILED_LOTTIE_JSON;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public int getLayoutResId() {
        return net.one97.paytm.recharge.SFMiYa.recharge_order_summary_processing_v8;
    }

    public final String getPENDING_LOTTIE_JSON() {
        return this.PENDING_LOTTIE_JSON;
    }

    public final CJRProcessingOrderSummaryChildLayoutV8 getPaymentProcessingView() {
        return this.paymentProcessingView;
    }

    public final CJRProcessingOrderSummaryChildLayoutV8 getRechargeProcessingView() {
        return this.rechargeProcessingView;
    }

    public final String getSUCCESS_LOTTIE_JSON() {
        return this.SUCCESS_LOTTIE_JSON;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public void mTWLV(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = this.paymentProcessingView;
        if (cJRProcessingOrderSummaryChildLayoutV8 != null) {
            CJROrderSummaryViewModel viewModel = getViewModel();
            Context context = cJRProcessingOrderSummaryChildLayoutV8.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cJRProcessingOrderSummaryChildLayoutV8.setTitleReceived(viewModel.o2Yc6s8(context));
            CJROrderSummaryViewModel viewModel2 = getViewModel();
            Context context2 = cJRProcessingOrderSummaryChildLayoutV8.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            cJRProcessingOrderSummaryChildLayoutV8.setDescriptionReceived(viewModel2.htsFy(context2));
            cJRProcessingOrderSummaryChildLayoutV8.uTIfLNK0(new MY3jR(orderSummary));
            cJRProcessingOrderSummaryChildLayoutV8.q1ORKN(this.SUCCESS_LOTTIE_JSON);
            rtsRj(orderSummary, p360lm.GU39Hcg.xINpNt2d.uTIfLNK0());
        }
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public void q1ORKN(CJROrderSummary orderSummary, final I1KGSb0S.MY3jR listener) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = this.rechargeProcessingView;
        if (cJRProcessingOrderSummaryChildLayoutV8 != null) {
            cJRProcessingOrderSummaryChildLayoutV8.q1ORKN(this.FAILED_LOTTIE_JSON);
            jm.Bv3FS.MY3jR.eszJ2B0a(getViewModel(), p360lm.GU39Hcg.xINpNt2d.rjljd6i(), null, null, null, 14, null);
        } else {
            CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV9 = this.paymentProcessingView;
            if (cJRProcessingOrderSummaryChildLayoutV9 != null) {
                cJRProcessingOrderSummaryChildLayoutV9.q1ORKN(this.FAILED_LOTTIE_JSON);
                rtsRj(orderSummary, p360lm.GU39Hcg.xINpNt2d.uYRSwDm());
            }
        }
        jAM6dcNA(orderSummary, p360lm.GU39Hcg.xINpNt2d.osx7Pl0E());
        postDelayed(new Runnable() { // from class: net.one97.paytm.recharge.ordersummary.widget.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                CJRProcessingOrderSummaryLayoutV8.eImdmIyv(listener);
            }
        }, this.DELAY_IN_MILLI_FINAL_STATE_TRANSITION);
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public void rJCQt16(CJROrderSummary orderSummary, I1KGSb0S.MY3jR listener) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(listener, "listener");
        CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = this.rechargeProcessingView;
        if (cJRProcessingOrderSummaryChildLayoutV8 != null) {
            cJRProcessingOrderSummaryChildLayoutV8.uTIfLNK0(new AAnYcst(cJRProcessingOrderSummaryChildLayoutV8, this, listener));
            return;
        }
        CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV9 = this.paymentProcessingView;
        if (cJRProcessingOrderSummaryChildLayoutV9 != null) {
            cJRProcessingOrderSummaryChildLayoutV9.uTIfLNK0(new RFQ3AA8(cJRProcessingOrderSummaryChildLayoutV9, this, orderSummary, listener));
        }
    }

    public final void setFAILED_LOTTIE_JSON(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.FAILED_LOTTIE_JSON = str;
    }

    public final void setPENDING_LOTTIE_JSON(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.PENDING_LOTTIE_JSON = str;
    }

    public final void setPaymentProcessingView(CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8) {
        this.paymentProcessingView = cJRProcessingOrderSummaryChildLayoutV8;
    }

    public final void setRechargeProcessingView(CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8) {
        this.rechargeProcessingView = cJRProcessingOrderSummaryChildLayoutV8;
    }

    public final void setSUCCESS_LOTTIE_JSON(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.SUCCESS_LOTTIE_JSON = str;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public void uTIfLNK0() {
        View viewFindViewById = getRootLayout().findViewById(net.one97.paytm.recharge.VVpVRy.message);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        CJROrderSummaryViewModel viewModel = getViewModel();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ((TextView) viewFindViewById).setText(viewModel.egsKh(context));
        View viewFindViewById2 = getRootLayout().findViewById(net.one97.paytm.recharge.VVpVRy.operator);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        CJROrderSummaryViewModel viewModel2 = getViewModel();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ((TextView) viewFindViewById2).setText(viewModel2.jNLC3lHE(context2));
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public void uYRSwDm() {
        uTIfLNK0();
        View viewFindViewById = getRootLayout().findViewById(net.one97.paytm.recharge.VVpVRy.child_container);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJROrderSummaryViewModel viewModel = getViewModel();
        Context context2 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strTF6en9aP = viewModel.tF6en9aP(context2);
        CJROrderSummaryViewModel viewModel2 = getViewModel();
        Context context3 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        String strETQUrp = viewModel2.eTQUrp(context3);
        CJROrderSummaryViewModel viewModel3 = getViewModel();
        Context context4 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        String strO2Yc6s8 = viewModel3.o2Yc6s8(context4);
        CJROrderSummaryViewModel viewModel4 = getViewModel();
        Context context5 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        CJRProcessingOrderSummaryChildLayoutV8 cJRProcessingOrderSummaryChildLayoutV8 = new CJRProcessingOrderSummaryChildLayoutV8(context, strTF6en9aP, strETQUrp, strO2Yc6s8, viewModel4.htsFy(context5), "", net.one97.paytm.recharge.SFMiYa.processing_order_summary_child_v8);
        this.paymentProcessingView = cJRProcessingOrderSummaryChildLayoutV8;
        linearLayout.addView(cJRProcessingOrderSummaryChildLayoutV8);
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout
    public void yxejkub(CJROrderSummary orderSummary, final I1KGSb0S.MY3jR listener) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.rechargeProcessingView != null) {
            jm.Bv3FS.MY3jR.eszJ2B0a(getViewModel(), p360lm.GU39Hcg.xINpNt2d.dUI84(), null, null, null, 14, null);
        } else if (this.paymentProcessingView != null) {
            rtsRj(orderSummary, p360lm.GU39Hcg.xINpNt2d.q1ORKN());
        }
        postDelayed(new Runnable() { // from class: net.one97.paytm.recharge.ordersummary.widget.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                CJRProcessingOrderSummaryLayoutV8.mK94T(listener);
            }
        }, this.DELAY_IN_MILLI_FINAL_STATE_TRANSITION);
    }
}
