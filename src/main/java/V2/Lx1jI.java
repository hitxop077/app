package V2;

import I2.UserInfoByIdsData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0006¨\u0006\u000f"}, d2 = {"LV2/Lx1jI;", "LV2/Bv3FS;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "LV2/Lx1jI$MY3jR;", "data", "<init>", "(LV2/Lx1jI$MY3jR;)V", "", "toString", "()Ljava/lang/String;", "LV2/Lx1jI$MY3jR;", "getData", "()LV2/Lx1jI$MY3jR;", "setData", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI extends Bv3FS implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("data")
    private MY3jR data;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u0007\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b\r\u0010\u001a\"\u0004\b(\u0010\u001c¨\u0006)"}, d2 = {"LV2/Lx1jI$MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "channelUrl", "contactName", "contactMobile", "", "isPfuser", "avatar", "contactUserId", "channelData", "LI2/AAnYcst;", "userInfoByUserIdResponse", "isFirstTimeChannel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LI2/AAnYcst;Ljava/lang/Boolean;)V", "Ljava/lang/String;", "getChannelUrl", "()Ljava/lang/String;", "setChannelUrl", "(Ljava/lang/String;)V", "getContactName", "setContactName", "getContactMobile", "setContactMobile", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setPfuser", "(Ljava/lang/Boolean;)V", "getAvatar", "setAvatar", "getContactUserId", "setContactUserId", "getChannelData", "setChannelData", "LI2/AAnYcst;", "getUserInfoByUserIdResponse", "()LI2/AAnYcst;", "setUserInfoByUserIdResponse", "(LI2/AAnYcst;)V", "setFirstTimeChannel", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MY3jR implements IJRDataModel {
        public static final int $stable = 8;

        @SerializedName("avatar")
        private String avatar;

        @SerializedName("channelData")
        private String channelData;

        @SerializedName("channelUrl")
        private String channelUrl;

        @SerializedName("contactMobile")
        private String contactMobile;

        @SerializedName("contactName")
        private String contactName;

        @SerializedName("contactUserId")
        private String contactUserId;

        @SerializedName("firstTimeChannel")
        private Boolean isFirstTimeChannel;

        @SerializedName("pfuser")
        private Boolean isPfuser;

        @SerializedName("userInfoByUserIdResponse")
        private UserInfoByIdsData userInfoByUserIdResponse;

        public MY3jR() {
            this(null, null, null, null, null, null, null, null, null, 511, null);
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final String getChannelData() {
            return this.channelData;
        }

        public final String getChannelUrl() {
            return this.channelUrl;
        }

        public final String getContactMobile() {
            return this.contactMobile;
        }

        public final String getContactName() {
            return this.contactName;
        }

        public final String getContactUserId() {
            return this.contactUserId;
        }

        public final UserInfoByIdsData getUserInfoByUserIdResponse() {
            return this.userInfoByUserIdResponse;
        }

        /* JADX INFO: renamed from: isFirstTimeChannel, reason: from getter */
        public final Boolean getIsFirstTimeChannel() {
            return this.isFirstTimeChannel;
        }

        /* JADX INFO: renamed from: isPfuser, reason: from getter */
        public final Boolean getIsPfuser() {
            return this.isPfuser;
        }

        public final void setAvatar(String str) {
            this.avatar = str;
        }

        public final void setChannelData(String str) {
            this.channelData = str;
        }

        public final void setChannelUrl(String str) {
            this.channelUrl = str;
        }

        public final void setContactMobile(String str) {
            this.contactMobile = str;
        }

        public final void setContactName(String str) {
            this.contactName = str;
        }

        public final void setContactUserId(String str) {
            this.contactUserId = str;
        }

        public final void setFirstTimeChannel(Boolean bool) {
            this.isFirstTimeChannel = bool;
        }

        public final void setPfuser(Boolean bool) {
            this.isPfuser = bool;
        }

        public final void setUserInfoByUserIdResponse(UserInfoByIdsData userInfoByIdsData) {
            this.userInfoByUserIdResponse = userInfoByIdsData;
        }

        public MY3jR(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, UserInfoByIdsData userInfoByIdsData, Boolean bool2) {
            this.channelUrl = str;
            this.contactName = str2;
            this.contactMobile = str3;
            this.isPfuser = bool;
            this.avatar = str4;
            this.contactUserId = str5;
            this.channelData = str6;
            this.userInfoByUserIdResponse = userInfoByIdsData;
            this.isFirstTimeChannel = bool2;
        }

        public /* synthetic */ MY3jR(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, UserInfoByIdsData userInfoByIdsData, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? Boolean.FALSE : bool, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : userInfoByIdsData, (i10 & 256) != 0 ? Boolean.FALSE : bool2);
        }
    }

    public Lx1jI() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final MY3jR getData() {
        return this.data;
    }

    public final void setData(MY3jR mY3jR) {
        this.data = mY3jR;
    }

    @Override // V2.Bv3FS
    public String toString() {
        return super.toString() + "->RegisterNotifyResponse{data=" + this.data + "}";
    }

    public /* synthetic */ Lx1jI(MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : mY3jR);
    }

    public Lx1jI(MY3jR mY3jR) {
        this.data = mY3jR;
    }
}
