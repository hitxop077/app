package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.network.CJRCommonNetworkCall;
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
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$autoSync$1", f = "ContactsProvider.kt", i = {}, l = {392}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProvider$fetchContacts$1$autoSync$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProvider$fetchContacts$1$autoSync$1(CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super ContactsProvider$fetchContacts$1$autoSync$1> continuation) {
        super(2, continuation);
        this.$verticalId = verticalId;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContactsProvider$fetchContacts$1$autoSync$1 contactsProvider$fetchContacts$1$autoSync$1 = new ContactsProvider$fetchContacts$1$autoSync$1(this.$verticalId, continuation);
        contactsProvider$fetchContacts$1$autoSync$1.L$0 = obj;
        return contactsProvider$fetchContacts$1$autoSync$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            if (!ContactPrefUtils.INSTANCE.getSyncStatus(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext())) {
                ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, null, null, new ContactsProvider$fetchContacts$1$autoSync$1$reSyncTask$1(null), 3, null);
                this.label = 1;
                if (zTkvew3AXYSYCVY.rjljd6i(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (ContactsProviderHelper.INSTANCE.getEnrichmentContactCount$contacts_sdk_release() <= 0) {
            ContactsProvider.INSTANCE.syncContacts$contacts_sdk_release(this.$verticalId.name());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProvider$fetchContacts$1$autoSync$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
