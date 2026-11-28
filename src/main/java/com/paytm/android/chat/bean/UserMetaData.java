package com.paytm.android.chat.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b\f\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/paytm/android/chat/bean/UserMetaData;", "", "name", "", "userType", "Lcom/paytm/android/chat/bean/UserType;", "locationString", "logoUrl", "addressString", "paytmChannelId", "registrationStatus", "Lcom/paytm/android/chat/bean/RegistrationStatus;", "isNameMigrated", "", "<init>", "(Ljava/lang/String;Lcom/paytm/android/chat/bean/UserType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/bean/RegistrationStatus;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getUserType", "()Lcom/paytm/android/chat/bean/UserType;", "setUserType", "(Lcom/paytm/android/chat/bean/UserType;)V", "getLocationString", "setLocationString", "getLogoUrl", "setLogoUrl", "getAddressString", "setAddressString", "getPaytmChannelId", "setPaytmChannelId", "getRegistrationStatus", "()Lcom/paytm/android/chat/bean/RegistrationStatus;", "setRegistrationStatus", "(Lcom/paytm/android/chat/bean/RegistrationStatus;)V", "()Ljava/lang/Boolean;", "setNameMigrated", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserMetaData {
    public static final int $stable = 8;
    private String addressString;
    private Boolean isNameMigrated;
    private String locationString;
    private String logoUrl;
    private String name;
    private String paytmChannelId;
    private RegistrationStatus registrationStatus;
    private UserType userType;

    public UserMetaData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public final String getAddressString() {
        return this.addressString;
    }

    public final String getLocationString() {
        return this.locationString;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaytmChannelId() {
        return this.paytmChannelId;
    }

    public final RegistrationStatus getRegistrationStatus() {
        return this.registrationStatus;
    }

    public final UserType getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: isNameMigrated, reason: from getter */
    public final Boolean getIsNameMigrated() {
        return this.isNameMigrated;
    }

    public final void setAddressString(String str) {
        this.addressString = str;
    }

    public final void setLocationString(String str) {
        this.locationString = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameMigrated(Boolean bool) {
        this.isNameMigrated = bool;
    }

    public final void setPaytmChannelId(String str) {
        this.paytmChannelId = str;
    }

    public final void setRegistrationStatus(RegistrationStatus registrationStatus) {
        this.registrationStatus = registrationStatus;
    }

    public final void setUserType(UserType userType) {
        this.userType = userType;
    }

    public UserMetaData(String str, UserType userType, String str2, String str3, String str4, String str5, RegistrationStatus registrationStatus, Boolean bool) {
        this.name = str;
        this.userType = userType;
        this.locationString = str2;
        this.logoUrl = str3;
        this.addressString = str4;
        this.paytmChannelId = str5;
        this.registrationStatus = registrationStatus;
        this.isNameMigrated = bool;
    }

    public /* synthetic */ UserMetaData(String str, UserType userType, String str2, String str3, String str4, String str5, RegistrationStatus registrationStatus, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? UserType.CUSTOMER : userType, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? RegistrationStatus.COMPLETE : registrationStatus, (i10 & 128) != 0 ? null : bool);
    }
}
