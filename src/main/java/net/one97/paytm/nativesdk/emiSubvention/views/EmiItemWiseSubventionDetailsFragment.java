package net.one97.paytm.nativesdk.emiSubvention.views;

import Jk.lHPv.dmEsJK;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.databinding.FragmentEmiItemWiseSubventionDetailsBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.adapters.EmiItemWiseListAdapter;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiItemWiseSubventionDetailsFragment;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator;
import net.one97.storefront.utils.SFConstants;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR*\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010!j\n\u0012\u0004\u0012\u00020\"\u0018\u0001`#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/views/EmiItemWiseSubventionDetailsFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/nativesdk/databinding/FragmentEmiItemWiseSubventionDetailsBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/FragmentEmiItemWiseSubventionDetailsBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/FragmentEmiItemWiseSubventionDetailsBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/FragmentEmiItemWiseSubventionDetailsBinding;)V", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "listener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "", "isPayButtonVisible", "Z", "isPayButtonDisabled", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Lkotlin/collections/ArrayList;", EmiItemWiseSubventionDetailsFragment.KEY_ITEM_WISE_LIST, "Ljava/util/ArrayList;", "fromEmi", "", EmiItemWiseSubventionDetailsFragment.KEY_TOTAL_PAYABLE, "Ljava/lang/String;", "effectivePrice", "totalLoanAmount", "interestRate", SDKConstants.KEY_TENURE, "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiItemWiseSubventionDetailsFragment extends W7Cnq5 {
    private static final String KEY_EFFECTIVE_PRICE = "effectivePrice";
    private static final String KEY_EMI_DETAILS_MODEL = "emiDetailsModel";
    private static final String KEY_ITEM_WISE_LIST = "itemWiseList";
    private static final String KEY_TOTAL_PAYABLE = "totalPayableAmount";
    public FragmentEmiItemWiseSubventionDetailsBinding binding;
    private String effectivePrice;
    private boolean fromEmi;
    private String interestRate;
    private boolean isPayButtonDisabled;
    private boolean isPayButtonVisible;
    private ArrayList<EmiItemWiseDetailsModel> itemWiseList;
    private IBankFlowCommunicator listener;
    private String tenure;
    private String totalLoanAmount;
    private String totalPayableAmount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007J.\u0010\u0004\u001a\u00020\u00052\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/emiSubvention/views/EmiItemWiseSubventionDetailsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/emiSubvention/views/EmiItemWiseSubventionDetailsFragment;", EmiItemWiseSubventionDetailsFragment.KEY_EMI_DETAILS_MODEL, "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "listener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "isPayButtonVisible", "", "isPayButtonDisabled", "itemWiseDetails", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Lkotlin/collections/ArrayList;", EmiItemWiseSubventionDetailsFragment.KEY_TOTAL_PAYABLE, "", "totalEffectivePrice", "KEY_EMI_DETAILS_MODEL", "KEY_ITEM_WISE_LIST", "KEY_TOTAL_PAYABLE", "KEY_EFFECTIVE_PRICE", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ EmiItemWiseSubventionDetailsFragment newInstance$default(Companion companion, EmiDetailsModel emiDetailsModel, IBankFlowCommunicator iBankFlowCommunicator, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            if ((i10 & 8) != 0) {
                z11 = false;
            }
            return companion.newInstance(emiDetailsModel, iBankFlowCommunicator, z10, z11);
        }

        public final EmiItemWiseSubventionDetailsFragment newInstance(EmiDetailsModel emiDetailsModel, IBankFlowCommunicator iBankFlowCommunicator) {
            return newInstance$default(this, emiDetailsModel, iBankFlowCommunicator, false, false, 12, null);
        }

        private Companion() {
        }

        public final EmiItemWiseSubventionDetailsFragment newInstance(EmiDetailsModel emiDetailsModel, IBankFlowCommunicator iBankFlowCommunicator, boolean z10) {
            return newInstance$default(this, emiDetailsModel, iBankFlowCommunicator, z10, false, 8, null);
        }

        public final EmiItemWiseSubventionDetailsFragment newInstance(EmiDetailsModel emiDetailsModel, IBankFlowCommunicator listener, boolean isPayButtonVisible, boolean isPayButtonDisabled) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(EmiItemWiseSubventionDetailsFragment.KEY_EMI_DETAILS_MODEL, emiDetailsModel);
            EmiItemWiseSubventionDetailsFragment emiItemWiseSubventionDetailsFragment = new EmiItemWiseSubventionDetailsFragment(null);
            emiItemWiseSubventionDetailsFragment.setArguments(bundle);
            emiItemWiseSubventionDetailsFragment.listener = listener;
            emiItemWiseSubventionDetailsFragment.isPayButtonVisible = isPayButtonVisible;
            emiItemWiseSubventionDetailsFragment.isPayButtonDisabled = isPayButtonDisabled;
            return emiItemWiseSubventionDetailsFragment;
        }

        public final EmiItemWiseSubventionDetailsFragment newInstance(ArrayList<EmiItemWiseDetailsModel> itemWiseDetails, String totalPayableAmount, String totalEffectivePrice) {
            Intrinsics.checkNotNullParameter(itemWiseDetails, "itemWiseDetails");
            Intrinsics.checkNotNullParameter(totalPayableAmount, "totalPayableAmount");
            Intrinsics.checkNotNullParameter(totalEffectivePrice, "totalEffectivePrice");
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(EmiItemWiseSubventionDetailsFragment.KEY_ITEM_WISE_LIST, itemWiseDetails);
            bundle.putString(EmiItemWiseSubventionDetailsFragment.KEY_TOTAL_PAYABLE, totalPayableAmount);
            bundle.putString("effectivePrice", totalEffectivePrice);
            EmiItemWiseSubventionDetailsFragment emiItemWiseSubventionDetailsFragment = new EmiItemWiseSubventionDetailsFragment(null);
            emiItemWiseSubventionDetailsFragment.setArguments(bundle);
            return emiItemWiseSubventionDetailsFragment;
        }
    }

    public /* synthetic */ EmiItemWiseSubventionDetailsFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(EmiItemWiseSubventionDetailsFragment emiItemWiseSubventionDetailsFragment, View view) {
        IBankFlowCommunicator iBankFlowCommunicator = emiItemWiseSubventionDetailsFragment.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.showProceedButton(emiItemWiseSubventionDetailsFragment.isPayButtonVisible, emiItemWiseSubventionDetailsFragment.isPayButtonDisabled);
        }
        emiItemWiseSubventionDetailsFragment.dismiss();
    }

    public final FragmentEmiItemWiseSubventionDetailsBinding getBinding() {
        FragmentEmiItemWiseSubventionDetailsBinding fragmentEmiItemWiseSubventionDetailsBinding = this.binding;
        if (fragmentEmiItemWiseSubventionDetailsBinding != null) {
            return fragmentEmiItemWiseSubventionDetailsBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        setBinding((FragmentEmiItemWiseSubventionDetailsBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_emi_item_wise_subvention_details, container, false));
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Context context;
        String string;
        Context context2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getContext() == null) {
            return;
        }
        setCancelable(false);
        getBinding().imgCancel.setOnClickListener(new View.OnClickListener() { // from class: Xf.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EmiItemWiseSubventionDetailsFragment.onViewCreated$lambda$1(this.njNibPNp, view2);
            }
        });
        if (ExtensionsKt.isNotNullNotEmpty(this.itemWiseList)) {
            IBankFlowCommunicator iBankFlowCommunicator = this.listener;
            if (iBankFlowCommunicator != null) {
                iBankFlowCommunicator.showProceedButton(false, false);
            }
            AppCompatTextView appCompatTextView = getBinding().tvHeading;
            String str = "";
            if (!this.fromEmi ? !((context = getContext()) == null || (string = context.getString(R.string.pg_item_wise_offer_details)) == null) : !((context2 = getContext()) == null || (string = context2.getString(R.string.pg_item_wise_offer_details_emi)) == null)) {
                str = string;
            }
            appCompatTextView.setText(str);
            ArrayList<EmiItemWiseDetailsModel> arrayList = this.itemWiseList;
            Intrinsics.checkNotNull(arrayList);
            EmiItemWiseListAdapter emiItemWiseListAdapter = new EmiItemWiseListAdapter(arrayList, this.fromEmi);
            getBinding().rvItemWiseList.setLayoutManager(new LinearLayoutManager(getContext()));
            getBinding().rvItemWiseList.setAdapter(emiItemWiseListAdapter);
            if (!this.fromEmi) {
                ConstraintLayout loanDetailsContainer = getBinding().loanDetailsContainer;
                Intrinsics.checkNotNullExpressionValue(loanDetailsContainer, "loanDetailsContainer");
                ExtensionsKt.gone(loanDetailsContainer);
                ConstraintLayout otherOfferDetailsContainer = getBinding().otherOfferDetailsContainer;
                Intrinsics.checkNotNullExpressionValue(otherOfferDetailsContainer, "otherOfferDetailsContainer");
                ExtensionsKt.visible(otherOfferDetailsContainer);
                if (ExtensionsKt.isNotNullNotBlank(this.totalPayableAmount)) {
                    AppCompatTextView tvTotalPayableAmountOfferLable = getBinding().tvTotalPayableAmountOfferLable;
                    Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmountOfferLable, "tvTotalPayableAmountOfferLable");
                    ExtensionsKt.visible(tvTotalPayableAmountOfferLable);
                    AppCompatTextView tvTotalPayableAmountOffer = getBinding().tvTotalPayableAmountOffer;
                    Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmountOffer, "tvTotalPayableAmountOffer");
                    ExtensionsKt.visible(tvTotalPayableAmountOffer);
                    AppCompatTextView appCompatTextView2 = getBinding().tvTotalPayableAmountOffer;
                    Context context3 = getContext();
                    appCompatTextView2.setText(context3 != null ? context3.getString(R.string.pg_emi_amount_val, this.totalPayableAmount) : null);
                } else {
                    AppCompatTextView tvTotalPayableAmountOfferLable2 = getBinding().tvTotalPayableAmountOfferLable;
                    Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmountOfferLable2, "tvTotalPayableAmountOfferLable");
                    ExtensionsKt.gone(tvTotalPayableAmountOfferLable2);
                    AppCompatTextView tvTotalPayableAmountOffer2 = getBinding().tvTotalPayableAmountOffer;
                    Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmountOffer2, "tvTotalPayableAmountOffer");
                    ExtensionsKt.gone(tvTotalPayableAmountOffer2);
                }
                if (ExtensionsKt.isNotNullNotBlank(this.effectivePrice)) {
                    AppCompatTextView tvTotalEffectivePriceOfferLabel = getBinding().tvTotalEffectivePriceOfferLabel;
                    Intrinsics.checkNotNullExpressionValue(tvTotalEffectivePriceOfferLabel, "tvTotalEffectivePriceOfferLabel");
                    ExtensionsKt.visible(tvTotalEffectivePriceOfferLabel);
                    AppCompatTextView tvTotalEffectivePriceOffer = getBinding().tvTotalEffectivePriceOffer;
                    Intrinsics.checkNotNullExpressionValue(tvTotalEffectivePriceOffer, "tvTotalEffectivePriceOffer");
                    ExtensionsKt.visible(tvTotalEffectivePriceOffer);
                    AppCompatTextView appCompatTextView3 = getBinding().tvTotalEffectivePriceOffer;
                    Context context4 = getContext();
                    appCompatTextView3.setText(context4 != null ? context4.getString(R.string.pg_emi_amount_val, this.effectivePrice) : null);
                    return;
                }
                return;
            }
            ConstraintLayout loanDetailsContainer2 = getBinding().loanDetailsContainer;
            Intrinsics.checkNotNullExpressionValue(loanDetailsContainer2, "loanDetailsContainer");
            ExtensionsKt.visible(loanDetailsContainer2);
            ConstraintLayout otherOfferDetailsContainer2 = getBinding().otherOfferDetailsContainer;
            Intrinsics.checkNotNullExpressionValue(otherOfferDetailsContainer2, "otherOfferDetailsContainer");
            ExtensionsKt.gone(otherOfferDetailsContainer2);
            if (ExtensionsKt.isNotNullNotBlank(this.totalLoanAmount)) {
                AppCompatTextView tvLoanAmount = getBinding().tvLoanAmount;
                Intrinsics.checkNotNullExpressionValue(tvLoanAmount, "tvLoanAmount");
                ExtensionsKt.visible(tvLoanAmount);
                AppCompatTextView tvLoanAmountLabel = getBinding().tvLoanAmountLabel;
                Intrinsics.checkNotNullExpressionValue(tvLoanAmountLabel, "tvLoanAmountLabel");
                ExtensionsKt.visible(tvLoanAmountLabel);
                AppCompatTextView appCompatTextView4 = getBinding().tvLoanAmount;
                Context context5 = getContext();
                appCompatTextView4.setText(context5 != null ? context5.getString(R.string.pg_emi_amount_val, this.totalLoanAmount) : null);
            } else {
                AppCompatTextView tvLoanAmount2 = getBinding().tvLoanAmount;
                Intrinsics.checkNotNullExpressionValue(tvLoanAmount2, "tvLoanAmount");
                ExtensionsKt.gone(tvLoanAmount2);
                AppCompatTextView tvLoanAmountLabel2 = getBinding().tvLoanAmountLabel;
                Intrinsics.checkNotNullExpressionValue(tvLoanAmountLabel2, "tvLoanAmountLabel");
                ExtensionsKt.gone(tvLoanAmountLabel2);
            }
            if (ExtensionsKt.isNotNullNotBlank(this.totalPayableAmount)) {
                AppCompatTextView tvTotalPayableAmount = getBinding().tvTotalPayableAmount;
                Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmount, "tvTotalPayableAmount");
                ExtensionsKt.visible(tvTotalPayableAmount);
                AppCompatTextView tvTotalPayableAmountLabel = getBinding().tvTotalPayableAmountLabel;
                Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmountLabel, "tvTotalPayableAmountLabel");
                ExtensionsKt.visible(tvTotalPayableAmountLabel);
                AppCompatTextView appCompatTextView5 = getBinding().tvTotalPayableAmount;
                Context context6 = getContext();
                appCompatTextView5.setText(context6 != null ? context6.getString(R.string.pg_emi_amount_val, this.totalPayableAmount) : null);
            } else {
                AppCompatTextView tvTotalPayableAmount2 = getBinding().tvTotalPayableAmount;
                Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmount2, "tvTotalPayableAmount");
                ExtensionsKt.gone(tvTotalPayableAmount2);
                AppCompatTextView tvTotalPayableAmountLabel2 = getBinding().tvTotalPayableAmountLabel;
                Intrinsics.checkNotNullExpressionValue(tvTotalPayableAmountLabel2, "tvTotalPayableAmountLabel");
                ExtensionsKt.gone(tvTotalPayableAmountLabel2);
            }
            if (ExtensionsKt.isNotNullNotBlank(this.interestRate) && ExtensionsKt.isNotNullNotBlank(this.tenure)) {
                AppCompatTextView tvInterestRateDetails = getBinding().tvInterestRateDetails;
                Intrinsics.checkNotNullExpressionValue(tvInterestRateDetails, "tvInterestRateDetails");
                ExtensionsKt.visible(tvInterestRateDetails);
                AppCompatTextView appCompatTextView6 = getBinding().tvInterestRateDetails;
                Context context7 = getContext();
                appCompatTextView6.setText(context7 != null ? context7.getString(R.string.pg_emi_details_new, this.interestRate, this.tenure) : null);
            } else {
                AppCompatTextView tvInterestRateDetails2 = getBinding().tvInterestRateDetails;
                Intrinsics.checkNotNullExpressionValue(tvInterestRateDetails2, "tvInterestRateDetails");
                ExtensionsKt.gone(tvInterestRateDetails2);
            }
            if (!ExtensionsKt.isNotNullNotBlank(this.effectivePrice)) {
                View line1 = getBinding().line1;
                Intrinsics.checkNotNullExpressionValue(line1, "line1");
                ExtensionsKt.gone(line1);
                AppCompatTextView tvFinalEffectivePriceEmiLable = getBinding().tvFinalEffectivePriceEmiLable;
                Intrinsics.checkNotNullExpressionValue(tvFinalEffectivePriceEmiLable, "tvFinalEffectivePriceEmiLable");
                ExtensionsKt.gone(tvFinalEffectivePriceEmiLable);
                AppCompatTextView tvFinalEffectivePriceEmi = getBinding().tvFinalEffectivePriceEmi;
                Intrinsics.checkNotNullExpressionValue(tvFinalEffectivePriceEmi, "tvFinalEffectivePriceEmi");
                ExtensionsKt.gone(tvFinalEffectivePriceEmi);
                return;
            }
            View line2 = getBinding().line1;
            Intrinsics.checkNotNullExpressionValue(line2, "line1");
            ExtensionsKt.visible(line2);
            AppCompatTextView tvFinalEffectivePriceEmiLable2 = getBinding().tvFinalEffectivePriceEmiLable;
            Intrinsics.checkNotNullExpressionValue(tvFinalEffectivePriceEmiLable2, "tvFinalEffectivePriceEmiLable");
            ExtensionsKt.visible(tvFinalEffectivePriceEmiLable2);
            AppCompatTextView tvFinalEffectivePriceEmi2 = getBinding().tvFinalEffectivePriceEmi;
            Intrinsics.checkNotNullExpressionValue(tvFinalEffectivePriceEmi2, "tvFinalEffectivePriceEmi");
            ExtensionsKt.visible(tvFinalEffectivePriceEmi2);
            AppCompatTextView appCompatTextView7 = getBinding().tvFinalEffectivePriceEmi;
            Context context8 = getContext();
            appCompatTextView7.setText(context8 != null ? context8.getString(R.string.pg_emi_amount_val, this.effectivePrice) : null);
        }
    }

    public final void setBinding(FragmentEmiItemWiseSubventionDetailsBinding fragmentEmiItemWiseSubventionDetailsBinding) {
        Intrinsics.checkNotNullParameter(fragmentEmiItemWiseSubventionDetailsBinding, "<set-?>");
        this.binding = fragmentEmiItemWiseSubventionDetailsBinding;
    }

    private EmiItemWiseSubventionDetailsFragment() {
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        ArrayList<EmiItemWiseDetailsModel> parcelableArrayList;
        Parcelable parcelable;
        Integer value;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = dmEsJK.JHSAohvR;
            String string = null;
            if (arguments.containsKey(str)) {
                this.fromEmi = true;
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) arguments.getParcelable(str, EmiDetailsModel.class);
                } else {
                    parcelable = arguments.getParcelable(str);
                }
                EmiDetailsModel emiDetailsModel = (EmiDetailsModel) parcelable;
                if (emiDetailsModel != null) {
                    this.itemWiseList = emiDetailsModel.getItemWiseDetails();
                    this.totalPayableAmount = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getTotalAmountWithInterest()));
                    this.effectivePrice = ExtensionsKt.priceWithDecimal(emiDetailsModel.getEffectiveAmount());
                    this.interestRate = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getInterestRate()));
                    Tenure tenure = ExtensionsKt.getTenure(emiDetailsModel);
                    if (tenure != null && (value = tenure.getValue()) != null) {
                        string = value.toString();
                    }
                    this.tenure = string;
                    this.totalLoanAmount = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getLoanAmount()));
                    return;
                }
                return;
            }
            if (arguments.containsKey(KEY_ITEM_WISE_LIST)) {
                this.fromEmi = false;
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelableArrayList = arguments.getParcelableArrayList(KEY_ITEM_WISE_LIST, EmiItemWiseDetailsModel.class);
                } else {
                    parcelableArrayList = arguments.getParcelableArrayList(KEY_ITEM_WISE_LIST);
                }
                this.itemWiseList = parcelableArrayList;
                this.totalPayableAmount = arguments.getString(KEY_TOTAL_PAYABLE, null);
                this.effectivePrice = arguments.getString("effectivePrice", null);
            }
        }
    }
}
