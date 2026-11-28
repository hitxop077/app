package net.one97.paytm;

import android.webkit.JavascriptInterface;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MwFCYRl {
    public MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(int i10);
    }

    public MwFCYRl(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        if (this.eszJ2B0a == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.has(HawkEyeUtils.FUNCTION_NAME) ? jSONObject.getString(HawkEyeUtils.FUNCTION_NAME) : "";
            if (string.hashCode() == -1111243300 && string.equals("onBackPressed")) {
                this.eszJ2B0a.eszJ2B0a(1);
            }
        } catch (Exception unused) {
        }
    }
}
