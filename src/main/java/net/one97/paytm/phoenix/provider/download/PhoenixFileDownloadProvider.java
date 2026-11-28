package net.one97.paytm.phoenix.provider.download;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ(\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J*\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\tJ.\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J,\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0002¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/phoenix/provider/download/PhoenixFileDownloadProvider;", "", "<init>", "()V", "enqueueFileDownload", "", "context", "Landroid/content/Context;", HawkEyeUtils.FILE_NAME, "", "fileDownloadUrl", "useExternalStorage", "", "downloadHandler", "Lnet/one97/paytm/phoenix/provider/download/PhoenixFileDownloadProvider$OnFileDownloadedInterface;", "enqueueFileRemoval", "deletionHandler", "Lnet/one97/paytm/phoenix/provider/download/PhoenixFileDownloadProvider$OnFileDeletedInterface;", "removeFile", "getFilePath", "createFile", "Ljava/io/File;", "getDir", "isExternalStorageMounted", "createDownloadErrorForNoExternalStorageMounted", "Lnet/one97/paytm/phoenix/provider/download/FileDownloadError;", "createDownloadErrorForFileNotFound", "createDownloadErrorForFileNotDeleted", "Companion", "OnFileDownloadedInterface", "OnFileDeletedInterface", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixFileDownloadProvider {
    public static final int $stable = 0;
    public static final String FILES_DIR_NAME = "PHOENIX_DOWNLOADS";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/provider/download/PhoenixFileDownloadProvider$OnFileDeletedInterface;", "", "onFileDeletionOperationFinished", "", HawkEyeUtils.FILE_NAME, "", "success", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/phoenix/provider/download/FileDownloadError;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnFileDeletedInterface {
        void onFileDeletionOperationFinished(String fileName, boolean success, FileDownloadError error);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/provider/download/PhoenixFileDownloadProvider$OnFileDownloadedInterface;", "", "onDownloadOperationFinished", "", HawkEyeUtils.FILE_NAME, "", "fileDownloadUrl", "filePath", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/phoenix/provider/download/FileDownloadError;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnFileDownloadedInterface {
        void onDownloadOperationFinished(String fileName, String fileDownloadUrl, String filePath, FileDownloadError error);
    }

    private final FileDownloadError createDownloadErrorForFileNotDeleted() {
        return new FileDownloadError(7, FileDownloadErrorCodesKt.FILE_NOT_DELETED_ERR_MSG);
    }

    private final FileDownloadError createDownloadErrorForFileNotFound() {
        return new FileDownloadError(6, FileDownloadErrorCodesKt.FILE_NOT_FOUND_ERR_MSG);
    }

    private final FileDownloadError createDownloadErrorForNoExternalStorageMounted() {
        return new FileDownloadError(5, FileDownloadErrorCodesKt.EXTERNAL_STORAGE_NOT_MOUNTED_ERR_MSG);
    }

    private final File createFile(Context context, boolean useExternalStorage, String fileName, String fileDownloadUrl) {
        return new File(getDir(context, useExternalStorage, fileName, fileDownloadUrl), fileName);
    }

    public static /* synthetic */ File createFile$default(PhoenixFileDownloadProvider phoenixFileDownloadProvider, Context context, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        return phoenixFileDownloadProvider.createFile(context, z10, str, str2);
    }

    private final File getDir(Context context, boolean useExternalStorage, String fileName, String fileDownloadUrl) {
        File file;
        if (useExternalStorage) {
            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            file = new File((externalFilesDir != null ? externalFilesDir.getAbsolutePath() : null) + "/PHOENIX_DOWNLOADS");
        } else {
            file = new File(context.getFilesDir(), FILES_DIR_NAME);
        }
        YcaGN.eszJ2B0a.eszJ2B0a("Scoped Storage", "saveFileToExternalStorage file path: " + file);
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final boolean isExternalStorageMounted() {
        return Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeFile(Context context, String fileName, boolean useExternalStorage, OnFileDeletedInterface deletionHandler) {
        if (useExternalStorage && !isExternalStorageMounted()) {
            deletionHandler.onFileDeletionOperationFinished(fileName, false, createDownloadErrorForNoExternalStorageMounted());
            return;
        }
        File fileCreateFile$default = createFile$default(this, context, useExternalStorage, fileName, null, 8, null);
        if (!fileCreateFile$default.exists()) {
            deletionHandler.onFileDeletionOperationFinished(fileName, false, createDownloadErrorForFileNotFound());
        } else if (fileCreateFile$default.delete()) {
            deletionHandler.onFileDeletionOperationFinished(fileName, true, null);
        } else {
            deletionHandler.onFileDeletionOperationFinished(fileName, false, createDownloadErrorForFileNotDeleted());
        }
    }

    public final void enqueueFileDownload(Context context, final String fileName, final String fileDownloadUrl, boolean useExternalStorage, final OnFileDownloadedInterface downloadHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadHandler, "downloadHandler");
        if (useExternalStorage && !isExternalStorageMounted()) {
            downloadHandler.onDownloadOperationFinished(fileName, fileDownloadUrl, null, createDownloadErrorForNoExternalStorageMounted());
            return;
        }
        final String absolutePath = createFile(context, useExternalStorage, fileName, fileDownloadUrl).getAbsolutePath();
        FileDownloadTask.OnFileDownloadResultHandler onFileDownloadResultHandler = new FileDownloadTask.OnFileDownloadResultHandler() { // from class: net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider$enqueueFileDownload$downloadResultHandler$1
            @Override // net.one97.paytm.phoenix.provider.download.FileDownloadTask.OnFileDownloadResultHandler
            public void onDownloadResult(FileDownloadResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                downloadHandler.onDownloadOperationFinished(fileName, fileDownloadUrl, result.getSuccess() ? absolutePath : null, result.getError());
            }
        };
        Intrinsics.checkNotNull(absolutePath);
        new FileDownloadTask(fileDownloadUrl, absolutePath, FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, onFileDownloadResultHandler).execute(new Void[0]);
    }

    public final void enqueueFileRemoval(final Context context, final String fileName, final boolean useExternalStorage, final OnFileDeletedInterface deletionHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deletionHandler, "deletionHandler");
        AsyncTask.execute(new Runnable() { // from class: net.one97.paytm.phoenix.provider.download.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.removeFile(context, fileName, useExternalStorage, deletionHandler);
            }
        });
    }

    public final String getFilePath(Context context, boolean useExternalStorage, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCreateFile$default = createFile$default(this, context, useExternalStorage, fileName, null, 8, null);
        if (fileCreateFile$default.exists()) {
            return fileCreateFile$default.getAbsolutePath();
        }
        return null;
    }
}
