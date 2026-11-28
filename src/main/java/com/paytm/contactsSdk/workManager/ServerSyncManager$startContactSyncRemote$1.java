package com.paytm.contactsSdk.workManager;

import L7.MY3jR;
import android.content.Context;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.enumeration.SyncStartMode;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Calendar;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ServerSyncManager$startContactSyncRemote$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerSyncManager$startContactSyncRemote$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ServerSyncManager$startContactSyncRemote$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new ServerSyncManager$startContactSyncRemote$1(this.$context, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        MY3jR mY3jR = new MY3jR(ContactsConstant.CONTACT_SYNC_WORKER_SYNC_CONTACT, ContactsConstant.CONTACT_SYNC_WORKER_TAG);
        if (!ContactUtil.INSTANCE.hasReadContactsPermission$contacts_sdk_release()) {
            return Unit.INSTANCE;
        }
        Context context = this.$context;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
        long searchTimeStamp = timeInMillis - contactPrefUtils.getSearchTimeStamp(context);
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        long j10 = 60;
        long j11 = 1000;
        if (searchTimeStamp >= contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().contactsSyncInterval() * j10 * j11) {
            ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
            if (contactsProviderHelper.getSyncStartMode$contacts_sdk_release() == SyncStartMode.DEFAULT) {
                contactsProviderHelper.setSyncStartMode$contacts_sdk_release(SyncStartMode.SYNC_START_FROM_API);
            }
            ContactsProvider.INSTANCE.syncContacts$contacts_sdk_release("COMS");
            mY3jR.eszJ2B0a(ContactsConstant.SYNC_CONTACT_CALLED);
            contactPrefUtils.setSearchTimeStamp(this.$context, Calendar.getInstance().getTimeInMillis());
        } else {
            if (Calendar.getInstance().getTimeInMillis() - contactPrefUtils.getLastSyncForDeltaOnLaunch$contacts_sdk_release(this.$context) >= contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().deltaSyncInterval() * j10 * j11) {
                ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
                String value = CJRCommonNetworkCall.VerticalId.COMS.value;
                Intrinsics.checkNotNullExpressionValue(value, "value");
                contactsProvider.syncContactsForDelta$contacts_sdk_release(value, true);
                contactPrefUtils.setLastSyncForDeltaOnLaunch$contacts_sdk_release(this.$context, Calendar.getInstance().getTimeInMillis());
            } else if (!contactsSdk.isDbSyncInProgress$contacts_sdk_release()) {
                ContactsProvider.INSTANCE.syncLocally$contacts_sdk_release();
            }
        }
        return Unit.INSTANCE;
    }
}
