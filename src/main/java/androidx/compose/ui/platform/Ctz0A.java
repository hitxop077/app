package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Ctz0A {
    public static boolean aXYSYCVY;
    public static final Function1 eszJ2B0a = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
        }
    }

    public static final boolean aXYSYCVY() {
        return aXYSYCVY;
    }

    public static final Function1 eszJ2B0a() {
        return eszJ2B0a;
    }
}
