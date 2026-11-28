package net.one97.paytm.nativesdk.common.view.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.BankOffersBottomSheet;
import net.one97.paytm.nativesdk.databinding.FragmentBankOffersWithApplyCtaBinding;
import net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/fragment/PGOverlayDealsBankOfferListFragment;", "Lsd/HicDZW;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "setupUI", "dismiss", "onBackPressed", "Lnet/one97/paytm/nativesdk/databinding/FragmentBankOffersWithApplyCtaBinding;", "fragmentBankOffersWithApplyCtaBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentBankOffersWithApplyCtaBinding;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGOverlayDealsBankOfferListFragment extends HicDZW {
    public static final String TAG = "PGOverlayDealsBankOfferListFragment";
    private static PGOverlayDealsBankOfferListFragment instance;
    private FragmentBankOffersWithApplyCtaBinding fragmentBankOffersWithApplyCtaBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/fragment/PGOverlayDealsBankOfferListFragment$Companion;", "", "<init>", "()V", "instance", "Lnet/one97/paytm/nativesdk/common/view/fragment/PGOverlayDealsBankOfferListFragment;", "getInstance", RkpDetection.RKP_TAG, "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PGOverlayDealsBankOfferListFragment getInstance() {
            if (PGOverlayDealsBankOfferListFragment.instance == null) {
                PGOverlayDealsBankOfferListFragment.instance = new PGOverlayDealsBankOfferListFragment();
            }
            PGOverlayDealsBankOfferListFragment pGOverlayDealsBankOfferListFragment = PGOverlayDealsBankOfferListFragment.instance;
            Intrinsics.checkNotNull(pGOverlayDealsBankOfferListFragment, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.view.fragment.PGOverlayDealsBankOfferListFragment");
            return pGOverlayDealsBankOfferListFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final PGOverlayDealsBankOfferListFragment getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupUI$lambda$0(PGOverlayDealsBankOfferListFragment pGOverlayDealsBankOfferListFragment) {
        pGOverlayDealsBankOfferListFragment.dismiss();
        return Unit.INSTANCE;
    }

    public final void dismiss() {
        FragmentManager supportFragmentManager;
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.fJF5ikJ();
        }
        PGOverlay.PGOverlayCallback pGOverlayCallback = DirectPaymentBL.getInstance().getPGOverlayCallback();
        if (pGOverlayCallback != null) {
            pGOverlayCallback.onDismissPGOverlayDealsOfferListSheet();
        }
    }

    public final void onBackPressed() {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        this.fragmentBankOffersWithApplyCtaBinding = (FragmentBankOffersWithApplyCtaBinding) W7Cnq5.oZ7qYn(inflater, R.layout.fragment_bank_offers_with_apply_cta, container, false);
        setupUI();
        FragmentBankOffersWithApplyCtaBinding fragmentBankOffersWithApplyCtaBinding = this.fragmentBankOffersWithApplyCtaBinding;
        if (fragmentBankOffersWithApplyCtaBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentBankOffersWithApplyCtaBinding");
            fragmentBankOffersWithApplyCtaBinding = null;
        }
        View root = fragmentBankOffersWithApplyCtaBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void setupUI() {
        FragmentBankOffersWithApplyCtaBinding fragmentBankOffersWithApplyCtaBinding = this.fragmentBankOffersWithApplyCtaBinding;
        FragmentBankOffersWithApplyCtaBinding fragmentBankOffersWithApplyCtaBinding2 = null;
        if (fragmentBankOffersWithApplyCtaBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentBankOffersWithApplyCtaBinding");
            fragmentBankOffersWithApplyCtaBinding = null;
        }
        fragmentBankOffersWithApplyCtaBinding.rvBankOffers.setLayoutManager(new LinearLayoutManager(getContext()));
        FragmentBankOffersWithApplyCtaBinding fragmentBankOffersWithApplyCtaBinding3 = this.fragmentBankOffersWithApplyCtaBinding;
        if (fragmentBankOffersWithApplyCtaBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentBankOffersWithApplyCtaBinding");
            fragmentBankOffersWithApplyCtaBinding3 = null;
        }
        fragmentBankOffersWithApplyCtaBinding3.rvBankOffers.setAdapter(new BankOffersBottomSheet.BankOfferPgOverlayDealsAdapter(false, new Function0() { // from class: net.one97.paytm.nativesdk.common.view.fragment.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PGOverlayDealsBankOfferListFragment.setupUI$lambda$0(this.njNibPNp);
            }
        }));
        FragmentBankOffersWithApplyCtaBinding fragmentBankOffersWithApplyCtaBinding4 = this.fragmentBankOffersWithApplyCtaBinding;
        if (fragmentBankOffersWithApplyCtaBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentBankOffersWithApplyCtaBinding");
        } else {
            fragmentBankOffersWithApplyCtaBinding2 = fragmentBankOffersWithApplyCtaBinding4;
        }
        fragmentBankOffersWithApplyCtaBinding2.tvBankOffer.setText(requireContext().getText(R.string.pg_save_more_wth_bank_offers));
    }
}
