package net.one97.paytm.phoenix.provider.download;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"NOT_OK_HTTP_STATUS_ERR_CODE", "", "NOT_OK_HTTP_STATUS_ERR_MSG_PREFIX", "", "EXCEPTION_ERR_CODE", "CANCELLATION_ERR_CODE", "CANCELLATION_ERR_MSG", "EXTERNAL_STORAGE_NOT_MOUNTED_ERR_CODE", "EXTERNAL_STORAGE_NOT_MOUNTED_ERR_MSG", "FILE_NOT_FOUND_ERR_CODE", "FILE_NOT_FOUND_ERR_MSG", "FILE_NOT_DELETED_ERR_CODE", "FILE_NOT_DELETED_ERR_MSG", "UNKNOWN_HOST_EXCEPTION_ERR_CODE", "SOCKET_TIMEOUT_EXCEPTION_ERR_CODE", "WRITE_ERR_CODE", "phoenix_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadErrorCodesKt {
    public static final int CANCELLATION_ERR_CODE = 3;
    public static final String CANCELLATION_ERR_MSG = "The download operation was cancelled.";
    public static final int EXCEPTION_ERR_CODE = 2;
    public static final int EXTERNAL_STORAGE_NOT_MOUNTED_ERR_CODE = 5;
    public static final String EXTERNAL_STORAGE_NOT_MOUNTED_ERR_MSG = "External storage is not mounted.";
    public static final int FILE_NOT_DELETED_ERR_CODE = 7;
    public static final String FILE_NOT_DELETED_ERR_MSG = "File could not be deleted.";
    public static final int FILE_NOT_FOUND_ERR_CODE = 6;
    public static final String FILE_NOT_FOUND_ERR_MSG = "File not found.";
    public static final int NOT_OK_HTTP_STATUS_ERR_CODE = 1;
    public static final String NOT_OK_HTTP_STATUS_ERR_MSG_PREFIX = "The server returned a not OK HTTP Response Code: ";
    public static final int SOCKET_TIMEOUT_EXCEPTION_ERR_CODE = 9;
    public static final int UNKNOWN_HOST_EXCEPTION_ERR_CODE = 8;
    public static final int WRITE_ERR_CODE = 10;
}
