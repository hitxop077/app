package tf9n8a5;

import android.content.Context;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DuA2vx extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuA2vx(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DuA2vx(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.ihueSqAL;
        return new DuA2vx(this.zhrt, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer intOrNull;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            if (!nativeInteractor.gVrQlx()) {
                LogUtil.INSTANCE.getClass();
                return Unit.INSTANCE;
            }
            Context applicationContext = this.ihueSqAL.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this.ihueSqAL;
            }
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(applicationContext, "android.permission.CHANGE_NETWORK_STATE") != 0) {
                LogUtil.INSTANCE.getClass();
                return Unit.INSTANCE;
            }
            boolean zPGHyP = Z9.Ncz6mJ.pGHyP(applicationContext);
            long[] jArrAXYSYCVY = ZnYtB8l.aXYSYCVY(applicationContext);
            String strVpnProbe = nativeInteractor.vpnProbe(jArrAXYSYCVY[0], jArrAXYSYCVY[1]);
            LogUtil.INSTANCE.getClass();
            int iIntValue = (strVpnProbe == null || strVpnProbe.length() == 0 || (intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(strVpnProbe, '\n', (String) null, 2, (Object) null)).toString())) == null) ? 4 : intOrNull.intValue();
            if (zPGHyP || iIntValue != 2) {
                Z9.Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            } else {
                Z9.Ncz6mJ.xAepMXB(this.zhrt, "r24=0|p=" + iIntValue);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            LogUtil.error$default(LogUtil.INSTANCE, "Zr4", th2.toString(), null, 4, null);
        }
    }
}
