package J1;

import C1.SFMiYa;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd extends MY3jR {
    public N1vNRFSd(AAnYcst.InterfaceC0087AAnYcst interfaceC0087AAnYcst, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0087AAnYcst, hashSet, jSONObject, j10);
    }

    @Override // J1.AAnYcst, android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY */
    public void onPostExecute(String str) {
        ivfTYNl(str);
        super.onPostExecute(str);
    }

    public final void ivfTYNl(String str) {
        E1.RFQ3AA8 rfq3aa8IvfTYNl = E1.RFQ3AA8.ivfTYNl();
        if (rfq3aa8IvfTYNl != null) {
            for (SFMiYa sFMiYa : rfq3aa8IvfTYNl.eLbhX59K()) {
                if (this.eLbhX59K.contains(sFMiYa.zDWsfFRp())) {
                    sFMiYa.n84TFkA9().zPJpxWz(str, this.ivfTYNl);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.zDWsfFRp.toString();
    }
}
