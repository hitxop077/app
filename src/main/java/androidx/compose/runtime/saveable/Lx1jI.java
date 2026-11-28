package androidx.compose.runtime.saveable;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final JQAVH eszJ2B0a = eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ Function1 aXYSYCVY;
        public final /* synthetic */ Function2 eszJ2B0a;

        public RFQ3AA8(Function2 function2, Function1 function1) {
            this.eszJ2B0a = function2;
            this.aXYSYCVY = function1;
        }

        @Override // androidx.compose.runtime.saveable.JQAVH
        public Object aXYSYCVY(Object obj) {
            return this.aXYSYCVY.invoke(obj);
        }

        @Override // androidx.compose.runtime.saveable.JQAVH
        public Object eszJ2B0a(Bv3FS bv3FS, Object obj) {
            return this.eszJ2B0a.invoke(bv3FS, obj);
        }
    }

    public static final JQAVH aXYSYCVY() {
        JQAVH jqavh = eszJ2B0a;
        Intrinsics.checkNotNull(jqavh, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return jqavh;
    }

    public static final JQAVH eszJ2B0a(Function2 function2, Function1 function1) {
        return new RFQ3AA8(function2, function1);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Bv3FS bv3FS, Object obj) {
            return obj;
        }
    }
}
