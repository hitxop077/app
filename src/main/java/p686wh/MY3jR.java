package p686wh;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.passbook.ptl.utility.ppsevent.PPSUtility;
import net.one97.paytm.passbook.utility.Q5YIo;
import net.one97.paytm.passbook.utility.RNKsLmd;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY() {
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_PPS", "Event_CanNot_Handled", "", null, "", null, null, 104, null));
    }

    public final void eLbhX59K(PassbookEventFluxGenericModel eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_PPS", "Event_Recieved", eventData.getTxnId(), null, PPSUtility.eszJ2B0a.eszJ2B0a(eventData), null, null, 104, null));
    }

    public final void eszJ2B0a(PassbookEventFluxGenericModel passbookEventFluxGenericModel) {
        Intrinsics.checkNotNullParameter(passbookEventFluxGenericModel, YiyAhAFssd.nUYSzuNwlK);
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_PPS", "DB_Updation_Failed", passbookEventFluxGenericModel.getTxnId(), null, PPSUtility.eszJ2B0a.eszJ2B0a(passbookEventFluxGenericModel), null, null, 104, null));
    }
}
