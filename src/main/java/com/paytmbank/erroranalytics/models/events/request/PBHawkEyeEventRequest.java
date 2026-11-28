package com.paytmbank.erroranalytics.models.events.request;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBHawkEyeEventRequest {

    @SerializedName("channel")
    private String channel;

    @SerializedName("clientId")
    private String clientId;

    @SerializedName("deviceId")
    private String deviceId;

    @SerializedName("deviceManufacturer")
    private String deviceManufacturer;

    @SerializedName(PayUtility.DEVICE_NAME)
    private String deviceName;

    @SerializedName("events")
    private List<Object> events;

    @SerializedName("osType")
    private String osType;

    @SerializedName("osVersion")
    private String osVersion;

    @SerializedName("userId")
    private String userId;

    public String getChannel() {
        return this.channel;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceManufacturer() {
        return this.deviceManufacturer;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public List<Object> getEvents() {
        return this.events;
    }

    public String getOsType() {
        return this.osType;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceManufacturer(String str) {
        this.deviceManufacturer = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setEvents(List<Object> list) {
        this.events = list;
    }

    public void setOsType(String str) {
        this.osType = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        return this.events.toString();
    }
}
