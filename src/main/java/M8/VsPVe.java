package M8;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VsPVe implements Function3 {
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 vo5p9AUA;

    public VsPVe(String str, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
        this.njNibPNp = str;
        this.vo5p9AUA = zTkvew3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.compose.foundation.layout.CPitRVD Button = (androidx.compose.foundation.layout.CPitRVD) obj;
        androidx.compose.runtime.SFMiYa sFMiYa = (androidx.compose.runtime.SFMiYa) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        if ((iIntValue & 17) == 16 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-325142023, iIntValue, -1, "com.paytmbank.ppssdk.view.widget.ButtonWithRoundedCorner.<anonymous> (BankPPSUtilComposeUIs.kt:231)");
            }
            N5qkh45.rjljd6i(null, this.njNibPNp, 0L, 0, this.vo5p9AUA, 0L, 0, sFMiYa, 0, 109);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        return Unit.INSTANCE;
    }
}
