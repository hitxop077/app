package M8;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MYv3LMK implements Function3 {
    public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 gmzPK;
    public final /* synthetic */ int njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public MYv3LMK(int i10, String str, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
        this.gmzPK = zTkvew3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.compose.foundation.layout.CPitRVD OutlinedButton = (androidx.compose.foundation.layout.CPitRVD) obj;
        androidx.compose.runtime.SFMiYa sFMiYa = (androidx.compose.runtime.SFMiYa) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        if ((iIntValue & 17) == 16 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1992258634, iIntValue, -1, "com.paytmbank.ppssdk.view.widget.OutlinedStrokeButton.<anonymous> (BankPPSUtilComposeUIs.kt:171)");
            }
            N5qkh45.rjljd6i(null, this.vo5p9AUA, yse280u.AAnYcst.eszJ2B0a(this.njNibPNp, sFMiYa, 0), 0, this.gmzPK, 0L, 0, sFMiYa, 0, 105);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        return Unit.INSTANCE;
    }
}
