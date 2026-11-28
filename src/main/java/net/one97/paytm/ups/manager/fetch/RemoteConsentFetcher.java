package net.one97.paytm.ups.manager.fetch;

import android.app.Application;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.ups.UpsSdk;
import net.one97.paytm.ups.db.ConsentItem;
import net.one97.paytm.ups.listener.ConsentFetchListener;
import net.one97.paytm.ups.manager.DatabaseManager;
import net.one97.paytm.ups.network.UpsNetwork;
import net.one97.paytm.ups.network.model.consent.ConsentStatus;
import net.one97.paytm.ups.network.model.consent.ConsentStatusPreference;
import net.one97.paytm.ups.network.model.consent.ConsentStatusResponse;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/ups/manager/fetch/RemoteConsentFetcher;", "Lnet/one97/paytm/ups/manager/fetch/ConsentFetch;", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "fetch", "", "consentKeys", "", "listener", "Lnet/one97/paytm/ups/listener/ConsentFetchListener;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConsentFetcher implements ConsentFetch {
    private final String TAG = RemoteConsentFetcher.class.getSimpleName();

    @Override // net.one97.paytm.ups.manager.fetch.ConsentFetch
    public void fetch(List<String> consentKeys, final ConsentFetchListener listener) {
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Application applicationContext = UpsSdk.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            UpsNetwork upsNetwork = UpsNetwork.INSTANCE;
            PaytmCommonApiListener paytmCommonApiListener = new PaytmCommonApiListener() { // from class: net.one97.paytm.ups.manager.fetch.RemoteConsentFetcher$fetch$1$1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int statusCode, IJRPaytmDataModel p10, NetworkCustomError p11) {
                    listener.onConsentFetchFailure(statusCode);
                    String unused = this.TAG;
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel response) {
                    Map mapEmptyMap;
                    List<ConsentStatusPreference> preferences;
                    if (!(response instanceof ConsentStatus)) {
                        String unused = this.TAG;
                        return;
                    }
                    ConsentStatus consentStatus = (ConsentStatus) response;
                    if (consentStatus.getNetworkResponse().statusCode != 200) {
                        String unused2 = this.TAG;
                        int i10 = consentStatus.getNetworkResponse().statusCode;
                        return;
                    }
                    String unused3 = this.TAG;
                    Objects.toString(response);
                    ConsentStatusResponse response2 = consentStatus.getResponse();
                    if (response2 == null || (preferences = response2.getPreferences()) == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        List<ConsentStatusPreference> list = preferences;
                        mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                        for (ConsentStatusPreference consentStatusPreference : list) {
                            Pair pair = TuplesKt.to(consentStatusPreference.getKey(), Boolean.valueOf(consentStatusPreference.getValue()));
                            mapEmptyMap.put(pair.getFirst(), pair.getSecond());
                        }
                    }
                    ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                    for (Map.Entry entry : mapEmptyMap.entrySet()) {
                        arrayList.add(new ConsentItem((String) entry.getKey(), String.valueOf(((Boolean) entry.getValue()).booleanValue()), true, null, 0L, 24, null));
                    }
                    DatabaseManager.INSTANCE.getDatabase().getUpsDao().insertConsentList(arrayList);
                    listener.onConsentFetchSuccess(consentStatus);
                }
            };
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CJRCommonNetworkCall consentNetworkCall = upsNetwork.getConsentNetworkCall(applicationContext, paytmCommonApiListener, consentKeys, string);
            if (consentNetworkCall != null) {
                consentNetworkCall.performNetworkRequest();
            }
        }
    }
}
