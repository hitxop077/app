package G8;

import android.os.Bundle;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Wg91SLQ extends net.one97.paytm.phoenix.core.AAnYcst implements IGmZk {
    public H5Event njNibPNp;

    public Wg91SLQ() {
        super("activateATM");
    }

    @Override // G8.IGmZk
    public void eszJ2B0a(Bundle bundle) {
        H5Event h5Event;
        PDCSingletonHolder.getInstance().setH5CallBack(null);
        H5Event h5Event2 = this.njNibPNp;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
            h5Event = null;
        } else {
            h5Event = h5Event2;
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        this.njNibPNp = event;
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        PDCSingletonHolder.getInstance().setH5CallBack(this);
        PaymentsBankHelper.getImplListener().openPaySendActivityForActivatingPDC(event.getActivity());
        return true;
    }
}
