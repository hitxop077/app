package p069c5;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements Callable, PaytmCommonApiListener {
    public Context fdmP9GD;
    public boolean gmzPK;
    public String njNibPNp;
    public C0781MY3jR vo5p9AUA;
    public CountDownLatch vskcqLTQ = new CountDownLatch(1);
    public String xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: renamed from: c5.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0781MY3jR {
        public String aXYSYCVY;
        public Throwable eLbhX59K;
        public int eszJ2B0a;

        public C0781MY3jR() {
        }
    }

    public MY3jR(String str, String str2, String str3) {
        this.njNibPNp = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = str3;
    }

    public static MY3jR eLbhX59K(Context context, String str, String str2, String str3) {
        MY3jR mY3jR = new MY3jR(str, str2, str3);
        mY3jR.gmzPK = true;
        mY3jR.fdmP9GD = context;
        return mY3jR;
    }

    public final void aXYSYCVY() {
        HashMap map = new HashMap(3);
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put("Content-Encoding", "gzip");
        if (this.xINpNt2d != null) {
            map.put("authorization", "Basic " + this.xINpNt2d);
        }
        new CJRCommonNetworkCallBuilder().setContext(this.fdmP9GD).setUrl(this.njNibPNp).setRequestHeaders(map).setRequestBody(this.zYD7SXW6).setGzipRequestBody(true).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setVerticalId(CJRCommonNetworkCall.VerticalId.ERROR_SDK).setScreenName("ERROR_SDK").setModel(new p251i5.MY3jR()).setDefaultParamsNeeded(false).setForceReceiveUiThread(false).setPaytmCommonApiListener(this).setType(CJRCommonNetworkCall.MethodType.POST).build().performNetworkRequest();
        try {
            this.vskcqLTQ.await();
        } catch (InterruptedException e10) {
            e10.getMessage();
        }
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public C0781MY3jR call() {
        return ivfTYNl();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        zDWsfFRp(networkCustomError);
        this.vskcqLTQ.countDown();
    }

    public C0781MY3jR ivfTYNl() {
        if (this.gmzPK) {
            aXYSYCVY();
        }
        return this.vo5p9AUA;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof p251i5.MY3jR) {
            p251i5.MY3jR mY3jR = (p251i5.MY3jR) iJRPaytmDataModel;
            C0781MY3jR c0781MY3jR = new C0781MY3jR();
            this.vo5p9AUA = c0781MY3jR;
            c0781MY3jR.eszJ2B0a = mY3jR.getNetworkResponse().statusCode;
            try {
                this.vo5p9AUA.aXYSYCVY = mY3jR.jsonData;
                String str = this.vo5p9AUA.aXYSYCVY;
            } catch (Exception e10) {
                if (e10.getMessage() != null) {
                    e10.getMessage();
                }
                this.vo5p9AUA.eLbhX59K = e10;
            }
            int i10 = this.vo5p9AUA.eszJ2B0a;
        }
        this.vskcqLTQ.countDown();
    }

    public final void zDWsfFRp(Throwable th2) {
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new C0781MY3jR();
        }
        C0781MY3jR c0781MY3jR = this.vo5p9AUA;
        c0781MY3jR.eLbhX59K = th2;
        c0781MY3jR.eszJ2B0a = 1;
    }
}
