package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.U080F$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0369MY3jR extends Lambda implements Function1 {
            public static final C0369MY3jR INSTANCE = new C0369MY3jR();

            public C0369MY3jR() {
                super(1);
            }

            public final Void invoke(int i10) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        }

        Function1 getKey();

        default Function1 getType() {
            return C0369MY3jR.INSTANCE;
        }
    }

    public abstract LNd998w q1ORKN();

    public final Object qLLw0g(int i10) {
        LNd998w.MY3jR mY3jR = q1ORKN().get(i10);
        return ((MY3jR) mY3jR.eLbhX59K()).getType().invoke(Integer.valueOf(i10 - mY3jR.aXYSYCVY()));
    }

    public final int uTIfLNK0() {
        return q1ORKN().aXYSYCVY();
    }

    public final Object uYRSwDm(int i10) {
        Object objInvoke;
        LNd998w.MY3jR mY3jR = q1ORKN().get(i10);
        int iAXYSYCVY = i10 - mY3jR.aXYSYCVY();
        Function1 key = ((MY3jR) mY3jR.eLbhX59K()).getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(iAXYSYCVY))) == null) ? O0DWnU.eszJ2B0a(i10) : objInvoke;
    }
}
