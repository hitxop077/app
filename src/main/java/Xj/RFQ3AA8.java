package Xj;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.android.volley.VolleyError;
import java.util.List;
import java.util.Map;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface RFQ3AA8 {
    static /* synthetic */ void d3penA(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, String[] strArr, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logAnalyticsEvent");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        rfq3aa8.ceTXybVl(str, str2, str3, str4, str5, strArr);
    }

    void ceTXybVl(String str, String str2, String str3, String str4, String str5, String... strArr);

    Zj.MY3jR.AAnYcst eImdmIyv();

    boolean eTQUrp(String str, String str2, String str3);

    String egsKh();

    boolean fk0tr();

    void gA0EO(Activity activity, String str, Fragment fragment, Bundle bundle, Exception exc, boolean z10, boolean z11, int i10);

    Context getApplicationContext();

    Boolean isStaging();

    ContextWrapper ivfTYNl(Context context);

    void jdF33N(PaytmActivity paytmActivity, Zj.RFQ3AA8 rfq3aa8, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6);

    void mK94T(Activity activity, VolleyError volleyError, String str, Bundle bundle, String str2);

    Map q1ORKN(List list, String str, String str2);

    void rJCQt16(String str, String str2, Throwable th2);

    void z3luKc(String str, String str2, String str3, String str4, String str5);

    void zPJpxWz(Map map);
}
