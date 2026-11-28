package com.paytm.network;

import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class TravelNetworkApiCache {
    private static final int MAX_OBJECT_NUMBER_FOR_CACHE = 50;
    private static androidx.collection.H8UuVVi mCache;

    public static IJRPaytmDataModel getValueFromCache(String str) {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi == null) {
            return null;
        }
        return (IJRPaytmDataModel) h8UuVVi.zDWsfFRp(str);
    }

    public static void initCache() {
        mCache = new androidx.collection.H8UuVVi(50);
    }

    public static boolean isPresentInCache(String str) {
        return (mCache == null || str == null || getValueFromCache(str) == null) ? false : true;
    }

    public static void performCleanup() {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi != null) {
            h8UuVVi.eLbhX59K();
            mCache = null;
        }
    }

    public static void updateCacheValue(String str, IJRPaytmDataModel iJRPaytmDataModel) {
        androidx.collection.H8UuVVi h8UuVVi = mCache;
        if (h8UuVVi != null) {
            h8UuVVi.osx7Pl0E(str, iJRPaytmDataModel);
        }
    }
}
