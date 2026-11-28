package com.aa.cryptography.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1$1$1$1", f = "CryptographyViewModel.kt", i = {0, 1}, l = {93, 108}, m = "invokeSuspend", n = {"listData", "listData"}, s = {"L$0", "L$0"})
public final class CryptographyViewModel$callFIRequest$1$1$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $_c;
    final /* synthetic */ String $_session;
    final /* synthetic */ List<String> $consentIdList;
    final /* synthetic */ int $dataRangeToFetch;
    final /* synthetic */ boolean $forceFetch;
    final /* synthetic */ QChIE25g $handler;
    final /* synthetic */ String $transactionId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CryptographyViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CryptographyViewModel$callFIRequest$1$1$1$1(List<String> list, boolean z10, CryptographyViewModel cryptographyViewModel, String str, int i10, String str2, String str3, QChIE25g qChIE25g, Continuation<? super CryptographyViewModel$callFIRequest$1$1$1$1> continuation) {
        super(2, continuation);
        this.$consentIdList = list;
        this.$forceFetch = z10;
        this.this$0 = cryptographyViewModel;
        this.$transactionId = str;
        this.$dataRangeToFetch = i10;
        this.$_session = str2;
        this.$_c = str3;
        this.$handler = qChIE25g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CryptographyViewModel$callFIRequest$1$1$1$1(this.$consentIdList, this.$forceFetch, this.this$0, this.$transactionId, this.$dataRangeToFetch, this.$_session, this.$_c, this.$handler, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x013a  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0089, code lost:
    
        if (r6 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0126, code lost:
    
        if (r6 == r1) goto L36;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008f -> B:11:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0091 -> B:11:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0093 -> B:11:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0126 -> B:37:0x0129). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((CryptographyViewModel$callFIRequest$1$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
