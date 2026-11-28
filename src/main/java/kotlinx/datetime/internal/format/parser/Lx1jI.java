package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Lx1jI {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object aXYSYCVY(int i10) {
            return Lx1jI.aXYSYCVY(Integer.valueOf(i10));
        }

        public final Object eszJ2B0a(int i10, Function0 message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return Lx1jI.aXYSYCVY(new HicDZW(i10, message));
        }

        public MY3jR() {
        }
    }

    public static Object aXYSYCVY(Object obj) {
        return obj;
    }
}
