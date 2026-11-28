package com.paytm.contactsSdk.repo;

import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.model.Resource;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactsRepo$registerAllContactChangesObserver$2 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public final /* synthetic */ ContactsRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsRepo$registerAllContactChangesObserver$2(ContactsRepo contactsRepo, Continuation continuation) {
        super(2, continuation);
        this.this$0 = contactsRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ContactsRepo$registerAllContactChangesObserver$2 contactsRepo$registerAllContactChangesObserver$2 = new ContactsRepo$registerAllContactChangesObserver$2(this.this$0, continuation);
        contactsRepo$registerAllContactChangesObserver$2.L$0 = obj;
        return contactsRepo$registerAllContactChangesObserver$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContactsRepo$registerAllContactChangesObserver$2 contactsRepo$registerAllContactChangesObserver$2 = new ContactsRepo$registerAllContactChangesObserver$2(this.this$0, (Continuation) obj2);
        contactsRepo$registerAllContactChangesObserver$2.L$0 = (List) obj;
        return contactsRepo$registerAllContactChangesObserver$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (!((List) this.L$0).isEmpty()) {
            this.this$0.mutableStateFlow.setValue(Resource.INSTANCE.success(Boxing.boxLong(ContactsProvider.INSTANCE.getDeltaSyncStartTimestamp$contacts_sdk_release())));
        }
        return Unit.INSTANCE;
    }
}
