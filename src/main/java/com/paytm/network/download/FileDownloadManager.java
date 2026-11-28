package com.paytm.network.download;

import android.content.Context;
import com.paytm.network.download.data_source.database.FileDownloadTrackerDB;
import com.paytm.network.download.data_source.database.FileDownloadTrackerDao;
import com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl;
import com.paytm.network.download.domain.use_cases.CheckDataInCache;
import com.paytm.network.download.domain.use_cases.DeleteFileFromCache;
import com.paytm.network.download.domain.use_cases.SerializerUseCases;
import com.paytm.network.download.domain.use_cases.UpdateEntryInDatabase;
import com.paytm.network.download.utils.RequestQueueManager;
import com.paytm.network.utils.CommonRequestUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010%\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\b\u0010'\u001a\u0004\u0018\u00010\u0007J\u000e\u0010(\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u0007J\r\u0010)\u001a\u00020\u0005H\u0000¢\u0006\u0002\b*J\u0006\u0010+\u001a\u00020\"J\u000e\u0010,\u001a\u00020&2\u0006\u0010!\u001a\u00020\"J\u0006\u0010-\u001a\u00020\"J\u000e\u0010.\u001a\u00020&2\u0006\u0010#\u001a\u00020\"J\u0006\u0010/\u001a\u00020\"J\u000e\u00100\u001a\u00020&2\u0006\u0010$\u001a\u00020\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/paytm/network/download/FileDownloadManager;", "", "<init>", "()V", "context", "Landroid/content/Context;", "userAgent", "", "requestQueueManager", "Lcom/paytm/network/download/utils/RequestQueueManager;", "getRequestQueueManager", "()Lcom/paytm/network/download/utils/RequestQueueManager;", "requestQueueManager$delegate", "Lkotlin/Lazy;", "fileDownloadTrackerDao", "Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "getFileDownloadTrackerDao", "()Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "fileDownloadTrackerDao$delegate", "fileDownloadCacheRepo", "Lcom/paytm/network/download/data_source/repository/FileDownloadCacheRepoImpl;", "getFileDownloadCacheRepo", "()Lcom/paytm/network/download/data_source/repository/FileDownloadCacheRepoImpl;", "fileDownloadCacheRepo$delegate", "fileDownloadSerializer", "Lcom/paytm/network/download/FileDownloadSerializer;", "getFileDownloadSerializer$networkmodule_release", "()Lcom/paytm/network/download/FileDownloadSerializer;", "fileDownloadSerializer$delegate", "fileDownloadPath", "getFileDownloadPath$networkmodule_release", "()Ljava/lang/String;", "fileDownloadPath$delegate", "fileDownloadMaxLengthSize", "", "fileDownloadFolderSize", "fileExpiryTime", "init", "", "getUserAgent", "setUserAgent", "getContext", "getContext$networkmodule_release", "getFileDownloadMaxLengthSize", "setFileDownloadMaxLengthSize", "getFileDownloadFolderSize", "setFileDownloadFolderSize", "getFileExpiryTime", "setFileExpiryTime", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadManager {
    private static Context context;
    private static String userAgent;
    public static final FileDownloadManager INSTANCE = new FileDownloadManager();

    /* JADX INFO: renamed from: requestQueueManager$delegate, reason: from kotlin metadata */
    private static final Lazy requestQueueManager = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FileDownloadManager.requestQueueManager_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: fileDownloadTrackerDao$delegate, reason: from kotlin metadata */
    private static final Lazy fileDownloadTrackerDao = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FileDownloadManager.fileDownloadTrackerDao_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: fileDownloadCacheRepo$delegate, reason: from kotlin metadata */
    private static final Lazy fileDownloadCacheRepo = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FileDownloadManager.fileDownloadCacheRepo_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: fileDownloadSerializer$delegate, reason: from kotlin metadata */
    private static final Lazy fileDownloadSerializer = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FileDownloadManager.fileDownloadSerializer_delegate$lambda$3();
        }
    });

    /* JADX INFO: renamed from: fileDownloadPath$delegate, reason: from kotlin metadata */
    private static final Lazy fileDownloadPath = LazyKt.lazy(new Function0() { // from class: com.paytm.network.download.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FileDownloadManager.fileDownloadPath_delegate$lambda$4();
        }
    });
    private static long fileDownloadMaxLengthSize = FileDownloaderDefaultValues.DEFAULT_CONTENT_LENGTH_FOR_RAW_RESPONSE;
    private static long fileDownloadFolderSize = FileDownloaderDefaultValues.FILE_DOWNLOAD_FOLDER_SIZE;
    private static long fileExpiryTime = 31536000;

    private FileDownloadManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileDownloadCacheRepoImpl fileDownloadCacheRepo_delegate$lambda$2() {
        return new FileDownloadCacheRepoImpl(INSTANCE.getFileDownloadTrackerDao(), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fileDownloadPath_delegate$lambda$4() {
        Context context2 = context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        return context2.getApplicationContext().getFilesDir().getAbsolutePath() + CommonRequestUtils.FILE_DOWNLOAD_DIRECTORY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileDownloadSerializer fileDownloadSerializer_delegate$lambda$3() {
        FileDownloadManager fileDownloadManager = INSTANCE;
        int i10 = 2;
        return new FileDownloadSerializer(fileDownloadManager.getRequestQueueManager(), new SerializerUseCases(new UpdateEntryInDatabase(fileDownloadManager.getFileDownloadCacheRepo(), null, i10, 0 == true ? 1 : 0), new CheckDataInCache(fileDownloadManager.getFileDownloadCacheRepo(), 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0), new DeleteFileFromCache(fileDownloadManager.getFileDownloadCacheRepo())), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileDownloadTrackerDao fileDownloadTrackerDao_delegate$lambda$1() {
        return FileDownloadTrackerDB.INSTANCE.getFileDownloadTrackerDao(INSTANCE.getContext$networkmodule_release());
    }

    private final FileDownloadCacheRepoImpl getFileDownloadCacheRepo() {
        return (FileDownloadCacheRepoImpl) fileDownloadCacheRepo.getValue();
    }

    private final FileDownloadTrackerDao getFileDownloadTrackerDao() {
        return (FileDownloadTrackerDao) fileDownloadTrackerDao.getValue();
    }

    private final RequestQueueManager getRequestQueueManager() {
        return (RequestQueueManager) requestQueueManager.getValue();
    }

    public static /* synthetic */ void init$default(FileDownloadManager fileDownloadManager, Context context2, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        fileDownloadManager.init(context2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RequestQueueManager requestQueueManager_delegate$lambda$0() {
        return new RequestQueueManager();
    }

    public final Context getContext$networkmodule_release() {
        Context context2 = context;
        if (context2 != null) {
            return context2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final long getFileDownloadFolderSize() {
        long j10 = fileDownloadFolderSize;
        return j10 < 0 ? FileDownloaderDefaultValues.FILE_DOWNLOAD_FOLDER_SIZE : j10;
    }

    public final long getFileDownloadMaxLengthSize() {
        long j10 = fileDownloadMaxLengthSize;
        if (j10 <= 0) {
            return FileDownloaderDefaultValues.DEFAULT_CONTENT_LENGTH_FOR_RAW_RESPONSE;
        }
        return j10 > getFileDownloadFolderSize() ? getFileDownloadFolderSize() : fileDownloadMaxLengthSize;
    }

    public final String getFileDownloadPath$networkmodule_release() {
        return (String) fileDownloadPath.getValue();
    }

    public final FileDownloadSerializer getFileDownloadSerializer$networkmodule_release() {
        return (FileDownloadSerializer) fileDownloadSerializer.getValue();
    }

    public final long getFileExpiryTime() {
        long j10 = fileExpiryTime;
        if (j10 <= 0) {
            return 31536000L;
        }
        return j10;
    }

    public final String getUserAgent() {
        String str = userAgent;
        if (str != null) {
            return str;
        }
        return null;
    }

    public final void init(Context context2, String userAgent2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        if (context2.getApplicationContext() != context2) {
            throw new IllegalArgumentException("Only Application Context allowed!");
        }
        context = context2;
        if (userAgent2 != null) {
            userAgent = userAgent2;
        }
    }

    public final void setFileDownloadFolderSize(long fileDownloadFolderSize2) {
        fileDownloadFolderSize = fileDownloadFolderSize2;
    }

    public final void setFileDownloadMaxLengthSize(long fileDownloadMaxLengthSize2) {
        fileDownloadMaxLengthSize = fileDownloadMaxLengthSize2;
    }

    public final void setFileExpiryTime(long fileExpiryTime2) {
        fileExpiryTime = fileExpiryTime2;
    }

    public final void setUserAgent(String userAgent2) {
        Intrinsics.checkNotNullParameter(userAgent2, "userAgent");
        userAgent = userAgent2;
    }
}
