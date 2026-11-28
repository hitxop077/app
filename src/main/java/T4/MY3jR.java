package T4;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface MY3jR extends p134eb.MY3jR {
    public static final C0188MY3jR eszJ2B0a = C0188MY3jR.aXYSYCVY;

    /* JADX INFO: renamed from: T4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0188MY3jR implements MY3jR {
        public static final /* synthetic */ C0188MY3jR aXYSYCVY = new C0188MY3jR();

        @Override // p134eb.MY3jR
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Application get() {
            Application applicationAXYSYCVY = FtRxP0tp.aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(applicationAXYSYCVY, "getApplication(...)");
            return applicationAXYSYCVY;
        }
    }
}
