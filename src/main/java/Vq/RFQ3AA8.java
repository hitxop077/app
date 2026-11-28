package Vq;

import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(X509TrustManager trustManager) {
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            return okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().zDWsfFRp(trustManager);
        }

        public MY3jR() {
        }
    }

    public abstract List eszJ2B0a(List list, String str);
}
