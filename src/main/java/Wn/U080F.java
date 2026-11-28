package Wn;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.android.volley.VolleyError;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.upi.GMtmhHQ;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F implements Xj.RFQ3AA8 {
    public static final U080F eszJ2B0a = new U080F();

    @Override // Xj.RFQ3AA8
    public void ceTXybVl(String str, String str2, String str3, String str4, String str5, String... label) {
        Intrinsics.checkNotNullParameter(label, "label");
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a == null) {
            return;
        }
        AnalyticsEventBuilder analyticsEventBuilderValue = QChIE25g.zDWsfFRp().aXYSYCVY(str).category(str2).action(str3).screenName(str5).value(str4);
        if (!(label.length == 0)) {
            int i10 = 0;
            for (String str6 : label) {
                i10++;
                analyticsEventBuilderValue.label(i10, str6);
            }
        }
        analyticsEventBuilderValue.logMoneyTransferEvent(gMtmhHQEszJ2B0a.getApplicationContext());
    }

    @Override // Xj.RFQ3AA8
    public Zj.MY3jR.AAnYcst eImdmIyv() {
        Zj.MY3jR.AAnYcst aAnYcstEImdmIyv;
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        return (gMtmhHQEszJ2B0a == null || (aAnYcstEImdmIyv = gMtmhHQEszJ2B0a.eImdmIyv()) == null) ? Zj.MY3jR.AAnYcst.RELEASE : aAnYcstEImdmIyv;
    }

    @Override // Xj.RFQ3AA8
    public boolean eTQUrp(String str, String str2, String str3) {
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        Boolean boolETQUrp = gMtmhHQEszJ2B0a.eTQUrp(str, str2, str3);
        if (boolETQUrp != null) {
            return boolETQUrp.booleanValue();
        }
        return false;
    }

    @Override // Xj.RFQ3AA8
    public String egsKh() {
        return "pre-approved";
    }

    public final GMtmhHQ eszJ2B0a() {
        return N1vNRFSd.eszJ2B0a();
    }

    @Override // Xj.RFQ3AA8
    public boolean fk0tr() {
        return N1vNRFSd.aXYSYCVY();
    }

    @Override // Xj.RFQ3AA8
    public void gA0EO(Activity activity, String str, Fragment fragment, Bundle bundle, Exception exc, boolean z10, boolean z11, int i10) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Qn.AAnYcst aAnYcstEszJ2B0a = QChIE25g.zDWsfFRp().eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.hOK23P5(activity, str, bundle, exc, z10, z11, i10);
        }
    }

    @Override // Xj.RFQ3AA8
    public Context getApplicationContext() {
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a != null) {
            return gMtmhHQEszJ2B0a.getApplicationContext();
        }
        return null;
    }

    @Override // Xj.RFQ3AA8
    public Boolean isStaging() {
        Boolean boolIsStaging;
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        return Boolean.valueOf((gMtmhHQEszJ2B0a == null || (boolIsStaging = gMtmhHQEszJ2B0a.isStaging()) == null) ? false : boolIsStaging.booleanValue());
    }

    @Override // Xj.RFQ3AA8
    public ContextWrapper ivfTYNl(Context context) {
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a != null) {
            return gMtmhHQEszJ2B0a.ivfTYNl(context);
        }
        return null;
    }

    @Override // Xj.RFQ3AA8
    public void jdF33N(PaytmActivity paytmActivity, Zj.RFQ3AA8 rfq3aa8, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String pspID, String str5) {
        String string;
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (paytmActivity != null && gMtmhHQEszJ2B0a != null) {
            gMtmhHQEszJ2B0a.jdF33N(paytmActivity, rfq3aa8, bool, bool2, str, str2, str3, str4, pspID, str5);
        } else if (rfq3aa8 != null) {
            if (paytmActivity == null || (string = paytmActivity.getString(Gyx10a.something_went_wrong_cl_lib)) == null) {
                string = "";
            }
            rfq3aa8.onError(string);
        }
    }

    @Override // Xj.RFQ3AA8
    public void mK94T(Activity activity, VolleyError volleyError, String str, Bundle bundle, String str2) {
        QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(activity, volleyError, str, bundle, str2);
    }

    @Override // Xj.RFQ3AA8
    public Map q1ORKN(List list, String str, String str2) {
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a != null) {
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            Map mapQ1ORKN = gMtmhHQEszJ2B0a.q1ORKN(list, str, str2);
            if (mapQ1ORKN != null) {
                return mapQ1ORKN;
            }
        }
        return MapsKt.emptyMap();
    }

    @Override // Xj.RFQ3AA8
    public void rJCQt16(String str, String str2, Throwable th2) {
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a != null) {
            gMtmhHQEszJ2B0a.rJCQt16(str, str2, th2);
        }
    }

    @Override // Xj.RFQ3AA8
    public void z3luKc(String eventName, String category, String action, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a == null) {
            return;
        }
        QChIE25g.zDWsfFRp().aXYSYCVY(eventName).category(category).action(action).label(4, str).label(5, str2).logMoneyTransferEvent(gMtmhHQEszJ2B0a.getApplicationContext());
    }

    @Override // Xj.RFQ3AA8
    public void zPJpxWz(Map map) {
        GMtmhHQ gMtmhHQEszJ2B0a = eszJ2B0a();
        if (gMtmhHQEszJ2B0a != null) {
            gMtmhHQEszJ2B0a.zPJpxWz(map);
        }
    }
}
