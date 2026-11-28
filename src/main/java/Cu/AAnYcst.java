package Cu;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst {
    public Activity aXYSYCVY;
    public String eszJ2B0a;

    public AAnYcst(String str, Activity activity) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = activity;
    }

    @JavascriptInterface
    public int androidVersion() {
        return Build.VERSION.SDK_INT;
    }

    @JavascriptInterface
    public String getJwtToken() {
        return this.eszJ2B0a;
    }

    @JavascriptInterface
    public void sdkCallback(String str) {
        Bundle bundle;
        try {
            JSONObject jSONObject = new JSONObject(str);
            bundle = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.getString(next));
            }
        } catch (JSONException unused) {
            bundle = null;
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        this.aXYSYCVY.setResult(-1, intent);
        this.aXYSYCVY.finish();
    }
}
