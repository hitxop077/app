package tf9n8a5;

import Z9.MwFCYRl;
import android.content.Context;
import com.google.gson.Gson;
import java.lang.reflect.Method;
import java.util.HashMap;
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
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UhFXwfhx extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UhFXwfhx(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UhFXwfhx(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new UhFXwfhx(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objRjljd6i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.H8UuVVi h8UuVVi = SFMiYa.ivfTYNl;
            this.ihueSqAL = 1;
            objRjljd6i = h8UuVVi.rjljd6i(this);
            if (objRjljd6i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objRjljd6i = obj;
        }
        if (!((Boolean) objRjljd6i).booleanValue()) {
            Rule rule = this.zhrt;
            if (rule != null) {
                V9.U080F.aXYSYCVY(rule);
            }
            return Unit.INSTANCE;
        }
        try {
            Class cls = SFMiYa.eLbhX59K;
            Method method = cls != null ? cls.getMethod(String.valueOf(this.zhrt.getMethodname()), Context.class) : null;
            String str = (String) (method != null ? method.invoke(SFMiYa.aXYSYCVY, this.yDLVZ) : null);
            if (str != null && str.length() != 0) {
                Response response = new Response(Boxing.boxInt(Integer.parseInt((String) StringsKt.split$default((CharSequence) str.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(0))), (String) StringsKt.split$default((CharSequence) str.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(1), (String) StringsKt.split$default((CharSequence) str.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(2), (String) StringsKt.split$default((CharSequence) str.toString(), new String[]{"|-|"}, false, 0, 6, (Object) null).get(3));
                LogUtil logUtil = LogUtil.INSTANCE;
                new Gson().toJson(response);
                logUtil.getClass();
                Integer vulnerabilityCode = response.getVulnerabilityCode();
                if (vulnerabilityCode != null && vulnerabilityCode.intValue() == 6) {
                    Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
                    Z9.Ncz6mJ.eImdmIyv(this.zhrt, str);
                } else {
                    String vulnerabilityResponse = response.getVulnerabilityResponse();
                    Z9.Ncz6mJ ncz6mJ2 = Z9.Ncz6mJ.eszJ2B0a;
                    Context context = this.yDLVZ;
                    NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
                    if (StringsKt.equals$default(vulnerabilityResponse, Z9.Ncz6mJ.bJd1xA(context, nativeInteractor.str9()), false, 2, null)) {
                        this.zhrt.setMobileSessionID(vu.U080F.aXYSYCVY("", "app_protectt_uniqueMobileSessionID").toString());
                        this.zhrt.setThreatDateAndTime(Z9.Ncz6mJ.aNB31q());
                        this.zhrt.setThreatDetectedFlag(vu.U080F.aXYSYCVY("online", "app_protectt_threatDetectedFlag").toString());
                        Integer vulnerabilityCode2 = response.getVulnerabilityCode();
                        String title = this.zhrt.getTitle();
                        String vulnerabilityResponse2 = response.getVulnerabilityResponse();
                        String msg = this.zhrt.getMsg();
                        String ruleaction = this.zhrt.getRuleaction();
                        String shortdescription = this.zhrt.getShortdescription();
                        Intrinsics.checkNotNull(shortdescription);
                        String recommendation = this.zhrt.getRecommendation();
                        Intrinsics.checkNotNull(recommendation);
                        String redirecturl = this.zhrt.getRedirecturl();
                        Intrinsics.checkNotNull(redirecturl);
                        Response response2 = new Response(vulnerabilityCode2, title, vulnerabilityResponse2, msg, ruleaction, shortdescription, recommendation, redirecturl, this.zhrt.getForceCloseTime(), this.zhrt.getClearDataFlag(), null, this.zhrt.getRuleMessage());
                        this.zhrt.setResult(str);
                        String ruleaction2 = this.zhrt.getRuleaction();
                        Lazy lazy = KPH7ZX6.ivfTYNl;
                        if (!Intrinsics.areEqual(ruleaction2, (String) lazy.getValue()) && !CollectionsKt.contains(N5ObrQe.vBdd, response2.getVulnerabilityCode()) && !CollectionsKt.contains(N5ObrQe.jN7PT, response2.getVulnerabilityCode())) {
                            HashMap map = MwFCYRl.aXYSYCVY;
                            Z9.WK4bFH.eszJ2B0a().eLbhX59K(this.zhrt);
                            N5ObrQe n5ObrQe = N5ObrQe.jEgI;
                            if (n5ObrQe != null) {
                                n5ObrQe.xqdx76rP(response2);
                            }
                        } else if (Intrinsics.areEqual(this.zhrt.getRuleaction(), (String) lazy.getValue())) {
                            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                            Integer vulnerabilityCode3 = response2.getVulnerabilityCode();
                            Intrinsics.checkNotNull(vulnerabilityCode3);
                            vulnerabilityCode3.getClass();
                            CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                            if (!copyOnWriteArrayList.contains(vulnerabilityCode3)) {
                                copyOnWriteArrayList.add(vulnerabilityCode3);
                            }
                            HashMap map2 = MwFCYRl.aXYSYCVY;
                            Z9.WK4bFH.eszJ2B0a().eLbhX59K(this.zhrt);
                        }
                    } else if (StringsKt.equals$default(response.getVulnerabilityResponse(), Z9.Ncz6mJ.bJd1xA(this.yDLVZ, nativeInteractor.str3()), false, 2, null)) {
                        Integer vulnerabilityCode4 = response.getVulnerabilityCode();
                        String title2 = this.zhrt.getTitle();
                        String vulnerabilityResponse3 = response.getVulnerabilityResponse();
                        String msg2 = this.zhrt.getMsg();
                        String ruleaction3 = this.zhrt.getRuleaction();
                        String shortdescription2 = this.zhrt.getShortdescription();
                        Intrinsics.checkNotNull(shortdescription2);
                        String recommendation2 = this.zhrt.getRecommendation();
                        Intrinsics.checkNotNull(recommendation2);
                        String redirecturl2 = this.zhrt.getRedirecturl();
                        Intrinsics.checkNotNull(redirecturl2);
                        Response response3 = new Response(vulnerabilityCode4, title2, vulnerabilityResponse3, msg2, ruleaction3, shortdescription2, recommendation2, redirecturl2, this.zhrt.getForceCloseTime(), this.zhrt.getClearDataFlag(), null, this.zhrt.getRuleMessage());
                        N5ObrQe n5ObrQe2 = N5ObrQe.jEgI;
                        if (n5ObrQe2 != null) {
                            n5ObrQe2.g7XfShe(response3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
