package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.model.FetchLazilyReq;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.PublishQueryResult$publishFetchLazilyResult$1", f = "PublishQueryResult.kt", i = {2}, l = {73, 94, 110, 117, 120}, m = "invokeSuspend", n = {"batchList"}, s = {"L$0"})
public final class PublishQueryResult$publishFetchLazilyResult$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContactsErrorType $errorType;
    final /* synthetic */ FetchLazilyReq $fetchLazilyRequest;
    final /* synthetic */ ContactSDKProfileData $profileData;
    final /* synthetic */ int $progress;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishQueryResult$publishFetchLazilyResult$1(ContactsErrorType contactsErrorType, FetchLazilyReq fetchLazilyReq, ContactSDKProfileData contactSDKProfileData, int i10, Continuation<? super PublishQueryResult$publishFetchLazilyResult$1> continuation) {
        super(2, continuation);
        this.$errorType = contactsErrorType;
        this.$fetchLazilyRequest = fetchLazilyReq;
        this.$profileData = contactSDKProfileData;
        this.$progress = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishQueryResult$publishFetchLazilyResult$1(this.$errorType, this.$fetchLazilyRequest, this.$profileData, this.$progress, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141 A[LOOP:0: B:38:0x0109->B:48:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (r15.triggerFetchLazilyCallback(r1, r2, r14) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r8.triggerFetchLazilyCallback(r15, r1, r14) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015b, code lost:
    
        if (r8.triggerFetchLazilyCallback(r15, r1, r14) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016a, code lost:
    
        if (r15.triggerFetchLazilyCallback(r1, r3, r14) == r0) goto L57;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.contactsSdk.api.PublishQueryResult$publishFetchLazilyResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((PublishQueryResult$publishFetchLazilyResult$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
