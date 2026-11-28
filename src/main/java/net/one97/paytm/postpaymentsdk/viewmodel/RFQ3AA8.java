package net.one97.paytm.postpaymentsdk.viewmodel;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentPrefetchSource;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements VaiTyLF {
    public static final PNhZ1c bBHqyf;
    public static final Lazy cOkM2;
    public static String ca3iT;
    public static final AfGFIA dNE3s;
    public static String fdmP9GD;
    public static boolean i2VlO;
    public static SFContainer pz7TsV;
    public static final Lazy sRtu3PUY;
    public static SFContainer vo5p9AUA;
    public static boolean vskcqLTQ;
    public static PostPaymentPrefetchSource xINpNt2d;
    public static final N1vNRFSd xnFvJEz;
    public static final int ytgMq;
    public static boolean zYD7SXW6;
    public static PostPaymentPrefetchSource zigsCJW;
    public static final RFQ3AA8 njNibPNp = new RFQ3AA8();
    public static final AfGFIA gmzPK = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFContainer sFContainer = RFQ3AA8.pz7TsV;
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("processingAdsContainer");
                sFContainer = null;
            }
            SFContainer sFContainer2 = sFContainer;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            SFContainer.DefaultImpls.getStoreFrontReponseFromUrl$default(sFContainer2, rfq3aa8.mTWLV(), null, null, null, 14, null);
            rfq3aa8.mTWLV();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SFDataObserver {
        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return false;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            rfq3aa8.mK94T("response_failed");
            rfq3aa8.wtGiK9b(false);
            rfq3aa8.eImdmIyv(null);
            if (th2 != null) {
                th2.getLocalizedMessage();
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            rfq3aa8.mK94T("response_received");
            rfq3aa8.wtGiK9b(false);
            SFContainer sFContainer = RFQ3AA8.pz7TsV;
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("processingAdsContainer");
                sFContainer = null;
            }
            rfq3aa8.eImdmIyv(sFContainer.getPreviousHomeResponse());
            data.getRvWidgets().size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SFDataObserver {
        @Override // net.one97.storefront.client.SFDataObserver
        public boolean isAutoRenderEnabled() {
            return false;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable th2) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            rfq3aa8.eTQUrp("response_failed");
            rfq3aa8.rJCQt16().setValue(null);
            if (th2 != null) {
                th2.getLocalizedMessage();
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) throws wndzh.MY3jR {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            rfq3aa8.eTQUrp("response_received");
            rfq3aa8.jdF33N(data);
            AfGFIA afGFIARJCQt16 = rfq3aa8.rJCQt16();
            SFContainer sFContainer = RFQ3AA8.vo5p9AUA;
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                sFContainer = null;
            }
            afGFIARJCQt16.setValue(sFContainer.getPreviousHomeResponse());
            data.getRvWidgets().size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements VaiTyLF {
        @Override // androidx.lifecycle.VaiTyLF
        public PNhZ1c getViewModelStore() {
            return RFQ3AA8.bBHqyf;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.viewmodel.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1938RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public C1938RFQ3AA8(Continuation<? super C1938RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1938RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.njNibPNp;
            rfq3aa8.nyeBEo(true);
            SFContainer sFContainer = RFQ3AA8.vo5p9AUA;
            if (sFContainer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                sFContainer = null;
            }
            SFContainer.DefaultImpls.getStoreFrontReponseFromUrl$default(sFContainer, rfq3aa8.jAM6dcNA(), null, null, null, 14, null);
            rfq3aa8.jAM6dcNA();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1938RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        PostPaymentPrefetchSource postPaymentPrefetchSource = PostPaymentPrefetchSource.NONE;
        xINpNt2d = postPaymentPrefetchSource;
        fdmP9GD = "";
        dNE3s = new AfGFIA();
        zigsCJW = postPaymentPrefetchSource;
        ca3iT = "";
        bBHqyf = new PNhZ1c();
        xnFvJEz = new N1vNRFSd();
        cOkM2 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.qLLw0g();
            }
        });
        sRtu3PUY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.c1pvtY();
            }
        });
        ytgMq = 8;
    }

    public static /* synthetic */ void bsO5Vo(RFQ3AA8 rfq3aa8, PostPaymentPrefetchSource postPaymentPrefetchSource, PPSTxnChannel pPSTxnChannel, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        rfq3aa8.n84TFkA9(postPaymentPrefetchSource, pPSTxnChannel, str);
    }

    public static final LNd998w c1pvtY() {
        return new LNd998w();
    }

    public static final MY3jR qLLw0g() {
        return new MY3jR();
    }

    public final void eImdmIyv(HomeResponse homeResponse) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            dNE3s.setValue(homeResponse);
        } else {
            dNE3s.postValue(homeResponse);
        }
    }

    public final void eTQUrp(String labelOne) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(labelOne, "labelOne");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener == null || (applicationContext = ppsListener.getApplicationContext()) == null) {
            return;
        }
        new AnalyticsEventBuilder("Pulse PPS Data Manger  is called with label:=" + labelOne).action("success_prefetch").screenName("new_mt_post_txn_screen_sdk").verticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).label(1, labelOne).label(2, xINpNt2d.name()).send(applicationContext);
    }

    @Override // androidx.lifecycle.VaiTyLF
    public PNhZ1c getViewModelStore() {
        return new PNhZ1c();
    }

    public final String jAM6dcNA() {
        return fdmP9GD;
    }

    public final void jdF33N(SanitizedResponseModel sanitizedResponseModel) throws wndzh.MY3jR {
        boolean z10 = false;
        vskcqLTQ = false;
        List<View> rvWidgets = sanitizedResponseModel.getRvWidgets();
        if (rvWidgets != null) {
            List<View> list = rvWidgets;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (View view : list) {
                    view.getType();
                    if (Intrinsics.areEqual(view.getType(), "banner-curtain")) {
                        z10 = true;
                        break;
                    }
                }
            }
            vskcqLTQ = z10;
            if (z10) {
                njNibPNp.rjljd6i("banner_curtain_displayed", "new_mt_post_txn_screen_sdk");
            } else {
                njNibPNp.rjljd6i("banner_curtain_not_displayed", "new_mt_post_txn_screen_sdk");
            }
        }
        q1ORKN("isAdsTakeOver: " + vskcqLTQ + " && prefetchStartingPoint: " + xINpNt2d);
    }

    public final void mK94T(String labelOne) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(labelOne, "labelOne");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener == null || (applicationContext = ppsListener.getApplicationContext()) == null) {
            return;
        }
        new AnalyticsEventBuilder("Pulse PPS Processing Ads prefetch label:=" + labelOne).action("success_prefetch").screenName("new_mt_post_txn_screen_sdk").verticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).label(1, "processing_ads_" + labelOne).label(2, zigsCJW.name()).send(applicationContext);
    }

    public final String mTWLV() {
        return ca3iT;
    }

    public final synchronized void n84TFkA9(PostPaymentPrefetchSource prefetchStartingSource, PPSTxnChannel txnChannel, String str) {
        Context applicationContext;
        try {
            Intrinsics.checkNotNullParameter(prefetchStartingSource, "prefetchStartingSource");
            Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
            prefetchStartingSource.name();
            Objects.toString(txnChannel);
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            if (ppsListener != null && (applicationContext = ppsListener.getApplicationContext()) != null) {
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                if (o5z56vt6.q621agW(applicationContext, prefetchStartingSource)) {
                    xINpNt2d = prefetchStartingSource;
                    fdmP9GD = (str == null || StringsKt.isBlank(str)) ? o5z56vt6.hFmLjv(applicationContext) : o5z56vt6.nyeBEo(applicationContext, str);
                    if (vo5p9AUA == null) {
                        prefetchStartingSource.toString();
                        SFManager.Companion companion = SFManager.INSTANCE;
                        RFQ3AA8 rfq3aa8 = njNibPNp;
                        String str2 = fdmP9GD;
                        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
                        String value = verticalId.value;
                        Intrinsics.checkNotNullExpressionValue(value, "value");
                        VRequestModel vRequestModel = new VRequestModel("v1", false, null, null, new MetaDetails(PostPaymentConstants.HAWK_PPS_SCREEN), 14, null);
                        vRequestModel.setHomeExpEnabled(true);
                        vRequestModel.setPaytmColorsSupported(true);
                        Unit unit = Unit.INSTANCE;
                        SFContainer companion2 = companion.getInstance(rfq3aa8, new SFContainerModel(str2, value, verticalId, (SFUtils.BannerOrientation) null, 0, vRequestModel, 24, (DefaultConstructorMarker) null));
                        vo5p9AUA = companion2;
                        if (companion2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("container");
                            companion2 = null;
                        }
                        companion2.attachObserver(rfq3aa8.uTIfLNK0(), false);
                        o5z56vt6.updateVerticalSFCacheData(txnChannel);
                    } else {
                        prefetchStartingSource.toString();
                    }
                    if (zYD7SXW6) {
                        prefetchStartingSource.toString();
                    } else {
                        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new C1938RFQ3AA8(null), 3, null);
                    }
                } else {
                    prefetchStartingSource.toString();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void nyeBEo(boolean z10) {
        zYD7SXW6 = z10;
    }

    public final boolean oZ7qYn() {
        return zYD7SXW6;
    }

    public final synchronized void oyaOvpOs() {
        Context applicationContext;
        try {
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            if (ppsListener != null && (applicationContext = ppsListener.getApplicationContext()) != null) {
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                if (!o5z56vt6.iH2Sq1o7(applicationContext)) {
                    return;
                }
                RFQ3AA8 rfq3aa8 = njNibPNp;
                rfq3aa8.eImdmIyv(null);
                ca3iT = o5z56vt6.jQ1un5PA(applicationContext);
                if (pz7TsV == null) {
                    SFManager.Companion companion = SFManager.INSTANCE;
                    N1vNRFSd n1vNRFSd = xnFvJEz;
                    String str = ca3iT;
                    CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
                    String value = verticalId.value;
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    VRequestModel vRequestModel = new VRequestModel("v1", false, null, null, new MetaDetails(PostPaymentConstants.HAWK_PPS_SCREEN), 14, null);
                    vRequestModel.setHomeExpEnabled(true);
                    vRequestModel.setPaytmColorsSupported(true);
                    Unit unit = Unit.INSTANCE;
                    SFContainer companion2 = companion.getInstance(n1vNRFSd, new SFContainerModel(str, value, verticalId, (SFUtils.BannerOrientation) null, 0, vRequestModel, 24, (DefaultConstructorMarker) null));
                    pz7TsV = companion2;
                    if (companion2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("processingAdsContainer");
                        companion2 = null;
                    }
                    companion2.attachObserver(rfq3aa8.uYRSwDm(), false);
                }
                i2VlO = true;
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AAnYcst(null), 3, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void q1ORKN(String str) throws wndzh.MY3jR {
        Context applicationContext;
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener == null || (applicationContext = ppsListener.getApplicationContext()) == null) {
            return;
        }
        net.one97.paytm.postpaymentsdk.util.RFQ3AA8.zDWsfFRp(net.one97.paytm.postpaymentsdk.util.RFQ3AA8.eszJ2B0a, applicationContext, "new_mt_post_txn_screen_sdk", PostPaymentConstants.HAWK_PPS_FLOW_FRAGMENT, str, null, null, null, 112, null);
    }

    public final AfGFIA rJCQt16() {
        return gmzPK;
    }

    public final void rjljd6i(String str, String str2) {
        Context applicationContext;
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener == null || (applicationContext = ppsListener.getApplicationContext()) == null) {
            return;
        }
        new AnalyticsEventBuilder("").action(str).screenName(str2).verticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).send(applicationContext);
    }

    public final boolean rtsRj() {
        return vskcqLTQ;
    }

    public final boolean sMxPLer() {
        return i2VlO;
    }

    public final MY3jR uTIfLNK0() {
        return (MY3jR) cOkM2.getValue();
    }

    public final LNd998w uYRSwDm() {
        return (LNd998w) sRtu3PUY.getValue();
    }

    public final void wtGiK9b(boolean z10) {
        i2VlO = z10;
    }

    public final AfGFIA yxejkub() {
        return dNE3s;
    }

    public final void zPJpxWz() {
        i2VlO = false;
        eImdmIyv(null);
    }
}
