package Z9;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.main.AppProtecttInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CWlPQz9u extends SuspendLambda implements Function2 {
    public final /* synthetic */ HashMap ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CWlPQz9u(HashMap map, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = map;
    }

    public static final void ihueSqAL(Activity activity, HashMap map) {
        View rootView = activity.getWindow().getDecorView().getRootView();
        if (Build.VERSION.SDK_INT >= 34) {
            rootView.setFilterTouchesWhenObscured(true);
        } else {
            if (map.isEmpty()) {
                return;
            }
            rootView.setImportantForAccessibility(4);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CWlPQz9u(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new CWlPQz9u(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        final HashMap map = this.ihueSqAL;
        currentActivity.runOnUiThread(new Runnable() { // from class: Z9.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                CWlPQz9u.ihueSqAL(currentActivity, map);
            }
        });
        return Unit.INSTANCE;
    }
}
