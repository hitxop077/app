package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.ContactsSDKApplicationInterface;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.helper.ContactsConsentHelper;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.ups.listener.GetConsentListener;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.paytm.ups.repository.UpsConsentRepository;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016Je\u0010\u0006\u001a\u00020\u00072K\u0010\b\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016Je\u0010\u0011\u001a\u00020\u00072K\u0010\b\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016Je\u0010\u0012\u001a\u00020\u00072K\u0010\b\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/api/ContactsConsent;", "Lcom/paytm/contactsSdk/api/helper/ContactsConsentHelper;", "()V", "isMigrationInProgress", "", "checkLocalConsent", "getConsentFromLocalDB", "", "onConsentResultAvailable", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "userAcceptedConsent", "Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;", "contactsQueryCallback", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "contactsQuery", "getConsentFromLocalDBThenServer", "getConsentFromServer", "performConsentMigration", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactsConsent implements ContactsConsentHelper {
    public static final ContactsConsent INSTANCE = new ContactsConsent();
    private static boolean isMigrationInProgress;

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsConsent$getConsentFromLocalDB$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsConsent$getConsentFromLocalDB$1", f = "ContactsConsent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContactsQuery $contactsQuery;
        final /* synthetic */ ContactsQueryCallback $contactsQueryCallback;
        final /* synthetic */ Function3<Boolean, ContactsQueryCallback, ContactsQuery, Unit> $onConsentResultAvailable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> function3, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onConsentResultAvailable = function3;
            this.$contactsQueryCallback = contactsQueryCallback;
            this.$contactsQuery = contactsQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onConsentResultAvailable, this.$contactsQueryCallback, this.$contactsQuery, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, Boolean> mapCheckConsentsAvailable = UpsConsentRepository.INSTANCE.checkConsentsAvailable(ContactsConstant.INSTANCE.getGET_CONTACT_CONSENT_KEY_LIST());
            if (mapCheckConsentsAvailable.isEmpty()) {
                this.$onConsentResultAvailable.invoke(Boxing.boxBoolean(false), this.$contactsQueryCallback, this.$contactsQuery);
            } else {
                Function3<Boolean, ContactsQueryCallback, ContactsQuery, Unit> function3 = this.$onConsentResultAvailable;
                Boolean bool = mapCheckConsentsAvailable.get(ContactsConstant.CONTACTS_CONSENT_KEY);
                if (bool == null) {
                    throw new IllegalStateException("");
                }
                function3.invoke(Boxing.boxBoolean(bool.booleanValue()), this.$contactsQueryCallback, this.$contactsQuery);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.ContactsConsent$getConsentFromLocalDBThenServer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsConsent$getConsentFromLocalDBThenServer$1", f = "ContactsConsent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24191 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ContactsQuery $contactsQuery;
        final /* synthetic */ ContactsQueryCallback $contactsQueryCallback;
        final /* synthetic */ Function3<Boolean, ContactsQueryCallback, ContactsQuery, Unit> $onConsentResultAvailable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C24191(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> function3, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery, Continuation<? super C24191> continuation) {
            super(2, continuation);
            this.$onConsentResultAvailable = function3;
            this.$contactsQueryCallback = contactsQueryCallback;
            this.$contactsQuery = contactsQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C24191(this.$onConsentResultAvailable, this.$contactsQueryCallback, this.$contactsQuery, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, Boolean> mapCheckConsentsAvailable = UpsConsentRepository.INSTANCE.checkConsentsAvailable(ContactsConstant.INSTANCE.getGET_CONTACT_CONSENT_KEY_LIST());
            if (mapCheckConsentsAvailable.isEmpty()) {
                ContactsConsent.INSTANCE.getConsentFromServer(this.$onConsentResultAvailable, this.$contactsQueryCallback, this.$contactsQuery);
            } else {
                Function3<Boolean, ContactsQueryCallback, ContactsQuery, Unit> function3 = this.$onConsentResultAvailable;
                Boolean bool = mapCheckConsentsAvailable.get(ContactsConstant.CONTACTS_CONSENT_KEY);
                if (bool == null) {
                    throw new IllegalStateException("");
                }
                function3.invoke(Boxing.boxBoolean(bool.booleanValue()), this.$contactsQueryCallback, this.$contactsQuery);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24191) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private ContactsConsent() {
    }

    private final boolean performConsentMigration() {
        System.currentTimeMillis();
        final ContactsSDKApplicationInterface contactsSDKApplicationInterface$contacts_sdk_release = ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        System.currentTimeMillis();
        if (!isMigrationInProgress) {
            isMigrationInProgress = true;
            System.currentTimeMillis();
            ContactsProvider.INSTANCE.updateConsent(true, new UpdateConsentListener() { // from class: com.paytm.contactsSdk.api.ContactsConsent.performConsentMigration.1
                @Override // net.one97.paytm.ups.listener.UpdateConsentListener
                public void onConsentUpdated(boolean hasErrors, String consent, boolean updatedConsentValue) {
                    Intrinsics.checkNotNullParameter(consent, "consent");
                    booleanRef.element = !hasErrors;
                    if (!hasErrors) {
                        System.currentTimeMillis();
                        contactsSDKApplicationInterface$contacts_sdk_release.removeConsentStatusFromSmsSdk();
                        System.currentTimeMillis();
                    }
                    ContactsConsent.isMigrationInProgress = false;
                }
            }, CJRCommonNetworkCall.VerticalId.COMS);
        }
        return booleanRef.element;
    }

    @Override // com.paytm.contactsSdk.api.helper.ContactsConsentHelper
    public boolean checkLocalConsent() {
        Map<String, Boolean> mapCheckConsentsAvailable = UpsConsentRepository.INSTANCE.checkConsentsAvailable(ContactsConstant.INSTANCE.getGET_CONTACT_CONSENT_KEY_LIST());
        if (!mapCheckConsentsAvailable.containsKey(ContactsConstant.CONTACTS_CONSENT_KEY) || Intrinsics.areEqual(mapCheckConsentsAvailable.get(ContactsConstant.CONTACTS_CONSENT_KEY), Boolean.FALSE)) {
            return performConsentMigration();
        }
        if (mapCheckConsentsAvailable.isEmpty()) {
            return false;
        }
        Boolean bool = mapCheckConsentsAvailable.get(ContactsConstant.CONTACTS_CONSENT_KEY);
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("");
    }

    @Override // com.paytm.contactsSdk.api.helper.ContactsConsentHelper
    public void getConsentFromLocalDB(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> onConsentResultAvailable, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery) {
        Intrinsics.checkNotNullParameter(onConsentResultAvailable, "onConsentResultAvailable");
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eszJ2B0a(), null, new AnonymousClass1(onConsentResultAvailable, contactsQueryCallback, contactsQuery, null), 2, null);
    }

    @Override // com.paytm.contactsSdk.api.helper.ContactsConsentHelper
    public void getConsentFromLocalDBThenServer(Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> onConsentResultAvailable, ContactsQueryCallback contactsQueryCallback, ContactsQuery contactsQuery) {
        Intrinsics.checkNotNullParameter(onConsentResultAvailable, "onConsentResultAvailable");
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eszJ2B0a(), null, new C24191(onConsentResultAvailable, contactsQueryCallback, contactsQuery, null), 2, null);
    }

    @Override // com.paytm.contactsSdk.api.helper.ContactsConsentHelper
    public void getConsentFromServer(final Function3<? super Boolean, ? super ContactsQueryCallback, ? super ContactsQuery, Unit> onConsentResultAvailable, final ContactsQueryCallback contactsQueryCallback, final ContactsQuery contactsQuery) {
        Intrinsics.checkNotNullParameter(onConsentResultAvailable, "onConsentResultAvailable");
        Intrinsics.checkNotNullParameter(contactsQueryCallback, "contactsQueryCallback");
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        ContactsProvider.INSTANCE.getConsent$contacts_sdk_release(new GetConsentListener() { // from class: com.paytm.contactsSdk.api.ContactsConsent.getConsentFromServer.1
            @Override // net.one97.paytm.ups.listener.GetConsentListener
            public void onGetConsent(boolean hasErrors, Map<String, Boolean> consentMap) {
                Intrinsics.checkNotNullParameter(consentMap, "consentMap");
                Function3<Boolean, ContactsQueryCallback, ContactsQuery, Unit> function3 = onConsentResultAvailable;
                ContactsQueryCallback contactsQueryCallback2 = contactsQueryCallback;
                ContactsQuery contactsQuery2 = contactsQuery;
                if (consentMap.containsKey(ContactsConstant.CONTACTS_CONSENT_KEY)) {
                    Boolean bool = consentMap.get(ContactsConstant.CONTACTS_CONSENT_KEY);
                    if (bool == null) {
                        throw new IllegalStateException("");
                    }
                    function3.invoke(bool, contactsQueryCallback2, contactsQuery2);
                }
            }
        });
    }
}
