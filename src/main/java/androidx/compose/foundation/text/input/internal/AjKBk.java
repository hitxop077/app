package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.platform.KPH7ZX6;
import androidx.compose.ui.platform.TEyEX;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AjKBk implements androidx.compose.ui.text.input.QChIE25g {
    public MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        androidx.compose.ui.layout.Jg4Z0Io9 akPTh9t();

        androidx.compose.foundation.text.PGzD6265 cSo0B();

        IDClkQ0 eS7gMnr(Function2 function2);

        KPH7ZX6 getSoftwareKeyboardController();

        TEyEX getViewConfiguration();

        androidx.compose.foundation.text.selection.ZKBAd zgyCN88q();
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public final void osx7Pl0E() {
        KPH7ZX6 softwareKeyboardController;
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null || (softwareKeyboardController = mY3jR.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.show();
    }

    public final void q1ORKN(MY3jR mY3jR) {
        if (this.eszJ2B0a == mY3jR) {
            this.eszJ2B0a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + mY3jR + " but was " + this.eszJ2B0a).toString());
    }

    public abstract void qLLw0g();

    public final MY3jR rjljd6i() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.ui.text.input.QChIE25g
    public final void zDWsfFRp() {
        KPH7ZX6 softwareKeyboardController;
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR == null || (softwareKeyboardController = mY3jR.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.hide();
    }

    public final void zPJpxWz(MY3jR mY3jR) {
        if (this.eszJ2B0a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null");
        }
        this.eszJ2B0a = mY3jR;
    }
}
