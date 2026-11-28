package androidx.compose.foundation.text;

import android.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public enum I1KGSb0S {
    Cut(R.string.cut),
    Copy(R.string.copy),
    Paste(R.string.paste),
    SelectAll(R.string.selectAll);

    private final int stringId;

    I1KGSb0S(int i10) {
        this.stringId = i10;
    }

    public final String resolvedString(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-309609081, i10, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (ContextMenu.android.kt:89)");
        }
        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(this.stringId, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return strAXYSYCVY;
    }
}
