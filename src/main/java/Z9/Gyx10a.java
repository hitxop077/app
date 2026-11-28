package Z9;

import android.provider.Settings;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Triple;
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
public final class Gyx10a extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        boolean z10 = Settings.Global.getInt(NVYHbAY.yDLVZ().getContentResolver(), "adb_wifi_enabled", 1) > 0;
        boolean z11 = Settings.Global.getInt(NVYHbAY.yDLVZ().getContentResolver(), "adb_enabled", 1) > 0;
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        if (!Ncz6mJ.kOOHmYh(NVYHbAY.yDLVZ()) || z10 || z11) {
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        Triple triplePwNLHN6 = Ncz6mJ.pwNLHN6();
        String str = (String) triplePwNLHN6.component1();
        String str2 = (String) triplePwNLHN6.component2();
        String str3 = (String) triplePwNLHN6.component3();
        ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        String strBYzRfh = ANa7XE.bYzRfh(nativeInteractor.ps(30));
        if (str == null) {
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) nativeInteractor.ps(38), false, 2, (Object) null) || strBYzRfh.length() <= 0 || strBYzRfh.length() < 4) {
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
            return;
        }
        AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
        Ncz6mJ.xAepMXB(rule, "initSvcAdbd:-" + str + "|usbConfig:-" + str2 + "|tcpPort:-" + str3 + "|wirelessADBEnableflag:-" + z10 + "|bootInfo:-" + (attestationResponse != null ? attestationResponse.getAttestationResInfo() : null) + "|USB:-" + z11);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Gyx10a(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Gyx10a(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final Rule rule = this.zhrt;
                Runnable runnable = new Runnable() { // from class: Z9.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        Gyx10a.ihueSqAL(rule);
                    }
                };
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                Rule rule2 = this.zhrt;
                this.ihueSqAL = 1;
                if (aNa7XE.uTIfLNK0(rule2, runnable, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
