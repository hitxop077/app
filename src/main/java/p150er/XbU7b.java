package p150er;

import android.app.Activity;
import com.google.gson.Gson;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.eventflux.sdk.N1vNRFSd;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XbU7b implements Lx1jI {
    public static final XbU7b njNibPNp = new XbU7b();
    public static String vo5p9AUA = "Demo";
    public static final int gmzPK = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dUI84(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final boolean oZ7qYn(final Activity activity, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JQAVH jqavhAXYSYCVY = event.aXYSYCVY();
        HicDZW hicDZWELbhX59K = event.eLbhX59K();
        Objects.toString(jqavhAXYSYCVY);
        Objects.toString(hicDZWELbhX59K);
        try {
            final JSONObject jSONObject = new JSONObject(new Gson().toJson(event.eszJ2B0a()));
            jSONObject.toString();
            activity.runOnUiThread(new Runnable() { // from class: er.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.rjljd6i(activity, jSONObject);
                }
            });
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            activity.runOnUiThread(new Runnable() { // from class: er.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.zPJpxWz(activity, e10);
                }
            });
            return true;
        }
    }

    public static final void rjljd6i(Activity activity, JSONObject jSONObject) {
        Si.MY3jR.mK94T(activity, "received : " + jSONObject + " ");
    }

    public static final void zPJpxWz(Activity activity, Exception exc) {
        Si.MY3jR.mK94T(activity, "exception : " + exc.getMessage() + " ");
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return vo5p9AUA;
    }

    public final void ivfTYNl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        vo5p9AUA = name;
    }

    public final IDClkQ0 osx7Pl0E(List eventTypeList, final Activity context) {
        Intrinsics.checkNotNullParameter(eventTypeList, "eventTypeList");
        Intrinsics.checkNotNullParameter(context, "context");
        return N1vNRFSd.eszJ2B0a.rJCQt16(this, eventTypeList, new Function1() { // from class: er.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.dUI84((MY3jR) obj));
            }
        }, new Function1() { // from class: er.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(XbU7b.oZ7qYn(context, (MY3jR) obj));
            }
        });
    }
}
