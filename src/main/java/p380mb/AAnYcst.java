package p380mb;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: mb.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C1561AAnYcst implements Function1 {
        public final /* synthetic */ a4dh7ol.AAnYcst njNibPNp;

        public C1561AAnYcst(a4dh7ol.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.eszJ2B0a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements OnCompleteListener {
        public final /* synthetic */ SFMiYa njNibPNp;

        public MY3jR(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task task) {
            Exception excUTIfLNK0 = task.uTIfLNK0();
            if (excUTIfLNK0 != null) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(excUTIfLNK0)));
            } else {
                if (task.mTWLV()) {
                    SFMiYa.MY3jR.eszJ2B0a(this.njNibPNp, null, 1, null);
                    return;
                }
                SFMiYa sFMiYa2 = this.njNibPNp;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(task.uYRSwDm()));
            }
        }
    }

    public static final Object aXYSYCVY(Task task, a4dh7ol.AAnYcst aAnYcst, Continuation continuation) throws Exception {
        if (!task.rJCQt16()) {
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            task.eLbhX59K(p380mb.MY3jR.njNibPNp, new MY3jR(vI3TfJlk));
            if (aAnYcst != null) {
                vI3TfJlk.wtGiK9b(new C1561AAnYcst(aAnYcst));
            }
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        }
        Exception excUTIfLNK0 = task.uTIfLNK0();
        if (excUTIfLNK0 != null) {
            throw excUTIfLNK0;
        }
        if (!task.mTWLV()) {
            return task.uYRSwDm();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static final Object eszJ2B0a(Task task, Continuation continuation) {
        return aXYSYCVY(task, null, continuation);
    }
}
