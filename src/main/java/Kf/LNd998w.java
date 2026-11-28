package Kf;

import Ef.Lx1jI;
import android.content.Context;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static final net.one97.paytm.pluginupi.common.model.AAnYcst eszJ2B0a(Context context, CWlPQz9u.MY3jR mY3jR) {
        String strOyaOvpOs;
        if (mY3jR == null) {
            return null;
        }
        if (context != null && mY3jR.getArpc() != null && (strOyaOvpOs = VVpVRy.oyaOvpOs(context)) != null) {
            Boolean boolJdF33N = VVpVRy.jdF33N(context);
            Wj.AAnYcst aAnYcstIvfTYNl = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl();
            String arpc = mY3jR.getArpc();
            Intrinsics.checkNotNullExpressionValue(arpc, "getArpc(...)");
            aAnYcstIvfTYNl.oZ7qYn(context, strOyaOvpOs, arpc);
            if (boolJdF33N.booleanValue()) {
                VVpVRy.fIz14cTt(context, Boolean.TRUE);
            }
        }
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        cWlPQz9u.setmDetails(mY3jR);
        aAnYcst.setMobileAppData(cWlPQz9u);
        aAnYcst.setMid(mY3jR.getMid());
        aAnYcst.setOrderId(mY3jR.getOrderId());
        aAnYcst.setBankRRN(mY3jR.getRrn());
        aAnYcst.setMessage(mY3jR.getMessage());
        aAnYcst.setSeqNo(mY3jR.getRequestId());
        aAnYcst.setResponse(mY3jR.getRc());
        aAnYcst.setRetryableTxn(mY3jR.getRetryableTxn());
        String status = mY3jR.getStatus();
        if (status != null) {
            if (StringsKt.equals(status, Lx1jI.FAILURE.getValue(), true)) {
                try {
                    String header = mY3jR.getHeader();
                    if (header != null) {
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String upperCase = header.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        mY3jR.setHeader(upperCase);
                    }
                } catch (Exception e10) {
                    ZKBAd.zDWsfFRp(e10);
                }
                aAnYcst.setSuccess(false);
            } else {
                aAnYcst.setSuccess(true);
            }
        }
        return aAnYcst;
    }
}
