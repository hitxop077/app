package p470pb;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p440ob.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class IMpOqqn {
    public static final Lazy eszJ2B0a = LazyKt.lazy(MY3jR.INSTANCE);
    public static final Lazy aXYSYCVY = LazyKt.lazy(AAnYcst.INSTANCE);
    public static final Jg4Z0Io9 eLbhX59K = new Jg4Z0Io9(null, null, null, null, 15, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U080F.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(U080F.MY3jR build) {
                Intrinsics.checkNotNullParameter(build, "$this$build");
                U080F.MY3jR.C2181MY3jR.eLbhX59K(build, null, 1, null);
                U080F.MY3jR.C2181MY3jR.aXYSYCVY(build, null, 1, null);
                U080F.MY3jR.C2181MY3jR.eszJ2B0a(build, null, 1, null);
            }
        }

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SFMiYa invoke() {
            return RkdvoZ.aXYSYCVY.eszJ2B0a(MY3jR.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: renamed from: pb.IMpOqqn$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2175MY3jR extends Lambda implements Function1 {
            public static final C2175MY3jR INSTANCE = new C2175MY3jR();

            public C2175MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U080F.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(U080F.MY3jR build) {
                Intrinsics.checkNotNullParameter(build, "$this$build");
                U080F.MY3jR.C2181MY3jR.eLbhX59K(build, null, 1, null);
                VI3TfJlk.aXYSYCVY(build, '-');
                U080F.MY3jR.C2181MY3jR.aXYSYCVY(build, null, 1, null);
                VI3TfJlk.aXYSYCVY(build, '-');
                U080F.MY3jR.C2181MY3jR.eszJ2B0a(build, null, 1, null);
            }
        }

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SFMiYa invoke() {
            return RkdvoZ.aXYSYCVY.eszJ2B0a(C2175MY3jR.INSTANCE);
        }
    }

    public static final SFMiYa aXYSYCVY() {
        return (SFMiYa) eszJ2B0a.getValue();
    }

    public static final SFMiYa eLbhX59K() {
        return (SFMiYa) aXYSYCVY.getValue();
    }

    public static final Object zDWsfFRp(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj != null) {
            return obj;
        }
        throw new RFQ3AA8(pdEt.ACWwcHUfmLw + name + " from the given input: the field " + name + " is missing");
    }
}
