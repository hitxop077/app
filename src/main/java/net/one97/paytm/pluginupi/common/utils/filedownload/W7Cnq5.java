package net.one97.paytm.pluginupi.common.utils.filedownload;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.BrotliUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.U080F;
import net.one97.paytm.pluginupi.common.utils.I1KGSb0S;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ IJRPaytmDataModel $response;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Context context, IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$context = context;
            this.$response = iJRPaytmDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$url, this.$context, this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            O0DWnU.eszJ2B0a("FileDownload", "response != null, saveJson url " + this.$url);
            W7Cnq5.eszJ2B0a.jAM6dcNA(this.$context, this.$url, this.$response);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ IJRPaytmDataModel $response;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, String str, IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = str;
            this.$response = iJRPaytmDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$url, this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            File file = new File(JQAVH.eszJ2B0a.osx7Pl0E(this.$context, this.$url));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Map<String, String> map = this.$response.getNetworkResponse().headers;
            if (map.containsKey("Content-Encoding") && map.containsValue("gzip")) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.$response.getNetworkResponse().data);
                W7Cnq5.eszJ2B0a.oZ7qYn(new GZIPInputStream(byteArrayInputStream), byteArrayOutputStream);
                byteArrayInputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                FilesKt.writeBytes(file, byteArray);
            } else {
                byte[] data = this.$response.getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                FilesKt.writeBytes(file, data);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ IJRPaytmDataModel $response;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, String str, IJRPaytmDataModel iJRPaytmDataModel, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$url = str;
            this.$response = iJRPaytmDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, this.$url, this.$response, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Xj.AAnYcst aAnYcstELbhX59K;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                File file = new File(JQAVH.eszJ2B0a.osx7Pl0E(this.$context, this.$url));
                byte[] data = this.$response.getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                FilesKt.writeBytes(file, data);
            } catch (Exception e10) {
                O0DWnU.eszJ2B0a("FileDownload", "Exception while writing .riv file: " + e10.getMessage());
                net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
                if (mY3jR != null && (aAnYcstELbhX59K = mY3jR.eLbhX59K()) != null) {
                    aAnYcstELbhX59K.sMxPLer(this.$context, "Exception writing File: " + e10.getLocalizedMessage(), PostPaymentConstants.HAWK_PPS_SCREEN, "rive_file_download");
                }
                ZKBAd.zDWsfFRp(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void mTWLV(String str, Context context, IJRPaytmDataModel iJRPaytmDataModel) {
        Xj.AAnYcst aAnYcstELbhX59K;
        Xj.AAnYcst aAnYcstELbhX59K2;
        if (iJRPaytmDataModel != null) {
            try {
                if (iJRPaytmDataModel.getNetworkResponse() != null && iJRPaytmDataModel.getNetworkResponse().data != null) {
                    Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(context, str, iJRPaytmDataModel, null), 3, null);
                    return;
                }
            } catch (Exception e10) {
                O0DWnU.aXYSYCVY("FileDownload", "Exception in .riv file download callback: " + e10.getMessage());
                ZKBAd.zDWsfFRp(e10);
                net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
                if (mY3jR == null || (aAnYcstELbhX59K = mY3jR.eLbhX59K()) == null) {
                    return;
                }
                aAnYcstELbhX59K.sMxPLer(context, " Exception: " + e10.getLocalizedMessage(), PostPaymentConstants.HAWK_PPS_SCREEN, "rive_file_download");
                return;
            }
        }
        O0DWnU.eszJ2B0a("FileDownload", "Null response  data for .riv file download: " + str);
        net.one97.paytm.pluginupi.MY3jR mY3jR2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR2 == null || (aAnYcstELbhX59K2 = mY3jR2.eLbhX59K()) == null) {
            return;
        }
        aAnYcstELbhX59K2.sMxPLer(context, "Null response  data for .riv", PostPaymentConstants.HAWK_PPS_SCREEN, "rive_file_download");
    }

    public static final void qLLw0g(VolleyError volleyError) {
        if (volleyError != null) {
            ZKBAd.zDWsfFRp(volleyError);
        }
    }

    public static final void rJCQt16(Context context, VolleyError volleyError) {
        Xj.AAnYcst aAnYcstELbhX59K;
        if (volleyError != null) {
            try {
                ZKBAd.zDWsfFRp(volleyError);
            } catch (Exception e10) {
                O0DWnU.aXYSYCVY("FileDownload", "Exception in .riv file error callback: " + e10.getMessage());
                ZKBAd.zDWsfFRp(e10);
                net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
                if (mY3jR == null || (aAnYcstELbhX59K = mY3jR.eLbhX59K()) == null) {
                    return;
                }
                aAnYcstELbhX59K.sMxPLer(context, " error: " + e10.getLocalizedMessage(), PostPaymentConstants.HAWK_PPS_SCREEN, "rive_file_download");
                return;
            }
        }
        O0DWnU.aXYSYCVY("FileDownload", "Error in .riv file download: " + (volleyError != null ? volleyError.getMessage() : null));
    }

    public static final void uTIfLNK0(String str, Context context, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel != null) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(str, context, iJRPaytmDataModel, null), 3, null);
        }
    }

    public static final void uYRSwDm(VolleyError volleyError) {
        if (volleyError != null) {
            ZKBAd.zDWsfFRp(volleyError);
        }
    }

    public static final void zPJpxWz(Context context, String str, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel != null) {
            try {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(context, str, iJRPaytmDataModel, null), 3, null);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    public final void jAM6dcNA(Context context, String str, IJRPaytmDataModel iJRPaytmDataModel) {
        NetworkResponse networkResponse;
        String str2;
        String strConvertString;
        O0DWnU.eszJ2B0a("FileDownload", "saveJsonFile response " + iJRPaytmDataModel);
        if (iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) {
            return;
        }
        String str3 = networkResponse.headers.get("Content-Encoding");
        O0DWnU.eszJ2B0a("FileDownload", "saveJsonFile encoding =  " + str3);
        if (networkResponse.data != null) {
            try {
                if (!TextUtils.isEmpty(str3)) {
                    if (StringsKt.equals$default(str3, "gzip", false, 2, null)) {
                        strConvertString = I1KGSb0S.aXYSYCVY(I1KGSb0S.eszJ2B0a(networkResponse.data));
                    } else if (StringsKt.equals$default(str3, "br", false, 2, null)) {
                        byte[] data = networkResponse.data;
                        Intrinsics.checkNotNullExpressionValue(data, "data");
                        Reader readerConvertReader = BrotliUtils.convertReader(data);
                        strConvertString = readerConvertReader != null ? BrotliUtils.convertString(readerConvertReader) : "";
                    } else {
                        byte[] data2 = networkResponse.data;
                        Intrinsics.checkNotNullExpressionValue(data2, "data");
                        str2 = new String(data2, Charsets.UTF_8);
                    }
                    O0DWnU.eszJ2B0a("FileDownload", "Status Code :: " + networkResponse.statusCode + "\n response.data :: " + ((Object) strConvertString) + " encoding " + str3);
                    JQAVH.eszJ2B0a.q1ORKN(str, context, strConvertString);
                }
                byte[] data3 = networkResponse.data;
                Intrinsics.checkNotNullExpressionValue(data3, "data");
                str2 = new String(data3, Charsets.UTF_8);
                strConvertString = str2;
                O0DWnU.eszJ2B0a("FileDownload", "Status Code :: " + networkResponse.statusCode + "\n response.data :: " + ((Object) strConvertString) + " encoding " + str3);
                JQAVH.eszJ2B0a.q1ORKN(str, context, strConvertString);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                O0DWnU.eszJ2B0a("FileDownload", "saveJsonFile Exception " + e10.getMessage());
            }
        }
    }

    public final long oZ7qYn(InputStream var0, OutputStream var1) throws IOException {
        Intrinsics.checkNotNullParameter(var0, "var0");
        Intrinsics.checkNotNullParameter(var1, "var1");
        wodoxfe.HicDZW.dUI84(var0);
        wodoxfe.HicDZW.dUI84(var1);
        byte[] bArr = new byte[EmiUtil.EMI_PLAN_REQUEST_CODE];
        long j10 = 0;
        while (true) {
            int i10 = var0.read(bArr);
            if (i10 == -1) {
                return j10;
            }
            var1.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public final void q1ORKN(final Context context, final String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        O0DWnU.eszJ2B0a("FileDownload", "downloadJsonFile url " + url);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept", "application/json");
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, context, new U080F(CJRCommonNetworkCall.MethodType.GET, url, new GU39Hcg(), null, new HashMap(map), null, new Response.Listener() { // from class: net.one97.paytm.pluginupi.common.utils.filedownload.N1vNRFSd
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.uTIfLNK0(url, context, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.pluginupi.common.utils.filedownload.XbU7b
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.uYRSwDm(volleyError);
            }
        }, null, 256, null), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void rjljd6i(final Context context, final String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "text/plain");
        net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, context, new U080F(CJRCommonNetworkCall.MethodType.GET, url, new HicDZW(), null, new HashMap(map), null, new Response.Listener() { // from class: net.one97.paytm.pluginupi.common.utils.filedownload.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                W7Cnq5.zPJpxWz(context, url, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.pluginupi.common.utils.filedownload.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                W7Cnq5.qLLw0g(volleyError);
            }
        }, null, 256, null), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
    }

    public final void yxejkub(final Context context, final String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "identity");
        try {
            net.one97.paytm.pluginupi.common.network.HicDZW.rjljd6i(net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a, context, new U080F(CJRCommonNetworkCall.MethodType.GET, url, new HicDZW(), null, new HashMap(map), null, new Response.Listener() { // from class: net.one97.paytm.pluginupi.common.utils.filedownload.RFQ3AA8
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    W7Cnq5.mTWLV(url, context, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: net.one97.paytm.pluginupi.common.utils.filedownload.LNd998w
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    W7Cnq5.rJCQt16(context, volleyError);
                }
            }, null, 256, null), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false, false, null, null, 896, null);
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("FileDownload", "Exception while starting .riv file request: " + e10.getMessage());
            ZKBAd.zDWsfFRp(e10);
        }
    }
}
