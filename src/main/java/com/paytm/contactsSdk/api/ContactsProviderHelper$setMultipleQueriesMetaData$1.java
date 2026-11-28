package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.repo.ContactsRepo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$setMultipleQueriesMetaData$1", f = "ContactsProviderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProviderHelper$setMultipleQueriesMetaData$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProfileWithMultipleQueryData $data;
    final /* synthetic */ boolean $isGrouping;
    final /* synthetic */ boolean $isSortBy;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $verticalName;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProviderHelper$setMultipleQueriesMetaData$1(ProfileWithMultipleQueryData profileWithMultipleQueryData, String str, long j10, boolean z10, boolean z11, Continuation<? super ContactsProviderHelper$setMultipleQueriesMetaData$1> continuation) {
        super(2, continuation);
        this.$data = profileWithMultipleQueryData;
        this.$verticalName = str;
        this.$startTime = j10;
        this.$isSortBy = z10;
        this.$isGrouping = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsProviderHelper$setMultipleQueriesMetaData$1(this.$data, this.$verticalName, this.$startTime, this.$isSortBy, this.$isGrouping, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$setMultipleQueriesMetaData$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<ContactModel> value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException(pJAFbdR.sloQfKLqlboCQp);
        }
        ResultKt.throwOnFailure(obj);
        HashMap<String, List<ContactModel>> map = new HashMap<>();
        HashMap<String, ContactsQuery> contactsQueryList$contacts_sdk_release = ContactsProviderHelper.INSTANCE.getContactsQueryList$contacts_sdk_release();
        if (contactsQueryList$contacts_sdk_release != null) {
            boolean z10 = this.$isSortBy;
            boolean z11 = this.$isGrouping;
            String str = this.$verticalName;
            ArrayList arrayList = new ArrayList(contactsQueryList$contacts_sdk_release.size());
            for (Map.Entry<String, ContactsQuery> entry : contactsQueryList$contacts_sdk_release.entrySet()) {
                String key = entry.getKey();
                ContactsRepo contactsRepo = ContactsProviderHelper.INSTANCE.getContactsRepo();
                ContactsQuery value2 = entry.getValue();
                contactsRepo.getClass();
                arrayList.add(map.put(key, ContactsRepo.getContacts$contacts_sdk_release(value2, z10, z11, str)));
            }
        }
        if (ContactsProviderHelper.nonVisitedContacts) {
            ContactsProviderHelper.nonVisitedContacts = false;
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Map.Entry<String, List<ContactModel>>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add((List) ContactsProviderHelper.contactHashMapVisitedIndex.put(it2.next().getKey(), new LinkedList()));
            }
        } else {
            ArrayList arrayList3 = new ArrayList(map.size());
            for (Map.Entry<String, List<ContactModel>> entry2 : map.entrySet()) {
                if (ContactsProviderHelper.INSTANCE.getProfileSubListing$contacts_sdk_release() && (value = entry2.getValue()) != null) {
                    List list = (List) ContactsProviderHelper.contactHashMapVisitedIndex.get(entry2.getKey());
                    if (list != null) {
                        LinkedList linkedList = value instanceof LinkedList ? (LinkedList) value : null;
                        if (linkedList != null) {
                            Intrinsics.checkNotNull(list);
                            Boxing.boxBoolean(linkedList.removeAll(CollectionsKt.toSet(list)));
                        }
                    }
                    map.put(entry2.getKey(), value);
                    if (ContactsProviderHelper.contactHashMapVisitedIndex.get(entry2.getKey()) == null) {
                        ContactsProviderHelper.contactHashMapVisitedIndex.put(entry2.getKey(), new LinkedList());
                    }
                    Object obj2 = ContactsProviderHelper.contactHashMapVisitedIndex.get(entry2.getKey());
                    LinkedList linkedList2 = obj2 instanceof LinkedList ? (LinkedList) obj2 : null;
                    if (linkedList2 != null) {
                        Boxing.boxBoolean(linkedList2.addAll(value));
                    }
                }
                arrayList3.add(Unit.INSTANCE);
            }
        }
        this.$data.setContactHashMap(map);
        System.currentTimeMillis();
        List<String> list2 = ContactsProviderHelper.keywordContactList;
        if (list2 != null) {
            for (List<ContactModel> list3 : map.values()) {
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (String str2 : list2) {
                        Intrinsics.checkNotNull(list3);
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj3 : list3) {
                            Locale locale = Locale.ROOT;
                            String lowerCase = str2.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            Pattern patternCompile = Pattern.compile(".*\\b" + lowerCase + "\\b.*");
                            String lowerCase2 = ((ContactModel) obj3).getName().toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (patternCompile.matcher(lowerCase2).matches()) {
                                arrayList5.add(obj3);
                            }
                        }
                        CollectionsKt.addAll(arrayList4, arrayList5);
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        ContactModel contactModel = (ContactModel) obj4;
                        String unused = ContactsProviderHelper.TAG;
                        Objects.toString(contactModel);
                        contactModel.setKeyword(Boxing.boxInt(1));
                    }
                }
            }
            String unused2 = ContactsProviderHelper.TAG;
            System.currentTimeMillis();
        }
        String unused3 = ContactsProviderHelper.TAG;
        Objects.toString(this.$data);
        HashMap<String, List<ContactModel>> contactHashMap = this.$data.getContactHashMap();
        ProfileWithMultipleQueryData profileWithMultipleQueryData = this.$data;
        ContactsProviderHelper contactsProviderHelper = ContactsProviderHelper.INSTANCE;
        if (contactsProviderHelper.isMultipleQueryMapEmpty(contactHashMap) && contactsProviderHelper.getLocalContactCount$contacts_sdk_release() > 0) {
            profileWithMultipleQueryData.setErrorType(ContactsErrorType.NO_CONTACTS_FOR_QUERY);
        }
        contactsProviderHelper.publishMultipleQueryData(this.$data, this.$verticalName, this.$startTime);
        if (contactsProviderHelper.syncingCompletedForMultipleQuery(this.$data)) {
            contactsProviderHelper.freeStaticMemoryForMultipleQueryMethod();
        }
        return Unit.INSTANCE;
    }
}
