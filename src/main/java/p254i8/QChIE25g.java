package p254i8;

import android.content.Context;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class QChIE25g implements Callable, PBNetworkCommonApiListener {
    public Context fdmP9GD;
    public boolean gmzPK;
    public final String njNibPNp;
    public UjGBKKw vo5p9AUA;
    public final CountDownLatch vskcqLTQ = new CountDownLatch(1);
    public final String xINpNt2d;
    public final String zYD7SXW6;

    public QChIE25g(String str, String str2, String str3) {
        this.njNibPNp = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (this.gmzPK) {
            eszJ2B0a();
        }
        return this.vo5p9AUA;
    }

    public final void eszJ2B0a() {
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        HashMap map = new HashMap(3);
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put("Content-Encoding", "gzip");
        String str = this.xINpNt2d;
        if (str != null) {
            map.put("authorization", "Basic " + str);
        }
        PBCommonNetworkCallBuilder type = new PBCommonNetworkCallBuilder().setContext(this.fdmP9GD).setUrl(this.njNibPNp).setRequestHeaders(map).setRequestBody(this.zYD7SXW6).setGzipRequestBody(true).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setVerticalId(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK).setScreenName("ERROR_SDK").setModel(new H8UuVVi()).setDefaultParamsNeeded(false).setForceReceiveUiThread(false).setPaytmBankCommonApiListener(this).setType(PBCommonNetworkCall.MethodType.POST);
        Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
        PBCommonNetworkCall pBCommonNetworkCallBuild = type.build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.performNetworkRequest();
        try {
            this.vskcqLTQ.await();
        } catch (InterruptedException e10) {
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            e10.getMessage();
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmBankDataModel, PBNetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(ijrPaytmBankDataModel, "ijrPaytmBankDataModel");
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.vo5p9AUA;
        Intrinsics.checkNotNull(ujGBKKw);
        ujGBKKw.getClass();
        UjGBKKw ujGBKKw2 = this.vo5p9AUA;
        Intrinsics.checkNotNull(ujGBKKw2);
        ujGBKKw2.eszJ2B0a = 1;
        this.vskcqLTQ.countDown();
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void onApiSuccess(PBNetworkDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof H8UuVVi) {
            H8UuVVi h8UuVVi = (H8UuVVi) model;
            UjGBKKw ujGBKKw = new UjGBKKw();
            this.vo5p9AUA = ujGBKKw;
            Intrinsics.checkNotNull(ujGBKKw);
            ujGBKKw.eszJ2B0a = h8UuVVi.getNetworkResponse().statusCode;
            try {
                UjGBKKw ujGBKKw2 = this.vo5p9AUA;
                Intrinsics.checkNotNull(ujGBKKw2);
                ujGBKKw2.aXYSYCVY = h8UuVVi.f3827a;
                PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
                UjGBKKw ujGBKKw3 = this.vo5p9AUA;
                Intrinsics.checkNotNull(ujGBKKw3);
                String str = ujGBKKw3.aXYSYCVY;
            } catch (Exception e10) {
                if (e10.getMessage() != null) {
                    e10.getMessage();
                }
                UjGBKKw ujGBKKw4 = this.vo5p9AUA;
                Intrinsics.checkNotNull(ujGBKKw4);
                ujGBKKw4.getClass();
            }
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            UjGBKKw ujGBKKw5 = this.vo5p9AUA;
            Intrinsics.checkNotNull(ujGBKKw5);
            int i10 = ujGBKKw5.eszJ2B0a;
        }
        this.vskcqLTQ.countDown();
    }
}
