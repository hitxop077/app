package com.paytmbank.networkmodule;

import android.content.Context;
import android.os.CancellationSignal;
import com.android.volley.Request;
import com.android.volley.toolbox.HttpClientStack;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.chromium.net.CronetEngine;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public String aXYSYCVY;
    public final PBNetworkRetryPolicy dUI84;
    public final Map eLbhX59K;
    public final PBCommonNetworkCall.MethodType eszJ2B0a;
    public final boolean ivfTYNl;
    public final FtzTzIH2 mTWLV;
    public final Request.Priority oZ7qYn;
    public final int osx7Pl0E;
    public int q1ORKN;
    public String qLLw0g;
    public final IGmZk rJCQt16;
    public final Object rjljd6i;
    public UrlRequest uTIfLNK0;
    public UrlRequest.Builder uYRSwDm;
    public LNd998w yxejkub;
    public final byte[] zDWsfFRp;
    public final FsJiNjAN zPJpxWz;

    public AAnYcst(Context mContext, String mVerticalId, PBCommonNetworkCall.MethodType mType, String finalUrl, Map mRequestHeaders, PBNetworkDataModel mResponseModel, byte[] bArr, boolean z10, int i10, PBNetworkRetryPolicy pBNetworkRetryPolicy, Request.Priority priority, Object obj, String mxappridValue, FsJiNjAN responseAndMatricesFactory) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mVerticalId, "mVerticalId");
        Intrinsics.checkNotNullParameter(mType, "mType");
        Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
        Intrinsics.checkNotNullParameter(mRequestHeaders, "mRequestHeaders");
        Intrinsics.checkNotNullParameter(mResponseModel, "mResponseModel");
        Intrinsics.checkNotNullParameter(mxappridValue, "mxappridValue");
        Intrinsics.checkNotNullParameter(responseAndMatricesFactory, "responseAndMatricesFactory");
        this.eszJ2B0a = mType;
        this.aXYSYCVY = finalUrl;
        this.eLbhX59K = mRequestHeaders;
        this.zDWsfFRp = bArr;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i10;
        this.dUI84 = pBNetworkRetryPolicy;
        this.oZ7qYn = priority;
        this.rjljd6i = obj;
        this.zPJpxWz = responseAndMatricesFactory;
        this.qLLw0g = "-1";
        this.q1ORKN = -1;
        this.mTWLV = new FtzTzIH2(this);
        this.rJCQt16 = new IGmZk(this);
    }

    public static final void aXYSYCVY(AAnYcst aAnYcst) {
        UrlRequest urlRequest = aAnYcst.uTIfLNK0;
        if (urlRequest != null) {
            urlRequest.cancel();
        }
    }

    public final boolean eLbhX59K() {
        return this.q1ORKN < this.osx7Pl0E;
    }

    public final void eszJ2B0a() {
        byte[] bArr;
        CronetEngine cronetEngineAXYSYCVY = IvVqPzQ.aXYSYCVY();
        if (cronetEngineAXYSYCVY == null) {
            throw new IllegalArgumentException("CronetEngine Not Initialised");
        }
        this.yxejkub = new LNd998w(this.mTWLV, this.dUI84, this.eszJ2B0a, new CancellationSignal.OnCancelListener() { // from class: com.paytmbank.networkmodule.MY3jR
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                AAnYcst.aXYSYCVY(this.eszJ2B0a);
            }
        });
        if (PBNetworkModule.isDebug() && PBNetworkModule.isResponseIntercepted().booleanValue()) {
            GMtmhHQ gMtmhHQ = PBNetworkModule.PB_NETWORK_MOCKED_RESPONSE_INTERCEPTOR;
            String url = this.aXYSYCVY;
            Map headerMap = this.eLbhX59K;
            ((ZKBAd) gMtmhHQ).getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headerMap, "headerMap");
            this.aXYSYCVY = url;
        }
        String str = this.aXYSYCVY;
        LNd998w lNd998w = this.yxejkub;
        Lazy lazy = IvVqPzQ.eLbhX59K;
        UrlRequest.Builder builderNewUrlRequestBuilder = cronetEngineAXYSYCVY.newUrlRequestBuilder(str, lNd998w, (Executor) lazy.getValue());
        this.eszJ2B0a.name();
        builderNewUrlRequestBuilder.setHttpMethod(this.eszJ2B0a.name()).setRequestFinishedListener(new UjGBKKw((Executor) lazy.getValue(), this.rJCQt16));
        Request.Priority priority = this.oZ7qYn;
        if (priority != null) {
            priority.name();
        }
        Request.Priority priority2 = this.oZ7qYn;
        int i10 = priority2 == null ? -1 : PI2oT3rO.eszJ2B0a[priority2.ordinal()];
        if (i10 == 1) {
            builderNewUrlRequestBuilder.setPriority(2);
        } else if (i10 == 2) {
            builderNewUrlRequestBuilder.setPriority(3);
        } else if (i10 == 3 || i10 == 4) {
            builderNewUrlRequestBuilder.setPriority(4);
        } else {
            builderNewUrlRequestBuilder.setPriority(3);
        }
        if (!this.ivfTYNl) {
            builderNewUrlRequestBuilder.disableCache();
        }
        for (Map.Entry entry : this.eLbhX59K.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 != null && !StringsKt.isBlank(str2) && str3 != null && !StringsKt.isBlank(str3)) {
                builderNewUrlRequestBuilder.addHeader(str2, str3.toString());
            }
        }
        if ((Intrinsics.areEqual(this.eszJ2B0a.name(), "POST") || Intrinsics.areEqual(this.eszJ2B0a.name(), "PUT") || Intrinsics.areEqual(this.eszJ2B0a.name(), "DELETE") || Intrinsics.areEqual(this.eszJ2B0a.name(), HttpClientStack.HttpPatch.METHOD_NAME)) && (bArr = this.zDWsfFRp) != null) {
            builderNewUrlRequestBuilder.setUploadDataProvider(Dt.MY3jR.zDWsfFRp(bArr), (Executor) IvVqPzQ.zDWsfFRp.getValue());
        }
        this.uYRSwDm = builderNewUrlRequestBuilder;
    }
}
