package com.paytmbank.networkmodule;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkApiUtils {
    private static final int MAX_OBJECT_NUMBER_FOR_CACHE = 50;
    private static Map<String, Integer> mApiCountMap;
    private static int mApiThrottleLimit;
    private static androidx.collection.H8UuVVi mCache;
    private static boolean mIsApiThrottleSupported;

    public static Integer getApiCount(String str) {
        int iIntValue = 0;
        try {
            if (mApiCountMap != null && !TextUtils.isEmpty(str) && mApiCountMap.containsKey(str) && mApiCountMap.get(str) != null) {
                iIntValue = mApiCountMap.get(str).intValue();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return Integer.valueOf(iIntValue);
    }

    public static int getApiThrottleLimit() {
        return mApiThrottleLimit;
    }

    public static PBNetworkDataModel getValueFromCache(String str) {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi == null) {
            return null;
        }
        return (PBNetworkDataModel) h8UuVVi.zDWsfFRp(str);
    }

    public static void initCache() {
        mCache = new androidx.collection.H8UuVVi(50);
        mApiCountMap = new HashMap();
    }

    public static boolean isApiThrottleSupported() {
        return mIsApiThrottleSupported;
    }

    public static boolean isPresentInCache(String str) {
        return (mCache == null || str == null || getValueFromCache(str) == null) ? false : true;
    }

    public static boolean isServerLatencyApisEnabled(String str) {
        return PBNetworkModule.getServerLatencyApis().contains(str);
    }

    public static void performCleanup() {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi != null) {
            h8UuVVi.eLbhX59K();
            mCache = null;
        }
        Map<String, Integer> map = mApiCountMap;
        if (map != null) {
            map.clear();
            mApiCountMap = null;
        }
    }

    public static void setApiThrottleLimit(int i10) {
        mApiThrottleLimit = i10;
    }

    public static void setApiThrottleSupported(boolean z10) {
        mIsApiThrottleSupported = z10;
    }

    public static boolean shouldThrottleApi(String str) {
        return isApiThrottleSupported() && getApiThrottleLimit() > 0 && getApiCount(str).intValue() > getApiThrottleLimit();
    }

    public static void updateApiCount(String str) {
        try {
            if (mApiCountMap == null || TextUtils.isEmpty(str)) {
                return;
            }
            mApiCountMap.put(str, Integer.valueOf(((!mApiCountMap.containsKey(str) || mApiCountMap.get(str) == null) ? 0 : mApiCountMap.get(str).intValue()) + 1));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void updateCacheValue(String str, PBNetworkDataModel pBNetworkDataModel) {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi != null) {
            h8UuVVi.osx7Pl0E(str, pBNetworkDataModel);
        }
    }
}
