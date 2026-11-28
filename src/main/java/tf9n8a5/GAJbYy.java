package tf9n8a5;

import android.app.Activity;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GAJbYy extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ String yDLVZ;
    public final /* synthetic */ Object[] zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GAJbYy(Object[] objArr, String str, Continuation continuation) {
        super(2, continuation);
        this.zhrt = objArr;
        this.yDLVZ = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GAJbYy(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new GAJbYy(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.H8UuVVi h8UuVVi = SFMiYa.ivfTYNl;
                this.ihueSqAL = 1;
                if (h8UuVVi.rjljd6i(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object[] objArr = this.zhrt;
            int length = objArr.length;
            Class[] clsArr = new Class[length];
            int length2 = objArr.length;
            for (int i11 = 0; i11 < length2; i11++) {
                Object obj2 = this.zhrt[i11];
                if (obj2 instanceof Integer) {
                    clsArr[i11] = Integer.TYPE;
                } else if (obj2 instanceof String) {
                    clsArr[i11] = String.class;
                } else if (obj2 instanceof Activity) {
                    clsArr[i11] = Activity.class;
                }
            }
            Class cls = SFMiYa.eLbhX59K;
            Method method = cls != null ? cls.getMethod(this.yDLVZ, (Class[]) Arrays.copyOf(clsArr, length)) : null;
            if (method != null) {
                Object obj3 = SFMiYa.aXYSYCVY;
                Object[] objArr2 = this.zhrt;
                method.invoke(obj3, objArr2[0], objArr2[1], objArr2[2]);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DexLoader", e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }
}
