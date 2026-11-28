package net.one97.paytm.nativesdk.instruments.upipush.upiUtility;

import C6.AAnYcst;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.SharedPreferenceWrapper;
import net.one97.paytm.nativesdk.instruments.upipush.model.LastUsedUpi;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014R.\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/upiUtility/LastUpiTxnHelper;", "", "<init>", "()V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/LastUsedUpi;", "Lkotlin/collections/ArrayList;", "getLastTxnDetailsFromMTPref", "()Ljava/util/ArrayList;", "getLastUpiForCombinationRequest", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "vpaBankAccountDetail", "", "putLastUsedUpiInPRef", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)V", "getLastUsedUpi", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/LastUsedUpi;", "lastUsedUpi", "", "checkIfLastUsedUpi", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/LastUsedUpi;Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)Z", "LC6/AAnYcst;", "value", "prefWrapperMT", "LC6/AAnYcst;", "getPrefWrapperMT", "()LC6/AAnYcst;", "setPrefWrapperMT", "(LC6/AAnYcst;)V", "isMTPrefUsed", "Z", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LastUpiTxnHelper {
    private static boolean isMTPrefUsed;
    private static AAnYcst prefWrapperMT;
    public static final LastUpiTxnHelper INSTANCE = new LastUpiTxnHelper();
    public static final int $stable = 8;

    private LastUpiTxnHelper() {
    }

    private final ArrayList<LastUsedUpi> getLastTxnDetailsFromMTPref() {
        ArrayList<LastUsedUpi> arrayList = new ArrayList<>();
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<LastUsedUpi>>() { // from class: net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper$getLastTxnDetailsFromMTPref$txnTypeToken$1
            }.getType();
            AAnYcst aAnYcst = prefWrapperMT;
            ArrayList arrayList2 = (ArrayList) gson.fromJson(aAnYcst != null ? aAnYcst.bsO5Vo("pps_success_txn_bucket", null, false) : null, type);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            AAnYcst aAnYcst2 = prefWrapperMT;
            ArrayList arrayList3 = (ArrayList) gson.fromJson(aAnYcst2 != null ? aAnYcst2.bsO5Vo("pps_failed_txn_bucket", null, false) : null, type);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            return arrayList;
        } catch (Exception e10) {
            e10.getMessage();
            return arrayList;
        }
    }

    public final boolean checkIfLastUsedUpi(LastUsedUpi lastUsedUpi, VpaBankAccountDetail vpaBankAccountDetail) {
        if (!Intrinsics.areEqual(vpaBankAccountDetail != null ? vpaBankAccountDetail.getPaymentInstrumentStatus() : null, SDKConstants.UPI_DISABLED) && (vpaBankAccountDetail == null || !vpaBankAccountDetail.getMccNotAllowed())) {
            if (isMTPrefUsed) {
                return Intrinsics.areEqual(lastUsedUpi != null ? lastUsedUpi.getSenderAccRefId() : null, vpaBankAccountDetail != null ? vpaBankAccountDetail.getAccRefId() : null);
            }
            if (Intrinsics.areEqual(lastUsedUpi != null ? lastUsedUpi.getSenderAccountType() : null, vpaBankAccountDetail != null ? vpaBankAccountDetail.getAccountType() : null)) {
                if (Intrinsics.areEqual(lastUsedUpi != null ? lastUsedUpi.getMaskedAccountNumber() : null, vpaBankAccountDetail != null ? vpaBankAccountDetail.getMaskedAccountNumber() : null)) {
                    if (Intrinsics.areEqual(lastUsedUpi != null ? lastUsedUpi.getIfsc() : null, vpaBankAccountDetail != null ? vpaBankAccountDetail.getIfsc() : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final ArrayList<LastUsedUpi> getLastUpiForCombinationRequest() {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.KEY_LAST_USED_UPI, null, false);
        if (strBsO5Vo == null) {
            return getLastTxnDetailsFromMTPref();
        }
        try {
            Object objFromJson = new Gson().fromJson(strBsO5Vo, new TypeToken<ArrayList<LastUsedUpi>>() { // from class: net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper$getLastUpiForCombinationRequest$txnTypeToken$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (ArrayList) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            return getLastTxnDetailsFromMTPref();
        }
    }

    public final LastUsedUpi getLastUsedUpi() {
        try {
            if (SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.KEY_LAST_USED_UPI, null, false) == null) {
                ArrayList<LastUsedUpi> lastTxnDetailsFromMTPref = getLastTxnDetailsFromMTPref();
                isMTPrefUsed = true;
                LastUsedUpi lastUsedUpi = (LastUsedUpi) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(lastTxnDetailsFromMTPref, new Comparator() { // from class: net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper$getLastUsedUpi$$inlined$compareByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t10, T t11) {
                        Long lValueOf;
                        Long longOrNull;
                        Long longOrNull2;
                        LastUsedUpi lastUsedUpi2 = (LastUsedUpi) t11;
                        long jLongValue = 0;
                        long jValueOf = 0L;
                        if (Intrinsics.areEqual(lastUsedUpi2.getTxnStatus(), "SUCCESS")) {
                            String txnTime = lastUsedUpi2.getTxnTime();
                            lValueOf = Long.valueOf((txnTime == null || (longOrNull2 = StringsKt.toLongOrNull(txnTime)) == null) ? 0L : longOrNull2.longValue());
                        } else {
                            lValueOf = 0L;
                        }
                        LastUsedUpi lastUsedUpi3 = (LastUsedUpi) t10;
                        if (Intrinsics.areEqual(lastUsedUpi3.getTxnStatus(), "SUCCESS")) {
                            String txnTime2 = lastUsedUpi3.getTxnTime();
                            if (txnTime2 != null && (longOrNull = StringsKt.toLongOrNull(txnTime2)) != null) {
                                jLongValue = longOrNull.longValue();
                            }
                            jValueOf = Long.valueOf(jLongValue);
                        }
                        return ComparisonsKt.compareValues(lValueOf, jValueOf);
                    }
                }));
                return lastUsedUpi == null ? new LastUsedUpi(null, null, null, null, null, null, null, null, null, null, 1023, null) : lastUsedUpi;
            }
            isMTPrefUsed = false;
            ArrayList arrayList = (ArrayList) new Gson().fromJson(SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.KEY_LAST_USED_UPI, null, false), new TypeToken<ArrayList<LastUsedUpi>>() { // from class: net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper$getLastUsedUpi$txnTypeToken$1
            }.getType());
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            return (LastUsedUpi) arrayList.get(0);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final AAnYcst getPrefWrapperMT() {
        return prefWrapperMT;
    }

    public final void putLastUsedUpiInPRef(VpaBankAccountDetail vpaBankAccountDetail) {
        Intrinsics.checkNotNullParameter(vpaBankAccountDetail, "vpaBankAccountDetail");
        try {
            LastUsedUpi lastUsedUpi = new LastUsedUpi(vpaBankAccountDetail.getMaskedAccountNumber(), vpaBankAccountDetail.getIfsc(), vpaBankAccountDetail.getPaymentType(), vpaBankAccountDetail.getAccRefId(), vpaBankAccountDetail.getAccountType(), String.valueOf(System.currentTimeMillis()), null, MerchantBL.getMerchantInstance().getAmount(), "SUCCESS", SDKConstants.P2M, 64, null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(lastUsedUpi);
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.KEY_LAST_USED_UPI, new Gson().toJson(arrayList), false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void setPrefWrapperMT(AAnYcst aAnYcst) {
        prefWrapperMT = aAnYcst;
    }
}
