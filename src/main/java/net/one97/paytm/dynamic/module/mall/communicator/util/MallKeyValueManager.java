package net.one97.paytm.dynamic.module.mall.communicator.util;

import net.one97.paytm.dynamic.module.mall.JarvisHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MallKeyValueManager {
    public static final String TAG = "MallKeyValueManager";
    private static MallKeyValueManager mInstance;

    private MallKeyValueManager() {
    }

    public static MallKeyValueManager getInstance() {
        if (mInstance == null) {
            mInstance = new MallKeyValueManager();
        }
        return mInstance;
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public int getInteger(String str) {
        return getInteger(str, 0);
    }

    public String getString(String str) {
        return getString(str, null);
    }

    public boolean isStagingApp() {
        return JarvisHelper.isStagingApp();
    }

    public boolean getBoolean(String str, boolean z10) {
        return JarvisHelper.getBooleanValue(str, z10);
    }

    public int getInteger(String str, int i10) {
        return JarvisHelper.getInt(str, i10);
    }

    public String getString(String str, String str2) {
        return JarvisHelper.getStringValue(str, str2);
    }
}
