package Z9;

import android.app.Activity;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DrXCNOo9 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrXCNOo9(List list, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
    }

    public static final void ihueSqAL(Response response, Rule rule) {
        String vulnerabilityActionRequired = response.getVulnerabilityActionRequired();
        Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        if (Intrinsics.areEqual(vulnerabilityActionRequired, Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str307()))) {
            LogUtil logUtil = LogUtil.INSTANCE;
            response.getVulnerabilityCode();
            logUtil.getClass();
            if (!Ncz6mJ.oZ7qYn) {
                Ncz6mJ.oZ7qYn = true;
                Ic4QO ic4QO = N5ObrQe.b21f;
                Intrinsics.checkNotNull(ic4QO);
                ic4QO.dUI84 = false;
                Ncz6mJ.bsO5Vo(response, rule);
            }
        }
        if (Ncz6mJ.oZ7qYn) {
            return;
        }
        Ic4QO ic4QO2 = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO2);
        ic4QO2.dUI84 = false;
        Ncz6mJ.bsO5Vo(response, rule);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DrXCNOo9(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new DrXCNOo9(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (ANa7XE.pGHyP()) {
                return Unit.INSTANCE;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
            List listMinus = CollectionsKt.minus((Iterable) copyOnWriteArrayList, (Iterable) CollectionsKt.toSet(N5ObrQe.vBdd));
            if (!this.ihueSqAL.isEmpty()) {
                LogUtil logUtil = LogUtil.INSTANCE;
                Objects.toString(this.ihueSqAL);
                logUtil.getClass();
                listMinus = CollectionsKt.minus((Iterable) listMinus, (Iterable) CollectionsKt.toSet(this.ihueSqAL));
            }
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Objects.toString(copyOnWriteArrayList);
            logUtil2.getClass();
            Objects.toString(listMinus);
            if (!listMinus.isEmpty()) {
                if (pu.MY3jR.eLbhX59K == null) {
                    pu.MY3jR.eLbhX59K = new pu.MY3jR();
                }
                pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
                Intrinsics.checkNotNull(mY3jR);
                List rules = mY3jR.aXYSYCVY();
                if (rules.isEmpty()) {
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNullParameter(rules, "rules");
                for (final Rule rule : CollectionsKt.sortedWith(rules, ComparisonsKt.compareBy(Bu.AAnYcst.ihueSqAL, Bu.YcaGN.ihueSqAL))) {
                    Iterator it2 = listMinus.iterator();
                    while (it2.hasNext()) {
                        if (rule.getRuleid() == ((Number) it2.next()).intValue()) {
                            Integer numBoxInt = Boxing.boxInt(rule.getRuleid());
                            String title = rule.getTitle();
                            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                            String strBJd1xA = Ncz6mJ.bJd1xA(NVYHbAY.yDLVZ(), NativeInteractor.INSTANCE.str9());
                            String msg = rule.getMsg();
                            String ruleaction = rule.getRuleaction();
                            String shortdescription = rule.getShortdescription();
                            Intrinsics.checkNotNull(shortdescription);
                            String recommendation = rule.getRecommendation();
                            Intrinsics.checkNotNull(recommendation);
                            String redirecturl = rule.getRedirecturl();
                            Intrinsics.checkNotNull(redirecturl);
                            final Response response = new Response(numBoxInt, title, strBJd1xA, msg, ruleaction, shortdescription, recommendation, redirecturl, rule.getForceCloseTime(), rule.getClearDataFlag(), null, rule.getRuleMessage());
                            if (Intrinsics.areEqual(rule.getRuleaction(), (String) tf9n8a5.KPH7ZX6.ivfTYNl.getValue()) || CollectionsKt.contains(N5ObrQe.vBdd, response.getVulnerabilityCode())) {
                                LogUtil.INSTANCE.getClass();
                            } else {
                                LogUtil logUtil3 = LogUtil.INSTANCE;
                                response.getVulnerabilityCode();
                                logUtil3.getClass();
                                AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
                                if (companion.getCurrentActivity() != null) {
                                    Activity currentActivity = companion.getCurrentActivity();
                                    Intrinsics.checkNotNull(currentActivity);
                                    currentActivity.runOnUiThread(new Runnable() { // from class: Z9.ZnYtB8l
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            DrXCNOo9.ihueSqAL(response, rule);
                                        }
                                    });
                                }
                            }
                            LogUtil logUtil4 = LogUtil.INSTANCE;
                            rule.getRuleid();
                            logUtil4.getClass();
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Exception e10) {
            LogUtil logUtil5 = LogUtil.INSTANCE;
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            logUtil5.error("ScanUtils", "isShowAlertInNxtActivity::Error " + e10, e10);
        }
    }
}
