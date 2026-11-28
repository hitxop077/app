package tf9n8a5;

import java.util.Iterator;
import java.util.List;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PUGL0nwi extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ RulesConfigResponse zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PUGL0nwi(RulesConfigResponse rulesConfigResponse, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rulesConfigResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PUGL0nwi(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new PUGL0nwi(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ac A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:5:0x000d, B:34:0x0083, B:36:0x0099, B:37:0x00a6, B:39:0x00ac, B:42:0x00bc, B:45:0x00c3, B:12:0x0021, B:13:0x002e, B:15:0x0034, B:19:0x0045, B:21:0x0049, B:23:0x0051, B:25:0x0059, B:30:0x0073, B:31:0x0076, B:28:0x0069, B:35:0x0088), top: B:50:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:37:0x00a6->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        Object obj2 = null;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List<Rule> ruleList = this.zhrt.getRuleList();
                Intrinsics.checkNotNull(ruleList);
                Iterator<T> it2 = ruleList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((Rule) next).getRuleid() != 1004);
                if (((Rule) next) == null || N5ObrQe.uNh1.length() <= 0 || !O5Z56VT6.zPJpxWz().zhrt) {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    Boxing.boxBoolean(false);
                    LogUtil.error$default(LogUtil.INSTANCE, "JsonFileLoader", "rule or project num is empty", null, 4, null);
                } else {
                    Boxing.boxBoolean(true);
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    if (nativeInteractor.getIntegrityAESKey().length() == 0 || nativeInteractor.getIntegrityRsaKey().length() == 0) {
                        Ctz0A.eszJ2B0a();
                    }
                    TEyEX tEyEX = TEyEX.eszJ2B0a;
                    this.ihueSqAL = 1;
                    if (tEyEX.aXYSYCVY("verifyIntegrity", this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                List<Rule> ruleList2 = this.zhrt.getRuleList();
                Intrinsics.checkNotNull(ruleList2);
                for (Object obj3 : ruleList2) {
                    if (((Rule) obj3).getRuleid() == 1006) {
                        obj2 = obj3;
                        break;
                    }
                }
                Rule rule = (Rule) obj2;
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                N5ObrQe.mKiB = Boxing.boxBoolean(rule != null);
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Z9.ANa7XE.bsO5Vo(3);
            List<Rule> ruleList3 = this.zhrt.getRuleList();
            Intrinsics.checkNotNull(ruleList3);
            while (r12.hasNext()) {
                if (((Rule) obj3).getRuleid() == 1006) {
                    obj2 = obj3;
                    break;
                }
            }
            Rule rule2 = (Rule) obj2;
            NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
            N5ObrQe.mKiB = Boxing.boxBoolean(rule2 != null);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("JsonFileLoader", "Exception :: " + e10.getMessage(), e10);
        }
        return Unit.INSTANCE;
    }
}
