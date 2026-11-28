package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/helper/MallNetworkManager;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getTAG", "()Ljava/lang/String;", "performNetworkCall", "", "context", "Landroid/content/Context;", "type", "Lnet/one97/paytm/dynamic/module/mall/communicator/helper/MallNetworkManager$MethodType;", "url", ScanNPayPaymentsConstants.BODY, SFAsyncDataSourceManager.DESTINATION_HEADER, "", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "callback", "Lnet/one97/paytm/dynamic/module/mall/communicator/helper/NetworkCallback;", "MethodType", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MallNetworkManager {
    public static final int $stable = 0;
    public static final MallNetworkManager INSTANCE = new MallNetworkManager();
    private static final String TAG = "MallNetworkManager";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/helper/MallNetworkManager$MethodType;", "", "value", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "<init>", "(Ljava/lang/String;ILcom/paytm/network/CJRCommonNetworkCall$MethodType;)V", "getValue", "()Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "GET", "POST", "PUT", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum MethodType {
        GET(CJRCommonNetworkCall.MethodType.GET),
        POST(CJRCommonNetworkCall.MethodType.POST),
        PUT(CJRCommonNetworkCall.MethodType.PUT);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final CJRCommonNetworkCall.MethodType value;

        MethodType(CJRCommonNetworkCall.MethodType methodType) {
            this.value = methodType;
        }

        public static EnumEntries<MethodType> getEntries() {
            return $ENTRIES;
        }

        public final CJRCommonNetworkCall.MethodType getValue() {
            return this.value;
        }
    }

    private MallNetworkManager() {
    }

    @JvmStatic
    public static final void performNetworkCall(final Context context, final MethodType type, final String url, final String body, final Map<String, String> header, final IJRPaytmDataModel model, final NetworkCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.paytm.utility.storage.MY3jR.eszJ2B0a(new Function0() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MallNetworkManager.performNetworkCall$lambda$0(url, context, type, body, header, model, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit performNetworkCall$lambda$0(final String str, Context context, MethodType methodType, String str2, Map map, IJRPaytmDataModel iJRPaytmDataModel, final NetworkCallback networkCallback) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            CJRCommonNetworkCallBuilder screenName = new CJRCommonNetworkCallBuilder().setContext(context).setType(methodType.getValue()).setUrl(str).setRequestBody(str2).setRequestHeaders(map).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.paytm.dynamic.module.mall.communicator.helper.MallNetworkManager$performNetworkCall$1$listener$1
                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void handleErrorCode(int statusCode, IJRPaytmDataModel model, NetworkCustomError error) {
                    MallNetworkManager.INSTANCE.getTAG();
                    networkCallback.handleErrorCode(statusCode, model, error);
                    countDownLatch.countDown();
                }

                @Override // com.paytm.network.listener.PaytmCommonApiListener
                public void onApiSuccess(IJRPaytmDataModel model) {
                    MallNetworkManager.INSTANCE.getTAG();
                    networkCallback.onApiSuccess(model);
                    countDownLatch.countDown();
                }
            }).setModel(iJRPaytmDataModel).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.MALL).setScreenName("mall");
            if (!TextUtils.isEmpty(Uri.parse(str).getQueryParameter("client"))) {
                screenName.setDefaultParamsNeeded(false);
            }
            screenName.build().performNetworkRequest();
            countDownLatch.await();
        } catch (Exception e10) {
            e10.getMessage();
            if (((int) countDownLatch.getCount()) == 1) {
                countDownLatch.countDown();
            }
        }
        return Unit.INSTANCE;
    }

    public final String getTAG() {
        return TAG;
    }
}
