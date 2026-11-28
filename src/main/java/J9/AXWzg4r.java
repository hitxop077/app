package J9;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AXWzg4r {
    public final WebView aXYSYCVY;
    public final String dUI84;
    public final VI3TfJlk eLbhX59K;
    public final Activity eszJ2B0a;
    public final Map zDWsfFRp;
    public String ivfTYNl = "";
    public Boolean osx7Pl0E = Boolean.FALSE;
    public BroadcastReceiver oZ7qYn = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public MY3jR() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras = intent.getExtras();
            String string = extras.getString("eventName");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            string.getClass();
            switch (string) {
                case "activatePasswordHelper":
                    AXWzg4r.this.dUI84(extras.getString("data0"));
                    AXWzg4r.this.eLbhX59K.logEvent("activated", (String) AXWzg4r.this.zDWsfFRp.get("id"));
                    break;
                case "togglePassword":
                    AXWzg4r.this.mTWLV();
                    AXWzg4r.this.eLbhX59K.logEvent("togglePassword", (String) AXWzg4r.this.zDWsfFRp.get("id"));
                    break;
                case "focusCallback":
                    AXWzg4r.this.oZ7qYn(Boolean.parseBoolean(extras.getString("data0")));
                    break;
                case "submitPassword":
                    AXWzg4r.this.yxejkub();
                    break;
            }
        }
    }

    public AXWzg4r(Activity activity, WebView webView, VI3TfJlk vI3TfJlk, Map map, String str) {
        this.eszJ2B0a = activity;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = map;
        this.aXYSYCVY = webView;
        this.dUI84 = str;
        IntentFilter intentFilter = new IntentFilter("com.paytm.easypay.CUSTOM_EVENT");
        if (Build.VERSION.SDK_INT >= 26) {
            activity.registerReceiver(this.oZ7qYn, intentFilter, "net.one97.paytm.train.COMMON_BROADCAST_PERMISSION", null, 2);
        } else {
            activity.registerReceiver(this.oZ7qYn, intentFilter, "net.one97.paytm.train.COMMON_BROADCAST_PERMISSION", null);
        }
        String str2 = (String) map.get("fields");
        webView.loadUrl("javascript:" + ((String) map.get("functionStart")) + str2 + (str2 + "var a=fields; for(var i=0;i<a.length;i++){if(a[i].type=='password'){a[i].blur();Android.showLog(\"input type is password\");a[i].addEventListener('input', function(e){Android.logTempData(this.value)}); a[i].addEventListener('focusin', function(){Android.sendEvent('focusCallback', true , 0);}); a[i].addEventListener('focusout', function(){Android.sendEvent('focusCallback', false , 0);});}}") + ((String) map.get("functionEnd")));
    }

    public void dUI84(String str) {
        if (str.equals("true")) {
            this.eszJ2B0a.runOnUiThread(new Runnable() { // from class: J9.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.rjljd6i();
                }
            });
        } else {
            this.ivfTYNl = "";
            this.eszJ2B0a.runOnUiThread(new Runnable() { // from class: J9.O5Z56VT6
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.zPJpxWz();
                }
            });
        }
    }

    public void mTWLV() {
        this.osx7Pl0E = Boolean.valueOf(!this.osx7Pl0E.booleanValue());
        uYRSwDm();
    }

    public final void oZ7qYn(boolean z10) {
        this.eLbhX59K.oTNo2(z10);
    }

    public void q1ORKN(String str) {
        String str2 = (String) this.zDWsfFRp.get("fields");
        this.aXYSYCVY.loadUrl("javascript:" + ((String) this.zDWsfFRp.get("functionStart")) + str2 + (str2 + "var a=fields; for(var i=0;i<a.length;i++){if(a[i].type=='password'){a[i].blur();a[i].value=\"" + str + "\"}}") + ((String) this.zDWsfFRp.get("functionEnd")));
        this.eLbhX59K.hTBFqFPh(F9.N1vNRFSd.leftTravelHelperView, str);
    }

    public void qLLw0g(String str) {
        this.ivfTYNl = str;
        this.eLbhX59K.hTBFqFPh(F9.N1vNRFSd.leftTravelHelperView, str);
    }

    public void rJCQt16() {
        BroadcastReceiver broadcastReceiver;
        try {
            Activity activity = this.eszJ2B0a;
            if (activity == null || (broadcastReceiver = this.oZ7qYn) == null) {
                return;
            }
            activity.unregisterReceiver(broadcastReceiver);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void rjljd6i() {
        this.eLbhX59K.o5jRF(F9.N1vNRFSd.travelHelper_upper_view, Boolean.TRUE);
    }

    public void uTIfLNK0() {
        J9.MY3jR.eszJ2B0a(ThreatDetectionStatus.VULN_ACTION_LOG, "PasswordHelper resetting ");
        try {
            BroadcastReceiver broadcastReceiver = this.oZ7qYn;
            if (broadcastReceiver != null) {
                this.eszJ2B0a.unregisterReceiver(broadcastReceiver);
            }
        } catch (Exception unused) {
        }
        this.eLbhX59K.o5jRF(F9.N1vNRFSd.travelHelper_upper_view, Boolean.FALSE);
    }

    public void uYRSwDm() {
        this.osx7Pl0E.booleanValue();
    }

    public final void yxejkub() {
        this.aXYSYCVY.loadUrl("javascript:" + (("(function(){l=document.getElementsByName('" + this.dUI84) + "');e=document.createEvent('HTMLEvents');e.initEvent('click',true,true);l[0].dispatchEvent(e);})()"));
        dUI84(SDKConstants.FALSE);
    }

    public final /* synthetic */ void zPJpxWz() {
        this.eLbhX59K.o5jRF(F9.N1vNRFSd.travelHelper_upper_view, Boolean.FALSE);
        uYRSwDm();
    }
}
