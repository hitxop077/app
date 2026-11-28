package J1;

import C1.SFMiYa;
import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class XbU7b extends MY3jR {
    public XbU7b(AAnYcst.InterfaceC0087AAnYcst interfaceC0087AAnYcst, HashSet hashSet, JSONObject jSONObject, long j10) {
        super(interfaceC0087AAnYcst, hashSet, jSONObject, j10);
    }

    private void ivfTYNl(String str) {
        E1.RFQ3AA8 rfq3aa8IvfTYNl = E1.RFQ3AA8.ivfTYNl();
        if (rfq3aa8IvfTYNl != null) {
            for (SFMiYa sFMiYa : rfq3aa8IvfTYNl.eLbhX59K()) {
                if (this.eLbhX59K.contains(sFMiYa.zDWsfFRp())) {
                    sFMiYa.n84TFkA9().mTWLV(str, this.ivfTYNl);
                }
            }
        }
    }

    @Override // J1.AAnYcst, android.os.AsyncTask
    /* JADX INFO: renamed from: aXYSYCVY */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            ivfTYNl(str);
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (H1.RFQ3AA8.n84TFkA9(this.zDWsfFRp, this.aXYSYCVY.a())) {
            return null;
        }
        this.aXYSYCVY.eszJ2B0a(this.zDWsfFRp);
        return this.zDWsfFRp.toString();
    }
}
