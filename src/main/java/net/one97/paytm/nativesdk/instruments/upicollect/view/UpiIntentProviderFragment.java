package net.one97.paytm.nativesdk.instruments.upicollect.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.databinding.UpiIntentBankListBinding;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upicollect.viewmodel.UpiCollectViewModelNew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiIntentProviderFragment extends p562sd.W7Cnq5 {
    public UpiIntentBankListBinding binding;
    private UPIAppListBottomsheetAdapter upiAppListAdapter;
    private UpiCollectViewModelNew upiCollectViewModel;

    private void clearUpiAppChargesAndOffer() {
        this.binding.llChangesAndOfferDetailUpiApp.setVisibility(8);
        this.binding.llChangesAndOfferDetailUpiApp.clear();
    }

    private HashMap<String, String> getAltUpiAppsName() {
        String str;
        if (DirectPaymentBL.getInstance() == null || DirectPaymentBL.getInstance().getGtmStringValues() == null || !DirectPaymentBL.getInstance().getGtmStringValues().containsKey(SDKConstants.ALT_UPI_INTENT_APP_NAMES) || (str = (String) DirectPaymentBL.getInstance().getGtmStringValues().get(SDKConstants.ALT_UPI_INTENT_APP_NAMES)) == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry entry : ((Map) new Gson().fromJson(str, Map.class)).entrySet()) {
            map.put((String) entry.getKey(), (String) entry.getValue());
        }
        return map;
    }

    public static UpiIntentProviderFragment getInstance() {
        return new UpiIntentProviderFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(UpiOptionsModel upiOptionsModel) {
        this.upiCollectViewModel.setSelectedUpiOptionsModel(upiOptionsModel);
    }

    private void showUpiAppChargesAndOffer() {
        ChargesAndOfferDetailView.ChargesAndOfferDataListener changesAndOfferDataListener = this.upiCollectViewModel.getChangesAndOfferDataListener();
        if (changesAndOfferDataListener == null) {
            this.binding.llChangesAndOfferDetailUpiApp.setVisibility(8);
            return;
        }
        UpiIntentBankListBinding upiIntentBankListBinding = this.binding;
        upiIntentBankListBinding.llChangesAndOfferDetailUpiApp.initialize(changesAndOfferDataListener, upiIntentBankListBinding.cfAndOfferDetailUpiApp);
        this.binding.llChangesAndOfferDetailUpiApp.refresh();
    }

    public UpiCollectViewModelNew getUpiCollectViewModel() {
        return this.upiCollectViewModel;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        View viewInflate = View.inflate(getContext(), R.layout.upi_intent_bank_list, null);
        bottomSheetDialog.setContentView(viewInflate);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) viewInflate.getParent());
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setDraggable(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        UpiIntentBankListBinding upiIntentBankListBinding = (UpiIntentBankListBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.upi_intent_bank_list, viewGroup, false);
        this.binding = upiIntentBankListBinding;
        upiIntentBankListBinding.setUpiCollectModel(this.upiCollectViewModel);
        this.binding.payButtonForPayUsingApp.proceedButton.registerProceedButtonLifecycle(this);
        showUpiAppChargesAndOffer();
        this.binding.cfAndOfferDetailUpiApp.setFragmentManager(getChildFragmentManager());
        UPIAppListBottomsheetAdapter uPIAppListBottomsheetAdapter = new UPIAppListBottomsheetAdapter(this.upiCollectViewModel.getUpiAppsInstalled(), getAltUpiAppsName(), new UPIAppListBottomsheetAdapter.OnClickUpiApp() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.W7Cnq5
            @Override // net.one97.paytm.nativesdk.instruments.upicollect.view.UPIAppListBottomsheetAdapter.OnClickUpiApp
            public final void onClick(UpiOptionsModel upiOptionsModel) {
                this.eszJ2B0a.lambda$onCreateView$0(upiOptionsModel);
            }
        });
        this.upiAppListAdapter = uPIAppListBottomsheetAdapter;
        uPIAppListBottomsheetAdapter.setSelectedPosition(0);
        this.upiAppListAdapter.selectFirstItem();
        this.binding.rvUpiApps.setLayoutManager(new GridLayoutManager(requireContext(), 4) { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiIntentProviderFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
            public boolean canScrollVertically() {
                return false;
            }
        });
        this.binding.rvUpiApps.setAdapter(this.upiAppListAdapter);
        this.binding.ivCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.UpiIntentProviderFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UpiIntentProviderFragment.this.dismiss();
            }
        });
        return this.binding.getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.upiCollectViewModel.isUpiIntentAppSelected = false;
        clearUpiAppChargesAndOffer();
        this.upiCollectViewModel.clearChargesAndOffer();
        if (this.upiCollectViewModel.isTransactionStated.get()) {
            this.upiCollectViewModel.isTransactionStated.set(false);
            return;
        }
        Intent intent = new Intent();
        intent.setAction(SDKConstants.UPI_BOTTOM_SHEET_CLOSE);
        if (getContext() != null) {
            aedbszp.MY3jR.aXYSYCVY(getContext().getApplicationContext()).zDWsfFRp(intent);
        }
    }

    public void setUpiCollectViewModel(UpiCollectViewModelNew upiCollectViewModelNew) {
        this.upiCollectViewModel = upiCollectViewModelNew;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        View viewInflate = View.inflate(getContext(), R.layout.upi_intent_bank_list, null);
        dialog.setContentView(viewInflate);
        ((View) viewInflate.getParent()).setBackgroundColor(getResources().getColor(R.color.transparent));
    }
}
