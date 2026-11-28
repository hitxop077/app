package p104db;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppScanResult;
import tf9n8a5.F2eIDhA8;
import tf9n8a5.O4Wup9pT;
import tf9n8a5.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O0DWnU extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ JmXmcSi zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(JmXmcSi jmXmcSi, Continuation continuation) {
        super(2, continuation);
        this.zhrt = jmXmcSi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new O0DWnU(this.zhrt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new O0DWnU(this.zhrt, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            LogUtil.INSTANCE.getClass();
            String strIvfTYNl = this.zhrt.aXYSYCVY.getScanRules().getCheckSystemSignature() ? O4Wup9pT.ivfTYNl("android") : "";
            this.zhrt.ivfTYNl(strIvfTYNl);
            JmXmcSi jmXmcSi = this.zhrt;
            this.ihueSqAL = 1;
            obj = jmXmcSi.eLbhX59K(strIvfTYNl, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        YcaGN ycaGN = (YcaGN) obj;
        this.zhrt.eLbhX59K.clear();
        XR9Xco xR9Xco = new XR9Xco();
        for (F2eIDhA8 f2eIDhA8 : ycaGN.eszJ2B0a) {
            try {
                AppScanResult appScanResultDUI84 = this.zhrt.dUI84(f2eIDhA8, ycaGN, xR9Xco);
                if (appScanResultDUI84 != null) {
                    Boxing.boxBoolean(this.zhrt.eLbhX59K.add(appScanResultDUI84));
                }
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("MaliciousAppDetection", "[" + f2eIDhA8.eszJ2B0a + "] scan failed, skipping: " + e10, e10);
            }
        }
        ArrayList arrayList = this.zhrt.eLbhX59K;
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new EY5bX());
        }
        JmXmcSi jmXmcSi2 = this.zhrt;
        ArrayList arrayList2 = jmXmcSi2.eLbhX59K;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            if (((AppScanResult) obj2).getRiskScore() >= jmXmcSi2.aXYSYCVY.getRiskThresholds().getHighRisk()) {
                arrayList3.add(obj2);
            }
        }
        JmXmcSi jmXmcSi3 = this.zhrt;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i11 < size2) {
            Object obj3 = arrayList3.get(i11);
            i11++;
            arrayList4.add(JmXmcSi.eszJ2B0a(jmXmcSi3, (AppScanResult) obj3, ycaGN.zDWsfFRp));
        }
        this.zhrt.zDWsfFRp(xR9Xco, arrayList4);
        Object obj4 = PxxW8Q1.eszJ2B0a;
        PxxW8Q1.ivfTYNl(this.zhrt.eszJ2B0a);
        LogUtil.INSTANCE.getClass();
        return arrayList4;
    }
}
