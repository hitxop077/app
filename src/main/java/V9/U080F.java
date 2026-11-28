package V9;

import klo.yui.bnm.NativeInteractor;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class U080F {
    public static void aXYSYCVY(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter("DEX UNAVAILABLE", "reason");
        Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "DEX UNAVAILABLE");
        N5ObrQe n5ObrQe = N5ObrQe.jEgI;
        if (n5ObrQe != null) {
            n5ObrQe.qrcgs(response);
        }
    }

    public static Object eszJ2B0a(AjKBk ajKBk, Response response, String str, SuspendLambda suspendLambda) {
        Integer vulnerabilityCode = response.getVulnerabilityCode();
        if (vulnerabilityCode == null) {
            return Unit.INSTANCE;
        }
        int iIntValue = vulnerabilityCode.intValue();
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        if (Intrinsics.areEqual(str, nativeInteractor.getCachedB1())) {
            Object objAXYSYCVY = ajKBk.aXYSYCVY(new Bv3FS(iIntValue, LNd998w.UNSAFE, null, ((Number) ajKBk.osx7Pl0E.invoke()).longValue()), suspendLambda);
            if (objAXYSYCVY != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objAXYSYCVY = Unit.INSTANCE;
            }
            return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(str, nativeInteractor.getCachedB2())) {
            Object objAXYSYCVY2 = ajKBk.aXYSYCVY(new Bv3FS(iIntValue, LNd998w.SAFE, null, ((Number) ajKBk.osx7Pl0E.invoke()).longValue()), suspendLambda);
            if (objAXYSYCVY2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objAXYSYCVY2 = Unit.INSTANCE;
            }
            return objAXYSYCVY2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY2 : Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(str, nativeInteractor.getCachedB3())) {
            return Unit.INSTANCE;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        response.getStatusDesc();
        logUtil.getClass();
        Object objAXYSYCVY3 = ajKBk.aXYSYCVY(new Bv3FS(iIntValue, LNd998w.ERROR, response.getStatusDesc(), ((Number) ajKBk.osx7Pl0E.invoke()).longValue()), suspendLambda);
        if (objAXYSYCVY3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objAXYSYCVY3 = Unit.INSTANCE;
        }
        return objAXYSYCVY3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY3 : Unit.INSTANCE;
    }
}
