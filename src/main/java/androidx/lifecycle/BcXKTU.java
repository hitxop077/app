package androidx.lifecycle;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BcXKTU {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public final /* synthetic */ RFQ3AA8 gmzPK;
        public final /* synthetic */ kotlinx.coroutines.UjGBKKw njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Runnable {
            public final /* synthetic */ VI3TfJlk njNibPNp;
            public final /* synthetic */ RFQ3AA8 vo5p9AUA;

            public MY3jR(VI3TfJlk vI3TfJlk, RFQ3AA8 rfq3aa8) {
                this.njNibPNp = vI3TfJlk;
                this.vo5p9AUA = rfq3aa8;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.zDWsfFRp(this.vo5p9AUA);
            }
        }

        public AAnYcst(kotlinx.coroutines.UjGBKKw ujGBKKw, VI3TfJlk vI3TfJlk, RFQ3AA8 rfq3aa8) {
            this.njNibPNp = ujGBKKw;
            this.vo5p9AUA = vI3TfJlk;
            this.gmzPK = rfq3aa8;
        }

        public final void eszJ2B0a(Throwable th2) {
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.njNibPNp;
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
            if (ujGBKKw.n84TFkA9(emptyCoroutineContext)) {
                this.njNibPNp.jAM6dcNA(emptyCoroutineContext, new MY3jR(this.vo5p9AUA, this.gmzPK));
            } else {
                this.vo5p9AUA.zDWsfFRp(this.gmzPK);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Runnable {
        public final /* synthetic */ VI3TfJlk njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        public MY3jR(VI3TfJlk vI3TfJlk, RFQ3AA8 rfq3aa8) {
            this.njNibPNp = vI3TfJlk;
            this.vo5p9AUA = rfq3aa8;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.eszJ2B0a(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements XR9Xco {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa gmzPK;
        public final /* synthetic */ VI3TfJlk.AAnYcst njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;
        public final /* synthetic */ Function0 zYD7SXW6;

        public RFQ3AA8(VI3TfJlk.AAnYcst aAnYcst, VI3TfJlk vI3TfJlk, kotlinx.coroutines.SFMiYa sFMiYa, Function0 function0) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = vI3TfJlk;
            this.gmzPK = sFMiYa;
            this.zYD7SXW6 = function0;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != VI3TfJlk.MY3jR.Companion.zDWsfFRp(this.njNibPNp)) {
                if (event == VI3TfJlk.MY3jR.ON_DESTROY) {
                    this.vo5p9AUA.zDWsfFRp(this);
                    kotlinx.coroutines.SFMiYa sFMiYa = this.gmzPK;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new JmXmcSi())));
                    return;
                }
                return;
            }
            this.vo5p9AUA.zDWsfFRp(this);
            kotlinx.coroutines.SFMiYa sFMiYa2 = this.gmzPK;
            Function0 function0 = this.zYD7SXW6;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(function0.invoke());
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            sFMiYa2.resumeWith(objM429constructorimpl);
        }
    }

    public static final Object eszJ2B0a(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, boolean z10, kotlinx.coroutines.UjGBKKw ujGBKKw, Function0 function0, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk2 = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk2.z3luKc();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(aAnYcst, vI3TfJlk, vI3TfJlk2, function0);
        if (z10) {
            ujGBKKw.jAM6dcNA(EmptyCoroutineContext.INSTANCE, new MY3jR(vI3TfJlk, rfq3aa8));
        } else {
            vI3TfJlk.eszJ2B0a(rfq3aa8);
        }
        vI3TfJlk2.wtGiK9b(new AAnYcst(ujGBKKw, vI3TfJlk, rfq3aa8));
        Object objSMxPLer = vI3TfJlk2.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
