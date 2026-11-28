package net.one97.paytm.cllibsdk.instrumentation;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/cllibsdk/instrumentation/CllibSdkTraceCommunicator;", "", "pushTracesToHawkeye", "", "cllibSdkTraceInfo", "Lnet/one97/paytm/cllibsdk/instrumentation/CllibSdkTrace;", "getAppSessionTime", "", "getAppContext", "Landroid/content/Context;", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CllibSdkTraceCommunicator {
    Context getAppContext();

    long getAppSessionTime();

    void pushTracesToHawkeye(CllibSdkTrace cllibSdkTraceInfo);
}
