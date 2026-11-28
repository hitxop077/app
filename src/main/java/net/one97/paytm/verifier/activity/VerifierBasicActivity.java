package net.one97.paytm.verifier.activity;

import Lp.AAnYcst;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import p426nq.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class VerifierBasicActivity extends PaytmActivity implements PaytmCommonApiListener {
    public MY3jR njNibPNp;

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        setResult(0);
        finish();
    }

    public void kbvYIwF(boolean z10) {
        try {
            if (this.njNibPNp == null) {
                this.njNibPNp = new MY3jR(this);
            }
            if (z10) {
                this.njNibPNp.aXYSYCVY();
            } else {
                this.njNibPNp.eszJ2B0a();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 2021 || i11 != -1 || intent == null) {
            setResult(0);
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("verifier_callback_url");
        if (!TextUtils.isEmpty(stringExtra)) {
            AAnYcst.eszJ2B0a(this, stringExtra, this);
        } else {
            setResult(0);
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_verifier_process_call_back);
        getWindow().setFlags(8192, 8192);
        kbvYIwF(true);
        z4RQA();
    }

    public void z4RQA() {
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("verifier_verifyID")) {
            return;
        }
        String stringExtra = intent.getStringExtra("verifier_verifyID");
        String stringExtra2 = intent.getStringExtra("verifier_method");
        String stringExtra3 = intent.getStringExtra("verifier_method_list");
        Intent intent2 = new Intent(this, (Class<?>) VerificationProcessActivity.class);
        intent2.putExtra("verifier_verifyID", stringExtra);
        intent2.putExtra("verifier_method", stringExtra2);
        intent2.putExtra("verifier_method_list", stringExtra3);
        startActivityForResult(intent2, 2021);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
    }
}
