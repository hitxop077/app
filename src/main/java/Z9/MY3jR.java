package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.AttestationHelper;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AttestationResponse;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MY3jR(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new MY3jR(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.wcGR8U != null) {
                AttestationResponse attestationResponse = N5ObrQe.wcGR8U;
                Intrinsics.checkNotNull(attestationResponse);
                String attestationResInfo = attestationResponse.getAttestationResInfo();
                if (Intrinsics.areEqual(attestationResInfo, NativeInteractor.INSTANCE.str305())) {
                    if (AttestationHelper.INSTANCE.getCertificateException().length() <= 0) {
                        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                        LogUtil.INSTANCE.getClass();
                    } else if (ANa7XE.dSqtT()) {
                        LogUtil.INSTANCE.getClass();
                        Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.ihueSqAL, attestationResInfo + " |-|RootedVirtualDevice");
                    } else {
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                    }
                } else if (ANa7XE.dSqtT()) {
                    LogUtil.INSTANCE.getClass();
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.ihueSqAL, attestationResInfo + " |-|RootedVirtualDevice");
                } else {
                    Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.ihueSqAL.getRuleid(), this.ihueSqAL);
                }
            } else {
                Rule rule = this.ihueSqAL;
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter("Attestation not happened", "reason");
                Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "Attestation not happened");
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.qrcgs(response);
                }
                LogUtil logUtil = LogUtil.INSTANCE;
                Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                logUtil.getClass();
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ7 = Ncz6mJ.eszJ2B0a;
            LogUtil.error$default(logUtil2, "ScanUtils", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
