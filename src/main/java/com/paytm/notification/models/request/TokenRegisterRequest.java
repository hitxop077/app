package com.paytm.notification.models.request;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/paytm/notification/models/request/TokenRegisterRequest;", "", "<init>", "()V", "geoLocation", "Lcom/paytm/notification/models/request/GeoLocation;", "getGeoLocation", "()Lcom/paytm/notification/models/request/GeoLocation;", "setGeoLocation", "(Lcom/paytm/notification/models/request/GeoLocation;)V", "deviceDetails", "Lcom/paytm/notification/models/request/DeviceDetails;", "getDeviceDetails", "()Lcom/paytm/notification/models/request/DeviceDetails;", "setDeviceDetails", "(Lcom/paytm/notification/models/request/DeviceDetails;)V", "messaging", "Lcom/paytm/notification/models/request/Messaging;", "getMessaging", "()Lcom/paytm/notification/models/request/Messaging;", "setMessaging", "(Lcom/paytm/notification/models/request/Messaging;)V", PaytmDbTables$ContactLogColumns.USER, "Lcom/paytm/notification/models/request/User;", "getUser", "()Lcom/paytm/notification/models/request/User;", "setUser", "(Lcom/paytm/notification/models/request/User;)V", "isCompressionEnabled", "", "()Ljava/lang/Boolean;", "setCompressionEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenRegisterRequest {

    @SerializedName("deviceDetails")
    private DeviceDetails deviceDetails;

    @SerializedName("geoLocation")
    private GeoLocation geoLocation;

    @SerializedName("isCompressionEnabled")
    private Boolean isCompressionEnabled;

    @SerializedName("messaging")
    private Messaging messaging;

    @SerializedName(PaytmDbTables$ContactLogColumns.USER)
    private User user;

    public final DeviceDetails getDeviceDetails() {
        return this.deviceDetails;
    }

    public final GeoLocation getGeoLocation() {
        return this.geoLocation;
    }

    public final Messaging getMessaging() {
        return this.messaging;
    }

    public final User getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: isCompressionEnabled, reason: from getter */
    public final Boolean getIsCompressionEnabled() {
        return this.isCompressionEnabled;
    }

    public final void setCompressionEnabled(Boolean bool) {
        this.isCompressionEnabled = bool;
    }

    public final void setDeviceDetails(DeviceDetails deviceDetails) {
        this.deviceDetails = deviceDetails;
    }

    public final void setGeoLocation(GeoLocation geoLocation) {
        this.geoLocation = geoLocation;
    }

    public final void setMessaging(Messaging messaging) {
        this.messaging = messaging;
    }

    public final void setUser(User user) {
        this.user = user;
    }
}
