package net.one97.paytm.dynamic.module.mall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;
import java.util.HashMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.deeplink.UvR31Td;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallController;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MallInitActivity extends PaytmActivity {
    private String EXTRA_DEEP_LINK_FLAG = "EXTRA_DEEP_LINK_FLAG";

    private HashMap<String, Serializable> getData(Intent intent) {
        if (intent != null) {
            try {
                return (HashMap) intent.getSerializableExtra("PAGE_DATA");
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return new HashMap<>();
    }

    private String getUrlType(Intent intent) {
        return intent != null ? intent.getStringExtra("PAGE_URL_TYPE") : "";
    }

    private boolean isFromDeeplink(Intent intent) {
        return intent != null && intent.getBooleanExtra("IS_FROM_DEEPLINK", false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isFromDeeplink(getIntent())) {
            UjGBKKw.qLLw0g().oyaOvpOs(getApplication());
            JarvisHelper.getInstance().getMallControllerInstance();
            MallController.loadPage(this, getUrlType(getIntent()), getData(getIntent()));
        } else if (getIntent().getBooleanExtra(this.EXTRA_DEEP_LINK_FLAG, false)) {
            UvR31Td.jAM6dcNA(this);
        } else {
            String stringExtra = getIntent().getStringExtra("target_activity_tag");
            if (stringExtra != null) {
                Intent intent = getIntent();
                intent.setClassName(this, p594te.MY3jR.rJCQt16(this, stringExtra));
                int intExtra = intent.getIntExtra("result_code_required", Integer.MIN_VALUE);
                if (intExtra != Integer.MIN_VALUE) {
                    startActivityForResult(intent, intExtra);
                } else {
                    startActivity(intent);
                }
            }
        }
        finish();
    }
}
