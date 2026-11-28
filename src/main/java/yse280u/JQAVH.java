package yse280u;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static final String aXYSYCVY(int i10, SFMiYa sFMiYa, int i11) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1223887937, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:32)");
        }
        String string = HicDZW.eszJ2B0a(sFMiYa, 0).getString(i10);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return string;
    }

    public static final String eLbhX59K(int i10, Object[] objArr, SFMiYa sFMiYa, int i11) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(2071230100, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:46)");
        }
        String string = HicDZW.eszJ2B0a(sFMiYa, 0).getString(i10, Arrays.copyOf(objArr, objArr.length));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return string;
    }

    public static final String eszJ2B0a(int i10, int i11, Object[] objArr, SFMiYa sFMiYa, int i12) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(523207213, i12, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:88)");
        }
        String quantityString = HicDZW.eszJ2B0a(sFMiYa, 0).getQuantityString(i10, i11, Arrays.copyOf(objArr, objArr.length));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return quantityString;
    }
}
