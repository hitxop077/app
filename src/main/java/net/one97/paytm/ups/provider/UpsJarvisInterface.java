package net.one97.paytm.ups.provider;

import android.app.Application;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/ups/provider/UpsJarvisInterface;", "", "getApplicationContext", "Landroid/app/Application;", "getUpsSdkUrlV1", "", "getUpsSdkUrlV2", "getSSOToken", "getUserId", "getAppVersion", "getDeviceId", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpsJarvisInterface {
    String getAppVersion();

    Application getApplicationContext();

    String getDeviceId();

    String getSSOToken();

    String getUpsSdkUrlV1();

    String getUpsSdkUrlV2();

    String getUserId();
}
