package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends z6zhp7pd.GU39Hcg.XbU7b {
        public final /* synthetic */ Kuh1mAB7 aXYSYCVY;
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public MY3jR(kotlinx.coroutines.SFMiYa sFMiYa, Kuh1mAB7 kuh1mAB7) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = kuh1mAB7;
        }

        @Override // z6zhp7pd.GU39Hcg.XbU7b
        public void dUI84(Typeface typeface) {
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(typeface));
        }

        @Override // z6zhp7pd.GU39Hcg.XbU7b
        public void osx7Pl0E(int i10) {
            this.eszJ2B0a.osx7Pl0E(new IllegalStateException("Unable to load font " + this.aXYSYCVY + " (reason=" + i10 + ')'));
        }
    }

    public static final Typeface eLbhX59K(Kuh1mAB7 kuh1mAB7, Context context) {
        Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context, kuh1mAB7.zDWsfFRp());
        Intrinsics.checkNotNull(typefaceOZ7qYn);
        return typefaceOZ7qYn;
    }

    public static final Object zDWsfFRp(Kuh1mAB7 kuh1mAB7, Context context, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        z6zhp7pd.GU39Hcg.zPJpxWz(context, kuh1mAB7.zDWsfFRp(), new MY3jR(vI3TfJlk, kuh1mAB7), null);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
