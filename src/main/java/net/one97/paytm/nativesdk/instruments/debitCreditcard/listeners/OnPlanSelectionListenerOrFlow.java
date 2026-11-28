package net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners;

import androidx.fragment.app.VVpVRy;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/listeners/OnPlanSelectionListenerOrFlow;", "", BaseViewModel.PaymentType.CARD, "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiPlanDetails", "Landroidx/fragment/app/VVpVRy;", "dialog", "", "onPlanSelected", "(Ljava/lang/Object;Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Landroidx/fragment/app/VVpVRy;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OnPlanSelectionListenerOrFlow {
    void onPlanSelected(Object card, EmiDetailsModel emiPlanDetails, VVpVRy dialog);
}
