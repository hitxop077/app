package easypay.listeners;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AppCallbacks {
    void onApiError(String str);

    void onNetworkError(String str);

    void onSmsReceived(String str, String str2);

    void onTerminateAssistLib(String str);

    void smsNotDetected(String str);

    void smsReceivedCallback(String str, boolean z10);
}
