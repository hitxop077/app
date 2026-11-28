package androidx.compose.ui.text.input;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ItX6BnZf extends PGzD6265 {
    public ItX6BnZf(InputConnection inputConnection, Function1 function1) {
        super(inputConnection, function1);
    }

    @Override // androidx.compose.ui.text.input.IMpOqqn, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        InputConnection inputConnectionELbhX59K = eLbhX59K();
        if (inputConnectionELbhX59K != null) {
            return inputConnectionELbhX59K.commitContent(inputContentInfo, i10, bundle);
        }
        return false;
    }
}
