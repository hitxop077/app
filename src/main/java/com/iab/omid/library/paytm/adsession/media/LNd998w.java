package com.iab.omid.library.paytm.adsession.media;

import H1.W7Cnq5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final Float aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final RFQ3AA8 zDWsfFRp;

    public LNd998w(boolean z10, Float f10, boolean z11, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = rfq3aa8;
    }

    public static LNd998w aXYSYCVY(boolean z10, RFQ3AA8 rfq3aa8) {
        W7Cnq5.zDWsfFRp(rfq3aa8, "Position is null");
        return new LNd998w(false, null, z10, rfq3aa8);
    }

    public JSONObject eszJ2B0a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.eszJ2B0a);
            if (this.eszJ2B0a) {
                jSONObject.put("skipOffset", this.aXYSYCVY);
            }
            jSONObject.put("autoPlay", this.eLbhX59K);
            jSONObject.put("position", this.zDWsfFRp);
            return jSONObject;
        } catch (JSONException e10) {
            H1.LNd998w.aXYSYCVY("VastProperties: JSON error", e10);
            return jSONObject;
        }
    }
}
