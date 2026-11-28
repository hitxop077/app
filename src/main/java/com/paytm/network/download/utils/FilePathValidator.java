package com.paytm.network.download.utils;

import com.paytm.network.download.domain.model.FileDownloadTrackerEntity;
import com.paytm.network.download.domain.model.ValidationRequest;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\rR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/paytm/network/download/utils/FilePathValidator;", "Lcom/paytm/network/download/utils/CacheDataValidator;", "Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;", "next", "realFileSystem", "Lcom/paytm/network/download/utils/FileSystem;", "<init>", "(Lcom/paytm/network/download/utils/CacheDataValidator;Lcom/paytm/network/download/utils/FileSystem;)V", "validate", "Lcom/paytm/network/download/utils/ValidationResult;", "request", "Lcom/paytm/network/download/domain/model/ValidationRequest;", "data", "(Lcom/paytm/network/download/domain/model/ValidationRequest;Lcom/paytm/network/download/domain/model/FileDownloadTrackerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilePathValidator implements CacheDataValidator<FileDownloadTrackerEntity> {
    private final CacheDataValidator<FileDownloadTrackerEntity> next;
    private final FileSystem realFileSystem;

    /* JADX INFO: renamed from: com.paytm.network.download.utils.FilePathValidator$validate$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.network.download.utils.FilePathValidator", f = "CacheDataValidator.kt", i = {0}, l = {87}, m = "validate", n = {"data"}, s = {"L$0"})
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
            return FilePathValidator.this.validate2((ValidationRequest) null, (FileDownloadTrackerEntity) null, (Continuation<? super ValidationResult>) this);
        }
    }

    public FilePathValidator() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // com.paytm.network.download.utils.CacheDataValidator
    public /* bridge */ /* synthetic */ Object validate(ValidationRequest validationRequest, FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation continuation) {
        return validate2(validationRequest, fileDownloadTrackerEntity, (Continuation<? super ValidationResult>) continuation);
    }

    public FilePathValidator(CacheDataValidator<FileDownloadTrackerEntity> cacheDataValidator, FileSystem realFileSystem) {
        Intrinsics.checkNotNullParameter(realFileSystem, "realFileSystem");
        this.next = cacheDataValidator;
        this.realFileSystem = realFileSystem;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: validate, reason: avoid collision after fix types in other method */
    public Object validate2(ValidationRequest validationRequest, FileDownloadTrackerEntity fileDownloadTrackerEntity, Continuation<? super ValidationResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String filePath;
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
            String filePath2 = fileDownloadTrackerEntity.getFilePath();
            if (filePath2 == null || StringsKt.isBlank(filePath2) || (filePath = fileDownloadTrackerEntity.getFilePath()) == null || !this.realFileSystem.existsAndItsAFile(filePath)) {
                return new ValidationResult.Error(CacheDataValidationType.INVALID_FILE_PATH, FileDownloadStrings.INVALID_FILE_PATH_ERROR_MESSAGE, fileDownloadTrackerEntity);
            }
            CacheDataValidator<FileDownloadTrackerEntity> cacheDataValidator = this.next;
            if (cacheDataValidator != null) {
                anonymousClass1.L$0 = fileDownloadTrackerEntity;
                anonymousClass1.label = 1;
                objValidate = cacheDataValidator.validate(validationRequest, fileDownloadTrackerEntity, anonymousClass1);
                if (objValidate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ValidationResult.Success(fileDownloadTrackerEntity);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fileDownloadTrackerEntity = (FileDownloadTrackerEntity) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objValidate);
        ValidationResult validationResult = (ValidationResult) objValidate;
        if (validationResult != null) {
            return validationResult;
        }
        return new ValidationResult.Success(fileDownloadTrackerEntity);
    }

    public /* synthetic */ FilePathValidator(CacheDataValidator cacheDataValidator, FileSystem fileSystem, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cacheDataValidator, (i10 & 2) != 0 ? new RealFileSystem() : fileSystem);
    }
}
