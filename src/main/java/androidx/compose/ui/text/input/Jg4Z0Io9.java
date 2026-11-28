package androidx.compose.ui.text.input;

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
public final class Jg4Z0Io9 implements JmXmcSi {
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
            Object systemService = Jg4Z0Io9.this.eszJ2B0a.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public Jg4Z0Io9(View view) {
        this.eszJ2B0a = view;
        this.eLbhX59K = new androidx.core.view.YcaGN(view);
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public void aXYSYCVY() {
        oZ7qYn().restartInput(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public void eLbhX59K(CursorAnchorInfo cursorAnchorInfo) {
        oZ7qYn().updateCursorAnchorInfo(this.eszJ2B0a, cursorAnchorInfo);
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public void eszJ2B0a(int i10, int i11, int i12, int i13) {
        oZ7qYn().updateSelection(this.eszJ2B0a, i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public boolean isActive() {
        return oZ7qYn().isActive(this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public void ivfTYNl() {
        this.eLbhX59K.eszJ2B0a();
    }

    public final InputMethodManager oZ7qYn() {
        return (InputMethodManager) this.aXYSYCVY.getValue();
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public void osx7Pl0E() {
        this.eLbhX59K.aXYSYCVY();
    }

    @Override // androidx.compose.ui.text.input.JmXmcSi
    public void zDWsfFRp(int i10, ExtractedText extractedText) {
        oZ7qYn().updateExtractedText(this.eszJ2B0a, i10, extractedText);
    }
}
