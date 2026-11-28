package L6;

import M6.RFQ3AA8;
import android.content.Context;
import com.paytm.scannerx.scan.text.XbU7b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final C0112MY3jR eLbhX59K = new C0112MY3jR(null);
    public final Function0 aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: L6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0112MY3jR {
        public /* synthetic */ C0112MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context, Function0 configProvider) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configProvider, "configProvider");
            return new MY3jR(context, configProvider);
        }

        public C0112MY3jR() {
        }
    }

    public MY3jR(Context context, Function0 textScannerConfigProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textScannerConfigProvider, "textScannerConfigProvider");
        this.eszJ2B0a = context;
        this.aXYSYCVY = textScannerConfigProvider;
    }

    public final XbU7b eszJ2B0a() {
        return new XbU7b((RFQ3AA8) this.aXYSYCVY.invoke(), this.eszJ2B0a);
    }
}
