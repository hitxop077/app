package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.api.query.EnrichmentQuery;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.utils.EnrichmentUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.h5sdk.PaytmH5GtmDataLoader;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.util.ZTkvew3;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b%\u0010&J!\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b+\u0010,JG\u00101\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042&\u00100\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010.0-j\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010.`/2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001cH\u0016¢\u0006\u0004\b3\u00104J7\u00105\u001a\u00020\u001c2&\u00100\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010.0-j\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010.`/H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020*2\u0006\u00107\u001a\u00020\u000fH\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u00020*2\u0006\u00107\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u000f¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0006¢\u0006\u0004\b?\u0010>J)\u0010@\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b@\u0010AJ)\u0010C\u001a\u00020B2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\bC\u0010DR\u001c\u0010F\u001a\n E*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixComsContactProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixComsContactProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "", "batchSize", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", p497q7.SFMiYa.INTENT_QUERY, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lnet/one97/paytm/phoenix/provider/PhoenixContactBridgeCallback;", "phoenixContactBridgeCallback", "", "", "keywordsTagList", "", "fetchContactsByBatchSize", "(Landroid/content/Context;ILcom/paytm/contactsSdk/api/query/ContactsQuery;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/phoenix/provider/PhoenixContactBridgeCallback;Ljava/util/List;)V", "fetchContactsByOffsetPageSize", "(Landroid/content/Context;Lcom/paytm/contactsSdk/api/query/ContactsQuery;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/phoenix/provider/PhoenixContactBridgeCallback;Ljava/util/List;)V", "contactNumbers", "getListOfContact", "(Ljava/lang/String;)Ljava/util/List;", "senderIdString", "getContactList", "bridgeName", "Lorg/json/JSONObject;", "dataObject", "sendDataOnSubscribeEvent", "(Ljava/lang/String;Lorg/json/JSONObject;Landroid/content/Context;)V", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "sendErrorCallBack", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/paytm/contactsSdk/models/ContactModel;", "contacts", "addKeywordTagToContacts", "(Ljava/util/List;Ljava/util/List;)V", "LNi/MY3jR;", "activityRequestResultHandler", "type", "", "chooseContact", "(LNi/MY3jR;Ljava/lang/String;)Z", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "dataMap", "fetchContactsLazily", "(Landroid/content/Context;Ljava/util/HashMap;Lnet/one97/paytm/phoenix/provider/PhoenixContactBridgeCallback;)V", "fetchComsStatus", "()Lorg/json/JSONObject;", "fetchContactDetails", "(Ljava/util/HashMap;)Lorg/json/JSONObject;", "appUniqueId", "isWhiteListedForAccess", "(Ljava/lang/String;)Z", "whitelisedAIDKey", "isAppWhitelisted", "(Ljava/lang/String;Ljava/lang/String;)Z", "getContactBatchSizeFromAppManager", "()I", "getContactBatchSize", "handleFetchContactDetails", "(Ljava/util/List;Ljava/util/List;)Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "handleFetchContactDetailsForBatch", "(Ljava/util/List;Ljava/util/List;)Lorg/json/JSONArray;", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixComsContactProviderImpl implements PhoenixComsContactProvider {
    public static final int $stable = 0;
    private final String TAG = PhoenixComsContactProviderImpl.class.getSimpleName();

    private final void addKeywordTagToContacts(List<ContactModel> contacts, List<String> keywordsTagList) {
        if (keywordsTagList.isEmpty()) {
            return;
        }
        System.currentTimeMillis();
        for (ContactModel contactModel : contacts) {
            String lowerCase = contactModel.getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<String> list = keywordsTagList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it2.next(), false, 2, (Object) null)) {
                            contactModel.setKeyword(1);
                            break;
                        }
                    }
                }
            }
            contactModel.setKeyword(0);
        }
        System.currentTimeMillis();
    }

    private final void fetchContactsByBatchSize(Context context, int batchSize, ContactsQuery query, CJRCommonNetworkCall.VerticalId verticalId, final PhoenixContactBridgeCallback phoenixContactBridgeCallback, final List<String> keywordsTagList) {
        final WeakReference weakReference = new WeakReference(context);
        ContactsProvider.fetchContactsLazily$default(ContactsProvider.INSTANCE, new ContactLazilyQueryCallback() { // from class: net.one97.paytm.phoenix.provider.PhoenixComsContactProviderImpl.fetchContactsByBatchSize.1
            /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
            @Override // com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback
            public void onContactBatchAvailable(ContactSDKProfileData contactProfile) throws JSONException {
                String str;
                ContactsErrorType errorType;
                Context context2 = weakReference.get();
                if (context2 != null) {
                    if ((context2 instanceof Activity) && ((Activity) context2).isDestroyed()) {
                        return;
                    }
                    if (contactProfile == null || contactProfile.getErrorType() != ContactsErrorType.NO_ERROR) {
                        if (contactProfile == null || (errorType = contactProfile.getErrorType()) == null) {
                            str = "Unable to retrieve contact";
                        } else {
                            str = "Unable to retrieve contact, " + errorType;
                            if (str == null) {
                                str = "Unable to retrieve contact";
                            }
                        }
                        phoenixContactBridgeCallback.handleError(Fi.AAnYcst.UNKNOWN_ERROR, str, new JSONObject(), true);
                        return;
                    }
                    List<ContactModel> contacts = contactProfile.getContacts();
                    JSONArray jSONArrayHandleFetchContactDetailsForBatch = contacts != null ? this.handleFetchContactDetailsForBatch(contacts, keywordsTagList) : null;
                    List<ContactModel> contacts2 = contactProfile.getContacts();
                    if (contacts2 == null || contacts2.isEmpty()) {
                        return;
                    }
                    String unused = this.TAG;
                    Objects.toString(contactProfile.getContacts());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    List<ContactModel> contacts3 = contactProfile.getContacts();
                    jSONObject.put("currentBatchSize", contacts3 != null ? Integer.valueOf(contacts3.size()) : null);
                    jSONObject.put("totalNumberOfBatches", contactProfile.getTotalNumberOfBatches());
                    jSONObject.put("syncProgress", contactProfile.getProgress());
                    jSONObject.put("isLastBatch", contactProfile.isLastBatch());
                    jSONObject.put("contactDetails", jSONArrayHandleFetchContactDetailsForBatch);
                    this.sendDataOnSubscribeEvent("paytmFetchComsContact", jSONObject, context2);
                }
            }
        }, query, verticalId, batchSize, false, 16, null);
    }

    private final void fetchContactsByOffsetPageSize(final Context context, ContactsQuery query, CJRCommonNetworkCall.VerticalId verticalId, final PhoenixContactBridgeCallback phoenixContactBridgeCallback, final List<String> keywordsTagList) {
        ContactsProvider.fetchContactsLazily$default(ContactsProvider.INSTANCE, new ContactLazilyQueryCallback() { // from class: net.one97.paytm.phoenix.provider.PhoenixComsContactProviderImpl.fetchContactsByOffsetPageSize.1
            /* JADX WARN: Code duplicated, block: B:26:0x0088  */
            @Override // com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback
            public void onContactBatchAvailable(ContactSDKProfileData contactProfile) throws JSONException {
                String str;
                ContactsErrorType errorType;
                if (contactProfile == null || contactProfile.getErrorType() != ContactsErrorType.NO_ERROR) {
                    if (contactProfile == null || (errorType = contactProfile.getErrorType()) == null) {
                        str = "Unable to retrieve contact";
                    } else {
                        str = "Unable to retrieve contact, " + errorType;
                        if (str == null) {
                            str = "Unable to retrieve contact";
                        }
                    }
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.UNKNOWN_ERROR, str, new JSONObject(), true);
                    return;
                }
                List<ContactModel> contacts = contactProfile.getContacts();
                JSONObject jSONObjectHandleFetchContactDetails = contacts != null ? this.handleFetchContactDetails(contacts, keywordsTagList) : null;
                List<ContactModel> contacts2 = contactProfile.getContacts();
                if (contacts2 == null || contacts2.isEmpty()) {
                    return;
                }
                String unused = this.TAG;
                Objects.toString(contactProfile.getContacts());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", true);
                jSONObject.put("syncProgress", contactProfile.getProgress());
                List<ContactModel> contacts3 = contactProfile.getContacts();
                jSONObject.put("currentBatchSize", contacts3 != null ? Integer.valueOf(contacts3.size()) : null);
                jSONObject.put("data", jSONObjectHandleFetchContactDetails);
                this.sendDataOnSubscribeEvent("paytmFetchComsContact", jSONObject, context);
            }
        }, query, verticalId, 0, false, 24, null);
    }

    private final List<String> getContactList(String senderIdString) {
        List listSplit$default = StringsKt.split$default((CharSequence) senderIdString, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return arrayList;
    }

    private final List<String> getListOfContact(String contactNumbers) {
        ArrayList arrayList = new ArrayList();
        if (StringsKt.contains$default((CharSequence) contactNumbers, (CharSequence) ",", false, 2, (Object) null)) {
            return new ArrayList(getContactList(contactNumbers));
        }
        arrayList.add(contactNumbers);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendDataOnSubscribeEvent(String bridgeName, JSONObject dataObject, Context context) throws JSONException {
        PhoenixManager.sendDataOnSubscribeEventViaIntent(bridgeName, dataObject, context);
    }

    private final void sendErrorCallBack(Context context, String description) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, description);
        PhoenixManager.sendErrorOnSubscribeEvent$default("paytmFetchComsContact", jSONObject, context, false, 8, null);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixComsContactProvider
    public boolean chooseContact(Ni.MY3jR activityRequestResultHandler, String type) {
        Intrinsics.checkNotNullParameter(activityRequestResultHandler, "activityRequestResultHandler");
        if (StringsKt.equals$default(type, "external", false, 2, null)) {
            activityRequestResultHandler.yxejkub(new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI), 1232, "paytmFetchComsContact");
            return true;
        }
        StringsKt.equals$default(type, p497q7.SFMiYa.URL_TYPE_INTERNAL, false, 2, null);
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixComsContactProvider
    public JSONObject fetchComsStatus() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
        jSONObject.put("syncStatus", contactsProvider.getContactSyncStage().name());
        jSONObject.put("local_contact_count", contactsProvider.getLocalContactCount());
        jSONObject.put("enrichment_contact_count", contactsProvider.getEnrichmentContactCount());
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, org.json.JSONObject] */
    @Override // net.one97.paytm.phoenix.provider.PhoenixComsContactProvider
    public JSONObject fetchContactDetails(HashMap<String, Object> dataMap) {
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONObject();
        ZTkvew3 zTkvew3 = new ZTkvew3();
        Object obj = dataMap.get("verticalName");
        ContactsProvider.INSTANCE.getContactByPhoneNumberOnBgThread(getListOfContact(String.valueOf(dataMap.get("phoneNumber"))), new ContactsQueryCallback() { // from class: net.one97.paytm.phoenix.provider.PhoenixComsContactProviderImpl.fetchContactDetails.1
            /* JADX WARN: Type inference failed for: r3v7, types: [T, org.json.JSONObject] */
            @Override // com.paytm.contactsSdk.api.callback.ContactsQueryCallback
            public void onContactsAvailable(List<ContactModel> contacts, ContactsErrorType contactsErrorType) throws JSONException {
                Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
                if (contacts == null || contacts.size() == 0 || contactsErrorType != ContactsErrorType.NO_ERROR) {
                    objectRef.element.put("isSuccess", false);
                    objectRef.element.put("message", "Unable to retrieve contact details}");
                } else {
                    objectRef.element = this.handleFetchContactDetails(contacts, CollectionsKt.emptyList());
                }
            }
        }, zTkvew3.zDWsfFRp(obj instanceof String ? (String) obj : null));
        return (JSONObject) objectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:102:0x0186  */
    /* JADX WARN: Code duplicated, block: B:104:0x018e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0191  */
    /* JADX WARN: Code duplicated, block: B:109:0x019f  */
    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:123:0x01df  */
    /* JADX WARN: Code duplicated, block: B:128:0x021c A[LOOP:0: B:126:0x0216->B:128:0x021c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0244  */
    /* JADX WARN: Code duplicated, block: B:137:0x025b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0276  */
    /* JADX WARN: Code duplicated, block: B:146:0x028f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0294  */
    /* JADX WARN: Code duplicated, block: B:149:0x0297  */
    /* JADX WARN: Code duplicated, block: B:151:0x029d  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0309  */
    /* JADX WARN: Code duplicated, block: B:163:0x030b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x031c  */
    /* JADX WARN: Code duplicated, block: B:169:0x032a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x032c  */
    /* JADX WARN: Code duplicated, block: B:172:0x033a  */
    /* JADX WARN: Code duplicated, block: B:174:0x036e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0372  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:86:0x0152  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:89:0x015f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    /* JADX WARN: Code duplicated, block: B:99:0x0180  */
    /* JADX WARN: Instruction removed from duplicated block: B:151:0x029d, please report this as an issue */
    /* JADX WARN: Type inference failed for: r11v11, types: [T, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.util.ArrayList] */
    @Override // net.one97.paytm.phoenix.provider.PhoenixComsContactProvider
    public void fetchContactsLazily(Context context, HashMap<String, Object> dataMap, PhoenixContactBridgeCallback phoenixContactBridgeCallback) {
        int iDoubleValue;
        int iDoubleValue2;
        long jDoubleValue;
        long jDoubleValue2;
        long j10;
        long jDoubleValue3;
        boolean zBooleanValue;
        ArrayList arrayList;
        Boolean bool;
        WeakReference weakReference;
        Boolean bool2;
        CJRCommonNetworkCall.VerticalId verticalId;
        long j11;
        Boolean bool3;
        List<String> listSplit$default;
        EnrichmentQuery.Builder builder;
        EnrichmentQuery enrichmentQueryBuild;
        ContactsQuery contactsQueryBuild;
        Context context2;
        Context context3;
        Object obj;
        String str;
        ?? arrayList2;
        Iterator it2;
        Object obj2;
        String str2;
        Object obj3;
        Boolean bool4;
        Object obj4;
        Boolean bool5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        Intrinsics.checkNotNullParameter(phoenixContactBridgeCallback, "phoenixContactBridgeCallback");
        WeakReference weakReference2 = new WeakReference(context);
        ArrayList arrayList3 = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        CJRCommonNetworkCall.VerticalId verticalIdZDWsfFRp = CJRCommonNetworkCall.VerticalId.f809H5;
        int iDoubleValue3 = -1;
        if (dataMap.containsKey("offset")) {
            Object obj5 = dataMap.get("offset");
            Double d10 = obj5 instanceof Double ? (Double) obj5 : null;
            if (d10 != null) {
                iDoubleValue = (int) d10.doubleValue();
            } else {
                iDoubleValue = -1;
            }
        } else {
            iDoubleValue = -1;
        }
        if (dataMap.containsKey(CJRConstants.PAGE_SIZE)) {
            Object obj6 = dataMap.get(CJRConstants.PAGE_SIZE);
            Double d11 = obj6 instanceof Double ? (Double) obj6 : null;
            if (d11 != null) {
                iDoubleValue2 = (int) d11.doubleValue();
            } else {
                iDoubleValue2 = -1;
            }
        } else {
            iDoubleValue2 = -1;
        }
        if (dataMap.containsKey("batchSize")) {
            Object obj7 = dataMap.get("batchSize");
            Double d12 = obj7 instanceof Double ? (Double) obj7 : null;
            if (d12 != null) {
                iDoubleValue3 = (int) d12.doubleValue();
            }
        }
        if (dataMap.containsKey("verticalName")) {
            ZTkvew3 zTkvew3 = new ZTkvew3();
            Object obj8 = dataMap.get("verticalName");
            verticalIdZDWsfFRp = zTkvew3.zDWsfFRp(obj8 instanceof String ? (String) obj8 : null);
        }
        if (dataMap.containsKey("and_bit_code")) {
            Object obj9 = dataMap.get("and_bit_code");
            Double d13 = obj9 instanceof Double ? (Double) obj9 : null;
            jDoubleValue = d13 != null ? (long) d13.doubleValue() : -1L;
        } else {
            jDoubleValue = -1;
        }
        if (dataMap.containsKey("or_bit_code")) {
            Object obj10 = dataMap.get("or_bit_code");
            Double d14 = obj10 instanceof Double ? (Double) obj10 : null;
            if (d14 != null) {
                jDoubleValue2 = (long) d14.doubleValue();
            } else {
                jDoubleValue2 = -1;
            }
        } else {
            jDoubleValue2 = -1;
        }
        if (dataMap.containsKey("not_bit_code")) {
            Object obj11 = dataMap.get("not_bit_code");
            Double d15 = obj11 instanceof Double ? (Double) obj11 : null;
            if (d15 != null) {
                j10 = -1;
                jDoubleValue3 = (long) d15.doubleValue();
            } else {
                j10 = -1;
                jDoubleValue3 = -1;
            }
        } else {
            j10 = -1;
            jDoubleValue3 = -1;
        }
        boolean z10 = false;
        if (dataMap.containsKey("isIndianMobileOnly")) {
            Object obj12 = dataMap.get("isIndianMobileOnly");
            Boolean bool6 = obj12 instanceof Boolean ? (Boolean) obj12 : null;
            if (bool6 != null) {
                zBooleanValue = bool6.booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        if (dataMap.containsKey("hasProfilePic")) {
            Object obj13 = dataMap.get("hasProfilePic");
            arrayList = arrayList3;
            Boolean bool7 = obj13 instanceof Boolean ? (Boolean) obj13 : null;
            bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool7, bool)) {
            }
            if (dataMap.containsKey("isFavourites")) {
                obj4 = dataMap.get("isFavourites");
                weakReference = weakReference2;
                if (obj4 instanceof Boolean) {
                    bool5 = (Boolean) obj4;
                } else {
                    bool5 = null;
                }
                bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool5, bool2)) {
                }
                verticalId = verticalIdZDWsfFRp;
                if (dataMap.containsKey("hasWhatsapp")) {
                    obj3 = dataMap.get("hasWhatsapp");
                    j11 = jDoubleValue2;
                    if (obj3 instanceof Boolean) {
                        bool4 = (Boolean) obj3;
                    } else {
                        bool4 = null;
                    }
                    if (bool4 != null) {
                        Object obj14 = dataMap.get("hasWhatsapp");
                        bool3 = obj14 instanceof Boolean ? (Boolean) obj14 : null;
                    }
                    if (dataMap.containsKey("keywords")) {
                        obj2 = dataMap.get("keywords");
                        if (obj2 instanceof String) {
                            str2 = (String) obj2;
                        } else {
                            str2 = null;
                        }
                        if (str2 != null) {
                            listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                        } else {
                            listSplit$default = arrayList;
                        }
                    } else {
                        listSplit$default = arrayList;
                    }
                    if (dataMap.containsKey("keywordsTag")) {
                        obj = dataMap.get("keywordsTag");
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        if (str != null && StringsKt.trim((CharSequence) str).toString().length() > 0) {
                            List listSplit$default2 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                            it2 = listSplit$default2.iterator();
                            while (it2.hasNext()) {
                                Iterator it3 = it2;
                                String lowerCase = ((String) it2.next()).toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                arrayList2.add(lowerCase);
                                it2 = it3;
                            }
                            objectRef.element = arrayList2;
                        }
                    }
                    builder = new EnrichmentQuery.Builder();
                    if (jDoubleValue != j10 && jDoubleValue > 0) {
                        EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                        z10 = true;
                    }
                    if (j11 != j10 && j11 > 0) {
                        EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                        z10 = true;
                    }
                    if (jDoubleValue3 != j10 && jDoubleValue3 > 0) {
                        EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                        z10 = true;
                    }
                    if (z10) {
                        enrichmentQueryBuild = builder.build();
                    } else {
                        enrichmentQueryBuild = null;
                    }
                    if (iDoubleValue3 > 0) {
                        if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                            phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                            return;
                        }
                        context3 = (Context) weakReference.get();
                        if (context3 != null) {
                            if ((context3 instanceof Activity) || !((Activity) context3).isDestroyed()) {
                                fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (iDoubleValue >= 0 && iDoubleValue2 < 0) {
                        phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "batchSize key is not passed or invalid", new JSONObject(), true);
                        return;
                    }
                    if (iDoubleValue2 <= 0) {
                        phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                        return;
                    }
                    if (iDoubleValue < 0) {
                        phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                        return;
                    }
                    contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
                    context2 = (Context) weakReference.get();
                    if (context2 != null) {
                        if ((context2 instanceof Activity) || !((Activity) context2).isDestroyed()) {
                            fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                        }
                        return;
                    }
                }
                j11 = jDoubleValue2;
                if (dataMap.containsKey("keywords")) {
                    obj2 = dataMap.get("keywords");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                    } else {
                        listSplit$default = arrayList;
                    }
                } else {
                    listSplit$default = arrayList;
                }
                if (dataMap.containsKey("keywordsTag")) {
                    obj = dataMap.get("keywordsTag");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        List listSplit$default3 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default3, 10));
                        it2 = listSplit$default3.iterator();
                        while (it2.hasNext()) {
                            Iterator it4 = it2;
                            String lowerCase2 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            arrayList2.add(lowerCase2);
                            it2 = it4;
                        }
                        objectRef.element = arrayList2;
                    }
                }
                builder = new EnrichmentQuery.Builder();
                if (jDoubleValue != j10) {
                    EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (j11 != j10) {
                    EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (jDoubleValue3 != j10) {
                    EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (z10) {
                    enrichmentQueryBuild = builder.build();
                } else {
                    enrichmentQueryBuild = null;
                }
                if (iDoubleValue3 > 0) {
                    if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                        context3 = (Context) weakReference.get();
                        if (context3 != null) {
                            if (context3 instanceof Activity) {
                            }
                            fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                            return;
                        }
                        return;
                    }
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                    return;
                }
                if (iDoubleValue >= 0) {
                }
                if (iDoubleValue2 <= 0) {
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                    return;
                }
                if (iDoubleValue < 0) {
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                    return;
                }
                contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
                context2 = (Context) weakReference.get();
                if (context2 != null) {
                    if (context2 instanceof Activity) {
                    }
                    fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                }
            }
            weakReference = weakReference2;
            bool2 = null;
            verticalId = verticalIdZDWsfFRp;
            if (dataMap.containsKey("hasWhatsapp")) {
                obj3 = dataMap.get("hasWhatsapp");
                j11 = jDoubleValue2;
                if (obj3 instanceof Boolean) {
                    bool4 = (Boolean) obj3;
                } else {
                    bool4 = null;
                }
                if (bool4 != null) {
                    Object obj15 = dataMap.get("hasWhatsapp");
                    if (obj15 instanceof Boolean) {
                    }
                }
                if (dataMap.containsKey("keywords")) {
                    obj2 = dataMap.get("keywords");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                    } else {
                        listSplit$default = arrayList;
                    }
                } else {
                    listSplit$default = arrayList;
                }
                if (dataMap.containsKey("keywordsTag")) {
                    obj = dataMap.get("keywordsTag");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        List listSplit$default4 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default4, 10));
                        it2 = listSplit$default4.iterator();
                        while (it2.hasNext()) {
                            Iterator it5 = it2;
                            String lowerCase3 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            arrayList2.add(lowerCase3);
                            it2 = it5;
                        }
                        objectRef.element = arrayList2;
                    }
                }
                builder = new EnrichmentQuery.Builder();
                if (jDoubleValue != j10) {
                    EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (j11 != j10) {
                    EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (jDoubleValue3 != j10) {
                    EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (z10) {
                    enrichmentQueryBuild = builder.build();
                } else {
                    enrichmentQueryBuild = null;
                }
                if (iDoubleValue3 > 0) {
                    if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                        context3 = (Context) weakReference.get();
                        if (context3 != null) {
                            if (context3 instanceof Activity) {
                            }
                            fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                            return;
                        }
                        return;
                    }
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                    return;
                }
                if (iDoubleValue >= 0) {
                }
                if (iDoubleValue2 <= 0) {
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                    return;
                }
                if (iDoubleValue < 0) {
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                    return;
                }
                contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
                context2 = (Context) weakReference.get();
                if (context2 != null) {
                    if (context2 instanceof Activity) {
                    }
                    fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                }
            }
            j11 = jDoubleValue2;
            if (dataMap.containsKey("keywords")) {
                obj2 = dataMap.get("keywords");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = arrayList;
                }
            } else {
                listSplit$default = arrayList;
            }
            if (dataMap.containsKey("keywordsTag")) {
                obj = dataMap.get("keywordsTag");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str != null) {
                    List listSplit$default5 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default5, 10));
                    it2 = listSplit$default5.iterator();
                    while (it2.hasNext()) {
                        Iterator it6 = it2;
                        String lowerCase4 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        arrayList2.add(lowerCase4);
                        it2 = it6;
                    }
                    objectRef.element = arrayList2;
                }
            }
            builder = new EnrichmentQuery.Builder();
            if (jDoubleValue != j10) {
                EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (j11 != j10) {
                EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (jDoubleValue3 != j10) {
                EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (z10) {
                enrichmentQueryBuild = builder.build();
            } else {
                enrichmentQueryBuild = null;
            }
            if (iDoubleValue3 > 0) {
                if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                    context3 = (Context) weakReference.get();
                    if (context3 != null) {
                        if (context3 instanceof Activity) {
                        }
                        fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                        return;
                    }
                    return;
                }
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                return;
            }
            if (iDoubleValue >= 0) {
            }
            if (iDoubleValue2 <= 0) {
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                return;
            }
            if (iDoubleValue < 0) {
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                return;
            }
            contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
            context2 = (Context) weakReference.get();
            if (context2 != null) {
                if (context2 instanceof Activity) {
                }
                fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
            }
        }
        arrayList = arrayList3;
        bool = null;
        if (dataMap.containsKey("isFavourites")) {
            obj4 = dataMap.get("isFavourites");
            weakReference = weakReference2;
            if (obj4 instanceof Boolean) {
                bool5 = (Boolean) obj4;
            } else {
                bool5 = null;
            }
            bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool5, bool2)) {
            }
            verticalId = verticalIdZDWsfFRp;
            if (dataMap.containsKey("hasWhatsapp")) {
                obj3 = dataMap.get("hasWhatsapp");
                j11 = jDoubleValue2;
                if (obj3 instanceof Boolean) {
                    bool4 = (Boolean) obj3;
                } else {
                    bool4 = null;
                }
                if (bool4 != null) {
                    Object obj16 = dataMap.get("hasWhatsapp");
                    if (obj16 instanceof Boolean) {
                    }
                }
                if (dataMap.containsKey("keywords")) {
                    obj2 = dataMap.get("keywords");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                    } else {
                        listSplit$default = arrayList;
                    }
                } else {
                    listSplit$default = arrayList;
                }
                if (dataMap.containsKey("keywordsTag")) {
                    obj = dataMap.get("keywordsTag");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        List listSplit$default6 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default6, 10));
                        it2 = listSplit$default6.iterator();
                        while (it2.hasNext()) {
                            Iterator it7 = it2;
                            String lowerCase5 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                            arrayList2.add(lowerCase5);
                            it2 = it7;
                        }
                        objectRef.element = arrayList2;
                    }
                }
                builder = new EnrichmentQuery.Builder();
                if (jDoubleValue != j10) {
                    EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (j11 != j10) {
                    EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (jDoubleValue3 != j10) {
                    EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                    z10 = true;
                }
                if (z10) {
                    enrichmentQueryBuild = builder.build();
                } else {
                    enrichmentQueryBuild = null;
                }
                if (iDoubleValue3 > 0) {
                    if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                        context3 = (Context) weakReference.get();
                        if (context3 != null) {
                            if (context3 instanceof Activity) {
                            }
                            fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                            return;
                        }
                        return;
                    }
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                    return;
                }
                if (iDoubleValue >= 0) {
                }
                if (iDoubleValue2 <= 0) {
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                    return;
                }
                if (iDoubleValue < 0) {
                    phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                    return;
                }
                contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
                context2 = (Context) weakReference.get();
                if (context2 != null) {
                    if (context2 instanceof Activity) {
                    }
                    fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                }
            }
            j11 = jDoubleValue2;
            if (dataMap.containsKey("keywords")) {
                obj2 = dataMap.get("keywords");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = arrayList;
                }
            } else {
                listSplit$default = arrayList;
            }
            if (dataMap.containsKey("keywordsTag")) {
                obj = dataMap.get("keywordsTag");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str != null) {
                    List listSplit$default7 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default7, 10));
                    it2 = listSplit$default7.iterator();
                    while (it2.hasNext()) {
                        Iterator it8 = it2;
                        String lowerCase6 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                        arrayList2.add(lowerCase6);
                        it2 = it8;
                    }
                    objectRef.element = arrayList2;
                }
            }
            builder = new EnrichmentQuery.Builder();
            if (jDoubleValue != j10) {
                EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (j11 != j10) {
                EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (jDoubleValue3 != j10) {
                EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (z10) {
                enrichmentQueryBuild = builder.build();
            } else {
                enrichmentQueryBuild = null;
            }
            if (iDoubleValue3 > 0) {
                if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                    context3 = (Context) weakReference.get();
                    if (context3 != null) {
                        if (context3 instanceof Activity) {
                        }
                        fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                        return;
                    }
                    return;
                }
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                return;
            }
            if (iDoubleValue >= 0) {
            }
            if (iDoubleValue2 <= 0) {
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                return;
            }
            if (iDoubleValue < 0) {
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                return;
            }
            contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
            context2 = (Context) weakReference.get();
            if (context2 != null) {
                if (context2 instanceof Activity) {
                }
                fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
            }
        }
        weakReference = weakReference2;
        bool2 = null;
        verticalId = verticalIdZDWsfFRp;
        if (dataMap.containsKey("hasWhatsapp")) {
            obj3 = dataMap.get("hasWhatsapp");
            j11 = jDoubleValue2;
            if (obj3 instanceof Boolean) {
                bool4 = (Boolean) obj3;
            } else {
                bool4 = null;
            }
            if (bool4 != null) {
                Object obj17 = dataMap.get("hasWhatsapp");
                if (obj17 instanceof Boolean) {
                }
            }
            if (dataMap.containsKey("keywords")) {
                obj2 = dataMap.get("keywords");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = arrayList;
                }
            } else {
                listSplit$default = arrayList;
            }
            if (dataMap.containsKey("keywordsTag")) {
                obj = dataMap.get("keywordsTag");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str != null) {
                    List listSplit$default8 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default8, 10));
                    it2 = listSplit$default8.iterator();
                    while (it2.hasNext()) {
                        Iterator it9 = it2;
                        String lowerCase7 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                        arrayList2.add(lowerCase7);
                        it2 = it9;
                    }
                    objectRef.element = arrayList2;
                }
            }
            builder = new EnrichmentQuery.Builder();
            if (jDoubleValue != j10) {
                EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (j11 != j10) {
                EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (jDoubleValue3 != j10) {
                EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
                z10 = true;
            }
            if (z10) {
                enrichmentQueryBuild = builder.build();
            } else {
                enrichmentQueryBuild = null;
            }
            if (iDoubleValue3 > 0) {
                if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                    context3 = (Context) weakReference.get();
                    if (context3 != null) {
                        if (context3 instanceof Activity) {
                        }
                        fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                        return;
                    }
                    return;
                }
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
                return;
            }
            if (iDoubleValue >= 0) {
            }
            if (iDoubleValue2 <= 0) {
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
                return;
            }
            if (iDoubleValue < 0) {
                phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
                return;
            }
            contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
            context2 = (Context) weakReference.get();
            if (context2 != null) {
                if (context2 instanceof Activity) {
                }
                fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
            }
        }
        j11 = jDoubleValue2;
        if (dataMap.containsKey("keywords")) {
            obj2 = dataMap.get("keywords");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str2).toString(), new String[]{","}, false, 0, 6, (Object) null);
            } else {
                listSplit$default = arrayList;
            }
        } else {
            listSplit$default = arrayList;
        }
        if (dataMap.containsKey("keywordsTag")) {
            obj = dataMap.get("keywordsTag");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            if (str != null) {
                List listSplit$default9 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{","}, false, 0, 6, (Object) null);
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default9, 10));
                it2 = listSplit$default9.iterator();
                while (it2.hasNext()) {
                    Iterator it10 = it2;
                    String lowerCase8 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                    arrayList2.add(lowerCase8);
                    it2 = it10;
                }
                objectRef.element = arrayList2;
            }
        }
        builder = new EnrichmentQuery.Builder();
        if (jDoubleValue != j10) {
            EnrichmentQuery.Builder.and$default(builder, jDoubleValue, 0L, 0L, 0L, 14, null);
            z10 = true;
        }
        if (j11 != j10) {
            EnrichmentQuery.Builder.or$default(builder, j11, 0L, 0L, 0L, 14, null);
            z10 = true;
        }
        if (jDoubleValue3 != j10) {
            EnrichmentQuery.Builder.not$default(builder, jDoubleValue3, 0L, 0L, 0L, 14, null);
            z10 = true;
        }
        if (z10) {
            enrichmentQueryBuild = builder.build();
        } else {
            enrichmentQueryBuild = null;
        }
        if (iDoubleValue3 > 0) {
            if (iDoubleValue3 <= getContactBatchSizeFromAppManager()) {
                context3 = (Context) weakReference.get();
                if (context3 != null) {
                    if (context3 instanceof Activity) {
                    }
                    fetchContactsByBatchSize(context3, iDoubleValue3, new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).hasProfilePic(bool).isFavourites(bool2).hasWhatsapp(bool3).keyword(listSplit$default).build(), verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
                    return;
                }
                return;
            }
            phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "Invalid parameter! Please pass batch size equal or less than " + getContactBatchSizeFromAppManager(), new JSONObject(), true);
            return;
        }
        if (iDoubleValue >= 0) {
        }
        if (iDoubleValue2 <= 0) {
            phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "pageSize key is not passed or invalid", new JSONObject(), true);
            return;
        }
        if (iDoubleValue < 0) {
            phoenixContactBridgeCallback.handleError(Fi.AAnYcst.INVALID_PARAM, "offset key is not passed or invalid", new JSONObject(), true);
            return;
        }
        contactsQueryBuild = new ContactsQuery.Builder().offset(iDoubleValue).pageSize(iDoubleValue2).enrichmentQuery(enrichmentQueryBuild).isIndianMobNumOnly(zBooleanValue).isFavourites(bool2).hasProfilePic(bool).hasWhatsapp(bool3).keyword(listSplit$default).build();
        context2 = (Context) weakReference.get();
        if (context2 != null) {
            if (context2 instanceof Activity) {
            }
            fetchContactsByOffsetPageSize(context2, contactsQueryBuild, verticalId, phoenixContactBridgeCallback, (List) objectRef.element);
        }
    }

    public final int getContactBatchSize() {
        String maxContactBatchSize = PaytmH5GtmDataLoader.getInstance().getMaxContactBatchSize("coms_contact_bridge_max_batch");
        return maxContactBatchSize != null ? Integer.parseInt(maxContactBatchSize) : Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN;
    }

    public final int getContactBatchSizeFromAppManager() {
        String maxContactBatchSize = PaytmH5GtmDataLoader.getInstance().getMaxContactBatchSize("coms_contact_bridge_max_batch");
        return maxContactBatchSize != null ? Integer.parseInt(maxContactBatchSize) : Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN;
    }

    public final JSONObject handleFetchContactDetails(List<ContactModel> contacts, List<String> keywordsTagList) throws JSONException {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(keywordsTagList, "keywordsTagList");
        addKeywordTagToContacts(contacts, keywordsTagList);
        new LinkedHashMap();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (ContactModel contactModel : contacts) {
            JSONObject jSONObject2 = new JSONObject();
            if (contactModel.getSanitisedNumber() != null) {
                jSONObject2.put("id", String.valueOf(contactModel.getId()));
                jSONObject2.put("contactName", contactModel.getName());
                jSONObject2.put("phoneNumber", contactModel.getSanitisedNumber());
                if (TextUtils.isEmpty(contactModel.getPhotoUri())) {
                    jSONObject2.put("photoUri", contactModel.getPhotoUri());
                } else {
                    jSONObject2.put("photoUri", "phoenix://assets?url=" + contactModel.getPhotoUri());
                }
                jSONObject2.put("featureJson", String.valueOf(contactModel.getFeatureJson()));
                String[] categoriesId = contactModel.getCategoriesId();
                if (categoriesId != null && categoriesId.length != 0) {
                    jSONObject2.put("categoriesId", EnrichmentUtil.INSTANCE.getGson().toJson(contactModel.getCategoriesId()));
                }
                jSONObject2.put("custId", contactModel.getCustId());
                jSONObject2.put(ContactsConstant.SCORE, contactModel.getScore());
                jSONObject2.put("hasWhatsapp", contactModel.getHasWhatsapp());
                jSONObject2.put("isFavourite", contactModel.getStarred());
                jSONObject2.put("originalPhoneNumber", contactModel.getPhone());
                jSONObject2.put("sanitiseNumber", contactModel.getSanitisedNumber());
                jSONObject2.put("keywordMatch", contactModel.getKeyword());
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("contactDetails", jSONArray);
        return jSONObject;
    }

    public final boolean isAppWhitelisted(String appUniqueId, String whitelisedAIDKey) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(whitelisedAIDKey, "whitelisedAIDKey");
        List<String> whitelistAid = PaytmH5GtmDataLoader.getInstance().getWhitelistAid(whitelisedAIDKey);
        if (whitelistAid != null) {
            return whitelistAid.contains(appUniqueId);
        }
        return false;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixComsContactProvider
    public boolean isWhiteListedForAccess(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        isAppWhitelisted(appUniqueId, "whitelisted_aids_contacts_v2");
        return isAppWhitelisted(appUniqueId, "whitelisted_aids_contacts_v2");
    }

    public final JSONArray handleFetchContactDetailsForBatch(List<ContactModel> contacts, List<String> keywordsTagList) throws JSONException {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(keywordsTagList, "keywordsTagList");
        addKeywordTagToContacts(contacts, keywordsTagList);
        new LinkedHashMap();
        new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (ContactModel contactModel : contacts) {
            JSONObject jSONObject = new JSONObject();
            if (contactModel.getSanitisedNumber() != null) {
                jSONObject.put("id", String.valueOf(contactModel.getId()));
                jSONObject.put("contactName", contactModel.getName());
                jSONObject.put("phoneNumber", contactModel.getSanitisedNumber());
                if (TextUtils.isEmpty(contactModel.getPhotoUri())) {
                    jSONObject.put("photoUri", contactModel.getPhotoUri());
                } else {
                    jSONObject.put("photoUri", "phoenix://assets?url=" + contactModel.getPhotoUri());
                }
                jSONObject.put("featureJson", String.valueOf(contactModel.getFeatureJson()));
                jSONObject.put("custId", contactModel.getCustId());
                jSONObject.put(ContactsConstant.SCORE, contactModel.getScore());
                jSONObject.put("hasWhatsapp", contactModel.getHasWhatsapp());
                jSONObject.put("isFavourite", contactModel.getStarred());
                jSONObject.put("originalPhoneNumber", contactModel.getPhone());
                jSONObject.put("sanitiseNumber", contactModel.getSanitisedNumber());
                jSONObject.put("keywordMatch", contactModel.getKeyword());
                String[] categoriesId = contactModel.getCategoriesId();
                if (categoriesId != null && categoriesId.length != 0) {
                    jSONObject.put(lkIInf.dzXmzvJLOLz, EnrichmentUtil.INSTANCE.getGson().toJson(contactModel.getCategoriesId()));
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }
}
