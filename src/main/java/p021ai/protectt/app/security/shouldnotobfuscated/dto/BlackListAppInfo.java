package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/BlackListAppInfo;", "", "appName", "", "appPackage", "appVersion", "appHashOne", "appHashTwo", "appHashThree", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppHashOne", "()Ljava/lang/String;", "setAppHashOne", "(Ljava/lang/String;)V", "getAppHashThree", "setAppHashThree", "getAppHashTwo", "setAppHashTwo", "getAppName", "setAppName", "getAppPackage", "setAppPackage", "getAppVersion", "setAppVersion", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BlackListAppInfo {

    @SerializedName("appHashOne")
    private String appHashOne;

    @SerializedName("appHashThree")
    private String appHashThree;

    @SerializedName("appHashTwo")
    private String appHashTwo;

    @SerializedName("appName")
    private String appName;

    @SerializedName("appPackage")
    private String appPackage;

    @SerializedName("appVersion")
    private String appVersion;

    public BlackListAppInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final String getAppHashOne() {
        return this.appHashOne;
    }

    public final String getAppHashThree() {
        return this.appHashThree;
    }

    public final String getAppHashTwo() {
        return this.appHashTwo;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppPackage() {
        return this.appPackage;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final void setAppHashOne(String str) {
        this.appHashOne = str;
    }

    public final void setAppHashThree(String str) {
        this.appHashThree = str;
    }

    public final void setAppHashTwo(String str) {
        this.appHashTwo = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAppPackage(String str) {
        this.appPackage = str;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public BlackListAppInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.appName = str;
        this.appPackage = str2;
        this.appVersion = str3;
        this.appHashOne = str4;
        this.appHashTwo = str5;
        this.appHashThree = str6;
    }

    public /* synthetic */ BlackListAppInfo(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6);
    }
}
