package p249i3;

import Kc.AAnYcst;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.drawscope.W7Cnq5;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.LNd998w;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.Lx1jI;
import androidx.compose.ui.text.style.MY3jR;
import androidx.compose.ui.text.style.U080F;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.utils.AppUtilKt;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import yerx2.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class XbU7b {
    public static final LNd998w aXYSYCVY(String str, SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        sFMiYa.rJCQt16(-1970699960);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1970699960, i10, -1, "com.paytm.android.chat.utils.masking.withMaskStarStyling (MaskStarStyling.kt:26)");
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '*', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            LNd998w lNd998w = new LNd998w(str, null, null, 6, null);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return lNd998w;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '*', 0, false, 6, (Object) null) + 1;
        long jRtsRj = AppUtilKt.rtsRj(AAnYcst.textNeutralMedium, sFMiYa, 0);
        LNd998w.MY3jR mY3jR = new LNd998w.MY3jR(0, 1, null);
        mY3jR.zPJpxWz(str);
        mY3jR.zDWsfFRp(new EY5bX(jRtsRj, 0L, (ZKBAd) null, (IMpOqqn) null, (PGzD6265) null, (VI3TfJlk) null, (String) null, 0L, MY3jR.zDWsfFRp(MY3jR.ivfTYNl(-0.18f)), (U080F) null, (N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (W7Cnq5) null, 65278, (DefaultConstructorMarker) null), iIndexOf$default, iLastIndexOf$default);
        LNd998w lNd998wRJCQt16 = mY3jR.rJCQt16();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return lNd998wRJCQt16;
    }

    public static final void eszJ2B0a(TextView textView) {
        int iIndexOf$default;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence text = textView.getText();
        if (text != null && (iIndexOf$default = StringsKt.indexOf$default(text, '*', 0, false, 6, (Object) null)) >= 0) {
            int iLastIndexOf$default = StringsKt.lastIndexOf$default(text, '*', 0, false, 6, (Object) null) + 1;
            Context context = textView.getContext();
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iELbhX59K = RFQ3AA8.eLbhX59K(context, Bv3FS.egsKh(context2, AAnYcst.textNeutralMedium));
            SpannableString spannableString = new SpannableString(text);
            spannableString.setSpan(new ForegroundColorSpan(iELbhX59K), iIndexOf$default, iLastIndexOf$default, 33);
            spannableString.setSpan(new MY3jR(), iIndexOf$default, iLastIndexOf$default, 33);
            textView.setText(spannableString);
        }
    }
}
