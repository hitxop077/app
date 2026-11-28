package p069c5;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import p220h5.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w extends AAnYcst implements RFQ3AA8 {
    public LNd998w(Context context) {
        super(context);
    }

    public static String zDWsfFRp(Map map) {
        if (map == null) {
            return null;
        }
        String str = (String) map.get("error_sdk_app_id");
        String str2 = (String) map.get("error_sdk_mapper");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return Base64.encodeToString((str + SFMiYa.COLON + str2).getBytes(StandardCharsets.UTF_8), 10);
    }

    @Override // p069c5.RFQ3AA8
    public RFQ3AA8 eszJ2B0a(Context context, Object obj, String str, Map map) {
        String strZDWsfFRp = zDWsfFRp(map);
        if (strZDWsfFRp == null) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            rfq3aa8.dUI84(false);
            rfq3aa8.ivfTYNl(true);
            rfq3aa8.osx7Pl0E("Hawkeye credentials missing");
            return rfq3aa8;
        }
        ivfTYNl(obj);
        this.zDWsfFRp = str + "/appdebuganalytics/triggers/save";
        this.eLbhX59K = strZDWsfFRp;
        return eLbhX59K(osx7Pl0E(), null, null);
    }

    public void ivfTYNl(Object obj) {
        this.aXYSYCVY = new Gson().toJson(obj);
    }

    public final MY3jR.C0781MY3jR osx7Pl0E() {
        return MY3jR.eLbhX59K(this.eszJ2B0a, this.zDWsfFRp, this.aXYSYCVY, this.eLbhX59K).ivfTYNl();
    }
}
