package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.steptwo;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.upi.transaction.common.models.payment.BalanceData;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p199gf.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final U080F eszJ2B0a(PaymentBaseClass paymentBaseClass) {
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        String str;
        InstrumentData instrumentData2;
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        aAnYcst.aXYSYCVY("MT_SDK", "invoke_payment_invoked", TuplesKt.to("hasPaymentBaseClass", Boolean.valueOf(paymentBaseClass != null)), TuplesKt.to("hasInstrument", Boolean.valueOf(((paymentBaseClass == null || (instrumentData2 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData2.getSelectedSenderInstrument()) != null)));
        if (paymentBaseClass == null || (instrumentData = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) {
            aAnYcst.dUI84("MT_SDK", "invoke_payment_instrument_missing", new Pair[0]);
            return new U080F.RFQ3AA8("instrument not found");
        }
        Pair pair = TuplesKt.to("paymentMode", selectedSenderInstrument.getPaymentMode());
        if (StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "BALANCE", true)) {
            str = "WalletFlow";
        } else {
            str = StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "UPI_LITE", true) ? "LiteFlow" : "GetMPin";
        }
        aAnYcst.osx7Pl0E("MT_SDK", "invoke_payment_step_resolved", pair, TuplesKt.to("step", str));
        selectedSenderInstrument.getPaymentMode();
        if (StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "BALANCE", true)) {
            return U080F.GU39Hcg.eszJ2B0a;
        }
        if (StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "GIFTVOUCHER", true)) {
            return U080F.AAnYcst.eszJ2B0a;
        }
        if (StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "UPI_LITE", true)) {
            BalanceData balanceData = selectedSenderInstrument.getBalanceData();
            if ((balanceData != null ? balanceData.getTotalBalance() : null) == null) {
                return new U080F.LNd998w(selectedSenderInstrument);
            }
        }
        if (StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "UPI_LITE", true)) {
            return U080F.N1vNRFSd.eszJ2B0a;
        }
        if (StringsKt.equals(selectedSenderInstrument.getPaymentMode(), SDKConstants.KEY_UPI_CIRCLE, true)) {
            return U080F.W7Cnq5.eszJ2B0a;
        }
        if (selectedSenderInstrument.isMPinSet() || !(StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "UPI_MPIN", true) || StringsKt.equals(selectedSenderInstrument.getPaymentMode(), "UPI_CC", true))) {
            return U080F.MY3jR.eszJ2B0a;
        }
        String accRefId = selectedSenderInstrument.getAccRefId();
        return accRefId != null ? new U080F.XbU7b(accRefId) : new U080F.RFQ3AA8("accRefId not found");
    }
}
