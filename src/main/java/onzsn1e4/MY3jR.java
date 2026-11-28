package onzsn1e4;

import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR implements j55dy3h5.MY3jR {
    public static final C2146MY3jR eszJ2B0a = new C2146MY3jR(null);

    /* JADX INFO: renamed from: onzsn1e4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2146MY3jR {
        public /* synthetic */ C2146MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j55dy3h5.MY3jR eszJ2B0a(WindowLayoutComponent component, androidx.window.core.LNd998w adapter) {
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            int iEszJ2B0a = androidx.window.core.N1vNRFSd.eszJ2B0a.eszJ2B0a();
            if (iEszJ2B0a >= 6) {
                return new XbU7b(component, adapter);
            }
            if (iEszJ2B0a >= 2) {
                return new N1vNRFSd(component, adapter);
            }
            return iEszJ2B0a == 1 ? new LNd998w(component, adapter) : new RFQ3AA8();
        }

        public C2146MY3jR() {
        }
    }
}
