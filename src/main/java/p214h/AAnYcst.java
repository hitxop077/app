package p214h;

import android.text.TextUtils;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import p306k.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public static final String[] dUI84 = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
    public static final DateFormat oZ7qYn = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final long osx7Pl0E;
    public final Date zDWsfFRp;

    public AAnYcst(String str, String str2, String str3, Date date, long j10, long j11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = date;
        this.ivfTYNl = j10;
        this.osx7Pl0E = j11;
    }

    public static AAnYcst aXYSYCVY(Map map) throws MY3jR {
        dUI84(map);
        try {
            return new AAnYcst((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", oZ7qYn.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis")));
        } catch (NumberFormatException e10) {
            throw new MY3jR("Could not process experiment: one of the durations could not be converted into a long.", e10);
        } catch (ParseException e11) {
            throw new MY3jR("Could not process experiment: parsing experiment start time failed.", e11);
        }
    }

    public static void dUI84(Map map) throws MY3jR {
        ArrayList arrayList = new ArrayList();
        for (String str : dUI84) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new MY3jR(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    public static AAnYcst eszJ2B0a(MY3jR.RFQ3AA8 rfq3aa8) {
        String str = rfq3aa8.zDWsfFRp;
        if (str == null) {
            str = "";
        }
        return new AAnYcst(rfq3aa8.aXYSYCVY, String.valueOf(rfq3aa8.eLbhX59K), str, new Date(rfq3aa8.uTIfLNK0), rfq3aa8.ivfTYNl, rfq3aa8.zPJpxWz);
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public MY3jR.RFQ3AA8 osx7Pl0E(String str) {
        MY3jR.RFQ3AA8 rfq3aa8 = new MY3jR.RFQ3AA8();
        rfq3aa8.eszJ2B0a = str;
        rfq3aa8.uTIfLNK0 = zDWsfFRp();
        rfq3aa8.aXYSYCVY = this.eszJ2B0a;
        rfq3aa8.eLbhX59K = this.aXYSYCVY;
        rfq3aa8.zDWsfFRp = TextUtils.isEmpty(this.eLbhX59K) ? null : this.eLbhX59K;
        rfq3aa8.ivfTYNl = this.ivfTYNl;
        rfq3aa8.zPJpxWz = this.osx7Pl0E;
        return rfq3aa8;
    }

    public long zDWsfFRp() {
        return this.zDWsfFRp.getTime();
    }
}
