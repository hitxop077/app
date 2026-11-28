package p269io.ktor.utils.io;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AjKBk;
import kotlinx.coroutines.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F {
    public final Throwable eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1, Gyx10a.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Gyx10a invoke(Throwable th2) {
            return new Gyx10a(th2);
        }
    }

    public U080F(Throwable th2) {
        this.eszJ2B0a = th2;
    }

    public static /* synthetic */ Throwable eLbhX59K(U080F u080f, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = MY3jR.INSTANCE;
        }
        return u080f.aXYSYCVY(function1);
    }

    public final Throwable aXYSYCVY(Function1 wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Object obj = this.eszJ2B0a;
        if (obj == null) {
            return null;
        }
        if (obj instanceof ZKBAd) {
            return ((ZKBAd) obj).createCopy();
        }
        return obj instanceof CancellationException ? AjKBk.eszJ2B0a(((CancellationException) obj).getMessage(), this.eszJ2B0a) : (Throwable) wrap.invoke(obj);
    }

    public final Unit eszJ2B0a(Function1 wrap) throws Throwable {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Throwable thAXYSYCVY = aXYSYCVY(wrap);
        if (thAXYSYCVY == null) {
            return null;
        }
        throw thAXYSYCVY;
    }
}
