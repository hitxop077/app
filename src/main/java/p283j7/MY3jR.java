package p283j7;

import android.system.Os;
import android.system.OsConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class MY3jR {
    public static final C1468MY3jR eszJ2B0a = new C1468MY3jR(null);

    /* JADX INFO: renamed from: j7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1468MY3jR {
        public /* synthetic */ C1468MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return Os.sysconf(OsConstants._SC_CLK_TCK);
        }

        public C1468MY3jR() {
        }
    }
}
