package Qn;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final Intent aXYSYCVY() {
        Intent intent = new Intent();
        intent.putExtra("Status", "FAILURE");
        intent.putExtra("responseCode", "");
        intent.putExtra("txnRef", "");
        intent.putExtra("ApprovalRefNo", "");
        intent.putExtra("txnId", "");
        return intent;
    }

    public void eLbhX59K(Activity activity) {
        Intent intentAXYSYCVY = aXYSYCVY();
        intentAXYSYCVY.putExtra("response", "txnId=null&Status=FAILURE");
        if (activity != null) {
            activity.setResult(-1, intentAXYSYCVY);
        }
        eszJ2B0a(activity);
    }

    public final void eszJ2B0a(Activity activity) {
        if (activity != null) {
            activity.finishAndRemoveTask();
        }
    }
}
