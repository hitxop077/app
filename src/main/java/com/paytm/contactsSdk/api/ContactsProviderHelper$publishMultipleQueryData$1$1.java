package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$publishMultipleQueryData$1$1", f = "ContactsProviderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProviderHelper$publishMultipleQueryData$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProfileWithMultipleQueryData $data;
    final /* synthetic */ ContactWithMultipleQueryCallback $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProviderHelper$publishMultipleQueryData$1$1(ContactWithMultipleQueryCallback contactWithMultipleQueryCallback, ProfileWithMultipleQueryData profileWithMultipleQueryData, Continuation<? super ContactsProviderHelper$publishMultipleQueryData$1$1> continuation) {
        super(2, continuation);
        this.$it = contactWithMultipleQueryCallback;
        this.$data = profileWithMultipleQueryData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsProviderHelper$publishMultipleQueryData$1$1(this.$it, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$it.onContactBatchAvailable(this.$data);
        ContactsProviderHelper.INSTANCE.updateCoMSQueryStatus(this.$data.getProgress(), this.$data.getErrorType());
        String unused = ContactsProviderHelper.TAG;
        Objects.toString(this.$data.getErrorType());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$publishMultipleQueryData$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
