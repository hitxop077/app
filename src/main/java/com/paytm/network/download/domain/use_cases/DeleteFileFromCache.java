package com.paytm.network.download.domain.use_cases;

import com.paytm.network.download.domain.repository.FileDownloadCacheRepo;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache;", "", "fileDownloadCacheRepository", "Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;", "<init>", "(Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;)V", "invoke", "", "data", "Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType;", "(Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FileDeletionType", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeleteFileFromCache {
    private final FileDownloadCacheRepo fileDownloadCacheRepository;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType;", "", "<init>", "()V", "ByUrl", "ByFilePath", "Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType$ByFilePath;", "Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType$ByUrl;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class FileDeletionType {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType$ByFilePath;", "Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType;", "filePath", "", "<init>", "(Ljava/lang/String;)V", "getFilePath", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ByFilePath extends FileDeletionType {
            private final String filePath;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ByFilePath(String filePath) {
                super(null);
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                this.filePath = filePath;
            }

            public static /* synthetic */ ByFilePath copy$default(ByFilePath byFilePath, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = byFilePath.filePath;
                }
                return byFilePath.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getFilePath() {
                return this.filePath;
            }

            public final ByFilePath copy(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                return new ByFilePath(filePath);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ByFilePath) && Intrinsics.areEqual(this.filePath, ((ByFilePath) other).filePath);
            }

            public final String getFilePath() {
                return this.filePath;
            }

            public int hashCode() {
                return this.filePath.hashCode();
            }

            public String toString() {
                return "ByFilePath(filePath=" + this.filePath + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType$ByUrl;", "Lcom/paytm/network/download/domain/use_cases/DeleteFileFromCache$FileDeletionType;", "url", "", "cacheKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getCacheKey", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ByUrl extends FileDeletionType {
            private final String cacheKey;
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ByUrl(String url, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(url, "url");
                this.url = url;
                this.cacheKey = str;
            }

            public static /* synthetic */ ByUrl copy$default(ByUrl byUrl, String str, String str2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = byUrl.url;
                }
                if ((i10 & 2) != 0) {
                    str2 = byUrl.cacheKey;
                }
                return byUrl.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCacheKey() {
                return this.cacheKey;
            }

            public final ByUrl copy(String url, String cacheKey) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new ByUrl(url, cacheKey);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ByUrl)) {
                    return false;
                }
                ByUrl byUrl = (ByUrl) other;
                return Intrinsics.areEqual(this.url, byUrl.url) && Intrinsics.areEqual(this.cacheKey, byUrl.cacheKey);
            }

            public final String getCacheKey() {
                return this.cacheKey;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                int iHashCode = this.url.hashCode() * 31;
                String str = this.cacheKey;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "ByUrl(url=" + this.url + ", cacheKey=" + this.cacheKey + ")";
            }
        }

        public /* synthetic */ FileDeletionType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private FileDeletionType() {
        }
    }

    public DeleteFileFromCache(FileDownloadCacheRepo fileDownloadCacheRepository) {
        Intrinsics.checkNotNullParameter(fileDownloadCacheRepository, "fileDownloadCacheRepository");
        this.fileDownloadCacheRepository = fileDownloadCacheRepository;
    }

    public final Object invoke(FileDeletionType fileDeletionType, Continuation<? super Unit> continuation) {
        if (fileDeletionType instanceof FileDeletionType.ByUrl) {
            FileDeletionType.ByUrl byUrl = (FileDeletionType.ByUrl) fileDeletionType;
            Object objDeleteFileDataUsingUrl = this.fileDownloadCacheRepository.deleteFileDataUsingUrl(byUrl.getUrl(), byUrl.getCacheKey(), continuation);
            return objDeleteFileDataUsingUrl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteFileDataUsingUrl : Unit.INSTANCE;
        }
        if (!(fileDeletionType instanceof FileDeletionType.ByFilePath)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objDeleteFileDataUsingFilePath = this.fileDownloadCacheRepository.deleteFileDataUsingFilePath(((FileDeletionType.ByFilePath) fileDeletionType).getFilePath(), continuation);
        return objDeleteFileDataUsingFilePath == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteFileDataUsingFilePath : Unit.INSTANCE;
    }
}
