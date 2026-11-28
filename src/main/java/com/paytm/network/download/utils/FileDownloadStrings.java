package com.paytm.network.download.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/paytm/network/download/utils/FileDownloadStrings;", "", "<init>", "()V", "STATUS_IN_PROGRESS_ERROR_MESSAGE", "", "FILE_EXPIRED_ERROR_MESSAGE", "INVALID_FILE_PATH_ERROR_MESSAGE", "FORCE_DOWNLOAD_ERROR_MESSAGE", "NO_ENTRY_ERROR_MESSAGE", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadStrings {
    public static final String FILE_EXPIRED_ERROR_MESSAGE = "File already expired";
    public static final String FORCE_DOWNLOAD_ERROR_MESSAGE = "File present and not expired but require force download";
    public static final FileDownloadStrings INSTANCE = new FileDownloadStrings();
    public static final String INVALID_FILE_PATH_ERROR_MESSAGE = "File path not found";
    public static final String NO_ENTRY_ERROR_MESSAGE = "No Entry for this File found";
    public static final String STATUS_IN_PROGRESS_ERROR_MESSAGE = "File download not completed";

    private FileDownloadStrings() {
    }
}
