package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IvVqPzQ {
    public static final String eszJ2B0a(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        String string;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-726638443, i11, -1, "androidx.compose.material.getString (Strings.android.kt:24)");
        }
        sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.osx7Pl0E());
        Resources resources = ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources();
        CpUzy.MY3jR mY3jR = CpUzy.eszJ2B0a;
        if (CpUzy.rjljd6i(i10, mY3jR.ivfTYNl())) {
            string = resources.getString(androidx.compose.ui.U080F.navigation_menu);
        } else if (CpUzy.rjljd6i(i10, mY3jR.eszJ2B0a())) {
            string = resources.getString(androidx.compose.ui.U080F.close_drawer);
        } else if (CpUzy.rjljd6i(i10, mY3jR.aXYSYCVY())) {
            string = resources.getString(androidx.compose.ui.U080F.close_sheet);
        } else if (CpUzy.rjljd6i(i10, mY3jR.eLbhX59K())) {
            string = resources.getString(androidx.compose.ui.U080F.default_error_message);
        } else if (CpUzy.rjljd6i(i10, mY3jR.zDWsfFRp())) {
            string = resources.getString(androidx.compose.ui.U080F.dropdown_menu);
        } else if (CpUzy.rjljd6i(i10, mY3jR.dUI84())) {
            string = resources.getString(androidx.compose.ui.U080F.range_start);
        } else {
            string = CpUzy.rjljd6i(i10, mY3jR.osx7Pl0E()) ? resources.getString(androidx.compose.ui.U080F.range_end) : "";
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return string;
    }
}
