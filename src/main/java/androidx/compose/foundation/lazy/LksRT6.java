package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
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

    static /* synthetic */ void ivfTYNl(LksRT6 lksRT6, int i10, Function1 function1, Function1 function2, Function4 function4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: items");
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            function2 = MY3jR.INSTANCE;
        }
        lksRT6.rjljd6i(i10, function1, function2, function4);
    }

    static /* synthetic */ void osx7Pl0E(LksRT6 lksRT6, Object obj, Object obj2, Function3 function3, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        lksRT6.eszJ2B0a(obj, obj2, function3);
    }

    static /* synthetic */ void zDWsfFRp(LksRT6 lksRT6, Object obj, Object obj2, Function3 function3, int i10, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stickyHeader");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        if ((i10 & 2) != 0) {
            obj2 = null;
        }
        lksRT6.zPJpxWz(obj, obj2, function3);
    }

    void eszJ2B0a(Object obj, Object obj2, Function3 function3);

    void rjljd6i(int i10, Function1 function1, Function1 function2, Function4 function4);

    void zPJpxWz(Object obj, Object obj2, Function3 function3);
}
