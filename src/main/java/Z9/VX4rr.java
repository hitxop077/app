package Z9;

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
/* JADX INFO: loaded from: classes11.dex */
public final class VX4rr extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX4rr(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VX4rr(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VX4rr(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            boolean z10 = true;
            String strAXYSYCVY = tf9n8a5.Jg4Z0Io9.aXYSYCVY("getprop | grep attestation", true);
            boolean z11 = StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "ro.product.name_for_attestation", false, 2, (Object) null) && ANa7XE.bYzRfh("ro.product.name_for_attestation").length() == 0;
            if (StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "ro.product.model_for_attestation", false, 2, (Object) null) && ANa7XE.bYzRfh("ro.product.model_for_attestation").length() == 0) {
                z11 = true;
            }
            if (!StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) "ro.product.brand_for_attestation", false, 2, (Object) null) || ANa7XE.bYzRfh("ro.product.brand_for_attestation").length() != 0) {
                z10 = z11;
            }
            if (z10) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.ihueSqAL, strAXYSYCVY + "##" + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + "##" + NativeInteractor.INSTANCE.getKeVersion());
            } else {
                Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.getClass();
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            e10.toString();
            logUtil2.getClass();
        }
        return Unit.INSTANCE;
    }
}
