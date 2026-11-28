package X2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class N1vNRFSd implements IJRDataModel {

    @SerializedName("active")
    @Expose
    private Boolean active;

    @SerializedName("is_active")
    @Expose
    private Boolean isActive;

    @SerializedName("metadata")
    @Expose
    private AAnYcst metadata;

    @SerializedName(SFMiYa.NICKNAME)
    @Expose
    private String nickname;

    @SerializedName("profile_url")
    @Expose
    private String profileUrl;

    @SerializedName("require_auth_for_profile_image")
    @Expose
    private Boolean requireAuthForProfileImage;

    @SerializedName("role")
    @Expose
    private String role;

    @SerializedName("user_id")
    @Expose
    private String userId;

    public Boolean getActive() {
        return this.active;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public AAnYcst getMetadata() {
        return this.metadata;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getProfileUrl() {
        return this.profileUrl;
    }

    public Boolean getRequireAuthForProfileImage() {
        return this.requireAuthForProfileImage;
    }

    public String getRole() {
        return this.role;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setActive(Boolean bool) {
        this.active = bool;
    }

    public void setIsActive(Boolean bool) {
        this.isActive = bool;
    }

    public void setMetadata(AAnYcst aAnYcst) {
        this.metadata = aAnYcst;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setProfileUrl(String str) {
        this.profileUrl = str;
    }

    public void setRequireAuthForProfileImage(Boolean bool) {
        this.requireAuthForProfileImage = bool;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
