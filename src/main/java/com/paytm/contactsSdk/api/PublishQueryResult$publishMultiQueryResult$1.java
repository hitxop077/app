package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.MultiQueryReq;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import easypay.manager.Constants;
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
@DebugMetadata(c = "com.paytm.contactsSdk.api.PublishQueryResult$publishMultiQueryResult$1", f = "PublishQueryResult.kt", i = {}, l = {139, Constants.EASY_PAY_MINIMIZE_ASSIST, 223}, m = "invokeSuspend", n = {}, s = {})
public final class PublishQueryResult$publishMultiQueryResult$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContactsErrorType $errorType;
    final /* synthetic */ MultiQueryReq $multiQueryRequest;
    final /* synthetic */ ProfileWithMultipleQueryData $profileData;
    final /* synthetic */ int $progress;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishQueryResult$publishMultiQueryResult$1(ContactsErrorType contactsErrorType, MultiQueryReq multiQueryReq, ProfileWithMultipleQueryData profileWithMultipleQueryData, int i10, Continuation<? super PublishQueryResult$publishMultiQueryResult$1> continuation) {
        super(2, continuation);
        this.$errorType = contactsErrorType;
        this.$multiQueryRequest = multiQueryReq;
        this.$profileData = profileWithMultipleQueryData;
        this.$progress = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishQueryResult$publishMultiQueryResult$1(this.$errorType, this.$multiQueryRequest, this.$profileData, this.$progress, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01cf  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (r2.triggerMultiQueryCallback(r3, r4, r21) == r1) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0279, code lost:
    
        if (r2.triggerMultiQueryCallback(r3, r4, r21) == r1) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0288, code lost:
    
        if (r2.triggerMultiQueryCallback(r4, r5, r21) == r1) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v33, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.contactsSdk.api.PublishQueryResult$publishMultiQueryResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((PublishQueryResult$publishMultiQueryResult$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
