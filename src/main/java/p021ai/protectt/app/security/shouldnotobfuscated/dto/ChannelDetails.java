package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b9\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 O2\u00020\u0001:\u0001OB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010K\u001a\u00020\u0013H\u0016J\u0018\u0010L\u001a\u00020M2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010N\u001a\u00020\u0013H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\u001a\u0010\u001b\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001c\u0010*\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR\u001c\u0010-\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000bR\u001a\u00100\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000bR\u001c\u00103\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010\u000bR\u001c\u00106\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\t\"\u0004\b8\u0010\u000bR\u001c\u00109\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010\u000bR\u001c\u0010<\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\t\"\u0004\b>\u0010\u000bR\u001c\u0010?\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\t\"\u0004\bA\u0010\u000bR\u001c\u0010B\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\t\"\u0004\bD\u0010\u000bR\u001c\u0010E\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\t\"\u0004\bG\u0010\u000bR\u001c\u0010H\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\t\"\u0004\bJ\u0010\u000b¨\u0006P"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "appname", "", "getAppname", "()Ljava/lang/String;", "setAppname", "(Ljava/lang/String;)V", "apppackage", "getApppackage", "setApppackage", "baseurl", "getBaseurl", "setBaseurl", "chnid", "", "getChnid", "()I", "setChnid", "(I)V", "chnname", "getChnname", "setChnname", "cliid", "getCliid", "setCliid", "cloudprojectnum", "getCloudprojectnum", "setCloudprojectnum", "customerbaseurl", "getCustomerbaseurl", "setCustomerbaseurl", "enckey", "getEnckey", "setEnckey", "environment", "getEnvironment", "setEnvironment", "exttrustpublickey", "getExttrustpublickey", "setExttrustpublickey", "iv", "getIv", "setIv", "langCode", "getLangCode", "setLangCode", "lastrulemodified", "getLastrulemodified", "setLastrulemodified", "licensekey", "getLicensekey", "setLicensekey", "os", "getOs", "setOs", "password", "getPassword", "setPassword", "publickey", "getPublickey", "setPublickey", "sslexpirydate", "getSslexpirydate", "setSslexpirydate", "sslpublickey", "getSslpublickey", "setSslpublickey", "trust", "getTrust", "setTrust", "describeContents", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChannelDetails implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String appname;
    private String apppackage;
    private String baseurl;
    private int chnid;
    private String chnname;
    private int cliid;
    private String cloudprojectnum;
    private String customerbaseurl;
    private String enckey;
    private String environment;
    private String exttrustpublickey;
    private String iv;
    private String langCode;
    private String lastrulemodified;
    private String licensekey;
    private String os;
    private String password;
    private String publickey;
    private String sslexpirydate;
    private String sslpublickey;
    private String trust;

    /* JADX INFO: renamed from: ai.protectt.app.security.shouldnotobfuscated.dto.ChannelDetails$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ChannelDetails> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChannelDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChannelDetails(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChannelDetails[] newArray(int size) {
            return new ChannelDetails[size];
        }
    }

    public ChannelDetails() {
        this.cloudprojectnum = "";
        this.langCode = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAppname() {
        return this.appname;
    }

    public final String getApppackage() {
        return this.apppackage;
    }

    public final String getBaseurl() {
        return this.baseurl;
    }

    public final int getChnid() {
        return this.chnid;
    }

    public final String getChnname() {
        return this.chnname;
    }

    public final int getCliid() {
        return this.cliid;
    }

    public final String getCloudprojectnum() {
        return this.cloudprojectnum;
    }

    public final String getCustomerbaseurl() {
        return this.customerbaseurl;
    }

    public final String getEnckey() {
        return this.enckey;
    }

    public final String getEnvironment() {
        return this.environment;
    }

    public final String getExttrustpublickey() {
        return this.exttrustpublickey;
    }

    public final String getIv() {
        return this.iv;
    }

    public final String getLangCode() {
        return this.langCode;
    }

    public final String getLastrulemodified() {
        return this.lastrulemodified;
    }

    public final String getLicensekey() {
        return this.licensekey;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getPublickey() {
        return this.publickey;
    }

    public final String getSslexpirydate() {
        return this.sslexpirydate;
    }

    public final String getSslpublickey() {
        return this.sslpublickey;
    }

    public final String getTrust() {
        return this.trust;
    }

    public final void setAppname(String str) {
        this.appname = str;
    }

    public final void setApppackage(String str) {
        this.apppackage = str;
    }

    public final void setBaseurl(String str) {
        this.baseurl = str;
    }

    public final void setChnid(int i10) {
        this.chnid = i10;
    }

    public final void setChnname(String str) {
        this.chnname = str;
    }

    public final void setCliid(int i10) {
        this.cliid = i10;
    }

    public final void setCloudprojectnum(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cloudprojectnum = str;
    }

    public final void setCustomerbaseurl(String str) {
        this.customerbaseurl = str;
    }

    public final void setEnckey(String str) {
        this.enckey = str;
    }

    public final void setEnvironment(String str) {
        this.environment = str;
    }

    public final void setExttrustpublickey(String str) {
        this.exttrustpublickey = str;
    }

    public final void setIv(String str) {
        this.iv = str;
    }

    public final void setLangCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.langCode = str;
    }

    public final void setLastrulemodified(String str) {
        this.lastrulemodified = str;
    }

    public final void setLicensekey(String str) {
        this.licensekey = str;
    }

    public final void setOs(String str) {
        this.os = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setPublickey(String str) {
        this.publickey = str;
    }

    public final void setSslexpirydate(String str) {
        this.sslexpirydate = str;
    }

    public final void setSslpublickey(String str) {
        this.sslpublickey = str;
    }

    public final void setTrust(String str) {
        this.trust = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.chnname);
        parcel.writeString(this.apppackage);
        parcel.writeString(this.licensekey);
        parcel.writeString(this.appname);
        parcel.writeString(this.password);
        parcel.writeString(this.lastrulemodified);
        parcel.writeString(this.trust);
        parcel.writeString(this.os);
        parcel.writeString(this.enckey);
        parcel.writeString(this.iv);
        parcel.writeString(this.baseurl);
        parcel.writeInt(this.cliid);
        parcel.writeInt(this.chnid);
        parcel.writeString(this.publickey);
        parcel.writeString(this.exttrustpublickey);
        parcel.writeString(this.sslexpirydate);
        parcel.writeString(this.cloudprojectnum);
        parcel.writeString(this.customerbaseurl);
        parcel.writeString(this.langCode);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChannelDetails(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.chnname = parcel.readString();
        this.apppackage = parcel.readString();
        this.licensekey = parcel.readString();
        this.appname = parcel.readString();
        this.password = parcel.readString();
        this.lastrulemodified = parcel.readString();
        this.trust = parcel.readString();
        this.os = parcel.readString();
        this.enckey = parcel.readString();
        this.iv = parcel.readString();
        this.baseurl = parcel.readString();
        this.cliid = parcel.readInt();
        this.chnid = parcel.readInt();
        this.publickey = parcel.readString();
        this.exttrustpublickey = parcel.readString();
        this.sslexpirydate = parcel.readString();
        this.cloudprojectnum = String.valueOf(parcel.readString());
        this.customerbaseurl = String.valueOf(parcel.readString());
        this.langCode = String.valueOf(parcel.readString());
    }
}
