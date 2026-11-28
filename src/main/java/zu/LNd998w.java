package zu;

import Z9.MwFCYRl;
import Z9.Ncz6mJ;
import android.content.pm.PackageManager;
import android.provider.Settings;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w extends SuspendLambda implements Function2 {
    public final /* synthetic */ Rule ihueSqAL;
    public final /* synthetic */ AL02fFI yDLVZ;
    public final /* synthetic */ int zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(Rule rule, int i10, AL02fFI aL02fFI, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = rule;
        this.zhrt = i10;
        this.yDLVZ = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, Rule rule, CommonResponse commonResponse) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        commonResponse.getStatus();
        rule.getRuleid();
        rule.getResult();
        logUtil.getClass();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LNd998w(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LNd998w) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            CommonRequest commonRequest = new CommonRequest();
            DeviceDetails deviceDetails = new DeviceDetails(null, 1, null);
            String str = KPH7ZX6.aXYSYCVY;
            deviceDetails.setOs(str);
            deviceDetails.setOsVersion(str);
            deviceDetails.setOsCategory(PaymentBankConstants.EXTRA_ALL_SLFD);
            deviceDetails.setWifiMac("02:00:00:00:00:00");
            deviceDetails.setAppGenId("1");
            deviceDetails.setDeviceModel(KPH7ZX6.eszJ2B0a);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            deviceDetails.setDeviceId(Settings.Secure.getString(NVYHbAY.yDLVZ().getContentResolver(), "android_id"));
            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = NVYHbAY.yDLVZ().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ArrayList arrayListEszJ2B0a = T9.AAnYcst.eszJ2B0a(packageManager, packageName);
            Intrinsics.checkNotNull(arrayListEszJ2B0a);
            deviceDetails.setTrust((String) arrayListEszJ2B0a.get(0));
            commonRequest.setDeviceDetails(deviceDetails);
            commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
            Rule rule = this.ihueSqAL;
            if (rule == null) {
                rule = (Rule) MapsKt.getValue(MwFCYRl.aXYSYCVY, Boxing.boxInt(this.zhrt));
            }
            if (rule.getRuleid() == this.zhrt) {
                final Rule rule2 = new Rule();
                rule2.setRuleid(rule.getRuleid());
                rule2.setRuleaction(rule.getRuleaction());
                rule2.setMdyDate(rule.getMdyDate());
                rule2.setPostStatus(rule.getPostStatus());
                rule2.setResult(rule.getResult() + "@@" + Ncz6mJ.m7KrVcu());
                rule2.setMobileSessionID(rule.getMobileSessionID());
                rule2.setThreatDetectedFlag(rule.getThreatDetectedFlag());
                rule2.setThreatDateAndTime(rule.getThreatDateAndTime());
                commonRequest.setRuleConfigDTO(CollectionsKt.mutableListOf(rule2));
                ClientInfo clientInfo = N5ObrQe.tJtGp6b;
                Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
                Intrinsics.checkNotNull(numBoxInt);
                commonRequest.setChannelId(numBoxInt.intValue());
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                final AL02fFI aL02fFI = this.yDLVZ;
                Response.Listener listener = new Response.Listener() { // from class: zu.AAnYcst
                    @Override // com.android.volley.Response.Listener
                    public final void onResponse(Object obj2) {
                        LNd998w.ihueSqAL(aL02fFI, rule2, (CommonResponse) obj2);
                    }
                };
                final AL02fFI aL02fFI2 = this.yDLVZ;
                jg4Z0Io9.uYRSwDm(commonRequest, listener, new Response.ErrorListener() { // from class: zu.RFQ3AA8
                    @Override // com.android.volley.Response.ErrorListener
                    public final void onErrorResponse(VolleyError volleyError) {
                        LNd998w.ihueSqAL(aL02fFI2, volleyError);
                    }
                });
            } else {
                LogUtil logUtil = LogUtil.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(this.yDLVZ.aXYSYCVY, "access$getTAG$p(...)");
                logUtil.getClass();
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String str2 = this.yDLVZ.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            LogUtil.error$default(logUtil2, str2, e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, VolleyError volleyError) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
    }
}
