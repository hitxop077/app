package net.one97.paytm.h5.helper;

import android.content.Intent;
import android.os.Bundle;
import com.paytm.network.model.NetworkCustomError;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.utils.UvR31Td;
import p683wd.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class H5LoginHelperActivity extends PaytmActivity {
    public final int njNibPNp = 567;

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 567) {
            MY3jR.eszJ2B0a().eLbhX59K(i11 == -1);
        }
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        z4RQA();
    }

    public final void z4RQA() {
        int intExtra = getIntent().getIntExtra("errorCode", 0);
        if (intExtra == 401 || intExtra == 410) {
            UvR31Td.jdF33N(this, null, null, new NetworkCustomError(), false, true, 567);
        } else {
            startActivityForResult(new Intent(this, (Class<?>) AJRAuthActivity.class), 567);
        }
    }
}
