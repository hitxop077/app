package com.paytm.contactsSdk.workManager;

import L7.MY3jR;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.enumeration.SyncStartMode;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.taskpilot.Task;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/workManager/ContactsSyncWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsSyncWorker extends Task {
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.context = context;
    }

    @Override // com.paytm.taskpilot.Task
    public final Object doTask(Continuation continuation) {
        MY3jR mY3jR = new MY3jR(ContactsConstant.CONTACT_SYNC_WORKER_SYNC_CONTACT, ContactsConstant.CONTACT_SYNC_WORKER_TAG);
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (!contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableRemoteSyncOptimisation()) {
            Context context = this.context;
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
            if (timeInMillis - contactPrefUtils.getSearchTimeStamp(context) >= contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().contactsSyncInterval() * ((long) 60) * ((long) 1000)) {
                ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
                if (contactsProviderHelper.getSyncStartMode$contacts_sdk_release() == SyncStartMode.DEFAULT) {
                    contactsProviderHelper.setSyncStartMode$contacts_sdk_release(SyncStartMode.SYNC_START_FROM_API);
                }
                ContactsProvider.INSTANCE.syncContacts$contacts_sdk_release("COMS");
                mY3jR.eszJ2B0a(ContactsConstant.SYNC_CONTACT_CALLED);
                contactPrefUtils.setSearchTimeStamp(this.context, Calendar.getInstance().getTimeInMillis());
                XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                return mY3jRELbhX59K;
            }
        }
        XR9Xco.MY3jR mY3jRELbhX59K2 = XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K2, "success(...)");
        return mY3jRELbhX59K2;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public final void onTimeout() {
    }
}
