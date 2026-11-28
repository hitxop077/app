package net.one97.paytm.nativesdk.paymethods.datasource;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyPostRequest;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.ProcessTransactionRequest;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UILoggerUtils;
import net.one97.paytm.nativesdk.Utils.UpiCheckStatusRequest;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanksResponse;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.TenuresResponse;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ValidateTenureResponse;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.APIReqtGenerator;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CJRVerifyPasscodeResponse;
import net.one97.paytm.nativesdk.common.model.CreateOrderModel;
import net.one97.paytm.nativesdk.common.model.CreateOrderResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.PcfDetailsResponse;
import net.one97.paytm.nativesdk.common.model.SuperCashOfferResponse;
import net.one97.paytm.nativesdk.common.model.UpiCombinationResponse;
import net.one97.paytm.nativesdk.common.model.UpiConsentResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse;
import net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.MerchantStaticConfigInfo;
import net.one97.paytm.nativesdk.common.model.merchantStatus.MerchantStatusResponse;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models.DcEmiMobileNumberEligibilityResponse;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.PromoCodeResponse;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NBResponse;
import net.one97.paytm.nativesdk.instruments.upicollect.models.VerifyVpaResponse;
import net.one97.paytm.nativesdk.linkPayments.models.GenerateTxnTokenResponse;
import net.one97.paytm.nativesdk.linkPayments.models.LinkInfoResponse;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.orflow.promo.model.Body;
import net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse;
import net.one97.paytm.nativesdk.orflow.promo.model.ResultInfo;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankFormItem;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.savedCardProfile.models.response.TokenStatusDetailResponse;
import net.one97.paytm.nativesdk.transactionsummary.model.TxnSummaryResponse;
import net.one97.paytm.nativesdk.transactionsummary.request.TxnSummaryRequestHelper;
import net.one97.paytm.nativesdk.transcation.model.OtpApiResponse;
import net.one97.paytm.nativesdk.walletOtp.WalletOtpRequestHelper;
import net.one97.paytm.nativesdk.walletOtp.model.WalletOtpResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0080\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ³\u00012\u00020\u0001:\u0004²\u0001³\u0001B\u001d\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000fJ\u001a\u0010\u0010\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u001a\u0010\u0013\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0014J\b\u0010\u0017\u001a\u00020\rH\u0002J6\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u0010\u000e\u001a\u00020\u001eJ \u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u0014J \u0010\"\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0014J \u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0014JM\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u001a2\b\u0010*\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00142\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0002\u00101J \u00102\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040\u0014J*\u00105\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u00106\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u0014J*\u00108\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u00010\u001a2\b\u0010:\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0\u0014JJ\u0010<\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u00052\u0016\u0010>\u001a\u0012\u0012\u0004\u0012\u00020@0?j\b\u0012\u0004\u0012\u00020@`A2\b\u0010B\u001a\u0004\u0018\u00010\u00012\b\u0010C\u001a\u0004\u0018\u00010D2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0\u0014J\u001e\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0\u0014J\"\u0010I\u001a\u00020\r2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020@0K2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020E0\u0014J&\u0010\u001f\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0014J\u0018\u0010M\u001a\u00020\r2\b\u0010N\u001a\u0004\u0018\u00010\u001a2\u0006\u0010O\u001a\u00020\u0005J/\u0010P\u001a\u00020\r2\b\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010/2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0\u0014¢\u0006\u0002\u0010UJ\u0016\u0010V\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0\u0014J*\u0010X\u001a\u00020\r2\b\u0010Y\u001a\u0004\u0018\u00010Z2\b\u0010[\u001a\u0004\u0018\u00010\\2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010]0\u0014JP\u0010^\u001a\u00020\r2\b\u0010_\u001a\u0004\u0018\u00010\u001a2\b\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010b\u001a\u00020/2\b\u0010c\u001a\u0004\u0018\u00010\u001a2\b\u0010d\u001a\u0004\u0018\u00010\u001a2\b\u0010<\u001a\u0004\u0018\u00010\\2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010e0\u0014J \u0010f\u001a\u00020\r2\b\u0010g\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J(\u0010h\u001a\u00020\r2\b\u0010i\u001a\u0004\u0018\u00010\u001a2\u0006\u0010j\u001a\u00020\u001a2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010k0\u0014J&\u0010l\u001a\u00020\r2\n\u0010m\u001a\u0006\u0012\u0002\b\u00030n2\b\b\u0002\u0010o\u001a\u00020p2\b\b\u0002\u0010q\u001a\u00020pJ\u0014\u0010r\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020s0\u0014J\u001e\u0010t\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u00010\u001a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020s0\u0014J\u0014\u0010v\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020w0\u0014J\u001c\u0010x\u001a\u00020\r2\u0006\u0010y\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014J5\u0010z\u001a\u00020\r2\b\u0010{\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010|\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\u0010}J1\u0010~\u001a\u00020\r2\u0006\u0010\u007f\u001a\u00020\u001a2\u0007\u0010\u0080\u0001\u001a\u00020\u00052\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u00052\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\u0014JB\u0010\u0083\u0001\u001a\u00020\r2\b\u0010u\u001a\u0004\u0018\u00010\u001a2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001a2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001a2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00012\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u0014J\"\u0010\u0089\u0001\u001a\u00020\r2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00012\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u0014J\"\u0010\u008a\u0001\u001a\u00020\r2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00012\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u0014J \u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001a2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u001aH\u0002J,\u0010\u008d\u0001\u001a\u00020\r2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u001a2\u000f\u0010\u000e\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u008f\u00010\u00142\u0007\u0010\u0090\u0001\u001a\u00020\u0005J \u0010\u0091\u0001\u001a\u00020\r2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J \u0010\u0093\u0001\u001a\u00020\r2\b\u0010\u0094\u0001\u001a\u00030\u0095\u00012\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\u0014J\u0016\u0010\u0097\u0001\u001a\u00020\r2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010\u0014J\u0016\u0010\u0099\u0001\u001a\u00020\r2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010\u0014J\u0015\u0010\u009a\u0001\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J!\u0010\u009b\u0001\u001a\u00020\r2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001a2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010\u0014J\u0016\u0010\u009e\u0001\u001a\u00020\r2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010\u0014J\u001f\u0010 \u0001\u001a\u00020\r2\u0007\u0010¡\u0001\u001a\u00020\u001a2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030¢\u00010\u0014J\u001f\u0010£\u0001\u001a\u00020\r2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030¤\u00010\u00142\u0007\u0010¥\u0001\u001a\u00020\u001aJ-\u0010¦\u0001\u001a\u00030§\u00012\u0007\u0010¨\u0001\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010©\u0001\u001a\u00030\u0098\u00012\b\u0010ª\u0001\u001a\u00030«\u0001J-\u0010¬\u0001\u001a\u00030§\u00012\u0007\u0010¨\u0001\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010©\u0001\u001a\u00030\u0098\u00012\b\u0010ª\u0001\u001a\u00030«\u0001JA\u0010\u00ad\u0001\u001a\u00030§\u00012\u0007\u0010¨\u0001\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010©\u0001\u001a\u00030\u0098\u00012\b\u0010ª\u0001\u001a\u00030«\u00012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001dJ0\u0010®\u0001\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u001a2\u0007\u0010¯\u0001\u001a\u00020\u001a2\u0007\u0010°\u0001\u001a\u00020\u001a2\r\u0010\u000e\u001a\t\u0012\u0005\u0012\u00030±\u00010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006´\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "", "mcontext", "Landroid/content/Context;", "isOrderFlow", "", "<init>", "(Landroid/content/Context;Z)V", "getMcontext", "()Landroid/content/Context;", "()Z", "context", "notifyServerAboutCloseOrder", "", "callback", "Lcom/google/android/gms/tasks/OnSuccessListener;", "dismissDialog", "dialog", "Landroid/app/AlertDialog;", "closeOrderOffUsForLink", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "closeOrderTheia", "closeOrderCart", "fetchPaymentOptions", "fetchPayUrl", "", "requestBodyJson", "headers", "", "Lnet/one97/paytm/nativesdk/network/GenericApiContinuationHandlingCallback;", "fetchCardDetails", SDKConstants.CARD_NUMBER, "Lnet/one97/paytm/nativesdk/orflow/promo/model/GetCardDetailsResponse;", "fetchBinDetails", "bin", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "fetchNBDetails", "nbType", "Lnet/one97/paytm/nativesdk/instruments/netbanking/modal/NBResponse;", "fetchEmiDetails", "channelCode", "emiType", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/EmiResponse;", "offer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "convenienceFee", "", "platformFee", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;Ljava/lang/Double;Ljava/lang/Double;)V", "fetchBalance", "paymentMode", "Lnet/one97/paytm/nativesdk/paymethods/model/fetchBalance/CJRFetchBalanceResponse;", "fetchPromoCodeDetail", "cardType", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/PromoCodeResponse;", "getToken", "encPin", "scope", "Lnet/one97/paytm/nativesdk/common/model/CJRVerifyPasscodeResponse;", "applyOffer", "isSsoAvailable", "paymentOption", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "Lkotlin/collections/ArrayList;", "promoCode", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/ApplyOfferResponse;", "applySuperCashOffer", "payMode", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOfferResponse;", "callOfferDiscoveryApi", "paymentOptions", "", "Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "makeUpiConsentApiCall", SDKConstants.KEY_BANK_CODE, "linkAccount", "fetchPcfDetails", "payMethodArray", "Lorg/json/JSONArray;", "finalTxnAmountExcludingOffer", "Lnet/one97/paytm/nativesdk/common/model/PcfDetailsResponse;", "(Lorg/json/JSONArray;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;)V", "fetchEmiSubventionBanks", "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/EmiSubventionBanksResponse;", "fetchEmiSubventionTenures", "bankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "andFlowOffers", "Lorg/json/JSONObject;", "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/TenuresResponse;", "validateEmiSubventionTenure", "planId", "selectedPlanDetail", "Lnet/one97/paytm/nativesdk/emiSubvention/models/PlanDetail;", "transactionAmount", "cardBin", SFMiYa.AUTOMATIC_SAVED_CARD_ID, "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/ValidateTenureResponse;", "fetchQRPaymentDetails", "qrCodeId", "getFetchCOFTTokenStatusDetail", "orderId", "savedCardVault", "Lnet/one97/paytm/nativesdk/savedCardProfile/models/response/TokenStatusDetailResponse;", "executeRequest", "request", "Lcom/android/volley/Request;", "timeout", "", "retry", "sendWalletOtpRequest", "Lnet/one97/paytm/nativesdk/walletOtp/model/WalletOtpResponse;", "validateWalletOtpRequest", "otp", "checkSubsPaymentStatus", "Lnet/one97/paytm/nativesdk/transactionsummary/model/TxnSummaryResponse;", "postDataOnCallBack", SDKConstants.EXTRA_PROCESSTRANSACTION_INFO, "fetchProcessTransactionInfo", "isAddNewCardFlow", "addSimSubscriptionID", "(Ljava/lang/Boolean;Ljava/lang/String;ZLnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;)V", "fetchUpiCheckStatus", SDKConstants.SEQUENCE_NUMBER, "subsCriptionFlow", "isCircle", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "makeOtpSubmitRequest", "autoRead", "autoSubmit", SDKConstants.EXTRA_BANK_FORM_ITEM, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;", "Lnet/one97/paytm/nativesdk/transcation/model/OtpApiResponse;", "makeOtpCancelRequest", "makeOtpResendRequest", "getValueFromContent", "valueType", "validateVPA", "vpa", "Lnet/one97/paytm/nativesdk/instruments/upicollect/models/VerifyVpaResponse;", "isNumericID", "makeUpiTransactionStatusRequest", SDKConstants.KEY_TRANS_ID, "createOrder", "orderCreateOrderModel", "Lnet/one97/paytm/nativesdk/common/model/CreateOrderModel;", "Lnet/one97/paytm/nativesdk/common/model/CreateOrderResponse;", "makeMerchantStatusRequest", "Lcom/paytm/network/model/IJRPaytmDataModel;", "makeTransactionStatusRequest", "makeTransactionRequest", "getLinkInfo", SFMiYa.EXTRA_INTENT_REFERRAL_SOURCE, "Lnet/one97/paytm/nativesdk/linkPayments/models/LinkInfoResponse;", "generateTxnToken", "Lnet/one97/paytm/nativesdk/linkPayments/models/GenerateTxnTokenResponse;", "getMerchantConfigResponse", "mid", "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfigInfo;", "fetchUpiViaCombination", "Lnet/one97/paytm/nativesdk/common/model/UpiCombinationResponse;", "requestToken", "fetchMerchantInfoApi", "Lcom/paytm/network/CJRCommonNetworkCall;", "url", "modelClass", "callBack", "Lnet/one97/paytm/nativesdk/network/response/NativeSDKApiCallBack;", "fetchMerchantInfoV1Api", "verifyPasscodeAPI", "checkDcEmiMobileNumberEligibility", "mobileNumber", "txnAmount", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/models/DcEmiMobileNumberEligibilityResponse;", "Callback", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSDKRepository {
    private static final String TAG = "NativeSDKRepository";
    private static NativeSDKRepository repository;
    private Context context;
    private final boolean isOrderFlow;
    private final Context mcontext;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0006J!\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "T", "", "onResponse", "", "response", "(Ljava/lang/Object;)V", "onErrorResponse", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/android/volley/VolleyError;", "errorInfo", "(Lcom/android/volley/VolleyError;Ljava/lang/Object;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback<T> {
        void onErrorResponse(VolleyError error, T errorInfo);

        void onResponse(T response);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "repository", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository;", "getInstance", "init", "", "context", "Landroid/content/Context;", "isOrderFlow", "", "destroy", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void destroy() {
            NativeSDKRepository.repository = null;
        }

        public final NativeSDKRepository getInstance() {
            if (NativeSDKRepository.repository == null) {
                if (PaytmSDK.getCallbackListener() != null) {
                    String str = "App Invoke:" + SDKUtility.isAppInvokeFlow() + "   Deferred flow:" + DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk();
                    PaytmSDK.getCallbackListener().logCrashAnalytics(NativeSDKRepository.TAG, "Repository instance found null, flow type: " + str);
                }
                synchronized (NativeSDKRepository.class) {
                    try {
                        if (NativeSDKRepository.repository == null) {
                            NativeSDKRepository.repository = new NativeSDKRepository(PaytmSDK.getAppContext(), DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk(), null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            NativeSDKRepository nativeSDKRepository = NativeSDKRepository.repository;
            Intrinsics.checkNotNull(nativeSDKRepository);
            return nativeSDKRepository;
        }

        public final void init(Context context, boolean isOrderFlow) {
            NativeSDKRepository.repository = new NativeSDKRepository(context != null ? context.getApplicationContext() : null, isOrderFlow, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ NativeSDKRepository(Context context, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z10);
    }

    private final void closeOrderCart() {
        HashMap map = new HashMap();
        map.put(SDKConstants.CHANNEL, "WAP");
        map.put(SDKConstants.VERSION, "2");
        map.put("client", "WAP");
        map.put("child_site_id", "1");
        map.put("site_id", "1");
        map.put("order_id", MerchantBL.getMerchantInstance().getOrderId());
        if (DirectPaymentBL.getInstance().isBackPressedOnPGPage()) {
            map.put(SDKConstants.pg_back_button, "true");
            map.put(SDKConstants.user_wait_time, (System.currentTimeMillis() - DirectPaymentBL.getInstance().getTimeOfEnteringPGPage()) + "ms");
        }
        HashMap map2 = new HashMap();
        map2.put("Content-Type", "application/x-www-form-urlencoded");
        NetworkUrlUtils.setSSOTokenHeader("sso_token", map2);
        String strAddParams = NetworkUrlUtils.addParams(NativeSdkGtmLoader.getCloseOrderCartUrl(), map);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddParams, null, new BaseDataModel(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.closeOrderCart.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
            }
        }, strAddParams), map2, false, 0, 0, null, null, 992, null);
    }

    private final void closeOrderOffUsForLink(final Callback<ProcessTransactionInfo> callback) {
        String mid = MerchantBL.getMerchantInstance().getMid();
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        String closeOrderOffusUrl = NativeSdkGtmLoader.getCloseOrderOffusUrl(mid, orderId);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, closeOrderOffusUrl, APIReqtGenerator.createJSONForCancelOrderOffus(mid, orderId), new ProcessTransactionInfo(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.closeOrderOffUsForLink.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                Callback<ProcessTransactionInfo> callback2 = callback;
                if (callback2 != null) {
                    callback2.onErrorResponse(error, null);
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Close Order"));
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo");
                ProcessTransactionInfo processTransactionInfo = (ProcessTransactionInfo) response;
                Callback<ProcessTransactionInfo> callback2 = callback;
                if (callback2 != null) {
                    callback2.onResponse(processTransactionInfo);
                }
            }
        }, closeOrderOffusUrl), null, true, 0, 0, null, null, 976, null);
    }

    public static /* synthetic */ void executeRequest$default(NativeSDKRepository nativeSDKRepository, Request request, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 2500;
        }
        if ((i12 & 4) != 0) {
            i11 = 2;
        }
        nativeSDKRepository.executeRequest(request, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchProcessTransactionInfo$lambda$3(NativeSDKRepository nativeSDKRepository, Callback callback, boolean z10, String str) {
        Context context = nativeSDKRepository.context;
        Intrinsics.checkNotNull(context);
        new ProcessTransactionRequest(context, str, callback, z10).executePTCRequest();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void fetchUpiCheckStatus$default(NativeSDKRepository nativeSDKRepository, String str, boolean z10, boolean z11, Callback callback, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        nativeSDKRepository.fetchUpiCheckStatus(str, z10, z11, callback);
    }

    private final String getValueFromContent(BankFormItem bankFormItem, String valueType) {
        Object content;
        try {
            switch (valueType) {
                case "txnToken":
                    content = bankFormItem != null ? bankFormItem.getContent() : null;
                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                    return (String) ((Map) content).get("txnToken");
                case "orderId":
                    content = bankFormItem != null ? bankFormItem.getContent() : null;
                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                    return (String) ((Map) content).get("orderId");
                case "mbid":
                    content = bankFormItem != null ? bankFormItem.getContent() : null;
                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                    return (String) ((Map) content).get(SDKConstants.mbid);
                case "requestType":
                    content = bankFormItem != null ? bankFormItem.getContent() : null;
                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                    return (String) ((Map) content).get("requestType");
                default:
                    return "";
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeUpiConsentApiCall$lambda$0(String str, boolean z10, HashMap map) {
        try {
            String string = Uri.parse(NativeSdkGtmLoader.getUpiConsentApi()).buildUpon().appendQueryParameter("seq-no", (String) map.get(SDKConstants.SEQUENCE_NUMBER)).appendQueryParameter("device-id", (String) map.get("deviceId")).appendQueryParameter("timestamp", String.valueOf(System.currentTimeMillis())).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map3.put(SDKConstants.content_type, "application/json");
            map3.put(SDKConstants.CHANNEL, "paytm");
            NetworkUrlUtils.setSSOTokenHeader("channel-token", map3);
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, string, APIReqtGenerator.createJsonForMakeUpiConsentApiCall(str, z10), new UpiConsentResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository$makeUpiConsentApiCall$1$1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    LogUtility.d("upiConsentApi", "upi consent api error");
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.UpiConsentResponse");
                    LogUtility.d("upiConsentApi", "upi consent api success");
                    if (Intrinsics.areEqual(((UpiConsentResponse) response).getStatus(), "SUCCESS")) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_CONSENT, SDKConstants.GA_UPI_ACCOUNT_LINKED, MerchantBL.getMerchantInstance().getOrderId(), "Success", MerchantBL.getMerchantInstance().getMid()));
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_CONSENT, SDKConstants.GA_UPI_ACCOUNT_LINKED, MerchantBL.getMerchantInstance().getOrderId(), "Failed", MerchantBL.getMerchantInstance().getMid()));
                    }
                }
            }, string), map3, true, 0, 0, null, map2, 448, null);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void notifyServerAboutCloseOrder$default(NativeSDKRepository nativeSDKRepository, Context context, OnSuccessListener onSuccessListener, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 2) != 0) {
            onSuccessListener = null;
        }
        nativeSDKRepository.notifyServerAboutCloseOrder(context, onSuccessListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postDataOnCallBack$lambda$2(Callback callback, VolleyError volleyError) {
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Post Data on CallBack"));
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, volleyError.getLocalizedMessage()));
        }
        callback.onErrorResponse(volleyError, null);
    }

    public final void applyOffer(boolean isSsoAvailable, ArrayList<ApplyPromoRequest.PaymentOption> paymentOption, Object promoCode, EmiDetailsModel emiDetailsModel, final Callback<ApplyOfferResponse> callback) {
        Intrinsics.checkNotNullParameter(paymentOption, "paymentOption");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String offerApplyUrl = NativeSdkGtmLoader.getOfferApplyUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        Intrinsics.checkNotNullExpressionValue(offerApplyUrl, "getOfferApplyUrl(...)");
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, offerApplyUrl, new Gson().toJson(APIReqtGenerator.getApplyPromoRequestObj(isSsoAvailable, paymentOption)), new ApplyOfferResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.applyOffer.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Apply Offers"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<ApplyOfferResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse");
                callback2.onResponse((ApplyOfferResponse) response);
            }
        }, offerApplyUrl), null, false, 5000, 0, null, null, 944, null);
    }

    public final void applySuperCashOffer(String payMode, final Callback<SuperCashOfferResponse> callback) {
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String superCashUrl = NativeSdkGtmLoader.getSuperCashUrl();
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, superCashUrl, new Gson().toJson(APIReqtGenerator.getSuperCashRequestObj(payMode)), new SuperCashOfferResponse(null, 1, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.applySuperCashOffer.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<SuperCashOfferResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.SuperCashOfferResponse");
                callback2.onResponse((SuperCashOfferResponse) response);
            }
        }, superCashUrl), null, false, 0, 0, null, null, 1008, null);
    }

    public final void callOfferDiscoveryApi(List<? extends ApplyPromoRequest.PaymentOption> paymentOptions, final Callback<ApplyOfferResponse> callback) {
        Intrinsics.checkNotNullParameter(paymentOptions, "paymentOptions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String offerDiscoveryUrl = NativeSdkGtmLoader.getOfferDiscoveryUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        ApplyOfferResponse applyOfferResponseRetrieveCachedDiscoveryResponse = ApiSession.getInstance().retrieveCachedDiscoveryResponse(paymentOptions);
        if (applyOfferResponseRetrieveCachedDiscoveryResponse != null) {
            callback.onResponse(applyOfferResponseRetrieveCachedDiscoveryResponse);
        } else {
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, offerDiscoveryUrl, APIReqtGenerator.createJsonForOfferDiscoveryApiCall(paymentOptions, true), new ApplyOfferResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.callOfferDiscoveryApi.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Callback<ApplyOfferResponse> callback2 = callback;
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse");
                    callback2.onResponse((ApplyOfferResponse) response);
                }
            }, offerDiscoveryUrl), null, false, 0, 0, null, null, 1008, null);
        }
    }

    public final void checkDcEmiMobileNumberEligibility(String bankCode, String mobileNumber, String txnAmount, final Callback<DcEmiMobileNumberEligibilityResponse> callback) {
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
        Intrinsics.checkNotNullParameter(callback, "callback");
        DcEmiMobileNumberEligibilityResponse dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility = ApiSession.getInstance().checkDcEmiCachedEligibility(bankCode);
        if (dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility != null && Intrinsics.areEqual(mobileNumber, dcEmiMobileNumberEligibilityResponseCheckDcEmiCachedEligibility.getEligibleMobileNumber())) {
            callback.onResponse(ApiSession.getInstance().checkDcEmiCachedEligibility(bankCode));
            return;
        }
        String dcEmiMobileNumberEligibilityCheckUrl = NativeSdkGtmLoader.getDcEmiMobileNumberEligibilityCheckUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, dcEmiMobileNumberEligibilityCheckUrl, APIReqtGenerator.createJsonForDcEmiMobileEligibilityCheck(bankCode, mobileNumber, txnAmount), new DcEmiMobileNumberEligibilityResponse(null, null, null, 7, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.checkDcEmiMobileNumberEligibility.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                Callback<DcEmiMobileNumberEligibilityResponse> callback2 = callback;
                Intrinsics.checkNotNull(errorInfo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.models.DcEmiMobileNumberEligibilityResponse");
                callback2.onErrorResponse(error, (DcEmiMobileNumberEligibilityResponse) errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                List<DcEmiMobileNumberEligibilityResponse.Body.EmiEligibility> emiEligibility;
                if (response instanceof DcEmiMobileNumberEligibilityResponse) {
                    DcEmiMobileNumberEligibilityResponse.Body body = ((DcEmiMobileNumberEligibilityResponse) response).getBody();
                    if (((body == null || (emiEligibility = body.getEmiEligibility()) == null) ? 0 : emiEligibility.size()) > 0) {
                        callback.onResponse(response);
                    } else {
                        callback.onErrorResponse(null, response);
                    }
                }
            }
        }, dcEmiMobileNumberEligibilityCheckUrl), null, false, 0, 0, null, null, 1008, null);
    }

    public final void checkSubsPaymentStatus(final Callback<TxnSummaryResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        new HashMap();
        String strPostCheckStatus = NativeSdkGtmLoader.postCheckStatus(MerchantBL.getMerchantInstance().getMid());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strPostCheckStatus, TxnSummaryRequestHelper.INSTANCE.getInstance().createCheckStatusRequest(), new TxnSummaryResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.checkSubsPaymentStatus.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<TxnSummaryResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.transactionsummary.model.TxnSummaryResponse");
                callback2.onResponse((TxnSummaryResponse) response);
            }
        }, strPostCheckStatus), null, false, 0, 0, null, null, 1008, null);
    }

    public final void closeOrderTheia(final Callback<Object> callback) {
        String mid = MerchantBL.getMerchantInstance().getMid();
        String orderId = MerchantBL.getMerchantInstance().getOrderId();
        String closeOrderOffusUrl = NativeSdkGtmLoader.getCloseOrderOffusUrl(mid, orderId);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, closeOrderOffusUrl, APIReqtGenerator.createJSONForCancelOrderOffus(mid, orderId), new BaseDataModel(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.closeOrderTheia.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                Callback<Object> callback2 = callback;
                if (callback2 != null) {
                    callback2.onErrorResponse(error, null);
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Close Order"));
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<Object> callback2 = callback;
                if (callback2 != null) {
                    callback2.onResponse(response);
                }
            }
        }, closeOrderOffusUrl), null, true, 0, 0, null, null, 976, null);
    }

    public final void createOrder(final CreateOrderModel orderCreateOrderModel, final Callback<CreateOrderResponse> callback) {
        Intrinsics.checkNotNullParameter(orderCreateOrderModel, "orderCreateOrderModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, orderCreateOrderModel.getUrl(), orderCreateOrderModel.getBody().toString(), new CreateOrderResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.createOrder.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Create Order"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.CreateOrderResponse");
                CreateOrderResponse createOrderResponse = (CreateOrderResponse) data;
                if (StringsKt.equals(createOrderResponse.getStatus(), "success", true) && !TextUtils.isEmpty(createOrderResponse.getORDER_ID())) {
                    callback.onResponse(createOrderResponse);
                    return;
                }
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Create Order"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, createOrderResponse.getMessage()));
                }
                AnalyticsEventUtils.sendApiErrorGAEvent(null, createOrderResponse, orderCreateOrderModel.getUrl());
                callback.onErrorResponse(new CustomVolleyError(""), createOrderResponse);
            }
        }, orderCreateOrderModel.getUrl()), orderCreateOrderModel.getHeaders(), false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 928, null);
    }

    public final void dismissDialog(Context context, AlertDialog dialog) {
        if (context == null || !(context instanceof Activity) || ((Activity) context).isFinishing() || dialog == null) {
            return;
        }
        dialog.dismiss();
    }

    public final void executeRequest(Request<?> request, int timeout, int retry) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.setRetryPolicy(new DefaultRetryPolicy(timeout, retry, 1.0f));
        VolleyRequestQueue.getInstance(this.context).addToRequestQueue(request);
    }

    public final void fetchBalance(String paymentMode, final Callback<CJRFetchBalanceResponse> callback) {
        String fetchBalanceUrl;
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        NetworkUrlUtils.setLangCodeHeader(map);
        if (this.isOrderFlow) {
            fetchBalanceUrl = NativeSdkGtmLoader.getFetchBalanceUrl(MerchantBL.getMerchantInstance().getMid());
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                fetchBalanceUrl = NetworkUrlUtils.setRefIdInQueryParam(fetchBalanceUrl);
            } else {
                NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
            }
        } else {
            fetchBalanceUrl = NativeSdkGtmLoader.getFetchBalanceUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
        }
        String str = fetchBalanceUrl;
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, str, APIReqtGenerator.createJsonForFetchBalance(paymentMode, this.isOrderFlow), new CJRFetchBalanceResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchBalance.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Balance"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<CJRFetchBalanceResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse");
                callback2.onResponse((CJRFetchBalanceResponse) response);
            }
        }, str), map, false, 0, 0, null, null, 992, null);
    }

    public final void fetchBinDetails(String bin, final Callback<BinResponse> callback) {
        String binDetails;
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        if (this.isOrderFlow || DirectPaymentBL.getInstance().isPennyDropFlow()) {
            binDetails = NativeSdkGtmLoader.getBinDetails(MerchantBL.getMerchantInstance().getMid());
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                binDetails = NetworkUrlUtils.setRefIdInQueryParam(binDetails);
            } else {
                NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
            }
        } else {
            binDetails = NativeSdkGtmLoader.getBinDetails(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
        }
        String str = binDetails;
        NetworkUrlUtils.setLangCodeHeader(map);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, str, APIReqtGenerator.createJsonForBinAPI(bin, this.isOrderFlow), new BinResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchBinDetails.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Bin Details"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                Callback<BinResponse> callback2 = callback;
                Intrinsics.checkNotNull(errorInfo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse");
                callback2.onErrorResponse(error, (BinResponse) errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<BinResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse");
                callback2.onResponse((BinResponse) response);
            }
        }, str), map, false, 0, 0, null, null, 992, null);
    }

    public final void fetchCardDetails(String cardNumber, final Callback<GetCardDetailsResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String mid = MerchantBL.getMerchantInstance().getMid();
        String ssoToken = MerchantBL.getMerchantInstance().getSsoToken();
        final String cardDetails = NativeSdkGtmLoader.getCardDetails(mid);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, cardDetails, APIReqtGenerator.createJsonForFetchCardDetails(cardNumber, mid, ssoToken), new GetCardDetailsResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchCardDetails.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                Callback<GetCardDetailsResponse> callback2 = callback;
                Intrinsics.checkNotNull(errorInfo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse");
                callback2.onErrorResponse(error, (GetCardDetailsResponse) errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                try {
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.orflow.promo.model.GetCardDetailsResponse");
                    GetCardDetailsResponse getCardDetailsResponse = (GetCardDetailsResponse) response;
                    Body body = getCardDetailsResponse.getBody();
                    Intrinsics.checkNotNull(body);
                    ResultInfo resultInfo = body.getResultInfo();
                    Intrinsics.checkNotNull(resultInfo);
                    if (StringsKt.equals("S", resultInfo.getResultStatus(), true)) {
                        callback.onResponse(getCardDetailsResponse);
                        return;
                    }
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Card Details"));
                        Body body2 = getCardDetailsResponse.getBody();
                        Intrinsics.checkNotNull(body2);
                        ResultInfo resultInfo2 = body2.getResultInfo();
                        Intrinsics.checkNotNull(resultInfo2);
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, resultInfo2.getResultCode()));
                    }
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, response, cardDetails);
                    callback.onErrorResponse(null, getCardDetailsResponse);
                } catch (Exception e10) {
                    LogUtility.printStackTrace(NativeSDKRepository.TAG, e10);
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, response, cardDetails);
                    callback.onErrorResponse(null, null);
                }
            }
        }, cardDetails), null, false, 0, 0, null, null, 1008, null);
    }

    public final void fetchEmiDetails(String channelCode, String emiType, final Callback<EmiResponse> callback, ApplyPromoResponse.PaymentOffer offer, Double convenienceFee, Double platformFee) {
        String emiDetailsUrl;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
            NetworkUrlUtils.setLangCodeHeader(map);
            if (this.isOrderFlow) {
                emiDetailsUrl = NativeSdkGtmLoader.getEmiDetailsUrl(MerchantBL.getMerchantInstance().getMid());
                Intrinsics.checkNotNull(emiDetailsUrl);
            } else {
                emiDetailsUrl = NativeSdkGtmLoader.getEmiDetailsUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
                Intrinsics.checkNotNull(emiDetailsUrl);
            }
            String str = emiDetailsUrl;
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, str, APIReqtGenerator.createJsonForEmiDetailsAPI(channelCode, emiType, this.isOrderFlow, offer, convenienceFee, platformFee), new EmiResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchEmiDetails.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch EMI Details"));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                    }
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    callback.onResponse((EmiResponse) response);
                }
            }, str), map, false, 0, 0, null, null, 992, null);
        } catch (Exception unused) {
            Context context = this.context;
            Intrinsics.checkNotNull(context);
            callback.onErrorResponse(new CustomVolleyError(context.getString(R.string.pg_native_init_request_data_error)), null);
        }
    }

    public final void fetchEmiSubventionBanks(final Callback<EmiSubventionBanksResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String eMISubventionBankList = NativeSdkGtmLoader.getEMISubventionBankList(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        try {
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, eMISubventionBankList, APIReqtGenerator.createJsonForEMISubventionBankAPI(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubventionDetails()), new EmiSubventionBanksResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchEmiSubventionBanks.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanksResponse");
                    EmiSubventionBanksResponse emiSubventionBanksResponse = (EmiSubventionBanksResponse) response;
                    if (StringsKt.equals("S", emiSubventionBanksResponse.getBody().getResultInfo().getResultStatus(), true)) {
                        callback.onResponse(emiSubventionBanksResponse);
                        return;
                    }
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch EMI Subvention Banks"));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, emiSubventionBanksResponse.getBody().getResultInfo().getResultCode()));
                    }
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, response, eMISubventionBankList);
                    callback.onErrorResponse(null, emiSubventionBanksResponse);
                }
            }, eMISubventionBankList), null, true, 0, 0, null, null, 976, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void fetchEmiSubventionTenures(BankData bankData, JSONObject andFlowOffers, final Callback<TenuresResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String eMISubventionTenures = NativeSdkGtmLoader.getEMISubventionTenures(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        try {
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, eMISubventionTenures, APIReqtGenerator.createJsonForEMISubventionTenures(bankData, andFlowOffers, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubventionDetails()), new TenuresResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchEmiSubventionTenures.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.aio.emi_subvention.models.TenuresResponse");
                    TenuresResponse tenuresResponse = (TenuresResponse) response;
                    if (StringsKt.equals("S", tenuresResponse.getEmiPlan().getResultInfo().getResultStatus(), true)) {
                        callback.onResponse(tenuresResponse);
                        return;
                    }
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch EMI Subvention Tenures"));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, tenuresResponse.getEmiPlan().getResultInfo().getResultCode()));
                    }
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, response, eMISubventionTenures);
                    callback.onErrorResponse(null, tenuresResponse);
                }
            }, eMISubventionTenures), null, false, 0, 0, null, null, 1008, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final CJRCommonNetworkCall fetchMerchantInfoApi(String url, String requestBodyJson, IJRPaytmDataModel modelClass, NativeSDKApiCallBack callBack) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestBodyJson, "requestBodyJson");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        return GenericApiCall.INSTANCE.getCJRCommonNetworkCall(url, requestBodyJson, null, new GenericApiContinuationHandlingCallback(callBack, url), modelClass, SDKConstants.DEFAULT_TIMEOUT, 2, CJRCommonNetworkCall.MethodType.POST, null);
    }

    public final CJRCommonNetworkCall fetchMerchantInfoV1Api(String url, String requestBodyJson, IJRPaytmDataModel modelClass, NativeSDKApiCallBack callBack) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestBodyJson, "requestBodyJson");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        return GenericApiCall.INSTANCE.getCJRCommonNetworkCall(url, requestBodyJson, null, new GenericApiContinuationHandlingCallback(callBack, url), modelClass, SDKConstants.DEFAULT_TIMEOUT, 2, CJRCommonNetworkCall.MethodType.POST, null);
    }

    public final void fetchNBDetails(String nbType, final Callback<NBResponse> callback) {
        String nBList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        if (this.isOrderFlow) {
            nBList = NativeSdkGtmLoader.getNBList(MerchantBL.getMerchantInstance().getMid());
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                nBList = NetworkUrlUtils.setRefIdInQueryParam(nBList);
            } else {
                NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
            }
        } else {
            nBList = NativeSdkGtmLoader.getNBList(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            NetworkUrlUtils.setSSOTokenHeader("SSO_TOKEN", map);
        }
        String str = nBList;
        NetworkUrlUtils.setLangCodeHeader(map);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, str, APIReqtGenerator.createJsonForNBAPI(nbType, this.isOrderFlow), new NBResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchNBDetails.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch NB Details"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<NBResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.netbanking.modal.NBResponse");
                callback2.onResponse((NBResponse) response);
            }
        }, str), map, false, 0, 0, null, null, 992, null);
    }

    public final void fetchPaymentOptions(String fetchPayUrl, String requestBodyJson, Map<String, String> headers, GenericApiContinuationHandlingCallback callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, fetchPayUrl, requestBodyJson, new CJPayMethodResponse(), callback, headers, false, SDKConstants.TIMEOUT_40, 0, null, null, 800, null);
    }

    public final void fetchPcfDetails(JSONArray payMethodArray, Double finalTxnAmountExcludingOffer, final Callback<PcfDetailsResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String pcfDetails = NativeSdkGtmLoader.getPcfDetails(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, pcfDetails, APIReqtGenerator.createJsonForFetchPcfDetails(payMethodArray, finalTxnAmountExcludingOffer), new PcfDetailsResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchPcfDetails.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Card Details"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<PcfDetailsResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.PcfDetailsResponse");
                callback2.onResponse((PcfDetailsResponse) response);
            }
        }, pcfDetails), null, false, 0, 0, null, null, 1008, null);
    }

    public final void fetchProcessTransactionInfo(Boolean isAddNewCardFlow, String requestBodyJson, final boolean addSimSubscriptionID, final Callback<ProcessTransactionInfo> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PTCRequestPreProcessor.INSTANCE.preProcessRequest(isAddNewCardFlow, requestBodyJson, new Function1() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeSDKRepository.fetchProcessTransactionInfo$lambda$3(this.njNibPNp, callback, addSimSubscriptionID, (String) obj);
            }
        });
    }

    public final void fetchPromoCodeDetail(String cardNumber, String cardType, final Callback<PromoCodeResponse> callback) {
        String promoCodeApiUrl;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isOrderFlow) {
            promoCodeApiUrl = NativeSdkGtmLoader.getPromoCodeApiUrl(MerchantBL.getMerchantInstance().getMid());
            Intrinsics.checkNotNull(promoCodeApiUrl);
        } else {
            promoCodeApiUrl = NativeSdkGtmLoader.getPromoCodeApiUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
            Intrinsics.checkNotNull(promoCodeApiUrl);
        }
        String str = promoCodeApiUrl;
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, str, APIReqtGenerator.createJSONForFetchPromo(cardNumber, cardType), new PromoCodeResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchPromoCodeDetail.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Promo Code"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                callback.onResponse((PromoCodeResponse) response);
            }
        }, str), null, true, 0, 0, null, null, 976, null);
    }

    public final void fetchQRPaymentDetails(String qrCodeId, final Callback<Object> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            String string = Uri.parse(NativeSdkGtmLoader.fetchQRPaymentDetails()).buildUpon().appendQueryParameter("appVersion", "1.0").build().toString();
            String strCreateJSONForFetchQRPaymentDetails = APIReqtGenerator.createJSONForFetchQRPaymentDetails(qrCodeId);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, string, strCreateJSONForFetchQRPaymentDetails, new ValidateTenureResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchQRPaymentDetails.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    callback.onResponse(response);
                }
            }, string), map, false, 0, 0, null, null, 992, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void fetchUpiCheckStatus(String seqNo, boolean subsCriptionFlow, boolean isCircle, Callback<UpiCheckStatusResponse> callback) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isCircle) {
            Context context = this.context;
            Intrinsics.checkNotNull(context);
            new UpiCheckStatusRequest(context, seqNo, callback).executePostPaymentCheckStatusRequest();
        } else if (subsCriptionFlow) {
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2);
            new UpiCheckStatusRequest(context2, seqNo, callback).executeUpiMandateCheckStatusRequest();
        } else {
            Context context3 = this.context;
            Intrinsics.checkNotNull(context3);
            new UpiCheckStatusRequest(context3, seqNo, callback).executeUpiCheckStatusRequest();
        }
    }

    public final void fetchUpiViaCombination(final Callback<UpiCombinationResponse> callback, String requestToken) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestToken, "requestToken");
        String upiViaCombinationUrl = NativeSdkGtmLoader.getUpiViaCombinationUrl();
        boolean zIsSubsCriptionFlow = DirectPaymentBL.getInstance().isSubsCriptionFlow();
        Map<String, String> mapCreateHeaderForUpiViaCombination = APIReqtGenerator.createHeaderForUpiViaCombination(this.context, requestToken, zIsSubsCriptionFlow);
        HashMap map = new HashMap();
        if (zIsSubsCriptionFlow) {
            map.put("initiationMode", "04");
            map.put("purposeCode", "14");
        } else {
            map.put("initiationMode", "00");
        }
        map.put("pcVersion", "4.1");
        map.put("mcc", MerchantBL.getMerchantInstance().getMcc());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, upiViaCombinationUrl, null, new UpiCombinationResponse(null, null, null, null, null, null, 63, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchUpiViaCombination.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.UpiCombinationResponse");
                callback.onResponse((UpiCombinationResponse) response);
            }
        }, upiViaCombinationUrl), mapCreateHeaderForUpiViaCombination, false, SDKConstants.DEFAULT_TIMEOUT, 0, CJRCommonNetworkCall.MethodType.GET, map, 32, null);
    }

    public final void generateTxnToken(final Callback<GenerateTxnTokenResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String generateTxnTokenUrl = NativeSdkGtmLoader.getGenerateTxnTokenUrl();
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, generateTxnTokenUrl, APIReqtGenerator.createJSONForGenerateTxnToken(MerchantBL.getMerchantInstance().getLinkId()), new GenerateTxnTokenResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.generateTxnToken.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.linkPayments.models.GenerateTxnTokenResponse");
                callback.onResponse((GenerateTxnTokenResponse) response);
            }
        }, generateTxnTokenUrl), null, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 816, null);
    }

    public final void getFetchCOFTTokenStatusDetail(String orderId, String savedCardVault, final Callback<TokenStatusDetailResponse> callback) {
        Intrinsics.checkNotNullParameter(savedCardVault, "savedCardVault");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            String string = Uri.parse(NativeSdkGtmLoader.getFetchTokenDetailUrl()).buildUpon().appendQueryParameter("appVersion", "1.0").build().toString();
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, string, APIReqtGenerator.createJSONForFetchCoftTokenStatusDetail(orderId, savedCardVault), new TokenStatusDetailResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.getFetchCOFTTokenStatusDetail.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Callback<TokenStatusDetailResponse> callback2 = callback;
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.savedCardProfile.models.response.TokenStatusDetailResponse");
                    callback2.onResponse((TokenStatusDetailResponse) response);
                }
            }, string), map, false, 0, 0, null, null, 992, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void getLinkInfo(String referralSource, final Callback<LinkInfoResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getLinkInfoUrl() + MerchantBL.getMerchantInstance().getLinkId() + "/" + MerchantBL.getMerchantInstance().getLinkName());
        HashMap map = new HashMap();
        NetworkUrlUtils.setSSOTokenHeader(SDKConstants.KEY_SSO_TOKEN, map);
        map.put("osType", SDKConstants.OS_TYPE);
        Intrinsics.checkNotNull(referralSource);
        map.put(SDKConstants.REFERER, referralSource);
        Context context = this.context;
        String str = "";
        if (context != null) {
            Intrinsics.checkNotNull(context);
            String appVersionName = DeviceInfoUtils.getAppVersionName(context);
            if (appVersionName != null) {
                str = appVersionName;
            }
        }
        map.put("appVersion", str);
        map.put(SDKConstants.KEY_PHONE_MODEL, DeviceInfoUtils.getDeviceModelName());
        if (DirectPaymentBL.getInstance().getCustomerId() != null) {
            map.put("custId", DirectPaymentBL.getInstance().getCustomerId());
        }
        map.put("CHANNEL_ID", SDKConstants.APP);
        if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getToken()) && !TextUtils.isEmpty(MerchantBL.getMerchantInstance().getOrderId())) {
            map.put(SDKConstants.KEY_SKIP_TXN_TOKEN_CREATION, "true");
        } else if (!TextUtils.isEmpty(MerchantBL.getMerchantInstance().getLinkQuery())) {
            String linkQuery = MerchantBL.getMerchantInstance().getLinkQuery();
            Intrinsics.checkNotNullExpressionValue(linkQuery, "getLinkQuery(...)");
            List<String> listSplit$default = StringsKt.split$default((CharSequence) linkQuery, new String[]{"&"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() > 2) {
                for (String str2 : listSplit$default) {
                    String strSubstring = str2.substring(0, StringsKt.indexOf$default((CharSequence) str2, SFMiYa.EQUAL_TO, 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str2.substring(StringsKt.indexOf$default((CharSequence) str2, SFMiYa.EQUAL_TO, 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    if (!Intrinsics.areEqual(strSubstring, SDKConstants.KEY_LINK_NAME) && !Intrinsics.areEqual(strSubstring, SDKConstants.KEY_LINKID)) {
                        map.put(strSubstring, strSubstring2);
                    }
                }
            }
        }
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddAuthDefaultParams, null, new LinkInfoResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.getLinkInfo.2
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                Callback<LinkInfoResponse> callback2 = callback;
                Intrinsics.checkNotNull(callback2);
                callback2.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.linkPayments.models.LinkInfoResponse");
                Callback<LinkInfoResponse> callback2 = callback;
                Intrinsics.checkNotNull(callback2);
                callback2.onResponse((LinkInfoResponse) response);
            }
        }, strAddAuthDefaultParams), map, false, SDKConstants.DEFAULT_TIMEOUT, 0, CJRCommonNetworkCall.MethodType.GET, null, 544, null);
    }

    public final Context getMcontext() {
        return this.mcontext;
    }

    public final void getMerchantConfigResponse(String mid, final Callback<MerchantStaticConfigInfo> callback) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String merchantStaticConfig = NativeSdkGtmLoader.getMerchantStaticConfig();
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, merchantStaticConfig, APIReqtGenerator.createJsonForMerchantConfigMapping(mid), new MerchantStaticConfigInfo(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.getMerchantConfigResponse.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo.MerchantStaticConfigInfo");
                callback.onResponse((MerchantStaticConfigInfo) response);
            }
        }, merchantStaticConfig), null, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 816, null);
    }

    public final void getToken(String encPin, String scope, final Callback<CJRVerifyPasscodeResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            HashMap map = new HashMap();
            map.put("Authorization", MerchantBL.getMerchantInstance().getAuthentication());
            map.put("Content-Type", "application/x-www-form-urlencoded");
            NetworkUrlUtils.setSSOTokenHeader("session_token", map);
            String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getToken());
            String str = "grant_type=" + URLEncoder.encode("password", "UTF-8") + "&login_id=" + URLEncoder.encode(MerchantBL.getMerchantInstance().getMobileNumber(), "UTF-8") + "&login_secret=" + URLEncoder.encode(encPin, "UTF-8") + "&scope=" + URLEncoder.encode(scope, "UTF-8") + "&login_id_type=" + URLEncoder.encode(HicDZW.KEY_PHONE, "UTF-8") + "&login_secret_type=" + URLEncoder.encode("passcode", "UTF-8");
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddAuthDefaultParams, str, new CJRVerifyPasscodeResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.getToken.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Get Token"));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                    }
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Callback<CJRVerifyPasscodeResponse> callback2 = callback;
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.CJRVerifyPasscodeResponse");
                    callback2.onResponse((CJRVerifyPasscodeResponse) response);
                }
            }, strAddAuthDefaultParams), map, false, 0, 0, null, null, 992, null);
        } catch (Exception unused) {
            Context context = this.context;
            Intrinsics.checkNotNull(context);
            callback.onErrorResponse(new CustomVolleyError(context.getString(R.string.pg_native_create_request_data_error)), null);
        }
    }

    /* JADX INFO: renamed from: isOrderFlow, reason: from getter */
    public final boolean getIsOrderFlow() {
        return this.isOrderFlow;
    }

    public final void makeMerchantStatusRequest(final Callback<IJRPaytmDataModel> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String merchantStatusUrl = NativeSdkGtmLoader.getMerchantStatusUrl();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SDKConstants.MID, MerchantBL.getMerchantInstance().getMid());
        jSONObject.put(SDKConstants.VERSION, "v1");
        jSONObject.put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis());
        jSONObject.put(SDKConstants.REQUEST_ID, Lx1jI.d3penA(this.context) + System.currentTimeMillis());
        jSONObject.put(SDKConstants.CLIENT_ID, MerchantBL.getMerchantInstance().getClientId());
        jSONObject.put("token", MerchantBL.getMerchantInstance().getSsoToken());
        jSONObject.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ORDERID", MerchantBL.getMerchantInstance().getOrderId());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(SDKConstants.HEAD, jSONObject);
        jSONObject3.put(SDKConstants.BODY, jSONObject2);
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("token", MerchantBL.getMerchantInstance().getSsoToken());
        map.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, merchantStatusUrl, jSONObject3.toString(), new MerchantStatusResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeMerchantStatusRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                callback.onResponse(response);
            }
        }, merchantStatusUrl), map, false, SDKConstants.DEFAULT_TIMEOUT, 1, null, null, 800, null);
    }

    public final void makeOtpCancelRequest(BankFormItem bankFormItem, final Callback<OtpApiResponse> callback) {
        Object headers;
        Map mapAsMutableMap;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String actionUrl = bankFormItem != null ? bankFormItem.getActionUrl() : null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("txnToken", getValueFromContent(bankFormItem, "txnToken"));
            jSONObject.put("requestType", getValueFromContent(bankFormItem, "requestType"));
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        if (bankFormItem != null) {
            try {
                headers = bankFormItem.getHeaders();
            } catch (Exception e11) {
                LogUtility.printStackTrace(TAG, e11);
                mapAsMutableMap = null;
            }
        } else {
            headers = null;
        }
        Intrinsics.checkNotNull(headers, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
        mapAsMutableMap = TypeIntrinsics.asMutableMap(headers);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, actionUrl, jSONObject.toString(), new OtpApiResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeOtpCancelRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "OTP Cancel request"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo;
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo2;
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.transcation.model.OtpApiResponse");
                OtpApiResponse otpApiResponse = (OtpApiResponse) data;
                net.one97.paytm.nativesdk.transcation.model.Body body = otpApiResponse.getBody();
                if ((body != null ? body.getResultInfo() : null) == null) {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, otpApiResponse, actionUrl);
                    callback.onErrorResponse(null, otpApiResponse);
                    return;
                }
                net.one97.paytm.nativesdk.transcation.model.Body body2 = otpApiResponse.getBody();
                if (!Intrinsics.areEqual((body2 == null || (resultInfo2 = body2.getResultInfo()) == null) ? null : resultInfo2.getResultCode(), "0000")) {
                    net.one97.paytm.nativesdk.transcation.model.Body body3 = otpApiResponse.getBody();
                    if (!Intrinsics.areEqual((body3 == null || (resultInfo = body3.getResultInfo()) == null) ? null : resultInfo.getResultStatus(), "S")) {
                        AnalyticsEventUtils.sendApiErrorGAEvent(null, otpApiResponse, actionUrl);
                        callback.onErrorResponse(null, otpApiResponse);
                        return;
                    }
                }
                callback.onResponse(otpApiResponse);
            }
        }, actionUrl), mapAsMutableMap, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 928, null);
    }

    public final void makeOtpResendRequest(BankFormItem bankFormItem, final Callback<OtpApiResponse> callback) {
        Object headers;
        Map mapAsMutableMap;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String actionUrl = bankFormItem != null ? bankFormItem.getActionUrl() : null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("txnToken", getValueFromContent(bankFormItem, "txnToken"));
            jSONObject.put("requestType", getValueFromContent(bankFormItem, "requestType"));
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        if (bankFormItem != null) {
            try {
                headers = bankFormItem.getHeaders();
            } catch (Exception e11) {
                LogUtility.printStackTrace(TAG, e11);
                mapAsMutableMap = null;
            }
        } else {
            headers = null;
        }
        Intrinsics.checkNotNull(headers, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
        mapAsMutableMap = TypeIntrinsics.asMutableMap(headers);
        GenericApiCall genericApiCall = GenericApiCall.INSTANCE;
        String string = jSONObject.toString();
        OtpApiResponse otpApiResponse = new OtpApiResponse(null, null, 3, null);
        NativeSDKApiCallBack nativeSDKApiCallBack = new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeOtpResendRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "OTP Submit request"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo;
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo2;
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.transcation.model.OtpApiResponse");
                OtpApiResponse otpApiResponse2 = (OtpApiResponse) data;
                net.one97.paytm.nativesdk.transcation.model.Body body = otpApiResponse2.getBody();
                if ((body != null ? body.getResultInfo() : null) == null) {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, otpApiResponse2, actionUrl);
                    callback.onErrorResponse(null, otpApiResponse2);
                    return;
                }
                net.one97.paytm.nativesdk.transcation.model.Body body2 = otpApiResponse2.getBody();
                if (!Intrinsics.areEqual((body2 == null || (resultInfo2 = body2.getResultInfo()) == null) ? null : resultInfo2.getResultCode(), "0000")) {
                    net.one97.paytm.nativesdk.transcation.model.Body body3 = otpApiResponse2.getBody();
                    if (!Intrinsics.areEqual((body3 == null || (resultInfo = body3.getResultInfo()) == null) ? null : resultInfo.getResultStatus(), "S")) {
                        AnalyticsEventUtils.sendApiErrorGAEvent(null, otpApiResponse2, actionUrl);
                        callback.onErrorResponse(null, otpApiResponse2);
                        return;
                    }
                }
                callback.onResponse(otpApiResponse2);
            }
        };
        Intrinsics.checkNotNull(actionUrl);
        GenericApiCall.genericApiCall$default(genericApiCall, actionUrl, string, otpApiResponse, new GenericApiContinuationHandlingCallback(nativeSDKApiCallBack, actionUrl), mapAsMutableMap, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 800, null);
    }

    public final void makeOtpSubmitRequest(String otp, String autoRead, String autoSubmit, BankFormItem bankFormItem, final Callback<OtpApiResponse> callback) {
        Object headers;
        Map mapAsMutableMap;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String actionUrl = bankFormItem != null ? bankFormItem.getActionUrl() : null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("otp", otp);
            String str = SDKConstants.FALSE;
            jSONObject.put("autoRead", autoRead == null ? SDKConstants.FALSE : autoRead);
            if (autoSubmit != null) {
                str = autoSubmit;
            }
            jSONObject.put("autoSubmit", str);
            jSONObject.put("txnToken", getValueFromContent(bankFormItem, "txnToken"));
            jSONObject.put("requestType", getValueFromContent(bankFormItem, "requestType"));
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        if (bankFormItem != null) {
            try {
                headers = bankFormItem.getHeaders();
            } catch (Exception e11) {
                LogUtility.printStackTrace(TAG, e11);
                mapAsMutableMap = null;
            }
        } else {
            headers = null;
        }
        Intrinsics.checkNotNull(headers, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
        mapAsMutableMap = TypeIntrinsics.asMutableMap(headers);
        GenericApiCall genericApiCall = GenericApiCall.INSTANCE;
        String string = jSONObject.toString();
        OtpApiResponse otpApiResponse = new OtpApiResponse(null, null, 3, null);
        NativeSDKApiCallBack nativeSDKApiCallBack = new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeOtpSubmitRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "OTP Submit request"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo;
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo2;
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.transcation.model.OtpApiResponse");
                OtpApiResponse otpApiResponse2 = (OtpApiResponse) data;
                net.one97.paytm.nativesdk.transcation.model.Body body = otpApiResponse2.getBody();
                if ((body != null ? body.getResultInfo() : null) == null) {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, otpApiResponse2, actionUrl);
                    callback.onErrorResponse(null, otpApiResponse2);
                    return;
                }
                net.one97.paytm.nativesdk.transcation.model.Body body2 = otpApiResponse2.getBody();
                if (!Intrinsics.areEqual((body2 == null || (resultInfo2 = body2.getResultInfo()) == null) ? null : resultInfo2.getResultCode(), "0000")) {
                    net.one97.paytm.nativesdk.transcation.model.Body body3 = otpApiResponse2.getBody();
                    if (!Intrinsics.areEqual((body3 == null || (resultInfo = body3.getResultInfo()) == null) ? null : resultInfo.getResultStatus(), "S")) {
                        AnalyticsEventUtils.sendApiErrorGAEvent(null, otpApiResponse2, actionUrl);
                        callback.onErrorResponse(null, otpApiResponse2);
                        return;
                    }
                }
                callback.onResponse(otpApiResponse2);
            }
        };
        Intrinsics.checkNotNull(actionUrl);
        GenericApiCall.genericApiCall$default(genericApiCall, actionUrl, string, otpApiResponse, new GenericApiContinuationHandlingCallback(nativeSDKApiCallBack, actionUrl), mapAsMutableMap, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 800, null);
    }

    public final void makeTransactionRequest(final Callback<ProcessTransactionInfo> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String transactionStatus = NativeSdkGtmLoader.getTransactionStatus();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (MerchantBL.getMerchantInstance().getAOAMerchant()) {
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
                jSONObject2.put("tokenType", SDKConstants.TXN_TOKEN);
            } else {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            }
            jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            jSONObject3.put("orderId", MerchantBL.getMerchantInstance().getParentOrderId());
            jSONObject3.put("isCallbackUrlRequired", true);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (Exception unused) {
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, transactionStatus, jSONObject.toString(), new ProcessTransactionInfo(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeTransactionRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo;
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo");
                ProcessTransactionInfo processTransactionInfo = (ProcessTransactionInfo) data;
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body = processTransactionInfo.getBody();
                if ((body != null ? body.getResultInfo() : null) == null) {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, processTransactionInfo, transactionStatus);
                    callback.onErrorResponse(null, processTransactionInfo);
                    return;
                }
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body2 = processTransactionInfo.getBody();
                if (Intrinsics.areEqual((body2 == null || (resultInfo = body2.getResultInfo()) == null) ? null : resultInfo.getResultStatus(), "S")) {
                    callback.onResponse(processTransactionInfo);
                } else {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, processTransactionInfo, transactionStatus);
                    callback.onErrorResponse(null, processTransactionInfo);
                }
            }
        }, transactionStatus), map, false, SDKConstants.DEFAULT_TIMEOUT, 1, null, null, 800, null);
    }

    public final void makeTransactionStatusRequest(final Callback<IJRPaytmDataModel> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        makeTransactionRequest(new Callback<ProcessTransactionInfo>() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeTransactionStatusRequest.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, ProcessTransactionInfo errorInfo) {
                callback.onErrorResponse(error, errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ProcessTransactionInfo response) {
                callback.onResponse(response);
            }
        });
    }

    public final void makeUpiConsentApiCall(final String bankCode, final boolean linkAccount) {
        if (PaytmSDK.getUpiCallBackListener() != null) {
            PaytmSDK.getUpiCallBackListener().fetchUpiSeqNo(this.context, new UpiPushCallbackListener.FetchUpiSeqNoListener() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.RFQ3AA8
                @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.FetchUpiSeqNoListener
                public final void setUpiMetaData(HashMap map) {
                    NativeSDKRepository.makeUpiConsentApiCall$lambda$0(bankCode, linkAccount, map);
                }
            });
        }
    }

    public final void makeUpiTransactionStatusRequest(String transId, final Callback<ProcessTransactionInfo> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String upiTransactionStatus = NativeSdkGtmLoader.getUpiTransactionStatus(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), transId);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (MerchantBL.getMerchantInstance().getAOAMerchant()) {
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
                jSONObject2.put("tokenType", SDKConstants.TXN_TOKEN);
            } else {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            }
            jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            jSONObject3.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            jSONObject3.put("isCallbackUrlRequired", true);
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        GenericApiCall genericApiCall = GenericApiCall.INSTANCE;
        String string = jSONObject.toString();
        ProcessTransactionInfo processTransactionInfo = new ProcessTransactionInfo(null, null, 3, null);
        NativeSDKApiCallBack nativeSDKApiCallBack = new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.makeUpiTransactionStatusRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "UPI Transaction Status"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo resultInfo;
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo");
                ProcessTransactionInfo processTransactionInfo2 = (ProcessTransactionInfo) data;
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body = processTransactionInfo2.getBody();
                if ((body != null ? body.getResultInfo() : null) == null) {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, processTransactionInfo2, upiTransactionStatus);
                    callback.onErrorResponse(null, processTransactionInfo2);
                    return;
                }
                net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body2 = processTransactionInfo2.getBody();
                if (Intrinsics.areEqual((body2 == null || (resultInfo = body2.getResultInfo()) == null) ? null : resultInfo.getResultStatus(), "S")) {
                    callback.onResponse(processTransactionInfo2);
                    return;
                }
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "UPI Transaction Status"));
                    net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body3 = processTransactionInfo2.getBody();
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, body3 != null ? body3.getResultCode() : null));
                }
                AnalyticsEventUtils.sendApiErrorGAEvent(null, processTransactionInfo2, upiTransactionStatus);
                callback.onErrorResponse(null, processTransactionInfo2);
            }
        };
        Intrinsics.checkNotNull(upiTransactionStatus);
        GenericApiCall.genericApiCall$default(genericApiCall, upiTransactionStatus, string, processTransactionInfo, new GenericApiContinuationHandlingCallback(nativeSDKApiCallBack, upiTransactionStatus), map, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 800, null);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.app.ProgressDialog] */
    public final void notifyServerAboutCloseOrder(final Context context, final OnSuccessListener<Object> callback) {
        AnalyticsEventUtils.sendGaPostpaidOnBoardingEvents(SDKConstants.GA_POSTPAID_EXIT);
        if (context != null) {
            UILoggerUtils.sendCancelPaymentUILoggerEvent(context);
        }
        if (MerchantBL.getMerchantInstance().getOrderId() == null) {
            if (callback != null) {
                callback.onSuccess(null);
            }
        } else {
            if (!SDKUtility.isAppInvokeFlow()) {
                closeOrderCart();
                if (callback != null) {
                    callback.onSuccess(null);
                    return;
                }
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (context != null) {
                objectRef.element = DialogUtility.showProgressDialog(context, context.getResources().getString(R.string.pg_please_wait_progress_msg));
            }
            if (SDKUtility.isLinkPostScreenFlow(null)) {
                closeOrderOffUsForLink(new Callback<ProcessTransactionInfo>() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.notifyServerAboutCloseOrder.1
                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onErrorResponse(VolleyError error, ProcessTransactionInfo errorInfo) {
                        OnSuccessListener<Object> onSuccessListener = callback;
                        if (onSuccessListener != null) {
                            onSuccessListener.onSuccess(null);
                        }
                        this.dismissDialog(context, objectRef.element);
                    }

                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onResponse(ProcessTransactionInfo response) {
                        if (response != null && response.getBody() != null) {
                            net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body = response.getBody();
                            Intrinsics.checkNotNull(body);
                            if (body.getTxnInfo() != null) {
                                Gson gson = new Gson();
                                net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body2 = response.getBody();
                                Intrinsics.checkNotNull(body2);
                                String json = gson.toJson(body2.getTxnInfo());
                                OnSuccessListener<Object> onSuccessListener = callback;
                                if (onSuccessListener != null) {
                                    onSuccessListener.onSuccess(json);
                                }
                                this.dismissDialog(context, objectRef.element);
                                return;
                            }
                        }
                        OnSuccessListener<Object> onSuccessListener2 = callback;
                        if (onSuccessListener2 != null) {
                            onSuccessListener2.onSuccess(null);
                        }
                        this.dismissDialog(context, objectRef.element);
                    }
                });
            } else {
                closeOrderTheia(new Callback<Object>() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.notifyServerAboutCloseOrder.2
                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onErrorResponse(VolleyError error, Object errorInfo) {
                        OnSuccessListener<Object> onSuccessListener = callback;
                        if (onSuccessListener != null) {
                            onSuccessListener.onSuccess(null);
                        }
                        this.dismissDialog(context, objectRef.element);
                    }

                    @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                    public void onResponse(Object response) {
                        OnSuccessListener<Object> onSuccessListener = callback;
                        if (onSuccessListener != null) {
                            onSuccessListener.onSuccess(null);
                        }
                        this.dismissDialog(context, objectRef.element);
                    }
                });
            }
        }
    }

    public final void postDataOnCallBack(ProcessTransactionInfo processTransactionInfo, final Callback<Object> callback) {
        String callbackUrl;
        Intrinsics.checkNotNullParameter(processTransactionInfo, "processTransactionInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        HashMap map2 = new HashMap();
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body = processTransactionInfo.getBody();
        Object txnInfo = body != null ? body.getTxnInfo() : null;
        Intrinsics.checkNotNull(txnInfo, "null cannot be cast to non-null type kotlin.collections.Map<out kotlin.String, kotlin.String>");
        map2.putAll((Map) txnInfo);
        net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body2 = processTransactionInfo.getBody();
        String callBackUrl = body2 != null ? body2.getCallBackUrl() : null;
        if (callBackUrl == null) {
            net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body body3 = processTransactionInfo.getBody();
            callbackUrl = body3 != null ? body3.getCallbackUrl() : null;
        } else {
            callbackUrl = callBackUrl;
        }
        executeRequest$default(this, new VolleyPostRequest(1, callbackUrl, map, map2, null, new Response.Listener() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.MY3jR
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                callback.onResponse(obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.AAnYcst
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                NativeSDKRepository.postDataOnCallBack$lambda$2(callback, volleyError);
            }
        }), 0, 0, 6, null);
    }

    public final void sendWalletOtpRequest(final Callback<WalletOtpResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strCreateSenOtpRequest = "";
        new HashMap().put(SDKConstants.MOBILE_NUMBER, "");
        String refIdInQueryParam = this.isOrderFlow ? NetworkUrlUtils.setRefIdInQueryParam(NativeSdkGtmLoader.postSendOtp(MerchantBL.getMerchantInstance().getMid(), null)) : NativeSdkGtmLoader.postSendOtp(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        try {
            strCreateSenOtpRequest = WalletOtpRequestHelper.INSTANCE.getInstance().createSenOtpRequest(MerchantBL.getMerchantInstance().getSsoMobileNumber());
        } catch (UnsupportedEncodingException e10) {
            LogUtility.e(TAG, "NativeSDKRepository UnsupportedEncodingException: " + e10.getMessage());
        }
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, refIdInQueryParam, strCreateSenOtpRequest, new WalletOtpResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.sendWalletOtpRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<WalletOtpResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.walletOtp.model.WalletOtpResponse");
                callback2.onResponse((WalletOtpResponse) response);
            }
        }, refIdInQueryParam), null, false, 0, 0, null, null, 1008, null);
    }

    public final void validateEmiSubventionTenure(String planId, PlanDetail selectedPlanDetail, double transactionAmount, String cardBin, String savedCardId, JSONObject applyOffer, final Callback<ValidateTenureResponse> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String strValidateEMISubventionTenure = NativeSdkGtmLoader.validateEMISubventionTenure(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        try {
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strValidateEMISubventionTenure, APIReqtGenerator.createJsonForValidateEMISubventionTenure(planId, selectedPlanDetail, transactionAmount, cardBin, savedCardId, applyOffer, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubventionDetails()), new ValidateTenureResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.validateEmiSubventionTenure.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error, null);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.aio.emi_subvention.models.ValidateTenureResponse");
                    ValidateTenureResponse validateTenureResponse = (ValidateTenureResponse) response;
                    if (StringsKt.equals("S", validateTenureResponse.getEmiValidatePlan().getResultInfo().getResultStatus(), true)) {
                        callback.onResponse(validateTenureResponse);
                        return;
                    }
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Validate EMI Subvention Tenure"));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, validateTenureResponse.getEmiValidatePlan().getResultInfo().getResultCode()));
                    }
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, response, strValidateEMISubventionTenure);
                    callback.onErrorResponse(null, validateTenureResponse);
                }
            }, strValidateEMISubventionTenure), null, false, 0, 0, null, null, 1008, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.String] */
    public final void validateVPA(String vpa, final Callback<VerifyVpaResponse> callback, boolean isNumericID) {
        JSONObject necessaryHeaderParamsWIthAccess;
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk() || MerchantBL.getMerchantInstance().getOrderId() == null) {
                necessaryHeaderParamsWIthAccess = DirectPaymentBL.getInstance().isSubsCriptionFlow() ? NetworkUrlUtils.getNecessaryHeaderParamsWIthAccess() : NetworkUrlUtils.getNecessaryHeadersParamsWithSSO();
                jSONObject2.put("mid", MerchantBL.getMerchantInstance().getMid());
            } else {
                necessaryHeaderParamsWIthAccess = NetworkUrlUtils.getNecessaryHeadersParams();
            }
            if (isNumericID) {
                jSONObject2.put("numericId", vpa);
            } else {
                jSONObject2.put("vpa", vpa);
            }
            jSONObject.put(SDKConstants.HEAD, necessaryHeaderParamsWIthAccess);
            jSONObject.put(SDKConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? validateVPAUrl = NativeSdkGtmLoader.getValidateVPAUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        Intrinsics.checkNotNullExpressionValue(validateVPAUrl, "getValidateVPAUrl(...)");
        objectRef.element = validateVPAUrl;
        if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk() || MerchantBL.getMerchantInstance().getOrderId() == null) {
            ?? validateVPAUrl2 = NativeSdkGtmLoader.getValidateVPAUrl(MerchantBL.getMerchantInstance().getMid());
            objectRef.element = validateVPAUrl2;
            objectRef.element = NetworkUrlUtils.setRefIdInQueryParam(validateVPAUrl2);
        }
        ?? AddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, (String) objectRef.element);
        objectRef.element = AddAuthDefaultParams;
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, AddAuthDefaultParams, jSONObject.toString(), new VerifyVpaResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.validateVPA.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Validate VPA"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel data) {
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upicollect.models.VerifyVpaResponse");
                VerifyVpaResponse verifyVpaResponse = (VerifyVpaResponse) data;
                if (verifyVpaResponse.getBody() != null) {
                    callback.onResponse(verifyVpaResponse);
                } else {
                    AnalyticsEventUtils.sendApiErrorGAEvent(null, verifyVpaResponse, objectRef.element);
                    callback.onErrorResponse(null, verifyVpaResponse);
                }
            }
        }, (String) objectRef.element), null, false, SDKConstants.DEFAULT_TIMEOUT, 0, null, null, 944, null);
    }

    public final void validateWalletOtpRequest(String otp, final Callback<WalletOtpResponse> callback) {
        String strValidateOtpRequest;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (otp == null || otp.length() == 0) {
            callback.onErrorResponse(null, null);
            return;
        }
        String refIdInQueryParam = this.isOrderFlow ? NetworkUrlUtils.setRefIdInQueryParam(NativeSdkGtmLoader.postValidateOtp(MerchantBL.getMerchantInstance().getMid(), null)) : NativeSdkGtmLoader.postValidateOtp(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId());
        try {
            strValidateOtpRequest = WalletOtpRequestHelper.INSTANCE.getInstance().validateOtpRequest(otp);
        } catch (UnsupportedEncodingException e10) {
            LogUtility.e(TAG, "NativeSDKRepository UnsupportedEncodingException: " + e10.getMessage());
            strValidateOtpRequest = "";
        }
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, refIdInQueryParam, strValidateOtpRequest, new WalletOtpResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.validateWalletOtpRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<WalletOtpResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.walletOtp.model.WalletOtpResponse");
                callback2.onResponse((WalletOtpResponse) response);
            }
        }, refIdInQueryParam), null, false, 0, 0, null, null, 1008, null);
    }

    public final CJRCommonNetworkCall verifyPasscodeAPI(String url, String requestBodyJson, IJRPaytmDataModel modelClass, NativeSDKApiCallBack callBack, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestBodyJson, "requestBodyJson");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return GenericApiCall.INSTANCE.getCJRCommonNetworkCall(url, requestBodyJson, headers, new GenericApiContinuationHandlingCallback(callBack, url), modelClass, 2500, 2, CJRCommonNetworkCall.MethodType.POST, null);
    }

    private NativeSDKRepository(Context context, boolean z10) {
        this.mcontext = context;
        this.isOrderFlow = z10;
        this.context = context;
    }

    public /* synthetic */ NativeSDKRepository(Context context, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? false : z10);
    }

    public final void fetchCardDetails(boolean isSsoAvailable, String cardNumber, final Callback<FetchCardDetailsResponse> callback) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String fetchCardDetailsUrl = NativeSdkGtmLoader.getFetchCardDetailsUrl(MerchantBL.getMerchantInstance().getMid());
        if (this.isOrderFlow && DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            Intrinsics.checkNotNull(fetchCardDetailsUrl);
            fetchCardDetailsUrl = NetworkUrlUtils.setRefIdInQueryParam(fetchCardDetailsUrl);
        }
        String str = fetchCardDetailsUrl;
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, str, new Gson().toJson(APIReqtGenerator.getFetchCardDetailsRequestObject(isSsoAvailable, cardNumber)), new FetchCardDetailsResponse(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.fetchCardDetails.2
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                if (SDKUtility.isAppInvokeFlow()) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_API_ERROR_RESPONSE, "Fetch Card Details"));
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_ERROR_MESSAGE_RESPONSE, error != null ? error.getLocalizedMessage() : null));
                }
                callback.onErrorResponse(error, null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                Callback<FetchCardDetailsResponse> callback2 = callback;
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse");
                callback2.onResponse((FetchCardDetailsResponse) response);
            }
        }, str), null, false, 0, 0, null, null, 1008, null);
    }
}
