package p268in;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends MY3jR {
    public /* synthetic */ RFQ3AA8(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? JQAVH.eszJ2B0a.q1ORKN() : list);
    }

    public static final Unit dUI84(String consentKey, boolean z10) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.oyaOvpOs(consentKey, z10);
        return Unit.INSTANCE;
    }

    @Override // p268in.MY3jR
    public void eLbhX59K(Map consentStatusMap) {
        Intrinsics.checkNotNullParameter(consentStatusMap, "consentStatusMap");
        super.eLbhX59K(consentStatusMap);
        MY3jR.ivfTYNl(this, new Function2() { // from class: in.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RFQ3AA8.dUI84((String) obj, ((Boolean) obj2).booleanValue());
            }
        }, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(List fraudSmsConsents) {
        super(fraudSmsConsents);
        Intrinsics.checkNotNullParameter(fraudSmsConsents, "fraudSmsConsents");
    }
}
