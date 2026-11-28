package com.paytm.contactsSdk.api.viewModel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsConsent;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactsSDKMetaInfoCallback;
import com.paytm.contactsSdk.api.model.ContactsSDKMetaInfo;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u0004J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0004J\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R)\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f0\u00190\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/paytm/contactsSdk/api/viewModel/ContactSyncViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/paytm/contactsSdk/api/callback/ContactsSDKMetaInfoCallback;", "<init>", "()V", "", "checkIfContactsSDKRemoteSyncEnabled", "checkIfContactsSDKLocalSyncEnabled", "updateConsent", "isConsentAvailable", "Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;", "contactsSDKMetaInfo", "onMetaInfoAvailable", "(Lcom/paytm/contactsSdk/api/model/ContactsSDKMetaInfo;)V", "Landroidx/lifecycle/AfGFIA;", "", "contactsSDKLocalSyncEnabled", "Landroidx/lifecycle/AfGFIA;", "getContactsSDKLocalSyncEnabled", "()Landroidx/lifecycle/AfGFIA;", "contactsSDKRemoteSyncEnabled", "getContactsSDKRemoteSyncEnabled", "Lcom/paytm/contactsSdk/api/model/ContactsSDKState;", "contactsSDKReadyLiveData", "getContactsSDKReadyLiveData", "", "", "consentUpdateLiveData", "getConsentUpdateLiveData", "localConsent", "getLocalConsent", Item.KEY_TAG, "Ljava/lang/String;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactSyncViewModel extends Q5YIo implements ContactsSDKMetaInfoCallback {
    private final AfGFIA contactsSDKLocalSyncEnabled = new AfGFIA();
    private final AfGFIA contactsSDKRemoteSyncEnabled = new AfGFIA();
    private final AfGFIA contactsSDKReadyLiveData = new AfGFIA();
    private final AfGFIA consentUpdateLiveData = new AfGFIA();
    private final AfGFIA localConsent = new AfGFIA();
    private final String tag = "ContactSyncViewModel";

    /* JADX INFO: renamed from: com.paytm.contactsSdk.api.viewModel.ContactSyncViewModel$isConsentAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.paytm.contactsSdk.api.viewModel.ContactSyncViewModel$isConsentAvailable$1", f = "ContactSyncViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactSyncViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContactSyncViewModel.this.getLocalConsent().postValue(Boxing.boxBoolean(ContactsConsent.INSTANCE.checkLocalConsent()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void checkIfContactsSDKLocalSyncEnabled() {
        this.contactsSDKLocalSyncEnabled.postValue(Boolean.valueOf(ContactsSdk.INSTANCE.isContactsSDKLocalSyncEnabled$contacts_sdk_release()));
    }

    public final void checkIfContactsSDKRemoteSyncEnabled() {
        this.contactsSDKRemoteSyncEnabled.postValue(Boolean.valueOf(ContactsSdk.INSTANCE.isContactsSDKRemoteSyncEnabled$contacts_sdk_release()));
    }

    public final AfGFIA getConsentUpdateLiveData() {
        return this.consentUpdateLiveData;
    }

    public final AfGFIA getContactsSDKLocalSyncEnabled() {
        return this.contactsSDKLocalSyncEnabled;
    }

    public final AfGFIA getContactsSDKReadyLiveData() {
        return this.contactsSDKReadyLiveData;
    }

    public final AfGFIA getContactsSDKRemoteSyncEnabled() {
        return this.contactsSDKRemoteSyncEnabled;
    }

    public final AfGFIA getLocalConsent() {
        return this.localConsent;
    }

    public final void isConsentAvailable() {
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.eszJ2B0a(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // com.paytm.contactsSdk.api.callback.ContactsSDKMetaInfoCallback
    public void onMetaInfoAvailable(ContactsSDKMetaInfo contactsSDKMetaInfo) {
        Intrinsics.checkNotNullParameter(contactsSDKMetaInfo, "contactsSDKMetaInfo");
        contactsSDKMetaInfo.toString();
    }

    public final void updateConsent() {
        ContactsProvider.INSTANCE.updateConsent(true, new UpdateConsentListener() { // from class: com.paytm.contactsSdk.api.viewModel.ContactSyncViewModel.updateConsent.1
            @Override // net.one97.paytm.ups.listener.UpdateConsentListener
            public void onConsentUpdated(boolean hasErrors, String consent, boolean updatedConsentValue) {
                Intrinsics.checkNotNullParameter(consent, "consent");
                if (hasErrors) {
                    ContactSyncViewModel.this.getConsentUpdateLiveData().postValue(MapsKt.emptyMap());
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(consent, Boolean.valueOf(updatedConsentValue));
                ContactSyncViewModel.this.getConsentUpdateLiveData().postValue(linkedHashMap);
            }
        }, CJRCommonNetworkCall.VerticalId.COMS);
    }
}
