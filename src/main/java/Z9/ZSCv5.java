package Z9;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZSCv5 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZSCv5(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ZSCv5(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ZSCv5(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                F2eIDhA8 f2eIDhA8 = new F2eIDhA8(this.yDLVZ, null);
                this.ihueSqAL = 1;
                obj = kotlinx.coroutines.YcaGN.dUI84(f2eIDhA8, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List listFilterNotNull = CollectionsKt.filterNotNull((Iterable) obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listFilterNotNull) {
                if (!StringsKt.isBlank((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            LogUtil logUtil = LogUtil.INSTANCE;
            arrayList.toString();
            logUtil.getClass();
            if (!arrayList.isEmpty()) {
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " | ", null, null, 0, null, null, 62, null);
                try {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.zhrt, "EmulatorDetection:: " + strJoinToString$default);
                } catch (Throwable unused) {
                    LogUtil.INSTANCE.getClass();
                }
            }
        } catch (Throwable unused2) {
            LogUtil.INSTANCE.getClass();
        }
        return Unit.INSTANCE;
    }
}
