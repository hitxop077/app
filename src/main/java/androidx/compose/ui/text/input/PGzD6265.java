package androidx.compose.ui.text.input;

import android.os.Handler;
import android.view.inputmethod.InputConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class PGzD6265 extends IMpOqqn {
    public PGzD6265(InputConnection inputConnection, Function1 function1) {
        super(inputConnection, function1);
    }

    @Override // androidx.compose.ui.text.input.IMpOqqn
    public final void aXYSYCVY(InputConnection inputConnection) {
        inputConnection.closeConnection();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        InputConnection inputConnectionELbhX59K = eLbhX59K();
        if (inputConnectionELbhX59K != null) {
            return inputConnectionELbhX59K.deleteSurroundingTextInCodePoints(i10, i11);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        InputConnection inputConnectionELbhX59K = eLbhX59K();
        if (inputConnectionELbhX59K != null) {
            return inputConnectionELbhX59K.getHandler();
        }
        return null;
    }
}
