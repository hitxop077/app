package com.paytm.network.download.domain.use_cases;

import com.paytm.network.download.FileDownloadManager;
import com.paytm.network.download.domain.repository.FileDownloadCacheRepo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/MakeFileSpace;", "", "fileDownloadCacheRepository", "Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;", "<init>", "(Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;)V", "invoke", "", "spaceRequired", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MakeFileSpace {
    private static final String TAG = "MakeFileSpace";
    private final FileDownloadCacheRepo fileDownloadCacheRepository;

    /* JADX INFO: renamed from: com.paytm.network.download.domain.use_cases.MakeFileSpace$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.domain.use_cases.MakeFileSpace", f = "MakeFileSpace.kt", i = {0, 0, 1, 1, 1, 2}, l = {25, 35, 55}, m = "invoke", n = {"this", "spaceRequired", "this", "spaceRequired", "occupiedSpace", "spaceToDelete"}, s = {"L$0", "J$0", "L$0", "J$0", "J$1", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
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
            return MakeFileSpace.this.invoke(0L, this);
        }
    }

    public MakeFileSpace(FileDownloadCacheRepo fileDownloadCacheRepository) {
        Intrinsics.checkNotNullParameter(fileDownloadCacheRepository, "fileDownloadCacheRepository");
        this.fileDownloadCacheRepository = fileDownloadCacheRepository;
    }

    public static /* synthetic */ Object invoke$default(MakeFileSpace makeFileSpace, long j10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = FileDownloadManager.INSTANCE.getFileDownloadMaxLengthSize();
        }
        return makeFileSpace.invoke(j10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object invoke(long j10, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        long j11;
        MakeFileSpace makeFileSpace;
        long j12;
        long j13;
        long jLongValue;
        long j14;
        FileDownloadManager fileDownloadManager;
        long fileDownloadFolderSize;
        long j15;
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
        Object occupiedSpace = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(occupiedSpace);
            FileDownloadCacheRepo fileDownloadCacheRepo = this.fileDownloadCacheRepository;
            anonymousClass1.L$0 = this;
            j11 = j10;
            anonymousClass1.J$0 = j11;
            anonymousClass1.label = 1;
            occupiedSpace = fileDownloadCacheRepo.getOccupiedSpace(anonymousClass1);
            if (occupiedSpace != coroutine_suspended) {
                makeFileSpace = this;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            j11 = anonymousClass1.J$0;
            makeFileSpace = (MakeFileSpace) anonymousClass1.L$0;
            ResultKt.throwOnFailure(occupiedSpace);
        } else {
            if (i11 == 2) {
                j13 = anonymousClass1.J$1;
                j12 = anonymousClass1.J$0;
                makeFileSpace = (MakeFileSpace) anonymousClass1.L$0;
                ResultKt.throwOnFailure(occupiedSpace);
                jLongValue = j13 - ((Number) occupiedSpace).longValue();
                j14 = jLongValue + j12;
                fileDownloadManager = FileDownloadManager.INSTANCE;
                if (j14 <= fileDownloadManager.getFileDownloadFolderSize()) {
                    fileDownloadManager.getFileDownloadFolderSize();
                    return Boxing.boxBoolean(true);
                }
                if (jLongValue > fileDownloadManager.getFileDownloadFolderSize()) {
                    fileDownloadFolderSize = (jLongValue - fileDownloadManager.getFileDownloadFolderSize()) + j12;
                } else {
                    fileDownloadFolderSize = j12 - (fileDownloadManager.getFileDownloadFolderSize() - jLongValue);
                }
                FileDownloadCacheRepo fileDownloadCacheRepo2 = makeFileSpace.fileDownloadCacheRepository;
                anonymousClass1.L$0 = null;
                anonymousClass1.J$0 = fileDownloadFolderSize;
                anonymousClass1.label = 3;
                occupiedSpace = fileDownloadCacheRepo2.deleteFileDataUsingLRUStrategy(fileDownloadFolderSize, anonymousClass1);
                if (occupiedSpace != coroutine_suspended) {
                    j15 = fileDownloadFolderSize;
                }
                return coroutine_suspended;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j15 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(occupiedSpace);
        }
        return Boxing.boxBoolean(((Number) occupiedSpace).longValue() >= j15);
        Long l10 = (Long) occupiedSpace;
        long jLongValue2 = l10 != null ? l10.longValue() : 0L;
        long j16 = jLongValue2 + j11;
        FileDownloadManager fileDownloadManager2 = FileDownloadManager.INSTANCE;
        if (j16 <= fileDownloadManager2.getFileDownloadFolderSize()) {
            fileDownloadManager2.getFileDownloadFolderSize();
            return Boxing.boxBoolean(true);
        }
        FileDownloadCacheRepo fileDownloadCacheRepo3 = makeFileSpace.fileDownloadCacheRepository;
        anonymousClass1.L$0 = makeFileSpace;
        anonymousClass1.J$0 = j11;
        anonymousClass1.J$1 = jLongValue2;
        anonymousClass1.label = 2;
        occupiedSpace = fileDownloadCacheRepo3.deleteExpiredFileData(anonymousClass1);
        if (occupiedSpace != coroutine_suspended) {
            long j17 = jLongValue2;
            j12 = j11;
            j13 = j17;
            jLongValue = j13 - ((Number) occupiedSpace).longValue();
            j14 = jLongValue + j12;
            fileDownloadManager = FileDownloadManager.INSTANCE;
            if (j14 <= fileDownloadManager.getFileDownloadFolderSize()) {
                fileDownloadManager.getFileDownloadFolderSize();
                return Boxing.boxBoolean(true);
            }
            if (jLongValue > fileDownloadManager.getFileDownloadFolderSize()) {
                fileDownloadFolderSize = (jLongValue - fileDownloadManager.getFileDownloadFolderSize()) + j12;
            } else {
                fileDownloadFolderSize = j12 - (fileDownloadManager.getFileDownloadFolderSize() - jLongValue);
            }
            FileDownloadCacheRepo fileDownloadCacheRepo4 = makeFileSpace.fileDownloadCacheRepository;
            anonymousClass1.L$0 = null;
            anonymousClass1.J$0 = fileDownloadFolderSize;
            anonymousClass1.label = 3;
            occupiedSpace = fileDownloadCacheRepo4.deleteFileDataUsingLRUStrategy(fileDownloadFolderSize, anonymousClass1);
            if (occupiedSpace != coroutine_suspended) {
                j15 = fileDownloadFolderSize;
                return Boxing.boxBoolean(((Number) occupiedSpace).longValue() >= j15);
            }
        }
        return coroutine_suspended;
    }
}
