package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Wg91SLQ {
    public static Function1 eszJ2B0a = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1, PNhZ1c.class, "<init>", "<init>(Landroid/view/View;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final PNhZ1c invoke(View view) {
            return new PNhZ1c(view);
        }
    }

    public static final AjKBk aXYSYCVY() {
        return new androidx.compose.foundation.text.input.internal.MY3jR();
    }

    public static final Function1 eLbhX59K() {
        return eszJ2B0a;
    }

    public static final void zDWsfFRp(EditorInfo editorInfo) {
        if (androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
            androidx.emoji2.text.RFQ3AA8.eLbhX59K().c1pvtY(editorInfo);
        }
    }
}
