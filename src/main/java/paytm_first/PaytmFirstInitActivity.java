package paytm_first;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.creditcard.CreditCardConstant;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import p497q7.Bv3FS;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class PaytmFirstInitActivity extends PaytmActivity {
    public HashMap njNibPNp = new HashMap();
    public Bundle vo5p9AUA = new Bundle();

    public final void kbvYIwF(Context context) {
        String strQTUhfZ = GTMLoader.pGHyP().qTUhfZ();
        this.vo5p9AUA.putSerializable("initParams", this.njNibPNp);
        if (getIntent() != null && getIntent().getExtras() != null) {
            String string = getIntent().getExtras().getString("deeplink");
            if (!TextUtils.isEmpty(string)) {
                try {
                    strQTUhfZ = strQTUhfZ + "?deeplink=" + URLEncoder.encode(string, Constants.PROTOCOL_CHARSET);
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        UjGBKKw.qLLw0g().n84TFkA9("Paytm First", CreditCardConstant.H5_CreditCard_Id, strQTUhfZ, this.vo5p9AUA, null, false, context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.vo5p9AUA = z4RQA(this);
        kbvYIwF(this);
        finish();
    }

    public Bundle z4RQA(Context context) {
        this.njNibPNp.put("h5_version", "1");
        this.njNibPNp.put("entryPoint", "paytmFirstLanding");
        this.njNibPNp.put("source", SDKConstants.OS_TYPE);
        this.njNibPNp.put("deviceId", LNd998w.yxejkub(context));
        this.njNibPNp.put("user_id", LNd998w.gOqrBax(context));
        this.njNibPNp.put("request_parameters", Bv3FS.eLbhX59K(getBaseContext(), false));
        this.njNibPNp.put("prime_user_banner_title", GTMLoader.pGHyP().k3b39g5());
        this.njNibPNp.put("prime_user_banner_description", GTMLoader.pGHyP().kuaYnerb());
        this.vo5p9AUA.putBoolean("showTitleBar", false);
        this.vo5p9AUA.putBoolean("canPullDown", false);
        return this.vo5p9AUA;
    }
}
