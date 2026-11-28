package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.ContactsSdk;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1", f = "ContactsProviderHelper.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1(Continuation<? super ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1 contactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1 = new ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1(continuation);
        contactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1.L$0 = obj;
        return contactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            ContactsSdk.INSTANCE.registerContactObserver$contacts_sdk_release();
            ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, null, null, new ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1$reSyncTask$1(null), 3, null);
            this.label = 1;
            if (zTkvew3AXYSYCVY.rjljd6i(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String unused = ContactsProviderHelper.TAG;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
