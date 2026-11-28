package Z9;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QLaNltKD extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QLaNltKD(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.ihueSqAL;
        return new QLaNltKD(this.zhrt, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
            String attestationApplicationId = attestationResponse != null ? attestationResponse.getAttestationApplicationId() : null;
            if (attestationApplicationId == null) {
                attestationApplicationId = "";
            }
            String string = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(attestationApplicationId, "|", (String) null, 2, (Object) null)).toString();
            if (string.length() > 0) {
                z10 = true;
                if (StringsKt.equals(string, "UnknownPackage", true)) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (attestationResponse != null && Intrinsics.areEqual(attestationResponse.getAtteatationStatus(), "ATTEST_SUCCESS") && z10) {
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.getClass();
                String string2 = StringsKt.trim((CharSequence) StringsKt.substringAfter(attestationApplicationId, "|", "")).toString();
                String packageName = NVYHbAY.yDLVZ().getPackageName();
                String strRtsRj = ANa7XE.rtsRj(this.ihueSqAL);
                Intrinsics.checkNotNull(packageName);
                if (!StringsKt.contains$default((CharSequence) string, (CharSequence) packageName, false, 2, (Object) null)) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.zhrt, "host=" + string + " own=" + packageName);
                } else if (strRtsRj == null || Intrinsics.areEqual(string2, strRtsRj)) {
                    Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                } else {
                    Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.zhrt, "host=" + string2 + " own=" + packageName);
                }
            } else {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                logUtil2.getClass();
                String strKsKCnVS = ANa7XE.ksKCnVS(this.ihueSqAL);
                if (strKsKCnVS != null) {
                    LogUtil.error$default(logUtil2, "ScanCore", "detectCloneAppViaAvc: " + strKsKCnVS, null, 4, null);
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.zhrt, strKsKCnVS);
                } else {
                    Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
            LogUtil.error$default(logUtil3, "ScanCore", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
