package p254i8;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.XR9Xco;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import com.paytmbank.erroranalytics.AAnYcst;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import java.util.Date;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.eventflux.EventType;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final I1KGSb0S eszJ2B0a;

    public RFQ3AA8(I1KGSb0S i1KGSb0S) {
        this.eszJ2B0a = i1KGSb0S;
    }

    public final void aXYSYCVY(VX4rr event) {
        long longFromPref;
        I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        Intrinsics.checkNotNullParameter(event, "event");
        XR9Xco xR9Xco = i1KGSb0S.aXYSYCVY;
        Intrinsics.checkNotNull(xR9Xco);
        ((IJQvNt) xR9Xco.aXYSYCVY.jAM6dcNA()).dUI84(event);
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        RNKsLmd rNKsLmd = I1KGSb0S.zDWsfFRp;
        XR9Xco xR9Xco2 = i1KGSb0S.aXYSYCVY;
        Context context = i1KGSb0S.eszJ2B0a;
        synchronized (rNKsLmd) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    long time = new Date().getTime();
                    if (I1KGSb0S.ivfTYNl == 0) {
                        Intrinsics.checkNotNull(xR9Xco2);
                        xR9Xco2.getClass();
                        if (QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter("pb_db_check_time", "key");
                            longFromPref = BankSharedPrefUtil.INSTANCE.getLongFromPref("pb_db_check_time", 0L);
                        } else {
                            longFromPref = 0;
                        }
                        if (longFromPref == 0) {
                            longFromPref = time;
                        }
                        I1KGSb0S.ivfTYNl = longFromPref;
                        Intrinsics.checkNotNull(xR9Xco2);
                        if (QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter("pb_db_check_time", "key");
                            BankSharedPrefUtil.INSTANCE.putLongInPref("pb_db_check_time", longFromPref);
                        }
                    }
                    long j10 = I1KGSb0S.ivfTYNl;
                    if (j10 != 0 && time - j10 > 480000) {
                        Intrinsics.checkNotNull(xR9Xco2);
                        new XbU7b(xR9Xco2.aXYSYCVY.jAM6dcNA()).eszJ2B0a();
                        I1KGSb0S.ivfTYNl = time;
                        Intrinsics.checkNotNull(xR9Xco2);
                        if (QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter("pb_db_check_time", "key");
                            BankSharedPrefUtil.INSTANCE.putLongInPref("pb_db_check_time", time);
                        }
                    }
                } catch (Exception e10) {
                    if (e10.getMessage() != null) {
                        e10.getMessage();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eLbhX59K(VX4rr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = new JSONObject(event.ivfTYNl);
            String strOptString = jSONObject.optString("flowName");
            String strOptString2 = jSONObject.optString("verticalName");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || !StringsKt.equals(strOptString2, PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.value, true)) {
                return;
            }
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        } catch (Exception unused) {
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
        }
    }

    public final void eszJ2B0a() {
        I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        Context applicationContext = i1KGSb0S.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        p289jd.RFQ3AA8 eventModel = AAnYcst.eszJ2B0a(applicationContext) instanceof XR9Xco.MY3jR.RFQ3AA8 ? new p289jd.RFQ3AA8("UPLOAD_SUCCESS", null) : new p289jd.RFQ3AA8("UPLOAD_FAILED", null);
        AL02fFI aL02fFI = AL02fFI.njNibPNp;
        EventType eventType = EventType.HAWKEYE_UPLOADS;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        n1vNRFSd.yxejkub(aL02fFI, CollectionsKt.listOf(eventType));
        n1vNRFSd.uTIfLNK0(aL02fFI, eventType, eventModel);
        n1vNRFSd.bsO5Vo(aL02fFI);
    }
}
