package com.paytmbank.upgradeKyc.activity;

import S8.Bv3FS;
import S8.HicDZW;
import S8.Kuh1mAB7;
import S8.SFMiYa;
import S8.U080F;
import S8.VI3TfJlk;
import S8.VVpVRy;
import S8.W7Cnq5;
import S8.ZTkvew3;
import X7.KycOrderSummaryModel;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.RNKsLmd;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.upgradeKyc.B;
import com.paytmbank.upgradeKyc.activity.KycAppointmentOrderSummary;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.utils.DeeplinkManager;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0011R\u001b\u0010\u001a\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/paytmbank/upgradeKyc/activity/KycAppointmentOrderSummary;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/widget/LinearLayout;", "statusLL", "Landroid/widget/TextView;", "statusTv", "Landroid/widget/ImageView;", "statusIv", "fdmP9GD", "(Landroid/widget/LinearLayout;Landroid/widget/TextView;Landroid/widget/ImageView;)V", "xINpNt2d", "nimiGA", "vo5p9AUA", "Lcom/paytmbank/upgradeKyc/B;", "njNibPNp", "Lkotlin/Lazy;", "z4RQA", "()Lcom/paytmbank/upgradeKyc/B;", "viewModel", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycAppointmentOrderSummary extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: T8.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KycAppointmentOrderSummary.kbvYIwF(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            try {
                iArr[W7Cnq5.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W7Cnq5.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final void gmzPK(KycAppointmentOrderSummary kycAppointmentOrderSummary, View view) {
        UpgradeKycHelper.INSTANCE.getUpgradeKycListener().checkDeepLinking(kycAppointmentOrderSummary, DeeplinkManager.deeplinkSchemaName() + "csttree?featuretype=cst_issue&verticalid=1000007&l1=1600221");
    }

    public static final B kbvYIwF(KycAppointmentOrderSummary kycAppointmentOrderSummary) {
        return (B) ZTkvew3.eszJ2B0a(kycAppointmentOrderSummary, B.class);
    }

    public static final void ldrPnFf5(KycAppointmentOrderSummary kycAppointmentOrderSummary, Kuh1mAB7 kuh1mAB7) {
        W7Cnq5 w7Cnq5ELbhX59K = kuh1mAB7 != null ? kuh1mAB7.eLbhX59K() : null;
        int i10 = w7Cnq5ELbhX59K == null ? -1 : MY3jR.eszJ2B0a[w7Cnq5ELbhX59K.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                Lx1jI.iu8f9oI(kycAppointmentOrderSummary, kycAppointmentOrderSummary.getString(VI3TfJlk.error), kycAppointmentOrderSummary.getString(VI3TfJlk.some_went_wrong));
                return;
            }
            if (kuh1mAB7.aXYSYCVY() != null) {
                com.paytmbank.upgradeKyc.MY3jR.C1280MY3jR c1280MY3jR = com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a;
                NetworkCustomError networkCustomErrorAXYSYCVY = kuh1mAB7.aXYSYCVY();
                Intrinsics.checkNotNull(networkCustomErrorAXYSYCVY);
                if (c1280MY3jR.qLLw0g(kycAppointmentOrderSummary, networkCustomErrorAXYSYCVY)) {
                    return;
                }
                Lx1jI.iu8f9oI(kycAppointmentOrderSummary, kycAppointmentOrderSummary.getString(VI3TfJlk.error), kycAppointmentOrderSummary.getString(VI3TfJlk.some_went_wrong));
                return;
            }
            return;
        }
        ((ConstraintLayout) kycAppointmentOrderSummary.findViewById(SFMiYa.top_layout)).setVisibility(0);
        ((ProgressBar) kycAppointmentOrderSummary.findViewById(SFMiYa.progress_bar)).setVisibility(8);
        TextView textView = (TextView) kycAppointmentOrderSummary.findViewById(SFMiYa.txnid_tv);
        KycOrderSummaryModel kycOrderSummaryModel = (KycOrderSummaryModel) kuh1mAB7.eszJ2B0a();
        textView.setText(kycOrderSummaryModel != null ? kycOrderSummaryModel.getId() : null);
        TextView textView2 = (TextView) kycAppointmentOrderSummary.findViewById(SFMiYa.created_at_tv);
        KycOrderSummaryModel kycOrderSummaryModel2 = (KycOrderSummaryModel) kuh1mAB7.eszJ2B0a();
        textView2.setText(kycOrderSummaryModel2 != null ? kycOrderSummaryModel2.getCreated_at() : null);
        KycOrderSummaryModel kycOrderSummaryModel3 = (KycOrderSummaryModel) kuh1mAB7.eszJ2B0a();
        String string = kycOrderSummaryModel3 != null ? Integer.valueOf(kycOrderSummaryModel3.getGrandtotal()).toString() : null;
        ((TextView) kycAppointmentOrderSummary.findViewById(SFMiYa.grand_total_tv)).setText("₹" + string);
        LinearLayout linearLayout = (LinearLayout) kycAppointmentOrderSummary.findViewById(SFMiYa.status_ll);
        TextView textView3 = (TextView) kycAppointmentOrderSummary.findViewById(SFMiYa.status_tv);
        ImageView imageView = (ImageView) kycAppointmentOrderSummary.findViewById(SFMiYa.status_iv);
        KycOrderSummaryModel kycOrderSummaryModel4 = (KycOrderSummaryModel) kuh1mAB7.eszJ2B0a();
        Integer numValueOf = kycOrderSummaryModel4 != null ? Integer.valueOf(kycOrderSummaryModel4.getOrder_status()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 5)) {
            Intrinsics.checkNotNull(linearLayout);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(imageView);
            kycAppointmentOrderSummary.vo5p9AUA(linearLayout, textView3, imageView);
            return;
        }
        if ((numValueOf != null && numValueOf.intValue() == 4) || (numValueOf != null && numValueOf.intValue() == 8)) {
            Intrinsics.checkNotNull(linearLayout);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(imageView);
            kycAppointmentOrderSummary.nimiGA(linearLayout, textView3, imageView);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            Intrinsics.checkNotNull(linearLayout);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(imageView);
            kycAppointmentOrderSummary.xINpNt2d(linearLayout, textView3, imageView);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            Intrinsics.checkNotNull(linearLayout);
            Intrinsics.checkNotNull(textView3);
            Intrinsics.checkNotNull(imageView);
            kycAppointmentOrderSummary.fdmP9GD(linearLayout, textView3, imageView);
            return;
        }
        Intrinsics.checkNotNull(linearLayout);
        Intrinsics.checkNotNull(textView3);
        Intrinsics.checkNotNull(imageView);
        kycAppointmentOrderSummary.vo5p9AUA(linearLayout, textView3, imageView);
    }

    public static final void njNibPNp(KycAppointmentOrderSummary kycAppointmentOrderSummary, View view) {
        kycAppointmentOrderSummary.finish();
    }

    public final void fdmP9GD(LinearLayout statusLL, TextView statusTv, ImageView statusIv) {
        statusLL.setBackgroundColor(RFQ3AA8.eLbhX59K(this, Bv3FS.color_26d07c));
        statusIv.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VVpVRy.ic_success_status));
        statusTv.setText(getString(VI3TfJlk.summary_success_text));
    }

    public final void nimiGA(LinearLayout statusLL, TextView statusTv, ImageView statusIv) {
        statusLL.setBackgroundColor(RFQ3AA8.eLbhX59K(this, Bv3FS.color_fd5154));
        statusIv.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VVpVRy.ic_failed_status));
        statusTv.setText(getString(VI3TfJlk.summary_failed_text));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UpgradeKycHelper.INSTANCE.getUpgradeKycListener().logHawkEyeEventForRootedDeviceCheck(getApplicationContext(), "KycAppointmentOrderSummary", "KYC_OPENED_CLASS", "", "KycAppointmentOrderSummary Opened");
        setContentView(U080F.kyc_order_summary);
        HicDZW.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, Bv3FS.app_theme_color), true);
        ((ImageView) findViewById(SFMiYa.back_arrow)).setOnClickListener(new View.OnClickListener() { // from class: T8.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KycAppointmentOrderSummary.njNibPNp(this.njNibPNp, view);
            }
        });
        findViewById(SFMiYa.transparent_view_need_help).setOnClickListener(new View.OnClickListener() { // from class: T8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KycAppointmentOrderSummary.gmzPK(this.njNibPNp, view);
            }
        });
        z4RQA().pRC4y().observe(this, new RNKsLmd() { // from class: T8.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                KycAppointmentOrderSummary.ldrPnFf5(this.njNibPNp, (Kuh1mAB7) obj);
            }
        });
        if (!getIntent().hasExtra("orderid")) {
            finish();
            return;
        }
        B bZ4RQA = z4RQA();
        String stringExtra = getIntent().getStringExtra("orderid");
        Intrinsics.checkNotNull(stringExtra);
        bZ4RQA.mdZSo(stringExtra);
    }

    public final void vo5p9AUA(LinearLayout statusLL, TextView statusTv, ImageView statusIv) {
        statusLL.setBackgroundColor(RFQ3AA8.eLbhX59K(this, Bv3FS.color_ffa400));
        statusIv.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VVpVRy.ic_pending_status));
        statusTv.setText(getString(VI3TfJlk.summary_pending_text));
    }

    public final void xINpNt2d(LinearLayout statusLL, TextView statusTv, ImageView statusIv) {
        statusLL.setBackgroundColor(RFQ3AA8.eLbhX59K(this, Bv3FS.color_26d07c));
        statusIv.setImageDrawable(RFQ3AA8.osx7Pl0E(this, VVpVRy.ic_success_status));
        statusTv.setText(getString(VI3TfJlk.summary_refund_text));
    }

    public final B z4RQA() {
        return (B) this.viewModel.getValue();
    }
}
