package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.manager.LocalSyncManager;
import com.paytm.contactsSdk.repo.ContactsRepo;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$executeFetchContactLocalSync$1", f = "ContactsProviderHelper.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProviderHelper$executeFetchContactLocalSync$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $batchSize;
    final /* synthetic */ boolean $isGrouping;
    final /* synthetic */ List<String> $keywordList;
    final /* synthetic */ QueryType $queryTypeEnum;
    final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProviderHelper$executeFetchContactLocalSync$1(Integer num, List<String> list, QueryType queryType, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, Continuation<? super ContactsProviderHelper$executeFetchContactLocalSync$1> continuation) {
        super(2, continuation);
        this.$batchSize = num;
        this.$keywordList = list;
        this.$queryTypeEnum = queryType;
        this.$verticalId = verticalId;
        this.$isGrouping = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContactsProviderHelper$executeFetchContactLocalSync$1 contactsProviderHelper$executeFetchContactLocalSync$1 = new ContactsProviderHelper$executeFetchContactLocalSync$1(this.$batchSize, this.$keywordList, this.$queryTypeEnum, this.$verticalId, this.$isGrouping, continuation);
        contactsProviderHelper$executeFetchContactLocalSync$1.L$0 = obj;
        return contactsProviderHelper$executeFetchContactLocalSync$1;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.paytm.contactsSdk.api.ContactsProviderHelper$executeFetchContactLocalSync$1$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
            ContactsProviderHelper.fetchLazilyBatchSize = this.$batchSize;
            ContactsProviderHelper.keywordContactList = this.$keywordList;
            ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, Q5YIo.aXYSYCVY(), null, new ContactsProviderHelper$executeFetchContactLocalSync$1$autoSync$1(null), 2, null);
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
        ContactsProviderHelper contactsProviderHelper2 = ContactsProviderHelper.INSTANCE;
        if (contactsProviderHelper2.getLocalContactCount$contacts_sdk_release() <= 0) {
            ContactsRepo contactsRepo = LocalSyncManager.contactsRepo;
            final QueryType queryType = this.$queryTypeEnum;
            final CJRCommonNetworkCall.VerticalId verticalId = this.$verticalId;
            final boolean z10 = this.$isGrouping;
            LocalSyncManager.mLocalSyncCallback = new LocalSyncManager.LocalSyncCallback() { // from class: com.paytm.contactsSdk.api.ContactsProviderHelper$executeFetchContactLocalSync$1.1
                @Override // com.paytm.contactsSdk.manager.LocalSyncManager.LocalSyncCallback
                public void onLocalSyncDone(boolean value) {
                    LocalSyncManager.mLocalSyncCallback = null;
                    if (!value) {
                        String unused = ContactsProviderHelper.TAG;
                    } else {
                        ContactsProviderHelper.INSTANCE.sendFetchContactCallback$contacts_sdk_release(queryType, verticalId, z10);
                        String unused2 = ContactsProviderHelper.TAG;
                    }
                }
            };
        } else {
            String unused = ContactsProviderHelper.TAG;
            contactsProviderHelper2.sendFetchContactCallback$contacts_sdk_release(this.$queryTypeEnum, this.$verticalId, this.$isGrouping);
            LocalSyncManager.mLocalSyncCallback = null;
        }
        contactsProviderHelper2.syncContactsLocal$contacts_sdk_release();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$executeFetchContactLocalSync$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
