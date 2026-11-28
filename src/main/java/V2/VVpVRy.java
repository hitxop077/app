package V2;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class VVpVRy extends Bv3FS implements Serializable {

    @SerializedName("data")
    private MY3jR data;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements IJRDataModel {

        @SerializedName("channelUrl")
        private String channelUrl;

        @SerializedName("timestamp")
        private long timestamp;

        public String getChannelUrl() {
            return this.channelUrl;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public void setChannelUrl(String str) {
            this.channelUrl = str;
        }

        public void setTimestamp(long j10) {
            this.timestamp = j10;
        }

        public String toString() {
            return "PinnedChat(" + this.channelUrl + " " + this.timestamp + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements IJRDataModel {

        @SerializedName("accessToken")
        private String accessToken;

        @SerializedName("isFirstTimeUser")
        private boolean isFirstTimeUser;

        @SerializedName("pinnedChats")
        private List<AAnYcst> pinnedChats;

        @SerializedName("siteIdFilter")
        private String siteIdFilter;

        @SerializedName("userId")
        private String userId;

        @SerializedName("userInitiated")
        private Boolean userInitiated;

        @SerializedName("userName")
        private String userName;

        @SerializedName("userType")
        private String userType;

        public String getAccessToken() {
            return this.accessToken;
        }

        public List<AAnYcst> getPinnedChats() {
            return this.pinnedChats;
        }

        public String getSiteIdFilter() {
            return this.siteIdFilter;
        }

        public String getUserId() {
            return this.userId;
        }

        public Boolean getUserInitiated() {
            return this.userInitiated;
        }

        public String getUserName() {
            return this.userName;
        }

        public String getUserType() {
            return this.userType;
        }

        public boolean isFirstTimeUser() {
            return this.isFirstTimeUser;
        }

        public void setAccessToken(String str) {
            this.accessToken = str;
        }

        public void setPinnedChats(List<AAnYcst> list) {
            this.pinnedChats = list;
        }

        public void setSiteIdFilter(String str) {
            this.siteIdFilter = str;
        }

        public void setUserId(String str) {
            this.userId = str;
        }

        public String toString() {
            return "DataOfRegister{userId=" + this.userId + ", accessToken='" + this.accessToken + "', userType='" + this.userType + "', isFirstTimeUser='" + this.isFirstTimeUser + "'}";
        }
    }

    public String getAccessToken() {
        if (getData() != null) {
            return getData().getAccessToken();
        }
        return null;
    }

    public MY3jR getData() {
        return this.data;
    }

    public List<AAnYcst> getPinnedChannels() {
        return getData().getPinnedChats();
    }

    public String getUserId() {
        if (getData() == null) {
            return null;
        }
        return getData().getUserId();
    }

    public void setData(MY3jR mY3jR) {
        this.data = mY3jR;
    }

    @Override // V2.Bv3FS
    public String toString() {
        return super.toString() + lkIInf.WZgL + this.data + '}';
    }
}
