package com.paytm.contactsSdk.api;

import Ac.HicDZW;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.manager.LocalSyncManager;
import com.paytm.contactsSdk.utils.ContactUtil;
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
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$syncLocally$1", f = "ContactsProvider.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProvider$syncLocally$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public ContactsProvider$syncLocally$1(Continuation<? super ContactsProvider$syncLocally$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContactsProvider$syncLocally$1 contactsProvider$syncLocally$1 = new ContactsProvider$syncLocally$1(continuation);
        contactsProvider$syncLocally$1.L$0 = obj;
        return contactsProvider$syncLocally$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY((QLaNltKD) this.L$0, null, null, new ContactsProvider$syncLocally$1$resyncTask$1(null), 3, null);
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
            if (!ContactsSdk.INSTANCE.updateSyncInProgress$contacts_sdk_release()) {
                return Unit.INSTANCE;
            }
            if (ContactUtil.INSTANCE.hasReadContactsPermission$contacts_sdk_release()) {
                LocalSyncManager.localDbSync(true);
            }
            ContactsSdk.INSTANCE.resetSyncInProgress$contacts_sdk_release();
            return Unit.INSTANCE;
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
            ContactUtil contactUtil = ContactUtil.INSTANCE;
            contactUtil.sendHawkEyeModel$contacts_sdk_release("COMS", "crashed due to " + e10.getMessage() + " and the permission is : " + contactUtil.hasReadContactsPermission$contacts_sdk_release(), ContactsConstant.COMS_DB_EXCEPTION, null, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProvider$syncLocally$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
