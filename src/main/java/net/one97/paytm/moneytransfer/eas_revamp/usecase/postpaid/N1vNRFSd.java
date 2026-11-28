package net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid;

import Vn.PYiNAdIe;
import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import p199gf.NUIvmoc;
import p230hf.PostpaidEligibilityBaseResponse;
import p230hf.PostpaidTransactionEligibilityResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final String aXYSYCVY(PaymentInstrumentItem paymentInstrumentItem, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (paymentInstrumentItem != null && LNd998w.ivfTYNl(paymentInstrumentItem) && UhFXwfhx.pOWyalWZ.q1ORKN().loUCr(context)) {
            return "postpaid_direct";
        }
        return null;
    }

    public final PostpaidEligibilityBaseResponse dUI84(AAnYcst aAnYcst) {
        PostpaidTransactionEligibilityResponse postpaidTransactionEligibilityResponseEszJ2B0a;
        AAnYcst.RFQ3AA8 rfq3aa8 = aAnYcst instanceof AAnYcst.RFQ3AA8 ? (AAnYcst.RFQ3AA8) aAnYcst : null;
        if (rfq3aa8 == null || (postpaidTransactionEligibilityResponseEszJ2B0a = rfq3aa8.eszJ2B0a()) == null) {
            return null;
        }
        return postpaidTransactionEligibilityResponseEszJ2B0a.getBaseResponse();
    }

    public final void eLbhX59K(NUIvmoc analyticsState, PaymentInstrumentItem instrument) {
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        if (!LNd998w.ivfTYNl(instrument) || Intrinsics.areEqual(instrument.getApiProvidedPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) || Intrinsics.areEqual(instrument.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
            return;
        }
        analyticsState.gOqrBax(null);
    }

    public final String eszJ2B0a(AAnYcst fetchResult) {
        Intrinsics.checkNotNullParameter(fetchResult, "fetchResult");
        if (fetchResult instanceof AAnYcst.RFQ3AA8) {
            return PYiNAdIe.eszJ2B0a.tgls5xml();
        }
        if (fetchResult instanceof AAnYcst.LNd998w) {
            return "timeout";
        }
        if (fetchResult instanceof AAnYcst.MY3jR) {
            return PYiNAdIe.eszJ2B0a.oiPCSb();
        }
        if (fetchResult instanceof AAnYcst.C1670AAnYcst) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String ivfTYNl(Double d10, Double d11) {
        if (d10 == null && d11 == null) {
            return null;
        }
        return Intrinsics.areEqual(d10, d11) ? "available and usable limit are same" : "available and usable limit are different";
    }

    public final void oZ7qYn(p138ef.LNd998w lNd998w, AAnYcst fetchResult, boolean z10, String marvelSource) {
        Intrinsics.checkNotNullParameter(fetchResult, "fetchResult");
        Intrinsics.checkNotNullParameter(marvelSource, "marvelSource");
        String strEszJ2B0a = eszJ2B0a(fetchResult);
        if (strEszJ2B0a == null) {
            return;
        }
        PostpaidEligibilityBaseResponse postpaidEligibilityBaseResponseDUI84 = dUI84(fetchResult);
        if (lNd998w != null) {
            lNd998w.nZaGFW(strEszJ2B0a, postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getAccountStatus() : null, postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getMessage() : null, ivfTYNl(postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getAvailableLimit() : null, postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getUsableLimit() : null), osx7Pl0E(z10), marvelSource);
        }
    }

    public final String osx7Pl0E(boolean z10) {
        return z10 ? "after instrument bottomsheet loaded" : "before instrument bottomsheet loaded";
    }

    public final void rjljd6i(p138ef.LNd998w lNd998w, AAnYcst fetchResult) {
        Intrinsics.checkNotNullParameter(fetchResult, "fetchResult");
        String strEszJ2B0a = eszJ2B0a(fetchResult);
        if (strEszJ2B0a == null) {
            return;
        }
        PostpaidEligibilityBaseResponse postpaidEligibilityBaseResponseDUI84 = dUI84(fetchResult);
        if (lNd998w != null) {
            lNd998w.tV9jQB5(strEszJ2B0a, postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getAccountStatus() : null, postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getMessage() : null, ivfTYNl(postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getAvailableLimit() : null, postpaidEligibilityBaseResponseDUI84 != null ? postpaidEligibilityBaseResponseDUI84.getUsableLimit() : null));
        }
    }

    public final String zDWsfFRp(PaymentInstrumentItem paymentInstrumentItem) {
        String string;
        String string2;
        String postpaidApiMessage;
        String string3;
        String errorSubHeading = paymentInstrumentItem.getErrorSubHeading();
        if (errorSubHeading != null && (string3 = StringsKt.trim((CharSequence) errorSubHeading).toString()) != null) {
            if (string3.length() <= 0) {
                string3 = null;
            }
            if (string3 != null) {
                return string3;
            }
        }
        String collapsedSubHeading = paymentInstrumentItem.getCollapsedSubHeading();
        if (collapsedSubHeading == null || (string = StringsKt.trim((CharSequence) collapsedSubHeading).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            String expandedSubHeading = paymentInstrumentItem.getExpandedSubHeading();
            if (expandedSubHeading == null || (string = StringsKt.trim((CharSequence) expandedSubHeading).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                InstrumentMetaDetails metaDetails = paymentInstrumentItem.getMetaDetails();
                if (metaDetails == null || (postpaidApiMessage = metaDetails.getPostpaidApiMessage()) == null || (string = StringsKt.trim((CharSequence) postpaidApiMessage).toString()) == null || string.length() <= 0) {
                    string = null;
                }
                if (string == null) {
                    String subHeading2 = paymentInstrumentItem.getSubHeading2();
                    if (subHeading2 == null || (string2 = StringsKt.trim((CharSequence) subHeading2).toString()) == null || string2.length() <= 0) {
                        return null;
                    }
                    return string2;
                }
            }
        }
        return string;
    }

    public final void zPJpxWz(p138ef.LNd998w lNd998w, NUIvmoc analyticsState, PaymentInstrumentItem instrument, String source) {
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(source, "source");
        if (LNd998w.ivfTYNl(instrument)) {
            if (Intrinsics.areEqual(instrument.getApiProvidedPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) || Intrinsics.areEqual(instrument.getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED)) {
                String strZDWsfFRp = zDWsfFRp(instrument);
                if (strZDWsfFRp == null) {
                    strZDWsfFRp = "";
                }
                String str = source + "|" + instrument.getPaymentItemIdentifier() + "|" + strZDWsfFRp;
                if (Intrinsics.areEqual(analyticsState.rJCQt16(), str)) {
                    return;
                }
                analyticsState.gOqrBax(str);
                if (lNd998w != null) {
                    lNd998w.eszJ2B0a(source, strZDWsfFRp);
                }
            }
        }
    }
}
