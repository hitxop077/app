package net.one97.paytm.upi.common.util;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public static final void eszJ2B0a(ImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Hj.N1vNRFSd n1vNRFSd = Hj.N1vNRFSd.FAILED_EXECUTION_EXPIRED;
        if (!Intrinsics.areEqual(str, n1vNRFSd.getStatus())) {
            Hj.N1vNRFSd n1vNRFSd2 = Hj.N1vNRFSd.FAILED_EXECUTION_ACTIVE;
            if (!Intrinsics.areEqual(str, n1vNRFSd2.getStatus()) && !Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_CREATE.getStatus()) && !Intrinsics.areEqual(str, Hj.N1vNRFSd.FAILED_REVOKE_ACTIVE.getStatus()) && !Intrinsics.areEqual(str, n1vNRFSd.getStatus()) && !Intrinsics.areEqual(str, n1vNRFSd2.getStatus())) {
                if (Intrinsics.areEqual(str, Hj.N1vNRFSd.EXPIRED.getStatus())) {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_icon_expired);
                    return;
                }
                if (Intrinsics.areEqual(str, Hj.N1vNRFSd.CANCELLED.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.DECLINED.getStatus())) {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_icon_cancel);
                    return;
                }
                if (Intrinsics.areEqual(str, Hj.N1vNRFSd.COMPLETED.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.DEEMED.getStatus())) {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_mandate_success);
                    return;
                }
                if (Intrinsics.areEqual(str, Hj.N1vNRFSd.PAUSED.getStatus())) {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_pause);
                    return;
                }
                if (Intrinsics.areEqual(str, Hj.N1vNRFSd.ACTIVE.getStatus())) {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_mandate_success);
                    return;
                }
                if (Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_CANCELLATION.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_DECLINE.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_EXECUTE.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_UPDATE.getStatus()) || Intrinsics.areEqual(str, Hj.N1vNRFSd.PENDING_CREATE.getStatus())) {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_mandate_pending);
                    return;
                } else {
                    imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_mandate_pending);
                    return;
                }
            }
        }
        imageView.setImageResource(net.one97.paytm.upi.Lx1jI.ic_mandate_failed);
    }
}
