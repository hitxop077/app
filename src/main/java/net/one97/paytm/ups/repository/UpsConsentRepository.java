package net.one97.paytm.ups.repository;

import android.app.Application;
import com.google.gson.GsonBuilder;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.ups.UpsSdk;
import net.one97.paytm.ups.db.ConsentItem;
import net.one97.paytm.ups.db.UpsDao;
import net.one97.paytm.ups.listener.ConsentFetchListener;
import net.one97.paytm.ups.listener.GetConsentListener;
import net.one97.paytm.ups.listener.UpdateConsentListener;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.listener.UpdateSingleConsentListener;
import net.one97.paytm.ups.manager.ConsentUpdateManager;
import net.one97.paytm.ups.manager.DatabaseManager;
import net.one97.paytm.ups.manager.fetch.RemoteConsentFetcher;
import net.one97.paytm.ups.network.UpsNetwork;
import net.one97.paytm.ups.network.UpsNetworkHelper;
import net.one97.paytm.ups.network.model.consent.ConsentRequestBody;
import net.one97.paytm.ups.network.model.consent.ConsentStatus;
import net.one97.paytm.ups.network.model.consent.ConsentStatusPreference;
import net.one97.paytm.ups.network.model.consent.ConsentStatusResponse;
import net.one97.paytm.ups.network.model.consent.ConsentUpdatePreference;
import net.one97.paytm.ups.network.model.consent.ConsentUpdateResponse;
import net.one97.paytm.ups.network.model.consent.Request;
import net.one97.paytm.ups.network.model.consent.Response;
import net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\n\u0010\u0013J/\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0010\u0010\u0016J3\u0010\u0010\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u00172\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0010\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\u001d2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0005H\u0017¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lnet/one97/paytm/ups/repository/UpsConsentRepository;", "Lnet/one97/paytm/ups/repository/repoInterface/UpsConsentRepositoryInterface;", "<init>", "()V", "", "", "consentKeys", "Lnet/one97/paytm/ups/listener/GetConsentListener;", "listener", "", "getConsent", "(Ljava/util/List;Lnet/one97/paytm/ups/listener/GetConsentListener;)V", "consentKey", "", "isConsentOn", "Lnet/one97/paytm/ups/listener/UpdateConsentListener;", "updateConsent", "(Ljava/lang/String;ZLnet/one97/paytm/ups/listener/UpdateConsentListener;)V", "Lnet/one97/paytm/ups/listener/ConsentFetchListener;", "(Ljava/util/List;Lnet/one97/paytm/ups/listener/ConsentFetchListener;)V", "immediateSync", "Lnet/one97/paytm/ups/listener/UpdateSingleConsentListener;", "(Ljava/lang/String;ZZLnet/one97/paytm/ups/listener/UpdateSingleConsentListener;)V", "Ljava/util/HashMap;", "consentKeyMap", "Lnet/one97/paytm/ups/listener/UpdateMultiConsentListener;", "(Ljava/util/HashMap;ZLnet/one97/paytm/ups/listener/UpdateMultiConsentListener;)V", "syncConsentsWithServer", "(Lnet/one97/paytm/ups/listener/UpdateMultiConsentListener;)V", "", "checkConsentsAvailable", "(Ljava/util/List;)Ljava/util/Map;", "checkConsentValue", "(Ljava/lang/String;)Z", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlinx/coroutines/QLaNltKD;", "getCoroutineScope$ups_sdk_release", "()Lkotlinx/coroutines/QLaNltKD;", "setCoroutineScope$ups_sdk_release", "(Lkotlinx/coroutines/QLaNltKD;)V", "Lnet/one97/paytm/ups/manager/ConsentUpdateManager;", "consentUpdateManager$delegate", "Lkotlin/Lazy;", "getConsentUpdateManager", "()Lnet/one97/paytm/ups/manager/ConsentUpdateManager;", "consentUpdateManager", "Lnet/one97/paytm/ups/manager/fetch/RemoteConsentFetcher;", "remoteConsentFetcher$delegate", "getRemoteConsentFetcher", "()Lnet/one97/paytm/ups/manager/fetch/RemoteConsentFetcher;", "remoteConsentFetcher", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpsConsentRepository implements UpsConsentRepositoryInterface {
    private static final String TAG = "UpsConsentRepository";

    /* JADX INFO: renamed from: consentUpdateManager$delegate, reason: from kotlin metadata */
    private static final Lazy consentUpdateManager;

    /* JADX INFO: renamed from: remoteConsentFetcher$delegate, reason: from kotlin metadata */
    private static final Lazy remoteConsentFetcher;
    public static final UpsConsentRepository INSTANCE = new UpsConsentRepository();
    private static QLaNltKD coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());

    /* JADX INFO: renamed from: net.one97.paytm.ups.repository.UpsConsentRepository$getConsent$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "net.one97.paytm.ups.repository.UpsConsentRepository$getConsent$2", f = "UpsConsentRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $consentKeys;
        final /* synthetic */ ConsentFetchListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<String> list, ConsentFetchListener consentFetchListener, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$consentKeys = list;
            this.$listener = consentFetchListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$consentKeys, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpsConsentRepository.INSTANCE.getRemoteConsentFetcher().fetch(this.$consentKeys, this.$listener);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.ups.repository.UpsConsentRepository$updateConsent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "net.one97.paytm.ups.repository.UpsConsentRepository$updateConsent$2", f = "UpsConsentRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27212 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $consentKey;
        final /* synthetic */ boolean $immediateSync;
        final /* synthetic */ boolean $isConsentOn;
        final /* synthetic */ UpdateSingleConsentListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27212(String str, boolean z10, boolean z11, UpdateSingleConsentListener updateSingleConsentListener, Continuation<? super C27212> continuation) {
            super(2, continuation);
            this.$consentKey = str;
            this.$isConsentOn = z10;
            this.$immediateSync = z11;
            this.$listener = updateSingleConsentListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27212(this.$consentKey, this.$isConsentOn, this.$immediateSync, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpsConsentRepository.INSTANCE.getConsentUpdateManager().updateConsent(this.$consentKey, this.$isConsentOn, this.$immediateSync, this.$listener);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27212) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.ups.repository.UpsConsentRepository$updateConsent$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "net.one97.paytm.ups.repository.UpsConsentRepository$updateConsent$3", f = "UpsConsentRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, Boolean> $consentKeyMap;
        final /* synthetic */ boolean $immediateSync;
        final /* synthetic */ UpdateMultiConsentListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(HashMap<String, Boolean> map, boolean z10, UpdateMultiConsentListener updateMultiConsentListener, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$consentKeyMap = map;
            this.$immediateSync = z10;
            this.$listener = updateMultiConsentListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$consentKeyMap, this.$immediateSync, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpsConsentRepository.INSTANCE.getConsentUpdateManager().updateConsent(this.$consentKeyMap, this.$immediateSync, this.$listener);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        UpsSdk.INSTANCE.getApplicationContext();
        consentUpdateManager = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.ups.repository.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpsConsentRepository.consentUpdateManager_delegate$lambda$0();
            }
        });
        remoteConsentFetcher = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.ups.repository.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpsConsentRepository.remoteConsentFetcher_delegate$lambda$1();
            }
        });
    }

    private UpsConsentRepository() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConsentUpdateManager consentUpdateManager_delegate$lambda$0() {
        return new ConsentUpdateManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConsentUpdateManager getConsentUpdateManager() {
        return (ConsentUpdateManager) consentUpdateManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoteConsentFetcher getRemoteConsentFetcher() {
        return (RemoteConsentFetcher) remoteConsentFetcher.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteConsentFetcher remoteConsentFetcher_delegate$lambda$1() {
        return new RemoteConsentFetcher();
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public boolean checkConsentValue(String consentKey) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        List<ConsentItem> consent = DatabaseManager.INSTANCE.getDatabase().getUpsDao().getConsent(consentKey);
        return consentKey.length() != 0 && !consent.isEmpty() && Boolean.parseBoolean(String.valueOf(consent.get(0).getConsentValue())) && consent.get(0).getSyncedWithServer();
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public Map<String, Boolean> checkConsentsAvailable(List<String> consentKeys) {
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        HashMap map = new HashMap();
        UpsDao upsDao = DatabaseManager.INSTANCE.getDatabase().getUpsDao();
        Objects.toString(upsDao.getAllAvailableConsent());
        for (ConsentItem consentItem : upsDao.getAllAvailableConsent()) {
            if (consentKeys.contains(consentItem.getConsentKey())) {
                map.put(consentItem.getConsentKey(), Boolean.valueOf(Boolean.parseBoolean(String.valueOf(consentItem.getConsentValue()))));
            }
        }
        map.toString();
        return map;
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public void getConsent(List<String> consentKeys, final GetConsentListener listener) {
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Application applicationContext = UpsSdk.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            listener.onGetConsent(true, MapsKt.emptyMap());
            return;
        }
        UpsNetwork upsNetwork = UpsNetwork.INSTANCE;
        PaytmCommonApiListener paytmCommonApiListener = new PaytmCommonApiListener() { // from class: net.one97.paytm.ups.repository.UpsConsentRepository$getConsent$1$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int statusCode, IJRPaytmDataModel p10, NetworkCustomError p11) {
                listener.onGetConsent(true, MapsKt.emptyMap());
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel response) {
                if (response instanceof ConsentStatus) {
                    ConsentStatus consentStatus = (ConsentStatus) response;
                    if (consentStatus.getNetworkResponse().statusCode != 200) {
                        int i10 = consentStatus.getNetworkResponse().statusCode;
                        return;
                    }
                    HashMap map = new HashMap();
                    ConsentStatusResponse response2 = consentStatus.getResponse();
                    List<ConsentStatusPreference> preferences = response2 != null ? response2.getPreferences() : null;
                    if (preferences != null) {
                        for (ConsentStatusPreference consentStatusPreference : preferences) {
                            map.put(consentStatusPreference.getKey(), Boolean.valueOf(consentStatusPreference.getValue()));
                            DatabaseManager.INSTANCE.getDatabase().getUpsDao().insertConsent(new ConsentItem(consentStatusPreference.getKey(), String.valueOf(consentStatusPreference.getValue()), true, null, 0L, 24, null));
                        }
                    }
                    listener.onGetConsent(false, map);
                    Objects.toString(response);
                }
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CJRCommonNetworkCall consentNetworkCall = upsNetwork.getConsentNetworkCall(applicationContext, paytmCommonApiListener, consentKeys, string);
        if (consentNetworkCall != null) {
            consentNetworkCall.performNetworkRequest();
        } else {
            listener.onGetConsent(true, MapsKt.emptyMap());
        }
    }

    public final QLaNltKD getCoroutineScope$ups_sdk_release() {
        return coroutineScope;
    }

    public final void setCoroutineScope$ups_sdk_release(QLaNltKD qLaNltKD) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<set-?>");
        coroutineScope = qLaNltKD;
    }

    public final void syncConsentsWithServer(UpdateMultiConsentListener listener) {
        getConsentUpdateManager().syncConsentsWithServer(listener);
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public void updateConsent(final String consentKey, final boolean isConsentOn, final UpdateConsentListener listener) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Application applicationContext = UpsSdk.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            listener.onConsentUpdated(true, consentKey, isConsentOn);
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String json = new GsonBuilder().create().toJson(new ConsentRequestBody(new Request(consentKey, isConsentOn), string));
        UpsNetwork upsNetwork = UpsNetwork.INSTANCE;
        PaytmCommonApiListener paytmCommonApiListener = new PaytmCommonApiListener() { // from class: net.one97.paytm.ups.repository.UpsConsentRepository$updateConsent$1$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int statusCode, IJRPaytmDataModel p10, NetworkCustomError p11) {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new UpsConsentRepository$updateConsent$1$1$handleErrorCode$1(consentKey, isConsentOn, null), 3, null);
                listener.onConsentUpdated(true, consentKey, isConsentOn);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel response) {
                ConsentUpdatePreference preference;
                ConsentUpdatePreference preference2;
                ConsentUpdatePreference preference3;
                if (response instanceof ConsentUpdateResponse) {
                    ConsentUpdateResponse consentUpdateResponse = (ConsentUpdateResponse) response;
                    if (consentUpdateResponse.getNetworkResponse().statusCode != 200) {
                        int i10 = consentUpdateResponse.getNetworkResponse().statusCode;
                        return;
                    }
                    Response response2 = consentUpdateResponse.getResponse();
                    if (response2 != null && (preference3 = response2.getPreference()) != null) {
                        preference3.getKey();
                    }
                    byte[] data = consentUpdateResponse.getNetworkResponse().data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    new String(data, charsetForName);
                    Response response3 = consentUpdateResponse.getResponse();
                    Boolean boolValueOf = null;
                    String strValueOf = String.valueOf((response3 == null || (preference2 = response3.getPreference()) == null) ? null : preference2.getKey());
                    Response response4 = consentUpdateResponse.getResponse();
                    if (response4 != null && (preference = response4.getPreference()) != null) {
                        boolValueOf = Boolean.valueOf(preference.getValue());
                    }
                    ConsentItem consentItem = new ConsentItem(strValueOf, String.valueOf(boolValueOf), true, null, 0L, 24, null);
                    UpsDao upsDao = DatabaseManager.INSTANCE.getDatabase().getUpsDao();
                    upsDao.insertConsent(consentItem);
                    Objects.toString(upsDao.getAllAvailableConsent());
                    listener.onConsentUpdated(false, consentItem.getConsentKey(), Boolean.parseBoolean(String.valueOf(consentItem.getConsentValue())));
                }
            }
        };
        Intrinsics.checkNotNull(json);
        CJRCommonNetworkCall cJRCommonNetworkCallPutConsentNetworkCall$default = UpsNetworkHelper.DefaultImpls.putConsentNetworkCall$default(upsNetwork, applicationContext, paytmCommonApiListener, json, string, false, false, 32, null);
        if (cJRCommonNetworkCallPutConsentNetworkCall$default != null) {
            cJRCommonNetworkCallPutConsentNetworkCall$default.performNetworkRequest();
        }
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public void getConsent(List<String> consentKeys, ConsentFetchListener listener) {
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Objects.toString(consentKeys);
        Lx1jI.zDWsfFRp(coroutineScope, null, null, new AnonymousClass2(consentKeys, listener, null), 3, null);
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public void updateConsent(String consentKey, boolean isConsentOn, boolean immediateSync, UpdateSingleConsentListener listener) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lx1jI.zDWsfFRp(coroutineScope, null, null, new C27212(consentKey, isConsentOn, immediateSync, listener, null), 3, null);
    }

    @Override // net.one97.paytm.ups.repository.repoInterface.UpsConsentRepositoryInterface
    public void updateConsent(HashMap<String, Boolean> consentKeyMap, boolean immediateSync, UpdateMultiConsentListener listener) {
        Intrinsics.checkNotNullParameter(consentKeyMap, "consentKeyMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Objects.toString(consentKeyMap);
        Lx1jI.zDWsfFRp(coroutineScope, null, null, new AnonymousClass3(consentKeyMap, immediateSync, listener, null), 3, null);
    }
}
