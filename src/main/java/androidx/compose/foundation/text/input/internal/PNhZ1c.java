package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PNhZ1c implements FtRxP0tp {
    public final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new MY3jR());
    public final androidx.core.view.YcaGN eLbhX59K;
    public final View eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final InputMethodManager invoke() {
            Object systemService = PNhZ1c.this.eszJ2B0a.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public PNhZ1c(View view) {
        this.eszJ2B0a = view;
        this.eLbhX59K = new androidx.core.view.YcaGN(view);
    }

    @Override // androidx.compose.foundation.text.input.internal.FtRxP0tp
    public void aXYSYCVY() {
        dUI84().restartInput(this.eszJ2B0a);
    }

    public final InputMethodManager dUI84() {
        return (InputMethodManager) this.aXYSYCVY.getValue();
    }

    @Override // androidx.compose.foundation.text.input.internal.FtRxP0tp
    public void eLbhX59K(CursorAnchorInfo cursorAnchorInfo) {
        dUI84().updateCursorAnchorInfo(this.eszJ2B0a, cursorAnchorInfo);
    }

    @Override // androidx.compose.foundation.text.input.internal.FtRxP0tp
    public void eszJ2B0a(int i10, int i11, int i12, int i13) {
        dUI84().updateSelection(this.eszJ2B0a, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.text.input.internal.FtRxP0tp
    public boolean isActive() {
        return dUI84().isActive(this.eszJ2B0a);
    }

    @Override // androidx.compose.foundation.text.input.internal.FtRxP0tp
    public void ivfTYNl() {
        if (Build.VERSION.SDK_INT >= 34) {
            N1vNRFSd.eszJ2B0a.eszJ2B0a(dUI84(), this.eszJ2B0a);
        }
    }

    @Override // androidx.compose.foundation.text.input.internal.FtRxP0tp
    public void zDWsfFRp(int i10, ExtractedText extractedText) {
        dUI84().updateExtractedText(this.eszJ2B0a, i10, extractedText);
    }
}
