package androidx.compose.ui.scrollcapture;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.layout.XR9Xco;
import androidx.compose.ui.semantics.VI3TfJlk;
import fxz8mb.Gyx10a;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements LNd998w.MY3jR {
    public final FjjWA4N eszJ2B0a = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Comparable<?> invoke(VVpVRy vVpVRy) {
            return Integer.valueOf(vVpVRy.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends AdaptedFunctionReference implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, androidx.compose.runtime.collection.AAnYcst.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((VVpVRy) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(VVpVRy vVpVRy) {
            ((androidx.compose.runtime.collection.AAnYcst) this.receiver).eLbhX59K(vVpVRy);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Comparable<?> invoke(VVpVRy vVpVRy) {
            return Integer.valueOf(vVpVRy.zDWsfFRp().ivfTYNl());
        }
    }

    @Override // androidx.compose.ui.scrollcapture.LNd998w.MY3jR
    public void aXYSYCVY() {
        ivfTYNl(true);
    }

    public final boolean eLbhX59K() {
        return ((Boolean) this.eszJ2B0a.getValue()).booleanValue();
    }

    @Override // androidx.compose.ui.scrollcapture.LNd998w.MY3jR
    public void eszJ2B0a() {
        ivfTYNl(false);
    }

    public final void ivfTYNl(boolean z10) {
        this.eszJ2B0a.setValue(Boolean.valueOf(z10));
    }

    public final void zDWsfFRp(View view, VI3TfJlk vI3TfJlk, CoroutineContext coroutineContext, Consumer<ScrollCaptureTarget> consumer) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = new androidx.compose.runtime.collection.AAnYcst(new VVpVRy[16], 0);
        SFMiYa.osx7Pl0E(vI3TfJlk.eszJ2B0a(), 0, new MY3jR(aAnYcst), 2, null);
        aAnYcst.ceTXybVl(ComparisonsKt.compareBy(AAnYcst.INSTANCE, RFQ3AA8.INSTANCE));
        VVpVRy vVpVRy = (VVpVRy) (aAnYcst.c1pvtY() ? null : aAnYcst.oyaOvpOs()[aAnYcst.bsO5Vo() - 1]);
        if (vVpVRy == null) {
            return;
        }
        LNd998w lNd998w = new LNd998w(vVpVRy.eLbhX59K(), vVpVRy.zDWsfFRp(), YcaGN.eszJ2B0a(coroutineContext), this);
        fu36n3.HicDZW hicDZWAXYSYCVY = XR9Xco.aXYSYCVY(vVpVRy.eszJ2B0a());
        long jZPJpxWz = vVpVRy.zDWsfFRp().zPJpxWz();
        ScrollCaptureTarget scrollCaptureTargetEszJ2B0a = Lx1jI.eszJ2B0a(view, TeLT1.aXYSYCVY(Gyx10a.aXYSYCVY(hicDZWAXYSYCVY)), new Point(fxz8mb.SFMiYa.zPJpxWz(jZPJpxWz), fxz8mb.SFMiYa.qLLw0g(jZPJpxWz)), HicDZW.eszJ2B0a(lNd998w));
        scrollCaptureTargetEszJ2B0a.setScrollBounds(TeLT1.aXYSYCVY(vVpVRy.zDWsfFRp()));
        consumer.accept(scrollCaptureTargetEszJ2B0a);
    }
}
