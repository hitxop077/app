package com.paytm.contactsSdk.repo;

import com.paytm.contactsSdk.api.model.Resource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactsRepo$registerAllContactChangesObserver$1 extends SuspendLambda implements Function3 {
    public /* synthetic */ JQAVH L$0;
    public final /* synthetic */ ContactsRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsRepo$registerAllContactChangesObserver$1(ContactsRepo contactsRepo, Continuation continuation) {
        super(3, continuation);
        this.this$0 = contactsRepo;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContactsRepo$registerAllContactChangesObserver$1 contactsRepo$registerAllContactChangesObserver$1 = new ContactsRepo$registerAllContactChangesObserver$1(this.this$0, (Continuation) obj3);
        contactsRepo$registerAllContactChangesObserver$1.L$0 = (JQAVH) obj;
        return contactsRepo$registerAllContactChangesObserver$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.this$0.mutableStateFlow.setValue(Resource.INSTANCE.error(this.L$0.toString(), null));
        return Unit.INSTANCE;
    }
}
