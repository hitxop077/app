package com.paytm.contactsSdk.network;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.enumeration.FetchFields;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.database.DatabaseUtils;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.ContactPhoneModel;
import com.paytm.contactsSdk.models.EnrichmentData;
import com.paytm.contactsSdk.models.requests.ProfileContactRequest;
import com.paytm.contactsSdk.models.responses.ProfileContactResponse;
import com.paytm.contactsSdk.models.responses.searchresponse.EnrichedContact;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.utils.EnrichmentUtil;
import com.paytm.contactsSdk.workManager.EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FsJiNjAN;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ContactEnrichmentManager {
    public static EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 listener;
    public static volatile int syncedContactCount;
    public static long tempLastSyncTimeStamp;
    public static long totalNetworkTime;

    /* JADX WARN: Type inference failed for: r3v1, types: [com.paytm.contactsSdk.network.ContactEnrichmentManager$getEnrichmentDataFromProfile$1] */
    public static void getEnrichmentDataFromProfile(final Context context, final FetchFields fetchFields, final String str, final String str2) {
        final List<ContactPhoneModel> contactNumbersWithSanitised = ContactsDatabase.Companion.getInstance(context).contactsPhonesDao().getContactNumbersWithSanitised(Contact.SyncType.SYNC_ADD_UPDATE.ordinal(), ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().profilesBatchSize());
        contactNumbersWithSanitised.toString();
        final ArrayList contactList = new ArrayList(CollectionsKt.collectionSizeOrDefault(contactNumbersWithSanitised, 10));
        Iterator<T> it2 = contactNumbersWithSanitised.iterator();
        while (it2.hasNext()) {
            contactList.add(((ContactPhoneModel) it2.next()).getPhone());
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(contactNumbersWithSanitised, 10));
        Iterator<T> it3 = contactNumbersWithSanitised.iterator();
        while (it3.hasNext()) {
            arrayList.add(((ContactPhoneModel) it3.next()).getSanitisedNumber());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (!Intrinsics.areEqual((String) obj, "-1")) {
                arrayList2.add(obj);
            }
        }
        QueryType queryType = QueryType.DELTA_SYNC;
        long lastSyncTimeStampForProfile$contacts_sdk_release = !Intrinsics.areEqual(str2, queryType.toString()) ? ContactPrefUtils.INSTANCE.getLastSyncTimeStampForProfile$contacts_sdk_release(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext()) : 0L;
        if (!arrayList2.isEmpty()) {
            Gson gson = NetworkRequestHelper.gson;
            CJRCommonNetworkCall cJRCommonNetworkCallProfileContactNetworkCall = NetworkRequestHelper.profileContactNetworkCall(context, getProfileContactRequest(arrayList2, fetchFields, lastSyncTimeStampForProfile$contacts_sdk_release), new PaytmCommonApiListener() { // from class: com.paytm.contactsSdk.network.ContactEnrichmentManager.getEnrichmentDataFromProfile.1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public final void handleErrorCode(int i11, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                    EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 = ContactEnrichmentManager.listener;
                    if (enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 != null) {
                        enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1.this$0.handleApiFailure(i11, networkCustomError, enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1.$continuationResult);
                    }
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public final void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException {
                    Long timestamp;
                    NetworkResponse networkResponse;
                    int i11 = 1;
                    long jLongValue = 0;
                    ContactEnrichmentManager.totalNetworkTime += (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) ? 0L : networkResponse.networkTimeMs;
                    if (iJRPaytmDataModel != null) {
                        iJRPaytmDataModel.getNetworkResponse();
                    }
                    FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));
                    Context context2 = context;
                    ArrayList contactList2 = contactList;
                    Contact.SyncType syncType = Contact.SyncType.SYNC_NONE;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(contactList2, "contactList");
                    Intrinsics.checkNotNullParameter(syncType, "syncType");
                    ContactsDatabase.Companion.getInstance(context2).contactsPhonesDao().setSyncType(syncType.ordinal(), contactList2);
                    Objects.toString(contactList);
                    ContactEnrichmentManager.syncedContactCount = contactList.size() + ContactEnrichmentManager.syncedContactCount;
                    Intrinsics.checkNotNull(iJRPaytmDataModel, "null cannot be cast to non-null type com.paytm.contactsSdk.models.responses.ProfileContactResponse");
                    ProfileContactResponse profileContactResponse = (ProfileContactResponse) iJRPaytmDataModel;
                    EnrichedContact response = profileContactResponse.getResponse();
                    if (response != null && (timestamp = response.getTimestamp()) != null) {
                        jLongValue = timestamp.longValue();
                    }
                    ContactEnrichmentManager.tempLastSyncTimeStamp = jLongValue;
                    EnrichedContact response2 = profileContactResponse.getResponse();
                    if (response2 != null) {
                        List list = contactNumbersWithSanitised;
                        Context context3 = context;
                        FetchFields fetchFields2 = fetchFields;
                        String str3 = str;
                        String str4 = str2;
                        ContactsSdk.INSTANCE.setDbSyncInProgress$contacts_sdk_release(true);
                        ArrayList enrichmentDataList = new ArrayList();
                        Map<String, Object> profiles = response2.getProfiles();
                        if (profiles != null) {
                            for (String str5 : profiles.keySet()) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : list) {
                                    if (Intrinsics.areEqual(((ContactPhoneModel) obj2).getSanitisedNumber(), str5)) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                                int size2 = arrayList3.size();
                                int i12 = 0;
                                while (i12 < size2) {
                                    Object obj3 = arrayList3.get(i12);
                                    i12 += i11;
                                    arrayList4.add(((ContactPhoneModel) obj3).getPhone());
                                    i11 = i11;
                                }
                                int i13 = i11;
                                int size3 = arrayList4.size();
                                int i14 = 0;
                                while (i14 < size3) {
                                    Object obj4 = arrayList4.get(i14);
                                    i14++;
                                    JSONObject jSONObject = new JSONObject(new Gson().toJson(profiles.get(str5)));
                                    EnrichmentData enrichmentData = new EnrichmentData((String) obj4, 0L, 0L, 0L, 0L, jSONObject.toString(), 30, null);
                                    Map<String, Object> map = profiles;
                                    int i15 = size3;
                                    if (jSONObject.has("flagBitMask0")) {
                                        JSONObject jSONObject2 = jSONObject.getJSONObject("flagBitMask0");
                                        if (jSONObject2.has("value") && jSONObject2.has("fieldType") && Intrinsics.areEqual(jSONObject2.get("fieldType"), "LN")) {
                                            EnrichmentUtil enrichmentUtil = EnrichmentUtil.INSTANCE;
                                            Intrinsics.checkNotNull(jSONObject2);
                                            enrichmentUtil.prepareEnrichmentData(enrichmentData, "flagBitMask0", jSONObject2);
                                        }
                                    } else if (jSONObject.has("flagBitMask1")) {
                                        JSONObject jSONObject3 = jSONObject.getJSONObject("flagBitMask1");
                                        if (jSONObject3.has("value") && jSONObject3.has("fieldType") && Intrinsics.areEqual(jSONObject3.get("fieldType"), "LN")) {
                                            EnrichmentUtil enrichmentUtil2 = EnrichmentUtil.INSTANCE;
                                            Intrinsics.checkNotNull(jSONObject3);
                                            enrichmentUtil2.prepareEnrichmentData(enrichmentData, "flagBitMask1", jSONObject3);
                                        }
                                    } else if (jSONObject.has("flagBitMask2")) {
                                        JSONObject jSONObject4 = jSONObject.getJSONObject("flagBitMask2");
                                        if (jSONObject4.has("value") && jSONObject4.has("fieldType") && Intrinsics.areEqual(jSONObject4.get("fieldType"), "LN")) {
                                            EnrichmentUtil enrichmentUtil3 = EnrichmentUtil.INSTANCE;
                                            Intrinsics.checkNotNull(jSONObject4);
                                            enrichmentUtil3.prepareEnrichmentData(enrichmentData, "flagBitMask2", jSONObject4);
                                        }
                                    } else if (jSONObject.has("flagBitMask3")) {
                                        JSONObject jSONObject5 = jSONObject.getJSONObject("flagBitMask3");
                                        if (jSONObject5.has("value") && jSONObject5.has("fieldType") && Intrinsics.areEqual(jSONObject5.get("fieldType"), "LN")) {
                                            EnrichmentUtil enrichmentUtil4 = EnrichmentUtil.INSTANCE;
                                            Intrinsics.checkNotNull(jSONObject5);
                                            enrichmentUtil4.prepareEnrichmentData(enrichmentData, "flagBitMask3", jSONObject5);
                                        }
                                    }
                                    enrichmentDataList.add(enrichmentData);
                                    profiles = map;
                                    size3 = i15;
                                }
                                i11 = i13;
                            }
                        }
                        Lazy lazy = DatabaseUtils.contactDataBase$delegate;
                        Intrinsics.checkNotNullParameter(enrichmentDataList, "enrichmentDataList");
                        ((ContactsDatabase) DatabaseUtils.contactDataBase$delegate.getValue()).enrichmentDao().insertEnrichmentData(enrichmentDataList);
                        ContactsSdk.INSTANCE.setDbSyncInProgress$contacts_sdk_release(false);
                        EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 = ContactEnrichmentManager.listener;
                        if (enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 != null) {
                            enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1.onBatchComplete(ContactEnrichmentManager.getProfileProgress(context3));
                        }
                        ContactUtil.INSTANCE.sendMetaInfo$contacts_sdk_release(SyncStage.ENRICHMENT_SYNC, ContactEnrichmentManager.getProfileProgress(context3), ContactEnrichmentManager.syncedContactCount);
                        ContactEnrichmentManager.getEnrichmentDataFromProfile(context3, fetchFields2, str3, str4);
                    }
                }
            }, str);
            if (cJRCommonNetworkCallProfileContactNetworkCall != null) {
                cJRCommonNetworkCallProfileContactNetworkCall.performNetworkRequest();
                return;
            }
            return;
        }
        if (!contactList.isEmpty()) {
            FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));
            Contact.SyncType syncType = Contact.SyncType.SYNC_NONE;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(contactList, "contactList");
            Intrinsics.checkNotNullParameter(syncType, "syncType");
            ContactsDatabase.Companion.getInstance(context).contactsPhonesDao().setSyncType(syncType.ordinal(), contactList);
        }
        if (!Intrinsics.areEqual(str2, queryType.toString())) {
            ContactPrefUtils.INSTANCE.saveLastSyncTimestampForProfile$contacts_sdk_release(context, tempLastSyncTimeStamp);
        }
        syncedContactCount = 0;
        EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 = listener;
        if (enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 != null) {
            enrichmentDataSyncWorker$getEnrichmentDataSyncListener$1.onComplete();
        }
    }

    public static ProfileContactRequest getProfileContactRequest(ArrayList arrayList, FetchFields fetchFields, long j10) {
        System.currentTimeMillis();
        return new ProfileContactRequest(arrayList, CollectionsKt.arrayListOf(fetchFields.name()), Long.valueOf(j10));
    }

    public static double getProfileProgress(Context context) {
        ContactsDatabase companion = ContactsDatabase.Companion.getInstance(context);
        return (((double) companion.contactsPhonesDao().getSyncedContact()) / ((double) companion.contactsPhonesDao().getContactsCount())) * ((double) 100);
    }
}
