package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.QueryType;
import com.paytm.contactsSdk.api.enumeration.SyncStartMode;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.api.query.EnrichmentQuery;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$sendFetchContactCallback$1", f = "ContactsProviderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProviderHelper$sendFetchContactCallback$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isGrouping;
    final /* synthetic */ QueryType $queryTypeEnum;
    final /* synthetic */ long $startTime;
    final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProviderHelper$sendFetchContactCallback$1(QueryType queryType, CJRCommonNetworkCall.VerticalId verticalId, long j10, boolean z10, Continuation<? super ContactsProviderHelper$sendFetchContactCallback$1> continuation) {
        super(2, continuation);
        this.$queryTypeEnum = queryType;
        this.$verticalId = verticalId;
        this.$startTime = j10;
        this.$isGrouping = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsProviderHelper$sendFetchContactCallback$1(this.$queryTypeEnum, this.$verticalId, this.$startTime, this.$isGrouping, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0126  */
    /* JADX WARN: Code duplicated, block: B:31:0x0132  */
    /* JADX WARN: Code duplicated, block: B:33:0x0147  */
    /* JADX WARN: Code duplicated, block: B:34:0x015d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0177  */
    /* JADX WARN: Code duplicated, block: B:42:0x01af  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x01de  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:58:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x0202  */
    /* JADX WARN: Code duplicated, block: B:64:0x021e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0237  */
    /* JADX WARN: Code duplicated, block: B:69:0x0259  */
    /* JADX WARN: Code duplicated, block: B:71:0x026f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0275  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ContactsProviderHelper contactsProviderHelper;
        Ref.BooleanRef booleanRef;
        HashMap<String, ContactsQuery> contactsQueryList$contacts_sdk_release;
        ContactsProviderHelper contactsProviderHelper2;
        ContactsQuery query$contacts_sdk_release;
        EnrichmentQuery enrichmentQuery;
        ContactsQuery query$contacts_sdk_release2;
        EnrichmentQuery enrichmentQuery2;
        Set<Map.Entry<String, ContactsQuery>> setEntrySet;
        ArrayList arrayList;
        Iterator<T> it2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (contactsSdk.getRemoteSyncInProgress$contacts_sdk_release()) {
            ContactsProviderHelper contactsProviderHelper3 = ContactsProviderHelper.INSTANCE;
            ContactsQuery query$contacts_sdk_release3 = contactsProviderHelper3.getQuery$contacts_sdk_release();
            if ((query$contacts_sdk_release3 != null ? query$contacts_sdk_release3.getEnrichmentQuery() : null) != null) {
                String unused = ContactsProviderHelper.TAG;
                contactsSdk.getRemoteSyncInProgress$contacts_sdk_release();
                SyncStartMode syncStartMode$contacts_sdk_release = contactsProviderHelper3.getSyncStartMode$contacts_sdk_release();
                QueryType queryType = this.$queryTypeEnum;
                Objects.toString(syncStartMode$contacts_sdk_release);
                Objects.toString(queryType);
                ContactsProviderHelper.nonVisitedContacts = true;
                if (contactsProviderHelper3.isFirstSync$contacts_sdk_release() || contactsProviderHelper3.getSyncStartMode$contacts_sdk_release() != SyncStartMode.SYNC_START_FROM_CLIENT) {
                    String unused2 = ContactsProviderHelper.TAG;
                    contactsProviderHelper3.isFirstSync$contacts_sdk_release();
                    SyncStartMode syncStartMode$contacts_sdk_release2 = contactsProviderHelper3.getSyncStartMode$contacts_sdk_release();
                    QueryType queryType2 = this.$queryTypeEnum;
                    Objects.toString(syncStartMode$contacts_sdk_release2);
                    Objects.toString(queryType2);
                    contactsProviderHelper3.setCallbackAfterSync$contacts_sdk_release(!contactsProviderHelper3.isFirstSync$contacts_sdk_release());
                } else {
                    String unused3 = ContactsProviderHelper.TAG;
                    contactsProviderHelper3.isFirstSync$contacts_sdk_release();
                    SyncStartMode syncStartMode$contacts_sdk_release3 = contactsProviderHelper3.getSyncStartMode$contacts_sdk_release();
                    QueryType queryType3 = this.$queryTypeEnum;
                    Objects.toString(syncStartMode$contacts_sdk_release3);
                    Objects.toString(queryType3);
                    if (this.$queryTypeEnum == QueryType.FETCH_CONTACT_LAZILY) {
                        ContactUtil.INSTANCE.sendProfileData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                    } else {
                        ContactUtil.INSTANCE.sendMultipleQueriedData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                    }
                    contactsProviderHelper3.setSyncStartMode$contacts_sdk_release(SyncStartMode.DEFAULT);
                }
                if (FtRxP0tp.dUI84()) {
                    boolean zIsFirstSync$contacts_sdk_release = contactsProviderHelper3.isFirstSync$contacts_sdk_release();
                    SyncStartMode syncStartMode$contacts_sdk_release4 = contactsProviderHelper3.getSyncStartMode$contacts_sdk_release();
                    QueryType queryType4 = this.$queryTypeEnum;
                    boolean remoteSyncInProgress$contacts_sdk_release = contactsSdk.getRemoteSyncInProgress$contacts_sdk_release();
                    ContactsQuery query$contacts_sdk_release4 = contactsProviderHelper3.getQuery$contacts_sdk_release();
                    ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), "sendFetchContactCallback-firstIf", "isFirstSync=" + zIsFirstSync$contacts_sdk_release + ", syncStartMode=" + syncStartMode$contacts_sdk_release4 + ", queryTypeEnum=" + queryType4 + ", remoteSyncInProgress=" + remoteSyncInProgress$contacts_sdk_release + ", query?.enrichmentQuery=" + ((query$contacts_sdk_release4 != null ? query$contacts_sdk_release4.getEnrichmentQuery() : null) != null), null, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                }
            } else {
                contactsProviderHelper = ContactsProviderHelper.INSTANCE;
                if (contactsProviderHelper.getLocalContactCount$contacts_sdk_release() <= 0) {
                    String unused4 = ContactsProviderHelper.TAG;
                    SyncStartMode syncStartMode$contacts_sdk_release5 = contactsProviderHelper.getSyncStartMode$contacts_sdk_release();
                    QueryType queryType5 = this.$queryTypeEnum;
                    Objects.toString(syncStartMode$contacts_sdk_release5);
                    Objects.toString(queryType5);
                    if (this.$queryTypeEnum == QueryType.FETCH_CONTACT_LAZILY) {
                        ContactUtil.INSTANCE.sendProfileData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                    } else {
                        ContactUtil.INSTANCE.sendMultipleQueriedData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                    }
                } else {
                    String unused5 = ContactsProviderHelper.TAG;
                    contactsSdk.getRemoteSyncInProgress$contacts_sdk_release();
                    SyncStartMode syncStartMode$contacts_sdk_release6 = contactsProviderHelper.getSyncStartMode$contacts_sdk_release();
                    QueryType queryType6 = this.$queryTypeEnum;
                    Objects.toString(syncStartMode$contacts_sdk_release6);
                    Objects.toString(queryType6);
                    booleanRef = new Ref.BooleanRef();
                    contactsQueryList$contacts_sdk_release = contactsProviderHelper.getContactsQueryList$contacts_sdk_release();
                    if (contactsQueryList$contacts_sdk_release != null) {
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
                        it2 = setEntrySet.iterator();
                        while (it2.hasNext()) {
                            if (((ContactsQuery) ((Map.Entry) it2.next()).getValue()).getEnrichmentQuery() != null) {
                                booleanRef.element = true;
                            }
                            arrayList.add(Unit.INSTANCE);
                        }
                    }
                    contactsProviderHelper2 = ContactsProviderHelper.INSTANCE;
                    if (contactsProviderHelper2.getEnrichmentContactCount$contacts_sdk_release() != 0) {
                        query$contacts_sdk_release = contactsProviderHelper2.getQuery$contacts_sdk_release();
                        if (query$contacts_sdk_release != null) {
                            enrichmentQuery = query$contacts_sdk_release.getEnrichmentQuery();
                        } else {
                            enrichmentQuery = null;
                        }
                        if (enrichmentQuery == null) {
                            boolean z10 = booleanRef.element;
                        }
                        contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                        Objects.toString(this.$queryTypeEnum);
                        String unused6 = ContactsProviderHelper.TAG;
                        contactsProviderHelper2.setFirstSync$contacts_sdk_release(false);
                        contactsProviderHelper2.setProfileSubListing$contacts_sdk_release(false);
                        contactsProviderHelper2.setCallbackAfterSync$contacts_sdk_release(false);
                        if (this.$queryTypeEnum == QueryType.FETCH_CONTACT_LAZILY) {
                            ContactUtil.INSTANCE.sendProfileData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                        } else {
                            ContactUtil.INSTANCE.sendMultipleQueriedData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                        }
                        contactsProviderHelper2.setCallbackAfterSync$contacts_sdk_release(false);
                    } else {
                        query$contacts_sdk_release2 = contactsProviderHelper2.getQuery$contacts_sdk_release();
                        if (query$contacts_sdk_release2 != null) {
                            enrichmentQuery2 = query$contacts_sdk_release2.getEnrichmentQuery();
                        } else {
                            enrichmentQuery2 = null;
                        }
                        if (enrichmentQuery2 == null) {
                        }
                        contactsProviderHelper2.setFirstSync$contacts_sdk_release(true);
                        String unused7 = ContactsProviderHelper.TAG;
                        contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                        Objects.toString(this.$queryTypeEnum);
                    }
                    if (FtRxP0tp.dUI84()) {
                        boolean zIsFirstSync$contacts_sdk_release2 = contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                        SyncStartMode syncStartMode$contacts_sdk_release7 = contactsProviderHelper2.getSyncStartMode$contacts_sdk_release();
                        QueryType queryType7 = this.$queryTypeEnum;
                        boolean remoteSyncInProgress$contacts_sdk_release2 = ContactsSdk.INSTANCE.getRemoteSyncInProgress$contacts_sdk_release();
                        ContactsQuery query$contacts_sdk_release5 = contactsProviderHelper2.getQuery$contacts_sdk_release();
                        if ((query$contacts_sdk_release5 != null ? query$contacts_sdk_release5.getEnrichmentQuery() : null) != null) {
                        }
                        ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), "sendFetchContactCallback", "isFirstSync=" + zIsFirstSync$contacts_sdk_release2 + ", syncStartMode=" + syncStartMode$contacts_sdk_release7 + ", queryTypeEnum=" + queryType7 + ", remoteSyncInProgress=" + remoteSyncInProgress$contacts_sdk_release2 + ", query?.enrichmentQuery=" + ((query$contacts_sdk_release5 != null ? query$contacts_sdk_release5.getEnrichmentQuery() : null) != null), null, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                    }
                    if (contactsProviderHelper2.isFirstSync$contacts_sdk_release()) {
                        contactsProviderHelper2.syncContactsRemote$contacts_sdk_release(this.$verticalId.name(), this.$queryTypeEnum);
                        String unused8 = ContactsProviderHelper.TAG;
                        Objects.toString(this.$queryTypeEnum);
                    }
                }
            }
        } else {
            contactsProviderHelper = ContactsProviderHelper.INSTANCE;
            if (contactsProviderHelper.getLocalContactCount$contacts_sdk_release() <= 0) {
                String unused9 = ContactsProviderHelper.TAG;
                SyncStartMode syncStartMode$contacts_sdk_release8 = contactsProviderHelper.getSyncStartMode$contacts_sdk_release();
                QueryType queryType8 = this.$queryTypeEnum;
                Objects.toString(syncStartMode$contacts_sdk_release8);
                Objects.toString(queryType8);
                if (this.$queryTypeEnum == QueryType.FETCH_CONTACT_LAZILY) {
                    ContactUtil.INSTANCE.sendProfileData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                } else {
                    ContactUtil.INSTANCE.sendMultipleQueriedData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                }
            } else {
                String unused10 = ContactsProviderHelper.TAG;
                contactsSdk.getRemoteSyncInProgress$contacts_sdk_release();
                SyncStartMode syncStartMode$contacts_sdk_release9 = contactsProviderHelper.getSyncStartMode$contacts_sdk_release();
                QueryType queryType9 = this.$queryTypeEnum;
                Objects.toString(syncStartMode$contacts_sdk_release9);
                Objects.toString(queryType9);
                booleanRef = new Ref.BooleanRef();
                contactsQueryList$contacts_sdk_release = contactsProviderHelper.getContactsQueryList$contacts_sdk_release();
                if (contactsQueryList$contacts_sdk_release != null && (setEntrySet = contactsQueryList$contacts_sdk_release.entrySet()) != null) {
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
                    it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        if (((ContactsQuery) ((Map.Entry) it2.next()).getValue()).getEnrichmentQuery() != null) {
                            booleanRef.element = true;
                        }
                        arrayList.add(Unit.INSTANCE);
                    }
                }
                contactsProviderHelper2 = ContactsProviderHelper.INSTANCE;
                if (contactsProviderHelper2.getEnrichmentContactCount$contacts_sdk_release() != 0) {
                    query$contacts_sdk_release = contactsProviderHelper2.getQuery$contacts_sdk_release();
                    if (query$contacts_sdk_release != null) {
                        enrichmentQuery = query$contacts_sdk_release.getEnrichmentQuery();
                    } else {
                        enrichmentQuery = null;
                    }
                    if (enrichmentQuery == null) {
                        boolean z11 = booleanRef.element;
                    }
                    contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                    Objects.toString(this.$queryTypeEnum);
                    String unused11 = ContactsProviderHelper.TAG;
                    contactsProviderHelper2.setFirstSync$contacts_sdk_release(false);
                    contactsProviderHelper2.setProfileSubListing$contacts_sdk_release(false);
                    contactsProviderHelper2.setCallbackAfterSync$contacts_sdk_release(false);
                    if (this.$queryTypeEnum == QueryType.FETCH_CONTACT_LAZILY) {
                        ContactUtil.INSTANCE.sendProfileData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                    } else {
                        ContactUtil.INSTANCE.sendMultipleQueriedData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                    }
                    contactsProviderHelper2.setCallbackAfterSync$contacts_sdk_release(false);
                } else {
                    query$contacts_sdk_release2 = contactsProviderHelper2.getQuery$contacts_sdk_release();
                    if (query$contacts_sdk_release2 != null) {
                        enrichmentQuery2 = query$contacts_sdk_release2.getEnrichmentQuery();
                    } else {
                        enrichmentQuery2 = null;
                    }
                    if (enrichmentQuery2 == null || booleanRef.element) {
                        contactsProviderHelper2.setFirstSync$contacts_sdk_release(true);
                        String unused12 = ContactsProviderHelper.TAG;
                        contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                        Objects.toString(this.$queryTypeEnum);
                    } else {
                        query$contacts_sdk_release = contactsProviderHelper2.getQuery$contacts_sdk_release();
                        if (query$contacts_sdk_release != null) {
                            enrichmentQuery = query$contacts_sdk_release.getEnrichmentQuery();
                        } else {
                            enrichmentQuery = null;
                        }
                        if (enrichmentQuery == null) {
                            boolean z12 = booleanRef.element;
                        }
                        contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                        Objects.toString(this.$queryTypeEnum);
                        String unused13 = ContactsProviderHelper.TAG;
                        contactsProviderHelper2.setFirstSync$contacts_sdk_release(false);
                        contactsProviderHelper2.setProfileSubListing$contacts_sdk_release(false);
                        contactsProviderHelper2.setCallbackAfterSync$contacts_sdk_release(false);
                        if (this.$queryTypeEnum == QueryType.FETCH_CONTACT_LAZILY) {
                            ContactUtil.INSTANCE.sendProfileData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                        } else {
                            ContactUtil.INSTANCE.sendMultipleQueriedData$contacts_sdk_release(100, ContactsErrorType.NO_ERROR, true, this.$verticalId.name(), this.$startTime, this.$isGrouping);
                        }
                        contactsProviderHelper2.setCallbackAfterSync$contacts_sdk_release(false);
                    }
                }
                if (FtRxP0tp.dUI84()) {
                    boolean zIsFirstSync$contacts_sdk_release3 = contactsProviderHelper2.isFirstSync$contacts_sdk_release();
                    SyncStartMode syncStartMode$contacts_sdk_release10 = contactsProviderHelper2.getSyncStartMode$contacts_sdk_release();
                    QueryType queryType10 = this.$queryTypeEnum;
                    boolean remoteSyncInProgress$contacts_sdk_release3 = ContactsSdk.INSTANCE.getRemoteSyncInProgress$contacts_sdk_release();
                    ContactsQuery query$contacts_sdk_release6 = contactsProviderHelper2.getQuery$contacts_sdk_release();
                    ContactUtil.INSTANCE.sendHawkEyeModel$contacts_sdk_release(this.$verticalId.name(), "sendFetchContactCallback", "isFirstSync=" + zIsFirstSync$contacts_sdk_release3 + ", syncStartMode=" + syncStartMode$contacts_sdk_release10 + ", queryTypeEnum=" + queryType10 + ", remoteSyncInProgress=" + remoteSyncInProgress$contacts_sdk_release3 + ", query?.enrichmentQuery=" + ((query$contacts_sdk_release6 != null ? query$contacts_sdk_release6.getEnrichmentQuery() : null) != null), null, null, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? 0 : 0, (480 & 128) != 0 ? 0 : 0, (480 & 256) != 0 ? "" : null);
                }
                if (contactsProviderHelper2.isFirstSync$contacts_sdk_release()) {
                    contactsProviderHelper2.syncContactsRemote$contacts_sdk_release(this.$verticalId.name(), this.$queryTypeEnum);
                    String unused14 = ContactsProviderHelper.TAG;
                    Objects.toString(this.$queryTypeEnum);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$sendFetchContactCallback$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
