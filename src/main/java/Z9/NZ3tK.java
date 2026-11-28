package Z9;

import java.util.List;
import java.util.Objects;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NZ3tK extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NZ3tK(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NZ3tK(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new NZ3tK(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038 A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #1 {all -> 0x001c, blocks: (B:3:0x0006, B:8:0x0015, B:11:0x001f, B:13:0x0038, B:7:0x0011, B:5:0x000a), top: B:20:0x0006, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0038, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<String> listEmptyList;
        VAi7Yi vAi7YiAXYSYCVY;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            UWnL2i sig = LNd998w.eszJ2B0a;
            if (sig == null) {
                try {
                    listEmptyList = NativeInteractor.INSTANCE.rp7m();
                } catch (Throwable unused) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                sig = LNd998w.eszJ2B0a(listEmptyList);
                LNd998w.eszJ2B0a = sig;
                Intrinsics.checkNotNullParameter(sig, "sig");
                vAi7YiAXYSYCVY = LNd998w.aXYSYCVY(sig);
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                Objects.toString(vAi7YiAXYSYCVY);
                logUtil.getClass();
                if (vAi7YiAXYSYCVY.eszJ2B0a == DVE5E.STALE) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.ihueSqAL, "native_bridge || " + vAi7YiAXYSYCVY.aXYSYCVY);
                }
            } else {
                Intrinsics.checkNotNullParameter(sig, "sig");
                vAi7YiAXYSYCVY = LNd998w.aXYSYCVY(sig);
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                Objects.toString(vAi7YiAXYSYCVY);
                logUtil2.getClass();
                if (vAi7YiAXYSYCVY.eszJ2B0a == DVE5E.STALE) {
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.ihueSqAL, "native_bridge || " + vAi7YiAXYSYCVY.aXYSYCVY);
                }
            }
        } catch (Throwable th2) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil3, "ScanCore", th2.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
