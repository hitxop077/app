package net.one97.paytm.ups.manager;

import android.app.Application;
import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.ups.UpsSdk;
import net.one97.paytm.ups.db.ConsentItem;
import net.one97.paytm.ups.exception.UpsException;
import net.one97.paytm.ups.listener.ConsentListener;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.listener.UpdateSingleConsentListener;
import net.one97.paytm.ups.network.UpsNetwork;
import net.one97.paytm.ups.network.model.consent.ConsentRequestBody;
import net.one97.paytm.ups.network.model.consent.ConsentUpdateResponse;
import net.one97.paytm.ups.network.model.consent.MultiConsentRequestBody;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;
import net.one97.paytm.ups.network.model.consent.Request;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ:\u0010\u0006\u001a\u00020\u00072\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0011H\u0007J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0002J6\u0010\u0014\u001a\u00020\u00072\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u0011H\u0002J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J,\u0010\u0018\u001a\u00020\u00052\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u0010H\u0002J(\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fj\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u0001`\u0010H\u0002J@\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u001eH\u0002J>\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\"\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n`\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u001eH\u0002J.\u0010 \u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/paytm/ups/manager/ConsentUpdateManager;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "updateConsent", "", "consentKey", "isConsentOn", "", "immediateSync", "listener", "Lnet/one97/paytm/ups/listener/UpdateSingleConsentListener;", "consentKeyMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lnet/one97/paytm/ups/listener/UpdateMultiConsentListener;", "syncConsentsWithServer", "createSinglePutRequestAndCallUps", "createMultiPutRequestAndCallUps", "consentToUpdate", "createSinglePutRequestBody", "requestId", "createMultiPutRequestBody", "getAllUnSyncedConsents", "onConsentUpdateSuccess", "response", "Lcom/paytm/network/model/IJRPaytmDataModel;", "consentMap", "Lnet/one97/paytm/ups/listener/ConsentListener;", "updateDatabaseAndNotifyListener", "onConsentUpdateError", "statusCode", "", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConsentUpdateManager {
    private final String TAG;

    /* JADX INFO: renamed from: net.one97.paytm.ups.manager.ConsentUpdateManager$updateDatabaseAndNotifyListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "net.one97.paytm.ups.manager.ConsentUpdateManager$updateDatabaseAndNotifyListener$1", f = "ConsentUpdateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, Boolean> $consentMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HashMap<String, Boolean> map, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$consentMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$consentMap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HashMap<String, Boolean> map = this.$consentMap;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                arrayList.add(new ConsentItem(entry.getKey(), String.valueOf(entry.getValue().booleanValue()), true, null, 0L, 24, null));
            }
            DatabaseManager.INSTANCE.getDatabase().getUpsDao().insertConsentList(arrayList);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ConsentUpdateManager() {
        String simpleName = ConsentUpdateManager.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
    }

    private final void createMultiPutRequestAndCallUps(final HashMap<String, Boolean> consentToUpdate, final UpdateMultiConsentListener listener) throws UpsException.UpsNotInitializedException {
        String strCreateMultiPutRequestBody = createMultiPutRequestBody(consentToUpdate);
        Application applicationContext = UpsSdk.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            UpsNetwork upsNetwork = UpsNetwork.INSTANCE;
            Context applicationContext2 = applicationContext.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            PaytmCommonApiListener paytmCommonApiListener = new PaytmCommonApiListener() { // from class: net.one97.paytm.ups.manager.ConsentUpdateManager$createMultiPutRequestAndCallUps$1$1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int statusCode, IJRPaytmDataModel p10, NetworkCustomError p11) {
                    this.this$0.onConsentUpdateError(listener, statusCode, p10, p11);
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel response) {
                    String unused = this.this$0.TAG;
                    this.this$0.onConsentUpdateSuccess(response, consentToUpdate, listener);
                }
            };
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CJRCommonNetworkCall cJRCommonNetworkCallPutConsentNetworkCall = upsNetwork.putConsentNetworkCall(applicationContext2, paytmCommonApiListener, strCreateMultiPutRequestBody, string, true, true);
            if (cJRCommonNetworkCallPutConsentNetworkCall != null) {
                cJRCommonNetworkCallPutConsentNetworkCall.performNetworkRequest();
            }
        }
    }

    private final String createMultiPutRequestBody(HashMap<String, Boolean> consentToUpdate) {
        MultiConsentRequestBody multiConsentRequestBody = new MultiConsentRequestBody();
        for (Map.Entry<String, Boolean> entry : consentToUpdate.entrySet()) {
            multiConsentRequestBody.add(new Request(entry.getKey(), entry.getValue().booleanValue()));
        }
        multiConsentRequestBody.toString();
        String json = new Gson().toJson(multiConsentRequestBody);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private final void createSinglePutRequestAndCallUps(final String consentKey, final boolean isConsentOn, final UpdateSingleConsentListener listener) throws UpsException.UpsNotInitializedException {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strCreateSinglePutRequestBody = createSinglePutRequestBody(consentKey, isConsentOn, string);
        Application applicationContext = UpsSdk.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            UpsNetwork upsNetwork = UpsNetwork.INSTANCE;
            Context applicationContext2 = applicationContext.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            CJRCommonNetworkCall cJRCommonNetworkCallPutConsentNetworkCall = upsNetwork.putConsentNetworkCall(applicationContext2, new PaytmCommonApiListener() { // from class: net.one97.paytm.ups.manager.ConsentUpdateManager$createSinglePutRequestAndCallUps$1$1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int statusCode, IJRPaytmDataModel p10, NetworkCustomError p11) {
                    this.this$0.onConsentUpdateError(listener, statusCode, p10, p11);
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel response) {
                    String unused = this.this$0.TAG;
                    this.this$0.onConsentUpdateSuccess(response, MapsKt.hashMapOf(TuplesKt.to(consentKey, Boolean.valueOf(isConsentOn))), listener);
                }
            }, strCreateSinglePutRequestBody, string, false, true);
            if (cJRCommonNetworkCallPutConsentNetworkCall != null) {
                cJRCommonNetworkCallPutConsentNetworkCall.performNetworkRequest();
            }
        }
    }

    private final String createSinglePutRequestBody(String consentKey, boolean isConsentOn, String requestId) {
        ConsentRequestBody consentRequestBody = new ConsentRequestBody(new Request(consentKey, isConsentOn), requestId);
        consentRequestBody.toString();
        String json = new Gson().toJson(consentRequestBody);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private final HashMap<String, Boolean> getAllUnSyncedConsents() {
        HashMap<String, Boolean> map = new HashMap<>();
        List<ConsentItem> consentNeededToSyncWithServer = DatabaseManager.INSTANCE.getDatabase().getUpsDao().getConsentNeededToSyncWithServer(false);
        Objects.toString(consentNeededToSyncWithServer);
        for (ConsentItem consentItem : consentNeededToSyncWithServer) {
            map.put(consentItem.getConsentKey(), Boolean.valueOf(Boolean.parseBoolean(consentItem.getConsentValue())));
        }
        map.toString();
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConsentUpdateError(ConsentListener listener, int statusCode, IJRPaytmDataModel response, NetworkCustomError networkCustomError) {
        if (listener != null) {
            listener.onConsentUpdateFailure(false, response != null ? response.getNetworkResponse() : null, networkCustomError, Integer.valueOf(statusCode));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConsentUpdateSuccess(IJRPaytmDataModel response, HashMap<String, Boolean> consentMap, ConsentListener listener) {
        NetworkResponse networkResponse;
        NetworkResponse networkResponse2;
        Objects.toString(response);
        Integer numValueOf = null;
        if (response == null || (networkResponse2 = response.getNetworkResponse()) == null || networkResponse2.statusCode != 200) {
            if (listener != null) {
                NetworkResponse networkResponse3 = response != null ? response.getNetworkResponse() : null;
                if (response != null && (networkResponse = response.getNetworkResponse()) != null) {
                    numValueOf = Integer.valueOf(networkResponse.statusCode);
                }
                ConsentListener.DefaultImpls.onConsentUpdateFailure$default(listener, false, networkResponse3, null, numValueOf, 4, null);
                return;
            }
            return;
        }
        if ((response instanceof MultiPutConsentResponse) || (response instanceof ConsentUpdateResponse)) {
            updateDatabaseAndNotifyListener(response, consentMap, listener);
        } else if (listener != null) {
            NetworkResponse networkResponse4 = response.getNetworkResponse();
            NetworkResponse networkResponse5 = response.getNetworkResponse();
            ConsentListener.DefaultImpls.onConsentUpdateFailure$default(listener, false, networkResponse4, null, networkResponse5 != null ? Integer.valueOf(networkResponse5.statusCode) : null, 4, null);
        }
    }

    public static /* synthetic */ void syncConsentsWithServer$default(ConsentUpdateManager consentUpdateManager, UpdateMultiConsentListener updateMultiConsentListener, int i10, Object obj) throws UpsException.UpsNotInitializedException {
        if ((i10 & 1) != 0) {
            updateMultiConsentListener = null;
        }
        consentUpdateManager.syncConsentsWithServer(updateMultiConsentListener);
    }

    private final void updateDatabaseAndNotifyListener(IJRPaytmDataModel response, HashMap<String, Boolean> consentMap, ConsentListener listener) {
        Lx1jI.zDWsfFRp(UpsConsentRepository.INSTANCE.getCoroutineScope$ups_sdk_release(), null, null, new AnonymousClass1(consentMap, null), 3, null);
        if (listener instanceof UpdateMultiConsentListener) {
            Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse");
            ((UpdateMultiConsentListener) listener).onConsentUpdateSuccess(true, (MultiPutConsentResponse) response);
        } else if (listener instanceof UpdateSingleConsentListener) {
            Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.ups.network.model.consent.ConsentUpdateResponse");
            ((UpdateSingleConsentListener) listener).onConsentUpdateSuccess(true, (ConsentUpdateResponse) response);
        }
    }

    public final void syncConsentsWithServer(UpdateMultiConsentListener listener) throws UpsException.UpsNotInitializedException {
        HashMap<String, Boolean> allUnSyncedConsents = getAllUnSyncedConsents();
        if (allUnSyncedConsents != null) {
            createMultiPutRequestAndCallUps(allUnSyncedConsents, listener);
        } else if (listener != null) {
            listener.syncNotRequired();
        }
    }

    public final void updateConsent(String consentKey, boolean isConsentOn, boolean immediateSync, UpdateSingleConsentListener listener) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        DatabaseManager.INSTANCE.getDatabase().getUpsDao().insertConsent(new ConsentItem(consentKey, String.valueOf(isConsentOn), false, null, 0L, 24, null));
        if (immediateSync) {
            createSinglePutRequestAndCallUps(consentKey, isConsentOn, listener);
        } else {
            UpdateSingleConsentListener.DefaultImpls.onConsentUpdateSuccess$default(listener, false, null, 2, null);
        }
    }

    public final void updateConsent(HashMap<String, Boolean> consentKeyMap, boolean immediateSync, UpdateMultiConsentListener listener) {
        Intrinsics.checkNotNullParameter(consentKeyMap, "consentKeyMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Objects.toString(consentKeyMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Boolean> entry : consentKeyMap.entrySet()) {
            arrayList.add(new ConsentItem(entry.getKey(), String.valueOf(entry.getValue().booleanValue()), false, null, 0L, 24, null));
        }
        DatabaseManager.INSTANCE.getDatabase().getUpsDao().insertConsentList(arrayList);
        if (immediateSync) {
            createMultiPutRequestAndCallUps(consentKeyMap, listener);
        } else {
            UpdateMultiConsentListener.DefaultImpls.onConsentUpdateSuccess$default(listener, false, null, 2, null);
        }
    }
}
