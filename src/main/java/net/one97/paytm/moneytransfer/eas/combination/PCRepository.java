package net.one97.paytm.moneytransfer.eas.combination;

import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.content.Context;
import android.net.Uri;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.NetworkRetryPolicy;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.ConfigBucket;
import net.one97.paytm.moneytransfer.eas.model.EASCombinationConfig;
import net.one97.paytm.moneytransfer.eas.model.EasConfigMetaData;
import net.one97.paytm.moneytransfer.eas.model.UpiPluginBankHealthApiResponse;
import net.one97.paytm.moneytransfer.eas.model.UpiPluginBankHealthRequest;
import net.one97.paytm.moneytransfer.eas_revamp.bioauth.BioAuthInviteActivationStore;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.CampaignInfo;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.ReceiverInfo;
import net.one97.paytm.pluginupi.common.network.HicDZW;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.upi.transaction.common.combinationV2.LastTxnHelper;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p028ap.PCTimer;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.U080F;
import p557s7.Timeouts;
import p634uo.PaymentCombinationRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class PCRepository {
    public static IDClkQ0 ivfTYNl;
    public static boolean oZ7qYn;
    public static String zDWsfFRp;
    public static final PCRepository eszJ2B0a = new PCRepository();
    public static int aXYSYCVY = -1;
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas.combination.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PCRepository.egsKh();
        }
    });
    public static List osx7Pl0E = CollectionsKt.emptyList();
    public static int dUI84 = 3;
    public static UjGBKKw rjljd6i = Q5YIo.aXYSYCVY();
    public static final int zPJpxWz = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Throwable {
        public static final int $stable = 8;
        private final IJRPaytmDataModel asyncPreviousModel;
        private final net.one97.paytm.pluginupi.common.network.N1vNRFSd error;
        private final IJRPaytmDataModel ijrDataModel;

        public AAnYcst(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, IJRPaytmDataModel iJRPaytmDataModel, IJRPaytmDataModel iJRPaytmDataModel2) {
            this.error = n1vNRFSd;
            this.ijrDataModel = iJRPaytmDataModel;
            this.asyncPreviousModel = iJRPaytmDataModel2;
        }

        public final IJRPaytmDataModel getAsyncPreviousModel() {
            return this.asyncPreviousModel;
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd getError() {
            return this.error;
        }

        public final IJRPaytmDataModel getIjrDataModel() {
            return this.ijrDataModel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ LNd998w $callback;
        final /* synthetic */ PaymentCombinationRequest $combinationRequest;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $flow;
        final /* synthetic */ HashMap<String, String> $headers;
        final /* synthetic */ String $it;
        final /* synthetic */ long $startTime;
        final /* synthetic */ p751yo.LNd998w $tracker;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(Context context, String str, String str2, HashMap<String, String> map, PaymentCombinationRequest paymentCombinationRequest, long j10, p751yo.LNd998w lNd998w, LNd998w lNd998w2, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$flow = str;
            this.$it = str2;
            this.$headers = map;
            this.$combinationRequest = paymentCombinationRequest;
            this.$startTime = j10;
            this.$tracker = lNd998w;
            this.$callback = lNd998w2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.$context, this.$flow, this.$it, this.$headers, this.$combinationRequest, this.$startTime, this.$tracker, this.$callback, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(11:19|158|20|21|162|22|23|154|24|25|(25:140|26|27|138|28|29|146|30|31|150|32|33|144|34|35|142|36|37|148|38|39|156|40|41|(1:43)(1:44))) */
        /* JADX WARN: Can't wrap try/catch for region: R(13:140|26|27|138|28|29|146|30|31|150|32|33|(13:144|34|35|142|36|37|148|38|39|156|40|41|(1:43)(1:44))) */
        /* JADX WARN: Can't wrap try/catch for region: R(13:144|34|35|142|36|37|148|38|39|156|40|41|(1:43)(1:44)) */
        /* JADX WARN: Can't wrap try/catch for region: R(35:19|158|20|21|162|22|23|154|24|25|140|26|27|138|28|29|146|30|31|150|32|33|144|34|35|142|36|37|148|38|39|156|40|41|(1:43)(1:44)) */
        /* JADX WARN: Code duplicated, block: B:115:0x0253  */
        /* JADX WARN: Code duplicated, block: B:116:0x025c  */
        /* JADX WARN: Code duplicated, block: B:119:0x026a  */
        /* JADX WARN: Code duplicated, block: B:122:0x028f  */
        /* JADX WARN: Code duplicated, block: B:128:0x02b8  */
        /* JADX WARN: Code duplicated, block: B:135:0x02e4  */
        /* JADX WARN: Code duplicated, block: B:19:0x007c  */
        /* JADX WARN: Code duplicated, block: B:43:0x00cd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x01cd, code lost:
        
            r2 = r1;
            r19 = r6;
            r20 = r7;
            r1 = r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x01db, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x01de, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x01df, code lost:
        
            r2 = r1;
            r24 = r4;
            r25 = r5;
            r23 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x01e8, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x01e9, code lost:
        
            r2 = r1;
            r7 = r12;
            r15 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x01f4, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x01f5, code lost:
        
            r2 = r1;
            r19 = r6;
            r20 = r7;
            r1 = r9;
            r7 = r12;
            r15 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x0208, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x0209, code lost:
        
            r2 = r1;
            r23 = r3;
            r24 = r4;
            r25 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x023c, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:112:0x023d, code lost:
        
            r10 = r3;
            r15 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x029b, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x029c, code lost:
        
            r2 = r1;
            r10 = r3;
            r15 = r4;
            r19 = r6;
            r20 = r7;
            r1 = r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x00ed, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:165:0x00f1, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:166:0x02a8, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00f5, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00f6, code lost:
        
            r2 = r17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00f8, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00fb, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00fc, code lost:
        
            r2 = r17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00fe, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0100, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
        
            r2 = r17;
            r7 = r12;
            r8 = r16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0119, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x011a, code lost:
        
            r19 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0127, code lost:
        
            r20 = r27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x012b, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x012d, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x012e, code lost:
        
            r25 = r16;
            r23 = r20;
            r24 = r21;
            r20 = r27;
            r2 = r1;
            r1 = r19;
            r19 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x013e, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x013f, code lost:
        
            r19 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x014b, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x014c, code lost:
        
            r2 = r1;
            r24 = r15;
            r25 = r16;
            r23 = r20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0154, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0155, code lost:
        
            r2 = r1;
            r25 = r16;
            r7 = r12;
            r10 = r20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0160, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0161, code lost:
        
            r2 = r1;
            r25 = r16;
            r1 = r19;
            r19 = true;
            r20 = r27;
            r7 = r12;
            r10 = r20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x018a, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x018b, code lost:
        
            r1 = r19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0196, code lost:
        
            r19 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0198, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x019d, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x019e, code lost:
        
            r1 = r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x01a9, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x01aa, code lost:
        
            r2 = r1;
            r19 = r6;
            r20 = r7;
            r1 = r9;
            r25 = r16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x01b7, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x01b8, code lost:
        
            r2 = r1;
            r25 = r5;
            r23 = r10;
            r24 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x01c1, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x01c9, code lost:
        
            r7 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x01cc, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x01f5 -> B:126:0x02a8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ce -> B:160:0x00d4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0101 -> B:54:0x00ed). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0161 -> B:55:0x00f1). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 744
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas.combination.PCRepository.GU39Hcg.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void aXYSYCVY(IJRPaytmDataModel iJRPaytmDataModel, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);

        void eszJ2B0a(PaymentCombinationAPIResponse paymentCombinationAPIResponse);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(UpiPluginBankHealthApiResponse upiPluginBankHealthApiResponse);

        void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Response.Listener {
        public final /* synthetic */ Continuation dNE3s;
        public final /* synthetic */ int fdmP9GD;
        public final /* synthetic */ p751yo.LNd998w gmzPK;
        public final /* synthetic */ HashMap i2VlO;
        public final /* synthetic */ PaymentCombinationRequest njNibPNp;
        public final /* synthetic */ Pair pz7TsV;
        public final /* synthetic */ Context vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ int xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function1 {
            public final /* synthetic */ CampaignInfo gmzPK;
            public final /* synthetic */ Context njNibPNp;
            public final /* synthetic */ p751yo.LNd998w vo5p9AUA;
            public final /* synthetic */ String xINpNt2d;
            public final /* synthetic */ long zYD7SXW6;

            public MY3jR(Context context, p751yo.LNd998w lNd998w, CampaignInfo campaignInfo, long j10, String str) {
                this.njNibPNp = context;
                this.vo5p9AUA = lNd998w;
                this.gmzPK = campaignInfo;
                this.zYD7SXW6 = j10;
                this.xINpNt2d = str;
            }

            public final void eszJ2B0a(GMtmhHQ it2) {
                UpiProfileDetail upiProfileDetail;
                Intrinsics.checkNotNullParameter(it2, "it");
                if (!(it2 instanceof GMtmhHQ.AAnYcst)) {
                    PCRepository.eszJ2B0a.d3penA(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, null);
                    return;
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) it2).eLbhX59K()).getUpiRespDetails();
                List<UpiSinglePspBankAccount> bankAccountList = (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail.getBankAccountList();
                PCRepository.eszJ2B0a.d3penA(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, bankAccountList != null ? Integer.valueOf(bankAccountList.size()) : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                eszJ2B0a((GMtmhHQ) obj);
                return Unit.INSTANCE;
            }
        }

        public N1vNRFSd(PaymentCombinationRequest paymentCombinationRequest, Context context, p751yo.LNd998w lNd998w, long j10, int i10, int i11, String str, Pair pair, Continuation continuation, HashMap map) {
            this.njNibPNp = paymentCombinationRequest;
            this.vo5p9AUA = context;
            this.gmzPK = lNd998w;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = i10;
            this.fdmP9GD = i11;
            this.vskcqLTQ = str;
            this.pz7TsV = pair;
            this.dNE3s = continuation;
            this.i2VlO = map;
        }

        @Override // com.android.volley.Response.Listener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void onResponse(IJRPaytmDataModel iJRPaytmDataModel) {
            boolean z10;
            String retryPollingTime;
            Integer intOrNull;
            if (iJRPaytmDataModel == null || !((z10 = iJRPaytmDataModel instanceof PaymentCombinationAPIResponse))) {
                return;
            }
            PaymentCombinationAPIResponse paymentCombinationAPIResponse = (PaymentCombinationAPIResponse) iJRPaytmDataModel;
            ReceiverInfo receiverInfo = paymentCombinationAPIResponse.getReceiverInfo();
            if (receiverInfo != null) {
                receiverInfo.setUserType(this.njNibPNp.getUserType());
            }
            PaymentCombinationAPIResponse paymentCombinationAPIResponse2 = z10 ? paymentCombinationAPIResponse : null;
            if (((paymentCombinationAPIResponse2 == null || (retryPollingTime = paymentCombinationAPIResponse2.getRetryPollingTime()) == null || (intOrNull = StringsKt.toIntOrNull(retryPollingTime)) == null) ? -1 : intOrNull.intValue()) != -1) {
                PCRepository pCRepository = PCRepository.eszJ2B0a;
                Context context = this.vo5p9AUA;
                p751yo.LNd998w lNd998w = this.gmzPK;
                long j10 = this.zYD7SXW6;
                PaymentCombinationRequest paymentCombinationRequest = this.njNibPNp;
                String strValueOf = String.valueOf(this.xINpNt2d);
                int i10 = this.fdmP9GD;
                String strMJBedtH = PYiNAdIe.eszJ2B0a.mJBedtH();
                String str = this.vskcqLTQ;
                Pair pair = this.pz7TsV;
                pCRepository.sgXstV(context, lNd998w, paymentCombinationAPIResponse, j10, null, paymentCombinationRequest, strValueOf, i10, strMJBedtH, str, pair != null ? (String) pair.getSecond() : null);
                O0DWnU.eszJ2B0a("EAS_CONFIG", "calling combination recursively async");
                Continuation continuation = this.dNE3s;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new RFQ3AA8(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Async Retry"), this.xINpNt2d + 1, (String) this.i2VlO.get(SFMiYa.REQUEST_TOKEN), iJRPaytmDataModel))));
                return;
            }
            PCRepository pCRepository2 = PCRepository.eszJ2B0a;
            Context context2 = this.vo5p9AUA;
            p751yo.LNd998w lNd998w2 = this.gmzPK;
            long j11 = this.zYD7SXW6;
            PaymentCombinationRequest paymentCombinationRequest2 = this.njNibPNp;
            String strValueOf2 = String.valueOf(this.xINpNt2d);
            int i11 = this.fdmP9GD;
            String strTgls5xml = PYiNAdIe.eszJ2B0a.tgls5xml();
            String str2 = this.vskcqLTQ;
            Pair pair2 = this.pz7TsV;
            pCRepository2.sgXstV(context2, lNd998w2, paymentCombinationAPIResponse, j11, null, paymentCombinationRequest2, strValueOf2, i11, strTgls5xml, str2, pair2 != null ? (String) pair2.getSecond() : null);
            CampaignInfo campaignInfo = paymentCombinationAPIResponse.getCampaignInfo();
            if (campaignInfo != null) {
                Context context3 = this.vo5p9AUA;
                String str3 = this.vskcqLTQ;
                p751yo.LNd998w lNd998w3 = this.gmzPK;
                long j12 = this.zYD7SXW6;
                net.one97.paytm.pluginupi.common.utils.UjGBKKw ujGBKKwRtsRj = Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj();
                Context applicationContext = context3.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                List listAXYSYCVY = ujGBKKwRtsRj.aXYSYCVY(applicationContext);
                String strJoinToString$default = listAXYSYCVY != null ? CollectionsKt.joinToString$default(listAXYSYCVY, ",", null, null, 0, null, null, 62, null) : null;
                GlDZha1l glDZha1l = GlDZha1l.eszJ2B0a;
                net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.c1pvtY(context3, new net.one97.paytm.pluginupi.AAnYcst(glDZha1l.rrOpSI(), str3, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value, glDZha1l.rrOpSI(), null, null, 48, null), new MY3jR(context3, lNd998w3, campaignInfo, j12, strJoinToString$default));
            }
            this.dNE3s.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Throwable {
        public static final int $stable = 8;
        private final int apiAsyncCount;
        private final net.one97.paytm.pluginupi.common.network.N1vNRFSd error;
        private final IJRDataModel ijrDataModel;
        private final String requestId;

        public RFQ3AA8(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, int i10, String str, IJRDataModel iJRDataModel) {
            this.error = n1vNRFSd;
            this.apiAsyncCount = i10;
            this.requestId = str;
            this.ijrDataModel = iJRDataModel;
        }

        public final int getApiAsyncCount() {
            return this.apiAsyncCount;
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd getError() {
            return this.error;
        }

        public final IJRDataModel getIjrDataModel() {
            return this.ijrDataModel;
        }

        public final String getRequestId() {
            return this.requestId;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Context context, String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$appContext, this.$tag, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CJRCommonNetworkCall.cancelAll(this.$appContext, this.$tag);
            CJRVolley.getRequestQueue(this.$appContext).cancelAll(this.$tag);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Response.ErrorListener {
        public final /* synthetic */ Continuation dNE3s;
        public final /* synthetic */ PaymentCombinationRequest fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ int i2VlO;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Pair pz7TsV;
        public final /* synthetic */ int vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ p751yo.LNd998w zYD7SXW6;
        public final /* synthetic */ IJRPaytmDataModel zigsCJW;

        public XbU7b(Context context, int i10, int i11, p751yo.LNd998w lNd998w, long j10, PaymentCombinationRequest paymentCombinationRequest, String str, Pair pair, Continuation continuation, int i12, IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp = context;
            this.vo5p9AUA = i10;
            this.gmzPK = i11;
            this.zYD7SXW6 = lNd998w;
            this.xINpNt2d = j10;
            this.fdmP9GD = paymentCombinationRequest;
            this.vskcqLTQ = str;
            this.pz7TsV = pair;
            this.dNE3s = continuation;
            this.i2VlO = i12;
            this.zigsCJW = iJRPaytmDataModel;
        }

        @Override // com.android.volley.Response.ErrorListener
        public final void onErrorResponse(VolleyError volleyError) {
            PaymentCombinationAPIResponse paymentCombinationAPIResponse;
            NetworkResponse networkResponse;
            boolean z10 = volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = z10 ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError : null;
            if (n1vNRFSd != null) {
                n1vNRFSd.setStatusCode(((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError).networkResponse.statusCode);
            }
            try {
                Gson gson = new Gson();
                byte[] bArr = (volleyError == null || (networkResponse = volleyError.networkResponse) == null) ? null : networkResponse.data;
                Intrinsics.checkNotNull(bArr);
                NetworkResponse networkResponse2 = volleyError.networkResponse;
                Charset charsetForName = Charset.forName(HttpHeaderParser.parseCharset(networkResponse2 != null ? networkResponse2.headers : null));
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                paymentCombinationAPIResponse = (PaymentCombinationAPIResponse) gson.fromJson(new String(bArr, charsetForName), PaymentCombinationAPIResponse.class);
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(this.njNibPNp, e10, "PCRepository.callCombinationRecursively", "gson_parse_combination_error_response_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
                paymentCombinationAPIResponse = null;
            }
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = z10 ? (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError : null;
            if (n1vNRFSd2 == null) {
                n1vNRFSd2 = null;
            } else if (paymentCombinationAPIResponse != null) {
                n1vNRFSd2.setmErrorCode(paymentCombinationAPIResponse.getRespCode());
                n1vNRFSd2.setAlertMessage(paymentCombinationAPIResponse.getRespMessage());
            }
            O0DWnU.eszJ2B0a("PCRequest", new GsonBuilder().setPrettyPrinting().create().toJson(paymentCombinationAPIResponse));
            NetworkResponse networkResponse3 = volleyError.networkResponse;
            Integer numValueOf = networkResponse3 != null ? Integer.valueOf(networkResponse3.statusCode) : null;
            Gson gson2 = new Gson();
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = n1vNRFSd2;
            PCRepository pCRepository = PCRepository.eszJ2B0a;
            O0DWnU.eszJ2B0a("EAS_CONFIG", "error code - " + numValueOf + " non-retriable list - " + gson2.toJson(pCRepository.mK94T()));
            if (this.vo5p9AUA < this.gmzPK && pCRepository.sMxPLer() && !pCRepository.mK94T().isEmpty()) {
                List listMK94T = pCRepository.mK94T();
                NetworkResponse networkResponse4 = volleyError.networkResponse;
                if (!listMK94T.contains(String.valueOf(networkResponse4 != null ? Integer.valueOf(networkResponse4.statusCode) : null))) {
                    Context context = this.njNibPNp;
                    p751yo.LNd998w lNd998w = this.zYD7SXW6;
                    long j10 = this.xINpNt2d;
                    PaymentCombinationRequest paymentCombinationRequest = this.fdmP9GD;
                    String strValueOf = String.valueOf(this.vo5p9AUA);
                    int i10 = this.vo5p9AUA;
                    PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                    String strHtCFx7 = pYiNAdIe.htCFx7();
                    String str = this.vskcqLTQ;
                    Pair pair = this.pz7TsV;
                    pCRepository.sgXstV(context, lNd998w, null, j10, volleyError, paymentCombinationRequest, strValueOf, i10, strHtCFx7, str, pair != null ? (String) pair.getSecond() : null);
                    NetworkResponse networkResponse5 = volleyError.networkResponse;
                    Integer numValueOf2 = networkResponse5 != null ? Integer.valueOf(networkResponse5.statusCode) : null;
                    O0DWnU.eszJ2B0a("EAS_CONFIG", "calling combination recursively for eligible error with status code - " + numValueOf2 + " :: " + this.vo5p9AUA);
                    Continuation continuation = this.dNE3s;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new RFQ3AA8(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(pYiNAdIe.htCFx7()), this.i2VlO, null, paymentCombinationAPIResponse))));
                    return;
                }
            }
            NetworkResponse networkResponse6 = volleyError.networkResponse;
            Integer numValueOf3 = networkResponse6 != null ? Integer.valueOf(networkResponse6.statusCode) : null;
            O0DWnU.eszJ2B0a("EAS_CONFIG", "Stopped calling combination non retriable - " + numValueOf3 + " :: or counter expired " + this.vo5p9AUA);
            Context context2 = this.njNibPNp;
            p751yo.LNd998w lNd998w2 = this.zYD7SXW6;
            long j11 = this.xINpNt2d;
            PaymentCombinationRequest paymentCombinationRequest2 = this.fdmP9GD;
            String strValueOf2 = String.valueOf(this.i2VlO);
            int i11 = this.vo5p9AUA;
            String strOiPCSb = PYiNAdIe.eszJ2B0a.oiPCSb();
            String str2 = this.vskcqLTQ;
            Pair pair2 = this.pz7TsV;
            pCRepository.sgXstV(context2, lNd998w2, null, j11, volleyError, paymentCombinationRequest2, strValueOf2, i11, strOiPCSb, str2, pair2 != null ? (String) pair2.getSecond() : null);
            Continuation continuation2 = this.dNE3s;
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new AAnYcst(n1vNRFSd3, paymentCombinationAPIResponse, this.zigsCJW))));
        }
    }

    public static final String egsKh() {
        return UhFXwfhx.pOWyalWZ.q1ORKN().gQqCm();
    }

    public static final Pair n84TFkA9() {
        net.one97.paytm.moneytransfer.eas.model.MY3jR mY3jR;
        try {
            mY3jR = (net.one97.paytm.moneytransfer.eas.model.MY3jR) new Gson().fromJson(UhFXwfhx.pOWyalWZ.q1ORKN().iu8f9oI(), net.one97.paytm.moneytransfer.eas.model.MY3jR.class);
        } catch (Exception unused) {
            mY3jR = null;
        }
        if (mY3jR != null) {
            aXYSYCVY = mY3jR.getLocalTimeout();
            return new Pair(new NetworkRetryPolicy(mY3jR.getConnectTimeout(), mY3jR.getWriteTimeout(), mY3jR.getReadTimeout(), mY3jR.getRetries(), mY3jR.getBackOffMultiplier()), "default_fallback");
        }
        aXYSYCVY = 6000;
        return new Pair(new NetworkRetryPolicy(2000, 6000, 6000, 2, 1.0f), "default_fallback");
    }

    public static final long rJCQt16(long j10, int i10) {
        return j10 + ((long) (i10 * 3600000));
    }

    public static final void uYRSwDm(MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        com.paytm.network.model.NetworkResponse networkResponse;
        if (iJRPaytmDataModel != null && (iJRPaytmDataModel instanceof UpiPluginBankHealthApiResponse)) {
            mY3jR.eszJ2B0a((UpiPluginBankHealthApiResponse) iJRPaytmDataModel);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setStatusCode((iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) ? -1 : networkResponse.statusCode);
        n1vNRFSd.setAlertMessage("Response Mismatched");
        mY3jR.onError(n1vNRFSd);
    }

    public static final Unit wtGiK9b(Context context, p751yo.LNd998w lNd998w, String type) {
        String strWtGiK9b;
        Intrinsics.checkNotNullParameter(type, "type");
        if (lNd998w == null || (strWtGiK9b = lNd998w.getCategory()) == null) {
            strWtGiK9b = Eu8HaRy.eszJ2B0a.wtGiK9b();
        }
        Je.MY3jR.eLbhX59K(context, strWtGiK9b, ZbNvtLI.eszJ2B0a.qbfkQByY(), GlDZha1l.eszJ2B0a.sVizei(), CollectionsKt.arrayListOf(type), "");
        return Unit.INSTANCE;
    }

    public static final void yxejkub(MY3jR mY3jR, VolleyError volleyError) {
        String message;
        NetworkResponse networkResponse;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        if (volleyError != null && (networkResponse = volleyError.networkResponse) != null && Gyx10a.ydGaB1bU(String.valueOf(networkResponse.statusCode))) {
            n1vNRFSd.setmErrorCode("401");
            mY3jR.onError(n1vNRFSd);
        } else if (volleyError == null || (message = volleyError.getMessage()) == null || message.length() <= 0) {
            mY3jR.onError(n1vNRFSd);
        } else {
            n1vNRFSd.setAlertMessage(volleyError.getMessage());
            mY3jR.onError(n1vNRFSd);
        }
    }

    public final EASCombinationConfig bsO5Vo() {
        String strRtsRj = rtsRj();
        if (strRtsRj == null || strRtsRj.length() == 0) {
            O0DWnU.eszJ2B0a("PCRequest", "easConfigJsonString is Null Or Empty");
            return null;
        }
        try {
            EASCombinationConfig eASCombinationConfig = (EASCombinationConfig) new Gson().fromJson(strRtsRj, EASCombinationConfig.class);
            if (eASCombinationConfig != null) {
                return eASCombinationConfig;
            }
            O0DWnU.eszJ2B0a("EAS_CONFIG", "eas config - null");
            return null;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("EAS_CONFIG", "getEASConfigResponse() - exception in gson parsing -> " + e10.getMessage());
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(null, e10, "PCRepository.getEASConfigResponse", "gson_parse_eas_combination_config_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            return null;
        }
    }

    public final String c1pvtY() {
        String str = zDWsfFRp;
        zDWsfFRp = null;
        return str;
    }

    public final void ceTXybVl(Context context, p751yo.LNd998w lNd998w, String str, String str2) {
        String strWtGiK9b;
        AnalyticsEventBuilder analyticsEventBuilderAction = new AnalyticsEventBuilder("Campaign Details sent to Combination API").action(ZbNvtLI.eszJ2B0a.q1zfXxSh());
        if (lNd998w == null || (strWtGiK9b = lNd998w.getCategory()) == null) {
            strWtGiK9b = Eu8HaRy.eszJ2B0a.wtGiK9b();
        }
        analyticsEventBuilderAction.category(strWtGiK9b).screenName(GlDZha1l.eszJ2B0a.rrOpSI()).label(1, str).label(2, str2).logMoneyTransferEvent(context);
    }

    public final void d3penA(Context context, p751yo.LNd998w lNd998w, CampaignInfo campaignInfo, long j10, String str, Integer num) {
        String strWtGiK9b;
        AnalyticsEventBuilder analyticsEventBuilderAction = new AnalyticsEventBuilder("Combination api response received with campaign details").action(ZbNvtLI.eszJ2B0a.tCPYW());
        if (lNd998w == null || (strWtGiK9b = lNd998w.getCategory()) == null) {
            strWtGiK9b = Eu8HaRy.eszJ2B0a.wtGiK9b();
        }
        analyticsEventBuilderAction.category(strWtGiK9b).screenName(GlDZha1l.eszJ2B0a.rrOpSI()).label(1, PYiNAdIe.eszJ2B0a.z3Y7cdcO()).label(2, campaignInfo.getId()).label(3, campaignInfo.getRedirectionDeeplink()).label(4, campaignInfo.getResetTimeInHrs()).label(5, String.valueOf(System.currentTimeMillis() - j10)).label(6, str).value(num != null ? num.toString() : null).logMoneyTransferEvent(context);
    }

    public final int eImdmIyv() {
        return dUI84;
    }

    public final StringBuilder eTQUrp(Context context, PaymentCombinationRequest paymentCombinationRequest) {
        String mVpa;
        String orderId;
        String qrCodeId;
        StringBuilder sb2;
        PaymentData paymentData;
        String txnId;
        String refId;
        PaymentData paymentData2;
        String purpose;
        PaymentData paymentData3;
        String mcc;
        String initiationMode;
        PaymentBaseClass paymentBaseClass = paymentCombinationRequest.getPaymentBaseClass();
        PaymentBaseClass paymentBaseClass2 = paymentCombinationRequest.getPaymentBaseClass();
        ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass2 instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass2 : null;
        boolean z10 = false;
        boolean z11 = scanPaymentModelClass != null && scanPaymentModelClass.getIsGlobalQRScan();
        String mid = paymentCombinationRequest.getMid();
        if ((mid != null && !StringsKt.isBlank(mid)) || (((mVpa = paymentCombinationRequest.getMVpa()) != null && !StringsKt.isBlank(mVpa)) || (((orderId = paymentCombinationRequest.getOrderId()) != null && !StringsKt.isBlank(orderId)) || ((qrCodeId = paymentCombinationRequest.getQrCodeId()) != null && !StringsKt.isBlank(qrCodeId))))) {
            z10 = true;
        }
        if (z11) {
            sb2 = new StringBuilder(UpiGTMLoader.pv6OM().ydGaB1bU());
        } else {
            sb2 = z10 ? new StringBuilder(UpiGTMLoader.pv6OM().aNB31q()) : new StringBuilder(UpiGTMLoader.pv6OM().fIz14cTt());
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("?");
        sb3.append(Je.GU39Hcg.qLLw0g());
        sb2.append((CharSequence) sb3);
        if (sb2.length() == 0) {
            return null;
        }
        String receiverVpa = paymentCombinationRequest.getReceiverVpa();
        if (receiverVpa != null && !StringsKt.isBlank(receiverVpa) && (paymentBaseClass instanceof IntentPaymentModelClass)) {
            sb2.append("&validateVpaRequired=false");
            sb2.append("&validateVpaApplicable=true");
        }
        boolean z12 = paymentBaseClass instanceof IntentPaymentModelClass;
        IntentPaymentModelClass intentPaymentModelClass = z12 ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass != null && (initiationMode = intentPaymentModelClass.getInitiationMode()) != null && !StringsKt.isBlank(initiationMode)) {
            sb2.append("&initiationMode=");
            sb2.append(initiationMode);
        }
        if (paymentBaseClass != null && (paymentData3 = paymentBaseClass.getPaymentData()) != null && (mcc = paymentData3.getMcc()) != null && !StringsKt.isBlank(mcc)) {
            sb2.append("&mcc=");
            sb2.append(mcc);
        }
        if (paymentBaseClass != null && (paymentData2 = paymentBaseClass.getPaymentData()) != null && (purpose = paymentData2.getPurpose()) != null && !StringsKt.isBlank(purpose)) {
            sb2.append("&purposeCode=");
            sb2.append(purpose);
        }
        IntentPaymentModelClass intentPaymentModelClass2 = z12 ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass2 != null && (refId = intentPaymentModelClass2.getRefId()) != null && !StringsKt.isBlank(refId)) {
            sb2.append("&tr=");
            sb2.append(refId);
        }
        if (paymentBaseClass != null && (paymentData = paymentBaseClass.getPaymentData()) != null && (txnId = paymentData.getTxnId()) != null && !StringsKt.isBlank(txnId)) {
            sb2.append("&tid=");
            sb2.append(txnId);
        }
        sb2.append("&deviceId=" + ZTkvew3.c1pvtY(context));
        sb2.append("&timezone=" + TimeZone.getDefault().getID());
        if (UhFXwfhx.pOWyalWZ.q1ORKN().mEx3H(context)) {
            sb2.append("&easType=4");
        } else {
            sb2.append("&easType=3");
        }
        sb2.append("&nonDefaultBankAccounts=true");
        return sb2;
    }

    public final void f4bPf(boolean z10) {
        oZ7qYn = z10;
    }

    public final int fk0tr() {
        return aXYSYCVY;
    }

    public final JSONObject gA0EO() {
        try {
            String strJdF33N = jdF33N();
            if (strJdF33N != null && !StringsKt.isBlank(strJdF33N)) {
                return new JSONObject(jdF33N());
            }
            return null;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(null, e10, "PCRepository.getRetryMetaInfo", "parse_retry_meta_json_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            return null;
        }
    }

    public final String jAM6dcNA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            C6.AAnYcst aAnYcstEszJ2B0a = Je.XbU7b.eszJ2B0a.eszJ2B0a(context);
            String strSMxPLer = C6.AAnYcst.sMxPLer(aAnYcstEszJ2B0a, "pref_education_widget_impression_map", null, false, 4, null);
            if (strSMxPLer != null && strSMxPLer.length() != 0) {
                Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
                Object objFromJson = gsonCreate.fromJson(strSMxPLer, new TypeToken<HashMap<String, Pair<? extends Integer, ? extends Long>>>() { // from class: net.one97.paytm.moneytransfer.eas.combination.PCRepository$generateEducationWidgetImpressionJson$type$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                HashMap map = (HashMap) objFromJson;
                int iDPwO8aR = UhFXwfhx.pOWyalWZ.q1ORKN().dPwO8aR();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = ((long) (iDPwO8aR * SFMiYa.SMS_UPLOAD_FREQUENCY)) * 1000;
                Iterator it2 = map.entrySet().iterator();
                boolean z10 = false;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    String str = (String) entry.getKey();
                    Pair pair = (Pair) entry.getValue();
                    if (jCurrentTimeMillis - ((Number) pair.getSecond()).longValue() > j10) {
                        it2.remove();
                        z10 = true;
                    } else {
                        arrayList.add(MapsKt.hashMapOf(TuplesKt.to("msgId", str), TuplesKt.to("displayCount", pair.getFirst())));
                    }
                }
                if (z10) {
                    aAnYcstEszJ2B0a.wtGiK9b("pref_education_widget_impression_map", gsonCreate.toJson(map), false);
                }
                return new Gson().toJson(arrayList);
            }
            return null;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e10, "PCRepository.generateEducationWidgetImpressionJson", "gson_parse_education_widget_impression_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            return null;
        }
    }

    public final String jdF33N() {
        return (String) eLbhX59K.getValue();
    }

    public final List mK94T() {
        return osx7Pl0E;
    }

    public final String mTWLV(Context context, p751yo.LNd998w lNd998w, Pair pair) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            C6.AAnYcst aAnYcstEszJ2B0a = Je.XbU7b.eszJ2B0a.eszJ2B0a(context);
            String strSMxPLer = C6.AAnYcst.sMxPLer(aAnYcstEszJ2B0a, "pref_combination_campaign_id_map", null, false, 4, null);
            if (strSMxPLer != null && strSMxPLer.length() != 0) {
                Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
                Object objFromJson = gsonCreate.fromJson(strSMxPLer, new TypeToken<HashMap<String, net.one97.paytm.moneytransfer.eas.model.AAnYcst>>() { // from class: net.one97.paytm.moneytransfer.eas.combination.PCRepository$generateCampaignIdJson$type$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                HashMap map = (HashMap) objFromJson;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it2 = map.entrySet().iterator();
                boolean z10 = false;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    String str = (String) entry.getKey();
                    net.one97.paytm.moneytransfer.eas.model.AAnYcst aAnYcst = (net.one97.paytm.moneytransfer.eas.model.AAnYcst) entry.getValue();
                    if (aAnYcst.getStartTime() == null || aAnYcst.getResetTimeInHrs() == null || aAnYcst.getCount() == null) {
                        it2.remove();
                    } else {
                        Long startTime = aAnYcst.getStartTime();
                        Intrinsics.checkNotNull(startTime);
                        long jLongValue = startTime.longValue();
                        Integer resetTimeInHrs = aAnYcst.getResetTimeInHrs();
                        Intrinsics.checkNotNull(resetTimeInHrs);
                        if (jCurrentTimeMillis > rJCQt16(jLongValue, resetTimeInHrs.intValue())) {
                            it2.remove();
                            z10 = true;
                        } else {
                            HashMap map2 = new HashMap();
                            map2.put("cId", str);
                            Integer count = aAnYcst.getCount();
                            Intrinsics.checkNotNull(count);
                            map2.put("count", count);
                            if (pair != null) {
                                CampaignInfo campaignInfo = (CampaignInfo) pair.getFirst();
                                String id2 = campaignInfo != null ? campaignInfo.getId() : null;
                                if (id2 != null && id2.length() != 0) {
                                    CampaignInfo campaignInfo2 = (CampaignInfo) pair.getFirst();
                                    if (Intrinsics.areEqual(campaignInfo2 != null ? campaignInfo2.getId() : null, str) && (charSequence = (CharSequence) pair.getSecond()) != null && charSequence.length() != 0) {
                                        Object second = pair.getSecond();
                                        Intrinsics.checkNotNull(second);
                                        map2.put("lastAction", second);
                                    }
                                }
                            }
                            arrayList.add(map2);
                        }
                    }
                }
                if (z10) {
                    aAnYcstEszJ2B0a.wtGiK9b("pref_combination_campaign_id_map", gsonCreate.toJson(map), false);
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new Gson().toJson(arrayList);
            }
            return null;
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e10, "PCRepository.generateCampaignIdJson", "gson_parse_campaign_id_map_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            return null;
        }
    }

    public final void myMyVU(PCTimer pCTimer, PaymentCombinationRequest paymentCombinationRequest) {
        String receiverUpiAccRefId;
        String receiverAccountNo;
        String receiverIfsc;
        if (pCTimer == null) {
            return;
        }
        PaymentBaseClass paymentBaseClass = paymentCombinationRequest.getPaymentBaseClass();
        if (paymentBaseClass instanceof DeeplinkPaymentModel) {
            aXYSYCVY = pCTimer.getTimer().getScan();
            return;
        }
        if (paymentBaseClass instanceof ScanPaymentModelClass) {
            PaymentBaseClass paymentBaseClass2 = paymentCombinationRequest.getPaymentBaseClass();
            Intrinsics.checkNotNull(paymentBaseClass2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass");
            if (((ScanPaymentModelClass) paymentBaseClass2).getIsGlobalQRScan()) {
                aXYSYCVY = pCTimer.getTimer().getInternational();
                return;
            } else {
                aXYSYCVY = pCTimer.getTimer().getScan();
                return;
            }
        }
        if (paymentBaseClass instanceof CollectPaymentModelClass) {
            aXYSYCVY = pCTimer.getTimer().getCollect();
            return;
        }
        if (paymentBaseClass instanceof IntentPaymentModelClass) {
            aXYSYCVY = pCTimer.getTimer().getIntent();
        } else if (!(paymentBaseClass instanceof BeneficiaryContactPaymentModel)) {
            aXYSYCVY = pCTimer.getTimer().getDefault();
        } else {
            String receiverVpa = paymentCombinationRequest.getReceiverVpa();
            aXYSYCVY = ((receiverVpa == null || StringsKt.isBlank(receiverVpa)) && ((receiverUpiAccRefId = paymentCombinationRequest.getReceiverUpiAccRefId()) == null || StringsKt.isBlank(receiverUpiAccRefId)) && (((receiverAccountNo = paymentCombinationRequest.getReceiverAccountNo()) == null || StringsKt.isBlank(receiverAccountNo)) && ((receiverIfsc = paymentCombinationRequest.getReceiverIfsc()) == null || StringsKt.isBlank(receiverIfsc)))) ? pCTimer.getTimer().getCustId() : pCTimer.getTimer().getVpa();
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0286  */
    /* JADX WARN: Code duplicated, block: B:136:0x028e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0291  */
    /* JADX WARN: Code duplicated, block: B:139:0x0294  */
    /* JADX WARN: Code duplicated, block: B:140:0x029d  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x031e  */
    /* JADX WARN: Code duplicated, block: B:157:0x032d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0361  */
    /* JADX WARN: Code duplicated, block: B:161:0x036b  */
    /* JADX WARN: Code duplicated, block: B:164:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:173:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:175:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:176:0x0402  */
    /* JADX WARN: Code duplicated, block: B:184:0x0415  */
    /* JADX WARN: Code duplicated, block: B:186:0x0418  */
    /* JADX WARN: Code duplicated, block: B:189:0x0425  */
    /* JADX WARN: Code duplicated, block: B:197:0x0465  */
    /* JADX WARN: Code duplicated, block: B:198:0x0468  */
    /* JADX WARN: Code duplicated, block: B:200:0x046b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0472  */
    /* JADX WARN: Code duplicated, block: B:204:0x0476  */
    /* JADX WARN: Code duplicated, block: B:207:0x047e  */
    /* JADX WARN: Code duplicated, block: B:209:0x04be  */
    /* JADX WARN: Code duplicated, block: B:212:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:215:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:8:0x0050  */
    public final void nyeBEo(final Context context, PaymentCombinationRequest combinationRequest, LNd998w callback, final p751yo.LNd998w lNd998w, boolean z10, QLaNltKD scope) {
        String str;
        String mVpa;
        String orderId;
        String qrCodeId;
        String str2;
        String str3;
        String str4;
        long jCurrentTimeMillis;
        String receiverAccountNo;
        String strReplace$default;
        String strEszJ2B0a;
        String strMTWLV;
        boolean z11;
        String strJAM6dcNA;
        boolean z12;
        Function1 function1;
        PaymentBaseClass paymentBaseClass;
        ScanPaymentModelClass scanPaymentModelClass;
        boolean z13;
        boolean z14;
        IDClkQ0 iDClkQ0;
        String qrCodeString;
        String qrCodeString2;
        Pair<CampaignInfo, String> campaignIdLastActionPair;
        String second;
        Uri uriPwNLHN6;
        String queryParameter;
        PaymentBaseClass paymentBaseClass2;
        ScanPaymentModelClass scanPaymentModelClass2;
        boolean zAreEqual;
        PaymentData paymentData;
        String mcc;
        String strTakeLast;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(combinationRequest, "combinationRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        p078cf.GU39Hcg gU39Hcg = p078cf.GU39Hcg.eszJ2B0a;
        Pair pair = TuplesKt.to("flow", gU39Hcg.dUI84(combinationRequest, z10));
        String receiverVpa = combinationRequest.getReceiverVpa();
        if (receiverVpa == null || (strTakeLast = StringsKt.takeLast(receiverVpa, 4)) == null) {
            str = "na";
        } else {
            str = "***" + strTakeLast;
            if (str == null) {
                str = "na";
            }
        }
        aAnYcst.osx7Pl0E("PCRequest", "combination_api_requested", pair, TuplesKt.to("receiverVpaSuffix", str), TuplesKt.to("isCalledFromEAS", Boolean.valueOf(z10)));
        O0DWnU.eszJ2B0a("PCRequest", new Gson().toJson(combinationRequest).toString());
        String strDUI84 = gU39Hcg.dUI84(combinationRequest, z10);
        StringBuilder sbETQUrp = eTQUrp(context, combinationRequest);
        String string = sbETQUrp != null ? sbETQUrp.toString() : null;
        String strWsnPLH = Lx1jI.wsnPLH(context);
        if (strWsnPLH != null && !StringsKt.isBlank(strWsnPLH) && StringsKt.contains$default((CharSequence) strWsnPLH, (CharSequence) ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null) && qLLw0g(2.6d)) {
            strWsnPLH = StringsKt.replace$default(strWsnPLH, ku.XbU7b.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
        }
        combinationRequest.setReceiverPhoneNoCountryCode(strWsnPLH);
        HashMap mapSMxPLer = VVpVRy.sMxPLer(context);
        Intrinsics.checkNotNull(mapSMxPLer);
        mapSMxPLer.put("instrumentType", combinationRequest.isBankFlow() ? "UPI,BANK" : "UPI");
        String mid = combinationRequest.getMid();
        boolean z15 = ((mid == null || StringsKt.isBlank(mid)) && ((mVpa = combinationRequest.getMVpa()) == null || StringsKt.isBlank(mVpa)) && (((orderId = combinationRequest.getOrderId()) == null || StringsKt.isBlank(orderId)) && ((qrCodeId = combinationRequest.getQrCodeId()) == null || StringsKt.isBlank(qrCodeId)))) ? false : true;
        PaymentBaseClass paymentBaseClass3 = combinationRequest.getPaymentBaseClass();
        String source = "DEEPLINK";
        String str5 = "MERCHANT_REPEAT";
        if (!(paymentBaseClass3 instanceof DeeplinkPaymentModel)) {
            if (paymentBaseClass3 instanceof ScanPaymentModelClass) {
                PaymentBaseClass paymentBaseClass4 = combinationRequest.getPaymentBaseClass();
                ScanPaymentModelClass scanPaymentModelClass3 = paymentBaseClass4 instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass4 : null;
                if (scanPaymentModelClass3 == null || !scanPaymentModelClass3.getIsGlobalQRScan()) {
                    str5 = z15 ? "MERCHANT_SCAN" : "SCAN";
                } else {
                    str5 = "GLOBAL_SCAN";
                }
            } else if (paymentBaseClass3 instanceof CollectPaymentModelClass) {
                PaymentBaseClass paymentBaseClass5 = combinationRequest.getPaymentBaseClass();
                Intrinsics.checkNotNull(paymentBaseClass5, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass");
                if (Intrinsics.areEqual(((CollectPaymentModelClass) paymentBaseClass5).getIsMandateAFA(), Boolean.TRUE)) {
                    PaymentBaseClass paymentBaseClass6 = combinationRequest.getPaymentBaseClass();
                    Intrinsics.checkNotNull(paymentBaseClass6, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass");
                    mapSMxPLer.put("senderAccRefId", ((CollectPaymentModelClass) paymentBaseClass6).getR4.HicDZW.KEY_ACC_REF_ID java.lang.String());
                    str5 = "MANDATE_AFA";
                } else {
                    str5 = SFConstants.COLLECT;
                }
            } else if (paymentBaseClass3 instanceof IntentPaymentModelClass) {
                str5 = "INTENT";
            } else if (paymentBaseClass3 instanceof BeneficiaryContactPaymentModel) {
                PaymentBaseClass paymentBaseClass7 = combinationRequest.getPaymentBaseClass();
                Intrinsics.checkNotNull(paymentBaseClass7, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel");
                if (((BeneficiaryContactPaymentModel) paymentBaseClass7).ceTXybVl()) {
                    str2 = "SELF_TRANSFER";
                } else if (!z15) {
                    str5 = "BENEFICIARY";
                }
            } else if (!z15) {
                str5 = SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY;
            }
            str2 = str5;
        } else if (z15) {
            str2 = str5;
        } else {
            PaymentBaseClass paymentBaseClass8 = combinationRequest.getPaymentBaseClass();
            Intrinsics.checkNotNull(paymentBaseClass8, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel");
            if (((DeeplinkPaymentModel) paymentBaseClass8).ceTXybVl()) {
                str2 = "SELF_TRANSFER";
            } else {
                str2 = "DEEPLINK";
            }
        }
        mapSMxPLer.put("flow", str2);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, combinationRequest.isVPAEnteredFlow())) {
            mapSMxPLer.put("flow", "VPA_ENTERED");
        }
        PaymentBaseClass paymentBaseClass9 = combinationRequest.getPaymentBaseClass();
        if (paymentBaseClass9 != null && (paymentData = paymentBaseClass9.getPaymentData()) != null && (mcc = paymentData.getMcc()) != null) {
            if (!StringsKt.isBlank(mcc)) {
                mapSMxPLer.put("mcc", mcc);
            }
            Unit unit = Unit.INSTANCE;
        }
        mapSMxPLer.put("receiverType", combinationRequest.getUserType());
        mapSMxPLer.put("upiLiteSupported", String.valueOf(UpiPluginUPILiteInteractor.eszJ2B0a.wsnPLH()));
        mapSMxPLer.put("upiLiteRegistered", "true");
        try {
            if (!(combinationRequest.getPaymentBaseClass() instanceof ScanPaymentModelClass)) {
                str3 = string;
                String source2 = combinationRequest.getSource();
                if (source2 == null || StringsKt.isBlank(source2)) {
                    str4 = "OTHERS";
                } else {
                    source = combinationRequest.getSource();
                }
                mapSMxPLer.put("entryPoint", str4);
                mapSMxPLer.put("modality", "OTHERS");
                mapSMxPLer.put("userId", p497q7.LNd998w.gOqrBax(context));
                net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                mapSMxPLer.put("userStage", mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), U080F.LAUNCH).bsO5Vo(SFConstants.USER_STAGE, null, false));
                jCurrentTimeMillis = System.currentTimeMillis();
                O0DWnU.eszJ2B0a("PCRequest", "receiver account number " + combinationRequest.getReceiverAccountNo());
                mapSMxPLer.put("receiverVpa", combinationRequest.getReceiverVpa());
                receiverAccountNo = combinationRequest.getReceiverAccountNo();
                if (receiverAccountNo != null) {
                    strReplace$default = StringsKt.replace$default(receiverAccountNo, Typography.nbsp, ' ', false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                mapSMxPLer.put("receiverAccountNumber", strReplace$default);
                mapSMxPLer.put("receiverIfsc", combinationRequest.getReceiverIfsc());
                mapSMxPLer.put("txnAmount", combinationRequest.getTxnAmount());
                mapSMxPLer.put("receiverCustId", combinationRequest.getReceiverCustId());
                mapSMxPLer.put("receiverPhoneNo", combinationRequest.getReceiverPhoneNo());
                if (Intrinsics.areEqual(mapSMxPLer.get("flow"), "SELF_TRANSFER")) {
                    mapSMxPLer.put("receiverUpiAccRefId", combinationRequest.getReceiverUpiAccRefId());
                } else {
                    mapSMxPLer.put("receiverAccountRefId", combinationRequest.getReceiverUpiAccRefId());
                }
                mapSMxPLer.put("qrCodeString", combinationRequest.getQrCodeString());
                mapSMxPLer.put("senderVpa", combinationRequest.getSenderVpa());
                mapSMxPLer.put("lastPaymentDetails", new Gson().toJsonTree(LastTxnHelper.eszJ2B0a.aXYSYCVY(context)).toString());
                strEszJ2B0a = BioAuthInviteActivationStore.eszJ2B0a.eszJ2B0a(context);
                if (strEszJ2B0a != null) {
                    mapSMxPLer.put("lastBioAuthInviteDetails", strEszJ2B0a);
                    Unit unit2 = Unit.INSTANCE;
                }
                mapSMxPLer.put("mid", combinationRequest.getMid());
                mapSMxPLer.put("mVpa", combinationRequest.getMVpa());
                mapSMxPLer.put("orderId", combinationRequest.getOrderId());
                mapSMxPLer.put("qrCodeId", combinationRequest.getQrCodeId());
                mapSMxPLer.put("pulseCategory", combinationRequest.getPulseCategory());
                strMTWLV = mTWLV(context, lNd998w, combinationRequest.getCampaignIdLastActionPair());
                if (strMTWLV != null || strMTWLV.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    mapSMxPLer.put("campaignDetails", strMTWLV);
                    campaignIdLastActionPair = combinationRequest.getCampaignIdLastActionPair();
                    if (campaignIdLastActionPair != null) {
                        second = campaignIdLastActionPair.getSecond();
                    } else {
                        second = null;
                    }
                    ceTXybVl(context, lNd998w, strMTWLV, second);
                }
                strJAM6dcNA = jAM6dcNA(context);
                if (strJAM6dcNA != null || strJAM6dcNA.length() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    mapSMxPLer.put("msgDetails", strJAM6dcNA);
                }
                qrCodeString2 = combinationRequest.getQrCodeString();
                if (qrCodeString2 == null) {
                    qrCodeString2 = "";
                }
                mapSMxPLer.put("conFee", Uri.parse(qrCodeString2).getQueryParameter("split"));
                oZ7qYn = z10;
                O0DWnU.eszJ2B0a("PCRequest", "isCalledFromEAS " + z10);
                function1 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas.combination.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PCRepository.wtGiK9b(context, lNd998w, (String) obj);
                    }
                };
                paymentBaseClass = combinationRequest.getPaymentBaseClass();
                if (paymentBaseClass instanceof ScanPaymentModelClass) {
                    scanPaymentModelClass = (ScanPaymentModelClass) paymentBaseClass;
                } else {
                    scanPaymentModelClass = null;
                }
                if (scanPaymentModelClass != null) {
                    z13 = true;
                    z14 = scanPaymentModelClass.getIsGlobalQRScan();
                    if (z3luKc(mapSMxPLer, z14, z13, function1)) {
                        if (str3 != null) {
                            iDClkQ0 = ivfTYNl;
                            if (iDClkQ0 != null) {
                                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                                Unit unit3 = Unit.INSTANCE;
                            }
                            ivfTYNl = kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, Q5YIo.aXYSYCVY(), null, new GU39Hcg(context, strDUI84, str3, mapSMxPLer, combinationRequest, jCurrentTimeMillis, lNd998w, callback, null), 2, null);
                            Unit unit4 = Unit.INSTANCE;
                            return;
                        }
                        return;
                    }
                    Fe.AAnYcst.eszJ2B0a.dUI84("PCRequest", "combination_invalid_request", TuplesKt.to("flow", strDUI84), TuplesKt.to("statusCode", 400), TuplesKt.to("errorCode", "BT_INV_REQUEST"));
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                    n1vNRFSd.setStatusCode(400);
                    n1vNRFSd.setmErrorCode("BT_INV_REQUEST");
                    Unit unit5 = Unit.INSTANCE;
                    callback.aXYSYCVY(null, n1vNRFSd);
                    net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
                    qrCodeString = combinationRequest.getQrCodeString();
                    if (qrCodeString == null) {
                        qrCodeString = "Invalid Request";
                    }
                    net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K, context, qrCodeString, "EAS", "InvalidRequest", null, 16, null);
                }
                z13 = true;
                if (z3luKc(mapSMxPLer, z14, z13, function1)) {
                    if (str3 != null) {
                        iDClkQ0 = ivfTYNl;
                        if (iDClkQ0 != null) {
                            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                            Unit unit6 = Unit.INSTANCE;
                        }
                        ivfTYNl = kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, Q5YIo.aXYSYCVY(), null, new GU39Hcg(context, strDUI84, str3, mapSMxPLer, combinationRequest, jCurrentTimeMillis, lNd998w, callback, null), 2, null);
                        Unit unit7 = Unit.INSTANCE;
                        return;
                    }
                    return;
                }
                Fe.AAnYcst.eszJ2B0a.dUI84("PCRequest", "combination_invalid_request", TuplesKt.to("flow", strDUI84), TuplesKt.to("statusCode", 400), TuplesKt.to("errorCode", "BT_INV_REQUEST"));
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd2.setStatusCode(400);
                n1vNRFSd2.setmErrorCode("BT_INV_REQUEST");
                Unit unit8 = Unit.INSTANCE;
                callback.aXYSYCVY(null, n1vNRFSd2);
                net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K2 = SvaBAkIt.aXYSYCVY.eLbhX59K();
                qrCodeString = combinationRequest.getQrCodeString();
                if (qrCodeString == null) {
                    qrCodeString = "Invalid Request";
                }
                net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K2, context, qrCodeString, "EAS", "InvalidRequest", null, 16, null);
            }
            if (combinationRequest.getPaymentBaseClass() instanceof DeeplinkPaymentModel) {
                try {
                    PaymentBaseClass paymentBaseClass10 = combinationRequest.getPaymentBaseClass();
                    IntentPaymentModelClass intentPaymentModelClass = paymentBaseClass10 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClass10 : null;
                    if (intentPaymentModelClass != null && (uriPwNLHN6 = intentPaymentModelClass.pwNLHN6()) != null && (queryParameter = uriPwNLHN6.getQueryParameter("entryPoint")) != null) {
                        if (StringsKt.isBlank(queryParameter)) {
                            queryParameter = null;
                        }
                        if (queryParameter != null) {
                            source = queryParameter;
                        }
                    }
                    str3 = string;
                } catch (Exception e10) {
                    ZKBAd.zDWsfFRp(e10);
                    str3 = string;
                    net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e10, "PCRepository.getPaymentCombinationV2", "parse_deeplink_entry_point_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
                }
            } else {
                str3 = string;
                if (UhFXwfhx.pOWyalWZ.q1ORKN().sgsBv()) {
                    PaymentBaseClass paymentBaseClass11 = combinationRequest.getPaymentBaseClass();
                    ScanPaymentModelClass scanPaymentModelClass4 = paymentBaseClass11 instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass11 : null;
                    if (scanPaymentModelClass4 == null || !scanPaymentModelClass4.getIsGlobalQRScan()) {
                        paymentBaseClass2 = combinationRequest.getPaymentBaseClass();
                        if (paymentBaseClass2 instanceof ScanPaymentModelClass) {
                            scanPaymentModelClass2 = (ScanPaymentModelClass) paymentBaseClass2;
                        } else {
                            scanPaymentModelClass2 = null;
                        }
                        if (scanPaymentModelClass2 != null) {
                            zAreEqual = Intrinsics.areEqual(scanPaymentModelClass2.getIsFromGalleryScan(), bool);
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            source = "GALLERY_SCAN";
                        } else {
                            source = "SCAN_AND_PAY";
                        }
                    } else {
                        source = "GLOBAL_QR_SCAN";
                    }
                } else {
                    paymentBaseClass2 = combinationRequest.getPaymentBaseClass();
                    if (paymentBaseClass2 instanceof ScanPaymentModelClass) {
                        scanPaymentModelClass2 = (ScanPaymentModelClass) paymentBaseClass2;
                    } else {
                        scanPaymentModelClass2 = null;
                    }
                    if (scanPaymentModelClass2 != null) {
                        zAreEqual = Intrinsics.areEqual(scanPaymentModelClass2.getIsFromGalleryScan(), bool);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        source = "GALLERY_SCAN";
                    } else {
                        source = "SCAN_AND_PAY";
                    }
                }
            }
            qrCodeString2 = combinationRequest.getQrCodeString();
            if (qrCodeString2 == null) {
                qrCodeString2 = "";
            }
            mapSMxPLer.put("conFee", Uri.parse(qrCodeString2).getQueryParameter("split"));
        } catch (Exception e11) {
            ZKBAd.zDWsfFRp(e11);
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e11, "PCRepository.getPaymentCombinationV2", "parse_qr_split_query_param_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
        }
        str4 = source;
        mapSMxPLer.put("entryPoint", str4);
        mapSMxPLer.put("modality", "OTHERS");
        mapSMxPLer.put("userId", p497q7.LNd998w.gOqrBax(context));
        net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR2 = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        mapSMxPLer.put("userStage", mY3jR2.eLbhX59K(applicationContext2, mY3jR2.eszJ2B0a(), U080F.LAUNCH).bsO5Vo(SFConstants.USER_STAGE, null, false));
        jCurrentTimeMillis = System.currentTimeMillis();
        O0DWnU.eszJ2B0a("PCRequest", "receiver account number " + combinationRequest.getReceiverAccountNo());
        mapSMxPLer.put("receiverVpa", combinationRequest.getReceiverVpa());
        receiverAccountNo = combinationRequest.getReceiverAccountNo();
        if (receiverAccountNo != null) {
            strReplace$default = StringsKt.replace$default(receiverAccountNo, Typography.nbsp, ' ', false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        mapSMxPLer.put("receiverAccountNumber", strReplace$default);
        mapSMxPLer.put("receiverIfsc", combinationRequest.getReceiverIfsc());
        mapSMxPLer.put("txnAmount", combinationRequest.getTxnAmount());
        mapSMxPLer.put("receiverCustId", combinationRequest.getReceiverCustId());
        mapSMxPLer.put("receiverPhoneNo", combinationRequest.getReceiverPhoneNo());
        if (Intrinsics.areEqual(mapSMxPLer.get("flow"), "SELF_TRANSFER")) {
            mapSMxPLer.put("receiverUpiAccRefId", combinationRequest.getReceiverUpiAccRefId());
        } else {
            mapSMxPLer.put("receiverAccountRefId", combinationRequest.getReceiverUpiAccRefId());
        }
        mapSMxPLer.put("qrCodeString", combinationRequest.getQrCodeString());
        mapSMxPLer.put("senderVpa", combinationRequest.getSenderVpa());
        mapSMxPLer.put("lastPaymentDetails", new Gson().toJsonTree(LastTxnHelper.eszJ2B0a.aXYSYCVY(context)).toString());
        strEszJ2B0a = BioAuthInviteActivationStore.eszJ2B0a.eszJ2B0a(context);
        if (strEszJ2B0a != null) {
            mapSMxPLer.put("lastBioAuthInviteDetails", strEszJ2B0a);
            Unit unit9 = Unit.INSTANCE;
        }
        mapSMxPLer.put("mid", combinationRequest.getMid());
        mapSMxPLer.put("mVpa", combinationRequest.getMVpa());
        mapSMxPLer.put("orderId", combinationRequest.getOrderId());
        mapSMxPLer.put("qrCodeId", combinationRequest.getQrCodeId());
        mapSMxPLer.put("pulseCategory", combinationRequest.getPulseCategory());
        strMTWLV = mTWLV(context, lNd998w, combinationRequest.getCampaignIdLastActionPair());
        if (strMTWLV != null) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (!z11) {
            mapSMxPLer.put("campaignDetails", strMTWLV);
            campaignIdLastActionPair = combinationRequest.getCampaignIdLastActionPair();
            if (campaignIdLastActionPair != null) {
                second = campaignIdLastActionPair.getSecond();
            } else {
                second = null;
            }
            ceTXybVl(context, lNd998w, strMTWLV, second);
        }
        strJAM6dcNA = jAM6dcNA(context);
        if (strJAM6dcNA != null) {
            z12 = true;
        } else {
            z12 = true;
        }
        if (!z12) {
            mapSMxPLer.put("msgDetails", strJAM6dcNA);
        }
        oZ7qYn = z10;
        O0DWnU.eszJ2B0a("PCRequest", "isCalledFromEAS " + z10);
        function1 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas.combination.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PCRepository.wtGiK9b(context, lNd998w, (String) obj);
            }
        };
        paymentBaseClass = combinationRequest.getPaymentBaseClass();
        if (paymentBaseClass instanceof ScanPaymentModelClass) {
            scanPaymentModelClass = (ScanPaymentModelClass) paymentBaseClass;
        } else {
            scanPaymentModelClass = null;
        }
        if (scanPaymentModelClass != null) {
            z13 = true;
            if (scanPaymentModelClass.getIsGlobalQRScan()) {
            }
            if (z3luKc(mapSMxPLer, z14, z13, function1)) {
                if (str3 != null) {
                    iDClkQ0 = ivfTYNl;
                    if (iDClkQ0 != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                        Unit unit10 = Unit.INSTANCE;
                    }
                    ivfTYNl = kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, Q5YIo.aXYSYCVY(), null, new GU39Hcg(context, strDUI84, str3, mapSMxPLer, combinationRequest, jCurrentTimeMillis, lNd998w, callback, null), 2, null);
                    Unit unit11 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            Fe.AAnYcst.eszJ2B0a.dUI84("PCRequest", "combination_invalid_request", TuplesKt.to("flow", strDUI84), TuplesKt.to("statusCode", 400), TuplesKt.to("errorCode", "BT_INV_REQUEST"));
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd3.setStatusCode(400);
            n1vNRFSd3.setmErrorCode("BT_INV_REQUEST");
            Unit unit12 = Unit.INSTANCE;
            callback.aXYSYCVY(null, n1vNRFSd3);
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K3 = SvaBAkIt.aXYSYCVY.eLbhX59K();
            qrCodeString = combinationRequest.getQrCodeString();
            if (qrCodeString == null) {
                qrCodeString = "Invalid Request";
            }
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K3, context, qrCodeString, "EAS", "InvalidRequest", null, 16, null);
        }
        z13 = true;
        if (z3luKc(mapSMxPLer, z14, z13, function1)) {
            if (str3 != null) {
                iDClkQ0 = ivfTYNl;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    Unit unit13 = Unit.INSTANCE;
                }
                ivfTYNl = kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, Q5YIo.aXYSYCVY(), null, new GU39Hcg(context, strDUI84, str3, mapSMxPLer, combinationRequest, jCurrentTimeMillis, lNd998w, callback, null), 2, null);
                Unit unit14 = Unit.INSTANCE;
                return;
            }
            return;
        }
        Fe.AAnYcst.eszJ2B0a.dUI84("PCRequest", "combination_invalid_request", TuplesKt.to("flow", strDUI84), TuplesKt.to("statusCode", 400), TuplesKt.to("errorCode", "BT_INV_REQUEST"));
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd4 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd4.setStatusCode(400);
        n1vNRFSd4.setmErrorCode("BT_INV_REQUEST");
        Unit unit15 = Unit.INSTANCE;
        callback.aXYSYCVY(null, n1vNRFSd4);
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K4 = SvaBAkIt.aXYSYCVY.eLbhX59K();
        qrCodeString = combinationRequest.getQrCodeString();
        if (qrCodeString == null) {
            qrCodeString = "Invalid Request";
        }
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K4, context, qrCodeString, "EAS", "InvalidRequest", null, 16, null);
    }

    public final Pair oyaOvpOs(Context context, String str) {
        List<String> listEmptyList;
        EasConfigMetaData metaData;
        EasConfigMetaData metaData2;
        EASCombinationConfig eASCombinationConfigBsO5Vo = bsO5Vo();
        dUI84 = (eASCombinationConfigBsO5Vo == null || (metaData2 = eASCombinationConfigBsO5Vo.getMetaData()) == null) ? 3 : metaData2.getMaxRetries();
        if (eASCombinationConfigBsO5Vo == null || (metaData = eASCombinationConfigBsO5Vo.getMetaData()) == null || (listEmptyList = metaData.getNonRetriableErrorCodes()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        osx7Pl0E = listEmptyList;
        if (eASCombinationConfigBsO5Vo == null) {
            return n84TFkA9();
        }
        String configBucket1 = "default";
        for (ConfigBucket configBucket : eASCombinationConfigBsO5Vo.getConfigData()) {
            if (configBucket.getFlow().contains(str)) {
                configBucket1 = ECK8f.eszJ2B0a.osx7Pl0E(context, configBucket.getRolloutValue()) ? configBucket.getConfigBucket1() : configBucket.getConfigBucket2();
            }
        }
        net.one97.paytm.moneytransfer.eas.model.MY3jR mY3jR = eASCombinationConfigBsO5Vo.getCombinationApiConfig().get(configBucket1);
        if (mY3jR == null) {
            mY3jR = eASCombinationConfigBsO5Vo.getCombinationApiConfig().get("default");
        }
        if (mY3jR == null) {
            return n84TFkA9();
        }
        aXYSYCVY = mY3jR.getLocalTimeout();
        Integer maxRetries = mY3jR.getMaxRetries();
        if (maxRetries != null) {
            dUI84 = maxRetries.intValue();
        }
        List<String> nonRetriableErrorCodes = mY3jR.getNonRetriableErrorCodes();
        if (nonRetriableErrorCodes != null) {
            osx7Pl0E = nonRetriableErrorCodes;
        }
        return new Pair(new NetworkRetryPolicy(mY3jR.getConnectTimeout(), mY3jR.getWriteTimeout(), mY3jR.getReadTimeout(), mY3jR.getRetries(), mY3jR.getBackOffMultiplier()), configBucket1);
    }

    public final String q1ORKN(PaymentCombinationRequest paymentCombinationRequest) {
        String receiverUpiAccRefId;
        String receiverCustId = paymentCombinationRequest.getReceiverCustId();
        if (receiverCustId != null && receiverCustId.length() != 0) {
            return PYiNAdIe.eszJ2B0a.snE82();
        }
        String receiverVpa = paymentCombinationRequest.getReceiverVpa();
        if (receiverVpa != null && receiverVpa.length() != 0) {
            return PYiNAdIe.eszJ2B0a.twBh1F();
        }
        String receiverAccountNo = paymentCombinationRequest.getReceiverAccountNo();
        return ((receiverAccountNo == null || receiverAccountNo.length() == 0) && ((receiverUpiAccRefId = paymentCombinationRequest.getReceiverUpiAccRefId()) == null || receiverUpiAccRefId.length() == 0)) ? PYiNAdIe.eszJ2B0a.ooeq5BJc() : PYiNAdIe.eszJ2B0a.mbuuN();
    }

    public final boolean qLLw0g(double d10) {
        Double doubleOrNull;
        String strQLLw0g = Je.GU39Hcg.qLLw0g();
        if (strQLLw0g != null && !StringsKt.isBlank(strQLLw0g)) {
            List listSplit$default = StringsKt.split$default((CharSequence) strQLLw0g, new String[]{SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2 && (doubleOrNull = StringsKt.toDoubleOrNull((String) listSplit$default.get(1))) != null && doubleOrNull.doubleValue() > d10) {
                return true;
            }
        }
        return false;
    }

    public final Object rjljd6i(Context context, String str, HashMap map, PaymentCombinationRequest paymentCombinationRequest, long j10, p751yo.LNd998w lNd998w, String str2, String str3, int i10, int i11, Pair pair, int i12, IJRPaytmDataModel iJRPaytmDataModel, Continuation continuation) {
        NetworkRetryPolicy networkRetryPolicy;
        NetworkRetryPolicy networkRetryPolicy2;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        O0DWnU.eszJ2B0a("EAS_CONFIG", "apiCounter - " + i10 + " :: maxCount - " + i12 + " :: calledFromEAS :: " + oZ7qYn);
        map.put("retryCount", String.valueOf(i11));
        if (str3 != null) {
            map.put(SFMiYa.REQUEST_TOKEN, str3);
        }
        zDWsfFRp = (String) map.get(SFMiYa.REQUEST_TOKEN);
        net.one97.paytm.pluginupi.common.model.U080F u080f = new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, str, new PaymentCombinationAPIResponse(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 536870911, null), null, map, null, new N1vNRFSd(paymentCombinationRequest, context, lNd998w, j10, i11, i10, str2, pair, safeContinuation, map), new XbU7b(context, i10, i12, lNd998w, j10, paymentCombinationRequest, str2, pair, safeContinuation, i11, iJRPaytmDataModel), "combination_api");
        if (pair == null) {
            try {
                UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
                String strXcLzV = mY3jR.q1ORKN().xcLzV();
                String strFuOP47Cb = strXcLzV.equals("1") ? mY3jR.q1ORKN().fuOP47Cb() : mY3jR.q1ORKN().rpQQ1bZ();
                O0DWnU.eszJ2B0a("PCRequest", "time :: " + strFuOP47Cb + " | segment :: " + strXcLzV);
                eszJ2B0a.myMyVU((PCTimer) new Gson().fromJson(strFuOP47Cb, PCTimer.class), paymentCombinationRequest);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e10, "PCRepository.callCombinationRecursively", "gson_parse_pc_timer_gtm_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            }
            O0DWnU.eszJ2B0a("PCRequest", "Setting timeout :: " + aXYSYCVY + " Fetched from :; " + UhFXwfhx.pOWyalWZ.q1ORKN().xcLzV());
            int i13 = -1;
            try {
                JSONObject jSONObjectGA0EO = eszJ2B0a.gA0EO();
                if (jSONObjectGA0EO != null && jSONObjectGA0EO.has("is_retry_enable") && jSONObjectGA0EO.getBoolean("is_retry_enable") && !oZ7qYn) {
                    i13 = jSONObjectGA0EO.getInt("retry_count");
                }
            } catch (Exception e11) {
                ZKBAd.zDWsfFRp(e11);
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(context, e11, "PCRepository.callCombinationRecursively", "read_retry_meta_info_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            }
            O0DWnU.eszJ2B0a("EAS_CONFIG", "getting retry policy from gtm");
            int i14 = aXYSYCVY;
            networkRetryPolicy = new NetworkRetryPolicy(i14, i14, i14, i13, 0.0f);
        } else {
            networkRetryPolicy = null;
        }
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER;
        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
        if (pair != null && (networkRetryPolicy2 = (NetworkRetryPolicy) pair.getFirst()) != null) {
            networkRetryPolicy = networkRetryPolicy2;
        }
        hicDZW.oZ7qYn(context, u080f, verticalId, userFacing, -1, -1, true, true, null, networkRetryPolicy);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final String rtsRj() {
        JsonObject jsonObjectUYRSwDm = p557s7.XbU7b.eszJ2B0a.uYRSwDm("eas_config");
        if (jsonObjectUYRSwDm != null) {
            return jsonObjectUYRSwDm.toString();
        }
        return null;
    }

    public final boolean sMxPLer() {
        return oZ7qYn;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    public final void sgXstV(Context context, p751yo.LNd998w lNd998w, PaymentCombinationAPIResponse paymentCombinationAPIResponse, long j10, VolleyError volleyError, PaymentCombinationRequest paymentCombinationRequest, String str, int i10, String str2, String str3, String str4) {
        Integer numValueOf;
        NetworkResponse networkResponse;
        int i11;
        Integer numValueOf2;
        Integer numValueOf3;
        String str5;
        String strWtGiK9b;
        NetworkResponse networkResponse2;
        com.paytm.network.model.NetworkResponse networkResponse3;
        com.paytm.network.model.NetworkResponse networkResponse4;
        if (paymentCombinationAPIResponse == null || (networkResponse4 = paymentCombinationAPIResponse.getNetworkResponse()) == null) {
            if (volleyError == null || (networkResponse = volleyError.networkResponse) == null) {
                numValueOf = null;
            } else {
                i11 = networkResponse.statusCode;
            }
            String strValueOf = String.valueOf(numValueOf);
            String strValueOf2 = String.valueOf(i10 + 1);
            if (paymentCombinationAPIResponse != null || (networkResponse3 = paymentCombinationAPIResponse.getNetworkResponse()) == null) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(networkResponse3.statusCode);
            }
            if (volleyError != null || (networkResponse2 = volleyError.networkResponse) == null) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(networkResponse2.statusCode);
            }
            O0DWnU.eszJ2B0a("EAS_CONFIG", "respCode - " + numValueOf2 + ", " + numValueOf3);
            String strValueOf3 = String.valueOf(str != null ? Integer.valueOf(Qf.MY3jR.ivfTYNl(str, 0) + 1) : null);
            if (paymentCombinationAPIResponse == null || volleyError != null) {
                str5 = str3;
            } else {
                String strYfbtP4sn = PYiNAdIe.eszJ2B0a.yfbtP4sn();
                strValueOf3 = q1ORKN(paymentCombinationRequest);
                str5 = strYfbtP4sn;
            }
            String str6 = strValueOf3;
            if (lNd998w != null || (strWtGiK9b = lNd998w.getCategory()) == null) {
                strWtGiK9b = Eu8HaRy.eszJ2B0a.wtGiK9b();
            }
            Je.MY3jR.eLbhX59K(context, strWtGiK9b, ZbNvtLI.eszJ2B0a.zwaEps(), GlDZha1l.eszJ2B0a.rrOpSI(), CollectionsKt.arrayListOf(str5, str6, str2, str4, strValueOf, strValueOf2), String.valueOf(System.currentTimeMillis() - j10));
        }
        i11 = networkResponse4.statusCode;
        numValueOf = Integer.valueOf(i11);
        String strValueOf4 = String.valueOf(numValueOf);
        String strValueOf5 = String.valueOf(i10 + 1);
        if (paymentCombinationAPIResponse != null) {
            numValueOf2 = null;
        } else {
            numValueOf2 = null;
        }
        if (volleyError != null) {
            numValueOf3 = null;
        } else {
            numValueOf3 = null;
        }
        O0DWnU.eszJ2B0a("EAS_CONFIG", "respCode - " + numValueOf2 + ", " + numValueOf3);
        String strValueOf6 = String.valueOf(str != null ? Integer.valueOf(Qf.MY3jR.ivfTYNl(str, 0) + 1) : null);
        if (paymentCombinationAPIResponse == null) {
            str5 = str3;
        } else {
            str5 = str3;
        }
        String str7 = strValueOf6;
        if (lNd998w != null) {
            strWtGiK9b = Eu8HaRy.eszJ2B0a.wtGiK9b();
        } else {
            strWtGiK9b = Eu8HaRy.eszJ2B0a.wtGiK9b();
        }
        Je.MY3jR.eLbhX59K(context, strWtGiK9b, ZbNvtLI.eszJ2B0a.zwaEps(), GlDZha1l.eszJ2B0a.rrOpSI(), CollectionsKt.arrayListOf(str5, str7, str2, str4, strValueOf4, strValueOf5), String.valueOf(System.currentTimeMillis() - j10));
    }

    public final void uTIfLNK0(Context context, List accountDetailsList, final MY3jR callback) {
        Float backoffMultiplier;
        Integer maxNumRetries;
        Integer readTimeout;
        Integer writeTimeout;
        Integer connectTimeout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountDetailsList, "accountDetailsList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        O0DWnU.eszJ2B0a("PCRequest", "fetchBankHealth called");
        HashMap mapSMxPLer = VVpVRy.sMxPLer(context);
        Intrinsics.checkNotNull(mapSMxPLer);
        mapSMxPLer.put("userId", p497q7.LNd998w.gOqrBax(context));
        net.one97.paytm.pluginupi.common.utils.QLaNltKD.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mapSMxPLer.put("userStage", mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), U080F.LAUNCH).bsO5Vo(SFConstants.USER_STAGE, null, false));
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = accountDetailsList.iterator();
        while (it2.hasNext()) {
            UpiPluginBankHealthRequest upiPluginBankHealthRequest = (UpiPluginBankHealthRequest) it2.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ifsc", upiPluginBankHealthRequest.getIfsc());
            jSONObject.put(CJRConstants.PASS_ACCT_TYPE, upiPluginBankHealthRequest.getAccountType());
            jSONObject.put("userType", upiPluginBankHealthRequest.getUserType());
            jSONArray.put(jSONObject);
        }
        mapSMxPLer.put("accountDetails", jSONArray.toString());
        String strJLPNJQ = UhFXwfhx.pOWyalWZ.q1ORKN().jLPNJQ();
        net.one97.paytm.pluginupi.common.model.U080F u080f = new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, strJLPNJQ, new UpiPluginBankHealthApiResponse(null, null, null, null, 15, null), null, mapSMxPLer, null, new Response.Listener() { // from class: net.one97.paytm.moneytransfer.eas.combination.RFQ3AA8
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                PCRepository.uYRSwDm(callback, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: net.one97.paytm.moneytransfer.eas.combination.LNd998w
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                PCRepository.yxejkub(callback, volleyError);
            }
        }, "bank_health_api");
        Timeouts timeoutsRJCQt16 = p557s7.XbU7b.eszJ2B0a.rJCQt16(strJLPNJQ);
        int iIntValue = 2500;
        int iIntValue2 = (timeoutsRJCQt16 == null || (connectTimeout = timeoutsRJCQt16.getConnectTimeout()) == null) ? 2500 : connectTimeout.intValue();
        int iIntValue3 = (timeoutsRJCQt16 == null || (writeTimeout = timeoutsRJCQt16.getWriteTimeout()) == null) ? 2500 : writeTimeout.intValue();
        if (timeoutsRJCQt16 != null && (readTimeout = timeoutsRJCQt16.getReadTimeout()) != null) {
            iIntValue = readTimeout.intValue();
        }
        HicDZW.eszJ2B0a.oZ7qYn(context, u080f, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true, true, null, new NetworkRetryPolicy(iIntValue2, iIntValue3, iIntValue, (timeoutsRJCQt16 == null || (maxNumRetries = timeoutsRJCQt16.getMaxNumRetries()) == null) ? 1 : maxNumRetries.intValue(), (timeoutsRJCQt16 == null || (backoffMultiplier = timeoutsRJCQt16.getBackoffMultiplier()) == null) ? 1.0f : backoffMultiplier.floatValue()));
    }

    public final void zPJpxWz(Context context, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        O0DWnU.eszJ2B0a("EAS_CONFIG", "cancelling combination requests");
        net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a.oFBLnx7();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(rjljd6i), null, null, new W7Cnq5(context.getApplicationContext(), tag, null), 3, null);
        IDClkQ0 iDClkQ0 = ivfTYNl;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        oZ7qYn = false;
    }

    public final boolean z3luKc(HashMap headers, boolean z10, boolean z11, Function1 function1) {
        boolean z12;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(headers, "headers");
        String str = (String) headers.get("receiverVpa");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"receiverAccountNumber", "receiverIfsc", "receiverCustId", "receiverPhoneNo", "receiverUpiAccRefId", "receiverAccountRefId", "mid", SMGb.EMRAPCWiaUr, "orderId"});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it2 = listListOf.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z12 = true;
                    break;
                }
                CharSequence charSequence2 = (CharSequence) headers.get((String) it2.next());
                if (charSequence2 != null && !StringsKt.isBlank(charSequence2)) {
                    z12 = false;
                    break;
                }
            }
        } else {
            z12 = true;
            break;
        }
        if (z12 && str != null && !StringsKt.isBlank(str) && z11 && !p713xf.XbU7b.ivfTYNl(str)) {
            if (function1 != null) {
                function1.invoke(str);
            }
            return true;
        }
        boolean z13 = z12 && (str == null || StringsKt.isBlank(str));
        if (z10) {
            return z13 && ((charSequence = (CharSequence) headers.get("qrCodeString")) == null || StringsKt.isBlank(charSequence));
        }
        if (z13 && function1 != null) {
            function1.invoke(PYiNAdIe.eszJ2B0a.qrY1AA());
        }
        return z13;
    }
}
