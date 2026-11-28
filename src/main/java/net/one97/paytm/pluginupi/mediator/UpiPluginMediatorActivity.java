package net.one97.paytm.pluginupi.mediator;

import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.MY3jR;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/pluginupi/mediator/UpiPluginMediatorActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "action", "kbvYIwF", "(I)V", "z4RQA", "njNibPNp", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginMediatorActivity extends PaytmActivity {
    public final void kbvYIwF(int action) {
        if (action == 1) {
            z4RQA();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int intExtra = getIntent().getIntExtra("extra_key_mediator_action", -1);
        O0DWnU.eszJ2B0a("UPI_OB", "[UpiPluginMediatorActivity] action => " + intExtra);
        kbvYIwF(intExtra);
    }

    public final void z4RQA() {
        String stringExtra = getIntent().getStringExtra(HicDZW.KEY_ACC_REF_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("txnId");
        String str = stringExtra2 != null ? stringExtra2 : "";
        O0DWnU.eszJ2B0a("UPI_OB", "accRefId: " + stringExtra + ", txnId: " + str);
        Intent intentAXYSYCVY = MY3jR.eszJ2B0a.ivfTYNl().aXYSYCVY(this);
        if (intentAXYSYCVY != null) {
            intentAXYSYCVY.putExtra(HicDZW.KEY_ACC_REF_ID, stringExtra);
            intentAXYSYCVY.putExtra("txnId", str);
            intentAXYSYCVY.setFlags(33554432);
            startActivity(intentAXYSYCVY);
            finish();
        }
    }
}
