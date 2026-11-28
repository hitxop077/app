package net.one97.paytm.h5.provider;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.h5.helper.H5LoginHelperActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.SdkException;
import net.one97.paytm.phoenix.provider.AppData;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.paytm.phoenix.util.SFMiYa;
import net.one97.paytm.phoenix.util.ZTkvew3;
import net.one97.paytm.utils.Db8eU7XV;
import p497q7.BgOcqi;
import p712xd.H5AppDetailsForUserModel;
import p712xd.H5BatchDataResponseModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public static boolean dUI84;
    public static String oZ7qYn;
    public static String osx7Pl0E;
    public static boolean zDWsfFRp;
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final HashMap aXYSYCVY = new HashMap();
    public static final HashMap eLbhX59K = new HashMap();
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.h5.provider.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.nyeBEo();
        }
    });
    public static final int rjljd6i = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst {
        public String aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;

        public AAnYcst(int i10, String str, boolean z10) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = z10;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "MiniAppDataError(errorCode=" + this.eszJ2B0a + ", msg=" + this.aXYSYCVY + ", isCacheHit=" + this.eLbhX59K + ")";
        }

        public final void zDWsfFRp(String str) {
            this.aXYSYCVY = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Context context, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Bv3FS(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8.z3luKc(this.$context);
            RFQ3AA8.myMyVU("Retry Trigger", "Batch API", "Mini App - Batch API", null, null, null, 56, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Context context, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AssetManager assets = this.$context.getAssets();
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                    InputStream inputStreamOpen = assets.open(rfq3aa8.mK94T());
                    Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                    this.label = 1;
                    obj = rfq3aa8.gA0EO(inputStreamOpen, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (H5BatchDataResponseModel) obj;
            } catch (Throwable th2) {
                th2.toString();
                Ac.HicDZW.zDWsfFRp(th2);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super H5BatchDataResponseModel> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.bsO5Vo(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class JQAVH implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ InterfaceC1629RFQ3AA8 njNibPNp;
        public final /* synthetic */ Ref.BooleanRef vo5p9AUA;

        public JQAVH(InterfaceC1629RFQ3AA8 interfaceC1629RFQ3AA8, Ref.BooleanRef booleanRef, String str) {
            this.njNibPNp = interfaceC1629RFQ3AA8;
            this.vo5p9AUA = booleanRef;
            this.gmzPK = str;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            boolean z10 = false;
            if (iJRPaytmDataModel != null && (networkResponse = iJRPaytmDataModel.getNetworkResponse()) != null && networkResponse.cacheHit) {
                z10 = true;
            }
            this.njNibPNp.onError(new AAnYcst(i10, null, z10));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            NetworkResponse networkResponse;
            if (!(iJRPaytmDataModel instanceof H5AppDetailsForUserModel)) {
                this.njNibPNp.onError(new AAnYcst(500, null, (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null || !networkResponse.cacheHit) ? false : true));
                return;
            }
            boolean z10 = this.vo5p9AUA.element;
            Objects.toString(iJRPaytmDataModel);
            H5AppDetailsForUserModel h5AppDetailsForUserModel = (H5AppDetailsForUserModel) iJRPaytmDataModel;
            h5AppDetailsForUserModel.getNetworkResponse();
            Ref.BooleanRef booleanRef = this.vo5p9AUA;
            if (!booleanRef.element) {
                booleanRef.element = true;
                if (this.gmzPK.length() > 0) {
                    p712xd.MY3jR response = h5AppDetailsForUserModel.getResponse();
                    if (response != null) {
                        response.aid_data_source = net.one97.paytm.phoenix.util.MY3jR.SOLE.getSourceName();
                    }
                    p712xd.MY3jR response2 = h5AppDetailsForUserModel.getResponse();
                    if (response2 != null) {
                        response2.setServerCacheStatus(Boolean.valueOf(h5AppDetailsForUserModel.getNetworkResponse().cacheHit));
                    }
                    RFQ3AA8.eszJ2B0a.jAM6dcNA().put(this.gmzPK, h5AppDetailsForUserModel.getResponse());
                }
                this.njNibPNp.eszJ2B0a(h5AppDetailsForUserModel.getNetworkResponse().cacheHit);
            }
            boolean z11 = this.vo5p9AUA.element;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w implements InterfaceC1629RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ MY3jR eLbhX59K;
        public final /* synthetic */ Trace eszJ2B0a;
        public final /* synthetic */ Context zDWsfFRp;

        public LNd998w(Trace trace, String str, MY3jR mY3jR, Context context) {
            this.eszJ2B0a = trace;
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = context;
        }

        @Override // net.one97.paytm.h5.provider.RFQ3AA8.InterfaceC1629RFQ3AA8
        public void eszJ2B0a(boolean z10) {
            Db8eU7XV.eszJ2B0a.zDWsfFRp("success");
            this.eszJ2B0a.putAttribute("response", "success");
            this.eszJ2B0a.stop();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            if (rfq3aa8.jAM6dcNA().get(this.aXYSYCVY) != null) {
                MY3jR mY3jR = this.eLbhX59K;
                if (mY3jR != null) {
                    mY3jR.onAppDataFetched((p712xd.MY3jR) rfq3aa8.jAM6dcNA().get(this.aXYSYCVY), false);
                    return;
                }
                return;
            }
            AAnYcst aAnYcst = new AAnYcst(-2, "AN", z10);
            MY3jR mY3jR2 = this.eLbhX59K;
            if (mY3jR2 != null) {
                mY3jR2.onError(aAnYcst);
            }
        }

        @Override // net.one97.paytm.h5.provider.RFQ3AA8.InterfaceC1629RFQ3AA8
        public void onError(AAnYcst miniAppDataError) {
            Intrinsics.checkNotNullParameter(miniAppDataError, "miniAppDataError");
            Db8eU7XV.eszJ2B0a.zDWsfFRp(AddMoneyConstants.THIRD_PARTY_ERROR);
            this.eszJ2B0a.putAttribute("response", AddMoneyConstants.THIRD_PARTY_ERROR);
            this.eszJ2B0a.stop();
            int iEszJ2B0a = miniAppDataError.eszJ2B0a();
            if (iEszJ2B0a == -1) {
                miniAppDataError.zDWsfFRp("NW");
                MY3jR mY3jR = this.eLbhX59K;
                if (mY3jR != null) {
                    mY3jR.onError(miniAppDataError);
                    return;
                }
                return;
            }
            if (iEszJ2B0a == 410) {
                RFQ3AA8.eszJ2B0a.wtGiK9b(this.zDWsfFRp, miniAppDataError, this.eLbhX59K);
                return;
            }
            if (iEszJ2B0a == 422) {
                miniAppDataError.zDWsfFRp("AN");
                MY3jR mY3jR2 = this.eLbhX59K;
                if (mY3jR2 != null) {
                    mY3jR2.onError(miniAppDataError);
                    return;
                }
                return;
            }
            if (iEszJ2B0a == 500) {
                miniAppDataError.zDWsfFRp("SR");
                MY3jR mY3jR3 = this.eLbhX59K;
                if (mY3jR3 != null) {
                    mY3jR3.onError(miniAppDataError);
                    return;
                }
                return;
            }
            if (iEszJ2B0a != 400) {
                if (iEszJ2B0a == 401) {
                    RFQ3AA8.eszJ2B0a.wtGiK9b(this.zDWsfFRp, miniAppDataError, this.eLbhX59K);
                    return;
                }
                miniAppDataError.zDWsfFRp("SR");
                MY3jR mY3jR4 = this.eLbhX59K;
                if (mY3jR4 != null) {
                    mY3jR4.onError(miniAppDataError);
                    return;
                }
                return;
            }
            if (!p497q7.Lx1jI.ywA25jds(this.zDWsfFRp)) {
                RFQ3AA8.eszJ2B0a.wtGiK9b(this.zDWsfFRp, miniAppDataError, this.eLbhX59K);
                return;
            }
            miniAppDataError.zDWsfFRp("SR");
            MY3jR mY3jR5 = this.eLbhX59K;
            if (mY3jR5 != null) {
                mY3jR5.onError(miniAppDataError);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ InputStream $inputStream;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(InputStream inputStream, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$inputStream = inputStream;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$inputStream, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                InputStream inputStream = this.$inputStream;
                BufferedReader bufferedReader = inputStream != null ? new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192) : null;
                try {
                    H5BatchDataResponseModel h5BatchDataResponseModel = (H5BatchDataResponseModel) new Gson().fromJson((Reader) bufferedReader, H5BatchDataResponseModel.class);
                    CloseableKt.closeFinally(bufferedReader, null);
                    return h5BatchDataResponseModel;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                e10.toString();
                Ac.HicDZW.zDWsfFRp(e10);
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super H5BatchDataResponseModel> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface MY3jR {
        void onAppDataFetched(p712xd.MY3jR mY3jR, boolean z10);

        void onError(AAnYcst aAnYcst);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ Ref.BooleanRef njNibPNp;

        public N1vNRFSd(Ref.BooleanRef booleanRef) {
            this.njNibPNp = booleanRef;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            RFQ3AA8.zDWsfFRp = true;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            RFQ3AA8.myMyVU("Error Response", "Batch API", "Mini App - Batch API", null, String.valueOf(i10), networkCustomError != null ? networkCustomError.getMessage() : null, 8, null);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof H5BatchDataResponseModel)) {
                RFQ3AA8.zDWsfFRp = true;
                return;
            }
            RFQ3AA8.zDWsfFRp = false;
            boolean z10 = this.njNibPNp.element;
            Objects.toString(iJRPaytmDataModel);
            H5BatchDataResponseModel h5BatchDataResponseModel = (H5BatchDataResponseModel) iJRPaytmDataModel;
            h5BatchDataResponseModel.getNetworkResponse();
            Ref.BooleanRef booleanRef = this.njNibPNp;
            if (!booleanRef.element) {
                booleanRef.element = true;
                RFQ3AA8.sgXstV(true);
                Objects.toString(h5BatchDataResponseModel.getResponse());
                if (h5BatchDataResponseModel.getResponse() != null) {
                    for (Map.Entry<String, p712xd.MY3jR> entry : h5BatchDataResponseModel.getResponse().entrySet()) {
                        entry.getValue().aid_data_source = net.one97.paytm.phoenix.util.MY3jR.BATCH.getSourceName();
                        entry.getValue().setServerCacheStatus(Boolean.valueOf(h5BatchDataResponseModel.getNetworkResponse().cacheHit));
                    }
                    RFQ3AA8.eszJ2B0a.jAM6dcNA().putAll(h5BatchDataResponseModel.getResponse());
                }
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                NetworkResponse networkResponse = h5BatchDataResponseModel.getNetworkResponse();
                RFQ3AA8.myMyVU("Success Response", "Batch API", "Mini App - Batch API", rfq3aa8.eImdmIyv(networkResponse != null ? Boolean.valueOf(networkResponse.cacheHit) : null), null, null, 48, null);
            }
            boolean z11 = this.njNibPNp.element;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.h5.provider.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC1629RFQ3AA8 {
        void eszJ2B0a(boolean z10);

        void onError(AAnYcst aAnYcst);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class VVpVRy extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.aNB31q(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $appId;
        final /* synthetic */ MY3jR $callback;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Context context, MY3jR mY3jR, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$appId = str;
            this.$context = context;
            this.$callback = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$appId, this.$context, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                RFQ3AA8.osx7Pl0E = this.$appId;
                RFQ3AA8 rfq3aa9 = RFQ3AA8.eszJ2B0a;
                rfq3aa9.mTWLV();
                Context context = this.$context;
                String str = this.$appId;
                MY3jR mY3jR = this.$callback;
                this.label = 1;
                obj = rfq3aa9.bsO5Vo(context, str, mY3jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            RFQ3AA8.eszJ2B0a.qLLw0g(this.$context, this.$appId, this.$callback);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class XbU7b implements PaytmCommonApiListener {
        public final /* synthetic */ String[] njNibPNp;
        public final /* synthetic */ Ref.BooleanRef vo5p9AUA;

        public XbU7b(String[] strArr, Ref.BooleanRef booleanRef) {
            this.njNibPNp = strArr;
            this.vo5p9AUA = booleanRef;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0039  */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            boolean z10;
            NetworkResponse networkResponse;
            RFQ3AA8.myMyVU("Error Response", "AID-Batch API", "Mini App - AID-Batch API", null, String.valueOf(i10), networkCustomError != null ? networkCustomError.getMessage() : null, 8, null);
            for (String str : this.njNibPNp) {
                net.one97.paytm.phoenix.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.W7Cnq5(str, null);
                if (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) {
                    z10 = false;
                } else {
                    z10 = true;
                    if (!networkResponse.cacheHit) {
                        z10 = false;
                    }
                }
                w7Cnq5.qLLw0g(w7Cnq5.osx7Pl0E(new AAnYcst(i10, null, z10)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof H5BatchDataResponseModel) {
                Objects.toString(iJRPaytmDataModel);
                H5BatchDataResponseModel h5BatchDataResponseModel = (H5BatchDataResponseModel) iJRPaytmDataModel;
                h5BatchDataResponseModel.getNetworkResponse();
                Objects.toString(h5BatchDataResponseModel.getResponse());
                Ref.BooleanRef booleanRef = this.vo5p9AUA;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    if (h5BatchDataResponseModel.getResponse() != null) {
                        for (Map.Entry<String, p712xd.MY3jR> entry : h5BatchDataResponseModel.getResponse().entrySet()) {
                            entry.getValue().aid_data_source = net.one97.paytm.phoenix.util.MY3jR.AID_BATCH.getSourceName();
                            entry.getValue().setServerCacheStatus(Boolean.valueOf(h5BatchDataResponseModel.getNetworkResponse().cacheHit));
                        }
                        RFQ3AA8.eszJ2B0a.jAM6dcNA().putAll(h5BatchDataResponseModel.getResponse());
                    }
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                    NetworkResponse networkResponse = h5BatchDataResponseModel.getNetworkResponse();
                    RFQ3AA8.myMyVU("Success Response", "AID-Batch API", "Mini App - AID-Batch API", rfq3aa8.eImdmIyv(networkResponse != null ? Boolean.valueOf(networkResponse.cacheHit) : null), null, null, 48, null);
                }
            }
            for (String str : this.njNibPNp) {
                net.one97.paytm.phoenix.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.W7Cnq5(str, null);
                AppData appDataIvfTYNl = w7Cnq5.ivfTYNl();
                if (appDataIvfTYNl != null) {
                    w7Cnq5.qLLw0g(appDataIvfTYNl);
                }
            }
        }
    }

    public static final void d3penA(String eventAction, String eventCategory, String screenName, String str) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        myMyVU(eventAction, eventCategory, screenName, str, null, null, 48, null);
    }

    public static final void f4bPf(String eventAction, String eventCategory, String screenName, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        net.one97.paytm.phoenix.analytics.W7Cnq5 w7Cnq5 = new net.one97.paytm.phoenix.analytics.W7Cnq5(eventCategory, screenName, ContainerType.FULL_SCREEN);
        w7Cnq5.aXYSYCVY(eventAction);
        if (str == null) {
            str = "";
        }
        w7Cnq5.osx7Pl0E(str);
        if (str2 == null) {
            str2 = "";
        }
        w7Cnq5.zPJpxWz(str2);
        if (str3 == null) {
            str3 = "";
        }
        w7Cnq5.qLLw0g(str3);
        w7Cnq5.rJCQt16(Calendar.getInstance().getTime().getTime() + "_" + p497q7.LNd998w.rrOpSI(JarvisHelper.getApplicationContext()));
        net.one97.paytm.phoenix.analytics.JQAVH.eszJ2B0a.dUI84(w7Cnq5);
        w7Cnq5.z3luKc();
    }

    public static final void fk0tr(Context context, String[] aidList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aidList, "aidList");
        CJRCommonNetworkCall cJRCommonNetworkCallUTIfLNK0 = eszJ2B0a.uTIfLNK0(context, aidList);
        if (cJRCommonNetworkCallUTIfLNK0 == null || !p497q7.Lx1jI.eGN7m5(context)) {
            return;
        }
        cJRCommonNetworkCallUTIfLNK0.performNetworkRequest();
    }

    public static final void jdF33N(Context context, MY3jR mY3jR, AAnYcst aAnYcst, boolean z10) {
        if (!z10) {
            if (mY3jR != null) {
                mY3jR.onError(aAnYcst);
            }
        } else {
            RFQ3AA8 rfq3aa8 = eszJ2B0a;
            String str = osx7Pl0E;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appIdLastUsed");
                str = null;
            }
            rfq3aa8.qLLw0g(context, str, mY3jR);
        }
    }

    public static /* synthetic */ void myMyVU(String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            str6 = null;
        }
        f4bPf(str, str2, str3, str4, str5, str6);
    }

    public static final String nyeBEo() {
        return SFMiYa.eszJ2B0a.uTIfLNK0();
    }

    public static final String oyaOvpOs() {
        return oZ7qYn;
    }

    public static final p712xd.MY3jR rJCQt16(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return (p712xd.MY3jR) aXYSYCVY.get(appId);
    }

    public static final void rtsRj(Context context, String appId, MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new W7Cnq5(appId, context, mY3jR, null), 3, null);
    }

    public static final void sgXstV(boolean z10) {
        dUI84 = z10;
    }

    public static final void ydGaB1bU(String str) {
        oZ7qYn = str;
    }

    public static final void z3luKc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJRCommonNetworkCall cJRCommonNetworkCallQ1ORKN = eszJ2B0a.q1ORKN(context);
        if (cJRCommonNetworkCallQ1ORKN != null) {
            cJRCommonNetworkCallQ1ORKN.performNetworkRequest();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aNB31q(Context context, Continuation continuation) {
        VVpVRy vVpVRy;
        HashMap<String, p712xd.MY3jR> response;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objN84TFkA9 = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objN84TFkA9);
            vVpVRy.label = 1;
            objN84TFkA9 = n84TFkA9(context, vVpVRy);
            if (objN84TFkA9 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objN84TFkA9);
        }
        H5BatchDataResponseModel h5BatchDataResponseModel = (H5BatchDataResponseModel) objN84TFkA9;
        if (h5BatchDataResponseModel != null && (response = h5BatchDataResponseModel.getResponse()) != null) {
            Objects.toString(response.keySet());
            for (Map.Entry<String, p712xd.MY3jR> entry : response.entrySet()) {
                entry.getValue().aid_data_source = net.one97.paytm.phoenix.util.MY3jR.LOCAL_BATCH.getSourceName();
                entry.getValue().setServerCacheStatus(Boxing.boxBoolean(false));
            }
            eLbhX59K.putAll(response);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bsO5Vo(Context context, String str, MY3jR mY3jR, Continuation continuation) {
        HicDZW hicDZW;
        HashMap map;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object obj = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (aXYSYCVY.isEmpty()) {
                if (zDWsfFRp) {
                    ceTXybVl(context);
                }
                if (eLbhX59K.isEmpty()) {
                    hicDZW.L$0 = str;
                    hicDZW.L$1 = mY3jR;
                    hicDZW.label = 1;
                    if (aNB31q(context, hicDZW) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            map = aXYSYCVY;
            if (map.get(str) != null || map.size() == 0) {
                return Boxing.boxBoolean(false);
            }
            if (mY3jR != null) {
                mY3jR.onAppDataFetched((p712xd.MY3jR) map.get(str), true);
            }
            return Boxing.boxBoolean(true);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mY3jR = (MY3jR) hicDZW.L$1;
        str = (String) hicDZW.L$0;
        ResultKt.throwOnFailure(obj);
        HashMap map2 = eLbhX59K;
        if (map2.get(str) != null) {
            if (mY3jR != null) {
                mY3jR.onAppDataFetched((p712xd.MY3jR) map2.get(str), false);
            }
            return Boxing.boxBoolean(true);
        }
        map = aXYSYCVY;
        if (map.get(str) != null) {
        }
        return Boxing.boxBoolean(false);
    }

    public final String c1pvtY(int i10) {
        if (i10 == -2) {
            return "UNKNOWN_ERROR";
        }
        if (i10 == -1) {
            return SdkException.NETWORK_ERROR;
        }
        if (i10 == 400) {
            return "SSOTOEKN_MISSING_ERROR";
        }
        if (i10 == 401) {
            return "INVALID_TOEKN_ERROR";
        }
        if (i10 == 410) {
            return "INVALID_TOEKN_ERROR_2";
        }
        if (i10 != 422) {
            return i10 != 500 ? "" : "SOMETHING_WENT_WRONG_ERROR";
        }
        return "APP_NOT_FOUND_ERROR";
    }

    public final void ceTXybVl(Context context) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new Bv3FS(context, null), 3, null);
    }

    public final String eImdmIyv(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? "IsCacheServed=Yes" : "IsCacheServed=No";
    }

    public final String[] eTQUrp(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (aXYSYCVY.containsKey(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final String egsKh(String str) {
        String str2;
        try {
            str2 = str;
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{"&"}, false, 0, 6, (Object) null);
                Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                for (String str3 : TypeIntrinsics.asMutableList(listSplit$default)) {
                    if (StringsKt.startsWith$default(str3, "locale=", false, 2, (Object) null)) {
                        String strSubstring = str3.substring(7, str3.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        return StringsKt.replace$default(str2, strSubstring, SDKConstants.GA_LABEL_ENG_LANG, false, 4, (Object) null);
                    }
                }
            } catch (Exception e10) {
                e = e10;
                e.getMessage();
            }
        } catch (Exception e11) {
            e = e11;
            str2 = str;
        }
        return str2;
    }

    public final Object gA0EO(InputStream inputStream, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new Lx1jI(inputStream, null), continuation);
    }

    public final HashMap jAM6dcNA() {
        return aXYSYCVY;
    }

    public final String mK94T() {
        return (String) ivfTYNl.getValue();
    }

    public final void mTWLV() {
        if (p624ud.AAnYcst.eszJ2B0a.osx7Pl0E()) {
            aXYSYCVY.clear();
            eLbhX59K.clear();
        }
    }

    public final Object n84TFkA9(Context context, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new GU39Hcg(context, null), continuation);
    }

    public final CJRCommonNetworkCall q1ORKN(Context context) {
        mTWLV();
        HashMap map = new HashMap();
        map.put(SDKConstants.content_type, "application/json");
        p497q7.Lx1jI.osx7Pl0E(map, context);
        String strIvfTYNl = SFMiYa.eszJ2B0a.ivfTYNl();
        if (strIvfTYNl == null || strIvfTYNl.length() == 0) {
            return null;
        }
        String strZPJpxWz = zPJpxWz(context, strIvfTYNl + PaytmPhoenixCommonUtil.eszJ2B0a.zPJpxWz(context, false) + "&os=android&resolution=" + p497q7.Lx1jI.uTIfLNK0(context));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        linkedHashMap.put("volleyCacheKey", "miniapps_batch_data");
        linkedHashMap.put("setNoNetworkCacheEnabled", Boolean.TRUE);
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, strZPJpxWz, new N1vNRFSd(booleanRef), map, null, CJRCommonNetworkCall.MethodType.GET, null, new H5BatchDataResponseModel(null, 1, null), CJRCommonNetworkCall.UserFacing.SILENT, linkedHashMap);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.setDefaultParamsNeeded(false);
        }
        return cJRCommonNetworkCallEszJ2B0a;
    }

    public final void qLLw0g(Context context, String str, MY3jR mY3jR) {
        Trace traceIvfTYNl = Y.N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_userAppDetails_network_trace");
        Intrinsics.checkNotNullExpressionValue(traceIvfTYNl, "newTrace(...)");
        traceIvfTYNl.putAttribute("aid", str);
        traceIvfTYNl.start();
        CJRCommonNetworkCall cJRCommonNetworkCallSMxPLer = sMxPLer(context, str, new LNd998w(traceIvfTYNl, str, mY3jR, context));
        if (cJRCommonNetworkCallSMxPLer != null) {
            cJRCommonNetworkCallSMxPLer.performNetworkRequest();
        }
    }

    public final CJRCommonNetworkCall sMxPLer(Context context, String str, InterfaceC1629RFQ3AA8 interfaceC1629RFQ3AA8) {
        mTWLV();
        HashMap map = new HashMap();
        if (p497q7.Lx1jI.ywA25jds(context)) {
            p497q7.Lx1jI.osx7Pl0E(map, context);
        }
        String strDUI84 = SFMiYa.eszJ2B0a.dUI84();
        if (strDUI84 == null || strDUI84.length() == 0) {
            interfaceC1629RFQ3AA8.onError(new AAnYcst(500, null, false));
            return null;
        }
        String strEgsKh = egsKh(zPJpxWz(context, strDUI84 + PaytmPhoenixCommonUtil.eszJ2B0a.zPJpxWz(context, false) + "&os=android&app_id=" + str + "&resolution=" + p497q7.Lx1jI.uTIfLNK0(context)));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        linkedHashMap.put("volleyCacheKey", str + "android" + p497q7.Lx1jI.aNB31q(context) + p497q7.Lx1jI.hykDcAq() + BgOcqi.eLbhX59K(context));
        linkedHashMap.put("mini_apps_aid", str);
        linkedHashMap.put("setNoNetworkCacheEnabled", Boolean.TRUE);
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, strEgsKh, new JQAVH(interfaceC1629RFQ3AA8, booleanRef, str), map, null, CJRCommonNetworkCall.MethodType.GET, null, new H5AppDetailsForUserModel(null, 1, null), CJRCommonNetworkCall.UserFacing.SILENT, linkedHashMap);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.setDefaultParamsNeeded(false);
        }
        return cJRCommonNetworkCallEszJ2B0a;
    }

    public final CJRCommonNetworkCall uTIfLNK0(Context context, String[] strArr) {
        String[] strArrETQUrp = eTQUrp(strArr);
        mTWLV();
        HashMap map = new HashMap();
        map.put(SDKConstants.content_type, "application/json");
        p497q7.Lx1jI.osx7Pl0E(map, context);
        String strIvfTYNl = SFMiYa.eszJ2B0a.ivfTYNl();
        if (strIvfTYNl == null || strIvfTYNl.length() == 0) {
            return null;
        }
        String strZPJpxWz = zPJpxWz(context, strIvfTYNl + p497q7.Bv3FS.eLbhX59K(context, false) + "&os=android&resolution=" + p497q7.Lx1jI.uTIfLNK0(context));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        linkedHashMap.put("volleyCacheKey", ArraysKt.joinToString$default(ArraysKt.sortedArray(strArrETQUrp), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, strZPJpxWz, new XbU7b(strArr, booleanRef), map, null, CJRCommonNetworkCall.MethodType.GET, null, new H5BatchDataResponseModel(null, 1, null), CJRCommonNetworkCall.UserFacing.SILENT, linkedHashMap);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.setDefaultParamsNeeded(false);
        }
        return cJRCommonNetworkCallEszJ2B0a;
    }

    public final void uYRSwDm() {
        aXYSYCVY.clear();
        eLbhX59K.clear();
    }

    public final void wtGiK9b(final Context context, final AAnYcst aAnYcst, final MY3jR mY3jR) {
        p683wd.MY3jR.eszJ2B0a().aXYSYCVY(new p683wd.MY3jR.InterfaceC2317MY3jR() { // from class: net.one97.paytm.h5.provider.AAnYcst
            @Override // p683wd.MY3jR.InterfaceC2317MY3jR
            public final void eszJ2B0a(Boolean bool) {
                RFQ3AA8.jdF33N(context, mY3jR, aAnYcst, bool.booleanValue());
            }
        });
        Intent intent = new Intent(context, (Class<?>) H5LoginHelperActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("errorCode", aAnYcst.eszJ2B0a());
        context.startActivity(intent);
    }

    public final void yxejkub(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        aXYSYCVY.remove(aid);
        eLbhX59K.remove(aid);
    }

    public final String zPJpxWz(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb2 = new StringBuilder(StringsKt.removeSuffix(url, (CharSequence) "?"));
        if (p497q7.Lx1jI.ywA25jds(context)) {
            if (StringsKt.contains$default((CharSequence) sb2, (CharSequence) "?", false, 2, (Object) null)) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
            sb2.append("customer_id=" + p497q7.Lx1jI.mdZSo(context));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
