package Z9;

import java.util.List;
import klo.yui.bnm.NativeInteractor;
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
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O0DWnU extends SuspendLambda implements Function2 {
    public String ihueSqAL;
    public final /* synthetic */ Rule yDLVZ;
    public int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.yDLVZ = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new O0DWnU(this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new O0DWnU(this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:7:0x0013, B:24:0x0067, B:26:0x006b, B:27:0x0071, B:29:0x0077, B:31:0x0083, B:33:0x008a, B:34:0x00bd, B:36:0x00c3, B:17:0x0035, B:19:0x004a, B:20:0x0058), top: B:41:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:7:0x0013, B:24:0x0067, B:26:0x006b, B:27:0x0071, B:29:0x0077, B:31:0x0083, B:33:0x008a, B:34:0x00bd, B:36:0x00c3, B:17:0x0035, B:19:0x004a, B:20:0x0058), top: B:41:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3 A[Catch: Exception -> 0x0017, TRY_LEAVE, TryCatch #0 {Exception -> 0x0017, blocks: (B:7:0x0013, B:24:0x0067, B:26:0x006b, B:27:0x0071, B:29:0x0077, B:31:0x0083, B:33:0x008a, B:34:0x00bd, B:36:0x00c3, B:17:0x0035, B:19:0x004a, B:20:0x0058), top: B:41:0x000b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        List<String> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zhrt;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.zhrt = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            list = (List) obj;
            if (list != null) {
                Rule rule = this.yDLVZ;
                for (String str2 : list) {
                    if (str2.length() <= 0 && StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                        String resultInfo = str + "|" + Ncz6mJ.wZvYQ();
                        Intrinsics.checkNotNullParameter(rule, "rule");
                        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
                    }
                }
            }
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            if (N5ObrQe.y6h7upOh) {
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                Rule rule2 = this.yDLVZ;
                Intrinsics.checkNotNullParameter(rule2, "rule");
                ANa7XE.eLbhX59K = kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new O0DWnU(rule2, null), 2, null);
            }
            return Unit.INSTANCE;
            String fridaSoLoadedFlag = NativeInteractor.INSTANCE.getFridaSoLoadedFlag();
            LogUtil logUtil = LogUtil.INSTANCE;
            ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
            logUtil.getClass();
            if (!Intrinsics.areEqual(fridaSoLoadedFlag, "G")) {
                tf9n8a5.SFMiYa sFMiYa = tf9n8a5.SFMiYa.eszJ2B0a;
                this.ihueSqAL = fridaSoLoadedFlag;
                this.zhrt = 2;
                Object objRjljd6i = sFMiYa.rjljd6i(this);
                if (objRjljd6i != coroutine_suspended) {
                    str = fridaSoLoadedFlag;
                    obj = objRjljd6i;
                    list = (List) obj;
                    if (list != null) {
                        Rule rule3 = this.yDLVZ;
                        while (r14.hasNext()) {
                            if (str2.length() <= 0) {
                            }
                        }
                    }
                }
                return coroutine_suspended;
            }
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(this.yDLVZ.getRuleid(), this.yDLVZ);
            NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
            if (N5ObrQe.y6h7upOh) {
                ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                Rule rule4 = this.yDLVZ;
                Intrinsics.checkNotNullParameter(rule4, "rule");
                ANa7XE.eLbhX59K = kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new O0DWnU(rule4, null), 2, null);
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            ANa7XE aNa7XE4 = ANa7XE.eszJ2B0a;
            logUtil2.error("ScanCore", e10.toString(), e10);
        }
        return Unit.INSTANCE;
    }
}
