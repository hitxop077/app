package net.one97.paytm.common.entity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WeexCachedData {
    private boolean isFromAsset;
    private String mData;
    private String mUrl;
    private String mVersion;

    public WeexCachedData(String str, String str2, String str3, boolean z10) {
        this.mUrl = str;
        this.mVersion = str2;
        this.mData = str3;
        this.isFromAsset = z10;
    }

    public String getData() {
        return this.mData;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public boolean isFromAsset() {
        return this.isFromAsset;
    }
}
