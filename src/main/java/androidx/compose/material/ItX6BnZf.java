package androidx.compose.material;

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
public final class ItX6BnZf {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public fxz8mb.LNd998w aXYSYCVY;
    public final LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        public final Float invoke(float f10) {
            return Float.valueOf(ItX6BnZf.this.osx7Pl0E().wsnPLH(AliKj1I.aXYSYCVY));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Function1<GMtmhHQ, Boolean> $confirmStateChange;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function1<? super GMtmhHQ, Boolean> function1) {
                super(1);
                this.$confirmStateChange = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final ItX6BnZf invoke(GMtmhHQ gMtmhHQ) {
                return new ItX6BnZf(gMtmhHQ, this.$confirmStateChange);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material.ItX6BnZf$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0441MY3jR extends Lambda implements Function2 {
            public static final C0441MY3jR INSTANCE = new C0441MY3jR();

            public C0441MY3jR() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final GMtmhHQ invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, ItX6BnZf itX6BnZf) {
                return itX6BnZf.zDWsfFRp();
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a(Function1 function1) {
            return androidx.compose.runtime.saveable.Lx1jI.eszJ2B0a(C0441MY3jR.INSTANCE, new AAnYcst(function1));
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(ItX6BnZf.this.osx7Pl0E().wsnPLH(AliKj1I.eLbhX59K));
        }
    }

    public ItX6BnZf(GMtmhHQ gMtmhHQ, Function1 function1) {
        this.eszJ2B0a = new LNd998w(gMtmhHQ, new AAnYcst(), new RFQ3AA8(), AliKj1I.zDWsfFRp, function1);
    }

    public final Object aXYSYCVY(Continuation continuation) {
        Object objDUI84 = androidx.compose.material.RFQ3AA8.dUI84(this.eszJ2B0a, GMtmhHQ.Closed, 0.0f, continuation, 2, null);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final float dUI84() {
        return this.eszJ2B0a.mK94T();
    }

    public final LNd998w eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean ivfTYNl() {
        return zDWsfFRp() == GMtmhHQ.Open;
    }

    public final void oZ7qYn(fxz8mb.LNd998w lNd998w) {
        this.aXYSYCVY = lNd998w;
    }

    public final fxz8mb.LNd998w osx7Pl0E() {
        fxz8mb.LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w != null) {
            return lNd998w;
        }
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }

    public final GMtmhHQ zDWsfFRp() {
        return (GMtmhHQ) this.eszJ2B0a.jAM6dcNA();
    }
}
