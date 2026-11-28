package Z9;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RZwu3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RZwu3(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    public static final void ihueSqAL(Rule rule) {
        if (Intrinsics.areEqual(rule.getRuleaction(), NativeInteractor.INSTANCE.str37())) {
            ArrayList arrayList = V9.CuakH3s9.eLbhX59K;
            V9.D4KLUvX.osx7Pl0E().setVisibility(8);
            ConstraintLayout constraintLayout = V9.CuakH3s9.uYRSwDm;
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RZwu3(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new RZwu3(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        xu.N1vNRFSd n1vNRFSd = V9.CuakH3s9.dhljW;
        if (n1vNRFSd != null && n1vNRFSd.fdmP9GD.size() != 0) {
            n1vNRFSd.fdmP9GD.clear();
            Activity currentActivity = AppProtecttInteractor.INSTANCE.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            final Rule rule = this.ihueSqAL;
            currentActivity.runOnUiThread(new Runnable() { // from class: Z9.ZbNvtLI
                @Override // java.lang.Runnable
                public final void run() {
                    RZwu3.ihueSqAL(rule);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
