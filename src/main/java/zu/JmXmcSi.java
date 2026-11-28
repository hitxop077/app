package zu;

import Z9.Ncz6mJ;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JmXmcSi extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ boolean yDLVZ;
    public final /* synthetic */ AL02fFI zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmXmcSi(List list, AL02fFI aL02fFI, boolean z10, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = aL02fFI;
        this.yDLVZ = z10;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, List list, boolean z10, RulesConfigResponse rulesConfigResponse) {
        if (rulesConfigResponse != null && StringsKt.equals$default(rulesConfigResponse.getStatus(), "S", false, 2, null)) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            list.size();
            logUtil.getClass();
            if (z10) {
                HashMap map = vu.MY3jR.eszJ2B0a;
                vu.XbU7b.ivfTYNl("locden:");
                return;
            } else {
                HashMap map2 = vu.MY3jR.eszJ2B0a;
                vu.XbU7b.ivfTYNl("skip:");
                return;
            }
        }
        if (rulesConfigResponse != null) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String str = aL02fFI.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            String statusDesc = rulesConfigResponse.getStatusDesc();
            Intrinsics.checkNotNull(statusDesc);
            LogUtil.error$default(logUtil2, str, "callSkipAlertApi:-" + statusDesc, null, 4, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JmXmcSi(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JmXmcSi) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            if (!this.ihueSqAL.isEmpty()) {
                CommonRequest commonRequest = new CommonRequest();
                MkXy0K3 mkXy0K3 = MkXy0K3.eLbhX59K;
                Intrinsics.checkNotNull(mkXy0K3);
                commonRequest.setDeviceDetails(mkXy0K3.ivfTYNl());
                commonRequest.setRequestInfo(MkXy0K3.eLbhX59K != null ? MkXy0K3.zDWsfFRp() : null);
                commonRequest.setClientInfoHandshake(N5ObrQe.tJtGp6b);
                commonRequest.setRuleConfigDTO(this.ihueSqAL);
                LogUtil logUtil = LogUtil.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(this.zhrt.aXYSYCVY, "access$getTAG$p(...)");
                this.ihueSqAL.size();
                logUtil.getClass();
                ClientInfo clientInfo = N5ObrQe.tJtGp6b;
                Integer numBoxInt = clientInfo != null ? Boxing.boxInt(clientInfo.getChannelId()) : null;
                Intrinsics.checkNotNull(numBoxInt);
                commonRequest.setChannelId(numBoxInt.intValue());
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                final AL02fFI aL02fFI = this.zhrt;
                final List list = this.ihueSqAL;
                final boolean z10 = this.yDLVZ;
                Response.Listener listener = new Response.Listener() { // from class: zu.NUIvmoc
                    @Override // com.android.volley.Response.Listener
                    public final void onResponse(Object obj2) {
                        JmXmcSi.ihueSqAL(aL02fFI, list, z10, (RulesConfigResponse) obj2);
                    }
                };
                final AL02fFI aL02fFI2 = this.zhrt;
                final List list2 = this.ihueSqAL;
                final boolean z11 = this.yDLVZ;
                Jg4Z0Io9.qLLw0g(commonRequest, listener, new Response.ErrorListener() { // from class: zu.O5Z56VT6
                    @Override // com.android.volley.Response.ErrorListener
                    public final void onErrorResponse(VolleyError volleyError) {
                        JmXmcSi.ihueSqAL(aL02fFI2, list2, z11, volleyError);
                    }
                });
            }
        } catch (Exception e10) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String str = this.zhrt.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            LogUtil.error$default(logUtil2, str, e10.toString(), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(final AL02fFI aL02fFI, final List list, final boolean z10, VolleyError volleyError) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        if (iEszJ2B0a == 401 && !Ncz6mJ.ivfTYNl) {
            IJQvNt authListener = new IJQvNt(aL02fFI, list);
            Intrinsics.checkNotNullParameter(authListener, "authListener");
            Intrinsics.checkNotNullParameter("ID6", "from");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID6", authListener, null), 2, null);
        }
        if (volleyError != null) {
            Z9.ANa7XE.egsKh(new Runnable() { // from class: zu.AXWzg4r
                @Override // java.lang.Runnable
                public final void run() {
                    JmXmcSi.ihueSqAL(aL02fFI, list, z10);
                }
            }, volleyError);
        }
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, List list, boolean z10) {
        int i10 = KPH7ZX6.rjljd6i;
        if (i10 < 2) {
            KPH7ZX6.rjljd6i = i10 + 1;
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = KPH7ZX6.eszJ2B0a;
            logUtil.getClass();
            aL02fFI.ivfTYNl(list, z10);
        }
    }
}
