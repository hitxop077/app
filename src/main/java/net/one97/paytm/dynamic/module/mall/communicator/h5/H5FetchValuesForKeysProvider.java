package net.one97.paytm.dynamic.module.mall.communicator.h5;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProviderCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class H5FetchValuesForKeysProvider implements FetchValuesForKeysProvider, Serializable {
    private static final String FLAGS = "flags";
    private static final String KEY_USER_SESSION = "USER_SESSION";

    private HashMap<String, Object> getFlagsForH5() {
        return WXOAuthModule.getH5Flags();
    }

    private HashMap<String, Object> getSessionDetails() {
        return WXOAuthModule.getSessionDetails();
    }

    @Override // net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider
    public void provideValuesForKeys(String str, FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback) {
        if (TextUtils.isEmpty(str) || fetchValuesForKeysProviderCallback == null) {
            return;
        }
        str.getClass();
        if (str.equals(FLAGS)) {
            try {
                fetchValuesForKeysProviderCallback.onResult(getFlagsForH5());
            } catch (Exception unused) {
            }
        } else if (str.equals(KEY_USER_SESSION)) {
            fetchValuesForKeysProviderCallback.onResult(getSessionDetails());
        }
    }
}
