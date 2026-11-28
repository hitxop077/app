package com.paytm.network.download.data_source.repository;

import com.paytm.network.download.data_source.database.FileDownloadTrackerDao;
import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.utils.DatabaseQueryRunner;
import easypay.manager.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lkotlinx/coroutines/IDClkQ0;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lkotlinx/coroutines/IDClkQ0;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileData$2$1", f = "FileDownloadCacheRepoImpl.kt", i = {0}, l = {148}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"})
public final class FileDownloadCacheRepoImpl$deleteFileData$2$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super IDClkQ0>, Object> {
    final /* synthetic */ List<FileDownloadTrackerEntity> $list;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FileDownloadCacheRepoImpl this$0;

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileData$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileData$2$1$1", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Integer>, Object> {
        final /* synthetic */ List<FileDownloadTrackerEntity> $list;
        int label;
        final /* synthetic */ FileDownloadCacheRepoImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl, List<FileDownloadTrackerEntity> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fileDownloadCacheRepoImpl;
            this.$list = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$list, continuation);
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
            FileDownloadTrackerDao fileDownloadTrackerDao = this.this$0.fileDownloadTrackerDao;
            List<FileDownloadTrackerEntity> list = this.$list;
            this.label = 1;
            Object objDeleteGivenList = fileDownloadTrackerDao.deleteGivenList(list, this);
            return objDeleteGivenList == coroutine_suspended ? coroutine_suspended : objDeleteGivenList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileData$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.download.data_source.repository.FileDownloadCacheRepoImpl$deleteFileData$2$1$2", f = "FileDownloadCacheRepoImpl.kt", i = {}, l = {Constants.ACTION_CAPTCHA_VIEWER}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<FileDownloadTrackerEntity> $list;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ FileDownloadCacheRepoImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<FileDownloadTrackerEntity> list, FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$list = list;
            this.this$0 = fileDownloadCacheRepoImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$list, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl;
            Iterator it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List<FileDownloadTrackerEntity> list = this.$list;
                fileDownloadCacheRepoImpl = this.this$0;
                it2 = list.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.L$1;
                fileDownloadCacheRepoImpl = (FileDownloadCacheRepoImpl) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it2.hasNext()) {
                FileDownloadTrackerEntity fileDownloadTrackerEntity = (FileDownloadTrackerEntity) it2.next();
                this.L$0 = fileDownloadCacheRepoImpl;
                this.L$1 = it2;
                this.label = 1;
                if (fileDownloadCacheRepoImpl.deleteDataFromDirectory(fileDownloadTrackerEntity, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileDownloadCacheRepoImpl$deleteFileData$2$1(FileDownloadCacheRepoImpl fileDownloadCacheRepoImpl, List<FileDownloadTrackerEntity> list, Continuation<? super FileDownloadCacheRepoImpl$deleteFileData$2$1> continuation) {
        super(2, continuation);
        this.this$0 = fileDownloadCacheRepoImpl;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileDownloadCacheRepoImpl$deleteFileData$2$1 fileDownloadCacheRepoImpl$deleteFileData$2$1 = new FileDownloadCacheRepoImpl$deleteFileData$2$1(this.this$0, this.$list, continuation);
        fileDownloadCacheRepoImpl$deleteFileData$2$1.L$0 = obj;
        return fileDownloadCacheRepoImpl$deleteFileData$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QLaNltKD qLaNltKD;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD2 = (QLaNltKD) this.L$0;
            DatabaseQueryRunner databaseQueryRunner = this.this$0.queryRunner;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$list, null);
            this.L$0 = qLaNltKD2;
            this.label = 1;
            if (databaseQueryRunner.runQuery(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            qLaNltKD = qLaNltKD2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            QLaNltKD qLaNltKD3 = (QLaNltKD) this.L$0;
            ResultKt.throwOnFailure(obj);
            qLaNltKD = qLaNltKD3;
        }
        return Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new AnonymousClass2(this.$list, this.this$0, null), 2, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
        return ((FileDownloadCacheRepoImpl$deleteFileData$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
