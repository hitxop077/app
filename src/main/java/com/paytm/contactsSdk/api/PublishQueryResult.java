package com.paytm.contactsSdk.api;

import Ac.HicDZW;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ComsContactRequest;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.model.FetchLazilyReq;
import com.paytm.contactsSdk.api.model.MultiQuery;
import com.paytm.contactsSdk.api.model.MultiQueryReq;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.repo.ContactsRepo;
import com.paytm.contactsSdk.utils.ContactUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.MNBnd;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0011JF\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001b2\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u001dj\b\u0012\u0004\u0012\u00020\u0004`\u001eH\u0002J*\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$H\u0002J\u001d\u0010%\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0000¢\u0006\u0002\b&J)\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b*J)\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b.J\u001e\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u0002012\u0006\u0010(\u001a\u00020)H\u0082@¢\u0006\u0002\u00102J\u001e\u00103\u001a\u00020\u000f2\u0006\u00100\u001a\u0002042\u0006\u0010,\u001a\u00020-H\u0082@¢\u0006\u0002\u00105R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/paytm/contactsSdk/api/PublishQueryResult;", "", "()V", RkpDetection.RKP_TAG, "", "contactsRepo", "Lcom/paytm/contactsSdk/repo/ContactsRepo;", "getContactsRepo", "()Lcom/paytm/contactsSdk/repo/ContactsRepo;", "contactsRepo$delegate", "Lkotlin/Lazy;", "queryRequestQueue", "Ljava/util/Queue;", "Lcom/paytm/contactsSdk/api/model/ComsContactRequest;", "addToRequestQueue", "", "comsContactRequest", "addToRequestQueue$contacts_sdk_release", "getFilteredContacts", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "contactsQuery", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "isGrouping", "", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "progress", "", "firstSyncVisitedContacts", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getNonVisitedContacts", "contactQueryList", "visitedContactsList", "hasErrorOccurred", "errorType", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "notifyEnrichmentSyncStatus", "notifyEnrichmentSyncStatus$contacts_sdk_release", "publishFetchLazilyResult", "fetchLazilyRequest", "Lcom/paytm/contactsSdk/api/model/FetchLazilyRequest;", "publishFetchLazilyResult$contacts_sdk_release", "publishMultiQueryResult", "multiQueryRequest", "Lcom/paytm/contactsSdk/api/model/MultiQueryRequest;", "publishMultiQueryResult$contacts_sdk_release", "triggerFetchLazilyCallback", "profileData", "Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;", "(Lcom/paytm/contactsSdk/api/model/ContactSDKProfileData;Lcom/paytm/contactsSdk/api/model/FetchLazilyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerMultiQueryCallback", "Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;", "(Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;Lcom/paytm/contactsSdk/api/model/MultiQueryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PublishQueryResult {
    public static final PublishQueryResult INSTANCE = new PublishQueryResult();
    private static final String TAG = "PublishQueryResult";
    private static final Queue<ComsContactRequest> queryRequestQueue = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: contactsRepo$delegate, reason: from kotlin metadata */
    private static final Lazy contactsRepo = LazyKt.lazy(new Function0<ContactsRepo>() { // from class: com.paytm.contactsSdk.api.PublishQueryResult$contactsRepo$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContactsRepo invoke() {
            return new ContactsRepo();
        }
    });

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.PublishQueryResult$triggerFetchLazilyCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.contactsSdk.api.PublishQueryResult", f = "PublishQueryResult.kt", i = {0, 0, 0, 0}, l = {262}, m = "triggerFetchLazilyCallback", n = {"this", "profileData", "fetchLazilyRequest", "queryResTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublishQueryResult.this.triggerFetchLazilyCallback(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.PublishQueryResult$triggerFetchLazilyCallback$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.PublishQueryResult$triggerFetchLazilyCallback$2", f = "PublishQueryResult.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ FetchLazilyReq $fetchLazilyRequest;
        final /* synthetic */ ContactSDKProfileData $profileData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FetchLazilyReq fetchLazilyReq, ContactSDKProfileData contactSDKProfileData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fetchLazilyRequest = fetchLazilyReq;
            this.$profileData = contactSDKProfileData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$fetchLazilyRequest, this.$profileData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$fetchLazilyRequest.getLazyQueryCallback().onContactBatchAvailable(this.$profileData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.PublishQueryResult$triggerMultiQueryCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.contactsSdk.api.PublishQueryResult", f = "PublishQueryResult.kt", i = {0, 0, 0, 0}, l = {290}, m = "triggerMultiQueryCallback", n = {"this", "profileData", "multiQueryRequest", "queryResTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class C24271 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24271(Continuation<? super C24271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublishQueryResult.this.triggerMultiQueryCallback(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.PublishQueryResult$triggerMultiQueryCallback$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.PublishQueryResult$triggerMultiQueryCallback$2", f = "PublishQueryResult.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24282 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ MultiQueryReq $multiQueryRequest;
        final /* synthetic */ ProfileWithMultipleQueryData $profileData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24282(MultiQueryReq multiQueryReq, ProfileWithMultipleQueryData profileWithMultipleQueryData, Continuation<? super C24282> continuation) {
            super(2, continuation);
            this.$multiQueryRequest = multiQueryReq;
            this.$profileData = profileWithMultipleQueryData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24282(this.$multiQueryRequest, this.$profileData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$multiQueryRequest.getMultiQueryCallback().onContactBatchAvailable(this.$profileData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24282) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private PublishQueryResult() {
    }

    private final ContactsRepo getContactsRepo() {
        return (ContactsRepo) contactsRepo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ContactModel> getFilteredContacts(ContactsQuery contactsQuery, boolean isGrouping, String verticalId, int progress, ArrayList<String> firstSyncVisitedContacts) {
        ArrayList arrayList = new ArrayList();
        try {
            getContactsRepo().getClass();
            List<ContactModel> nonVisitedContacts = getNonVisitedContacts(ContactsRepo.getContacts$contacts_sdk_release(contactsQuery, true, isGrouping, verticalId), firstSyncVisitedContacts);
            if (progress == 100) {
                firstSyncVisitedContacts.clear();
                return nonVisitedContacts;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(nonVisitedContacts, 10));
            Iterator<T> it2 = nonVisitedContacts.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ContactModel) it2.next()).getPhone());
            }
            firstSyncVisitedContacts.addAll(arrayList2);
            return nonVisitedContacts;
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return arrayList;
        }
    }

    private final List<ContactModel> getNonVisitedContacts(List<ContactModel> contactQueryList, List<String> visitedContactsList) {
        HashSet hashSet = CollectionsKt.toHashSet(visitedContactsList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : contactQueryList) {
            if (!hashSet.contains(((ContactModel) obj).getPhone())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean hasErrorOccurred(ContactsErrorType errorType) {
        return (errorType == ContactsErrorType.NO_ERROR || errorType == ContactsErrorType.NO_CONTACTS_FOR_QUERY) ? false : true;
    }

    public static /* synthetic */ void publishFetchLazilyResult$contacts_sdk_release$default(PublishQueryResult publishQueryResult, FetchLazilyReq fetchLazilyReq, ContactsErrorType contactsErrorType, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            contactsErrorType = ContactsErrorType.NO_ERROR;
        }
        if ((i11 & 4) != 0) {
            i10 = 100;
        }
        publishQueryResult.publishFetchLazilyResult$contacts_sdk_release(fetchLazilyReq, contactsErrorType, i10);
    }

    public static /* synthetic */ void publishMultiQueryResult$contacts_sdk_release$default(PublishQueryResult publishQueryResult, MultiQueryReq multiQueryReq, ContactsErrorType contactsErrorType, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            contactsErrorType = ContactsErrorType.NO_ERROR;
        }
        if ((i11 & 4) != 0) {
            i10 = 100;
        }
        publishQueryResult.publishMultiQueryResult$contacts_sdk_release(multiQueryReq, contactsErrorType, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object triggerFetchLazilyCallback(ContactSDKProfileData contactSDKProfileData, FetchLazilyReq fetchLazilyReq, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        PublishQueryResult publishQueryResult;
        long j10;
        ContactSDKProfileData contactSDKProfileData2 = contactSDKProfileData;
        FetchLazilyReq fetchLazilyReq2 = fetchLazilyReq;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() - fetchLazilyReq2.getStartTime();
            fetchLazilyReq2.getVerticalId();
            contactSDKProfileData2.getTotalContactCount();
            fetchLazilyReq2.toString();
            contactSDKProfileData2.toString();
            MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(fetchLazilyReq2, contactSDKProfileData2, null);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = contactSDKProfileData2;
            anonymousClass1.L$2 = fetchLazilyReq2;
            anonymousClass1.J$0 = jCurrentTimeMillis;
            anonymousClass1.label = 1;
            if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            publishQueryResult = this;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = anonymousClass1.J$0;
            FetchLazilyReq fetchLazilyReq3 = (FetchLazilyReq) anonymousClass1.L$2;
            ContactSDKProfileData contactSDKProfileData3 = (ContactSDKProfileData) anonymousClass1.L$1;
            publishQueryResult = (PublishQueryResult) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            j10 = j11;
            fetchLazilyReq2 = fetchLazilyReq3;
            contactSDKProfileData2 = contactSDKProfileData3;
        }
        boolean z10 = fetchLazilyReq2.getContactsQuery().getEnrichmentQuery() != null;
        if (contactSDKProfileData2.getProgress() == 100 || publishQueryResult.hasErrorOccurred(contactSDKProfileData2.getErrorType())) {
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(fetchLazilyReq2.getVerticalId(), "FirstSyncStatus:" + fetchLazilyReq2.getFirstSyncState().name(), ContactsConstant.FETCH_CONTACTS_LAZILY, contactSDKProfileData2.getErrorType().name(), Boxing.boxInt(200), (480 & 32) != 0 ? 0L : j10, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : "isEnrichmentQueryPresent:" + z10);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object triggerMultiQueryCallback(ProfileWithMultipleQueryData profileWithMultipleQueryData, MultiQueryReq multiQueryReq, Continuation<? super Unit> continuation) {
        C24271 c24271;
        PublishQueryResult publishQueryResult;
        long j10;
        ProfileWithMultipleQueryData profileWithMultipleQueryData2 = profileWithMultipleQueryData;
        MultiQueryReq multiQueryReq2 = multiQueryReq;
        if (continuation instanceof C24271) {
            c24271 = (C24271) continuation;
            int i10 = c24271.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24271.label = i10 - Integer.MIN_VALUE;
            } else {
                c24271 = new C24271(continuation);
            }
        } else {
            c24271 = new C24271(continuation);
        }
        Object obj = c24271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24271.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() - multiQueryReq2.getStartTime();
            multiQueryReq2.getVerticalId();
            multiQueryReq2.toString();
            Objects.toString(profileWithMultipleQueryData2);
            MNBnd mNBndELbhX59K = Q5YIo.eLbhX59K();
            C24282 c24282 = new C24282(multiQueryReq2, profileWithMultipleQueryData2, null);
            c24271.L$0 = this;
            c24271.L$1 = profileWithMultipleQueryData2;
            c24271.L$2 = multiQueryReq2;
            c24271.J$0 = jCurrentTimeMillis;
            c24271.label = 1;
            if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, c24282, c24271) == coroutine_suspended) {
                return coroutine_suspended;
            }
            publishQueryResult = this;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = c24271.J$0;
            MultiQueryReq multiQueryReq3 = (MultiQueryReq) c24271.L$2;
            ProfileWithMultipleQueryData profileWithMultipleQueryData3 = (ProfileWithMultipleQueryData) c24271.L$1;
            publishQueryResult = (PublishQueryResult) c24271.L$0;
            ResultKt.throwOnFailure(obj);
            j10 = j11;
            multiQueryReq2 = multiQueryReq3;
            profileWithMultipleQueryData2 = profileWithMultipleQueryData3;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Set<Map.Entry<String, MultiQuery>> setEntrySet = multiQueryReq2.getContactsQueryHashMap().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            if (((MultiQuery) ((Map.Entry) it2.next()).getValue()).getContactsQuery().getEnrichmentQuery() != null) {
                booleanRef.element = true;
            }
            arrayList.add(Unit.INSTANCE);
        }
        if (profileWithMultipleQueryData2.getProgress() == 100 || publishQueryResult.hasErrorOccurred(profileWithMultipleQueryData2.getErrorType())) {
            ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(multiQueryReq2.getVerticalId(), "FirstSyncStatus:" + multiQueryReq2.getFirstSyncState().name(), ContactsConstant.FETCH_CONTACTS_WITH_MULTIPLE_QUERIES, profileWithMultipleQueryData2.getErrorType().name(), Boxing.boxInt(200), (480 & 32) != 0 ? 0L : j10, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : "isEnrichmentQueryPresent:" + booleanRef.element);
        }
        return Unit.INSTANCE;
    }

    public final void addToRequestQueue$contacts_sdk_release(ComsContactRequest comsContactRequest) {
        Intrinsics.checkNotNullParameter(comsContactRequest, "comsContactRequest");
        Objects.toString(comsContactRequest);
        queryRequestQueue.add(comsContactRequest);
    }

    public final void notifyEnrichmentSyncStatus$contacts_sdk_release(int progress, ContactsErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Objects.toString(errorType);
        for (ComsContactRequest comsContactRequest : queryRequestQueue) {
            if (comsContactRequest instanceof FetchLazilyReq) {
                publishFetchLazilyResult$contacts_sdk_release((FetchLazilyReq) comsContactRequest, errorType, progress);
            } else if (comsContactRequest instanceof MultiQueryReq) {
                publishMultiQueryResult$contacts_sdk_release((MultiQueryReq) comsContactRequest, errorType, progress);
            }
        }
        if (progress == 100 || hasErrorOccurred(errorType)) {
            queryRequestQueue.clear();
        }
    }

    public final synchronized void publishFetchLazilyResult$contacts_sdk_release(FetchLazilyReq fetchLazilyRequest, ContactsErrorType errorType, int progress) {
        Intrinsics.checkNotNullParameter(fetchLazilyRequest, "fetchLazilyRequest");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Objects.toString(errorType);
        Objects.toString(fetchLazilyRequest);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new PublishQueryResult$publishFetchLazilyResult$1(errorType, fetchLazilyRequest, new ContactSDKProfileData(CollectionsKt.emptyList(), progress, errorType, null, false, null), progress, null), 3, null);
    }

    public final synchronized void publishMultiQueryResult$contacts_sdk_release(MultiQueryReq multiQueryRequest, ContactsErrorType errorType, int progress) {
        Intrinsics.checkNotNullParameter(multiQueryRequest, "multiQueryRequest");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Objects.toString(errorType);
        Objects.toString(multiQueryRequest);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new PublishQueryResult$publishMultiQueryResult$1(errorType, multiQueryRequest, new ProfileWithMultipleQueryData(new HashMap(), progress, errorType), progress, null), 3, null);
    }
}
