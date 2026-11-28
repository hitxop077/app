package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPGToken implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("expires")
    private long mExpires;

    @SerializedName("resourceOwnerId")
    private String mResourceOwnerId;

    @SerializedName("scope")
    private String mScopes;

    @SerializedName(SFMiYa.ACCESS_TOKEN_EXTRA)
    private String mToken;

    public String getAccess_token() {
        return this.mToken;
    }

    public long getExpires() {
        return this.mExpires;
    }

    public String getResourceOwnerId() {
        return this.mResourceOwnerId;
    }

    public String getScope() {
        return this.mScopes;
    }

    public String getScopes() {
        return this.mScopes;
    }

    public String getToken() {
        return this.mToken;
    }

    public void setExpires(long j10) {
        this.mExpires = j10;
    }

    public void setResourceOwnerId(String str) {
        this.mResourceOwnerId = str;
    }

    public void setScopes(String str) {
        this.mScopes = str;
    }

    public void setToken(String str) {
        this.mToken = str;
    }
}
