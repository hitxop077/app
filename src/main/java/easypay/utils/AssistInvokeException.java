package easypay.utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AssistInvokeException extends Exception {
    public static final String ERROR_CODE_SDK_NOT_CONFIGURED = "SDK_NOT_CONFIGURED";
    private final String errorCode;

    public AssistInvokeException() {
        this.errorCode = ERROR_CODE_SDK_NOT_CONFIGURED;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        return super.getCause();
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    public AssistInvokeException(String str) {
        super(str);
        this.errorCode = ERROR_CODE_SDK_NOT_CONFIGURED;
    }

    public AssistInvokeException(String str, String str2) {
        super(str);
        this.errorCode = str2 == null ? ERROR_CODE_SDK_NOT_CONFIGURED : str2;
    }

    public AssistInvokeException(String str, Throwable th2, boolean z10, boolean z11) {
        super(str, th2, z10, z11);
        this.errorCode = ERROR_CODE_SDK_NOT_CONFIGURED;
    }
}
