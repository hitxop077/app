package Z9;

import android.os.IBinder;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.AObltwY7;
import p021ai.protectt.app.security.NVYHbAY;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TYys0Y extends SuspendLambda implements Function2 {
    public final /* synthetic */ IBinder ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TYys0Y(IBinder iBinder, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = iBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TYys0Y(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new TYys0Y(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Rule rule;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            try {
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                ic4QO.getClass();
                rule = Ic4QO.gA0EO(219);
            } catch (Exception e10) {
                LogUtil logUtil = LogUtil.INSTANCE;
                ANa7XE aNa7XE = ANa7XE.eszJ2B0a;
                logUtil.error("ScanCore", "Exception :: " + e10.getMessage(), e10);
                rule = null;
            }
            if (rule == null) {
                Unit unit = Unit.INSTANCE;
                ANa7XE.zDWsfFRp();
                return unit;
            }
            try {
                AObltwY7 aObltwY7AsInterface = NVYHbAY.asInterface(this.ihueSqAL);
                ANa7XE aNa7XE2 = ANa7XE.eszJ2B0a;
                LogUtil.INSTANCE.getClass();
                boolean zIsMagiskPresent = aObltwY7AsInterface.isMagiskPresent();
                if (zIsMagiskPresent || NativeInteractor.INSTANCE.printServerLog().length() > 0) {
                    String str = "G";
                    String str2 = zIsMagiskPresent ? "magiskMount info path exit" : "G";
                    String strPrintServerLog = NativeInteractor.INSTANCE.printServerLog();
                    if (strPrintServerLog.length() != 0) {
                        str = strPrintServerLog;
                    }
                    String resultInfo = str2 + "|" + ((Object) str) + "|" + Ncz6mJ.wZvYQ();
                    Intrinsics.checkNotNullParameter(rule, "rule");
                    Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new V9.LzHtV(rule, resultInfo, null), 2, null);
                } else {
                    Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(rule.getRuleid(), rule);
                }
            } catch (Exception e11) {
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ANa7XE aNa7XE3 = ANa7XE.eszJ2B0a;
                logUtil2.error("ScanCore", "Exception :: " + e11.getMessage(), e11);
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter("ISOLATED SERVICE QUERY FAILED", "reason");
                Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "ISOLATED SERVICE QUERY FAILED");
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.qrcgs(response);
                }
            }
            ANa7XE.zDWsfFRp();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            ANa7XE.zDWsfFRp();
            throw th2;
        }
    }
}
