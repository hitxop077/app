package com.paytm.contactsSdk.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneNumberUtils;
import androidx.work.XbU7b;
import com.google.gson.Gson;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactsSDKMetaInfoCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.api.enumeration.SyncStartMode;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.model.ContactsSDKMetaInfo;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.manager.LocalSyncManager;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.repo.ContactsRepo;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.workManager.DeleteSyncWorker;
import com.paytm.contactsSdk.workManager.EnrichmentDataSyncWorker;
import com.paytm.contactsSdk.workManager.ServerSyncManager;
import com.paytm.contactsSdk.workManager.UploadNewContactsWorker;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.taskpilot.JQAVH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000b\u001a\u00020\n22\u0010\t\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0004j\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006`\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J/\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00012\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00010#j\b\u0012\u0004\u0012\u00020\u0001`$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010\u0003JC\u00107\u001a\u00020\u00122\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\n2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00062\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b5\u00106J\u000f\u00109\u001a\u00020\u0012H\u0000¢\u0006\u0004\b8\u0010\u0003J!\u0010<\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b:\u0010;J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0000¢\u0006\u0004\b?\u0010@J\u000f\u0010D\u001a\u00020\u0010H\u0000¢\u0006\u0004\bB\u0010CJ\u000f\u0010F\u001a\u00020\u0010H\u0000¢\u0006\u0004\bE\u0010CJ'\u0010I\u001a\u00020\u00122\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\nH\u0000¢\u0006\u0004\bG\u0010HJ7\u0010M\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010J\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00102\u001a\u00020\nH\u0000¢\u0006\u0004\bK\u0010LJ7\u0010P\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00102\u001a\u00020\nH\u0000¢\u0006\u0004\bN\u0010OJ\u0017\u0010U\u001a\u00020\u00122\u0006\u0010R\u001a\u00020QH\u0000¢\u0006\u0004\bS\u0010TJ\u0017\u0010X\u001a\u00020\u00122\u0006\u0010V\u001a\u00020\u0015H\u0000¢\u0006\u0004\bW\u0010\u0018J\u001d\u0010]\u001a\u00020Z2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00050\u0006H\u0000¢\u0006\u0004\b[\u0010\\R$\u0010_\u001a\u0004\u0018\u00010^8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010f\u001a\u0004\u0018\u00010e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001e\u0010l\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR$\u0010o\u001a\u0004\u0018\u00010n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0018\u0010{\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R(\u0010~\u001a\u0004\u0018\u00010}8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R)\u0010\u0084\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00070#j\b\u0012\u0004\u0012\u00020\u0007`$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R)\u0010\u0086\u0001\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0087\u0001RI\u0010\u008d\u0001\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020e\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020e\u0018\u0001`\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0005\b\u0097\u0001\u0010\u0018RA\u0010\u0098\u0001\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u008e\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R)\u0010\u009b\u0001\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u0087\u0001\u001a\u0006\b\u009c\u0001\u0010\u0089\u0001\"\u0006\b\u009d\u0001\u0010\u008b\u0001R)\u0010\u009e\u0001\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u0087\u0001\u001a\u0006\b\u009f\u0001\u0010\u0089\u0001\"\u0006\b \u0001\u0010\u008b\u0001R\u001b\u0010¡\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R*\u0010¤\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R)\u0010ª\u0001\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010\u0087\u0001\u001a\u0006\b«\u0001\u0010\u0089\u0001\"\u0006\b¬\u0001\u0010\u008b\u0001R)\u0010\u00ad\u0001\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u0087\u0001\u001a\u0006\b®\u0001\u0010\u0089\u0001\"\u0006\b¯\u0001\u0010\u008b\u0001R\u0017\u0010°\u0001\u001a\u00020\u00058\u0002X\u0082D¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001¨\u0006²\u0001"}, d2 = {"Lcom/paytm/contactsSdk/api/ContactsProviderHelper;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "Lkotlin/collections/HashMap;", "contactHashMap", "", "isMultipleQueryMapEmpty", "(Ljava/util/HashMap;)Z", "Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;", "data", "verticalName", "", "startTime", "", "publishMultipleQueryData", "(Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;Ljava/lang/String;J)V", "Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;", "metaInfo", "publishMetaInfo", "(Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;)V", "Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;", "publishProfileData", "(Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "progress", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "errorType", "updateCoMSQueryStatus", "(ILcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;)V", "value", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "args", "getPlaceHolderForValueAndAddValueInArray", "(Ljava/lang/Object;Ljava/util/ArrayList;)Ljava/lang/String;", "syncingCompletedForMultipleQuery", "(Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;)Z", "syncingCompletedForFetchLazily", "(Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;)Z", "freeStaticMemoryForMultipleQueryMethod", "freeStaticMemoryForLazilyMethod", "Lcom/paytm/contactsSdk/api/enumeration/QueryType;", "queryTypeEnum", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "isGrouping", "keywordList", "batchSize", "executeFetchContactLocalSync$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/enumeration/QueryType;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;ZLjava/util/List;Ljava/lang/Integer;)V", "executeFetchContactLocalSync", "syncContactsLocal$contacts_sdk_release", "syncContactsLocal", "syncContactsRemote$contacts_sdk_release", "(Ljava/lang/String;Lcom/paytm/contactsSdk/api/enumeration/QueryType;)V", "syncContactsRemote", "Landroid/content/Context;", "context", "stopAllWork$contacts_sdk_release", "(Landroid/content/Context;)V", "stopAllWork", "getLocalContactCount$contacts_sdk_release", "()J", "getLocalContactCount", "getEnrichmentContactCount$contacts_sdk_release", "getEnrichmentContactCount", "sendFetchContactCallback$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/enumeration/QueryType;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Z)V", "sendFetchContactCallback", "isSortBy", "setMultipleQueriesMetaData$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;ZLjava/lang/String;JZ)V", "setMultipleQueriesMetaData", "setProfileMetaData$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;ZLjava/lang/String;JZ)V", "setProfileMetaData", "Landroidx/work/XbU7b;", "progressData", "postProgressUpdateFromLooperThread$contacts_sdk_release", "(Landroidx/work/XbU7b;)V", "postProgressUpdateFromLooperThread", SFMiYa.KEY_SEATS_INFO, "setMetadata$contacts_sdk_release", "setMetadata", "phoneNumbers", "Lpg42gf77/MY3jR;", "getContactByPhoneNumberQuery$contacts_sdk_release", "(Ljava/util/List;)Lpg42gf77/MY3jR;", "getContactByPhoneNumberQuery", "Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;", "syncCallback", "Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;", "getSyncCallback$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;", "setSyncCallback$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;)V", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", SFMiYa.INTENT_QUERY, "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "getQuery$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "setQuery$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/query/ContactsQuery;)V", "keywordContactList", "Ljava/util/List;", "Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", "syncWithMultipleQueryCallback", "Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", "getSyncWithMultipleQueryCallback$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", "setSyncWithMultipleQueryCallback$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;)V", "Lcom/paytm/contactsSdk/repo/ContactsRepo;", "contactsRepo$delegate", "Lkotlin/Lazy;", "getContactsRepo", "()Lcom/paytm/contactsSdk/repo/ContactsRepo;", "contactsRepo", "contactSDKProfileMetaData", "Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;", "Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;", "syncProfileCallback", "Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;", "getSyncProfileCallback$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;", "setSyncProfileCallback$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;)V", "allVisitedContactList", "Ljava/util/ArrayList;", "callbackAfterSync", "Z", "getCallbackAfterSync$contacts_sdk_release", "()Z", "setCallbackAfterSync$contacts_sdk_release", "(Z)V", "nonVisitedContacts", "contactsQueryList", "Ljava/util/HashMap;", "getContactsQueryList$contacts_sdk_release", "()Ljava/util/HashMap;", "setContactsQueryList$contacts_sdk_release", "(Ljava/util/HashMap;)V", "contactSDKMetaInfo", "Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;", "getContactSDKMetaInfo$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;", "setContactSDKMetaInfo$contacts_sdk_release", "contactHashMapVisitedIndex", "profileWithMultipleQueryData", "Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;", "groupingForFetchMultipleQuery", "getGroupingForFetchMultipleQuery$contacts_sdk_release", "setGroupingForFetchMultipleQuery$contacts_sdk_release", "groupingForFetchLazilyQuery", "getGroupingForFetchLazilyQuery$contacts_sdk_release", "setGroupingForFetchLazilyQuery$contacts_sdk_release", "fetchLazilyBatchSize", "Ljava/lang/Integer;", "Lcom/paytm/contactsSdk/api/enumeration/SyncStartMode;", "syncStartMode", "Lcom/paytm/contactsSdk/api/enumeration/SyncStartMode;", "getSyncStartMode$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/enumeration/SyncStartMode;", "setSyncStartMode$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/enumeration/SyncStartMode;)V", "isFirstSync", "isFirstSync$contacts_sdk_release", "setFirstSync$contacts_sdk_release", "profileSubListing", "getProfileSubListing$contacts_sdk_release", "setProfileSubListing$contacts_sdk_release", RkpDetection.RKP_TAG, "Ljava/lang/String;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsProviderHelper {
    private static boolean callbackAfterSync;
    private static ContactsSDKMetaInfo contactSDKMetaInfo;
    private static ContactSDKProfileData contactSDKProfileMetaData;
    private static HashMap<String, ContactsQuery> contactsQueryList;
    private static Integer fetchLazilyBatchSize;
    private static boolean groupingForFetchLazilyQuery;
    private static boolean groupingForFetchMultipleQuery;
    private static volatile boolean isFirstSync;
    private static List<String> keywordContactList;
    private static boolean nonVisitedContacts;
    private static volatile boolean profileSubListing;
    private static ProfileWithMultipleQueryData profileWithMultipleQueryData;
    private static ContactsQuery query;
    private static ContactsSDKMetaInfoCallback syncCallback;
    private static ContactLazilyQueryCallback syncProfileCallback;
    private static ContactWithMultipleQueryCallback syncWithMultipleQueryCallback;
    public static final ContactsProviderHelper INSTANCE = new ContactsProviderHelper();

    /* JADX INFO: renamed from: contactsRepo$delegate, reason: from kotlin metadata */
    private static final Lazy contactsRepo = LazyKt.lazy(new Function0<ContactsRepo>() { // from class: com.paytm.contactsSdk.api.ContactsProviderHelper$contactsRepo$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContactsRepo invoke() {
            return new ContactsRepo();
        }
    });
    private static ArrayList<ContactModel> allVisitedContactList = new ArrayList<>();
    private static HashMap<String, List<ContactModel>> contactHashMapVisitedIndex = new HashMap<>();
    private static SyncStartMode syncStartMode = SyncStartMode.DEFAULT;
    private static final String TAG = "ContactsProviderHelper";

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsProviderHelper$publishProfileData$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$publishProfileData$2", f = "ContactsProviderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContactSDKProfileData $data;
        final /* synthetic */ String $verticalName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ContactSDKProfileData contactSDKProfileData, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$data = contactSDKProfileData;
            this.$verticalName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$data, this.$verticalName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
            ContactLazilyQueryCallback syncProfileCallback$contacts_sdk_release = contactsProviderHelper.getSyncProfileCallback$contacts_sdk_release();
            if (syncProfileCallback$contacts_sdk_release != null) {
                ContactSDKProfileData contactSDKProfileData = this.$data;
                String unused = ContactsProviderHelper.TAG;
                syncProfileCallback$contacts_sdk_release.hashCode();
                Objects.toString(contactSDKProfileData);
                syncProfileCallback$contacts_sdk_release.onContactBatchAvailable(contactSDKProfileData);
                contactsProviderHelper.updateCoMSQueryStatus(contactSDKProfileData.getProgress(), contactSDKProfileData.getErrorType());
                String unused2 = ContactsProviderHelper.TAG;
                Objects.toString(contactSDKProfileData.getErrorType());
                String unused3 = ContactsProviderHelper.TAG;
            }
            Objects.toString(this.$data.getErrorType());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private ContactsProviderHelper() {
    }

    public static /* synthetic */ void executeFetchContactLocalSync$contacts_sdk_release$default(ContactsProviderHelper contactsProviderHelper, QueryType queryType, CJRCommonNetworkCall.VerticalId verticalId, boolean z10, List list, Integer num, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            num = null;
        }
        contactsProviderHelper.executeFetchContactLocalSync$contacts_sdk_release(queryType, verticalId, z10, list, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void freeStaticMemoryForLazilyMethod() {
        fetchLazilyBatchSize = null;
        keywordContactList = null;
        syncProfileCallback = null;
        query = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void freeStaticMemoryForMultipleQueryMethod() {
        fetchLazilyBatchSize = null;
        keywordContactList = null;
        syncWithMultipleQueryCallback = null;
        contactsQueryList = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContactsRepo getContactsRepo() {
        return (ContactsRepo) contactsRepo.getValue();
    }

    private final String getPlaceHolderForValueAndAddValueInArray(Object value, ArrayList<Object> args) {
        args.add(value);
        return "?";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMultipleQueryMapEmpty(HashMap<String, List<ContactModel>> contactHashMap) {
        for (Map.Entry<String, List<ContactModel>> entry : contactHashMap.entrySet()) {
            entry.getKey();
            List<ContactModel> value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private final void publishMetaInfo(final ContactsSDKMetaInfo metaInfo) {
        final ContactsSDKMetaInfoCallback contactsSDKMetaInfoCallback = syncCallback;
        if (contactsSDKMetaInfoCallback != null) {
            String.valueOf(metaInfo);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.contactsSdk.api.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    contactsSDKMetaInfoCallback.onMetaInfoAvailable(metaInfo);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishMultipleQueryData(ProfileWithMultipleQueryData data, String verticalName, long startTime) {
        ContactWithMultipleQueryCallback contactWithMultipleQueryCallback = syncWithMultipleQueryCallback;
        if (contactWithMultipleQueryCallback != null) {
            contactWithMultipleQueryCallback.hashCode();
            Objects.toString(data);
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new ContactsProviderHelper$publishMultipleQueryData$1$1(contactWithMultipleQueryCallback, data, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object publishProfileData(ContactSDKProfileData contactSDKProfileData, String str, long j10, Continuation<? super Unit> continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.eLbhX59K(), new AnonymousClass2(contactSDKProfileData, str, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public static /* synthetic */ void syncContactsRemote$contacts_sdk_release$default(ContactsProviderHelper contactsProviderHelper, String str, QueryType queryType, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            queryType = QueryType.DEFAULT;
        }
        contactsProviderHelper.syncContactsRemote$contacts_sdk_release(str, queryType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean syncingCompletedForFetchLazily(ContactSDKProfileData data) {
        return data.getProgress() == 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean syncingCompletedForMultipleQuery(ProfileWithMultipleQueryData data) {
        return data.getProgress() == 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCoMSQueryStatus(int progress, ContactsErrorType errorType) {
        boolean z10 = progress == 100;
        boolean z11 = progress == 0 && (errorType != ContactsErrorType.NO_ERROR && errorType != ContactsErrorType.NO_CONTACTS_FOR_QUERY);
        if (z10 || z11) {
            ContactsSdk.INSTANCE.updateComsQueryProgress$contacts_sdk_release(false);
        }
    }

    public final void executeFetchContactLocalSync$contacts_sdk_release(QueryType queryTypeEnum, CJRCommonNetworkCall.VerticalId verticalId, boolean isGrouping, List<String> keywordList, Integer batchSize) {
        Intrinsics.checkNotNullParameter(queryTypeEnum, "queryTypeEnum");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, new ContactsProviderHelper$executeFetchContactLocalSync$1(batchSize, keywordList, queryTypeEnum, verticalId, isGrouping, null), 3, null);
    }

    public final boolean getCallbackAfterSync$contacts_sdk_release() {
        return callbackAfterSync;
    }

    public final pg42gf77.MY3jR getContactByPhoneNumberQuery$contacts_sdk_release(List<String> phoneNumbers) {
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        StringBuilder sb2 = new StringBuilder();
        ArrayList<Object> arrayList = new ArrayList<>();
        if (!phoneNumbers.isEmpty()) {
            sb2.append("SELECT contacts.id, name,initials,nameBgColor, phone, sanitisedNumber, photoUri, featureJson FROM contacts_phones INNER JOIN contacts ON contacts_phones.contact_id = contacts.id LEFT JOIN enrichment_data on enrichment_data.phoneNumber = contacts_phones.phone WHERE ");
            for (IndexedValue indexedValue : CollectionsKt.withIndex(phoneNumbers)) {
                sb2.append("REPLACE(REPLACE(REPLACE(contacts_phones.PHONE, ')', ''),'(',''),'-','') ");
                String strNormalizeNumber = PhoneNumberUtils.normalizeNumber((String) indexedValue.getValue());
                Intrinsics.checkNotNull(strNormalizeNumber);
                sb2.append("LIKE '%'||" + getPlaceHolderForValueAndAddValueInArray(strNormalizeNumber, arrayList));
                if (indexedValue.getIndex() != CollectionsKt.getLastIndex(phoneNumbers)) {
                    sb2.append(" OR ");
                }
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        pg42gf77.MY3jR mY3jR = new pg42gf77.MY3jR(string, arrayList.toArray());
        mY3jR.ivfTYNl();
        return mY3jR;
    }

    public final ContactsSDKMetaInfo getContactSDKMetaInfo$contacts_sdk_release() {
        return contactSDKMetaInfo;
    }

    public final HashMap<String, ContactsQuery> getContactsQueryList$contacts_sdk_release() {
        return contactsQueryList;
    }

    public final long getEnrichmentContactCount$contacts_sdk_release() {
        return ContactsDatabase.Companion.getInstance(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext()).enrichmentDao().getEnrichmentCount();
    }

    public final boolean getGroupingForFetchLazilyQuery$contacts_sdk_release() {
        return groupingForFetchLazilyQuery;
    }

    public final boolean getGroupingForFetchMultipleQuery$contacts_sdk_release() {
        return groupingForFetchMultipleQuery;
    }

    public final long getLocalContactCount$contacts_sdk_release() {
        return ContactsDatabase.Companion.getInstance(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext()).contactsDao().getContactsCount();
    }

    public final boolean getProfileSubListing$contacts_sdk_release() {
        return profileSubListing;
    }

    public final ContactsQuery getQuery$contacts_sdk_release() {
        return query;
    }

    public final ContactsSDKMetaInfoCallback getSyncCallback$contacts_sdk_release() {
        return syncCallback;
    }

    public final ContactLazilyQueryCallback getSyncProfileCallback$contacts_sdk_release() {
        return syncProfileCallback;
    }

    public final SyncStartMode getSyncStartMode$contacts_sdk_release() {
        return syncStartMode;
    }

    public final ContactWithMultipleQueryCallback getSyncWithMultipleQueryCallback$contacts_sdk_release() {
        return syncWithMultipleQueryCallback;
    }

    public final boolean isFirstSync$contacts_sdk_release() {
        return isFirstSync;
    }

    public final void postProgressUpdateFromLooperThread$contacts_sdk_release(XbU7b progressData) {
        String strOZ7qYn;
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        ContactsSDKMetaInfoCallback contactsSDKMetaInfoCallback = syncCallback;
        if (contactsSDKMetaInfoCallback == null || (strOZ7qYn = progressData.oZ7qYn("meta")) == null) {
            return;
        }
        Object objFromJson = new Gson().fromJson(strOZ7qYn, (Class<Object>) ContactsSDKMetaInfo.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        contactsSDKMetaInfoCallback.onMetaInfoAvailable((ContactsSDKMetaInfo) objFromJson);
    }

    public final void sendFetchContactCallback$contacts_sdk_release(QueryType queryTypeEnum, CJRCommonNetworkCall.VerticalId verticalId, boolean isGrouping) {
        Intrinsics.checkNotNullParameter(queryTypeEnum, "queryTypeEnum");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ContactsProviderHelper$sendFetchContactCallback$1(queryTypeEnum, verticalId, System.currentTimeMillis(), isGrouping, null), 3, null);
    }

    public final void setCallbackAfterSync$contacts_sdk_release(boolean z10) {
        callbackAfterSync = z10;
    }

    public final void setContactSDKMetaInfo$contacts_sdk_release(ContactsSDKMetaInfo contactsSDKMetaInfo) {
        contactSDKMetaInfo = contactsSDKMetaInfo;
    }

    public final void setContactsQueryList$contacts_sdk_release(HashMap<String, ContactsQuery> map) {
        contactsQueryList = map;
    }

    public final void setFirstSync$contacts_sdk_release(boolean z10) {
        isFirstSync = z10;
    }

    public final void setGroupingForFetchLazilyQuery$contacts_sdk_release(boolean z10) {
        groupingForFetchLazilyQuery = z10;
    }

    public final void setGroupingForFetchMultipleQuery$contacts_sdk_release(boolean z10) {
        groupingForFetchMultipleQuery = z10;
    }

    public final void setMetadata$contacts_sdk_release(ContactsSDKMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Objects.toString(info);
        contactSDKMetaInfo = info;
        publishMetaInfo(info);
    }

    public final synchronized void setMultipleQueriesMetaData$contacts_sdk_release(ProfileWithMultipleQueryData data, boolean isSortBy, String verticalName, long startTime, boolean isGrouping) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Objects.toString(data);
        if (syncWithMultipleQueryCallback == null) {
            return;
        }
        profileWithMultipleQueryData = data;
        groupingForFetchMultipleQuery = isGrouping;
        if (data.getErrorType() == ContactsErrorType.NO_ERROR) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new ContactsProviderHelper$setMultipleQueriesMetaData$1(data, verticalName, startTime, isSortBy, isGrouping, null), 3, null);
        } else {
            publishMultipleQueryData(data, verticalName, startTime);
            freeStaticMemoryForMultipleQueryMethod();
        }
    }

    public final synchronized void setProfileMetaData$contacts_sdk_release(ContactSDKProfileData data, boolean isSortBy, String verticalName, long startTime, boolean isGrouping) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        if (syncProfileCallback == null) {
            return;
        }
        Objects.toString(data);
        contactSDKProfileMetaData = data;
        groupingForFetchLazilyQuery = isGrouping;
        if (data.getErrorType() == ContactsErrorType.NO_ERROR) {
            data.setLastBatch(false);
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null)), Q5YIo.aXYSYCVY(), null, new ContactsProviderHelper$setProfileMetaData$1(data, verticalName, startTime, isSortBy, isGrouping, null), 2, null);
        } else {
            data.toString();
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null)), null, null, new ContactsProviderHelper$setProfileMetaData$2(data, verticalName, startTime, null), 3, null);
        }
    }

    public final void setProfileSubListing$contacts_sdk_release(boolean z10) {
        profileSubListing = z10;
    }

    public final void setQuery$contacts_sdk_release(ContactsQuery contactsQuery) {
        query = contactsQuery;
    }

    public final void setSyncCallback$contacts_sdk_release(ContactsSDKMetaInfoCallback contactsSDKMetaInfoCallback) {
        syncCallback = contactsSDKMetaInfoCallback;
    }

    public final void setSyncProfileCallback$contacts_sdk_release(ContactLazilyQueryCallback contactLazilyQueryCallback) {
        syncProfileCallback = contactLazilyQueryCallback;
    }

    public final void setSyncStartMode$contacts_sdk_release(SyncStartMode syncStartMode2) {
        Intrinsics.checkNotNullParameter(syncStartMode2, "<set-?>");
        syncStartMode = syncStartMode2;
    }

    public final void setSyncWithMultipleQueryCallback$contacts_sdk_release(ContactWithMultipleQueryCallback contactWithMultipleQueryCallback) {
        syncWithMultipleQueryCallback = contactWithMultipleQueryCallback;
    }

    public final void stopAllWork$contacts_sdk_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
        JQAVH jqavhEszJ2B0a = mY3jR.eszJ2B0a(context);
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableAddAndDeleteApisSupport()) {
            int i10 = DeleteSyncWorker.$r8$clinit;
            Intrinsics.checkNotNullExpressionValue("DeleteSyncWorker", "<get-TAG>(...)");
            jqavhEszJ2B0a.eLbhX59K("DeleteSyncWorker");
            int i11 = UploadNewContactsWorker.$r8$clinit;
            Intrinsics.checkNotNullExpressionValue("UploadNewContactsWorker", "<get-TAG>(...)");
            jqavhEszJ2B0a.eLbhX59K("UploadNewContactsWorker");
        }
        int i12 = EnrichmentDataSyncWorker.$r8$clinit;
        Intrinsics.checkNotNullExpressionValue("EnrichmentDataSyncWorker", "<get-TAG>(...)");
        jqavhEszJ2B0a.eLbhX59K("EnrichmentDataSyncWorker");
        if (contactsSdk.getContactsSDKApplicationInterface$contacts_sdk_release().enableRemoteSyncOptimisation()) {
            jqavhEszJ2B0a.eLbhX59K(ContactsConstant.CONTACT_SYNC_WORKER_TAG);
        }
        JQAVH jqavhEszJ2B0a2 = mY3jR.eszJ2B0a(context);
        jqavhEszJ2B0a2.ivfTYNl(p376m7.MY3jR.CONTACTS_SYNC_WORKER_COMS);
        jqavhEszJ2B0a2.ivfTYNl(p376m7.MY3jR.HEALTH_API_SYNC_WORKER_COMS);
    }

    public final void syncContactsLocal$contacts_sdk_release() {
        if (ContactsSdk.INSTANCE.updateSyncInProgress$contacts_sdk_release()) {
            if (ContactUtil.INSTANCE.hasReadContactsPermission$contacts_sdk_release()) {
                try {
                    LocalSyncManager.localDbSync(false);
                } catch (SecurityException e10) {
                    e10.getMessage();
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
            ContactsSdk.INSTANCE.resetSyncInProgress$contacts_sdk_release();
        }
    }

    public final void syncContactsRemote$contacts_sdk_release(String verticalName, QueryType queryTypeEnum) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(queryTypeEnum, "queryTypeEnum");
        ServerSyncManager.syncContactsAsync$default(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext(), verticalName, queryTypeEnum, 4);
    }
}
