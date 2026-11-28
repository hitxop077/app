package p268in;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.receiver.MY3jR;
import net.one97.paytm.smssdk.consent.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends MY3jR {
    public final List ivfTYNl;

    public /* synthetic */ XbU7b(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? JQAVH.eszJ2B0a.qLLw0g() : list);
    }

    public static final Unit oZ7qYn(Context context, String consentKey, boolean z10) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        rfq3aa8.oyaOvpOs(consentKey, z10);
        rfq3aa8.bsO5Vo(context, consentKey);
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(XbU7b xbU7b, Context context) {
        xbU7b.aXYSYCVY();
        JQAVH.eszJ2B0a.myMyVU(true);
        xbU7b.aXYSYCVY();
        MY3jR.eszJ2B0a.qLLw0g(context);
        return Unit.INSTANCE;
    }

    @Override // p268in.MY3jR
    public void eLbhX59K(Map consentStatusMap) {
        Intrinsics.checkNotNullParameter(consentStatusMap, "consentStatusMap");
        super.eLbhX59K(consentStatusMap);
        final Context context = JQAVH.eszJ2B0a.mTWLV().getContext();
        zDWsfFRp(new Function2() { // from class: in.LNd998w
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return XbU7b.oZ7qYn(context, (String) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: in.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.rjljd6i(this.njNibPNp, context);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(List smsUploadConsents) {
        super(smsUploadConsents);
        Intrinsics.checkNotNullParameter(smsUploadConsents, "smsUploadConsents");
        this.ivfTYNl = smsUploadConsents;
    }
}
