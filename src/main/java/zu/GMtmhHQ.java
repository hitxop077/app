package zu;

import android.app.Activity;
import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GMtmhHQ extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ AL02fFI yDLVZ;
    public final /* synthetic */ RulesConfigResponse zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GMtmhHQ(RulesConfigResponse rulesConfigResponse, AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rulesConfigResponse;
        this.yDLVZ = aL02fFI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GMtmhHQ(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new GMtmhHQ(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List<Rule> ruleList = this.zhrt.getRuleList();
                if (ruleList == null || ruleList.isEmpty()) {
                    N5ObrQe n5ObrQe = this.yDLVZ.eszJ2B0a;
                    String status = this.zhrt.getStatus();
                    List<Rule> ruleList2 = this.zhrt.getRuleList();
                    n5ObrQe.yDLVZ(new Response(-8, status, "Rule List is empty from server 503 :-" + (ruleList2 != null ? Boxing.boxInt(ruleList2.size()) : null)));
                } else {
                    if (this.zhrt.getLastRuleModify() != null) {
                        String lastRuleModify = this.zhrt.getLastRuleModify();
                        Intrinsics.checkNotNull(lastRuleModify);
                        vu.U080F.uTIfLNK0(lastRuleModify, "app_protectt_dateTimeForRuleConfigAPI");
                    }
                    if (this.zhrt.getSkipMessage()) {
                        LogUtil logUtil = LogUtil.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(this.yDLVZ.aXYSYCVY, "access$getTAG$p(...)");
                        logUtil.getClass();
                        this.yDLVZ.eszJ2B0a.zhrt(this.zhrt.getRuleList());
                    } else {
                        LogUtil logUtil2 = LogUtil.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(this.yDLVZ.aXYSYCVY, "access$getTAG$p(...)");
                        logUtil2.getClass();
                        this.yDLVZ.eszJ2B0a.ihueSqAL(this.zhrt.getRuleList());
                        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            RulesConfigResponse rulesConfigResponse = this.zhrt;
                            ru.MY3jR mY3jR = ru.MY3jR.eszJ2B0a;
                            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                            Context contextYDLVZ = NVYHbAY.yDLVZ();
                            List<Rule> ruleList3 = rulesConfigResponse.getRuleList();
                            this.ihueSqAL = 1;
                            if (mY3jR.eszJ2B0a(contextYDLVZ, currentActivity, ruleList3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            LogUtil logUtil3 = LogUtil.INSTANCE;
            String str = this.yDLVZ.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            logUtil3.error(str, "callRulesConfig: Error: =====>>:: " + e10, e10);
        }
        return Unit.INSTANCE;
    }
}
