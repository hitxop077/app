package p444of;

import Je.JQAVH;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.model.transaction.InstrumentDetailsDTO;
import net.one97.paytm.pluginupi.common.model.transaction.SourceCTA;
import net.one97.paytm.pluginupi.common.model.transaction.SourcePayment;
import net.one97.paytm.pluginupi.common.model.transaction.SubHeaderDTO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final JQAVH eszJ2B0a;

    public MY3jR(JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = resourceProvider;
    }

    public final SourcePayment eszJ2B0a(String addBankDeeplink) {
        Intrinsics.checkNotNullParameter(addBankDeeplink, "addBankDeeplink");
        JQAVH jqavh = this.eszJ2B0a;
        int i10 = XR9Xco.mt_eas_bottomsheet_add_bank_heading;
        return new SourcePayment(null, null, null, null, null, null, null, null, "UPI_NEW_INSTRUMENT_ADDITION", null, SDKConstants.SAVINGS, null, null, "ENABLED", null, null, null, null, null, null, new InstrumentDetailsDTO(jqavh.eszJ2B0a(i10, new Object[0]), null, this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_bottomsheet_add_bank_title, new Object[0]), null, new SubHeaderDTO(this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_bottomsheet_add_bank_subheader, new Object[0]), null, null, 6, null), null, 42, null), null, "L1", null, null, null, null, null, null, new SourceCTA(this.eszJ2B0a.eszJ2B0a(i10, new Object[0]), null, null, addBankDeeplink, 6, null), "inline_cta", 531618559, null);
    }
}
