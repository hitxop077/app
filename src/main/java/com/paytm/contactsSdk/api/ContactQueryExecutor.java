package com.paytm.contactsSdk.api;

import Ac.HicDZW;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.FirstSyncState;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.api.model.ComsContactRequest;
import com.paytm.contactsSdk.api.model.FetchLazilyReq;
import com.paytm.contactsSdk.api.model.MultiQuery;
import com.paytm.contactsSdk.api.model.MultiQueryReq;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.database.DatabaseUtils;
import com.paytm.contactsSdk.manager.LocalSyncManager;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.workManager.ServerSyncManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u001c\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0002J\b\u0010\u0017\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/paytm/contactsSdk/api/ContactQueryExecutor;", "", "()V", "comsContactRequest", "Lcom/paytm/contactsSdk/api/model/ComsContactRequest;", SFMiYa.KEY_CONTACT_QUERYTYPE, "Lcom/paytm/contactsSdk/api/enumeration/QueryType;", Item.KEY_TAG, "", "verticalName", "executeQuery", "", "initiateComsQuery", "initiateComsQuery$contacts_sdk_release", "isEnrichmentQueryPresent", "", "isPrimaryChecksValid", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "publishResult", "progress", "", "errorType", "syncContactsRemote", "syncPhonebookToLocalDb", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactQueryExecutor {
    private ComsContactRequest comsContactRequest;
    private final String tag = "ContactQueryExecutor";
    private QueryType queryType = QueryType.FETCH_CONTACT_LAZILY;
    private String verticalName = "COMS";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FirstSyncState.values().length];
            try {
                iArr[FirstSyncState.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FirstSyncState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FirstSyncState.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeQuery() {
        ComsContactRequest comsContactRequest = this.comsContactRequest;
        ComsContactRequest comsContactRequest2 = null;
        if (comsContactRequest == null) {
            Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            comsContactRequest = null;
        }
        Objects.toString(comsContactRequest);
        ContactsErrorType contactsErrorTypeIsPrimaryChecksValid = isPrimaryChecksValid();
        if (contactsErrorTypeIsPrimaryChecksValid != ContactsErrorType.NO_ERROR) {
            publishResult(0, contactsErrorTypeIsPrimaryChecksValid);
            return;
        }
        Lazy lazy = DatabaseUtils.contactDataBase$delegate;
        if (((ContactsDatabase) lazy.getValue()).contactsDao().getContactsCount() == 0) {
            syncPhonebookToLocalDb();
        }
        FirstSyncState firstSyncState$contacts_sdk_release = ContactUtil.INSTANCE.getFirstSyncState$contacts_sdk_release();
        ComsContactRequest comsContactRequest3 = this.comsContactRequest;
        if (comsContactRequest3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            comsContactRequest3 = null;
        }
        Objects.toString(firstSyncState$contacts_sdk_release);
        Objects.toString(comsContactRequest3);
        ComsContactRequest comsContactRequest4 = this.comsContactRequest;
        if (comsContactRequest4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            comsContactRequest4 = null;
        }
        comsContactRequest4.setFirstSyncState$contacts_sdk_release(firstSyncState$contacts_sdk_release);
        if (!isEnrichmentQueryPresent()) {
            ComsContactRequest comsContactRequest5 = this.comsContactRequest;
            if (comsContactRequest5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
                comsContactRequest5 = null;
            }
            Objects.toString(comsContactRequest5);
            publishResult$default(this, 0, null, 3, null);
            if (firstSyncState$contacts_sdk_release == FirstSyncState.NOT_STARTED) {
                syncContactsRemote();
                return;
            }
            return;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[firstSyncState$contacts_sdk_release.ordinal()];
        if (i10 == 1) {
            PublishQueryResult publishQueryResult = PublishQueryResult.INSTANCE;
            ComsContactRequest comsContactRequest6 = this.comsContactRequest;
            if (comsContactRequest6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            } else {
                comsContactRequest2 = comsContactRequest6;
            }
            publishQueryResult.addToRequestQueue$contacts_sdk_release(comsContactRequest2);
            syncContactsRemote();
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return;
            }
            publishResult$default(this, 0, null, 3, null);
            return;
        }
        if (((ContactsDatabase) lazy.getValue()).enrichmentDao().getEnrichmentCount() > 0) {
            publishResult$default(this, DatabaseUtils.getEnrichmentSyncedInPercentage$contacts_sdk_release(), null, 2, null);
        }
        PublishQueryResult publishQueryResult2 = PublishQueryResult.INSTANCE;
        ComsContactRequest comsContactRequest7 = this.comsContactRequest;
        if (comsContactRequest7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
        } else {
            comsContactRequest2 = comsContactRequest7;
        }
        publishQueryResult2.addToRequestQueue$contacts_sdk_release(comsContactRequest2);
    }

    private final boolean isEnrichmentQueryPresent() {
        boolean z10 = false;
        ComsContactRequest comsContactRequest = null;
        if (this.queryType == QueryType.FETCH_CONTACT_LAZILY) {
            ComsContactRequest comsContactRequest2 = this.comsContactRequest;
            if (comsContactRequest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            } else {
                comsContactRequest = comsContactRequest2;
            }
            return ((FetchLazilyReq) comsContactRequest).getContactsQuery().getEnrichmentQuery() != null;
        }
        ComsContactRequest comsContactRequest3 = this.comsContactRequest;
        if (comsContactRequest3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
        } else {
            comsContactRequest = comsContactRequest3;
        }
        Set<Map.Entry<String, MultiQuery>> setEntrySet = ((MultiQueryReq) comsContactRequest).getContactsQueryHashMap().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            if (((MultiQuery) ((Map.Entry) it2.next()).getValue()).getContactsQuery().getEnrichmentQuery() != null) {
                z10 = true;
            }
            arrayList.add(Unit.INSTANCE);
        }
        return z10;
    }

    private final ContactsErrorType isPrimaryChecksValid() {
        if (!ContactsSdk.INSTANCE.isLoggedIn()) {
            return ContactsErrorType.NOT_LOGGED_IN;
        }
        if (ContactUtil.INSTANCE.hasReadContactsPermission$contacts_sdk_release()) {
            return !ContactsConsent.INSTANCE.checkLocalConsent() ? ContactsErrorType.CONTACT_CONSENT_NOT_ACCEPTED : ContactsErrorType.NO_ERROR;
        }
        return ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED;
    }

    private final void publishResult(int progress, ContactsErrorType errorType) {
        QueryType queryType = this.queryType;
        ComsContactRequest comsContactRequest = null;
        if (queryType == QueryType.FETCH_CONTACT_LAZILY) {
            PublishQueryResult publishQueryResult = PublishQueryResult.INSTANCE;
            ComsContactRequest comsContactRequest2 = this.comsContactRequest;
            if (comsContactRequest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            } else {
                comsContactRequest = comsContactRequest2;
            }
            publishQueryResult.publishFetchLazilyResult$contacts_sdk_release((FetchLazilyReq) comsContactRequest, errorType, progress);
            return;
        }
        if (queryType == QueryType.FETCH_CONTACT_MULTIPLE_QUERY) {
            PublishQueryResult publishQueryResult2 = PublishQueryResult.INSTANCE;
            ComsContactRequest comsContactRequest3 = this.comsContactRequest;
            if (comsContactRequest3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("comsContactRequest");
            } else {
                comsContactRequest = comsContactRequest3;
            }
            publishQueryResult2.publishMultiQueryResult$contacts_sdk_release((MultiQueryReq) comsContactRequest, errorType, progress);
        }
    }

    public static /* synthetic */ void publishResult$default(ContactQueryExecutor contactQueryExecutor, int i10, ContactsErrorType contactsErrorType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 100;
        }
        if ((i11 & 2) != 0) {
            contactsErrorType = ContactsErrorType.NO_ERROR;
        }
        contactQueryExecutor.publishResult(i10, contactsErrorType);
    }

    private final void syncContactsRemote() {
        ServerSyncManager.syncContactsAsync$default(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), this.verticalName, null, 12);
    }

    private final void syncPhonebookToLocalDb() {
        if (ContactsSdk.INSTANCE.updateSyncInProgress$contacts_sdk_release()) {
            if (ContactUtil.INSTANCE.hasReadContactsPermission$contacts_sdk_release()) {
                try {
                    LocalSyncManager.localDbSync(false);
                } catch (SecurityException e10) {
                    e10.getMessage();
                    HicDZW.zDWsfFRp(e10);
                }
            }
            ContactsSdk.INSTANCE.resetSyncInProgress$contacts_sdk_release();
        }
    }

    public final void initiateComsQuery$contacts_sdk_release(ComsContactRequest comsContactRequest) {
        Intrinsics.checkNotNullParameter(comsContactRequest, "comsContactRequest");
        this.comsContactRequest = comsContactRequest;
        if (comsContactRequest instanceof FetchLazilyReq) {
            this.queryType = QueryType.FETCH_CONTACT_LAZILY;
            this.verticalName = ((FetchLazilyReq) comsContactRequest).getVerticalId();
        } else if (comsContactRequest instanceof MultiQueryReq) {
            this.queryType = QueryType.FETCH_CONTACT_MULTIPLE_QUERY;
            this.verticalName = ((MultiQueryReq) comsContactRequest).getVerticalId();
        }
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ContactQueryExecutor$initiateComsQuery$1(this, null), 3, null);
    }
}
