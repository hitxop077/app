package Z9;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CzMj7lJ extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ MwFCYRl zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CzMj7lJ(Rule rule, MwFCYRl mwFCYRl, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = mwFCYRl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CzMj7lJ(this.ihueSqAL, this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new CzMj7lJ(this.ihueSqAL, this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (this.ihueSqAL.getRuleid() < 1000 || !Intrinsics.areEqual(this.ihueSqAL.getRuleaction(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue())) {
                MwFCYRl mwFCYRl = this.zhrt;
                Rule rule = this.ihueSqAL;
                HashMap map = MwFCYRl.aXYSYCVY;
                mwFCYRl.getClass();
                ArrayList arrayList = N5ObrQe.iAkQv61;
                if (!arrayList.contains(Integer.valueOf(rule.getRuleid()))) {
                    Response responseZDWsfFRp = MwFCYRl.zDWsfFRp(rule);
                    AppProtecttInteractorContract.EventNotified eventNotified = N5ObrQe.uWCO1;
                    if (eventNotified != null) {
                        arrayList.add(Integer.valueOf(rule.getRuleid()));
                        eventNotified.onEvents(responseZDWsfFRp);
                    }
                }
            } else {
                MwFCYRl mwFCYRl2 = this.zhrt;
                Rule rule2 = this.ihueSqAL;
                HashMap map2 = MwFCYRl.aXYSYCVY;
                mwFCYRl2.getClass();
                AppProtecttInteractorContract.MonitorEventNotified monitorEventNotified = N5ObrQe.oGgjOmYz;
                if (monitorEventNotified != null && N5ObrQe.rIzZLI.add(Integer.valueOf(rule2.getRuleid()))) {
                    monitorEventNotified.onMonitorEvents(MwFCYRl.zDWsfFRp(rule2));
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            MwFCYRl mwFCYRl3 = this.zhrt;
            HashMap map3 = MwFCYRl.aXYSYCVY;
            mwFCYRl3.getClass();
            e10.getMessage();
            logUtil.getClass();
        }
        return Unit.INSTANCE;
    }
}
