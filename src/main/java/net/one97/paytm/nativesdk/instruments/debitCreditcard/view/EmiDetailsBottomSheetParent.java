package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.view.fragment.CustomBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.databinding.LayoutEmiDetailsBottomsheetParentBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiCardListData;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiItemWiseSubventionDetailsFragment;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.SetOnEmiClickListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiDetailsBottomSheetParent extends CustomBottomSheetDialogFragment implements BottomSheetViewConnection, EmiBottomSheetToEmiViewCommunicator {
    private ApplyPromoResponse.PaymentOffer andOffers;
    private String emiType;
    private String fromView;
    private boolean isFromOrFlow;
    private SetOnEmiClickListener listener;
    private ArrayList<PaymentIntent> paymentIntent;
    private LayoutEmiDetailsBottomsheetParentBinding viewBinding;
    private int selectedPosition = -1;
    private boolean isSubventionFlow = false;
    private BankData bankData = null;
    private String cardId = "";
    private String previousPlanId = null;
    private String planListHeaderText = null;
    private String buttonText = null;
    private EmiCardListData emiCardListData = null;
    private SavedCardPlanSelectionLister planSelectionLister = null;

    private void addBottomSheetBehaviour() {
        View view = (View) this.viewBinding.getRoot().getParent();
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.transparent));
        CoordinatorLayout.Behavior behavior = layoutParams.getBehavior();
        if (behavior == null || !(behavior instanceof BottomSheetBehavior)) {
            return;
        }
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
        bottomSheetBehavior.setHideable(false);
        bottomSheetBehavior.setPeekHeight(DeviceInfoUtils.getScreenHeight(getActivity()));
        bottomSheetBehavior.setState(3);
    }

    public static EmiDetailsBottomSheetParent getInstance(BankData bankData, String str, ArrayList<PaymentIntent> arrayList, ApplyPromoResponse.PaymentOffer paymentOffer, int i10, boolean z10, SetOnEmiClickListener setOnEmiClickListener, String str2, String str3, String str4) {
        EmiDetailsBottomSheetParent emiDetailsBottomSheetParent = new EmiDetailsBottomSheetParent();
        emiDetailsBottomSheetParent.isSubventionFlow = true;
        emiDetailsBottomSheetParent.bankData = bankData;
        emiDetailsBottomSheetParent.andOffers = paymentOffer;
        emiDetailsBottomSheetParent.emiType = str;
        emiDetailsBottomSheetParent.isFromOrFlow = z10;
        emiDetailsBottomSheetParent.paymentIntent = arrayList;
        emiDetailsBottomSheetParent.listener = setOnEmiClickListener;
        emiDetailsBottomSheetParent.fromView = str2;
        emiDetailsBottomSheetParent.cardId = str3;
        emiDetailsBottomSheetParent.selectedPosition = i10;
        emiDetailsBottomSheetParent.previousPlanId = str4;
        return emiDetailsBottomSheetParent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        dismissBottomSheet();
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.BottomSheetViewConnection
    public void dismissBottomSheet() {
        dismiss();
    }

    @Override // net.one97.paytm.nativesdk.instruments.debitCreditcard.view.BottomSheetViewConnection
    public void dismissBottomSheetAllowingStateLoss() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        addBottomSheetBehaviour();
    }

    public void onBackPressed() {
        this.listener.onClick(null, null, -1);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LayoutEmiDetailsBottomsheetParentBinding layoutEmiDetailsBottomsheetParentBindingInflate = LayoutEmiDetailsBottomsheetParentBinding.inflate(LayoutInflater.from(getContext()), viewGroup, false);
        this.viewBinding = layoutEmiDetailsBottomsheetParentBindingInflate;
        layoutEmiDetailsBottomsheetParentBindingInflate.emiDetailsView.setBottomSheetListener(this);
        return this.viewBinding.getRoot();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator
    public void onItemBreakupInfoClicked(EmiDetailsModel emiDetailsModel) {
        if (emiDetailsModel == null || getContext() == null) {
            return;
        }
        EmiItemWiseSubventionDetailsFragment.INSTANCE.newInstance(emiDetailsModel, null).show(((AppCompatActivity) getContext()).getSupportFragmentManager(), EmiItemWiseSubventionDetailsFragment.class.getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.viewBinding.emiDetailsView.setHeaderText(this.planListHeaderText);
        this.viewBinding.emiDetailsView.setButtonText(this.buttonText);
        this.viewBinding.emiDetailsView.setEmiPlansList(this.emiCardListData, true, null, null, this);
        this.viewBinding.emiDetailsView.setSavedCardPlanSelectionListener(new SavedCardPlanSelectionLister() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheetParent.1
            @Override // net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister
            public void onPlanSelected(Object obj, EmiDetailsModel emiDetailsModel) {
                EmiDetailsBottomSheetParent.this.planSelectionLister.onPlanSelected(obj, emiDetailsModel);
                EmiDetailsBottomSheetParent.this.dismissBottomSheet();
            }
        });
        this.viewBinding.imgCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.lambda$onViewCreated$0(view2);
            }
        });
    }

    public static EmiDetailsBottomSheetParent getInstance(String str, String str2, EmiCardListData emiCardListData, SavedCardPlanSelectionLister savedCardPlanSelectionLister) {
        EmiDetailsBottomSheetParent emiDetailsBottomSheetParent = new EmiDetailsBottomSheetParent();
        emiDetailsBottomSheetParent.planListHeaderText = str;
        emiDetailsBottomSheetParent.buttonText = str2;
        emiDetailsBottomSheetParent.emiCardListData = emiCardListData;
        emiDetailsBottomSheetParent.planSelectionLister = savedCardPlanSelectionLister;
        return emiDetailsBottomSheetParent;
    }
}
