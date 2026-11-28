package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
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
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$setProfileMetaData$2", f = "ContactsProviderHelper.kt", i = {}, l = {476}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProviderHelper$setProfileMetaData$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContactSDKProfileData $data;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $verticalName;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProviderHelper$setProfileMetaData$2(ContactSDKProfileData contactSDKProfileData, String str, long j10, Continuation<? super ContactsProviderHelper$setProfileMetaData$2> continuation) {
        super(2, continuation);
        this.$data = contactSDKProfileData;
        this.$verticalName = str;
        this.$startTime = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsProviderHelper$setProfileMetaData$2(this.$data, this.$verticalName, this.$startTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
            ContactSDKProfileData contactSDKProfileData = this.$data;
            String str = this.$verticalName;
            long j10 = this.$startTime;
            this.label = 1;
            if (contactsProviderHelper.publishProfileData(contactSDKProfileData, str, j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ContactsProviderHelper.INSTANCE.freeStaticMemoryForLazilyMethod();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$setProfileMetaData$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
