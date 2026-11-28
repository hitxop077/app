package Gq;

import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import Z9.WK4bFH;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.KPH7ZX6;
import vu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public final /* synthetic */ String ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(String str, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LNd998w(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new LNd998w(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Rule rule = XbU7b.aXYSYCVY;
            Rule rule2 = null;
            if (rule == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule = null;
            }
            rule.setMobileSessionID(U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
            Rule rule3 = XbU7b.aXYSYCVY;
            if (rule3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule3 = null;
            }
            rule3.setThreatDateAndTime(Ncz6mJ.aNB31q());
            Rule rule4 = XbU7b.aXYSYCVY;
            if (rule4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule4 = null;
            }
            rule4.setThreatDetectedFlag(U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
            Rule rule5 = XbU7b.aXYSYCVY;
            if (rule5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule5 = null;
            }
            rule5.setResult(this.ihueSqAL);
            Response responseEszJ2B0a = XbU7b.eszJ2B0a();
            Rule rule6 = XbU7b.aXYSYCVY;
            if (rule6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rule");
                rule6 = null;
            }
            String ruleaction = rule6.getRuleaction();
            Lazy lazy = KPH7ZX6.ivfTYNl;
            if (Intrinsics.areEqual(ruleaction, (String) lazy.getValue()) || CollectionsKt.contains(N5ObrQe.vBdd, responseEszJ2B0a.getVulnerabilityCode()) || CollectionsKt.contains(N5ObrQe.jN7PT, responseEszJ2B0a.getVulnerabilityCode())) {
                Rule rule7 = XbU7b.aXYSYCVY;
                if (rule7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rule");
                    rule7 = null;
                }
                if (Intrinsics.areEqual(rule7.getRuleaction(), (String) lazy.getValue())) {
                    NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                    Integer vulnerabilityCode = responseEszJ2B0a.getVulnerabilityCode();
                    Intrinsics.checkNotNull(vulnerabilityCode);
                    vulnerabilityCode.getClass();
                    CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                    if (!copyOnWriteArrayList.contains(vulnerabilityCode)) {
                        copyOnWriteArrayList.add(vulnerabilityCode);
                    }
                    HashMap map = MwFCYRl.aXYSYCVY;
                    MwFCYRl mwFCYRlEszJ2B0a = WK4bFH.eszJ2B0a();
                    Rule rule8 = XbU7b.aXYSYCVY;
                    if (rule8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rule");
                    } else {
                        rule2 = rule8;
                    }
                    mwFCYRlEszJ2B0a.eLbhX59K(rule2);
                }
            } else {
                HashMap map2 = MwFCYRl.aXYSYCVY;
                MwFCYRl mwFCYRlEszJ2B0a2 = WK4bFH.eszJ2B0a();
                Rule rule9 = XbU7b.aXYSYCVY;
                if (rule9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rule");
                } else {
                    rule2 = rule9;
                }
                mwFCYRlEszJ2B0a2.eLbhX59K(rule2);
                N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                if (n5ObrQe != null) {
                    n5ObrQe.xqdx76rP(responseEszJ2B0a);
                }
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("TV_SCREEN_MIRRORING", "TV Mirroring Detection Error", e10);
        }
        return Unit.INSTANCE;
    }
}
