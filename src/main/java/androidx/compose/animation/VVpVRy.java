package androidx.compose.animation;

import androidx.compose.animation.core.ROakya;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public final ROakya aXYSYCVY;
    public final FjjWA4N eLbhX59K;
    public final O0DWnU eszJ2B0a;
    public androidx.compose.animation.core.EY5bX ivfTYNl = SFMiYa.eszJ2B0a;
    public final FjjWA4N osx7Pl0E = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final FjjWA4N zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ fu36n3.HicDZW $currentBounds;
        final /* synthetic */ fu36n3.HicDZW $targetBounds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
            super(1);
            this.$targetBounds = hicDZW;
            this.$currentBounds = hicDZW2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Boolean) obj).booleanValue());
        }

        public final fu36n3.HicDZW invoke(boolean z10) {
            return z10 == ((Boolean) VVpVRy.this.dUI84().mTWLV()).booleanValue() ? this.$targetBounds : this.$currentBounds;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.animation.core.EY5bX invoke(ROakya.AAnYcst aAnYcst) {
            return VVpVRy.this.eLbhX59K();
        }
    }

    public VVpVRy(O0DWnU o0DWnU, ROakya rOakya, ROakya.MY3jR mY3jR, U080F u080f) {
        this.eszJ2B0a = o0DWnU;
        this.aXYSYCVY = rOakya;
        this.eLbhX59K = AWBQ0Hz.ivfTYNl(mY3jR, null, 2, null);
        this.zDWsfFRp = AWBQ0Hz.ivfTYNl(u080f, null, 2, null);
    }

    public final ROakya.MY3jR aXYSYCVY() {
        return (ROakya.MY3jR) this.eLbhX59K.getValue();
    }

    public final ROakya dUI84() {
        return this.aXYSYCVY;
    }

    public final androidx.compose.animation.core.EY5bX eLbhX59K() {
        return this.ivfTYNl;
    }

    public final void eszJ2B0a(fu36n3.HicDZW hicDZW, fu36n3.HicDZW hicDZW2) {
        if (this.eszJ2B0a.osx7Pl0E()) {
            if (zDWsfFRp() == null) {
                this.ivfTYNl = ivfTYNl().eszJ2B0a(hicDZW, hicDZW2);
            }
            qLLw0g(aXYSYCVY().eszJ2B0a(new MY3jR(), new AAnYcst(hicDZW2, hicDZW)));
        }
    }

    public final U080F ivfTYNl() {
        return (U080F) this.zDWsfFRp.getValue();
    }

    public final fu36n3.HicDZW oZ7qYn() {
        QwG7ExJ qwG7ExJZDWsfFRp;
        if (!this.eszJ2B0a.osx7Pl0E() || (qwG7ExJZDWsfFRp = zDWsfFRp()) == null) {
            return null;
        }
        return (fu36n3.HicDZW) qwG7ExJZDWsfFRp.getValue();
    }

    public final boolean osx7Pl0E() {
        return ((Boolean) this.aXYSYCVY.mTWLV()).booleanValue();
    }

    public final void q1ORKN(U080F u080f) {
        this.zDWsfFRp.setValue(u080f);
    }

    public final void qLLw0g(QwG7ExJ qwG7ExJ) {
        this.osx7Pl0E.setValue(qwG7ExJ);
    }

    public final boolean rjljd6i() {
        ROakya rOakyaQ1ORKN = this.aXYSYCVY;
        while (rOakyaQ1ORKN.q1ORKN() != null) {
            rOakyaQ1ORKN = rOakyaQ1ORKN.q1ORKN();
            Intrinsics.checkNotNull(rOakyaQ1ORKN);
        }
        return !Intrinsics.areEqual(rOakyaQ1ORKN.oZ7qYn(), rOakyaQ1ORKN.mTWLV());
    }

    public final void uTIfLNK0(ROakya.MY3jR mY3jR, U080F u080f) {
        if (!Intrinsics.areEqual(aXYSYCVY(), mY3jR)) {
            zPJpxWz(mY3jR);
            qLLw0g(null);
            this.ivfTYNl = SFMiYa.eszJ2B0a;
        }
        q1ORKN(u080f);
    }

    public final QwG7ExJ zDWsfFRp() {
        return (QwG7ExJ) this.osx7Pl0E.getValue();
    }

    public final void zPJpxWz(ROakya.MY3jR mY3jR) {
        this.eLbhX59K.setValue(mY3jR);
    }
}
