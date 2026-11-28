package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface XbU7b {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final boolean aXYSYCVY = false;
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
        public static final String eLbhX59K = Reflection.getOrCreateKotlinClass(XbU7b.class).getSimpleName();
        public static final Lazy zDWsfFRp = LazyKt.lazy(C0725MY3jR.INSTANCE);
        public static W7Cnq5 ivfTYNl = AAnYcst.eszJ2B0a;

        /* JADX INFO: renamed from: androidx.window.layout.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0725MY3jR extends Lambda implements Function0 {
            public static final C0725MY3jR INSTANCE = new C0725MY3jR();

            public C0725MY3jR() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final j55dy3h5.MY3jR invoke() {
                WindowLayoutComponent windowLayoutComponentQLLw0g;
                try {
                    ClassLoader classLoader = XbU7b.class.getClassLoader();
                    N1vNRFSd n1vNRFSd = classLoader != null ? new N1vNRFSd(classLoader, new androidx.window.core.LNd998w(classLoader)) : null;
                    if (n1vNRFSd == null || (windowLayoutComponentQLLw0g = n1vNRFSd.qLLw0g()) == null) {
                        return null;
                    }
                    onzsn1e4.MY3jR.C2146MY3jR c2146MY3jR = onzsn1e4.MY3jR.eszJ2B0a;
                    Intrinsics.checkNotNull(classLoader);
                    return c2146MY3jR.eszJ2B0a(windowLayoutComponentQLLw0g, new androidx.window.core.LNd998w(classLoader));
                } catch (Throwable unused) {
                    if (MY3jR.aXYSYCVY) {
                        String unused2 = MY3jR.eLbhX59K;
                    }
                    return null;
                }
            }
        }

        public final j55dy3h5.MY3jR eLbhX59K() {
            return (j55dy3h5.MY3jR) zDWsfFRp.getValue();
        }

        public final XbU7b zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            j55dy3h5.MY3jR mY3jRELbhX59K = eLbhX59K();
            if (mY3jRELbhX59K == null) {
                mY3jRELbhX59K = androidx.window.layout.adapter.sidecar.AAnYcst.eLbhX59K.eszJ2B0a(context);
            }
            return ivfTYNl.eszJ2B0a(new HicDZW(new VVpVRy(null, 1, 0 == true ? 1 : 0), mY3jRELbhX59K, androidx.window.RFQ3AA8.aXYSYCVY.eszJ2B0a()));
        }
    }

    static XbU7b eszJ2B0a(Context context) {
        return eszJ2B0a.zDWsfFRp(context);
    }

    kotlinx.coroutines.flow.HicDZW aXYSYCVY(Activity activity);
}
