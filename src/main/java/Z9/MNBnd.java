package Z9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MNBnd extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MNBnd(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MNBnd(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.ihueSqAL;
        return new MNBnd(this.zhrt, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if ((this.ihueSqAL.getApplicationInfo().flags & 2) != 0) {
                LogUtil.INSTANCE.getClass();
            } else {
                LogUtil.INSTANCE.getClass();
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            logUtil.getClass();
            if (N5ObrQe.g7XfShe) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.zhrt, String.valueOf(N5ObrQe.yfQ3r));
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                ApplicationInfo applicationInfo = this.ihueSqAL.getApplicationInfo();
                if (applicationInfo != null) {
                    Boxing.boxInt(applicationInfo.flags);
                }
                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.printException(e10);
        }
        return Unit.INSTANCE;
    }
}
