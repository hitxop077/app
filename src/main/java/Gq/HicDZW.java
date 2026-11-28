package Gq;

import android.content.Context;
import android.hardware.display.DisplayManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context ihueSqAL;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = context;
        this.zhrt = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HicDZW(this.zhrt, this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.ihueSqAL;
        return new HicDZW(this.zhrt, context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        AtomicBoolean atomicBoolean = XbU7b.osx7Pl0E;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return Unit.INSTANCE;
        }
        Context applicationContext = this.ihueSqAL.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        XbU7b.eszJ2B0a = applicationContext;
        XbU7b.aXYSYCVY = this.zhrt;
        Context context = XbU7b.eszJ2B0a;
        DisplayManager displayManager = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            context = null;
        }
        Object systemService = context.getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        XbU7b.eLbhX59K = (DisplayManager) systemService;
        if (atomicBoolean.get() && XbU7b.dUI84.compareAndSet(false, true)) {
            DisplayManager displayManager2 = XbU7b.eLbhX59K;
            if (displayManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("displayManager");
            } else {
                displayManager = displayManager2;
            }
            displayManager.registerDisplayListener(XbU7b.rjljd6i, XbU7b.zDWsfFRp);
            XbU7b.zDWsfFRp();
        }
        return Unit.INSTANCE;
    }
}
