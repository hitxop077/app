package M8;

import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.model.BankPPSTimeline;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XDcqeica extends Lambda implements Function4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSBalanceState f421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FgkUs1 f423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XDcqeica(List list, BankPPSBalanceState bankPPSBalanceState, int i10, FgkUs1 fgkUs1) {
        super(4);
        this.f420a = list;
        this.f421b = bankPPSBalanceState;
        this.f422c = i10;
        this.f423d = fgkUs1;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8 = (androidx.compose.foundation.lazy.RFQ3AA8) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.SFMiYa sFMiYa = (androidx.compose.runtime.SFMiYa) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= sFMiYa.n84TFkA9(iIntValue) ? 32 : 16;
        }
        if ((i10 & 147) == 146 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i10, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            int i11 = i10 & 126;
            BankPPSTimeline bankPPSTimeline = (BankPPSTimeline) this.f420a.get(iIntValue);
            sFMiYa.rJCQt16(-1838626852);
            HX5kI.qLLw0g(bankPPSTimeline, this.f421b, iIntValue == this.f422c, this.f423d, iIntValue, sFMiYa, (i11 << 9) & 57344);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        return Unit.INSTANCE;
    }
}
