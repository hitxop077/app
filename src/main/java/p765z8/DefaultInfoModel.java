package p765z8;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: renamed from: z8.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u008b\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0094\u0001\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b-\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b.\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b0\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b1\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b2\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b3\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b4\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b\u000f\u0010\u0015¨\u00065"}, d2 = {"Lz8/N1vNRFSd;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/oauth/networkmodule/OauthDataModel;", "", SFMiYa.KEY_SIGN_UP_LAST_NAME, "", "phoneVerificationStatus", HicDZW.KEY_PHONE, "email", "emailVerificationStatus", "dob", "gender", "displayName", SFMiYa.KEY_SIGN_UP_FIRST_NAME, "emailNotificationEnabled", SFMiYa.IS_KYC, "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lz8/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLastName", "Ljava/lang/Boolean;", "getPhoneVerificationStatus", "getPhone", "getEmail", "getEmailVerificationStatus", "getDob", "getGender", "getDisplayName", "getFirstName", "getEmailNotificationEnabled", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DefaultInfoModel extends PBNetworkDataModel {

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("dob")
    private final String dob;

    @SerializedName("email")
    private final String email;

    @SerializedName("emailNotificationEnabled")
    private final Boolean emailNotificationEnabled;

    @SerializedName("emailVerificationStatus")
    private final Boolean emailVerificationStatus;

    @SerializedName(SFMiYa.KEY_SIGN_UP_FIRST_NAME)
    private final String firstName;

    @SerializedName("gender")
    private final String gender;

    @SerializedName(SFMiYa.IS_KYC)
    private final Boolean isKyc;

    @SerializedName(SFMiYa.KEY_SIGN_UP_LAST_NAME)
    private final String lastName;

    @SerializedName(HicDZW.KEY_PHONE)
    private final String phone;

    @SerializedName("phoneVerificationStatus")
    private final Boolean phoneVerificationStatus;

    public DefaultInfoModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ DefaultInfoModel copy$default(DefaultInfoModel defaultInfoModel, String str, Boolean bool, String str2, String str3, Boolean bool2, String str4, String str5, String str6, String str7, Boolean bool3, Boolean bool4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = defaultInfoModel.lastName;
        }
        if ((i10 & 2) != 0) {
            bool = defaultInfoModel.phoneVerificationStatus;
        }
        if ((i10 & 4) != 0) {
            str2 = defaultInfoModel.phone;
        }
        if ((i10 & 8) != 0) {
            str3 = defaultInfoModel.email;
        }
        if ((i10 & 16) != 0) {
            bool2 = defaultInfoModel.emailVerificationStatus;
        }
        if ((i10 & 32) != 0) {
            str4 = defaultInfoModel.dob;
        }
        if ((i10 & 64) != 0) {
            str5 = defaultInfoModel.gender;
        }
        if ((i10 & 128) != 0) {
            str6 = defaultInfoModel.displayName;
        }
        if ((i10 & 256) != 0) {
            str7 = defaultInfoModel.firstName;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            bool3 = defaultInfoModel.emailNotificationEnabled;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            bool4 = defaultInfoModel.isKyc;
        }
        Boolean bool5 = bool3;
        Boolean bool6 = bool4;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        Boolean bool7 = bool2;
        String str12 = str2;
        return defaultInfoModel.copy(str, bool, str12, str3, bool7, str10, str11, str8, str9, bool5, bool6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getEmailNotificationEnabled() {
        return this.emailNotificationEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsKyc() {
        return this.isKyc;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getPhoneVerificationStatus() {
        return this.phoneVerificationStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getEmailVerificationStatus() {
        return this.emailVerificationStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDob() {
        return this.dob;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public final DefaultInfoModel copy(String lastName, Boolean phoneVerificationStatus, String phone, String email, Boolean emailVerificationStatus, String dob, String gender, String displayName, String firstName, Boolean emailNotificationEnabled, Boolean isKyc) {
        return new DefaultInfoModel(lastName, phoneVerificationStatus, phone, email, emailVerificationStatus, dob, gender, displayName, firstName, emailNotificationEnabled, isKyc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultInfoModel)) {
            return false;
        }
        DefaultInfoModel defaultInfoModel = (DefaultInfoModel) other;
        return Intrinsics.areEqual(this.lastName, defaultInfoModel.lastName) && Intrinsics.areEqual(this.phoneVerificationStatus, defaultInfoModel.phoneVerificationStatus) && Intrinsics.areEqual(this.phone, defaultInfoModel.phone) && Intrinsics.areEqual(this.email, defaultInfoModel.email) && Intrinsics.areEqual(this.emailVerificationStatus, defaultInfoModel.emailVerificationStatus) && Intrinsics.areEqual(this.dob, defaultInfoModel.dob) && Intrinsics.areEqual(this.gender, defaultInfoModel.gender) && Intrinsics.areEqual(this.displayName, defaultInfoModel.displayName) && Intrinsics.areEqual(this.firstName, defaultInfoModel.firstName) && Intrinsics.areEqual(this.emailNotificationEnabled, defaultInfoModel.emailNotificationEnabled) && Intrinsics.areEqual(this.isKyc, defaultInfoModel.isKyc);
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getDob() {
        return this.dob;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Boolean getEmailNotificationEnabled() {
        return this.emailNotificationEnabled;
    }

    public final Boolean getEmailVerificationStatus() {
        return this.emailVerificationStatus;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final Boolean getPhoneVerificationStatus() {
        return this.phoneVerificationStatus;
    }

    public int hashCode() {
        String str = this.lastName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.phoneVerificationStatus;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.phone;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.email;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool2 = this.emailVerificationStatus;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.dob;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gender;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayName;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.firstName;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool3 = this.emailNotificationEnabled;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isKyc;
        return iHashCode10 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final Boolean isKyc() {
        return this.isKyc;
    }

    public String toString() {
        return "DefaultInfoModel(lastName=" + this.lastName + ", phoneVerificationStatus=" + this.phoneVerificationStatus + ", phone=" + this.phone + ", email=" + this.email + ", emailVerificationStatus=" + this.emailVerificationStatus + ", dob=" + this.dob + ", gender=" + this.gender + ", displayName=" + this.displayName + ", firstName=" + this.firstName + ", emailNotificationEnabled=" + this.emailNotificationEnabled + ", isKyc=" + this.isKyc + ")";
    }

    public /* synthetic */ DefaultInfoModel(String str, Boolean bool, String str2, String str3, Boolean bool2, String str4, String str5, String str6, String str7, Boolean bool3, Boolean bool4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : bool2, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : bool4);
    }

    public DefaultInfoModel(String str, Boolean bool, String str2, String str3, Boolean bool2, String str4, String str5, String str6, String str7, Boolean bool3, Boolean bool4) {
        this.lastName = str;
        this.phoneVerificationStatus = bool;
        this.phone = str2;
        this.email = str3;
        this.emailVerificationStatus = bool2;
        this.dob = str4;
        this.gender = str5;
        this.displayName = str6;
        this.firstName = str7;
        this.emailNotificationEnabled = bool3;
        this.isKyc = bool4;
    }
}
