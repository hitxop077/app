package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Db8eU7XV {
    public final Object eszJ2B0a = new Object();
    public List aXYSYCVY = new ArrayList();
    public List eLbhX59K = new ArrayList();
    public boolean zDWsfFRp = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ kotlinx.coroutines.SFMiYa $co;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.SFMiYa sFMiYa) {
            super(1);
            this.$co = sFMiYa;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            Object obj = Db8eU7XV.this.eszJ2B0a;
            Db8eU7XV db8eU7XV = Db8eU7XV.this;
            kotlinx.coroutines.SFMiYa sFMiYa = this.$co;
            synchronized (obj) {
                db8eU7XV.aXYSYCVY.remove(sFMiYa);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final Object eLbhX59K(Continuation continuation) throws Throwable {
        if (ivfTYNl()) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        synchronized (this.eszJ2B0a) {
            this.aXYSYCVY.add(vI3TfJlk);
        }
        vI3TfJlk.wtGiK9b(new MY3jR(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final boolean ivfTYNl() {
        boolean z10;
        synchronized (this.eszJ2B0a) {
            z10 = this.zDWsfFRp;
        }
        return z10;
    }

    public final void osx7Pl0E() {
        synchronized (this.eszJ2B0a) {
            try {
                if (ivfTYNl()) {
                    return;
                }
                List list = this.aXYSYCVY;
                this.aXYSYCVY = this.eLbhX59K;
                this.eLbhX59K = list;
                this.zDWsfFRp = true;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Continuation continuation = (Continuation) list.get(i10);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                }
                list.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zDWsfFRp() {
        synchronized (this.eszJ2B0a) {
            this.zDWsfFRp = false;
            Unit unit = Unit.INSTANCE;
        }
    }
}
