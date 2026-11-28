package Bu;

import Z9.Ncz6mJ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import zu.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class VI3TfJlk extends SuspendLambda implements Function2 {
    public final /* synthetic */ N5ObrQe ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = n5ObrQe;
    }

    public static final void ihueSqAL(N5ObrQe n5ObrQe) {
        N5ObrQe.ihueSqAL(n5ObrQe, "FETC");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VI3TfJlk(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VI3TfJlk(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x001e, B:9:0x0022, B:12:0x003f), top: B:18:0x0006 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (N5ObrQe.k5fMb4) {
                N5ObrQe.ihueSqAL(this.ihueSqAL, "INIT-ELSE");
            } else {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                if (Ncz6mJ.o2Yc6s8(vu.U080F.aXYSYCVY("", "app_protectt_ssl_pub_date").toString())) {
                    AL02fFI aL02fFI = N5ObrQe.hVQe;
                    if (aL02fFI != null) {
                        final N5ObrQe n5ObrQe = this.ihueSqAL;
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new zu.Bv3FS(aL02fFI, new Runnable() { // from class: Bu.U080F
                            @Override // java.lang.Runnable
                            public final void run() {
                                VI3TfJlk.ihueSqAL(n5ObrQe);
                            }
                        }, null, null), 2, null);
                    }
                } else {
                    N5ObrQe.ihueSqAL(this.ihueSqAL, "INIT-ELSE");
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            this.ihueSqAL.getClass();
            logUtil.error("AppProtecttInteractor", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
