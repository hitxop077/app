package p715xh;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.Q5YIo;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p289jd.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void eszJ2B0a(String str, String sourceTxnId, VI3TfJlk vI3TfJlk) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
        String strAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY(vI3TfJlk);
        if (str == null) {
            str = "Exception in parsing uthInstrumentEntityString";
        }
        rNKsLmd.rxiMtKDl(new Q5YIo.MY3jR("UTH_PTL_QUERY", "Model_Mapper_For_Instrument_Failed", strAXYSYCVY, sourceTxnId, str, null, null, 96, null));
    }
}
