package androidx.compose.animation;

import androidx.compose.animation.core.FjjWA4N;
import androidx.compose.animation.core.Wg91SLQ;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {
    public static final Function1 eszJ2B0a = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.graphics.colorspace.RFQ3AA8 $colorSpace;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
                super(1);
                this.$colorSpace = rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return ANa7XE.rjljd6i(m13invokevNxB06k((androidx.compose.animation.core.VI3TfJlk) obj));
            }

            /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
            public final long m13invokevNxB06k(androidx.compose.animation.core.VI3TfJlk vI3TfJlk) {
                float fDUI84 = vI3TfJlk.dUI84();
                if (fDUI84 < 0.0f) {
                    fDUI84 = 0.0f;
                }
                if (fDUI84 > 1.0f) {
                    fDUI84 = 1.0f;
                }
                float fOZ7qYn = vI3TfJlk.oZ7qYn();
                if (fOZ7qYn < -0.5f) {
                    fOZ7qYn = -0.5f;
                }
                if (fOZ7qYn > 0.5f) {
                    fOZ7qYn = 0.5f;
                }
                float fRjljd6i = vI3TfJlk.rjljd6i();
                float f10 = fRjljd6i >= -0.5f ? fRjljd6i : -0.5f;
                float f11 = f10 <= 0.5f ? f10 : 0.5f;
                float fOsx7Pl0E = vI3TfJlk.osx7Pl0E();
                float f12 = fOsx7Pl0E >= 0.0f ? fOsx7Pl0E : 0.0f;
                return ANa7XE.qLLw0g(IvVqPzQ.eszJ2B0a(fDUI84, fOZ7qYn, f11, f12 <= 1.0f ? f12 : 1.0f, androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.oyaOvpOs()), this.$colorSpace);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.animation.Gyx10a$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0307MY3jR extends Lambda implements Function1 {
            public static final C0307MY3jR INSTANCE = new C0307MY3jR();

            public C0307MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m14invoke8_81llA(((ANa7XE) obj).sMxPLer());
            }

            /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
            public final androidx.compose.animation.core.VI3TfJlk m14invoke8_81llA(long j10) {
                long jQLLw0g = ANa7XE.qLLw0g(j10, androidx.compose.ui.graphics.colorspace.W7Cnq5.eszJ2B0a.oyaOvpOs());
                return new androidx.compose.animation.core.VI3TfJlk(ANa7XE.mTWLV(jQLLw0g), ANa7XE.oyaOvpOs(jQLLw0g), ANa7XE.rtsRj(jQLLw0g), ANa7XE.rJCQt16(jQLLw0g));
            }
        }

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Wg91SLQ invoke(androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
            return FjjWA4N.eszJ2B0a(C0307MY3jR.INSTANCE, new AAnYcst(rfq3aa8));
        }
    }

    public static final Function1 eszJ2B0a(ANa7XE.MY3jR mY3jR) {
        return eszJ2B0a;
    }
}
