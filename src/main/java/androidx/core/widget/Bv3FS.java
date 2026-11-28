package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.I1KGSb0S;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements I1KGSb0S {
    public static CharSequence aXYSYCVY(Context context, ClipData.Item item, int i10) {
        if ((i10 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    public static void eLbhX59K(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // androidx.core.view.I1KGSb0S
    public androidx.core.view.LNd998w eszJ2B0a(View view, androidx.core.view.LNd998w lNd998w) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Objects.toString(lNd998w);
        }
        if (lNd998w.zDWsfFRp() == 2) {
            return lNd998w;
        }
        ClipData clipDataAXYSYCVY = lNd998w.aXYSYCVY();
        int iELbhX59K = lNd998w.eLbhX59K();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < clipDataAXYSYCVY.getItemCount(); i10++) {
            CharSequence charSequenceAXYSYCVY = aXYSYCVY(context, clipDataAXYSYCVY.getItemAt(i10), iELbhX59K);
            if (charSequenceAXYSYCVY != null) {
                if (z10) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceAXYSYCVY);
                } else {
                    eLbhX59K(editable, charSequenceAXYSYCVY);
                    z10 = true;
                }
            }
        }
        return null;
    }
}
