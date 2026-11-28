package com.paytmbank.bankmt;

import android.content.Context;
import com.android.volley.RetryPolicy;
import com.google.gson.Gson;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class ZKBAd implements PBNetworkCommonApiListener {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public PBCommonNetworkCall gmzPK;
    public final Qq2TyU2J njNibPNp;
    public PBCommonNetworkCallBuilder vo5p9AUA;
    public androidx.lifecycle.AfGFIA xINpNt2d;
    public long zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd eszJ2B0a(Qq2TyU2J data) {
            Context context;
            Intrinsics.checkNotNullParameter(data, "data");
            String strYxejkub = data.yxejkub();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if ((strYxejkub == null || strYxejkub.length() == 0) && data.zPJpxWz() == null) {
                return null;
            }
            ZKBAd zKBAd = new ZKBAd(data, defaultConstructorMarker);
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator != null && (context = mTCommunicator.getContext()) != null) {
                zKBAd.eLbhX59K(context);
            }
            if (zKBAd.vo5p9AUA == null) {
                return null;
            }
            return zKBAd;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ ZKBAd(Qq2TyU2J qq2TyU2J, DefaultConstructorMarker defaultConstructorMarker) {
        this(qq2TyU2J);
    }

    public final void aXYSYCVY() {
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder = this.vo5p9AUA;
        this.gmzPK = pBCommonNetworkCallBuilder != null ? pBCommonNetworkCallBuilder.build() : null;
    }

    public final androidx.lifecycle.AfGFIA dUI84() {
        if (this.gmzPK == null) {
            aXYSYCVY();
        }
        this.zYD7SXW6 = System.nanoTime();
        this.xINpNt2d.postValue(NetworkResource.INSTANCE.eszJ2B0a());
        PBCommonNetworkCall pBCommonNetworkCall = this.gmzPK;
        if (pBCommonNetworkCall != null) {
            pBCommonNetworkCall.performNetworkRequest();
        }
        return this.xINpNt2d;
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Qq2TyU2J qq2TyU2J = this.njNibPNp;
        String strYxejkub = qq2TyU2J.yxejkub();
        if (strYxejkub == null || strYxejkub.length() == 0 || qq2TyU2J.zPJpxWz() == null) {
            return;
        }
        RetryPolicy retryPolicyEszJ2B0a = new LNd998w(qq2TyU2J.yxejkub()).eszJ2B0a();
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder = new PBCommonNetworkCallBuilder();
        pBCommonNetworkCallBuilder.setContext(context);
        pBCommonNetworkCallBuilder.setmEnableHeaderCaching(false);
        pBCommonNetworkCallBuilder.setRequestQueryParamsMap(qq2TyU2J.q1ORKN());
        pBCommonNetworkCallBuilder.setUrl(qq2TyU2J.yxejkub());
        pBCommonNetworkCallBuilder.setType(qq2TyU2J.zPJpxWz());
        pBCommonNetworkCallBuilder.setRequestBody(qq2TyU2J.uTIfLNK0());
        pBCommonNetworkCallBuilder.setDefaultParamsNeeded(qq2TyU2J.osx7Pl0E());
        pBCommonNetworkCallBuilder.setRequestHeaders(qq2TyU2J.rjljd6i());
        pBCommonNetworkCallBuilder.setVerticalId(qq2TyU2J.rJCQt16());
        pBCommonNetworkCallBuilder.setUserFacing(qq2TyU2J.mTWLV());
        pBCommonNetworkCallBuilder.setModel(qq2TyU2J.qLLw0g());
        pBCommonNetworkCallBuilder.setScreenName(qq2TyU2J.uYRSwDm());
        pBCommonNetworkCallBuilder.appendSimSubscriptionId(qq2TyU2J.oZ7qYn());
        pBCommonNetworkCallBuilder.setPaytmBankCommonApiListener(this);
        if (retryPolicyEszJ2B0a != null) {
            pBCommonNetworkCallBuilder.setRetryPolicy(retryPolicyEszJ2B0a);
        } else {
            pBCommonNetworkCallBuilder.setRetryCount(0);
        }
        this.vo5p9AUA = pBCommonNetworkCallBuilder;
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void handleErrorCode(int i10, PBNetworkDataModel data, PBNetworkCustomError error) {
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(error, "error");
        PBNetworkResponse pBNetworkResponse = error.networkResponse;
        if ((pBNetworkResponse != null ? pBNetworkResponse.data : null) != null && (pBCommonNetworkCallBuilder = this.vo5p9AUA) != null && pBCommonNetworkCallBuilder.getModel() != null) {
            try {
                Gson gson = new Gson();
                byte[] data2 = error.networkResponse.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                String str = new String(data2, Charsets.UTF_8);
                PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder2 = this.vo5p9AUA;
                Intrinsics.checkNotNull(pBCommonNetworkCallBuilder2);
            } catch (Exception unused) {
            }
        }
        throw new IllegalStateException(Integer.valueOf(i10).toString());
    }

    public final void ivfTYNl() {
        PBCommonNetworkCall pBCommonNetworkCall = this.gmzPK;
        if (pBCommonNetworkCall != null) {
            pBCommonNetworkCall.cancelRequest();
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void onApiSuccess(PBNetworkDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.xINpNt2d.postValue(NetworkResource.INSTANCE.aXYSYCVY(response));
    }

    public final androidx.lifecycle.AfGFIA osx7Pl0E() {
        return dUI84();
    }

    public final void zDWsfFRp() {
        ivfTYNl();
    }

    public ZKBAd(Qq2TyU2J qq2TyU2J) {
        this.njNibPNp = qq2TyU2J;
        this.xINpNt2d = new androidx.lifecycle.AfGFIA();
    }
}
