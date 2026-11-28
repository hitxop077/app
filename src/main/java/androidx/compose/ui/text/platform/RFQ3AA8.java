package androidx.compose.ui.text.platform;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.compose.ui.text.AliKj1I;
import androidx.compose.ui.text.GMtmhHQ;
import androidx.compose.ui.text.ZTkvew3;
import fxz8mb.XR9Xco;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static final boolean aXYSYCVY(ZTkvew3 zTkvew3) {
        AliKj1I aliKj1IEszJ2B0a;
        GMtmhHQ gMtmhHQEImdmIyv = zTkvew3.eImdmIyv();
        if (gMtmhHQEImdmIyv == null || (aliKj1IEszJ2B0a = gMtmhHQEImdmIyv.eszJ2B0a()) == null) {
            return false;
        }
        return aliKj1IEszJ2B0a.eLbhX59K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final CharSequence eszJ2B0a(String str, float f10, ZTkvew3 zTkvew3, List list, List list2, fxz8mb.LNd998w lNd998w, Function4 function4, boolean z10) {
        String str2;
        CharSequence charSequenceN84TFkA9;
        float f11;
        fxz8mb.LNd998w lNd998w2;
        AliKj1I aliKj1IEszJ2B0a;
        if (z10 && androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
            GMtmhHQ gMtmhHQEImdmIyv = zTkvew3.eImdmIyv();
            androidx.compose.ui.text.JQAVH jqavhZDWsfFRp = (gMtmhHQEImdmIyv == null || (aliKj1IEszJ2B0a = gMtmhHQEImdmIyv.eszJ2B0a()) == null) ? null : androidx.compose.ui.text.JQAVH.zDWsfFRp(aliKj1IEszJ2B0a.aXYSYCVY());
            str2 = str;
            charSequenceN84TFkA9 = androidx.emoji2.text.RFQ3AA8.eLbhX59K().n84TFkA9(str2, 0, str.length(), IntCompanionObject.MAX_VALUE, jqavhZDWsfFRp == null ? 0 : androidx.compose.ui.text.JQAVH.dUI84(jqavhZDWsfFRp.zPJpxWz(), androidx.compose.ui.text.JQAVH.aXYSYCVY.eszJ2B0a()));
            Intrinsics.checkNotNull(charSequenceN84TFkA9);
        } else {
            str2 = str;
            charSequenceN84TFkA9 = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && Intrinsics.areEqual(zTkvew3.fk0tr(), androidx.compose.ui.text.style.Gyx10a.eLbhX59K.eszJ2B0a()) && XR9Xco.zPJpxWz(zTkvew3.n84TFkA9())) {
            return charSequenceN84TFkA9;
        }
        Spannable spannableString = charSequenceN84TFkA9 instanceof Spannable ? (Spannable) charSequenceN84TFkA9 : new SpannableString(charSequenceN84TFkA9);
        if (Intrinsics.areEqual(zTkvew3.wtGiK9b(), androidx.compose.ui.text.style.Lx1jI.aXYSYCVY.zDWsfFRp())) {
            androidx.compose.ui.text.platform.extensions.RFQ3AA8.n84TFkA9(spannableString, eszJ2B0a, 0, str2.length());
        }
        if (aXYSYCVY(zTkvew3) && zTkvew3.bsO5Vo() == null) {
            androidx.compose.ui.text.platform.extensions.RFQ3AA8.jAM6dcNA(spannableString, zTkvew3.n84TFkA9(), f10, lNd998w);
            f11 = f10;
            lNd998w2 = lNd998w;
        } else {
            androidx.compose.ui.text.style.GU39Hcg gU39HcgBsO5Vo = zTkvew3.bsO5Vo();
            if (gU39HcgBsO5Vo == null) {
                gU39HcgBsO5Vo = androidx.compose.ui.text.style.GU39Hcg.eLbhX59K.eszJ2B0a();
            }
            f11 = f10;
            lNd998w2 = lNd998w;
            androidx.compose.ui.text.platform.extensions.RFQ3AA8.rJCQt16(spannableString, zTkvew3.n84TFkA9(), f11, lNd998w2, gU39HcgBsO5Vo);
        }
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.eImdmIyv(spannableString, zTkvew3.fk0tr(), f11, lNd998w2);
        androidx.compose.ui.text.platform.extensions.RFQ3AA8.sMxPLer(spannableString, zTkvew3, list, lNd998w2, function4);
        androidx.compose.ui.text.platform.extensions.AAnYcst.zDWsfFRp(spannableString, list2, lNd998w2);
        return spannableString;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CharacterStyle {
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
        }
    }
}
