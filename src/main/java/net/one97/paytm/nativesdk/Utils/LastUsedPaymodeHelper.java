package net.one97.paytm.nativesdk.Utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000e\u001a\u00020\bJ\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J6\u0010\u0012\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J$\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J$\u0010\u0016\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J$\u0010\u0017\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J8\u0010\u0018\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u001c\u0010\u0019\u001a\u00020\b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/LastUsedPaymodeHelper;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "LAST_USED_PREF_KEY", "putLastUsedPaymodeInPref", "", ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, "vpaBankAccountDetail", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "paymentInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", "clearAllPaymentModes", "getExistingPaymodeMap", "Ljava/util/HashMap;", "Lnet/one97/paytm/nativesdk/Utils/LastUsedPaymode;", "putUpiPaymode", "lastUsedPaymodeMap", "mid", "putWalletPaymode", "putPostpaidPaymode", "putUpiCirclePaymode", "putOtherPaymode", "saveToSharedPreferences", "getLastUsedPaymodeForMerchant", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LastUsedPaymodeHelper {
    public static final int $stable = 0;
    public static final LastUsedPaymodeHelper INSTANCE = new LastUsedPaymodeHelper();
    private static final String LAST_USED_PREF_KEY = "pg_last_used_paymode";
    private static final String TAG = "PGPaymentOptionOrderingManager";

    private LastUsedPaymodeHelper() {
    }

    private final HashMap<String, LastUsedPaymode> getExistingPaymodeMap() {
        try {
            String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(LAST_USED_PREF_KEY, null, false);
            if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
                HashMap<String, LastUsedPaymode> map = (HashMap) new Gson().fromJson(strBsO5Vo, new TypeToken<HashMap<String, LastUsedPaymode>>() { // from class: net.one97.paytm.nativesdk.Utils.LastUsedPaymodeHelper$getExistingPaymodeMap$txnTypeToken$1
                }.getType());
                return map == null ? new HashMap<>() : map;
            }
            return new HashMap<>();
        } catch (Exception e10) {
            LogUtility.e(TAG, "Error parsing existing payment mode data: " + e10.getMessage());
            return new HashMap<>();
        }
    }

    private final void putOtherPaymode(String paymentType, PaymentInstrument paymentInstrument, HashMap<String, LastUsedPaymode> lastUsedPaymodeMap, String mid) {
        lastUsedPaymodeMap.put(mid, new LastUsedPaymode(paymentType, paymentInstrument != null ? paymentInstrument.getLastFourDigit() : null, paymentInstrument != null ? paymentInstrument.getPayType() : null, null, null, null, null, 120, null));
    }

    private final void putPostpaidPaymode(HashMap<String, LastUsedPaymode> lastUsedPaymodeMap, String mid) {
        LastUsedPaymode lastUsedPaymode = lastUsedPaymodeMap.get(mid);
        if (lastUsedPaymode == null) {
            lastUsedPaymode = new LastUsedPaymode(null, null, null, null, null, null, null, 127, null);
        }
        lastUsedPaymode.setPaytmPostpaid(Boolean.TRUE);
        lastUsedPaymodeMap.put(mid, lastUsedPaymode);
    }

    private final void putUpiCirclePaymode(HashMap<String, LastUsedPaymode> lastUsedPaymodeMap, String mid) {
        lastUsedPaymodeMap.put(mid, new LastUsedPaymode(null, null, null, null, null, null, Boolean.TRUE, 63, null));
    }

    private final void putUpiPaymode(String paymentType, VpaBankAccountDetail vpaBankAccountDetail, HashMap<String, LastUsedPaymode> lastUsedPaymodeMap, String mid) {
        SourceMeta sourceMeta = vpaBankAccountDetail.getSourceMeta();
        if (sourceMeta != null && sourceMeta.isPostpaidUser()) {
            putPostpaidPaymode(lastUsedPaymodeMap, mid);
            LogUtility.d(TAG, "Postpaid UPI transaction saved as postpaid");
        } else {
            if (Intrinsics.areEqual(vpaBankAccountDetail.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE)) {
                putUpiCirclePaymode(lastUsedPaymodeMap, mid);
                return;
            }
            LastUpiTxnHelper.INSTANCE.putLastUsedUpiInPRef(vpaBankAccountDetail);
            lastUsedPaymodeMap.put(mid, new LastUsedPaymode(paymentType, vpaBankAccountDetail.getMaskedAccountNumber(), vpaBankAccountDetail.getAccountType(), vpaBankAccountDetail.getIfsc(), null, null, null, 112, null));
            LogUtility.d(TAG, "Regular UPI transaction saved as UPI");
        }
    }

    private final void putWalletPaymode(HashMap<String, LastUsedPaymode> lastUsedPaymodeMap, String mid) {
        LastUsedPaymode lastUsedPaymode = lastUsedPaymodeMap.get(mid);
        if (lastUsedPaymode == null) {
            lastUsedPaymode = new LastUsedPaymode(null, null, null, null, null, null, null, 127, null);
        }
        lastUsedPaymode.setPaytmWallet(Boolean.TRUE);
        lastUsedPaymodeMap.put(mid, lastUsedPaymode);
    }

    private final void saveToSharedPreferences(HashMap<String, LastUsedPaymode> lastUsedPaymodeMap) {
        try {
            SharedPreferenceWrapper.getInstance().wtGiK9b(LAST_USED_PREF_KEY, new Gson().toJson(lastUsedPaymodeMap), false);
            LogUtility.d(TAG, "saved map : " + lastUsedPaymodeMap);
        } catch (Exception e10) {
            LogUtility.e(TAG, "Error saving to shared preferences: " + e10.getMessage());
        }
    }

    public final void clearAllPaymentModes() {
        try {
            SharedPreferenceWrapper.getInstance().wtGiK9b(LAST_USED_PREF_KEY, null, false);
            LogUtility.d(TAG, "Successfully cleared all payment mode data");
        } catch (Exception e10) {
            LogUtility.e(TAG, "Error clearing payment mode data: " + e10.getMessage());
        }
    }

    public final LastUsedPaymode getLastUsedPaymodeForMerchant(String mid) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        try {
            HashMap<String, LastUsedPaymode> existingPaymodeMap = getExistingPaymodeMap();
            LogUtility.d(TAG, "last used map " + existingPaymodeMap);
            return existingPaymodeMap.get(mid);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return null;
        }
    }

    public final void putLastUsedPaymodeInPref(String paymentType, VpaBankAccountDetail vpaBankAccountDetail, PaymentInstrument paymentInstrument) {
        if (paymentInstrument == null || !paymentInstrument.isPutInLastUsed()) {
            return;
        }
        try {
            String mid = MerchantBL.getMerchantInstance().getMid();
            HashMap<String, LastUsedPaymode> existingPaymodeMap = getExistingPaymodeMap();
            LogUtility.d(TAG, "existing map : " + existingPaymodeMap);
            if (vpaBankAccountDetail != null) {
                Intrinsics.checkNotNull(mid);
                putUpiPaymode(paymentType, vpaBankAccountDetail, existingPaymodeMap, mid);
            } else {
                Intrinsics.checkNotNull(mid);
                putOtherPaymode(paymentType, paymentInstrument, existingPaymodeMap, mid);
            }
            saveToSharedPreferences(existingPaymodeMap);
            LogUtility.d(TAG, "Successfully saved last used payment mode for type: " + paymentType);
        } catch (Exception e10) {
            LogUtility.e(TAG, "Error in putLastUsedPaymodeInPref: " + e10.getMessage());
        }
    }
}
