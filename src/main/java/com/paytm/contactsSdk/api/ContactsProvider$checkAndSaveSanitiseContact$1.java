package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.models.ContactPhoneKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$checkAndSaveSanitiseContact$1", f = "ContactsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProvider$checkAndSaveSanitiseContact$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $startTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProvider$checkAndSaveSanitiseContact$1(long j10, Continuation<? super ContactsProvider$checkAndSaveSanitiseContact$1> continuation) {
        super(2, continuation);
        this.$startTime = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsProvider$checkAndSaveSanitiseContact$1(this.$startTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Resource.Companion companion = Resource.INSTANCE;
        FsJiNjAN.eszJ2B0a(companion.loading(null));
        ContactsDatabase contactsDatabase = DatabaseManager.database;
        if (contactsDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
            contactsDatabase = null;
        }
        if (contactsDatabase.contactsDao().getContactsCount() > 0) {
            FsJiNjAN.eszJ2B0a(companion.loading(null));
            ContactsDatabase contactsDatabase2 = DatabaseManager.database;
            if (contactsDatabase2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase2 = null;
            }
            for (IndexedValue indexedValue : CollectionsKt.withIndex(contactsDatabase2.contactsPhonesDao().getPhone())) {
                String strSanitiseNumber = ContactPhoneKt.sanitiseNumber((String) indexedValue.getValue());
                ContactsDatabase contactsDatabase3 = DatabaseManager.database;
                if (contactsDatabase3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                    contactsDatabase3 = null;
                }
                contactsDatabase3.contactsPhonesDao().setSanitisedNumber(strSanitiseNumber, (String) indexedValue.getValue());
            }
        }
        String.valueOf(System.currentTimeMillis() - this.$startTime);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProvider$checkAndSaveSanitiseContact$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
