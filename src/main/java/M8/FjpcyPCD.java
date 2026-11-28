package M8;

import com.paytmbank.ppssdk.model.BankPPSTimeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FjpcyPCD implements Function3 {
    public final /* synthetic */ BankPPSTimeline njNibPNp;

    public FjpcyPCD(BankPPSTimeline bankPPSTimeline) {
        this.njNibPNp = bankPPSTimeline;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.compose.foundation.layout.Lx1jI Bitmap = (androidx.compose.foundation.layout.Lx1jI) obj;
        androidx.compose.runtime.SFMiYa sFMiYa = (androidx.compose.runtime.SFMiYa) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
        if ((iIntValue & 17) == 16 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(452844910, iIntValue, -1, "com.paytmbank.ppssdk.view.widget.RowUI.<anonymous>.<anonymous>.<anonymous> (BankPPSUnifiedSheetView.kt:364)");
            }
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(HX5kI.eszJ2B0a(this.njNibPNp, sFMiYa), sFMiYa, 0), null, null, androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, sFMiYa, 27696, 100);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        return Unit.INSTANCE;
    }
}
