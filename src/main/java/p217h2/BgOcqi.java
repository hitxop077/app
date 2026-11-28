package p217h2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class BgOcqi implements IJRDataModel {
    private static final long serialVersionUID = -1;

    @SerializedName("channelUrl")
    private String channelUrl;

    @SerializedName("contactId")
    private String contactId;

    @SerializedName("contactName")
    private String contactName;

    @SerializedName("contactPhone")
    private String contactPhone;

    @SerializedName("contactPic")
    private String contactPic;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private Long f3811id;

    @SerializedName("ptId")
    private String ptId;

    @SerializedName("ptName")
    private String ptName;

    @SerializedName("ptPic")
    private String ptPic;

    public BgOcqi(String str, String str2, String str3, String str4) {
        this.contactName = str;
        this.contactPhone = str2;
        this.contactPic = str3;
        this.contactId = str4;
    }

    public String getContactId() {
        return this.contactId;
    }

    public String getContactName() {
        return this.contactName;
    }

    public String getContactPhone() {
        return this.contactPhone;
    }

    public String getPtName() {
        return this.ptName;
    }

    public String getPtPic() {
        return this.ptPic;
    }

    public void setContactPhone(String str) {
        this.contactPhone = str;
    }
}
