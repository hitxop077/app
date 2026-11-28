package Z9;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JH85XRg6 extends SuspendLambda implements Function2 {
    public final /* synthetic */ HashMap ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JH85XRg6(HashMap map, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = map;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JH85XRg6(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JH85XRg6(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        HashMap map = this.ihueSqAL;
        Rule rule = this.zhrt;
        View rootView = currentActivity.getWindow().getDecorView().getRootView();
        if (Build.VERSION.SDK_INT >= 34) {
            rootView.setFilterTouchesWhenObscured(true);
        } else if (map.isEmpty()) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
        } else {
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.aB0u11(rule.getRuleid(), new ArrayList(map.keySet()));
            Ncz6mJ.xAepMXB(rule, "keyLogger prevention Enabled");
            rootView.setImportantForAccessibility(4);
        }
        return Unit.INSTANCE;
    }
}
