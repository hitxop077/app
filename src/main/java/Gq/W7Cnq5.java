package Gq;

import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import Z9.WK4bFH;
import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanEvent;
import tf9n8a5.KPH7ZX6;
import vu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Rule jy5Wq;
    public final /* synthetic */ Context yDLVZ;
    public final /* synthetic */ MY3jR zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(MY3jR mY3jR, Context context, Rule rule, Continuation continuation) {
        super(2, continuation);
        this.zhrt = mY3jR;
        this.yDLVZ = context;
        this.jy5Wq = rule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new W7Cnq5(this.zhrt, this.yDLVZ, this.jy5Wq, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((W7Cnq5) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objDUI84;
        Response response;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            MY3jR mY3jR = this.zhrt;
            Context context = this.yDLVZ;
            this.ihueSqAL = 1;
            mY3jR.getClass();
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(mY3jR, context, null), this);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objDUI84 = obj;
        }
        if (objDUI84 != ScanEvent.UNSAFE) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.oyaOvpOs(this.jy5Wq.getRuleid(), this.jy5Wq);
            return Unit.INSTANCE;
        }
        LogUtil logUtil = LogUtil.INSTANCE;
        this.zhrt.getClass();
        Objects.toString(this.zhrt.eszJ2B0a);
        logUtil.getClass();
        MY3jR mY3jR2 = this.zhrt;
        String str = mY3jR2.aXYSYCVY + "|" + mY3jR2.eszJ2B0a;
        try {
            this.jy5Wq.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
            this.jy5Wq.setThreatDateAndTime(Ncz6mJ.aNB31q());
            this.jy5Wq.setThreatDetectedFlag(U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
            this.jy5Wq.setResult(str);
            if (Build.VERSION.SDK_INT < 30) {
                this.zhrt.getClass();
                Integer numBoxInt = Boxing.boxInt(this.jy5Wq.getRuleid());
                String title = this.jy5Wq.getTitle();
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
                String msg = this.jy5Wq.getMsg();
                String ruleaction = this.jy5Wq.getRuleaction();
                String str2 = MY3jR.osx7Pl0E;
                String shortdescription = this.jy5Wq.getShortdescription();
                String recommendation = this.jy5Wq.getRecommendation();
                String redirecturl = this.jy5Wq.getRedirecturl();
                Intrinsics.checkNotNull(redirecturl);
                response = new Response(numBoxInt, title, strBJd1xA, msg, ruleaction, str2, shortdescription, recommendation, redirecturl, this.jy5Wq.getForceCloseTime(), this.jy5Wq.getClearDataFlag(), null, this.jy5Wq.getRuleMessage());
            } else {
                this.zhrt.getClass();
                MY3jR.osx7Pl0E = null;
                Integer numBoxInt2 = Boxing.boxInt(this.jy5Wq.getRuleid());
                String title2 = this.jy5Wq.getTitle();
                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                String strBJd1xA2 = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
                String msg2 = this.jy5Wq.getMsg();
                String ruleaction2 = this.jy5Wq.getRuleaction();
                String shortdescription2 = this.jy5Wq.getShortdescription();
                String recommendation2 = this.jy5Wq.getRecommendation();
                String redirecturl2 = this.jy5Wq.getRedirecturl();
                Intrinsics.checkNotNull(redirecturl2);
                response = new Response(numBoxInt2, title2, strBJd1xA2, msg2, ruleaction2, shortdescription2, recommendation2, redirecturl2, this.jy5Wq.getForceCloseTime(), this.jy5Wq.getClearDataFlag(), null, this.jy5Wq.getRuleMessage());
            }
            String ruleaction3 = this.jy5Wq.getRuleaction();
            Lazy lazy = KPH7ZX6.ivfTYNl;
            if (!Intrinsics.areEqual(ruleaction3, (String) lazy.getValue()) && !CollectionsKt.contains(N5ObrQe.vBdd, response.getVulnerabilityCode()) && !CollectionsKt.contains(N5ObrQe.jN7PT, response.getVulnerabilityCode())) {
                HashMap map = MwFCYRl.aXYSYCVY;
                WK4bFH.eszJ2B0a().eLbhX59K(this.jy5Wq);
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe == null) {
                    return null;
                }
                n5ObrQe.xqdx76rP(response);
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(this.jy5Wq.getRuleaction(), (String) lazy.getValue())) {
                this.zhrt.getClass();
                this.jy5Wq.getRuleaction();
                return Unit.INSTANCE;
            }
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            vulnerabilityCode.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            if (!copyOnWriteArrayList.contains(vulnerabilityCode)) {
                copyOnWriteArrayList.add(vulnerabilityCode);
            }
            HashMap map2 = MwFCYRl.aXYSYCVY;
            WK4bFH.eszJ2B0a().eLbhX59K(this.jy5Wq);
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            this.zhrt.getClass();
            logUtil2.error("ScreenSharingDetection", ">>>>>>>>>>>> isFridaServerRunning: Error: " + e10, e10);
            return Unit.INSTANCE;
        }
    }
}
