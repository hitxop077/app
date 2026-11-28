package Z9;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class WKileomV extends SuspendLambda implements Function2 {
    public boolean ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WKileomV(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WKileomV(this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new WKileomV(this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                boolean zJQ1un5PA = ANa7XE.jQ1un5PA();
                this.ihueSqAL = zJQ1un5PA;
                this.zhrt = 1;
                obj = aNa7XE.jAM6dcNA(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z10 = zJQ1un5PA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue() && z10) {
                String strAXYSYCVY = tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop | grep ro.", true);
                for (String str : ANa7XE.n84TFkA9(strAXYSYCVY).keySet()) {
                    if (!StringsKt.startsWith$default(str, "ro.build", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "ro.boot", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "ro.product", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "ro.vendor", false, 2, (Object) null) && (StringsKt.endsWith$default(str, ".display.version", false, 2, (Object) null) || StringsKt.endsWith$default(str, ".releasetype", false, 2, (Object) null))) {
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Rule rule = this.yDLVZ;
                        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
                        Ncz6mJ.xAepMXB(rule, strAXYSYCVY + "|" + (attestationResponse != null ? attestationResponse.getAttestationResInfo() : null));
                        return Unit.INSTANCE;
                    }
                }
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
            } else {
                Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            e10.toString();
            logUtil.getClass();
        }
        return Unit.INSTANCE;
    }
}
