package com.paytm.contactsSdk.manager;

import android.app.Application;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProviderHelper$executeFetchContactLocalSync$1;
import com.paytm.contactsSdk.api.enumeration.AddApiSyncType;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.repo.ContactsRepo;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LocalSyncManager {
    public static final ContactsRepo contactsRepo = new ContactsRepo();
    public static ContactsProviderHelper$executeFetchContactLocalSync$1.AnonymousClass1 mLocalSyncCallback;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"com/paytm/contactsSdk/manager/LocalSyncManager$LocalSyncCallback", "", "", "value", "", "onLocalSyncDone", "(Z)V", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface LocalSyncCallback {
        void onLocalSyncDone(boolean value);
    }

    public static void localDbSync(boolean z10) {
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (!contactsSdk.isContactsSDKLocalSyncEnabled$contacts_sdk_release()) {
            ContactsProviderHelper$executeFetchContactLocalSync$1.AnonymousClass1 anonymousClass1 = mLocalSyncCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.onLocalSyncDone(false);
                return;
            }
            return;
        }
        contactsSdk.setDbSyncInProgress$contacts_sdk_release(true);
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        SyncStage syncStage = SyncStage.LOCAL_SYNC;
        contactUtil.sendMetaInfo$contacts_sdk_release(syncStage, 0.0d, 0);
        ContactsConsent.INSTANCE.checkLocalConsent();
        if (contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
            ContactsRepo contactsRepo2 = contactsRepo;
            Application applicationContext = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext();
            contactsRepo2.getClass();
            ContactsRepo.copyContactsFromContactsProviderToLocalDb$contacts_sdk_release(applicationContext, z10);
        }
        contactsSdk.setDbSyncInProgress$contacts_sdk_release(false);
        ContactPrefUtils.INSTANCE.setSyncStatus(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), true);
        if (contactsSdk.getSyncTypeForAddApi$contacts_sdk_release() == AddApiSyncType.FIRST_SYNC) {
            contactsRepo.getClass();
            ContactsDatabase contactsDatabase = DatabaseManager.database;
            ContactsDatabase contactsDatabase2 = null;
            if (contactsDatabase == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase = null;
            }
            int starredCount = contactsDatabase.contactsDao().getStarredCount();
            ContactsDatabase contactsDatabase3 = DatabaseManager.database;
            if (contactsDatabase3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
            } else {
                contactsDatabase2 = contactsDatabase3;
            }
            contactUtil.sendHawkEyeModel$contacts_sdk_release("COMS", "Favourite in customVal field and Local Contact count in customVal1", ContactsConstant.FAVOURITE_CONTACT_COUNT, "NOT_LOGGED_IN", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : starredCount, (480 & 128) != 0 ? 0 : (int) contactsDatabase2.contactsDao().getContactsCount(), (480 & 256) != 0 ? "" : null);
        }
        contactUtil.sendMetaInfo$contacts_sdk_release(syncStage, 100.0d, 0);
        ContactsProviderHelper$executeFetchContactLocalSync$1.AnonymousClass1 anonymousClass2 = mLocalSyncCallback;
        if (anonymousClass2 != null) {
            anonymousClass2.onLocalSyncDone(true);
        }
    }
}
