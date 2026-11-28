package p735y7;

import android.content.Context;
import com.bumptech.glide.GU39Hcg;
import com.bumptech.glide.load.data.LNd998w;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.utility.imagelib.Bv3FS;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import wjvz9nzo.RFQ3AA8;
import wtq3v5k.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements LNd998w, PaytmCommonApiListener {
    public LNd998w.MY3jR fdmP9GD;
    public final String gmzPK;
    public final Context njNibPNp;
    public final wjevkne.AAnYcst vo5p9AUA;
    public CJRCommonNetworkCall xINpNt2d;
    public InputStream zYD7SXW6;

    public AAnYcst(Context context, wjevkne.AAnYcst url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.njNibPNp = context;
        this.vo5p9AUA = url;
        this.gmzPK = "NetworkStreamFetcher";
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public MY3jR aXYSYCVY() {
        return MY3jR.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cancel() {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.xINpNt2d;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.cancelRequest();
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cleanup() {
        try {
            InputStream inputStream = this.zYD7SXW6;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        this.fdmP9GD = null;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void eLbhX59K(GU39Hcg priority, LNd998w.MY3jR callback) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.fdmP9GD = callback;
        HashMap map = new HashMap(4);
        Map mapIvfTYNl = this.vo5p9AUA.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(mapIvfTYNl, "getHeaders(...)");
        for (Map.Entry entry : mapIvfTYNl.entrySet()) {
            map.put((String) entry.getKey(), (String) entry.getValue());
        }
        CJRCommonNetworkCallBuilder returnInputStream = new CJRCommonNetworkCallBuilder().setContext(this.njNibPNp).setUrl(this.vo5p9AUA.oZ7qYn()).setRequestHeaders(map).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setScreenName("Glide").setModel(new MY3jR()).setDefaultParamsNeeded(false).setForceReceiveUiThread(false).setPaytmCommonApiListener(this).setType(CJRCommonNetworkCall.MethodType.GET).setReturnInputStream(true);
        Intrinsics.checkNotNullExpressionValue(returnInputStream, "setReturnInputStream(...)");
        returnInputStream.build().performNetworkRequest();
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return InputStream.class;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        LNd998w.MY3jR mY3jR;
        if (networkCustomError != null) {
            networkCustomError.getMessage();
        }
        if (networkCustomError == null || (mY3jR = this.fdmP9GD) == null) {
            return;
        }
        mY3jR.ivfTYNl(networkCustomError);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof MY3jR) {
            NetworkResponse networkResponse = ((MY3jR) iJRPaytmDataModel).getNetworkResponse();
            if (networkResponse != null) {
                zDWsfFRp(networkResponse);
                InputStream inputStream = networkResponse.inputStream;
                if (inputStream != null) {
                    this.zYD7SXW6 = RFQ3AA8.ivfTYNl(inputStream, networkResponse.contentLength);
                }
            }
            LNd998w.MY3jR mY3jR = this.fdmP9GD;
            if (mY3jR != null) {
                mY3jR.zDWsfFRp(this.zYD7SXW6);
            }
        }
    }

    public final void zDWsfFRp(NetworkResponse networkResponse) {
        int i10;
        try {
            i10 = (int) networkResponse.contentLength;
        } catch (NumberFormatException e10) {
            Reflection.getOrCreateKotlinClass(AAnYcst.class).getSimpleName();
            e10.getMessage();
            i10 = 0;
        }
        Bv3FS bv3FSMTWLV = Bv3FS.eszJ2B0a.mTWLV();
        if (bv3FSMTWLV != null) {
            String strOZ7qYn = this.vo5p9AUA.oZ7qYn();
            Intrinsics.checkNotNullExpressionValue(strOZ7qYn, "toStringUrl(...)");
            bv3FSMTWLV.cn2fu(strOZ7qYn, i10, networkResponse.statusCode, "NLib");
        }
    }
}
