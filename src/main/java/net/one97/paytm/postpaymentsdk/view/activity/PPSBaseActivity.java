package net.one97.paytm.postpaymentsdk.view.activity;

import Q7.N1vNRFSd;
import Sk.HicDZW;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/activity/PPSBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PPSBaseActivity extends PaytmActivity {
    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0()) {
            setTheme(HicDZW.Theme_PpsSample);
        } else {
            setTheme(HicDZW.Theme_PpsSample_Light);
        }
        super.onCreate(savedInstanceState);
    }
}
