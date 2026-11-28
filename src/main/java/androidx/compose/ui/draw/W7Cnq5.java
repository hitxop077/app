package androidx.compose.ui.draw;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements fxz8mb.LNd998w {
    public androidx.compose.ui.graphics.drawscope.RFQ3AA8 gmzPK;
    public LNd998w njNibPNp = SFMiYa.njNibPNp;
    public Bv3FS vo5p9AUA;
    public Function0 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.XbU7b, Unit> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super androidx.compose.ui.graphics.drawscope.XbU7b, Unit> function1) {
            super(1);
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            this.$block.invoke(rfq3aa8);
            rfq3aa8.rD35B();
        }
    }

    public final void bsO5Vo(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        this.gmzPK = rfq3aa8;
    }

    public final void eImdmIyv(Bv3FS bv3FS) {
        this.vo5p9AUA = bv3FS;
    }

    public final long eszJ2B0a() {
        return this.njNibPNp.eszJ2B0a();
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.njNibPNp.getDensity().getDensity();
    }

    public final fxz8mb.AXWzg4r getLayoutDirection() {
        return this.njNibPNp.getLayoutDirection();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.njNibPNp.getDensity().hdY4U1I();
    }

    public final Bv3FS jAM6dcNA(Function1 function1) {
        Bv3FS bv3FS = new Bv3FS(function1);
        this.vo5p9AUA = bv3FS;
        return bv3FS;
    }

    public final Bv3FS osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public final void oyaOvpOs(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    public final void wtGiK9b(Function0 function0) {
        this.zYD7SXW6 = function0;
    }

    public final Bv3FS yxejkub(Function1 function1) {
        return jAM6dcNA(new MY3jR(function1));
    }
}
