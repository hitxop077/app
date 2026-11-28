package com.paytm.network.download.data_source.repository;

import com.paytm.network.download.data_source.database.FileDownloadTrackerDao;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.domain.repository.FileDownloadCacheRepo;
import com.paytm.network.download.utils.DatabaseQueryRunner;
import com.paytm.network.download.utils.FileDownloadStatus;
import com.paytm.network.download.utils.FileSystem;
import com.paytm.network.download.utils.RealFileSystem;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00010B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0013J\u000e\u0010\"\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010&J \u0010'\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010(\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010)J\u0018\u0010'\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\u0013J\u001e\u0010*\u001a\u00020\u00112\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010,H\u0082@¢\u0006\u0002\u0010-J\u0018\u0010.\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0002\u0010\u0013J\u0010\u0010/\u001a\u0004\u0018\u00010\u001cH\u0096@¢\u0006\u0002\u0010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/paytm/network/download/data_source/repository/FileDownloadCacheRepoImpl;", "Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;", "fileDownloadTrackerDao", "Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "realFileSystem", "Lcom/paytm/network/download/utils/FileSystem;", "queryRunner", "Lcom/paytm/network/download/utils/DatabaseQueryRunner;", "<init>", "(Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;Lcom/paytm/network/download/utils/FileSystem;Lcom/paytm/network/download/utils/DatabaseQueryRunner;)V", "getFileEntity", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "url", "", "cacheKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertFileData", "", "fileDownloadTrackerEntity", "(Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileStatus", AddMoneyConstants.KEY_UID, "", "status", "Lcom/paytm/network/download/utils/FileDownloadStatus;", "(ILcom/paytm/network/download/utils/FileDownloadStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileLastAccessedAt", "lastAccessedAt", "", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFilePath", "filePath", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFileData", "deleteExpiredFileData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFileDataUsingLRUStrategy", "requiredSize", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFileDataUsingUrl", "deleteFileDataUsingFilePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFileData", "fileDownloadDataList", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDataFromDirectory", "getOccupiedSpace", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileDownloadCacheRepoImpl implements FileDownloadCacheRepo {
    private static final String TAG = "FileDownloadCacheRepo";
    private final FileDownloadTrackerDao fileDownloadTrackerDao;
    private final DatabaseQueryRunner queryRunner;
    private final FileSystem realFileSystem;

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteExpiredFileData$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl", f = "FileDownloadCacheRepoImpl.kt", i = {0, 1}, l = {88, 89}, m = "deleteExpiredFileData", n = {"this", "data"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileDownloadCacheRepoImpl.this.deleteExpiredFileData(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingFilePath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl", f = "FileDownloadCacheRepoImpl.kt", i = {0}, l = {122, 123}, m = "deleteFileDataUsingFilePath", n = {"this"}, s = {"L$0"})
    public static final class C24331 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C24331(Continuation<? super C24331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileDownloadCacheRepoImpl.this.deleteFileDataUsingFilePath(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl", f = "FileDownloadCacheRepoImpl.kt", i = {0, 0, 1, 1, 1}, l = {99, 107}, m = "deleteFileDataUsingLRUStrategy", n = {"this", "requiredSize", "this", "totalSize", "requiredSize"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0"})
    public static final class C24341 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24341(Continuation<? super C24341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileDownloadCacheRepoImpl.this.deleteFileDataUsingLRUStrategy(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl", f = "FileDownloadCacheRepoImpl.kt", i = {0}, l = {116, 117}, m = "deleteFileDataUsingUrl", n = {"this"}, s = {"L$0"})
    public static final class C24351 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C24351(Continuation<? super C24351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileDownloadCacheRepoImpl.this.deleteFileDataUsingUrl(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl", f = "FileDownloadCacheRepoImpl.kt", i = {0, 0}, l = {134, 135}, m = "deleteFileDataUsingUrl", n = {"this", "fileDownloadTrackerEntity"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileDownloadCacheRepoImpl.this.deleteFileDataUsingUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$getFileEntity$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$getFileEntity$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24362 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super FileDownloadTrackerEntity>, Object> {
        final /* synthetic */ String $cacheKey;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24362(String str, String str2, Continuation<? super C24362> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$cacheKey = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24362(this.$url, this.$cacheKey, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
            String str = this.$url;
            String str2 = this.$cacheKey;
            this.label = 1;
            Object recordUsingUrl = fileDownloadTrackerDao.getRecordUsingUrl(str, str2, this);
            return recordUsingUrl == coroutine_suspended ? coroutine_suspended : recordUsingUrl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super FileDownloadTrackerEntity> continuation) {
            return ((C24362) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$getOccupiedSpace$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$getOccupiedSpace$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24372 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Long>, Object> {
        int label;

        public C24372(Continuation<? super C24372> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24372(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
            this.label = 1;
            Object occupiedSpace = fileDownloadTrackerDao.getOccupiedSpace(this);
            return occupiedSpace == coroutine_suspended ? coroutine_suspended : occupiedSpace;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Long> continuation) {
            return ((C24372) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$insertFileData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$insertFileData$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24382 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FileDownloadTrackerEntity $fileDownloadTrackerEntity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24382(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super C24382> continuation) {
            super(2, continuation);
            this.$fileDownloadTrackerEntity = fileDownloadTrackerEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24382(this.$fileDownloadTrackerEntity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
                FileDownloadTrackerEntity fileDownloadTrackerEntity = this.$fileDownloadTrackerEntity;
                this.label = 1;
                if (fileDownloadTrackerDao.insert(fileDownloadTrackerEntity, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24382) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFileData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFileData$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24392 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FileDownloadTrackerEntity $fileDownloadTrackerEntity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24392(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super C24392> continuation) {
            super(2, continuation);
            this.$fileDownloadTrackerEntity = fileDownloadTrackerEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24392(this.$fileDownloadTrackerEntity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
                FileDownloadTrackerEntity fileDownloadTrackerEntity = this.$fileDownloadTrackerEntity;
                this.label = 1;
                if (fileDownloadTrackerDao.insert(fileDownloadTrackerEntity, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24392) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFileLastAccessedAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFileLastAccessedAt$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24402 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastAccessedAt;
        final /* synthetic */ int $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24402(int i10, long j10, Continuation<? super C24402> continuation) {
            super(2, continuation);
            this.$uid = i10;
            this.$lastAccessedAt = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24402(this.$uid, this.$lastAccessedAt, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
                int i11 = this.$uid;
                long j10 = this.$lastAccessedAt;
                this.label = 1;
                if (fileDownloadTrackerDao.updateLastAccessedAt(i11, j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24402) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFilePath$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFilePath$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24412 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filePath;
        final /* synthetic */ int $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24412(int i10, String str, Continuation<? super C24412> continuation) {
            super(2, continuation);
            this.$uid = i10;
            this.$filePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24412(this.$uid, this.$filePath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
                int i11 = this.$uid;
                String str = this.$filePath;
                this.label = 1;
                if (fileDownloadTrackerDao.updateFilePath(i11, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24412) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFileStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$updateFileStatus$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24422 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Integer>, Object> {
        final /* synthetic */ FileDownloadStatus $status;
        final /* synthetic */ int $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24422(int i10, FileDownloadStatus fileDownloadStatus, Continuation<? super C24422> continuation) {
            super(2, continuation);
            this.$uid = i10;
            this.$status = fileDownloadStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadCacheRepoImpl.this.new C24422(this.$uid, this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            FileDownloadTrackerDao fileDownloadTrackerDao = FileDownloadCacheRepoImpl.this.fileDownloadTrackerDao;
            int i11 = this.$uid;
            FileDownloadStatus fileDownloadStatus = this.$status;
            this.label = 1;
            Object objUpdateStatus = fileDownloadTrackerDao.updateStatus(i11, fileDownloadStatus, this);
            return objUpdateStatus == coroutine_suspended ? coroutine_suspended : objUpdateStatus;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((C24422) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FileDownloadCacheRepoImpl(FileDownloadTrackerDao fileDownloadTrackerDao, FileSystem realFileSystem, DatabaseQueryRunner queryRunner) {
        Intrinsics.checkNotNullParameter(fileDownloadTrackerDao, "fileDownloadTrackerDao");
        Intrinsics.checkNotNullParameter(realFileSystem, "realFileSystem");
        Intrinsics.checkNotNullParameter(queryRunner, "queryRunner");
        this.fileDownloadTrackerDao = fileDownloadTrackerDao;
        this.realFileSystem = realFileSystem;
        this.queryRunner = queryRunner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteDataFromDirectory(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation) {
        String filePath;
        if (fileDownloadTrackerEntity != null && (filePath = fileDownloadTrackerEntity.getFilePath()) != null) {
            try {
                Boxing.boxBoolean(this.realFileSystem.delete(filePath));
            } catch (Exception unused) {
                Unit unit = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object deleteFileData(List<FileDownloadTrackerEntity> list, Continuation<? super Unit> continuation) {
        if (list != null) {
            Object objDUI84 = YcaGN.dUI84(new FileDownloadCacheRepoImpl$deleteFileData$2$1(this, list, null), continuation);
            if (objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objDUI84;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateFileLastAccessedAt(int i10, long j10, Continuation<? super Unit> continuation) {
        Object objRunQuery = this.queryRunner.runQuery(new C24402(i10, j10, null), continuation);
        return objRunQuery == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunQuery : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateFilePath(int i10, String str, Continuation<? super Unit> continuation) {
        Object objRunQuery = this.queryRunner.runQuery(new C24412(i10, str, null), continuation);
        return objRunQuery == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunQuery : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateFileStatus(int i10, FileDownloadStatus fileDownloadStatus, Continuation<? super Unit> continuation) {
        Object objRunQuery = this.queryRunner.runQuery(new C24422(i10, fileDownloadStatus, null), continuation);
        return objRunQuery == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunQuery : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[LOOP:0: B:27:0x006d->B:29:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    public Object deleteExpiredFileData(Continuation<? super Long> continuation) {
        AnonymousClass1 anonymousClass1;
        FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl;
        List<FileDownloadTrackerEntity> list;
        long totalBytes;
        Iterator<T> it2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRunQuery = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRunQuery);
            DatabaseQueryRunner databaseQueryRunner = this.queryRunner;
            FileDownloadCacheRepoImpl$deleteExpiredFileData$data$1 fileDownloadCacheRepoImpl$deleteExpiredFileData$data$1 = new FileDownloadCacheRepoImpl$deleteExpiredFileData$data$1(this, null);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objRunQuery = databaseQueryRunner.runQuery(fileDownloadCacheRepoImpl$deleteExpiredFileData$data$1, anonymousClass1);
            if (objRunQuery != coroutine_suspended) {
                fileDownloadCacheRepoImpl = this;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            fileDownloadCacheRepoImpl = (FileDownloadCacheRepoImpl) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRunQuery);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRunQuery);
        }
        totalBytes = 0;
        if (list != null) {
            it2 = list.iterator();
            while (it2.hasNext()) {
                totalBytes += ((FileDownloadTrackerEntity) it2.next()).getTotalBytes();
            }
        }
        return Boxing.boxLong(totalBytes);
        List<FileDownloadTrackerEntity> list2 = (List) objRunQuery;
        anonymousClass1.L$0 = list2;
        anonymousClass1.label = 2;
        if (fileDownloadCacheRepoImpl.deleteFileData(list2, anonymousClass1) != coroutine_suspended) {
            list = list2;
            totalBytes = 0;
            if (list != null) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    totalBytes += ((FileDownloadTrackerEntity) it2.next()).getTotalBytes();
                }
            }
            return Boxing.boxLong(totalBytes);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r7.deleteFileDataUsingUrl((com.paytm.network.download.domain.model.FileDownloadTrackerEntity) r8, r0) == r1) goto L22;
     */
    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteFileDataUsingFilePath(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.C24331
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingFilePath$1 r0 = (com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.C24331) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingFilePath$1 r0 = new com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingFilePath$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$0
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl r7 = (com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.paytm.network.download.utils.DatabaseQueryRunner r8 = r6.queryRunner
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingFilePath$fileDownloadTrackerEntity$1 r2 = new com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingFilePath$fileDownloadTrackerEntity$1
            r2.<init>(r6, r7, r3)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r8.runQuery(r2, r0)
            if (r8 != r1) goto L52
            goto L5f
        L52:
            r7 = r6
        L53:
            com.paytm.network.download.domain.model.FileDownloadTrackerEntity r8 = (com.paytm.network.download.domain.model.FileDownloadTrackerEntity) r8
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.deleteFileDataUsingUrl(r8, r0)
            if (r7 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.deleteFileDataUsingFilePath(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f A[EDGE_INSN: B:34:0x009f->B:31:0x009f BREAK  A[LOOP:0: B:23:0x0074->B:37:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:23:0x0074->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    public Object deleteFileDataUsingLRUStrategy(long j10, Continuation<? super Long> continuation) {
        C24341 c24341;
        FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl;
        Ref.LongRef longRef;
        FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl2;
        Iterator it2;
        FileDownloadTrackerEntity fileDownloadTrackerEntity;
        long j11;
        if (continuation instanceof C24341) {
            c24341 = (C24341) continuation;
            int i10 = c24341.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24341.label = i10 - Integer.MIN_VALUE;
            } else {
                c24341 = new C24341(continuation);
            }
        } else {
            c24341 = new C24341(continuation);
        }
        Object objRunQuery = c24341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24341.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRunQuery);
            DatabaseQueryRunner databaseQueryRunner = this.queryRunner;
            FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1 fileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1 = new FileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1(this, null);
            c24341.L$0 = this;
            c24341.J$0 = j10;
            c24341.label = 1;
            objRunQuery = databaseQueryRunner.runQuery(fileDownloadCacheRepoImpl$deleteFileDataUsingLRUStrategy$data$1, c24341);
            if (objRunQuery != coroutine_suspended) {
                fileDownloadCacheRepoImpl = this;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            j10 = c24341.J$0;
            fileDownloadCacheRepoImpl = (FileDownloadCacheRepoImpl) c24341.L$0;
            ResultKt.throwOnFailure(objRunQuery);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c24341.J$0;
            it2 = (Iterator) c24341.L$2;
            longRef = (Ref.LongRef) c24341.L$1;
            fileDownloadCacheRepoImpl2 = (FileDownloadCacheRepoImpl) c24341.L$0;
            ResultKt.throwOnFailure(objRunQuery);
        }
        while (it2.hasNext()) {
            fileDownloadTrackerEntity = (FileDownloadTrackerEntity) it2.next();
            j11 = longRef.element;
            if (j10 <= j11) {
                break;
            }
            longRef.element = fileDownloadTrackerEntity.getTotalBytes() + j11;
            c24341.L$0 = fileDownloadCacheRepoImpl2;
            c24341.L$1 = longRef;
            c24341.L$2 = it2;
            c24341.J$0 = j10;
            c24341.label = 2;
            if (fileDownloadCacheRepoImpl2.deleteFileDataUsingUrl(fileDownloadTrackerEntity, c24341) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxLong(longRef.element);
        List list = (List) objRunQuery;
        longRef = new Ref.LongRef();
        if (list != null) {
            fileDownloadCacheRepoImpl2 = fileDownloadCacheRepoImpl;
            it2 = list.iterator();
            while (it2.hasNext()) {
                fileDownloadTrackerEntity = (FileDownloadTrackerEntity) it2.next();
                j11 = longRef.element;
                if (j10 <= j11) {
                    break;
                    break;
                }
                longRef.element = fileDownloadTrackerEntity.getTotalBytes() + j11;
                c24341.L$0 = fileDownloadCacheRepoImpl2;
                c24341.L$1 = longRef;
                c24341.L$2 = it2;
                c24341.J$0 = j10;
                c24341.label = 2;
                if (fileDownloadCacheRepoImpl2.deleteFileDataUsingUrl(fileDownloadTrackerEntity, c24341) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Boxing.boxLong(longRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r7.deleteFileDataUsingUrl((com.paytm.network.download.domain.model.FileDownloadTrackerEntity) r9, r0) == r1) goto L22;
     */
    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteFileDataUsingUrl(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.C24351
            if (r0 == 0) goto L13
            r0 = r9
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$1 r0 = (com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.C24351) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$1 r0 = new com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L60
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$0
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl r7 = (com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L53
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            com.paytm.network.download.utils.DatabaseQueryRunner r9 = r6.queryRunner
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1 r2 = new com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$fileDownloadTrackerEntity$1
            r2.<init>(r6, r7, r8, r3)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r9 = r9.runQuery(r2, r0)
            if (r9 != r1) goto L52
            goto L5f
        L52:
            r7 = r6
        L53:
            com.paytm.network.download.domain.model.FileDownloadTrackerEntity r9 = (com.paytm.network.download.domain.model.FileDownloadTrackerEntity) r9
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.deleteFileDataUsingUrl(r9, r0)
            if (r7 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.deleteFileDataUsingUrl(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    public Object getFileEntity(String str, String str2, Continuation<? super FileDownloadTrackerEntity> continuation) {
        return this.queryRunner.runQuery(new C24362(str, str2, null), continuation);
    }

    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    public Object getOccupiedSpace(Continuation<? super Long> continuation) {
        return this.queryRunner.runQuery(new C24372(null), continuation);
    }

    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    public Object insertFileData(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation) {
        Object objRunQuery = this.queryRunner.runQuery(new C24382(fileDownloadTrackerEntity, null), continuation);
        return objRunQuery == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunQuery : Unit.INSTANCE;
    }

    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    public Object updateFileData(FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super Unit> continuation) {
        Object objRunQuery = this.queryRunner.runQuery(new C24392(fileDownloadTrackerEntity, null), continuation);
        return objRunQuery == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRunQuery : Unit.INSTANCE;
    }

    public /* synthetic */ FileDownloadCacheRepoImpl(FileDownloadTrackerDao fileDownloadTrackerDao, FileSystem fileSystem, DatabaseQueryRunner databaseQueryRunner, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileDownloadTrackerDao, (i10 & 2) != 0 ? new RealFileSystem() : fileSystem, (i10 & 4) != 0 ? new DatabaseQueryRunner(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : databaseQueryRunner);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r2.deleteDataFromDirectory(r7, r0) == r1) goto L24;
     */
    @Override // com.paytm.network.download.domain.repository.FileDownloadCacheRepo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object deleteFileDataUsingUrl(com.paytm.network.download.domain.model.FileDownloadTrackerEntity r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$2 r0 = (com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$2 r0 = new com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$2
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L68
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            com.paytm.network.download.domain.model.FileDownloadTrackerEntity r7 = (com.paytm.network.download.domain.model.FileDownloadTrackerEntity) r7
            java.lang.Object r2 = r0.L$0
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl r2 = (com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 == 0) goto L68
            com.paytm.network.download.utils.DatabaseQueryRunner r8 = r6.queryRunner
            com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1 r2 = new com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileDataUsingUrl$3$1
            r2.<init>(r6, r7, r5)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.runQuery(r2, r0)
            if (r8 != r1) goto L5a
            goto L67
        L5a:
            r2 = r6
        L5b:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r2.deleteDataFromDirectory(r7, r0)
            if (r7 != r1) goto L68
        L67:
            return r1
        L68:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl.deleteFileDataUsingUrl(com.paytm.network.download.domain.model.FileDownloadTrackerEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
