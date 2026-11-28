package Z9;

import android.content.Context;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends SuspendLambda implements Function2 {
    public String ihueSqAL;
    public final /* synthetic */ Context jy5Wq;
    public int yDLVZ;
    public String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(Context context, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new N1vNRFSd(this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new N1vNRFSd(this.jy5Wq, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0017, B:25:0x0075, B:27:0x0079, B:29:0x0084, B:31:0x008a, B:34:0x009e, B:36:0x00a9, B:38:0x00af, B:14:0x0028, B:21:0x0059, B:17:0x002f), top: B:43:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0017, B:25:0x0075, B:27:0x0079, B:29:0x0084, B:31:0x008a, B:34:0x009e, B:36:0x00a9, B:38:0x00af, B:14:0x0028, B:21:0x0059, B:17:0x002f), top: B:43:0x000d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String lowerCase;
        String lowerCase2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.yDLVZ;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                String lowerCase3 = ANa7XE.iQJlO(this.jy5Wq).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                Context context = this.jy5Wq;
                this.ihueSqAL = lowerCase3;
                this.yDLVZ = 1;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new I8loLBkM(context, null), this);
                if (objDUI84 != coroutine_suspended) {
                    str = lowerCase3;
                    obj = objDUI84;
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                str = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = this.zhrt;
                str = this.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            str3 = (String) obj;
            if (str2 != null) {
                lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && !Intrinsics.areEqual(lowerCase2, str)) {
                    return "siq:" + str2;
                }
            }
            if (str3 != null) {
                lowerCase = str3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null && !Intrinsics.areEqual(lowerCase, str)) {
                    return "sbindi:" + str3;
                }
            }
            return "";
            String str4 = (String) obj;
            Context context2 = this.jy5Wq;
            this.ihueSqAL = str;
            this.zhrt = str4;
            this.yDLVZ = 2;
            Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new Z0E0Z(context2, null), this);
            if (objDUI85 != coroutine_suspended) {
                str2 = str4;
                obj = objDUI85;
                str3 = (String) obj;
                if (str2 != null) {
                    lowerCase2 = str2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 != null) {
                        return "siq:" + str2;
                    }
                }
                if (str3 != null) {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        return "sbindi:" + str3;
                    }
                }
                return "";
            }
            return coroutine_suspended;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return "";
        }
    }
}
