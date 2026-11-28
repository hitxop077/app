package p470pb;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I {
    public static final Lazy eszJ2B0a = LazyKt.lazy(MY3jR.INSTANCE);
    public static final XR9Xco aXYSYCVY = new XR9Xco(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: renamed from: pb.AliKj1I$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2161MY3jR extends Lambda implements Function1 {
            public static final C2161MY3jR INSTANCE = new C2161MY3jR();

            /* JADX INFO: renamed from: pb.AliKj1I$MY3jR$MY3jR$AAnYcst */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function1 {
                public static final AAnYcst INSTANCE = new AAnYcst();

                public AAnYcst() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U080F.AAnYcst) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(U080F.AAnYcst alternativeParsing) {
                    Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                    VI3TfJlk.aXYSYCVY(alternativeParsing, 'T');
                }
            }

            /* JADX INFO: renamed from: pb.AliKj1I$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2162MY3jR extends Lambda implements Function1 {
                public static final C2162MY3jR INSTANCE = new C2162MY3jR();

                public C2162MY3jR() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U080F.AAnYcst) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(U080F.AAnYcst alternativeParsing) {
                    Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                    VI3TfJlk.aXYSYCVY(alternativeParsing, 't');
                }
            }

            public C2161MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U080F.AAnYcst) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(U080F.AAnYcst build) {
                Intrinsics.checkNotNullParameter(build, "$this$build");
                build.oyaOvpOs(IMpOqqn.aXYSYCVY());
                VI3TfJlk.eszJ2B0a(build, new Function1[]{C2162MY3jR.INSTANCE}, AAnYcst.INSTANCE);
                build.q1ORKN(GMtmhHQ.aXYSYCVY());
            }
        }

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PGzD6265 invoke() {
            return PGzD6265.aXYSYCVY.eszJ2B0a(C2161MY3jR.INSTANCE);
        }
    }

    public static final PGzD6265 aXYSYCVY() {
        return (PGzD6265) eszJ2B0a.getValue();
    }
}
