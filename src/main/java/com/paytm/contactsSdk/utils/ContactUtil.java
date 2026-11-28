package com.paytm.contactsSdk.utils;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.paytm.contactsSdk.ContactsSDKApplicationInterface;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.PublishQueryResult;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.FirstSyncState;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.model.ContactsSDKMetaInfo;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.database.DatabaseUtils;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.ContactWithPhones;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0011J\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ3\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$J\r\u0010%\u001a\u00020&H\u0000¢\u0006\u0002\b'JB\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020*2\b\b\u0002\u0010.\u001a\u00020*2\b\b\u0002\u0010/\u001a\u00020*J\u0015\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004H\u0000¢\u0006\u0002\b2J\r\u00103\u001a\u00020\u0006H\u0000¢\u0006\u0002\b4J\u0006\u00105\u001a\u00020\u0006Jc\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00042\b\u0010;\u001a\u0004\u0018\u00010<2\b\b\u0002\u0010=\u001a\u00020*2\b\b\u0002\u0010>\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020<2\b\b\u0002\u0010@\u001a\u00020\u0004H\u0000¢\u0006\u0004\bA\u0010BJ%\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020<H\u0000¢\u0006\u0002\bIJ=\u0010J\u001a\u00020\f2\u0006\u0010K\u001a\u00020<2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010O\u001a\u00020*2\u0006\u0010P\u001a\u00020\u0006H\u0000¢\u0006\u0002\bQJ=\u0010R\u001a\u00020\f2\u0006\u0010K\u001a\u00020<2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010O\u001a\u00020*2\u0006\u0010P\u001a\u00020\u0006H\u0000¢\u0006\u0002\bSJ\u001d\u0010T\u001a\u00020\f2\u0006\u0010U\u001a\u00020M2\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0002\bVJ\r\u0010W\u001a\u00020\fH\u0000¢\u0006\u0002\bXR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006Y"}, d2 = {"Lcom/paytm/contactsSdk/utils/ContactUtil;", "", "()V", RkpDetection.RKP_TAG, "", "isFirstCheckPermission", "", "isFirstCheckPermission$contacts_sdk_release", "()Z", "setFirstCheckPermission$contacts_sdk_release", "(Z)V", "executeConsentNotGivenCallback", "", "verticalName", SFMiYa.KEY_CONTACT_QUERYTYPE, "executeConsentNotGivenCallback$contacts_sdk_release", "executeFailureCallback", "executeFailureCallback$contacts_sdk_release", "executeNoPermissionCallback", "Lcom/paytm/contactsSdk/api/enumeration/QueryType;", "executeNoPermissionCallback$contacts_sdk_release", "getBitmapFromContactPhotoURI", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "photoURI", "Landroid/net/Uri;", "getContactsFromContactPhoneWithSync", "Ljava/util/ArrayList;", "Lcom/paytm/contactsSdk/models/Contact;", "Lkotlin/collections/ArrayList;", "contactWithPhones", "", "Lcom/paytm/contactsSdk/models/ContactWithPhones;", "syncType", "Lcom/paytm/contactsSdk/models/Contact$SyncType;", "getContactsFromContactPhoneWithSync$contacts_sdk_release", "getFirstSyncState", "Lcom/paytm/contactsSdk/api/enumeration/FirstSyncState;", "getFirstSyncState$contacts_sdk_release", "getJsonObject", "col0Q1And", "", "col0Q1Or", "col0Q1not", "col0Q2And", "col0Q2Or", "col0Q2Not", "getNormalizedPhoneNumber", HicDZW.KEY_PHONE, "getNormalizedPhoneNumber$contacts_sdk_release", "hasReadContactsPermission", "hasReadContactsPermission$contacts_sdk_release", "hasWriteContactsPermission", "sendHawkEyeModel", "flowName", "customMessage", "uri", "errorMsg", "responseCode", "", "responseTime", "customVal1", "customVal2", "screenName", "sendHawkEyeModel$contacts_sdk_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JIILjava/lang/String;)V", "sendMetaInfo", "syncStage", "Lcom/paytm/contactsSdk/api/enumeration/SyncStage;", "percentage", "", "totalContacts", "sendMetaInfo$contacts_sdk_release", "sendMultipleQueriedData", "progress", "errorType", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "isSortBy", "startTime", "isGrouping", "sendMultipleQueriedData$contacts_sdk_release", "sendProfileData", "sendProfileData$contacts_sdk_release", "sendSpecificContactCallback", "contactsErrorType", "sendSpecificContactCallback$contacts_sdk_release", "sendSyncStoppedMetaInfo", "sendSyncStoppedMetaInfo$contacts_sdk_release", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactUtil {
    public static final ContactUtil INSTANCE = new ContactUtil();
    private static final String TAG = "ContactUtil";
    private static volatile boolean isFirstCheckPermission;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueryType.values().length];
            try {
                iArr[QueryType.FETCH_CONTACT_LAZILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueryType.FETCH_CONTACT_MULTIPLE_QUERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QueryType.GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ContactUtil() {
    }

    public static /* synthetic */ String getJsonObject$default(ContactUtil contactUtil, long j10, long j11, long j12, long j13, long j14, long j15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return contactUtil.getJsonObject(j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? 0L : j12, (i10 & 8) != 0 ? 0L : j13, (i10 & 16) != 0 ? 0L : j14, (i10 & 32) != 0 ? 0L : j15);
    }

    public final void executeConsentNotGivenCallback$contacts_sdk_release(String verticalName, String queryType) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        int iHashCode = queryType.hashCode();
        if (iHashCode != -390553085) {
            if (iHashCode != 652783957) {
                if (iHashCode == 1962151709 && queryType.equals("FETCH_CONTACT_MULTIPLE_QUERY")) {
                    sendMultipleQueriedData$contacts_sdk_release(0, ContactsErrorType.CONTACT_CONSENT_NOT_ACCEPTED, true, verticalName, System.currentTimeMillis(), false);
                }
            } else if (queryType.equals("FETCH_CONTACT_LAZILY")) {
                sendProfileData$contacts_sdk_release(0, ContactsErrorType.CONTACT_CONSENT_NOT_ACCEPTED, true, verticalName, System.currentTimeMillis(), false);
            }
        } else if (queryType.equals("GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG")) {
            sendSpecificContactCallback$contacts_sdk_release(ContactsErrorType.CONTACT_CONSENT_NOT_ACCEPTED, verticalName);
        }
        PublishQueryResult.INSTANCE.notifyEnrichmentSyncStatus$contacts_sdk_release(0, ContactsErrorType.CONTACT_CONSENT_NOT_ACCEPTED);
    }

    public final void executeFailureCallback$contacts_sdk_release(String verticalName, String queryType) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        ContactsErrorType contactsErrorType = ContactsErrorType.API_ERROR;
        sendProfileData$contacts_sdk_release(0, contactsErrorType, true, verticalName, System.currentTimeMillis(), false);
        sendMultipleQueriedData$contacts_sdk_release(0, contactsErrorType, true, verticalName, System.currentTimeMillis(), false);
        sendSpecificContactCallback$contacts_sdk_release(contactsErrorType, verticalName);
        PublishQueryResult.INSTANCE.notifyEnrichmentSyncStatus$contacts_sdk_release(0, contactsErrorType);
    }

    public final void executeNoPermissionCallback$contacts_sdk_release(String verticalName, QueryType queryType) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        int i10 = WhenMappings.$EnumSwitchMapping$0[queryType.ordinal()];
        if (i10 == 1) {
            sendProfileData$contacts_sdk_release(0, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED, true, verticalName, System.currentTimeMillis(), false);
        } else if (i10 == 2) {
            sendMultipleQueriedData$contacts_sdk_release(0, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED, true, verticalName, System.currentTimeMillis(), false);
        } else if (i10 == 3) {
            sendSpecificContactCallback$contacts_sdk_release(ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED, verticalName);
        }
        PublishQueryResult.INSTANCE.notifyEnrichmentSyncStatus$contacts_sdk_release(0, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED);
    }

    public final Bitmap getBitmapFromContactPhotoURI(Context context, Uri photoURI) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(photoURI, "photoURI");
        try {
            return BitmapFactory.decodeStream(context.getContentResolver().openInputStream(photoURI));
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final ArrayList<Contact> getContactsFromContactPhoneWithSync$contacts_sdk_release(List<ContactWithPhones> contactWithPhones, Contact.SyncType syncType) {
        Intrinsics.checkNotNullParameter(contactWithPhones, "contactWithPhones");
        Intrinsics.checkNotNullParameter(syncType, "syncType");
        ArrayList<Contact> arrayList = new ArrayList<>();
        for (IndexedValue indexedValue : CollectionsKt.withIndex(contactWithPhones)) {
            arrayList.add(new Contact(((ContactWithPhones) indexedValue.getValue()).getContact().getId(), ((ContactWithPhones) indexedValue.getValue()).getContact().getName(), ((ContactWithPhones) indexedValue.getValue()).getContact().getStarred(), syncType.ordinal(), ((ContactWithPhones) indexedValue.getValue()).getContact().getInitials(), ((ContactWithPhones) indexedValue.getValue()).getContact().getNameBgColor(), ((ContactWithPhones) indexedValue.getValue()).getContact().getPhotoUri()));
        }
        return arrayList;
    }

    public final FirstSyncState getFirstSyncState$contacts_sdk_release() {
        long enrichmentCount = ((ContactsDatabase) DatabaseUtils.contactDataBase$delegate.getValue()).enrichmentDao().getEnrichmentCount();
        ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        long lastSyncTimeStampForProfile$contacts_sdk_release = contactPrefUtils.getLastSyncTimeStampForProfile$contacts_sdk_release(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext());
        if (enrichmentCount != 0 || contactsSdk.getRemoteSyncInProgress$contacts_sdk_release()) {
            return (contactsSdk.getRemoteSyncInProgress$contacts_sdk_release() && lastSyncTimeStampForProfile$contacts_sdk_release == 0) ? FirstSyncState.IN_PROGRESS : FirstSyncState.COMPLETED;
        }
        return FirstSyncState.NOT_STARTED;
    }

    public final String getJsonObject(long col0Q1And, long col0Q1Or, long col0Q1not, long col0Q2And, long col0Q2Or, long col0Q2Not) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        JSONObject jSONObject8 = new JSONObject();
        JSONObject jSONObject9 = new JSONObject();
        JSONObject jSONObject10 = new JSONObject();
        jSONObject3.put("Col_0", col0Q1And);
        jSONObject3.put("Col_1", 0);
        jSONObject3.put("Col_2", 0);
        jSONObject3.put("Col_3", 0);
        jSONObject4.put("Col_0", col0Q1Or);
        jSONObject4.put("Col_1", 0);
        jSONObject4.put("Col_2", 0);
        jSONObject4.put("Col_3", 0);
        jSONObject5.put("Col_0", col0Q1not);
        jSONObject5.put("Col_1", 0);
        jSONObject5.put("Col_2", 0);
        jSONObject5.put("Col_3", 0);
        jSONObject2.put("And", jSONObject3);
        jSONObject2.put("Or", jSONObject4);
        jSONObject2.put("Not", jSONObject5);
        jSONObject6.put("Col_0", col0Q2And);
        jSONObject6.put("Col_1", 0);
        jSONObject6.put("Col_2", 0);
        jSONObject6.put("Col_3", 0);
        jSONObject7.put("Col_0", col0Q2Or);
        jSONObject7.put("Col_1", 0);
        jSONObject7.put("Col_2", 0);
        jSONObject7.put("Col_3", 0);
        jSONObject8.put("Col_0", col0Q2Not);
        jSONObject8.put("Col_1", 0);
        jSONObject8.put("Col_2", 0);
        jSONObject8.put("Col_3", 0);
        jSONObject9.put("And", jSONObject6);
        jSONObject9.put("Or", jSONObject7);
        jSONObject9.put("Not", jSONObject8);
        jSONObject.put("comsExpression", jSONObject2);
        jSONObject.put(Item.KEY_TAG, "Q1");
        jSONObject10.put("comsExpression", jSONObject9);
        jSONObject10.put(Item.KEY_TAG, "Q2");
        jSONArray.put(jSONObject);
        jSONArray.put(jSONObject10);
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getNormalizedPhoneNumber$contacts_sdk_release(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return StringsKt.replace$default(phone, " ", "", false, 4, (Object) null);
    }

    public final boolean hasReadContactsPermission$contacts_sdk_release() {
        boolean zAreEqual;
        Boolean boolValueOf;
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        ContactsSDKApplicationInterface contactsSDKApplicationInterface$contacts_sdk_release = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release();
        if (contactsSDKApplicationInterface$contacts_sdk_release != null) {
            Application applicationContext = contactsSDKApplicationInterface$contacts_sdk_release.getApplicationContext();
            if (applicationContext != null) {
                boolValueOf = Boolean.valueOf(RFQ3AA8.eszJ2B0a(applicationContext, "android.permission.READ_CONTACTS") == 0);
            } else {
                boolValueOf = null;
            }
            zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (isFirstCheckPermission) {
            ContactsSDKApplicationInterface contactsSDKApplicationInterface$contacts_sdk_release2 = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release();
            Object applicationContext2 = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release() != null ? contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext() : SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            Objects.toString(contactsSDKApplicationInterface$contacts_sdk_release2);
            Objects.toString(applicationContext2);
            isFirstCheckPermission = false;
        }
        return zAreEqual;
    }

    public final boolean hasWriteContactsPermission() {
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        boolean z10 = RFQ3AA8.eszJ2B0a(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), "android.permission.WRITE_CONTACTS") == 0;
        if (isFirstCheckPermission) {
            ContactsSDKApplicationInterface contactsSDKApplicationInterface$contacts_sdk_release = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release();
            Object applicationContext = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release() != null ? contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext() : SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            Objects.toString(contactsSDKApplicationInterface$contacts_sdk_release);
            Objects.toString(applicationContext);
            isFirstCheckPermission = false;
        }
        return z10;
    }

    public final boolean isFirstCheckPermission$contacts_sdk_release() {
        return isFirstCheckPermission;
    }

    public final void sendHawkEyeModel$contacts_sdk_release(String flowName, String customMessage, String uri, String errorMsg, Integer responseCode, long responseTime, int customVal1, int customVal2, String screenName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new ContactUtil$sendHawkEyeModel$1(flowName, screenName, customMessage, errorMsg, uri, responseCode, responseTime, customVal1, customVal2, null), 2, null);
    }

    public final void sendMetaInfo$contacts_sdk_release(SyncStage syncStage, double percentage, int totalContacts) {
        Intrinsics.checkNotNullParameter(syncStage, "syncStage");
        ContactsProviderHelper.INSTANCE.setMetadata$contacts_sdk_release(new ContactsSDKMetaInfo(ContactsConsent.INSTANCE.checkLocalConsent(), syncStage, percentage, totalContacts));
    }

    public final void sendMultipleQueriedData$contacts_sdk_release(int progress, ContactsErrorType errorType, boolean isSortBy, String verticalName, long startTime, boolean isGrouping) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ContactsProviderHelper.INSTANCE.setMultipleQueriesMetaData$contacts_sdk_release(new ProfileWithMultipleQueryData(new HashMap(), progress, errorType), isSortBy, verticalName, startTime, isGrouping);
    }

    public final void sendProfileData$contacts_sdk_release(int progress, ContactsErrorType errorType, boolean isSortBy, String verticalName, long startTime, boolean isGrouping) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ContactsProviderHelper.INSTANCE.setProfileMetaData$contacts_sdk_release(new ContactSDKProfileData(CollectionsKt.emptyList(), progress, errorType, null, false, null), isSortBy, verticalName, startTime, isGrouping);
    }

    public final void sendSpecificContactCallback$contacts_sdk_release(ContactsErrorType contactsErrorType, String verticalName) {
        Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ContactsProvider.INSTANCE.sendSpecificContactCallback(contactsErrorType, verticalName);
    }

    public final void sendSyncStoppedMetaInfo$contacts_sdk_release() {
        ContactsProviderHelper.INSTANCE.setMetadata$contacts_sdk_release(new ContactsSDKMetaInfo(ContactsConsent.INSTANCE.checkLocalConsent(), SyncStage.NONE, 0.0d, 0));
    }

    public final void setFirstCheckPermission$contacts_sdk_release(boolean z10) {
        isFirstCheckPermission = z10;
    }
}
