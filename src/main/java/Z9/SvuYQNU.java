package Z9;

import android.app.Activity;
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
public final class SvuYQNU extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Activity zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SvuYQNU(Activity activity, Continuation continuation) {
        super(2, continuation);
        this.zhrt = activity;
    }

    public static final void ihueSqAL(Activity activity) {
        try {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            if ((activity.getWindow().getAttributes().flags & 8192) != 0) {
                LogUtil.INSTANCE.getClass();
                return;
            }
            int i10 = Ncz6mJ.zPJpxWz + 1;
            Ncz6mJ.zPJpxWz = i10;
            if (i10 < 10) {
                LogUtil.INSTANCE.getClass();
            }
            Ncz6mJ.eTQUrp(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SvuYQNU(activity, null), 2, null);
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            LogUtil.error$default(logUtil, "ScanUtils", "An error occurred: " + e10.getMessage(), null, 4, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SvuYQNU(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new SvuYQNU(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.ihueSqAL = 1;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final Activity activity = this.zhrt;
        activity.runOnUiThread(new Runnable() { // from class: Z9.QBYFX
            @Override // java.lang.Runnable
            public final void run() {
                SvuYQNU.ihueSqAL(activity);
            }
        });
        return Unit.INSTANCE;
    }
}
