package com.paytm.network.download;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/paytm/network/download/FileDownloaderDefaultValues;", "", "<init>", "()V", "DEFAULT_RETRIES", "", "getDEFAULT_RETRIES", "()I", "MAX_RETRY_COUNT", "TIMEOUT_MULTIPLIER", "", "CONNECTION_TIMEOUT_MS", "WRITE_TIMEOUT_MS", "READ_TIMEOUT_MS", "CONNECTION_POOL_SIZE", "CONNECTION_KEEP_ALIVE", "", "BUFFER_SIZE", "MAX_CONTENT_LENGTH_FOR_RAW_RESPONSE", "DEFAULT_CONTENT_LENGTH_FOR_RAW_RESPONSE", "FILE_DOWNLOAD_FOLDER_SIZE", "DEFAULT_FILE_EXPIRY_TIME", "PROGRESS_RESPONSE_RECEIVED", "PROGRESS_STREAM_RESPONSE_MIN", "PROGRESS_STREAM_RESPONSE_MAX", "PROGRESS_END", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloaderDefaultValues {
    public static final int BUFFER_SIZE = 5120;
    public static final long CONNECTION_KEEP_ALIVE = 5;
    public static final int CONNECTION_POOL_SIZE = 2;
    public static final int CONNECTION_TIMEOUT_MS = 60000;
    public static final long DEFAULT_CONTENT_LENGTH_FOR_RAW_RESPONSE = 5242880;
    public static final long DEFAULT_FILE_EXPIRY_TIME = 31536000;
    private static final int DEFAULT_RETRIES = 0;
    public static final long FILE_DOWNLOAD_FOLDER_SIZE = 52428800;
    public static final FileDownloaderDefaultValues INSTANCE = new FileDownloaderDefaultValues();
    private static final long MAX_CONTENT_LENGTH_FOR_RAW_RESPONSE = 20971520;
    public static final int MAX_RETRY_COUNT = 3;
    public static final int PROGRESS_END = 100;
    public static final int PROGRESS_RESPONSE_RECEIVED = 1;
    public static final int PROGRESS_STREAM_RESPONSE_MAX = 99;
    public static final int PROGRESS_STREAM_RESPONSE_MIN = 2;
    public static final int READ_TIMEOUT_MS = 60000;
    public static final float TIMEOUT_MULTIPLIER = 1.0f;
    public static final int WRITE_TIMEOUT_MS = 60000;

    private FileDownloaderDefaultValues() {
    }

    public final int getDEFAULT_RETRIES() {
        return DEFAULT_RETRIES;
    }
}
