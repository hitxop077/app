package androidx.compose.material3;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VaiTyLF {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final boolean aXYSYCVY;
    public androidx.compose.material3.internal.LNd998w eLbhX59K;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Function1<ROakya, Boolean> $confirmValueChange;
            final /* synthetic */ fxz8mb.LNd998w $density;
            final /* synthetic */ boolean $skipHiddenState;
            final /* synthetic */ boolean $skipPartiallyExpanded;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(boolean z10, fxz8mb.LNd998w lNd998w, Function1<? super ROakya, Boolean> function1, boolean z11) {
                super(1);
                this.$skipPartiallyExpanded = z10;
                this.$density = lNd998w;
                this.$confirmValueChange = function1;
                this.$skipHiddenState = z11;
            }

            @Override // kotlin.jvm.functions.Function1
            public final VaiTyLF invoke(ROakya rOakya) {
                return new VaiTyLF(this.$skipPartiallyExpanded, this.$density, rOakya, this.$confirmValueChange, this.$skipHiddenState);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material3.VaiTyLF$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0475MY3jR extends Lambda implements Function2 {
            public static final C0475MY3jR INSTANCE = new C0475MY3jR();

            public C0475MY3jR() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final ROakya invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, VaiTyLF vaiTyLF) {
                return vaiTyLF.ivfTYNl();
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a(boolean z10, Function1 function1, fxz8mb.LNd998w lNd998w, boolean z11) {
            return androidx.compose.runtime.saveable.Lx1jI.eszJ2B0a(C0475MY3jR.INSTANCE, new AAnYcst(z10, lNd998w, function1, z11));
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ fxz8mb.LNd998w $density;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(fxz8mb.LNd998w lNd998w) {
            super(0);
            this.$density = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(this.$density.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(125)));
        }
    }

    public VaiTyLF(boolean z10, fxz8mb.LNd998w lNd998w, ROakya rOakya, Function1 function1, boolean z11) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        if (z10 && rOakya == ROakya.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z11 && rOakya == ROakya.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.eLbhX59K = new androidx.compose.material3.internal.LNd998w(rOakya, new AAnYcst(lNd998w), new RFQ3AA8(lNd998w), PNhZ1c.aXYSYCVY, function1);
    }

    public static /* synthetic */ Object aXYSYCVY(VaiTyLF vaiTyLF, ROakya rOakya, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = vaiTyLF.eLbhX59K.bsO5Vo();
        }
        return vaiTyLF.eszJ2B0a(rOakya, f10, continuation);
    }

    public final boolean dUI84() {
        return this.eLbhX59K.yxejkub().eLbhX59K(ROakya.PartiallyExpanded);
    }

    public final Object eLbhX59K(Continuation continuation) {
        Object objIvfTYNl = androidx.compose.material3.internal.RFQ3AA8.ivfTYNl(this.eLbhX59K, ROakya.Expanded, 0.0f, continuation, 2, null);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    public final Object eszJ2B0a(ROakya rOakya, float f10, Continuation continuation) throws Throwable {
        Object objZDWsfFRp = androidx.compose.material3.internal.RFQ3AA8.zDWsfFRp(this.eLbhX59K, rOakya, f10, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final ROakya ivfTYNl() {
        return (ROakya) this.eLbhX59K.rtsRj();
    }

    public final boolean oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K.yxejkub().eLbhX59K(ROakya.Expanded);
    }

    public final Object q1ORKN(Continuation continuation) {
        if (this.eszJ2B0a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object objAXYSYCVY = aXYSYCVY(this, ROakya.PartiallyExpanded, 0.0f, continuation, 2, null);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    public final boolean qLLw0g() {
        return this.eLbhX59K.rtsRj() != ROakya.Hidden;
    }

    public final ROakya rjljd6i() {
        return (ROakya) this.eLbhX59K.c1pvtY();
    }

    public final float uTIfLNK0() {
        return this.eLbhX59K.eTQUrp();
    }

    public final Object uYRSwDm(float f10, Continuation continuation) throws Throwable {
        Object objZ3luKc = this.eLbhX59K.z3luKc(f10, continuation);
        return objZ3luKc == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZ3luKc : Unit.INSTANCE;
    }

    public final Object yxejkub(Continuation continuation) {
        Object objAXYSYCVY = aXYSYCVY(this, dUI84() ? ROakya.PartiallyExpanded : ROakya.Expanded, 0.0f, continuation, 2, null);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    public final androidx.compose.material3.internal.LNd998w zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final Object zPJpxWz(Continuation continuation) {
        if (this.aXYSYCVY) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Object objAXYSYCVY = aXYSYCVY(this, ROakya.Hidden, 0.0f, continuation, 2, null);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ fxz8mb.LNd998w $density;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(fxz8mb.LNd998w lNd998w) {
            super(1);
            this.$density = lNd998w;
        }

        public final Float invoke(float f10) {
            return Float.valueOf(this.$density.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(56)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }
}
