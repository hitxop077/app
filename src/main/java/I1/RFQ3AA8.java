package I1;

import J1.N1vNRFSd;
import J1.XbU7b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements J1.AAnYcst.InterfaceC0087AAnYcst {
    public final J1.RFQ3AA8 aXYSYCVY;
    public JSONObject eszJ2B0a;

    public RFQ3AA8(J1.RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY = rfq3aa8;
    }

    @Override // J1.AAnYcst.InterfaceC0087AAnYcst
    public JSONObject a() {
        return this.eszJ2B0a;
    }

    public void aXYSYCVY(JSONObject jSONObject, HashSet hashSet, long j10) {
        this.aXYSYCVY.eLbhX59K(new N1vNRFSd(this, hashSet, jSONObject, j10));
    }

    public void eLbhX59K() {
        this.aXYSYCVY.eLbhX59K(new J1.LNd998w(this));
    }

    @Override // J1.AAnYcst.InterfaceC0087AAnYcst
    public void eszJ2B0a(JSONObject jSONObject) {
        this.eszJ2B0a = jSONObject;
    }

    public void zDWsfFRp(JSONObject jSONObject, HashSet hashSet, long j10) {
        this.aXYSYCVY.eLbhX59K(new XbU7b(this, hashSet, jSONObject, j10));
    }
}
