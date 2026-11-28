package Z9;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PmBelf extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ boolean yDLVZ;
    public final /* synthetic */ boolean zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PmBelf(boolean z10, boolean z11, Continuation continuation) {
        super(2, continuation);
        this.zhrt = z10;
        this.yDLVZ = z11;
    }

    public static final void ihueSqAL(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PmBelf(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new PmBelf(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            long j10 = ANa7XE.sMxPLer;
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (this.zhrt) {
                if (!ANa7XE.bsO5Vo) {
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNullParameter("", "devInfo");
                if (!Intrinsics.areEqual("", p497q7.SFMiYa.SMS_CONSENT_LIST_V2)) {
                    vu.U080F.uTIfLNK0("", "app_protectt_Device_Info");
                }
            }
            String string = vu.U080F.aXYSYCVY("", "app_protectt_Device_Info").toString();
            if (string == null || string.length() == 0) {
                NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                if (nativeInteractor.getIntegrityAESKey().length() == 0 && nativeInteractor.getIntegrityRsaKey().length() == 0) {
                    tf9n8a5.Ctz0A.eszJ2B0a();
                }
                if (N5ObrQe.uNh1.length() <= 0 || (!(this.zhrt || this.yDLVZ || N5ObrQe.hqct5) || N5ObrQe.vmuH >= 3 || N5ObrQe.cCFdJ)) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                    logUtil.getClass();
                } else {
                    long j11 = Long.parseLong(N5ObrQe.uNh1);
                    String strR1Qlf = ANa7XE.r1Qlf();
                    IntegrityManager integrityManagerCreate = IntegrityManagerFactory.create(NVYHbAY.yDLVZ());
                    Intrinsics.checkNotNullExpressionValue(integrityManagerCreate, "create(...)");
                    Task<IntegrityTokenResponse> taskRequestIntegrityToken = integrityManagerCreate.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(j11).setNonce(strR1Qlf).build());
                    final PEHS84h pEHS84h = PEHS84h.ihueSqAL;
                    taskRequestIntegrityToken.oZ7qYn(new OnSuccessListener() { // from class: Z9.EqoNERY
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj2) {
                            PmBelf.ihueSqAL(pEHS84h, obj2);
                        }
                    });
                    final boolean z10 = this.zhrt;
                    taskRequestIntegrityToken.ivfTYNl(new OnFailureListener() { // from class: Z9.Ln4GY
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public final void onFailure(Exception exc) {
                            PmBelf.ihueSqAL(z10, exc);
                        }
                    });
                }
            } else {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                logUtil2.getClass();
                ANa7XE.ceTXybVl(string, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            logUtil3.error("ScanCore", e10.toString(), e10);
        } catch (NoClassDefFoundError e11) {
            ANa7XE aNa7XE4 = ANa7XE.eszJ2B0a;
            e11.toString();
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(boolean z10, Exception exc) {
        if (exc != null) {
            try {
                if (!(exc instanceof com.google.android.play.core.integrity.MY3jR)) {
                    LogUtil logUtil = LogUtil.INSTANCE;
                    ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                    logUtil.error("ScanCore", exc.toString(), exc);
                    return;
                }
                int errorCode = ((com.google.android.play.core.integrity.MY3jR) exc).getErrorCode();
                if (tf9n8a5.KPH7ZX6.uTIfLNK0.contains(Integer.valueOf(errorCode))) {
                    long j10 = ANa7XE.sMxPLer;
                    if (j10 <= 6000) {
                        if (z10) {
                            AppProtecttInteractorContract.PlayIntegrity playIntegrity = zu.AL02fFI.eLbhX59K;
                            Intrinsics.checkNotNull(playIntegrity);
                            playIntegrity.getIntegrityError(errorCode, "er:" + exc);
                        } else {
                            ANa7XE.sMxPLer = j10 + 2000;
                            ANa7XE.bsO5Vo(3);
                        }
                    }
                }
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                logUtil2.error("ScanCore", String.valueOf(errorCode), exc);
            } catch (Exception e10) {
                LogUtil logUtil3 = LogUtil.INSTANCE;
                ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                LogUtil.error$default(logUtil3, "ScanCore", e10.toString(), null, 4, null);
            }
        }
    }
}
