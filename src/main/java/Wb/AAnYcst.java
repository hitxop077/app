package Wb;

import Sb.ResponseData;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.appManager.utility.AppManagerHelper;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final CJRCommonNetworkCall eszJ2B0a(Context context, PaytmCommonApiListener responseHandler, int i10, long j10, long j11, long j12, long j13, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        String fetchDataURL = AppManagerHelper.getImplListener().getFetchDataURL();
        String strANB31q = Lx1jI.aNB31q(context);
        String str2 = fetchDataURL + "pageno=" + i10 + "&pagesize=" + j11 + "&client=" + p015ac.AAnYcst.eszJ2B0a.eszJ2B0a() + "&appVersion=" + strANB31q + "&namespace=" + str;
        boolean z10 = j13 - j10 <= j12;
        if (z10) {
            str2 = str2 + "&version=" + j10;
        }
        String str3 = str2;
        HashMap map = new HashMap();
        map.put(CJRConstants.AUTHORIZATION_VALUE, AppManagerHelper.getImplListener().getAuthValue());
        if (!z10) {
            map.put("fetch_all", "true");
        }
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderEszJ2B0a = MY3jR.eszJ2B0a.eszJ2B0a(context, str3, responseHandler, new ResponseData(null, null, 3, null), map);
        cJRCommonNetworkCallBuilderEszJ2B0a.setType(CJRCommonNetworkCall.MethodType.GET);
        cJRCommonNetworkCallBuilderEszJ2B0a.setRequestQueryParamsMap(new HashMap());
        cJRCommonNetworkCallBuilderEszJ2B0a.setRequestBody(new String());
        cJRCommonNetworkCallBuilderEszJ2B0a.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuilderEszJ2B0a.setmEnableHeaderCaching(false);
        return cJRCommonNetworkCallBuilderEszJ2B0a.build();
    }
}
