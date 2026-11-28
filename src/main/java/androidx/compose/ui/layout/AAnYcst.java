package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk(MY3jR.INSTANCE);
    public static final VI3TfJlk aXYSYCVY = new VI3TfJlk(C0516AAnYcst.INSTANCE);

    /* JADX INFO: renamed from: androidx.compose.ui.layout.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0516AAnYcst extends FunctionReferenceImpl implements Function2 {
        public static final C0516AAnYcst INSTANCE = new C0516AAnYcst();

        public C0516AAnYcst() {
            super(2, MathKt.class, "max", "max(II)I", 1);
        }

        public final Integer invoke(int i10, int i11) {
            return Integer.valueOf(Math.max(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer invoke(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
        }
    }

    public static final VI3TfJlk aXYSYCVY() {
        return aXYSYCVY;
    }

    public static final int eLbhX59K(androidx.compose.ui.layout.MY3jR mY3jR, int i10, int i11) {
        return ((Number) mY3jR.eszJ2B0a().invoke(Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
    }

    public static final VI3TfJlk eszJ2B0a() {
        return eszJ2B0a;
    }
}
