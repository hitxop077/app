package Z9;

import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(Rule rule, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XbU7b(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new XbU7b(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RVm1H rVm1HEszJ2B0a;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (!BUkEd.eLbhX59K.compareAndSet(false, true)) {
            return Unit.INSTANCE;
        }
        try {
            N5eB4Pb n5eB4PbZDWsfFRp = BUkEd.zDWsfFRp(this.ihueSqAL);
            try {
                try {
                    rVm1HEszJ2B0a = BUkEd.eszJ2B0a(NativeInteractor.INSTANCE.getAx8qd(n5eB4PbZDWsfFRp.eszJ2B0a, n5eB4PbZDWsfFRp.aXYSYCVY, n5eB4PbZDWsfFRp.eLbhX59K, (String[]) n5eB4PbZDWsfFRp.zDWsfFRp.toArray(new String[0])));
                } catch (Throwable unused) {
                    rVm1HEszJ2B0a = BUkEd.aXYSYCVY;
                }
                if (!Intrinsics.areEqual(rVm1HEszJ2B0a.ivfTYNl, "ok")) {
                    Rule rule = this.ihueSqAL;
                    String strAXYSYCVY = BUkEd.aXYSYCVY(rule, n5eB4PbZDWsfFRp, rVm1HEszJ2B0a);
                    if (strAXYSYCVY != null) {
                        Ncz6mJ.xAepMXB(rule, strAXYSYCVY);
                    }
                    Unit unit = Unit.INSTANCE;
                    BUkEd.eLbhX59K.set(false);
                    return unit;
                }
                if (rVm1HEszJ2B0a.eszJ2B0a) {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.ihueSqAL, "Orphans: " + rVm1HEszJ2B0a.aXYSYCVY + " || Allowed: " + rVm1HEszJ2B0a.eLbhX59K + " || Detail: " + rVm1HEszJ2B0a.osx7Pl0E);
                }
                return Unit.INSTANCE;
            } finally {
                BUkEd.eLbhX59K.set(false);
            }
        } catch (Throwable unused2) {
            LogUtil.INSTANCE.getClass();
        }
    }
}
