package androidx.activity.compose;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.runtime.H8UuVVi;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static final HUx1xD eszJ2B0a = LksRT6.ivfTYNl(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Activity invoke(H8UuVVi h8UuVVi) {
            Context baseContext = (Context) h8UuVVi.aXYSYCVY(AndroidCompositionLocals_androidKt.dUI84());
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof Activity) {
                    return (Activity) baseContext;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            baseContext = null;
            return (Activity) baseContext;
        }
    }

    public static final HUx1xD eszJ2B0a() {
        return eszJ2B0a;
    }
}
