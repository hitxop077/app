package Mi;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.eventflux.sdk.Lx1jI;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.phoenix.PhoenixManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements Lx1jI {
    public static final N1vNRFSd njNibPNp = new N1vNRFSd();
    public static String vo5p9AUA = "";
    public static final int gmzPK = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ivfTYNl(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final boolean osx7Pl0E(Context context, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        JQAVH jqavhAXYSYCVY = event.aXYSYCVY();
        HicDZW hicDZWELbhX59K = event.eLbhX59K();
        Objects.toString(jqavhAXYSYCVY);
        Objects.toString(hicDZWELbhX59K);
        try {
            PhoenixManager.sendDataOnSubscribeEvent("paytmSubscribeEvent", new JSONObject(new Gson().toJson(event.eszJ2B0a())), context);
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return true;
        }
    }

    public final void eLbhX59K(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        vo5p9AUA = name;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return vo5p9AUA;
    }

    public final IDClkQ0 zDWsfFRp(List eventTypeList, final Context activity) {
        Intrinsics.checkNotNullParameter(eventTypeList, "eventTypeList");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, eventTypeList, new Function1() { // from class: Mi.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(N1vNRFSd.ivfTYNl((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: Mi.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(N1vNRFSd.osx7Pl0E(activity, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
    }
}
