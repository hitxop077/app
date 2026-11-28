package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUserSocialInfo implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(SDKConstants.POSTPAID_AUTH_TOKEN)
    private String mAuthToken;

    @SerializedName(SFMiYa.KEY_PICTURE)
    private String mImageUrl;

    @SerializedName("type")
    private String mType;

    @SerializedName("userId")
    private String mUserId;

    @SerializedName("username")
    private String mUserName;

    public String getAuthToken() {
        return this.mAuthToken;
    }

    public String getImageUrl() {
        return this.mImageUrl;
    }

    public String getType() {
        return this.mType;
    }

    public String getUserId() {
        return this.mUserId;
    }

    public String getUserName() {
        return this.mUserName;
    }
}
