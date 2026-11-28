package com.iab.omid.library.paytm.adsession.media;

import C1.SFMiYa;
import E1.GU39Hcg;
import H1.W7Cnq5;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final SFMiYa eszJ2B0a;

    public AAnYcst(SFMiYa sFMiYa) {
        this.eszJ2B0a = sFMiYa;
    }

    public static AAnYcst dUI84(C1.AAnYcst aAnYcst) {
        SFMiYa sFMiYa = (SFMiYa) aAnYcst;
        W7Cnq5.zDWsfFRp(aAnYcst, "AdSession is null");
        W7Cnq5.qLLw0g(sFMiYa);
        W7Cnq5.oZ7qYn(sFMiYa);
        W7Cnq5.dUI84(sFMiYa);
        W7Cnq5.uTIfLNK0(sFMiYa);
        AAnYcst aAnYcst2 = new AAnYcst(sFMiYa);
        sFMiYa.n84TFkA9().oZ7qYn(aAnYcst2);
        return aAnYcst2;
    }

    public void aXYSYCVY() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("bufferFinish");
    }

    public void eLbhX59K() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("bufferStart");
    }

    public void eszJ2B0a(MY3jR mY3jR) {
        W7Cnq5.zDWsfFRp(mY3jR, "InteractionType is null");
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject, "interactionType", mY3jR);
        this.eszJ2B0a.n84TFkA9().qLLw0g("adUserInteraction", jSONObject);
    }

    public final void ivfTYNl(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
    }

    public void oZ7qYn() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("firstQuartile");
    }

    public final void osx7Pl0E(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    public void q1ORKN(float f10, float f11) {
        ivfTYNl(f10);
        osx7Pl0E(f11);
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject, "duration", Float.valueOf(f10));
        H1.RFQ3AA8.rjljd6i(jSONObject, "mediaPlayerVolume", Float.valueOf(f11));
        H1.RFQ3AA8.rjljd6i(jSONObject, "deviceVolume", Float.valueOf(GU39Hcg.ivfTYNl().zDWsfFRp()));
        this.eszJ2B0a.n84TFkA9().qLLw0g("start", jSONObject);
    }

    public void qLLw0g() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("resume");
    }

    public void rjljd6i() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("midpoint");
    }

    public void uTIfLNK0() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("thirdQuartile");
    }

    public void uYRSwDm(float f10) {
        osx7Pl0E(f10);
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        H1.RFQ3AA8.rjljd6i(jSONObject, "mediaPlayerVolume", Float.valueOf(f10));
        H1.RFQ3AA8.rjljd6i(jSONObject, "deviceVolume", Float.valueOf(GU39Hcg.ivfTYNl().zDWsfFRp()));
        this.eszJ2B0a.n84TFkA9().qLLw0g("volumeChange", jSONObject);
    }

    public void zDWsfFRp() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("complete");
    }

    public void zPJpxWz() {
        W7Cnq5.eLbhX59K(this.eszJ2B0a);
        this.eszJ2B0a.n84TFkA9().rjljd6i("pause");
    }
}
