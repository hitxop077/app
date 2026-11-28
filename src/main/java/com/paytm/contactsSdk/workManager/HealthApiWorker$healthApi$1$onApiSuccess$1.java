package com.paytm.contactsSdk.workManager;

import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.DatabaseManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HealthApiWorker$healthApi$1$onApiSuccess$1 extends SuspendLambda implements Function2 {
    public int label;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.workManager.HealthApiWorker$healthApi$1$onApiSuccess$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new AnonymousClass1((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            ContactsProvider.INSTANCE.syncContacts$contacts_sdk_release("HealthApiWorker RE_SYNC");
            return Unit.INSTANCE;
        }
    }

    public HealthApiWorker$healthApi$1$onApiSuccess$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HealthApiWorker$healthApi$1$onApiSuccess$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new HealthApiWorker$healthApi$1$onApiSuccess$1((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));
            ContactsDatabase contactsDatabase = DatabaseManager.database;
            if (contactsDatabase == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase = null;
            }
            contactsDatabase.contactsPhonesDao().deleteAllPhone();
            ContactsDatabase contactsDatabase2 = DatabaseManager.database;
            if (contactsDatabase2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase2 = null;
            }
            contactsDatabase2.contactsDao().deleteContactsTable();
            ContactsDatabase contactsDatabase3 = DatabaseManager.database;
            if (contactsDatabase3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase3 = null;
            }
            contactsDatabase3.enrichmentDao().deletedAllData();
            UjGBKKw ujGBKKwEszJ2B0a = Q5YIo.eszJ2B0a();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            this.label = 1;
            if (HicDZW.dUI84(ujGBKKwEszJ2B0a, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
