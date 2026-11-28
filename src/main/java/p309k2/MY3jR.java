package p309k2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("coverImage")
    @Expose
    private String coverImage;

    @SerializedName("inviteUrl")
    @Expose
    private String inviteUrl;

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("participants")
    @Expose
    private List<LNd998w> participants = null;

    public String getCoverImage() {
        return this.coverImage;
    }

    public String getInviteUrl() {
        return this.inviteUrl;
    }

    public String getName() {
        return this.name;
    }

    public List<LNd998w> getParticipants() {
        return this.participants;
    }

    public void setCoverImage(String str) {
        this.coverImage = str;
    }

    public void setInviteUrl(String str) {
        this.inviteUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParticipants(List<LNd998w> list) {
        this.participants = list;
    }
}
