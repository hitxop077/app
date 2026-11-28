package zu;

import Z9.Ncz6mJ;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.Iterator;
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
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonResponse;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AfGFIA extends SuspendLambda implements Function2 {
    public final /* synthetic */ List ihueSqAL;
    public final /* synthetic */ AL02fFI zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfGFIA(List list, Continuation continuation, AL02fFI aL02fFI) {
        super(2, continuation);
        this.ihueSqAL = list;
        this.zhrt = aL02fFI;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, List list) {
        int i10 = KPH7ZX6.zPJpxWz;
        if (i10 < 2) {
            KPH7ZX6.zPJpxWz = i10 + 1;
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = KPH7ZX6.eszJ2B0a;
            logUtil.getClass();
            aL02fFI.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new AfGFIA(list, null, aL02fFI), 2, null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AfGFIA(this.ihueSqAL, continuation, this.zhrt);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new AfGFIA(this.ihueSqAL, (Continuation) obj2, this.zhrt).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            List list = this.ihueSqAL;
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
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
                final List list2 = this.ihueSqAL;
                Response.Listener listener = new Response.Listener() { // from class: zu.ZKBAd
                    @Override // com.android.volley.Response.Listener
                    public final void onResponse(Object obj2) {
                        AfGFIA.ihueSqAL(aL02fFI, list2, (CommonResponse) obj2);
                    }
                };
                final AL02fFI aL02fFI2 = this.zhrt;
                final List list3 = this.ihueSqAL;
                jg4Z0Io9.q1ORKN(commonRequest, listener, new Response.ErrorListener() { // from class: zu.EY5bX
                    @Override // com.android.volley.Response.ErrorListener
                    public final void onErrorResponse(VolleyError volleyError) {
                        AfGFIA.ihueSqAL(aL02fFI2, list3, volleyError);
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

    public static final void ihueSqAL(AL02fFI aL02fFI, List list, CommonResponse commonResponse) {
        if (commonResponse != null && StringsKt.equals$default(commonResponse.getStatus(), "S", false, 2, null)) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            list.size();
            logUtil.getClass();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                vu.MY3jR.eLbhX59K((Rule) it2.next());
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new H8UuVVi(list, null, aL02fFI), 2, null);
            return;
        }
        if (commonResponse != null) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            String str = aL02fFI.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            String statusDesc = commonResponse.getStatusDesc();
            Intrinsics.checkNotNull(statusDesc);
            LogUtil.error$default(logUtil2, str, "RulesResult: failure ===>>: response: " + statusDesc, null, 4, null);
        }
    }

    public static final void ihueSqAL(final AL02fFI aL02fFI, final List list, VolleyError volleyError) {
        String str;
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        int iEszJ2B0a = F2eIDhA8.eszJ2B0a(volleyError);
        if (iEszJ2B0a == 401) {
            if (Ncz6mJ.ivfTYNl) {
                return;
            }
            Ctz0A authListener = new Ctz0A(aL02fFI, list);
            Intrinsics.checkNotNullParameter(authListener, "authListener");
            Intrinsics.checkNotNullParameter("ID10", "from");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(iEszJ2B0a, "ID10", authListener, null), 2, null);
            return;
        }
        if (volleyError != null) {
            String message = volleyError.getMessage();
            String localizedMessage = volleyError.getLocalizedMessage();
            String string = localizedMessage != null ? localizedMessage.toString() : null;
            NetworkResponse networkResponse = volleyError.networkResponse;
            str = volleyError + "|" + message + "|" + string + "|" + (networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null);
            Z9.ANa7XE.egsKh(new Runnable() { // from class: zu.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    AfGFIA.ihueSqAL(aL02fFI, list);
                }
            }, volleyError);
        } else {
            str = "";
        }
        N5ObrQe n5ObrQe = aL02fFI.eszJ2B0a;
        if (str.length() == 0) {
            str = "error msg is empty";
        }
        n5ObrQe.yDLVZ(new p021ai.protectt.app.security.shouldnotobfuscated.dto.Response(-9, "F", "callRulesResult errorcode else Error code: " + iEszJ2B0a + "||" + ((Object) str)));
    }
}
