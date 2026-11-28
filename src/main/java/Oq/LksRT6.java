package Oq;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface LksRT6 {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;
    public static final LksRT6 aXYSYCVY = new MY3jR.C0150MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        /* JADX INFO: renamed from: Oq.LksRT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0150MY3jR implements LksRT6 {
            @Override // Oq.LksRT6
            public boolean aXYSYCVY(int i10, List requestHeaders) {
                Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // Oq.LksRT6
            public boolean eLbhX59K(int i10, List responseHeaders, boolean z10) {
                Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // Oq.LksRT6
            public boolean eszJ2B0a(int i10, p090cr.W7Cnq5 source, int i11, boolean z10) {
                Intrinsics.checkNotNullParameter(source, "source");
                source.skip(i11);
                return true;
            }

            @Override // Oq.LksRT6
            public void zDWsfFRp(int i10, AAnYcst errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }
        }
    }

    boolean aXYSYCVY(int i10, List list);

    boolean eLbhX59K(int i10, List list, boolean z10);

    boolean eszJ2B0a(int i10, p090cr.W7Cnq5 w7Cnq5, int i11, boolean z10);

    void zDWsfFRp(int i10, AAnYcst aAnYcst);
}
