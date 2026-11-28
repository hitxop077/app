package p497q7;

import android.content.Context;
import android.content.Intent;
import androidx.core.graphics.drawable.IconCompat;
import jjawpar2.Gyx10a;
import jjawpar2.Jg4Z0Io9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class CuakH3s9 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, Intent intent, String label, int i10, String shortcutId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(shortcutId, "shortcutId");
            if (Jg4Z0Io9.eszJ2B0a(context)) {
                Jg4Z0Io9.aXYSYCVY(context, new Gyx10a.AAnYcst(context, shortcutId).eLbhX59K(intent).ivfTYNl(label).aXYSYCVY(IconCompat.zPJpxWz(context, i10)).eszJ2B0a(), null);
            }
        }

        public MY3jR() {
        }
    }
}
