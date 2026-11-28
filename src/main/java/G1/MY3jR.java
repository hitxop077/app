package G1;

import C1.LNd998w;
import C1.SFMiYa;
import C1.VVpVRy;
import E1.W7Cnq5;
import H1.XbU7b;
import android.webkit.WebView;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public C1.MY3jR aXYSYCVY;
    public com.iab.omid.library.paytm.adsession.media.AAnYcst eLbhX59K;
    public K1.AAnYcst eszJ2B0a;
    public long ivfTYNl;
    public EnumC0052MY3jR zDWsfFRp;

    /* JADX INFO: renamed from: G1.MY3jR$MY3jR, reason: collision with other inner class name */
    public enum EnumC0052MY3jR {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public MY3jR() {
        eszJ2B0a();
        this.eszJ2B0a = new K1.AAnYcst(null);
    }

    public void aXYSYCVY(float f10) {
        W7Cnq5.eszJ2B0a().eLbhX59K(bsO5Vo(), f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebView bsO5Vo() {
        return (WebView) this.eszJ2B0a.get();
    }

    public void dUI84(WebView webView) {
        this.eszJ2B0a = new K1.AAnYcst(webView);
    }

    public void eLbhX59K(C1.MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public void eszJ2B0a() {
        this.ivfTYNl = XbU7b.aXYSYCVY();
        this.zDWsfFRp = EnumC0052MY3jR.AD_STATE_IDLE;
    }

    public void ivfTYNl(SFMiYa sFMiYa, LNd998w lNd998w) {
        osx7Pl0E(sFMiYa, lNd998w, null);
    }

    public com.iab.omid.library.paytm.adsession.media.AAnYcst jAM6dcNA() {
        return this.eLbhX59K;
    }

    public void mTWLV(String str, long j10) {
        if (j10 >= this.ivfTYNl) {
            this.zDWsfFRp = EnumC0052MY3jR.AD_STATE_VISIBLE;
            W7Cnq5.eszJ2B0a().zDWsfFRp(bsO5Vo(), str);
        }
    }

    public void n84TFkA9() {
        W7Cnq5.eszJ2B0a().q1ORKN(bsO5Vo());
    }

    public void oZ7qYn(com.iab.omid.library.paytm.adsession.media.AAnYcst aAnYcst) {
        this.eLbhX59K = aAnYcst;
    }

    public void osx7Pl0E(SFMiYa sFMiYa, LNd998w lNd998w, JSONObject jSONObject) {
        String strZDWsfFRp = sFMiYa.zDWsfFRp();
        JSONObject jSONObject2 = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject2, "environment", CJRConstants.APP);
        H1.RFQ3AA8.rjljd6i(jSONObject2, "adSessionType", lNd998w.eLbhX59K());
        H1.RFQ3AA8.rjljd6i(jSONObject2, "deviceInfo", H1.AAnYcst.zDWsfFRp());
        H1.RFQ3AA8.rjljd6i(jSONObject2, "deviceCategory", H1.MY3jR.eszJ2B0a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        H1.RFQ3AA8.rjljd6i(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject3, "partnerName", lNd998w.oZ7qYn().aXYSYCVY());
        H1.RFQ3AA8.rjljd6i(jSONObject3, "partnerVersion", lNd998w.oZ7qYn().eLbhX59K());
        H1.RFQ3AA8.rjljd6i(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject4, "libraryVersion", "1.4.8-Paytm");
        H1.RFQ3AA8.rjljd6i(jSONObject4, "appId", E1.XbU7b.eLbhX59K().eszJ2B0a().getApplicationContext().getPackageName());
        H1.RFQ3AA8.rjljd6i(jSONObject2, CJRConstants.APP, jSONObject4);
        if (lNd998w.zDWsfFRp() != null) {
            H1.RFQ3AA8.rjljd6i(jSONObject2, "contentUrl", lNd998w.zDWsfFRp());
        }
        if (lNd998w.ivfTYNl() != null) {
            H1.RFQ3AA8.rjljd6i(jSONObject2, "customReferenceData", lNd998w.ivfTYNl());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VVpVRy vVpVRy : lNd998w.rjljd6i()) {
            H1.RFQ3AA8.rjljd6i(jSONObject5, vVpVRy.eLbhX59K(), vVpVRy.zDWsfFRp());
        }
        W7Cnq5.eszJ2B0a().dUI84(bsO5Vo(), strZDWsfFRp, jSONObject2, jSONObject5, jSONObject);
    }

    public void oyaOvpOs() {
        W7Cnq5.eszJ2B0a().aXYSYCVY(bsO5Vo());
    }

    public void q1ORKN(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        W7Cnq5.eszJ2B0a().mTWLV(bsO5Vo(), jSONObject);
    }

    public void qLLw0g(String str, JSONObject jSONObject) {
        W7Cnq5.eszJ2B0a().osx7Pl0E(bsO5Vo(), str, jSONObject);
    }

    public C1.MY3jR rJCQt16() {
        return this.aXYSYCVY;
    }

    public void rjljd6i(String str) {
        W7Cnq5.eszJ2B0a().osx7Pl0E(bsO5Vo(), str, null);
    }

    public boolean rtsRj() {
        return this.eszJ2B0a.get() != 0;
    }

    public void sMxPLer() {
        W7Cnq5.eszJ2B0a().yxejkub(bsO5Vo());
    }

    public void uTIfLNK0(JSONObject jSONObject) {
        W7Cnq5.eszJ2B0a().uYRSwDm(bsO5Vo(), jSONObject);
    }

    public void uYRSwDm(boolean z10) {
        if (rtsRj()) {
            W7Cnq5.eszJ2B0a().uTIfLNK0(bsO5Vo(), z10 ? "foregrounded" : "backgrounded");
        }
    }

    public void yxejkub() {
        this.eszJ2B0a.clear();
    }

    public void zDWsfFRp(C1.RFQ3AA8 rfq3aa8) {
        W7Cnq5.eszJ2B0a().zPJpxWz(bsO5Vo(), rfq3aa8.zDWsfFRp());
    }

    public void zPJpxWz(String str, long j10) {
        if (j10 >= this.ivfTYNl) {
            EnumC0052MY3jR enumC0052MY3jR = this.zDWsfFRp;
            EnumC0052MY3jR enumC0052MY3jR2 = EnumC0052MY3jR.AD_STATE_NOTVISIBLE;
            if (enumC0052MY3jR != enumC0052MY3jR2) {
                this.zDWsfFRp = enumC0052MY3jR2;
                W7Cnq5.eszJ2B0a().zDWsfFRp(bsO5Vo(), str);
            }
        }
    }

    public void c1pvtY() {
    }
}
