package net.one97.paytm.nativesdk.orflow.promo;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.eventflux.sdk.GU39Hcg;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.model.ExtendedInfo;
import net.one97.paytm.nativesdk.common.model.Limits;
import net.one97.paytm.nativesdk.common.model.SenderInfo;
import net.one97.paytm.nativesdk.common.model.TransactionMatrixValue;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.flux.PGUpiEventFluxSubscriberImpl;
import net.one97.paytm.nativesdk.instruments.upipush.model.ProfileData;
import net.one97.paytm.nativesdk.instruments.upipush.model.ResponseDetails;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiOnboardingResultListener;
import net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/PromoUpiOnboardingHelper;", "", "<init>", "()V", "proceedWithUPIOnboardingORFlow", "", "context", "Landroid/content/Context;", "type", "", "parseOrUpiProfile", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/UpiProfile;", "upiCombinationResponse", "Lnet/one97/paytm/nativesdk/common/model/UpiCombinationResponse;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoUpiOnboardingHelper {
    public static final int $stable = 0;
    public static final PromoUpiOnboardingHelper INSTANCE = new PromoUpiOnboardingHelper();

    private PromoUpiOnboardingHelper() {
    }

    public final UpiProfile parseOrUpiProfile(UpiCombinationResponse upiCombinationResponse) {
        TransactionMatrixValue transactionMatrixValue;
        ExtendedInfo extendedInfo;
        TransactionMatrixValue transactionMatrixValue2;
        TransactionMatrixValue transactionMatrixValue3;
        Limits limits;
        if (upiCombinationResponse == null) {
            return null;
        }
        List<VpaBankAccountDetail> sourcePaymentInstrumentList = upiCombinationResponse.getSourcePaymentInstrumentList();
        if (sourcePaymentInstrumentList != null) {
            CollectionsKt.sortedWith(sourcePaymentInstrumentList, new Comparator() { // from class: net.one97.paytm.nativesdk.orflow.promo.PromoUpiOnboardingHelper$parseOrUpiProfile$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return ComparisonsKt.compareValues(((VpaBankAccountDetail) t10).getPriority(), ((VpaBankAccountDetail) t11).getPriority());
                }
            });
        }
        Boolean bool = Boolean.FALSE;
        UpiProfile upiProfile = new UpiProfile(null, bool, bool, null, null, null, 32, null);
        ArrayList arrayList = new ArrayList();
        List<VpaBankAccountDetail> sourcePaymentInstrumentList2 = upiCombinationResponse.getSourcePaymentInstrumentList();
        if (sourcePaymentInstrumentList2 != null) {
            for (VpaBankAccountDetail vpaBankAccountDetail : sourcePaymentInstrumentList2) {
                SenderInfo senderInfo = upiCombinationResponse.getSenderInfo();
                vpaBankAccountDetail.setName(senderInfo != null ? senderInfo.getName() : null);
                SourceMeta sourceMeta = vpaBankAccountDetail.getSourceMeta();
                vpaBankAccountDetail.setUpiCreditLine(sourceMeta != null ? Boolean.valueOf(sourceMeta.isUpiCreditLine()) : null);
                HashMap<String, List<TransactionMatrixValue>> transactionMatrix = upiCombinationResponse.getTransactionMatrix();
                List<TransactionMatrixValue> list = transactionMatrix != null ? transactionMatrix.get(vpaBankAccountDetail.getSourcePaymentIdentifier()) : null;
                vpaBankAccountDetail.setPerTxnLimit((list == null || (transactionMatrixValue3 = list.get(0)) == null || (limits = transactionMatrixValue3.getLimits()) == null) ? null : limits.getUpiMaxLimit());
                vpaBankAccountDetail.setLimits((list == null || (transactionMatrixValue2 = list.get(0)) == null) ? null : transactionMatrixValue2.getLimits());
                vpaBankAccountDetail.setBin((list == null || (transactionMatrixValue = list.get(0)) == null || (extendedInfo = transactionMatrixValue.getExtendedInfo()) == null) ? null : extendedInfo.getBin());
                if (Intrinsics.areEqual(vpaBankAccountDetail.getAccountType(), SDKConstants.UPI_LITE_ACCOUNT_TYPE) && MerchantBL.getMerchantInstance().isUpiLiteEligible()) {
                    UpiUtils.parseLiteDetails(vpaBankAccountDetail, upiProfile);
                } else if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentType(), "UPI_NEW_BANK_ACCOUNT_ADDITION")) {
                    upiProfile.setOnboardNewUPIBankAcct(Boolean.TRUE);
                } else if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentType(), "UPI_ONBOARDING")) {
                    upiProfile.setUpiOnboarding(Boolean.TRUE);
                } else if (!Intrinsics.areEqual(vpaBankAccountDetail.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE)) {
                    if (!Intrinsics.areEqual(vpaBankAccountDetail.getAccountType(), "CREDIT")) {
                        SourceMeta sourceMeta2 = vpaBankAccountDetail.getSourceMeta();
                        if (sourceMeta2 == null || !sourceMeta2.isUpiCreditLine()) {
                            arrayList.add(vpaBankAccountDetail);
                        } else if (UpiUtils.isAllowed(SDKConstants.UPI_CREDITLINE)) {
                            arrayList.add(vpaBankAccountDetail);
                        }
                    } else if (UpiUtils.getCcOnUpiAllowed(DirectPaymentBL.getInstance().getPaymentFlowAvailable())) {
                        arrayList.add(vpaBankAccountDetail);
                    }
                }
            }
        }
        upiProfile.setRespDetails(new ResponseDetails(new ProfileData(arrayList), null));
        return upiProfile;
    }

    public final void proceedWithUPIOnboardingORFlow(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        if (companion.getInstance().getOrFlowUpiCallbackListener() != null) {
            new PGUpiEventFluxSubscriberImpl(new PGUpiEventListener() { // from class: net.one97.paytm.nativesdk.orflow.promo.PromoUpiOnboardingHelper$proceedWithUPIOnboardingORFlow$upiIntentEventListener$1
                /* JADX WARN: Code duplicated, block: B:23:0x003f  */
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.PGUpiEventListener
                public void onStatusReceived(GU39Hcg eventData) {
                    int i10;
                    if (eventData != null) {
                        new Gson().toJson(eventData);
                    }
                    try {
                        int i11 = UpiUtils.isUpiProfileCreated() ? 1139 : SDKConstants.REQUEST_CODE_UPI_ONBOARDING;
                        if (eventData == null || !(eventData instanceof UpiProfileEventFluxModel)) {
                            i10 = 0;
                        } else {
                            ProfileState profileState = ((UpiProfileEventFluxModel) eventData).getProfileState();
                            i10 = -1;
                            if ((!(profileState instanceof ProfileState.BankAccountAdded) || !((ProfileState.BankAccountAdded) profileState).getValue()) && (!(profileState instanceof ProfileState.UpiCreditCardAdded) || !((ProfileState.UpiCreditCardAdded) profileState).getValue())) {
                                i10 = 0;
                            }
                        }
                        UpiOnboardingResultListener orFlowUpiOnboardingResultListener = PromoHelper.INSTANCE.getInstance().getOrFlowUpiOnboardingResultListener();
                        if (orFlowUpiOnboardingResultListener != null) {
                            orFlowUpiOnboardingResultListener.onUpiOnboardingResult(i11, i10, null);
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }).subscribe();
            UpiPushCallbackListener orFlowUpiCallbackListener = companion.getInstance().getOrFlowUpiCallbackListener();
            if (orFlowUpiCallbackListener != null) {
                orFlowUpiCallbackListener.startUpiOnBoarding(context, type);
            }
        }
    }
}
