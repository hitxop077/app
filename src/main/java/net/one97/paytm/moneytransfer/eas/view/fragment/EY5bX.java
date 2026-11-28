package net.one97.paytm.moneytransfer.eas.view.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0003R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001a¨\u00065"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/view/fragment/EY5bX;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/text/Spanned;", "lF33E", "()Landroid/text/Spanned;", "", "oXxpXY", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "oBgel", "tGEOvI2", "", "njNibPNp", "Ljava/lang/String;", "getSource", "()Ljava/lang/String;", "setSource", "(Ljava/lang/String;)V", "source", "Lcom/airbnb/lottie/LottieAnimationView;", "vo5p9AUA", "Lcom/airbnb/lottie/LottieAnimationView;", "loader", "gmzPK", "Landroid/view/View;", "animationContainer", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "tvInvite", "", "xINpNt2d", "Z", "isCollectRequest", "fdmP9GD", "isFromUpiDeeplink", "vskcqLTQ", SDKConstants.PAYEE_VPA, "pz7TsV", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EY5bX extends Fragment {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isFromUpiDeeplink;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View animationContainer;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LottieAnimationView loader;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isCollectRequest;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView tvInvite;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String source = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String payeeVpa = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EY5bX.this.tGEOvI2();
            EY5bX.this.oXxpXY();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.view.fragment.EY5bX$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ EY5bX eLbhX59K(Companion companion, boolean z10, boolean z11, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = false;
            }
            if ((i10 & 4) != 0) {
                str = "";
            }
            return companion.aXYSYCVY(z10, z11, str);
        }

        public final EY5bX aXYSYCVY(boolean z10, boolean z11, String payeeVpa) {
            Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
            EY5bX eY5bX = new EY5bX();
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_from_collect_req", z10);
            bundle.putBoolean("is_from_upi_deeplink", z11);
            bundle.putString(SDKConstants.NATIVESDK_PAYEE_VPA, payeeVpa);
            eY5bX.setArguments(bundle);
            return eY5bX;
        }

        public final EY5bX eszJ2B0a() {
            return eLbhX59K(this, false, false, null, 7, null);
        }

        public Companion() {
        }
    }

    public static final void dxmdhl6(View view) {
        View viewFindViewById = view.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.upi_invite_iv_image);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ((LottieAnimationView) viewFindViewById).playAnimation();
    }

    private final Spanned lF33E() {
        return Html.fromHtml(UpiGTMLoader.pv6OM().nMgzJAb(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oXxpXY() {
        String strB1ifR025 = UhFXwfhx.pOWyalWZ.q1ORKN().b1ifR025();
        if (getContext() != null) {
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            rfq3aa8ELbhX59K.checkDeepLinking(contextRequireContext, strB1ifR025);
        }
    }

    public static final void wPmIc(EY5bX eY5bX, View view) {
        eY5bX.oBgel();
    }

    public static final void zECWbFJ(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.dismiss();
    }

    public final void oBgel() {
        View viewInflate = getLayoutInflater().inflate(net.one97.paytm.upi.SFMiYa.offer_details_bottomsheet_lyt, (ViewGroup) null);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setContentView(viewInflate);
        bottomSheetDialog.show();
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tnc_text) : null;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (textView != null) {
            textView.setText(lF33E());
        }
        ((TextView) viewInflate.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.title)).setText(getString(net.one97.paytm.moneytransfer.XR9Xco.mt_know_more));
        View viewFindViewById = viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.close);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.ZKBAd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EY5bX.zECWbFJ(bottomSheetDialog, view);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View viewInflate = inflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.fragment_money_transfer_invite, container, false);
        String string = getString(net.one97.paytm.moneytransfer.XR9Xco.upi_referral_desc);
        View viewFindViewById = viewInflate.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.tv_desc);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setText(string);
        ((TextView) viewInflate.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.invite_know_more)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.ItX6BnZf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EY5bX.wPmIc(this.njNibPNp, view);
            }
        });
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_invite;
        this.tvInvite = (TextView) viewInflate.findViewById(i10);
        this.loader = (LottieAnimationView) viewInflate.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.money_transfer_loader);
        this.animationContainer = viewInflate.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.money_transfer_loader_container);
        View viewFindViewById2 = viewInflate.findViewById(i10);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setOnClickListener(new AAnYcst());
        int i11 = net.one97.paytm.moneytransfer.O5Z56VT6.upi_invite_iv_image;
        View viewFindViewById3 = viewInflate.findViewById(i11);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ((LottieAnimationView) viewFindViewById3).setAnimation(net.one97.paytm.upi.VI3TfJlk.upi_invite_and_earn);
        View viewFindViewById4 = viewInflate.findViewById(i11);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ((LottieAnimationView) viewFindViewById4).setRepeatCount(-1);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas.view.fragment.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                EY5bX.dxmdhl6(viewInflate);
            }
        }, 50L);
        Bundle arguments = getArguments();
        this.source = arguments != null ? arguments.getString("source") : null;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        View view = getView();
        View viewFindViewById = view != null ? view.findViewById(net.one97.paytm.moneytransfer.O5Z56VT6.tv_invite) : null;
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setEnabled(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Je.MY3jR.zDWsfFRp(getContext(), "/mt_p2p_invite_upi");
        Bundle arguments = getArguments();
        this.isCollectRequest = arguments != null ? arguments.getBoolean("is_from_collect_req", false) : false;
        Bundle arguments2 = getArguments();
        this.isFromUpiDeeplink = arguments2 != null ? arguments2.getBoolean("is_from_upi_deeplink", false) : false;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString(SDKConstants.NATIVESDK_PAYEE_VPA)) == null) {
            string = "";
        }
        this.payeeVpa = string;
    }

    public final void tGEOvI2() {
        Je.MY3jR.eszJ2B0a(getContext(), "paytm_money_transfer", "summary_detail_bottom_links_clicked", Ac.RFQ3AA8.MONEY_TRANSFER_SUMMARY_SCREEN_NAME, "invite", "");
        if (this.isCollectRequest) {
            Qq2TyU2J.zDWsfFRp(requireContext(), "upi_collect_pay_v1", "invite_cta_clicked", "", "", "", this.payeeVpa, "", "/mt_post-transaction", "TPAP_UPI");
        } else if (this.isFromUpiDeeplink) {
            Qq2TyU2J.zDWsfFRp(requireContext(), "upi_intent_pay_v1", "invite_cta_clicked", "", "", "", this.payeeVpa, "", "/mt_post-transaction", "TPAP_UPI");
        }
    }
}
