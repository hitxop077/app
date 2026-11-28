package p021ai.protectt.app.security.main;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.VX4rr;
import p021ai.protectt.app.security.common.helper.LogUtil;
import tf9n8a5.O5Z56VT6;
import vu.U080F;
import zu.AL02fFI;
import zu.KpPYc30;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XiI8A extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ N5ObrQe zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiI8A(N5ObrQe n5ObrQe, Continuation continuation) {
        super(2, continuation);
        this.zhrt = n5ObrQe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XiI8A(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XiI8A(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strZPJpxWz;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N5ObrQe.quDsF += (long) ModuleDescriptor.MODULE_VERSION;
                LogUtil logUtil = LogUtil.INSTANCE;
                this.zhrt.getClass();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                logUtil.getClass();
                long j10 = N5ObrQe.quDsF;
                this.ihueSqAL = 1;
                if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe = this.zhrt;
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            n5ObrQe.getClass();
            logUtil2.getClass();
            if (N5ObrQe.geak != null) {
                this.zhrt.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                Objects.toString(copyOnWriteArrayList);
                AppProtecttInteractorContract.VulnerabilityCallBack vulnerabilityCallBack = N5ObrQe.geak;
                if (vulnerabilityCallBack != null) {
                    vulnerabilityCallBack.onVulnerabilityReceive(copyOnWriteArrayList);
                }
            }
            if (NativeInteractor.INSTANCE.getSessionToken().length() > 0 && (strZPJpxWz = U080F.zPJpxWz()) != null && strZPJpxWz.length() != 0 && O5Z56VT6.zPJpxWz().zhrt) {
                AL02fFI aL02fFI = N5ObrQe.hVQe;
                Intrinsics.checkNotNull(aL02fFI);
                synchronized (aL02fFI) {
                    Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new KpPYc30(aL02fFI, null), 2, null);
                }
                this.zhrt.getClass();
            }
            N5ObrQe.quDsF -= (long) ModuleDescriptor.MODULE_VERSION;
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe2 = this.zhrt;
            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
            n5ObrQe2.getClass();
            logUtil3.error("AppProtecttInteractor", ">>>>>>>>>>>> foundVulnerabilityList: Error: " + e10, e10);
        } catch (UnsatisfiedLinkError e11) {
            LogUtil logUtil4 = LogUtil.INSTANCE;
            N5ObrQe n5ObrQe3 = this.zhrt;
            NVYHbAY nVYHbAY4 = N5ObrQe.zhrt;
            n5ObrQe3.getClass();
            e11.toString();
            logUtil4.getClass();
        }
        return Unit.INSTANCE;
    }
}
