package M8;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PwmNtje implements Function3 {
    public final /* synthetic */ int njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public PwmNtje(String str, int i10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = str;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1335843981, iIntValue, -1, "com.paytmbank.ppssdk.view.widget.OutlinedStrokeButton.<anonymous> (BankPPSUtilComposeUIs.kt:190)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777215, null);
            N5qkh45.rjljd6i(null, this.vo5p9AUA, yse280u.AAnYcst.eszJ2B0a(this.njNibPNp, sFMiYa, 0), 0, zTkvew3, 0L, 0, sFMiYa, 24576, 105);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        return Unit.INSTANCE;
    }
}
