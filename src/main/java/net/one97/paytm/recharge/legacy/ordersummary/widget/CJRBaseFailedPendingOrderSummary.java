package net.one97.paytm.recharge.legacy.ordersummary.widget;

import Ml.JQAVH;
import android.R;
import android.app.ProgressDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.transition.Fade;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import fc6oya3h.RFQ3AA8;
import k09j3zn.VI3TfJlk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import p298jm.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BG\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u001c\u0010\u001bJ+\u0010#\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J;\u0010)\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u001f2\u0006\u0010(\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u001bJ\u000f\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010\u001bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u0010<\u001a\u0002078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseFailedPendingOrderSummary;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "LMl/JQAVH;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "rootLayout", "", "layoutResId", "iconId", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "clickListener", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;IILjm/Gyx10a;Landroid/view/View$OnClickListener;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "", "getLateInflatingViewIds", "()[Ljava/lang/Integer;", "aVvcBYIN", "()V", "qLLw0g", "", Item.KEY_TAG, "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "statusCode", "model", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "uTIfLNK0", "q1ORKN", "njNibPNp", "Ljm/Gyx10a;", "vo5p9AUA", "Landroid/view/View$OnClickListener;", "getClickListener", "()Landroid/view/View$OnClickListener;", "gmzPK", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "title", "Landroid/app/ProgressDialog;", "xINpNt2d", "Landroid/app/ProgressDialog;", "progressDialog", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CJRBaseFailedPendingOrderSummary extends ConstraintLayout implements View.OnClickListener, JQAVH {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Gyx10a rechargeOrderSummaryInteractionListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final View.OnClickListener clickListener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ProgressDialog progressDialog;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final TextView title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRBaseFailedPendingOrderSummary(Context context, ViewGroup rootLayout, int i10, int i11, Gyx10a gyx10a, View.OnClickListener onClickListener, CJROrderSummaryViewModel viewModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.rechargeOrderSummaryInteractionListener = gyx10a;
        this.clickListener = onClickListener;
        this.viewModel = viewModel;
        LayoutInflater.from(context).inflate(i10, (ViewGroup) this, true);
        setBackgroundColor(RFQ3AA8.eLbhX59K(context, R.color.white));
        ((ImageView) findViewById(VVpVRy.icon)).setImageResource(i11);
        this.title = (TextView) findViewById(VVpVRy.title);
        ((TextView) findViewById(VVpVRy.operator_number)).setText(viewModel.zgyCN88q(context));
        TextView textView = (TextView) findViewById(VVpVRy.amount);
        StringBuilder sbHOK23P5 = viewModel.hOK23P5(context);
        if (sbHOK23P5 != null && sbHOK23P5.length() != 0) {
            textView.setText(sbHOK23P5);
        }
        textView.setVisibility((sbHOK23P5 == null || sbHOK23P5.length() == 0) ? 8 : 0);
        ((TextView) findViewById(VVpVRy.order_id)).setText(viewModel.oZ7qYn(context));
        ((TextView) findViewById(VVpVRy.date_time)).setText(viewModel.hFmLjv(context));
        ((TextView) findViewById(VVpVRy.need_help)).setOnClickListener(this);
        androidx.transition.RFQ3AA8.dUI84(new VI3TfJlk(rootLayout, this), new Fade());
        uTIfLNK0();
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = context instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) context : null;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
    }

    public static final void uYRSwDm(CJRBaseFailedPendingOrderSummary cJRBaseFailedPendingOrderSummary) {
        cJRBaseFailedPendingOrderSummary.q1ORKN();
        Gyx10a gyx10a = cJRBaseFailedPendingOrderSummary.rechargeOrderSummaryInteractionListener;
        if (gyx10a != null) {
            gyx10a.aB0u11(true);
        }
    }

    public final void aVvcBYIN() {
        if (this.progressDialog == null) {
            this.progressDialog = ProgressDialog.show(getContext(), "", getContext().getString(net.one97.paytm.recharge.Gyx10a.please_wait));
        }
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.show();
        }
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public Integer[] getLateInflatingViewIds() {
        return new Integer[]{Integer.valueOf(VVpVRy.order_id), Integer.valueOf(VVpVRy.need_help)};
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        View.OnClickListener onClickListener = this.clickListener;
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int statusCode, IJRPaytmDataModel model, NetworkCustomError error, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(error, "error");
        qLLw0g();
    }

    public final void q1ORKN() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.2f, 0.0f, 1.2f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(400L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setAnimationListener(new MY3jR(400L));
        int i10 = VVpVRy.icon;
        ((ImageView) findViewById(i10)).setVisibility(0);
        ((ImageView) findViewById(i10)).startAnimation(scaleAnimation);
    }

    public final void qLLw0g() {
        try {
            ProgressDialog progressDialog = this.progressDialog;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        } catch (IllegalStateException e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        qLLw0g();
    }

    public final void uTIfLNK0() {
        postDelayed(new Runnable() { // from class: Vl.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                CJRBaseFailedPendingOrderSummary.uYRSwDm(this.njNibPNp);
            }
        }, 200L);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Animation.AnimationListener {
        public final /* synthetic */ long vo5p9AUA;

        public MY3jR(long j10) {
            this.vo5p9AUA = j10;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Integer[] lateInflatingViewIds = CJRBaseFailedPendingOrderSummary.this.getLateInflatingViewIds();
            CJRBaseFailedPendingOrderSummary cJRBaseFailedPendingOrderSummary = CJRBaseFailedPendingOrderSummary.this;
            long j10 = this.vo5p9AUA;
            for (Integer num : lateInflatingViewIds) {
                int iIntValue = num.intValue();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(cJRBaseFailedPendingOrderSummary.getContext(), R.anim.fade_in);
                animationLoadAnimation.setFillAfter(true);
                animationLoadAnimation.setDuration(j10 / ((long) 2));
                cJRBaseFailedPendingOrderSummary.findViewById(iIntValue).setVisibility(0);
                cJRBaseFailedPendingOrderSummary.findViewById(iIntValue).startAnimation(animationLoadAnimation);
            }
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.2f, 1.0f, 1.2f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(this.vo5p9AUA / ((long) 2));
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setAnimationListener(new AnimationAnimationListenerC1957MY3jR());
            ((ImageView) CJRBaseFailedPendingOrderSummary.this.findViewById(VVpVRy.icon)).startAnimation(scaleAnimation);
        }

        /* JADX INFO: renamed from: net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AnimationAnimationListenerC1957MY3jR implements Animation.AnimationListener {
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
