package p268in;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.consent.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends MY3jR {
    public /* synthetic */ GU39Hcg(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? JQAVH.eszJ2B0a.eTQUrp() : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dUI84(String consentKey, boolean z10) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        rfq3aa8.oyaOvpOs(consentKey, z10);
        rfq3aa8.bsO5Vo(JQAVH.eszJ2B0a.mTWLV().getContext(), consentKey);
        return Unit.INSTANCE;
    }

    @Override // p268in.MY3jR
    public void eLbhX59K(Map consentStatusMap) {
        Intrinsics.checkNotNullParameter(consentStatusMap, "consentStatusMap");
        super.eLbhX59K(consentStatusMap);
        MY3jR.ivfTYNl(this, new Function2() { // from class: in.W7Cnq5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GU39Hcg.dUI84((String) obj, ((Boolean) obj2).booleanValue());
            }
        }, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(List whatsappConsents) {
        super(whatsappConsents);
        Intrinsics.checkNotNullParameter(whatsappConsents, "whatsappConsents");
    }
}
