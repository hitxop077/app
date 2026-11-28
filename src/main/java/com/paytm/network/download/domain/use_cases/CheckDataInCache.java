package com.paytm.network.download.domain.use_cases;

import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.domain.model.ValidationRequest;
import com.paytm.network.download.domain.repository.FileDownloadCacheRepo;
import com.paytm.network.download.utils.CacheDataValidationType;
import com.paytm.network.download.utils.CacheDataValidator;
import com.paytm.network.download.utils.FileDownloadStrings;
import com.paytm.network.download.utils.FileExpiryValidator;
import com.paytm.network.download.utils.FilePathValidator;
import com.paytm.network.download.utils.ForceDownloadValidator;
import com.paytm.network.download.utils.StatusValidator;
import com.paytm.network.download.utils.ValidationResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086B¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/paytm/network/download/domain/use_cases/CheckDataInCache;", "", "fileDownloadCacheRepository", "Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;", "cacheDataValidator", "Lcom/paytm/network/download/utils/CacheDataValidator;", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "<init>", "(Lcom/paytm/network/download/domain/repository/FileDownloadCacheRepo;Lcom/paytm/network/download/utils/CacheDataValidator;)V", "invoke", "Lcom/paytm/network/download/utils/ValidationResult;", "request", "Lcom/paytm/network/download/domain/model/ValidationRequest;", "(Lcom/paytm/network/download/domain/model/ValidationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIfFileExists", "file", "(Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;Lcom/paytm/network/download/domain/model/ValidationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckDataInCache {
    private final CacheDataValidator<FileDownloadTrackerEntity> cacheDataValidator;
    private final FileDownloadCacheRepo fileDownloadCacheRepository;

    /* JADX INFO: renamed from: com.paytm.network.download.domain.use_cases.CheckDataInCache$checkIfFileExists$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.domain.use_cases.CheckDataInCache", f = "CheckDataInCache.kt", i = {}, l = {60}, m = "checkIfFileExists", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckDataInCache.this.checkIfFileExists(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.download.domain.use_cases.CheckDataInCache$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.domain.use_cases.CheckDataInCache", f = "CheckDataInCache.kt", i = {0, 0}, l = {44, 48}, m = "invoke", n = {"this", "request"}, s = {"L$0", "L$1"})
    public static final class C24431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C24431(Continuation<? super C24431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckDataInCache.this.invoke(null, this);
        }
    }

    public CheckDataInCache(FileDownloadCacheRepo fileDownloadCacheRepository, CacheDataValidator<FileDownloadTrackerEntity> cacheDataValidator) {
        Intrinsics.checkNotNullParameter(fileDownloadCacheRepository, "fileDownloadCacheRepository");
        Intrinsics.checkNotNullParameter(cacheDataValidator, "cacheDataValidator");
        this.fileDownloadCacheRepository = fileDownloadCacheRepository;
        this.cacheDataValidator = cacheDataValidator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkIfFileExists(FileDownloadTrackerEntity fileDownloadTrackerEntity, ValidationRequest validationRequest, Continuation<? super ValidationResult> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objValidate = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objValidate);
            if (fileDownloadTrackerEntity != null) {
                CacheDataValidator<FileDownloadTrackerEntity> cacheDataValidator = this.cacheDataValidator;
                anonymousClass1.label = 1;
                objValidate = cacheDataValidator.validate(validationRequest, fileDownloadTrackerEntity, anonymousClass1);
                if (objValidate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ValidationResult.Error(CacheDataValidationType.NO_ENTRY, FileDownloadStrings.NO_ENTRY_ERROR_MESSAGE, null, 4, null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objValidate);
        ValidationResult validationResult = (ValidationResult) objValidate;
        if (validationResult != null) {
            return validationResult;
        }
        return new ValidationResult.Error(CacheDataValidationType.NO_ENTRY, FileDownloadStrings.NO_ENTRY_ERROR_MESSAGE, null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object invoke(ValidationRequest validationRequest, Continuation<? super ValidationResult> continuation) {
        C24431 c24431;
        CheckDataInCache checkDataInCache;
        if (continuation instanceof C24431) {
            c24431 = (C24431) continuation;
            int i10 = c24431.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24431.label = i10 - Integer.MIN_VALUE;
            } else {
                c24431 = new C24431(continuation);
            }
        } else {
            c24431 = new C24431(continuation);
        }
        Object fileEntity = c24431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24431.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(fileEntity);
            FileDownloadCacheRepo fileDownloadCacheRepo = this.fileDownloadCacheRepository;
            String strSubstringBefore$default = StringsKt.substringBefore$default(validationRequest.getUrl(), "?", (String) null, 2, (Object) null);
            String cacheKey = validationRequest.getCacheKey();
            c24431.L$0 = this;
            c24431.L$1 = validationRequest;
            c24431.label = 1;
            fileEntity = fileDownloadCacheRepo.getFileEntity(strSubstringBefore$default, cacheKey, c24431);
            if (fileEntity != coroutine_suspended) {
                checkDataInCache = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(fileEntity);
            return fileEntity;
        }
        validationRequest = (ValidationRequest) c24431.L$1;
        checkDataInCache = (CheckDataInCache) c24431.L$0;
        ResultKt.throwOnFailure(fileEntity);
        c24431.L$0 = null;
        c24431.L$1 = null;
        c24431.label = 2;
        Object objCheckIfFileExists = checkDataInCache.checkIfFileExists((FileDownloadTrackerEntity) fileEntity, validationRequest, c24431);
        return objCheckIfFileExists == coroutine_suspended ? coroutine_suspended : objCheckIfFileExists;
    }

    public /* synthetic */ CheckDataInCache(FileDownloadCacheRepo fileDownloadCacheRepo, CacheDataValidator cacheDataValidator, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = 2;
        if ((i10 & 2) != 0) {
            cacheDataValidator = new StatusValidator(new FileExpiryValidator(new FilePathValidator(new ForceDownloadValidator(null, 1, null), null, i11, 0 == true ? 1 : 0)));
        }
        this(fileDownloadCacheRepo, cacheDataValidator);
    }
}
