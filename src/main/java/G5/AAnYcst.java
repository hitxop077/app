package G5;

import android.content.Context;
import android.os.Debug;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends H5.MY3jR {
    public static final MY3jR aXYSYCVY = new MY3jR();
    public static volatile AAnYcst eLbhX59K;
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // H5.MY3jR
    public final Pair eszJ2B0a() {
        try {
            if ((this.eszJ2B0a.getApplicationInfo().flags & 2) != 0) {
                return new Pair(Boolean.TRUE, "deb_0");
            }
            if (Debug.isDebuggerConnected()) {
                return new Pair(Boolean.TRUE, "deb_1");
            }
            return Debug.waitingForDebugger() ? new Pair(Boolean.TRUE, "deb_2") : new Pair(Boolean.FALSE, "");
        } catch (Exception e10) {
            e10.getMessage();
            return new Pair(Boolean.FALSE, "error_checking_debuggable");
        }
    }
}
