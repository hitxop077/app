package net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.SFMiYa;
import net.one97.paytm.upi.transaction.common.models.payment.BalanceData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LNd998w {
    public static final PaymentInstrumentItem aXYSYCVY(Map map) {
        Collection collectionValues;
        Object obj = null;
        if (map == null || (collectionValues = map.values()) == null) {
            return null;
        }
        for (Object obj2 : collectionValues) {
            if (ivfTYNl((PaymentInstrumentItem) obj2)) {
                obj = obj2;
                break;
            }
        }
        return (PaymentInstrumentItem) obj;
    }

    public static /* synthetic */ String dUI84(PaymentInstrumentItem paymentInstrumentItem, double d10, boolean z10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            InstrumentMetaDetails metaDetails = paymentInstrumentItem.getMetaDetails();
            d11 = metaDetails != null ? metaDetails.getPostpaidUsableLimit() : null;
        }
        Double d13 = d11;
        if ((i10 & 8) != 0) {
            BalanceData balanceData = paymentInstrumentItem.getBalanceData();
            d12 = balanceData != null ? balanceData.getTotalBalance() : null;
        }
        return osx7Pl0E(paymentInstrumentItem, d10, z10, d13, d12);
    }

    public static final boolean eLbhX59K(InstrumentMetaDetails instrumentMetaDetails) {
        Intrinsics.checkNotNullParameter(instrumentMetaDetails, "<this>");
        return instrumentMetaDetails.getPostpaidEligibilityUiPhase() == SFMiYa.AUTO;
    }

    public static final void eszJ2B0a(PaymentInstrumentItem paymentInstrumentItem, Double d10, Double d11, HashMap transactionMatrix) {
        Intrinsics.checkNotNullParameter(paymentInstrumentItem, "<this>");
        Intrinsics.checkNotNullParameter(transactionMatrix, "transactionMatrix");
        if (d11 != null) {
            double dDoubleValue = d11.doubleValue();
            BalanceData balanceData = paymentInstrumentItem.getBalanceData();
            if (balanceData == null) {
                BalanceData balanceData2 = new BalanceData(null, null, null, null, null, null, null, 127, null);
                paymentInstrumentItem.setBalanceData(balanceData2);
                balanceData = balanceData2;
            }
            balanceData.setTotalBalance(Double.valueOf(dDoubleValue));
            balanceData.setTotalBalanceInString(String.valueOf(dDoubleValue));
        }
        String paymentItemIdentifier = paymentInstrumentItem.getPaymentItemIdentifier();
        if (paymentItemIdentifier == null || d10 == null) {
            return;
        }
        double dDoubleValue2 = d10.doubleValue();
        Object objArrayListOf = transactionMatrix.get(paymentItemIdentifier);
        if (objArrayListOf == null) {
            objArrayListOf = CollectionsKt.arrayListOf(new p604to.LNd998w(null, null, null, null, null, 31, null));
            transactionMatrix.put(paymentItemIdentifier, objArrayListOf);
        }
        ArrayList arrayList = (ArrayList) objArrayListOf;
        if (arrayList.isEmpty()) {
            arrayList.add(new p604to.LNd998w(null, null, null, null, null, 31, null));
        }
        Object obj = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        p604to.LNd998w lNd998w = (p604to.LNd998w) obj;
        if (lNd998w.getLimits() == null) {
            lNd998w.setLimits(new p604to.RFQ3AA8(null, null, null, null, null, null, null, 127, null));
        }
        p604to.RFQ3AA8 limits = lNd998w.getLimits();
        Double upiMaxLimit = limits != null ? limits.getUpiMaxLimit() : null;
        p604to.RFQ3AA8 limits2 = lNd998w.getLimits();
        if (limits2 != null) {
            limits2.setUpiMaxLimit(Double.valueOf(Math.min(upiMaxLimit != null ? upiMaxLimit.doubleValue() : dDoubleValue2, dDoubleValue2)));
        }
    }

    public static final boolean ivfTYNl(PaymentInstrumentItem paymentInstrumentItem) {
        Intrinsics.checkNotNullParameter(paymentInstrumentItem, "<this>");
        InstrumentMetaDetails metaDetails = paymentInstrumentItem.getMetaDetails();
        if (metaDetails != null) {
            return Intrinsics.areEqual(metaDetails.getIsPostpaidUser(), Boolean.TRUE);
        }
        return false;
    }

    public static final String osx7Pl0E(PaymentInstrumentItem paymentInstrumentItem, double d10, boolean z10, Double d11, Double d12) {
        InstrumentMetaDetails metaDetails;
        String postpaidAccountStatus;
        Intrinsics.checkNotNullParameter(paymentInstrumentItem, "<this>");
        if (!z10 || (metaDetails = paymentInstrumentItem.getMetaDetails()) == null || (postpaidAccountStatus = metaDetails.getPostpaidAccountStatus()) == null || !StringsKt.equals(postpaidAccountStatus, "ACTIVE", true) || !zDWsfFRp(paymentInstrumentItem)) {
            return null;
        }
        if (d11 == null) {
            d11 = d12;
        }
        return (d11 != null ? d11.doubleValue() : 0.0d) < d10 ? SDKConstants.FALSE : "true";
    }

    public static final boolean zDWsfFRp(PaymentInstrumentItem paymentInstrumentItem) {
        Intrinsics.checkNotNullParameter(paymentInstrumentItem, "<this>");
        return (!ivfTYNl(paymentInstrumentItem) || Intrinsics.areEqual(paymentInstrumentItem.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) || Intrinsics.areEqual(paymentInstrumentItem.getApiProvidedPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) ? false : true;
    }
}
