package p444of;

import android.content.Context;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.XbU7b;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public final Context eszJ2B0a;

    public GU39Hcg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public static final String aXYSYCVY(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2) || StringsKt.equals(str2, SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) {
            str2 = "";
        }
        return str + " " + str2;
    }

    public final boolean eszJ2B0a(PaymentBaseClass paymentBaseClass, XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        if (xbU7b == null) {
            return false;
        }
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        if (instrumentData != null) {
            instrumentData.gA0EO(xbU7b.getVpa());
            instrumentData.mK94T(aXYSYCVY(xbU7b.getBank(), xbU7b.getDisplayAccountNumber()));
            PaymentInstrumentItem paymentInstrumentItem = new PaymentInstrumentItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, 0, false, null, null, null, null, null, -1, 1048575, null);
            paymentInstrumentItem.setBankLogoUrl(xbU7b.getLogoUrl());
            String strAXYSYCVY = aXYSYCVY(xbU7b.getBank(), xbU7b.getDisplayAccountNumber());
            paymentInstrumentItem.setNameSubHeader(strAXYSYCVY);
            paymentInstrumentItem.setHeading(strAXYSYCVY);
            paymentInstrumentItem.setTitle(strAXYSYCVY);
            Unit unit = Unit.INSTANCE;
            instrumentData.n84TFkA9(MapsKt.hashMapOf(TuplesKt.to("D1", paymentInstrumentItem)));
        }
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        if (receiverData != null) {
            receiverData.wtGiK9b(xbU7b.getName());
            receiverData.rtsRj(aXYSYCVY(xbU7b.getBank(), xbU7b.getDisplayAccountNumber()));
            receiverData.eImdmIyv(Lx1jI.k3b39g5(this.eszJ2B0a));
            receiverData.myMyVU(Lx1jI.yeAakhkZ(xbU7b.getName()));
            receiverData.egsKh(Boolean.TRUE);
        } else {
            receiverData = new ReceiverData(xbU7b.getName(), aXYSYCVY(xbU7b.getBank(), xbU7b.getDisplayAccountNumber()), Lx1jI.k3b39g5(this.eszJ2B0a), null, null, Lx1jI.yeAakhkZ(xbU7b.getName()), null, null, null, null, null, null, Boolean.TRUE, null, null, null, null, null, null, null, null, null, null, null, null, null, 67104728, null);
        }
        paymentBaseClass.oqgjooY(receiverData);
        return true;
    }
}
