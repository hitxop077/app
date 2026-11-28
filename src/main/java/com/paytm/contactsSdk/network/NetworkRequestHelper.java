package com.paytm.contactsSdk.network;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.constant.NetworkConstant;
import com.paytm.contactsSdk.models.ContactPhone;
import com.paytm.contactsSdk.models.ContactWithPhones;
import com.paytm.contactsSdk.models.network.DeleteContactRequest;
import com.paytm.contactsSdk.models.network.DeleteContactResponse;
import com.paytm.contactsSdk.models.requests.ContactDetail;
import com.paytm.contactsSdk.models.requests.ContactInfo;
import com.paytm.contactsSdk.models.requests.HealthRequest;
import com.paytm.contactsSdk.models.requests.Phones;
import com.paytm.contactsSdk.models.requests.PostContactRequest;
import com.paytm.contactsSdk.models.requests.ProfileContactRequest;
import com.paytm.contactsSdk.models.responses.ContactNetworkResponse;
import com.paytm.contactsSdk.models.responses.HealthResponse;
import com.paytm.contactsSdk.models.responses.ProfileContactResponse;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.workManager.DeleteSyncWorker;
import com.paytm.contactsSdk.workManager.HealthApiWorker;
import com.paytm.contactsSdk.workManager.UploadNewContactsWorker;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class NetworkRequestHelper {
    public static final Gson gson = new GsonBuilder().create();

    public static CJRCommonNetworkCall addContactsNetworkCall(Context context, PostContactRequest postContactRequest, UploadNewContactsWorker.C24321 responseHandler, String verticalName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(postContactRequest, "postContactRequest");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        HashMap defaultHeader = getDefaultHeader();
        defaultHeader.put("verticalName", verticalName);
        CJRCommonNetworkCallBuilder networkCallBuilder = getNetworkCallBuilder(context, ContactsSdk.INSTANCE.getBaseURL$contacts_sdk_release() + NetworkConstant.URL_ADD_CONTACTS, responseHandler, new ContactNetworkResponse(null, null, 3, null), defaultHeader);
        networkCallBuilder.setType(CJRCommonNetworkCall.MethodType.POST);
        networkCallBuilder.setRequestQueryParamsMap(new HashMap());
        networkCallBuilder.setRequestBody(new GsonBuilder().create().toJson(postContactRequest));
        networkCallBuilder.setDefaultParamsNeeded(false);
        networkCallBuilder.setForceReceiveUiThread(false);
        return networkCallBuilder.build();
    }

    public static void deleteContactsNetworkCall(Context context, DeleteContactRequest deleteContactRequest, DeleteSyncWorker.C24301 responseHandler, String verticalName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deleteContactRequest, "deleteContactRequest");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        String str = ContactsSdk.INSTANCE.getBaseURL$contacts_sdk_release() + NetworkConstant.URL_DELETE_CONTACTS;
        HashMap defaultHeader = getDefaultHeader();
        defaultHeader.put("verticalName", verticalName);
        CJRCommonNetworkCallBuilder networkCallBuilder = getNetworkCallBuilder(context, str, responseHandler, new DeleteContactResponse(null, null, 3, null), defaultHeader);
        networkCallBuilder.setType(CJRCommonNetworkCall.MethodType.POST);
        networkCallBuilder.setRequestQueryParamsMap(new HashMap());
        networkCallBuilder.setRequestBody(gson.toJson(deleteContactRequest));
        networkCallBuilder.setDefaultParamsNeeded(false);
        networkCallBuilder.setForceReceiveUiThread(false);
        networkCallBuilder.build().performNetworkRequest();
    }

    public static HashMap getDefaultHeader() {
        HashMap map = new HashMap();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        map.put("Content-Type", "application/json");
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        map.put("sso-token", contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getSSOToken());
        map.put("timestamp", String.valueOf(System.currentTimeMillis()));
        map.put("requestId", string);
        map.put("appVersion", contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getAppVersion());
        map.put("locale", contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getLocale());
        map.put("network", contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getNetworkType());
        String ip2 = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getIp();
        if (ip2 == null) {
            ip2 = "0.0.0.0";
        }
        map.put(ContactsConstant.IP, ip2);
        map.put(ContactsConstant.LAT_LONG, contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getLanLng());
        map.put(ContactsConstant.OS_TYPE, "android");
        return map;
    }

    public static CJRCommonNetworkCallBuilder getNetworkCallBuilder(Context context, String str, PaytmCommonApiListener paytmCommonApiListener, IJRPaytmDataModel iJRPaytmDataModel, HashMap map) {
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setUrl(str);
        cJRCommonNetworkCallBuilder.setRequestHeaders(map);
        cJRCommonNetworkCallBuilder.setModel(iJRPaytmDataModel);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(paytmCommonApiListener);
        cJRCommonNetworkCallBuilder.setScreenName("UpsSdk");
        cJRCommonNetworkCallBuilder.setRetryCount(0);
        CJRCommonNetworkCallBuilder verticalId = cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.COMS);
        Intrinsics.checkNotNullExpressionValue(verticalId, "with(...)");
        return verticalId;
    }

    public static PostContactRequest getaddContactAPIRequest(Context context, List contactWithPhones) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contactWithPhones, "contactWithPhones");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = contactWithPhones.iterator();
        while (it2.hasNext()) {
            ContactWithPhones contactWithPhones2 = (ContactWithPhones) it2.next();
            ArrayList arrayList2 = new ArrayList();
            String normalizedPhoneNumber$contacts_sdk_release = null;
            for (ContactPhone contactPhone : contactWithPhones2.getPhones()) {
                if (contactPhone.getPhone().length() > 0) {
                    if (contactPhone.isPrimary()) {
                        normalizedPhoneNumber$contacts_sdk_release = ContactUtil.INSTANCE.getNormalizedPhoneNumber$contacts_sdk_release(contactPhone.getPhone());
                    } else {
                        arrayList2.add(ContactUtil.INSTANCE.getNormalizedPhoneNumber$contacts_sdk_release(contactPhone.getPhone()));
                    }
                }
            }
            ContactInfo contactInfo = new ContactInfo(new Phones(normalizedPhoneNumber$contacts_sdk_release, arrayList2), contactWithPhones2.getContact().getStarred(), new ArrayList());
            String strValueOf = String.valueOf(contactWithPhones2.getContact().getId());
            String name = contactWithPhones2.getContact().getName();
            String name2 = contactWithPhones2.getContact().getName();
            boolean z10 = false;
            boolean z11 = contactWithPhones2.getContact().getStarred() == 1;
            String photoUri = contactWithPhones2.getContact().getPhotoUri();
            if (photoUri == null || photoUri.length() == 0) {
                z10 = true;
            }
            arrayList.add(new ContactDetail(strValueOf, name, name2, contactInfo, z11, !z10));
        }
        String strName = ContactsSdk.INSTANCE.getSyncTypeForAddApi$contacts_sdk_release().name();
        String strDhljW = Lx1jI.dhljW(context);
        Intrinsics.checkNotNullExpressionValue(strDhljW, "getDeviceID(...)");
        return new PostContactRequest(strName, strDhljW, ContactsConstant.CONTACT_TYPE_VALUE, arrayList, HealthApiWorker.reSyncForHealth);
    }

    public static CJRCommonNetworkCall healthAPINetworkCall(Context context, HealthRequest healthRequest, HealthApiWorker.C24311 responseHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(healthRequest, "healthRequest");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        CJRCommonNetworkCallBuilder networkCallBuilder = getNetworkCallBuilder(context, ContactsSdk.INSTANCE.getBaseURL$contacts_sdk_release() + NetworkConstant.URL_HEALTH, responseHandler, new HealthResponse(null, null, 3, null), getDefaultHeader());
        networkCallBuilder.setType(CJRCommonNetworkCall.MethodType.POST);
        networkCallBuilder.setRequestQueryParamsMap(new HashMap());
        networkCallBuilder.setRequestBody(new GsonBuilder().create().toJson(healthRequest));
        networkCallBuilder.setDefaultParamsNeeded(false);
        networkCallBuilder.setForceReceiveUiThread(false);
        return networkCallBuilder.build();
    }

    public static CJRCommonNetworkCall profileContactNetworkCall(Context context, ProfileContactRequest profileContactRequest, ContactEnrichmentManager.AnonymousClass1 responseHandler, String verticalName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(profileContactRequest, "profileContactRequest");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        HashMap defaultHeader = getDefaultHeader();
        defaultHeader.put("verticalName", verticalName);
        CJRCommonNetworkCallBuilder networkCallBuilder = getNetworkCallBuilder(context, ContactsSdk.INSTANCE.getBaseURL$contacts_sdk_release() + NetworkConstant.URL_PROFILE_CONTACT, responseHandler, new ProfileContactResponse(null, null, null, 7, null), defaultHeader);
        networkCallBuilder.setType(CJRCommonNetworkCall.MethodType.POST);
        networkCallBuilder.setRequestQueryParamsMap(new HashMap());
        networkCallBuilder.setRequestBody(new GsonBuilder().create().toJson(profileContactRequest));
        networkCallBuilder.setDefaultParamsNeeded(false);
        networkCallBuilder.setForceReceiveUiThread(false);
        defaultHeader.toString();
        return networkCallBuilder.build();
    }
}
