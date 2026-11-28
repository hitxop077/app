package com.paytm.contactsSdk.workManager;

import android.app.Application;
import androidx.work.LksRT6;
import androidx.work.N1vNRFSd;
import androidx.work.XbU7b;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.PublishQueryResult;
import com.paytm.contactsSdk.api.enumeration.AddApiSyncType;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.taskpilot.HicDZW;
import com.paytm.taskpilot.JQAVH;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p437o7.MY3jR;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ServerSyncManager {
    public static long syncTimestamp;

    public static MY3jR.C2138MY3jR getDeleteContactsTaskWorkerRequest(String str, QueryType queryType) {
        MY3jR.C2138MY3jR c2138MY3jR = new MY3jR.C2138MY3jR(DeleteSyncWorker.class);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        MY3jR.C2138MY3jR c2138MY3jRMTWLV = c2138MY3jR.mTWLV(0L, timeUnit);
        int i10 = DeleteSyncWorker.$r8$clinit;
        Intrinsics.checkNotNullExpressionValue("DeleteSyncWorker", "<get-TAG>(...)");
        MY3jR.C2138MY3jR c2138MY3jREszJ2B0a = c2138MY3jRMTWLV.eszJ2B0a("DeleteSyncWorker");
        XbU7b.MY3jR mY3jR = new XbU7b.MY3jR();
        mY3jR.q1ORKN("VerticalNameTag", str);
        mY3jR.q1ORKN("QueryTypeTag", queryType != null ? queryType.name() : null);
        return c2138MY3jREszJ2B0a.rJCQt16(mY3jR.eszJ2B0a()).q1ORKN(androidx.work.MY3jR.EXPONENTIAL, ContactsSdk.INSTANCE.getWorkManagerRetryInterval$contacts_sdk_release(), timeUnit).uYRSwDm(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY();
    }

    public static MY3jR.C2138MY3jR getUploadNewContactsTaskWorkerRequest(String str, QueryType queryType) {
        MY3jR.C2138MY3jR c2138MY3jR = new MY3jR.C2138MY3jR(UploadNewContactsWorker.class);
        int i10 = UploadNewContactsWorker.$r8$clinit;
        Intrinsics.checkNotNullExpressionValue("UploadNewContactsWorker", "<get-TAG>(...)");
        MY3jR.C2138MY3jR c2138MY3jREszJ2B0a = c2138MY3jR.eszJ2B0a("UploadNewContactsWorker");
        XbU7b.MY3jR mY3jR = new XbU7b.MY3jR();
        mY3jR.q1ORKN("VerticalNameTag", str);
        mY3jR.q1ORKN("QueryTypeTag", queryType != null ? queryType.name() : null);
        return c2138MY3jREszJ2B0a.rJCQt16(mY3jR.eszJ2B0a()).q1ORKN(androidx.work.MY3jR.EXPONENTIAL, ContactsSdk.INSTANCE.getWorkManagerRetryInterval$contacts_sdk_release(), TimeUnit.SECONDS).uYRSwDm(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY();
    }

    public static void syncContactsAsync(Application context, String str, List list, QueryType queryType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        try {
            if (!Lx1jI.eGN7m5(context)) {
                ContactUtil contactUtil = ContactUtil.INSTANCE;
                ContactsErrorType contactsErrorType = ContactsErrorType.NO_INTERNET;
                contactUtil.sendMultipleQueriedData$contacts_sdk_release(0, contactsErrorType, true, str == null ? "COMS" : str, System.currentTimeMillis(), false);
                PublishQueryResult.INSTANCE.notifyEnrichmentSyncStatus$contacts_sdk_release(0, contactsErrorType);
                return;
            }
            if (ContactsProviderHelper.INSTANCE.getEnrichmentContactCount$contacts_sdk_release() <= 0) {
                ContactsSdk.INSTANCE.setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType.FIRST_SYNC);
            }
            long timeInMillis = Calendar.getInstance().getTimeInMillis() - syncTimestamp;
            ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
            int iSyncSuspend = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().syncSuspend() * 60000;
            QueryType queryType2 = QueryType.DELTA_SYNC;
            if (queryType == queryType2 || timeInMillis > iSyncSuspend) {
                if (!contactsSdk.isContactsSDKLocalSyncEnabled$contacts_sdk_release()) {
                    ContactUtil contactUtil2 = ContactUtil.INSTANCE;
                    if (str == null) {
                        str = "COMS";
                    }
                    contactUtil2.executeNoPermissionCallback$contacts_sdk_release(str, queryType);
                    ContactsProvider.INSTANCE.setContactObserverChanges$contacts_sdk_release(false);
                    return;
                }
                if (!contactsSdk.isContactsSDKRemoteSyncEnabled$contacts_sdk_release()) {
                    ContactUtil contactUtil3 = ContactUtil.INSTANCE;
                    if (str == null) {
                        str = "COMS";
                    }
                    contactUtil3.executeNoPermissionCallback$contacts_sdk_release(str, queryType);
                    ContactsProvider.INSTANCE.setContactObserverChanges$contacts_sdk_release(false);
                    return;
                }
                long timeInMillis2 = Calendar.getInstance().getTimeInMillis();
                if (queryType != QueryType.GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG) {
                    queryType.name();
                    if (queryType != queryType2) {
                        ContactsDatabase contactsDatabase = DatabaseManager.database;
                        if (contactsDatabase == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("database");
                            contactsDatabase = null;
                        }
                        contactsDatabase.contactsPhonesDao().updateAllProfileSyncType(Contact.SyncType.SYNC_ADD_UPDATE.ordinal());
                    }
                } else if (list != null) {
                    queryType.name();
                    ContactsDatabase.Companion.getInstance(context).contactsPhonesDao().setSyncType(Contact.SyncType.SYNC_ADD_UPDATE.ordinal(), list);
                }
                ContactPrefUtils.INSTANCE.setSearchTimeStamp(context, timeInMillis2);
                syncTimestamp = Calendar.getInstance().getTimeInMillis();
                JQAVH jqavhEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a(context);
                if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableAddAndDeleteApisSupport()) {
                    HicDZW hicDZWEszJ2B0a = jqavhEszJ2B0a.eszJ2B0a(p376m7.MY3jR.REMOTE_SYNC_CONTACTS_WORKER_COMS, p345l7.MY3jR.KEEP, getDeleteContactsTaskWorkerRequest(str, queryType));
                    MY3jR.C2138MY3jR uploadNewContactsTaskWorkerRequest = getUploadNewContactsTaskWorkerRequest(str, queryType);
                    MY3jR.C2138MY3jR c2138MY3jR = new MY3jR.C2138MY3jR(EnrichmentDataSyncWorker.class);
                    int i10 = EnrichmentDataSyncWorker.$r8$clinit;
                    Intrinsics.checkNotNullExpressionValue("EnrichmentDataSyncWorker", "<get-TAG>(...)");
                    MY3jR.C2138MY3jR c2138MY3jREszJ2B0a = c2138MY3jR.eszJ2B0a("EnrichmentDataSyncWorker");
                    XbU7b.MY3jR mY3jR = new XbU7b.MY3jR();
                    mY3jR.q1ORKN("VerticalNameTag", str);
                    mY3jR.q1ORKN("QueryTypeTag", queryType != null ? queryType.name() : null);
                    hicDZWEszJ2B0a.zDWsfFRp(CollectionsKt.arrayListOf(uploadNewContactsTaskWorkerRequest, c2138MY3jREszJ2B0a.rJCQt16(mY3jR.eszJ2B0a()).q1ORKN(androidx.work.MY3jR.EXPONENTIAL, contactsSdk.getWorkManagerRetryInterval$contacts_sdk_release(), TimeUnit.SECONDS).uYRSwDm(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY())).aXYSYCVY();
                    return;
                }
                p376m7.MY3jR mY3jR2 = p376m7.MY3jR.ENRICH_CONTACTS_WORKER_COMS;
                p345l7.MY3jR mY3jR3 = p345l7.MY3jR.KEEP;
                MY3jR.C2138MY3jR c2138MY3jR2 = new MY3jR.C2138MY3jR(EnrichmentDataSyncWorker.class);
                int i11 = EnrichmentDataSyncWorker.$r8$clinit;
                Intrinsics.checkNotNullExpressionValue("EnrichmentDataSyncWorker", "<get-TAG>(...)");
                MY3jR.C2138MY3jR c2138MY3jREszJ2B0a2 = c2138MY3jR2.eszJ2B0a("EnrichmentDataSyncWorker");
                XbU7b.MY3jR mY3jR4 = new XbU7b.MY3jR();
                mY3jR4.q1ORKN("VerticalNameTag", str);
                mY3jR4.q1ORKN("QueryTypeTag", queryType != null ? queryType.name() : null);
                jqavhEszJ2B0a.osx7Pl0E(mY3jR2, mY3jR3, c2138MY3jREszJ2B0a2.rJCQt16(mY3jR4.eszJ2B0a()).q1ORKN(androidx.work.MY3jR.EXPONENTIAL, contactsSdk.getWorkManagerRetryInterval$contacts_sdk_release(), TimeUnit.SECONDS).uYRSwDm(new N1vNRFSd.MY3jR().aXYSYCVY(LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY());
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static /* synthetic */ void syncContactsAsync$default(Application application, String str, QueryType queryType, int i10) {
        if ((i10 & 8) != 0) {
            queryType = QueryType.DEFAULT;
        }
        syncContactsAsync(application, str, null, queryType);
    }
}
