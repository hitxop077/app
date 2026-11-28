package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.inputmethod.InputConnection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {
    public static final RkdvoZ eszJ2B0a(InputConnection inputConnection, Function1 function1) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new EY5bX(inputConnection, function1);
        }
        return i10 >= 25 ? new ItX6BnZf(inputConnection, function1) : new PGzD6265(inputConnection, function1);
    }
}
