package p021ai.protectt.app.security.main;

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b¨\u0006\t"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract;", "", "EventNotified", "IntegrationErrorCallBack", "LocationPermissionCallBack", "MonitorEventNotified", "PlayIntegrity", "SdkCallBacks", "VulnerabilityCallBack", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AppProtecttInteractorContract {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$EventNotified;", "", "initEvents", "", "response", "", "onEvents", "Lai/protectt/app/security/shouldnotobfuscated/dto/Response;", "userActionForEvent", "action", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface EventNotified {
        void initEvents(int response);

        void onEvents(Response response);

        void userActionForEvent(String action, Response response);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$IntegrationErrorCallBack;", "", "onIntegrationError", "", "errorCode", "", "errorMessage", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface IntegrationErrorCallBack {
        void onIntegrationError(int errorCode, String errorMessage);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$LocationPermissionCallBack;", "", "onDeny", "", "onGranted", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface LocationPermissionCallBack {
        void onDeny();

        void onGranted();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$MonitorEventNotified;", "", "onMonitorEvents", "", "response", "Lai/protectt/app/security/shouldnotobfuscated/dto/Response;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface MonitorEventNotified {
        void onMonitorEvents(Response response);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$PlayIntegrity;", "", "forceRetry", "", "canRetry", "", "getIntegrityError", "errorCode", "", "errorMessage", "", "getIntegrityFullResponse", "integrityFullResp", "getIntegrityStatus", "integrityResp", "showIntegrityRetry", "isRetry", "activity", "Landroid/app/Activity;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface PlayIntegrity {
        void forceRetry(boolean canRetry);

        void getIntegrityError(int errorCode, String errorMessage);

        void getIntegrityFullResponse(String integrityFullResp);

        void getIntegrityStatus(String integrityResp);

        void showIntegrityRetry(boolean isRetry, Activity activity);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bH&J,\u0010\t\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bH&¨\u0006\n"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$SdkCallBacks;", "", "safe", "", "response", "Ljava/util/HashMap;", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Response;", "Lkotlin/collections/HashMap;", "vulnerable", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface SdkCallBacks {
        void safe(HashMap<Integer, Response> response);

        void vulnerable(HashMap<Integer, Response> response);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n"}, d2 = {"Lai/protectt/app/security/main/AppProtecttInteractorContract$VulnerabilityCallBack;", "", "onAppProtecttNotify", "", "dialog", "Landroid/view/View;", "onVulnerabilityReceive", "receivedThreats", "", "", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface VulnerabilityCallBack {
        void onAppProtecttNotify(View dialog);

        void onVulnerabilityReceive(List<Integer> receivedThreats);
    }
}
