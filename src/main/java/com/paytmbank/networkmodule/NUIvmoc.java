package com.paytmbank.networkmodule;

import android.content.Context;
import android.os.Build;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class NUIvmoc {
    public static Map eszJ2B0a(Map mHeaders, String mUrl, Context mContext) {
        Intrinsics.checkNotNullParameter(mHeaders, "mHeaders");
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        String api = (String) StringsKt.split$default((CharSequence) mUrl, new String[]{"?"}, false, 0, 6, (Object) null).get(0);
        if (!mHeaders.containsKey("Accept-Encoding") && !mHeaders.containsKey("accept-encoding")) {
            ArrayList arrayList = BcXKTU.eszJ2B0a;
            Intrinsics.checkNotNullParameter(api, "api");
            if (BcXKTU.eszJ2B0a.contains(api) && BcXKTU.zDWsfFRp()) {
                mHeaders.put("Accept-Encoding", "br,gzip");
                mHeaders.put(CJRNetworkConstants.ENABLE_BOTF_KEY, "true");
            } else {
                mHeaders.put("Accept-Encoding", "gzip");
            }
        }
        if (PBNetworkApiUtils.isServerLatencyApisEnabled(api)) {
            mHeaders.put("x-get-server-response-time", "true");
        }
        String simRegistryInfo = PBNetworkModule.getProvider().getSimRegistryInfo(mContext);
        if (simRegistryInfo.length() > 0) {
            mHeaders.put("x-sim-sub-id", simRegistryInfo);
        }
        if (PBNetworkModule.getProvider() != null) {
            Boolean deviceBindingStatus = PBNetworkModule.getProvider().getDeviceBindingStatus();
            if (deviceBindingStatus != null) {
                mHeaders.put("x-deb-status", deviceBindingStatus.toString());
            }
            mHeaders.put("x-intg", String.valueOf(PBNetworkModule.getProvider().getIntegrityLevel(mContext)));
            mHeaders.put("x-call", PBNetworkModule.getProvider().isCallActive(mContext) ? "1" : "0");
            mHeaders.put("x-tamp", PBNetworkModule.getProvider().getAppTemperVerdict(mContext) ? "1" : "0");
            mHeaders.put("x-clon", PBNetworkModule.getProvider().getCloneEnvironmentVerdict(mContext) ? "1" : "0");
        }
        mHeaders.put("x-id", PBNetworkModule.getProvider().getUniqueDeviceId(mContext));
        mHeaders.put("x-mfg", Build.MANUFACTURER);
        mHeaders.put("x-model", Build.MODEL);
        return mHeaders;
    }
}
