package com.paytm.contactsSdk.api;

import android.app.Application;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactsSDKMetaInfoCallback;
import com.paytm.contactsSdk.api.enumeration.AddApiSyncType;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.api.model.ContactsSDKMetaInfo;
import com.paytm.contactsSdk.api.model.FetchLazilyReq;
import com.paytm.contactsSdk.api.model.MultiQuery;
import com.paytm.contactsSdk.api.model.MultiQueryReq;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.api.query.EnrichmentQuery;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.database.daos.ContactsPhonesDao;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.manager.LocalSyncManager;
import com.paytm.contactsSdk.models.ComsBuilderModel;
import com.paytm.contactsSdk.models.ComsExpressionModel;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.repo.ContactsRepo;
import com.paytm.contactsSdk.repo.ContactsRepo$registerAllContactChangesObserver$1;
import com.paytm.contactsSdk.repo.ContactsRepo$registerAllContactChangesObserver$2;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.workManager.HealthApiWorker;
import com.paytm.contactsSdk.workManager.ServerSyncManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.ups.listener.GetConsentListener;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.LNd998w;
import p497q7.SFMiYa;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010\"\u001a\u00020\rH\u0000¢\u0006\u0004\b!\u0010\u0003J!\u0010'\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b)\u0010\u001bJ\u000f\u0010,\u001a\u00020\rH\u0000¢\u0006\u0004\b+\u0010\u0003J/\u0010/\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010.2\b\b\u0002\u0010-\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b/\u00100J!\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020302012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u000203¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u000203¢\u0006\u0004\b8\u00107J\u001d\u00109\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b9\u0010(J\u000f\u0010;\u001a\u00020:H\u0007¢\u0006\u0004\b;\u0010<J'\u0010?\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010C\u001a\u00020B2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bD\u0010EJ\u0017\u0010I\u001a\u00020\r2\u0006\u0010C\u001a\u00020FH\u0000¢\u0006\u0004\bG\u0010HJ\u0013\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\bJ\u0010KJ+\u0010N\u001a\u00020\r2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bN\u0010OJ+\u0010R\u001a\u00020\r2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bR\u0010OJ\u001d\u0010T\u001a\u00020\r2\u0006\u0010S\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\bT\u0010UJ-\u0010V\u001a\u00020\r2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\bV\u0010OJ+\u0010W\u001a\u00020\r2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bW\u0010OJ\u000f\u0010Y\u001a\u00020\rH\u0000¢\u0006\u0004\bX\u0010\u0003JW\u0010a\u001a\u00020\r2\u0006\u0010[\u001a\u00020Z2\u0006\u0010\\\u001a\u00020\u00182\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010]\u001a\u00020\u00072\u0010\b\u0002\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00042\b\b\u0002\u0010_\u001a\u00020L2\b\b\u0002\u0010`\u001a\u00020LH\u0007¢\u0006\u0004\ba\u0010bJÓ\u0001\u0010a\u001a\u00020\r2\u0006\u0010[\u001a\u00020Z2\"\u0010e\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020=0cj\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020=`d2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010]\u001a\u00020\u00072\u0010\b\u0002\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00042H\b\u0002\u0010h\u001aB\u0012\u0004\u0012\u00020\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010g\u0012\u0006\u0012\u0004\u0018\u00010\u00180f\u0018\u00010cj \u0012\u0004\u0012\u00020\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010g\u0012\u0006\u0012\u0004\u0018\u00010\u00180f\u0018\u0001`d2(\b\u0002\u0010i\u001a\"\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020L\u0018\u00010cj\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020L\u0018\u0001`dH\u0007¢\u0006\u0004\ba\u0010jJ;\u0010m\u001a\u00020\r2\u0006\u0010\f\u001a\u00020k2\u0006\u0010>\u001a\u00020=2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010l\u001a\u00020L2\b\b\u0002\u0010]\u001a\u00020\u0007H\u0007¢\u0006\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\"\u0010u\u001a\u00020L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0016\u0010{\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010}\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R%\u0010\u007f\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b\u007f\u0010|\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0005\b\u0082\u0001\u0010\u0012R(\u0010\u0083\u0001\u001a\u0002038\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u00107\"\u0006\b\u0086\u0001\u0010\u0087\u0001R!\u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R'\u0010\u008a\u0001\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u008a\u0001\u0010|\u001a\u0006\b\u008b\u0001\u0010\u0081\u0001\"\u0005\b\u008c\u0001\u0010\u0012R\u0017\u0010\u008d\u0001\u001a\u00020\u00188\u0006X\u0086T¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/paytm/contactsSdk/api/ContactsProvider;", "", "<init>", "()V", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "contacts", "", "hasErrors", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "errorType", "Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;", "contactsQueryCallback", "", "sendCallback", "(Ljava/util/List;ZLcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;)V", "isSanitiseContact", "checkAndSaveSanitiseContact$contacts_sdk_release", "(Z)V", "checkAndSaveSanitiseContact", "enrichInitialsOfName$contacts_sdk_release", "enrichInitialsOfName", "enrichColorOfName$contacts_sdk_release", "enrichColorOfName", "", "verticalName", "syncContacts$contacts_sdk_release", "(Ljava/lang/String;)V", "syncContacts", "calledAtLaunch", "syncContactsForDelta$contacts_sdk_release", "(Ljava/lang/String;Z)V", "syncContactsForDelta", "reSyncNewUser$contacts_sdk_release", "reSyncNewUser", "Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;", "metaInfoCallback", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "forceSync", "(Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "syncViaContactChange$contacts_sdk_release", "syncViaContactChange", "syncLocally$contacts_sdk_release", "syncLocally", "grouping", "Lkotlinx/coroutines/flow/HicDZW;", "getContactQueryLive", "(ZLcom/paytm/network/CJRCommonNetworkCall$VerticalId;)Lkotlinx/coroutines/flow/HicDZW;", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lcom/paytm/contactsSdk/api/model/Resource;", "", "getAllContactQueryChangesLive", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)Lkotlinx/coroutines/flow/ItX6BnZf;", "getLocalContactCount", "()J", "getEnrichmentContactCount", "registerContactSyncMetaInfoCallback", "Lcom/paytm/contactsSdk/api/enumeration/SyncStage;", "getContactSyncStage", "()Lcom/paytm/contactsSdk/api/enumeration/SyncStage;", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "contactsQuery", "fetchContacts", "(Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;Lcom/paytm/contactsSdk/api/query/ContactsQuery;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "enableContactConsent", "Lnet/one97/paytm/ups/listener/UpdateConsentListener;", "listener", "updateConsent", "(ZLnet/one97/paytm/ups/listener/UpdateConsentListener;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "Lnet/one97/paytm/ups/listener/GetConsentListener;", "getConsent$contacts_sdk_release", "(Lnet/one97/paytm/ups/listener/GetConsentListener;)V", "getConsent", "getAllContactsOnPaytm", "()Ljava/util/List;", "", "ids", "getContactsByIds", "(Ljava/util/List;Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "phoneNumbers", "callback", "getContactsByPhoneNumbers", "contactsErrorType", "sendSpecificContactCallback", "(Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;Ljava/lang/String;)V", "getContactEnrichmentByNumberOnBg", "getContactByPhoneNumberOnBgThread", "resetAllTimestamp$contacts_sdk_release", "resetAllTimestamp", "Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", "contactsMultipleQueryCallback", "jsonString", "isGrouping", "keyword", "offset", CJRConstants.PAGE_SIZE, "fetchContactsWithMultipleQueries", "(Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;ZLjava/util/List;II)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "contactsQueryHashMap", "Lkotlin/Pair;", "", "scoreParametersMap", "pageSizeMap", "(Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;Ljava/util/HashMap;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;ZLjava/util/List;Ljava/util/HashMap;Ljava/util/HashMap;)V", "Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;", "batchSize", "fetchContactsLazily", "(Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;Lcom/paytm/contactsSdk/api/query/ContactsQuery;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;IZ)V", "Lcom/paytm/contactsSdk/repo/ContactsRepo;", "contactsRepo$delegate", "Lkotlin/Lazy;", "getContactsRepo", "()Lcom/paytm/contactsSdk/repo/ContactsRepo;", "contactsRepo", "totalContactsToSync", "I", "getTotalContactsToSync$contacts_sdk_release", "()I", "setTotalContactsToSync$contacts_sdk_release", "(I)V", "isFirstAllContactRegister", "Z", "specificNumberCallback", "Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;", "callbackAfterSync", "getCallbackAfterSync$contacts_sdk_release", "()Z", "setCallbackAfterSync$contacts_sdk_release", "deltaSyncStartTimestamp", "J", "getDeltaSyncStartTimestamp$contacts_sdk_release", "setDeltaSyncStartTimestamp$contacts_sdk_release", "(J)V", "specificPhoneNumber", "Ljava/util/List;", "isContactObserverChanges", "isContactObserverChanges$contacts_sdk_release", "setContactObserverChanges$contacts_sdk_release", RkpDetection.RKP_TAG, "Ljava/lang/String;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsProvider {
    public static final String TAG = "ContactsProvider";
    private static boolean callbackAfterSync;
    private static long deltaSyncStartTimestamp;
    private static boolean isContactObserverChanges;
    private static boolean isFirstAllContactRegister;
    private static ContactsQueryCallback specificNumberCallback;
    private static List<String> specificPhoneNumber;
    private static int totalContactsToSync;
    public static final ContactsProvider INSTANCE = new ContactsProvider();

    /* JADX INFO: renamed from: contactsRepo$delegate, reason: from kotlin metadata */
    private static final Lazy contactsRepo = LazyKt.lazy(new Function0<ContactsRepo>() { // from class: com.paytm.contactsSdk.api.ContactsProvider$contactsRepo$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContactsRepo invoke() {
            return new ContactsRepo();
        }
    });

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$1", f = "ContactsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Application applicationContext = ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext();
                Intrinsics.checkNotNullParameter(applicationContext, fsCaRAQgJwKsm.CkO);
                if (!DatabaseManager.initDone) {
                    DatabaseManager.initDone = true;
                    DatabaseManager.database = ContactsDatabase.Companion.getInstance(applicationContext);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1", f = "ContactsProvider.kt", i = {}, l = {398, 400}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24221 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContactsQuery $contactsQuery;
        final /* synthetic */ ContactsQueryCallback $contactsQueryCallback;
        final /* synthetic */ long $startTime;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$1", f = "ContactsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C11681 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<ContactModel> $contacts;
            final /* synthetic */ ContactsQueryCallback $contactsQueryCallback;
            final /* synthetic */ long $startTime;
            final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11681(List<ContactModel> list, ContactsQueryCallback contactsQueryCallback, CJRCommonNetworkCall.VerticalId verticalId, long j10, Continuation<? super C11681> continuation) {
                super(2, continuation);
                this.$contacts = list;
                this.$contactsQueryCallback = contactsQueryCallback;
                this.$verticalId = verticalId;
                this.$startTime = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C11681(this.$contacts, this.$contactsQueryCallback, this.$verticalId, this.$startTime, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ContactsProvider.INSTANCE.sendCallback(this.$contacts, false, ContactsErrorType.NO_ERROR, this.$contactsQueryCallback);
                ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), String.valueOf(System.currentTimeMillis() - this.$startTime), ContactsConstant.FETCH_CONTACT_CALLED_TIME_TAKEN, "NO_ERROR", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - this.$startTime, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C11681) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24221(ContactsQuery contactsQuery, CJRCommonNetworkCall.VerticalId verticalId, ContactsQueryCallback contactsQueryCallback, long j10, Continuation<? super C24221> continuation) {
            super(2, continuation);
            this.$contactsQuery = contactsQuery;
            this.$verticalId = verticalId;
            this.$contactsQueryCallback = contactsQueryCallback;
            this.$startTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24221 c24221 = new C24221(this.$contactsQuery, this.$verticalId, this.$contactsQueryCallback, this.$startTime, continuation);
            c24221.L$0 = obj;
            return c24221;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r13, r5, r12) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r13)
                goto L6e
            L12:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1a:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L3f
            L1e:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                r4 = r13
                kotlinx.coroutines.QLaNltKD r4 = (kotlinx.coroutines.QLaNltKD) r4
                com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$autoSync$1 r7 = new com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$autoSync$1
                com.paytm.network.CJRCommonNetworkCall$VerticalId r13 = r12.$verticalId
                r1 = 0
                r7.<init>(r13, r1)
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                kotlinx.coroutines.ZTkvew3 r13 = kotlinx.coroutines.HicDZW.aXYSYCVY(r4, r5, r6, r7, r8, r9)
                r12.label = r3
                java.lang.Object r13 = r13.rjljd6i(r12)
                if (r13 != r0) goto L3f
                goto L6d
            L3f:
                com.paytm.contactsSdk.api.ContactsProvider r13 = com.paytm.contactsSdk.api.ContactsProvider.INSTANCE
                com.paytm.contactsSdk.repo.ContactsRepo r13 = com.paytm.contactsSdk.api.ContactsProvider.access$getContactsRepo(r13)
                com.paytm.contactsSdk.api.query.ContactsQuery r1 = r12.$contactsQuery
                com.paytm.network.CJRCommonNetworkCall$VerticalId r4 = r12.$verticalId
                java.lang.String r4 = r4.name()
                r13.getClass()
                r13 = 0
                java.util.List r6 = com.paytm.contactsSdk.repo.ContactsRepo.getContacts$contacts_sdk_release(r1, r3, r13, r4)
                kotlinx.coroutines.MNBnd r13 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$1 r5 = new com.paytm.contactsSdk.api.ContactsProvider$fetchContacts$1$1
                com.paytm.contactsSdk.api.callback.ContactsQueryCallback r7 = r12.$contactsQueryCallback
                com.paytm.network.CJRCommonNetworkCall$VerticalId r8 = r12.$verticalId
                long r9 = r12.$startTime
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r11)
                r12.label = r2
                java.lang.Object r13 = kotlinx.coroutines.HicDZW.dUI84(r13, r5, r12)
                if (r13 != r0) goto L6e
            L6d:
                return r0
            L6e:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.contactsSdk.api.ContactsProvider.C24221.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24221) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$forceSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$forceSync$1", f = "ContactsProvider.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24231 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24231(CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super C24231> continuation) {
            super(2, continuation);
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C24231 c24231 = new C24231(this.$verticalId, continuation);
            c24231.L$0 = obj;
            return c24231;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY((QLaNltKD) this.L$0, null, null, new ContactsProvider$forceSync$1$resyncTask$1(null), 3, null);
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
            ContactsProvider.INSTANCE.syncContacts$contacts_sdk_release(this.$verticalId.name());
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), String.valueOf(System.currentTimeMillis()), ContactsConstant.FORCE_SYNC_CALLED, null, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24231) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$getContactsByIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$getContactsByIds$1", f = "ContactsProvider.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24241 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContactsQueryCallback $contactsQueryCallback;
        final /* synthetic */ List<Integer> $ids;
        final /* synthetic */ long $startTime;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$getContactsByIds$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$getContactsByIds$1$2", f = "ContactsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ ArrayList<ContactModel> $contacts;
            final /* synthetic */ ContactsQueryCallback $contactsQueryCallback;
            final /* synthetic */ long $startTime;
            final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ContactsQueryCallback contactsQueryCallback, ArrayList<ContactModel> arrayList, CJRCommonNetworkCall.VerticalId verticalId, long j10, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$contactsQueryCallback = contactsQueryCallback;
                this.$contacts = arrayList;
                this.$verticalId = verticalId;
                this.$startTime = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$contactsQueryCallback, this.$contacts, this.$verticalId, this.$startTime, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$contactsQueryCallback.onContactsAvailable(this.$contacts, ContactsErrorType.NO_ERROR);
                ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), String.valueOf(System.currentTimeMillis() - this.$startTime), ContactsConstant.GET_CONTACTS_BY_ID_CALLED, "NO_ERROR", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - this.$startTime, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24241(List<Integer> list, ContactsQueryCallback contactsQueryCallback, CJRCommonNetworkCall.VerticalId verticalId, long j10, Continuation<? super C24241> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.$contactsQueryCallback = contactsQueryCallback;
            this.$verticalId = verticalId;
            this.$startTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24241(this.$ids, this.$contactsQueryCallback, this.$verticalId, this.$startTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                for (List list : CollectionsKt.chunked(this.$ids, 900)) {
                    ContactsDatabase contactsDatabase = DatabaseManager.database;
                    if (contactsDatabase == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase = null;
                    }
                    arrayList.addAll(contactsDatabase.contactsDao().getContacts(list));
                }
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$contactsQueryCallback, arrayList, this.$verticalId, this.$startTime, null);
                this.label = 1;
                if (HicDZW.dUI84(mNBndELbhX59K, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24241) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$getContactsByPhoneNumbers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$getContactsByPhoneNumbers$1", f = "ContactsProvider.kt", i = {}, l = {554}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24251 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContactsQueryCallback $callback;
        final /* synthetic */ List<String> $phoneNumbers;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$getContactsByPhoneNumbers$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$getContactsByPhoneNumbers$1$2", f = "ContactsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ ContactsQueryCallback $callback;
            final /* synthetic */ ArrayList<ContactModel> $contacts;
            final /* synthetic */ long $startTime;
            final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ContactsQueryCallback contactsQueryCallback, ArrayList<ContactModel> arrayList, CJRCommonNetworkCall.VerticalId verticalId, long j10, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callback = contactsQueryCallback;
                this.$contacts = arrayList;
                this.$verticalId = verticalId;
                this.$startTime = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callback, this.$contacts, this.$verticalId, this.$startTime, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.onContactsAvailable(this.$contacts, ContactsErrorType.NO_ERROR);
                ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), String.valueOf(System.currentTimeMillis() - this.$startTime), ContactsConstant.GET_CONTACTS_BY_PHONE_NUMBER_CALLED, "NO_ERROR", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - this.$startTime, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24251(CJRCommonNetworkCall.VerticalId verticalId, List<String> list, ContactsQueryCallback contactsQueryCallback, Continuation<? super C24251> continuation) {
            super(2, continuation);
            this.$verticalId = verticalId;
            this.$phoneNumbers = list;
            this.$callback = contactsQueryCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24251(this.$verticalId, this.$phoneNumbers, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
                if (contactsProviderHelper.getLocalContactCount$contacts_sdk_release() <= 0) {
                    contactsProviderHelper.syncContactsLocal$contacts_sdk_release();
                }
                if (contactsProviderHelper.getEnrichmentContactCount$contacts_sdk_release() <= 0) {
                    ContactsProviderHelper.syncContactsRemote$contacts_sdk_release$default(contactsProviderHelper, this.$verticalId.name(), null, 2, null);
                }
                for (List<String> list : CollectionsKt.chunked(this.$phoneNumbers, 900)) {
                    ContactsDatabase contactsDatabase = DatabaseManager.database;
                    if (contactsDatabase == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase = null;
                    }
                    arrayList.addAll(contactsDatabase.contactsDao().getContactsByPhoneNumbers(ContactsProviderHelper.INSTANCE.getContactByPhoneNumberQuery$contacts_sdk_release(list)));
                }
                System.currentTimeMillis();
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callback, arrayList, this.$verticalId, jCurrentTimeMillis, null);
                this.label = 1;
                if (HicDZW.dUI84(mNBndELbhX59K, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24251) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$registerContactSyncMetaInfoCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$registerContactSyncMetaInfoCallback$1", f = "ContactsProvider.kt", i = {}, l = {SFMiYa.PLACE_AUTOCOMPLETE_REQUEST_CODE_DROPPING}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24261 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProvider$registerContactSyncMetaInfoCallback$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$registerContactSyncMetaInfoCallback$1$1", f = "ContactsProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C11691 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            int label;

            public C11691(Continuation<? super C11691> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C11691(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
                ContactsSDKMetaInfoCallback syncCallback$contacts_sdk_release = contactsProviderHelper.getSyncCallback$contacts_sdk_release();
                if (syncCallback$contacts_sdk_release != null) {
                    ContactsSDKMetaInfo contactSDKMetaInfo$contacts_sdk_release = contactsProviderHelper.getContactSDKMetaInfo$contacts_sdk_release();
                    Intrinsics.checkNotNull(contactSDKMetaInfo$contacts_sdk_release);
                    syncCallback$contacts_sdk_release.onMetaInfoAvailable(contactSDKMetaInfo$contacts_sdk_release);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C11691) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C24261(Continuation<? super C24261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24261(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
                if (contactsProviderHelper.getContactSDKMetaInfo$contacts_sdk_release() == null) {
                    contactsProviderHelper.setContactSDKMetaInfo$contacts_sdk_release(new ContactsSDKMetaInfo(ContactsConsent.INSTANCE.checkLocalConsent(), SyncStage.NONE, 0.0d, 0));
                }
                MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
                C11691 c11691 = new C11691(null);
                this.label = 1;
                if (HicDZW.dUI84(mNBndELbhX59K, c11691, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24261) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new AnonymousClass1(null), 2, null);
    }

    private ContactsProvider() {
    }

    public static /* synthetic */ void fetchContactsLazily$default(ContactsProvider contactsProvider, ContactLazilyQueryCallback contactLazilyQueryCallback, ContactsQuery contactsQuery, CJRCommonNetworkCall.VerticalId verticalId, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        contactsProvider.fetchContactsLazily(contactLazilyQueryCallback, contactsQuery, verticalId, i10, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchContactsWithMultipleQueries$default(ContactsProvider contactsProvider, ContactWithMultipleQueryCallback contactWithMultipleQueryCallback, String str, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List list, int i10, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            z10 = false;
        }
        if ((i12 & 16) != 0) {
            list = null;
        }
        if ((i12 & 32) != 0) {
            i10 = 0;
        }
        if ((i12 & 64) != 0) {
            i11 = 0;
        }
        contactsProvider.fetchContactsWithMultipleQueries(contactWithMultipleQueryCallback, str, verticalId, z10, (List<String>) list, i10, i11);
    }

    public static /* synthetic */ kotlinx.coroutines.flow.HicDZW getContactQueryLive$default(ContactsProvider contactsProvider, boolean z10, CJRCommonNetworkCall.VerticalId verticalId, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return contactsProvider.getContactQueryLive(z10, verticalId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContactsRepo getContactsRepo() {
        return (ContactsRepo) contactsRepo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendCallback(List<ContactModel> contacts, boolean hasErrors, ContactsErrorType errorType, ContactsQueryCallback contactsQueryCallback) {
        if (hasErrors) {
            contactsQueryCallback.onContactsAvailable(null, errorType);
        } else {
            contactsQueryCallback.onContactsAvailable(contacts, ContactsErrorType.NO_ERROR);
        }
    }

    public static /* synthetic */ void syncContactsForDelta$contacts_sdk_release$default(ContactsProvider contactsProvider, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        contactsProvider.syncContactsForDelta$contacts_sdk_release(str, z10);
    }

    public final void checkAndSaveSanitiseContact$contacts_sdk_release(boolean isSanitiseContact) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isSanitiseContact) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null)), Q5YIo.aXYSYCVY(), null, new ContactsProvider$checkAndSaveSanitiseContact$1(jCurrentTimeMillis, null), 2, null);
        }
    }

    public final void enrichColorOfName$contacts_sdk_release() {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ContactsProvider$enrichColorOfName$1(null), 3, null);
    }

    public final void enrichInitialsOfName$contacts_sdk_release() {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ContactsProvider$enrichInitialsOfName$1(null), 3, null);
    }

    @Deprecated(message = "Please use fetchContactsLazily() method instead")
    public final void fetchContacts(ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!ContactsSdk.INSTANCE.isLoggedIn()) {
            contactsQueryCallback.onContactsAvailable(null, ContactsErrorType.NOT_LOGGED_IN);
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(jCurrentTimeMillis), ContactsConstant.FETCH_CONTACT_CALLED_START_TIME, "NOT_LOGGED_IN", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        if (contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, new C24221(contactsQuery, verticalId, contactsQueryCallback, jCurrentTimeMillis, null), 3, null);
        } else {
            contactsQueryCallback.onContactsAvailable(null, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED);
            contactUtil.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(jCurrentTimeMillis), ContactsConstant.FETCH_CONTACT_CALLED_START_TIME, "CONTACT_PERMISSION_NOT_GRANTED", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
        }
    }

    public final void fetchContactsLazily(ContactLazilyQueryCallback contactsQueryCallback, ContactsQuery contactsQuery, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsLazily$default(this, contactsQueryCallback, contactsQuery, verticalId, 0, false, 24, null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, String jsonString, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, jsonString, verticalId, false, (List) null, 0, 0, 120, (Object) null);
    }

    @Deprecated(message = "This method will be removed in future, since there is no use case for force syncing contacts")
    public final void forceSync(ContactsSDKMetaInfoCallback metaInfoCallback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (metaInfoCallback != null) {
            ContactsProviderHelper.INSTANCE.setSyncCallback$contacts_sdk_release(metaInfoCallback);
        }
        ContactsSdk.INSTANCE.registerContactObserver$contacts_sdk_release();
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new C24231(verticalId, null), 2, null);
    }

    public final ItX6BnZf getAllContactQueryChangesLive(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        ContactsRepo contactsRepo2 = getContactsRepo();
        contactsRepo2.getClass();
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return contactsRepo2.mutableStateFlow;
    }

    public final List<ContactModel> getAllContactsOnPaytm() {
        ContactsQuery contactsQuery = new ContactsQuery.Builder().isIndianMobNumOnly(true).enrichmentQuery(EnrichmentQuery.Builder.and$default(new EnrichmentQuery.Builder(), 1L, 0L, 0L, 0L, 14, null).build()).build();
        ContactsDatabase contactsDatabase = null;
        FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter("COMS", "verticalName");
        ContactsDatabase contactsDatabase2 = DatabaseManager.database;
        if (contactsDatabase2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
        } else {
            contactsDatabase = contactsDatabase2;
        }
        return contactsDatabase.contactsDao().getContactWithEnrichmentData(contactsQuery.getQuery(true, false, "COMS"));
    }

    public final boolean getCallbackAfterSync$contacts_sdk_release() {
        return callbackAfterSync;
    }

    public final void getConsent$contacts_sdk_release(GetConsentListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        UpsConsentRepository.INSTANCE.getConsent(ContactsConstant.INSTANCE.getGET_CONTACT_CONSENT_KEY_LIST(), listener);
    }

    public final synchronized void getContactByPhoneNumberOnBgThread(List<String> phoneNumbers, ContactsQueryCallback callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (!contactsSdk.isLoggedIn()) {
            callback.onContactsAvailable(null, ContactsErrorType.NOT_LOGGED_IN);
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(jCurrentTimeMillis), ContactsConstant.GET_CONTACTS_BY_PHONE_NUMBER_ON_BG_START_TIME, "NOT_LOGGED_IN", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        if (!contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
            callback.onContactsAvailable(null, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED);
            contactUtil.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(jCurrentTimeMillis), ContactsConstant.GET_CONTACTS_BY_PHONE_NUMBER_ON_BG_START_TIME, "CONTACT_PERMISSION_NOT_GRANTED", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
        if (contactsProviderHelper.getLocalContactCount$contacts_sdk_release() <= 0) {
            contactsProviderHelper.syncContactsLocal$contacts_sdk_release();
        }
        if (contactsProviderHelper.getEnrichmentContactCount$contacts_sdk_release() <= 0 && !contactsSdk.isSyncInProgress$contacts_sdk_release()) {
            ContactsProviderHelper.syncContactsRemote$contacts_sdk_release$default(contactsProviderHelper, verticalId.name(), null, 2, null);
        }
        for (List<String> list : CollectionsKt.chunked(phoneNumbers, 900)) {
            ContactsDatabase contactsDatabase = DatabaseManager.database;
            if (contactsDatabase == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase = null;
            }
            arrayList.addAll(contactsDatabase.contactsDao().getContactsByPhoneNumbers(ContactsProviderHelper.INSTANCE.getContactByPhoneNumberQuery$contacts_sdk_release(list)));
        }
        System.currentTimeMillis();
        callback.onContactsAvailable(arrayList, ContactsErrorType.NO_ERROR);
        ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), ContactsConstant.GET_CONTACTS_BY_PHONE_NUMBER_ON_BG_CALLED, "NO_ERROR", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - jCurrentTimeMillis, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use getContactsLazily() or getContactsForMultipleQueries()")
    public final void getContactEnrichmentByNumberOnBg(List<String> phoneNumbers, ContactsQueryCallback callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        specificPhoneNumber = phoneNumbers;
        specificNumberCallback = callback;
        if (!ContactsSdk.INSTANCE.isLoggedIn()) {
            callback.onContactsAvailable(null, ContactsErrorType.NOT_LOGGED_IN);
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis()), ContactsConstant.GET_ENRICHMENT_BY_NUMBER_ON_BG_CALLED, "NOT_LOGGED_IN", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        if (!contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
            callback.onContactsAvailable(null, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED);
            contactUtil.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis()), ContactsConstant.GET_ENRICHMENT_BY_NUMBER_ON_BG_CALLED, "CONTACT_PERMISSION_NOT_GRANTED", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        reSyncNewUser$contacts_sdk_release();
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContactsProviderHelper.INSTANCE.syncContactsLocal$contacts_sdk_release();
        for (List list : CollectionsKt.chunked(phoneNumbers, 900)) {
            ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
            if (contactsProviderHelper.getLocalContactCount$contacts_sdk_release() >= 0 || contactsProviderHelper.getEnrichmentContactCount$contacts_sdk_release() <= 0) {
                ServerSyncManager.syncContactsAsync(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), verticalId.name(), list, QueryType.GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG);
            }
        }
        System.currentTimeMillis();
        callback.onContactsAvailable(arrayList, ContactsErrorType.NO_ERROR);
        ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), ContactsConstant.GET_ENRICHMENT_BY_NUMBER_ON_BG_CALLED, "NO_ERROR", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - jCurrentTimeMillis, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
    }

    public final kotlinx.coroutines.flow.HicDZW getContactQueryLive(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return getContactQueryLive$default(this, false, verticalId, 1, null);
    }

    public final SyncStage getContactSyncStage() {
        ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
        if (contactsProviderHelper.getEnrichmentContactCount$contacts_sdk_release() > 0) {
            return SyncStage.ENRICHMENT_SYNC;
        }
        return contactsProviderHelper.getLocalContactCount$contacts_sdk_release() > 0 ? SyncStage.LOCAL_SYNC : SyncStage.NONE;
    }

    public final void getContactsByIds(List<Integer> ids, ContactsQueryCallback contactsQueryCallback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!ContactsSdk.INSTANCE.isLoggedIn()) {
            contactsQueryCallback.onContactsAvailable(null, ContactsErrorType.NOT_LOGGED_IN);
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), ContactsConstant.GET_CONTACTS_BY_ID_CALLED, "NOT_LOGGED_IN", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - jCurrentTimeMillis, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        if (contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new C24241(ids, contactsQueryCallback, verticalId, jCurrentTimeMillis, null), 2, null);
        } else {
            contactsQueryCallback.onContactsAvailable(null, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED);
            contactUtil.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), ContactsConstant.GET_CONTACTS_BY_ID_CALLED, "CONTACT_PERMISSION_NOT_GRANTED", null, (480 & 32) != 0 ? 0L : System.currentTimeMillis() - jCurrentTimeMillis, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
        }
    }

    public final void getContactsByPhoneNumbers(List<String> phoneNumbers, ContactsQueryCallback callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (!ContactsSdk.INSTANCE.isLoggedIn()) {
            callback.onContactsAvailable(null, ContactsErrorType.NOT_LOGGED_IN);
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis()), ContactsConstant.GET_CONTACTS_BY_PHONE_NUMBER_CALLED, "NOT_LOGGED_IN", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            return;
        }
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        if (contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new C24251(verticalId, phoneNumbers, callback, null), 2, null);
        } else {
            contactUtil.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), String.valueOf(System.currentTimeMillis()), ContactsConstant.GET_CONTACTS_BY_PHONE_NUMBER_CALLED, "CONTACT_PERMISSION_NOT_GRANTED", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
            callback.onContactsAvailable(null, ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED);
        }
    }

    public final long getDeltaSyncStartTimestamp$contacts_sdk_release() {
        return deltaSyncStartTimestamp;
    }

    public final long getEnrichmentContactCount() {
        return ContactsProviderHelper.INSTANCE.getEnrichmentContactCount$contacts_sdk_release();
    }

    public final long getLocalContactCount() {
        return ContactsProviderHelper.INSTANCE.getLocalContactCount$contacts_sdk_release();
    }

    public final int getTotalContactsToSync$contacts_sdk_release() {
        return totalContactsToSync;
    }

    public final boolean isContactObserverChanges$contacts_sdk_release() {
        return isContactObserverChanges;
    }

    public final void reSyncNewUser$contacts_sdk_release() {
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (contactsSdk.isLoggedIn()) {
            ContactsRepo contactsRepo2 = getContactsRepo();
            Application context = contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext();
            contactsRepo2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            String strGOqrBax = LNd998w.gOqrBax(context);
            ContactPrefUtils contactPrefUtils = ContactPrefUtils.INSTANCE;
            String oldUserID = contactPrefUtils.getOldUserID(context);
            if (oldUserID == null || StringsKt.isBlank(oldUserID) || Intrinsics.areEqual(contactPrefUtils.getOldUserID(context), strGOqrBax)) {
                contactPrefUtils.setReSync(context, false);
            } else {
                contactPrefUtils.setReSync(context, true);
                contactPrefUtils.setSyncStatus(context, false);
                HealthApiWorker.reSyncForHealth = true;
                contactsSdk.setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType.FIRST_SYNC);
                contactsSdk.setReSyncForNewUser$contacts_sdk_release(true);
            }
            contactPrefUtils.setOldUserID(context, strGOqrBax);
        }
    }

    public final void registerContactSyncMetaInfoCallback(ContactsSDKMetaInfoCallback metaInfoCallback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(metaInfoCallback, "metaInfoCallback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        ContactsProviderHelper.INSTANCE.setSyncCallback$contacts_sdk_release(metaInfoCallback);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C24261(null), 3, null);
    }

    public final void resetAllTimestamp$contacts_sdk_release() {
        ContactPrefUtils.INSTANCE.resetAllTimestamps$contacts_sdk_release(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext());
    }

    public final void sendSpecificContactCallback(ContactsErrorType contactsErrorType, String verticalName) {
        List<List<String>> listChunked;
        Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ArrayList arrayList = new ArrayList();
        List<String> list = specificPhoneNumber;
        if (list != null && (listChunked = CollectionsKt.chunked(list, 900)) != null) {
            for (List<String> list2 : listChunked) {
                ContactsDatabase contactsDatabase = DatabaseManager.database;
                if (contactsDatabase == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                    contactsDatabase = null;
                }
                arrayList.addAll(contactsDatabase.contactsDao().getContactsByPhoneNumbers(ContactsProviderHelper.INSTANCE.getContactByPhoneNumberQuery$contacts_sdk_release(list2)));
            }
        }
        ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalName, String.valueOf(System.currentTimeMillis()), ContactsConstant.GET_ENRICHMENT_BY_NUMBER_ON_BG_CALLED, "NO_ERROR", null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
        ContactsQueryCallback contactsQueryCallback = specificNumberCallback;
        if (contactsQueryCallback != null) {
            contactsQueryCallback.onContactsAvailable(arrayList, contactsErrorType);
        }
    }

    public final void setCallbackAfterSync$contacts_sdk_release(boolean z10) {
        callbackAfterSync = z10;
    }

    public final void setContactObserverChanges$contacts_sdk_release(boolean z10) {
        isContactObserverChanges = z10;
    }

    public final void setDeltaSyncStartTimestamp$contacts_sdk_release(long j10) {
        deltaSyncStartTimestamp = j10;
    }

    public final void setTotalContactsToSync$contacts_sdk_release(int i10) {
        totalContactsToSync = i10;
    }

    public final void syncContacts$contacts_sdk_release(String verticalName) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (contactsSdk.updateSyncInProgress$contacts_sdk_release()) {
            if (ContactUtil.INSTANCE.hasReadContactsPermission$contacts_sdk_release()) {
                LocalSyncManager.localDbSync(false);
                ServerSyncManager.syncContactsAsync$default(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), verticalName, QueryType.SYNC_VIA_HEALTH_OR_START, 4);
            }
            contactsSdk.resetSyncInProgress$contacts_sdk_release();
        }
    }

    public final void syncContactsForDelta$contacts_sdk_release(String verticalName, boolean calledAtLaunch) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (contactsSdk.updateSyncInProgress$contacts_sdk_release()) {
            ContactUtil contactUtil = ContactUtil.INSTANCE;
            if (contactUtil.hasReadContactsPermission$contacts_sdk_release()) {
                if (ContactPrefUtils.INSTANCE.getLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext()) <= 0 || contactsSdk.getReSyncForNewUser$contacts_sdk_release()) {
                    contactsSdk.setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType.FIRST_SYNC);
                } else {
                    contactsSdk.setSyncTypeForAddApi$contacts_sdk_release(AddApiSyncType.DELTA_SYNC);
                }
                contactsSdk.setReSyncForNewUser$contacts_sdk_release(false);
                LocalSyncManager.localDbSync(true);
                getContactsRepo().getClass();
                ContactsDatabase contactsDatabase = DatabaseManager.database;
                if (contactsDatabase == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                    contactsDatabase = null;
                }
                ContactsPhonesDao contactsPhonesDao = contactsDatabase.contactsPhonesDao();
                Contact.SyncType syncType = Contact.SyncType.SYNC_ADD_UPDATE;
                if (((int) contactsPhonesDao.getContactsCountWithSyncType(syncType.ordinal())) != 0) {
                    getContactsRepo().getClass();
                    ContactsDatabase contactsDatabase2 = DatabaseManager.database;
                    if (contactsDatabase2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase2 = null;
                    }
                    contactsDatabase2.contactsPhonesDao().getContactsCountWithSyncType(syncType.ordinal());
                    if (!isFirstAllContactRegister && !calledAtLaunch) {
                        isFirstAllContactRegister = true;
                        ContactsRepo contactsRepo2 = getContactsRepo();
                        contactsRepo2.getClass();
                        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
                        ContactsQuery contactsQueryBuild = new ContactsQuery.Builder().enrichmentQuery(new EnrichmentQuery.Builder().build()).build();
                        ContactsDatabase contactsDatabase3 = DatabaseManager.database;
                        if (contactsDatabase3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("database");
                            contactsDatabase3 = null;
                        }
                        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.dUI84(kotlinx.coroutines.flow.Lx1jI.rJCQt16(contactsDatabase3.contactsDao().subscribeAllContactWithEnrichmentData(contactsQueryBuild.getQuery(true, false, verticalName))), new ContactsRepo$registerAllContactChangesObserver$1(contactsRepo2, null)), new ContactsRepo$registerAllContactChangesObserver$2(contactsRepo2, null)), OhhnIqrf.njNibPNp);
                    }
                    deltaSyncStartTimestamp = System.currentTimeMillis();
                    contactUtil.sendHawkEyeModel$contacts_sdk_release(verticalName, String.valueOf(System.currentTimeMillis()), ContactsConstant.SYNC_CONTACT_FOR_DELTA, ContactsConstant.REMOTE_SYNC_CALLED, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                    isContactObserverChanges = true;
                    ServerSyncManager.syncContactsAsync$default(contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), verticalName, QueryType.DELTA_SYNC, 4);
                }
            }
            contactsSdk.resetSyncInProgress$contacts_sdk_release();
        }
    }

    public final void syncLocally$contacts_sdk_release() {
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ContactsProvider$syncLocally$1(null), 3, null);
    }

    public final void syncViaContactChange$contacts_sdk_release(String verticalName) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new ContactsProvider$syncViaContactChange$1(verticalName, null), 2, null);
    }

    public final void updateConsent(boolean enableContactConsent, UpdateConsentListener listener, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        UpsConsentRepository.INSTANCE.updateConsent(ContactsConstant.CONTACTS_CONSENT_KEY, enableContactConsent, listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchContactsWithMultipleQueries$default(ContactsProvider contactsProvider, ContactWithMultipleQueryCallback contactWithMultipleQueryCallback, HashMap map, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List list, HashMap map2, HashMap map3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        contactsProvider.fetchContactsWithMultipleQueries(contactWithMultipleQueryCallback, (HashMap<String, ContactsQuery>) map, verticalId, z10, (List<String>) ((i10 & 16) != 0 ? null : list), (HashMap<String, Pair<Double, String>>) ((i10 & 32) != 0 ? null : map2), (HashMap<String, Integer>) ((i10 & 64) != 0 ? null : map3));
    }

    public final void fetchContactsLazily(ContactLazilyQueryCallback contactsQueryCallback, ContactsQuery contactsQuery, CJRCommonNetworkCall.VerticalId verticalId, int i10) {
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsLazily$default(this, contactsQueryCallback, contactsQuery, verticalId, i10, false, 16, null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, String jsonString, CJRCommonNetworkCall.VerticalId verticalId, boolean z10) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, jsonString, verticalId, z10, (List) null, 0, 0, 112, (Object) null);
    }

    public final kotlinx.coroutines.flow.HicDZW getContactQueryLive(boolean grouping, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        ContactsQuery contactsQuery = ContactsProviderHelper.INSTANCE.getQuery$contacts_sdk_release();
        ContactsDatabase contactsDatabase = null;
        if (contactsQuery == null) {
            return null;
        }
        INSTANCE.getContactsRepo().getClass();
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        ContactsDatabase contactsDatabase2 = DatabaseManager.database;
        if (contactsDatabase2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
        } else {
            contactsDatabase = contactsDatabase2;
        }
        return kotlinx.coroutines.flow.Lx1jI.rJCQt16(contactsDatabase.contactsDao().subscribeContactWithEnrichmentData(contactsQuery.getQuery(true, grouping, verticalId.name())));
    }

    public final void fetchContactsLazily(ContactLazilyQueryCallback contactsQueryCallback, ContactsQuery contactsQuery, CJRCommonNetworkCall.VerticalId verticalId, int batchSize, boolean isGrouping) {
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Objects.toString(verticalId);
        FetchLazilyReq fetchLazilyRequest = new FetchLazilyReq(contactsQuery, contactsQueryCallback, verticalId.name(), isGrouping, batchSize);
        fetchLazilyRequest.toString();
        Objects.toString(contactsQuery);
        new ContactQueryExecutor().initiateComsQuery$contacts_sdk_release(fetchLazilyRequest);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, String jsonString, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List<String> list) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, jsonString, verticalId, z10, list, 0, 0, 96, (Object) null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, String jsonString, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List<String> list, int i10) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, jsonString, verticalId, z10, list, i10, 0, 64, (Object) null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, HashMap<String, ContactsQuery> contactsQueryHashMap, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQueryHashMap, "contactsQueryHashMap");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, (HashMap) contactsQueryHashMap, verticalId, false, (List) null, (HashMap) null, (HashMap) null, 120, (Object) null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, HashMap<String, ContactsQuery> contactsQueryHashMap, CJRCommonNetworkCall.VerticalId verticalId, boolean z10) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQueryHashMap, "contactsQueryHashMap");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, contactsQueryHashMap, verticalId, z10, (List) null, (HashMap) null, (HashMap) null, 112, (Object) null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, HashMap<String, ContactsQuery> contactsQueryHashMap, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List<String> list) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQueryHashMap, "contactsQueryHashMap");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, contactsQueryHashMap, verticalId, z10, list, (HashMap) null, (HashMap) null, 96, (Object) null);
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, HashMap<String, ContactsQuery> map, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List<String> list, HashMap<String, Pair<Double, String>> map2) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(map, pJAFbdR.nxFnHAlKquGQPe);
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        fetchContactsWithMultipleQueries$default(this, contactsMultipleQueryCallback, map, verticalId, z10, list, map2, (HashMap) null, 64, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0106  */
    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, String jsonString, CJRCommonNetworkCall.VerticalId verticalId, boolean isGrouping, List<String> keyword, int offset, int pageSize) {
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        HashMap<String, ContactsQuery> map = new HashMap<>();
        HashMap<String, Pair<Double, String>> map2 = new HashMap<>();
        HashMap<String, Integer> map3 = new HashMap<>();
        try {
            JsonElement string = JsonParser.parseString(jsonString);
            Intrinsics.checkNotNull(string, "null cannot be cast to non-null type com.google.gson.JsonArray");
            JsonArray jsonArray = (JsonArray) string;
            Gson gson = new Gson();
            int size = jsonArray.size();
            int i10 = 0;
            boolean z10 = false;
            while (i10 < size) {
                String string2 = jsonArray.get(i10).getAsJsonObject().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Object objFromJson = gson.fromJson(string2, (Class<Object>) ComsBuilderModel.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                ComsBuilderModel comsBuilderModel = (ComsBuilderModel) objFromJson;
                ComsExpressionModel comsExpression = comsBuilderModel.getComsExpression();
                EnrichmentQuery enrichmentQueryBuild = new EnrichmentQuery.Builder().and(comsExpression.getAnd().getCol_0(), comsExpression.getAnd().getCol_1(), comsExpression.getAnd().getCol_2(), comsExpression.getAnd().getCol_3()).or(comsExpression.getOr().getCol_0(), comsExpression.getOr().getCol_1(), comsExpression.getOr().getCol_2(), comsExpression.getOr().getCol_3()).not(comsExpression.getNot().getCol_0(), comsExpression.getNot().getCol_1(), comsExpression.getNot().getCol_2(), comsExpression.getNot().getCol_3()).build();
                boolean z11 = true;
                if (!comsBuilderModel.getComsExpression().getKeywords().isEmpty()) {
                    z10 = true;
                }
                if (comsBuilderModel.getComsExpression().getMinScore() != null) {
                    Double minScore = comsBuilderModel.getComsExpression().getMinScore();
                    Intrinsics.checkNotNull(minScore);
                    if (minScore.doubleValue() <= 0.0d) {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                if (z11) {
                    map2.put(comsBuilderModel.getTag(), new Pair<>(comsBuilderModel.getComsExpression().getMinScore(), comsBuilderModel.getComsExpression().getOrderBy()));
                }
                ContactsQuery.Builder builderOffset = new ContactsQuery.Builder().enrichmentQuery(enrichmentQueryBuild).isFavourites(comsBuilderModel.getComsExpression().isFavourites()).hasProfilePic(comsBuilderModel.getComsExpression().getHasProfilePic()).hasWhatsapp(comsBuilderModel.getComsExpression().getHasWhatsapp()).keyword(comsBuilderModel.getComsExpression().getKeywords()).offset(offset);
                if (!z11) {
                    builderOffset.pageSize(pageSize);
                } else {
                    map3.put(comsBuilderModel.getTag(), Integer.valueOf(pageSize));
                }
                map.put(comsBuilderModel.getTag(), builderOffset.build());
                i10++;
                jsonArray = jsonArray;
                gson = gson;
            }
            fetchContactsWithMultipleQueries(contactsMultipleQueryCallback, map, verticalId, isGrouping, z10 ? null : keyword, map2, map3);
        } catch (Exception e10) {
            e10.getMessage();
            PublishQueryResult.INSTANCE.publishMultiQueryResult$contacts_sdk_release(new MultiQueryReq(new HashMap(), contactsMultipleQueryCallback, verticalId.name(), false, null, 24, null), ContactsErrorType.JSON_PARSING_ERROR, 0);
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(verticalId.name(), jsonString, ContactsConstant.FETCH_CONTACTS_WITH_MULTIPLE_QUERIES, String.valueOf(e10.getMessage()), null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
        }
    }

    public final void fetchContactsWithMultipleQueries(ContactWithMultipleQueryCallback contactsMultipleQueryCallback, HashMap<String, ContactsQuery> contactsQueryHashMap, CJRCommonNetworkCall.VerticalId verticalId, boolean isGrouping, List<String> keyword, HashMap<String, Pair<Double, String>> scoreParametersMap, HashMap<String, Integer> pageSizeMap) {
        Integer num;
        Intrinsics.checkNotNullParameter(contactsMultipleQueryCallback, "contactsMultipleQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQueryHashMap, "contactsQueryHashMap");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Objects.toString(verticalId);
        Objects.toString(keyword);
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList(contactsQueryHashMap.size());
        for (Map.Entry<String, ContactsQuery> entry : contactsQueryHashMap.entrySet()) {
            String second = null;
            Pair<Double, String> pair = scoreParametersMap != null ? scoreParametersMap.get(entry.getKey()) : null;
            if (pageSizeMap == null || (num = pageSizeMap.get(entry.getKey())) == null) {
                num = 0;
            }
            int iIntValue = num.intValue();
            String key = entry.getKey();
            ContactsQuery value = entry.getValue();
            Double first = pair != null ? pair.getFirst() : null;
            if (pair != null) {
                second = pair.getSecond();
            }
            map.put(key, new MultiQuery(value, null, first, second, iIntValue, 2, null));
            arrayList.add(Unit.INSTANCE);
        }
        MultiQueryReq multiQueryRequest = new MultiQueryReq(map, contactsMultipleQueryCallback, verticalId.name(), isGrouping, keyword);
        multiQueryRequest.toString();
        contactsQueryHashMap.toString();
        new ContactQueryExecutor().initiateComsQuery$contacts_sdk_release(multiQueryRequest);
    }
}
