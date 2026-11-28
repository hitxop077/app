package com.paytm.network;

import android.text.TextUtils;
import com.paytm.network.cronet.PaytmCronet;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.NetworkModule;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NetworkApiUtils {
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

    public static IJRPaytmDataModel getValueFromCache(String str) {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi == null) {
            return null;
        }
        return (IJRPaytmDataModel) h8UuVVi.zDWsfFRp(str);
    }

    public static void initCache() {
        mCache = new androidx.collection.H8UuVVi(50);
        mApiCountMap = new HashMap();
    }

    public static boolean isApiThrottleSupported() {
        return mIsApiThrottleSupported;
    }

    public static boolean isCronetUri(String str) {
        if (NetworkModule.getCronetUriList().isEmpty()) {
            return false;
        }
        Iterator<String> it2 = NetworkModule.getCronetUriList().iterator();
        while (it2.hasNext()) {
            if (str.contains(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isOkhttpUri(String str) {
        if (NetworkModule.getOkhttpUriList().isEmpty()) {
            return false;
        }
        Iterator<String> it2 = NetworkModule.getOkhttpUriList().iterator();
        while (it2.hasNext()) {
            if (str.contains(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean isPresentInCache(String str) {
        return (mCache == null || str == null || getValueFromCache(str) == null) ? false : true;
    }

    public static boolean isServerLatencyApisEnabled(String str) {
        Iterator<String> it2 = NetworkModule.getServerLatencyApis().iterator();
        while (it2.hasNext()) {
            if (str.contains(it2.next())) {
                return true;
            }
        }
        return false;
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

    public static boolean shouldUseCronetForRequest(boolean z10, boolean z11) {
        return !z10 && z11;
    }

    public static boolean shouldUseCronet_2(String str) {
        boolean isHybridStackEnabled = NetworkModule.getIsHybridStackEnabled();
        boolean zShouldUseCronet = PaytmCronet.INSTANCE.shouldUseCronet();
        if (isHybridStackEnabled) {
            if (zShouldUseCronet && isOkhttpUri(str)) {
                return false;
            }
            if (!zShouldUseCronet && isCronetUri(str)) {
                return true;
            }
        }
        return zShouldUseCronet;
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

    public static void updateCacheValue(String str, IJRPaytmDataModel iJRPaytmDataModel) {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi != null) {
            h8UuVVi.osx7Pl0E(str, iJRPaytmDataModel);
        }
    }
}
