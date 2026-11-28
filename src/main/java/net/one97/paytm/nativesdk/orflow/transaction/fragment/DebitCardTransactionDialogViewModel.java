package net.one97.paytm.nativesdk.orflow.transaction.fragment;

import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/DebitCardTransactionDialogViewModel;", "Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionBaseViewModel;", "applicationContext", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getVpaAccountDetails", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebitCardTransactionDialogViewModel extends BankOfferTransactionBaseViewModel {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebitCardTransactionDialogViewModel(Application applicationContext) {
        super(applicationContext);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.fragment.BankOfferTransactionBaseViewModel
    public VpaBankAccountDetail getVpaAccountDetails() {
        BaseDataModel data;
        PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
        BaseDataModel baseDataModel = null;
        if (selectedPaymentInstrument != null && (data = selectedPaymentInstrument.getData()) != null && (data instanceof VpaBankAccountDetail)) {
            baseDataModel = data;
        }
        return (VpaBankAccountDetail) baseDataModel;
    }
}
