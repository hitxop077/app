package Q6;

import androidx.camera.view.PreviewView;
import androidx.lifecycle.RNKsLmd;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public final /* synthetic */ PreviewView njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public AAnYcst(PreviewView previewView, SFMiYa sFMiYa) {
            this.njNibPNp = previewView;
            this.vo5p9AUA = sFMiYa;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(PreviewView.XbU7b state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (XbU7b.eLbhX59K(this.vo5p9AUA, state)) {
                this.njNibPNp.getPreviewStreamState().removeObserver(this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public final /* synthetic */ PreviewView njNibPNp;
        public final /* synthetic */ AAnYcst vo5p9AUA;

        public MY3jR(PreviewView previewView, AAnYcst aAnYcst) {
            this.njNibPNp = previewView;
            this.vo5p9AUA = aAnYcst;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.getPreviewStreamState().removeObserver(this.vo5p9AUA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    public static final Object aXYSYCVY(PreviewView previewView, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (!eLbhX59K(vI3TfJlk, (PreviewView.XbU7b) previewView.getPreviewStreamState().getValue())) {
            AAnYcst aAnYcst = new AAnYcst(previewView, vI3TfJlk);
            previewView.getPreviewStreamState().observeForever(aAnYcst);
            vI3TfJlk.wtGiK9b(new MY3jR(previewView, aAnYcst));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public static final boolean eLbhX59K(SFMiYa sFMiYa, PreviewView.XbU7b xbU7b) {
        if (xbU7b != PreviewView.XbU7b.STREAMING) {
            return false;
        }
        if (sFMiYa.yxejkub()) {
            return true;
        }
        Result.Companion companion = Result.INSTANCE;
        sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        return true;
    }
}
