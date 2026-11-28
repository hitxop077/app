package net.one97.paytm.phoenix.bridgeHandlers.smsSDK;

import Fi.RFQ3AA8;
import android.content.Context;
import com.google.gson.Gson;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.api.H5Event;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $data;
    final /* synthetic */ H5Event $event;
    final /* synthetic */ String $funcName;
    final /* synthetic */ Gson $gson;
    final /* synthetic */ RFQ3AA8 $mBridgeContext;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1(String str, Gson gson, String str2, H5Event h5Event, RFQ3AA8 rfq3aa8, Context context, Continuation<? super FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1> continuation) {
        super(2, continuation);
        this.$funcName = str;
        this.$gson = gson;
        this.$data = str2;
        this.$event = h5Event;
        this.$mBridgeContext = rfq3aa8;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1 fraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1 = new FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1(this.$funcName, this.$gson, this.$data, this.$event, this.$mBridgeContext, this.$context, continuation);
        fraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1.L$0 = obj;
        return fraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:69:0x0176 A[Catch: Exception -> 0x0025, TryCatch #0 {Exception -> 0x0025, blocks: (B:7:0x0020, B:43:0x00e8, B:12:0x0034, B:73:0x0193, B:74:0x019d, B:15:0x003d, B:66:0x015a, B:67:0x015d, B:69:0x0176, B:16:0x0042, B:33:0x00a2, B:17:0x0046, B:81:0x01c1, B:18:0x004b, B:91:0x0206, B:21:0x0057, B:23:0x005b, B:27:0x006a, B:30:0x0074, B:34:0x00ad, B:37:0x00b7, B:39:0x00c7, B:44:0x00ef, B:45:0x00fc, B:48:0x0106, B:50:0x010a, B:53:0x0113, B:56:0x0121, B:59:0x012f, B:63:0x013f, B:75:0x01a8, B:78:0x01b2, B:82:0x01cc, B:84:0x01d4, B:86:0x01e9, B:88:0x01f7, B:92:0x0210, B:95:0x0219, B:96:0x0221), top: B:101:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:72:0x018f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0221 A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #0 {Exception -> 0x0025, blocks: (B:7:0x0020, B:43:0x00e8, B:12:0x0034, B:73:0x0193, B:74:0x019d, B:15:0x003d, B:66:0x015a, B:67:0x015d, B:69:0x0176, B:16:0x0042, B:33:0x00a2, B:17:0x0046, B:81:0x01c1, B:18:0x004b, B:91:0x0206, B:21:0x0057, B:23:0x005b, B:27:0x006a, B:30:0x0074, B:34:0x00ad, B:37:0x00b7, B:39:0x00c7, B:44:0x00ef, B:45:0x00fc, B:48:0x0106, B:50:0x010a, B:53:0x0113, B:56:0x0121, B:59:0x012f, B:63:0x013f, B:75:0x01a8, B:78:0x01b2, B:82:0x01cc, B:84:0x01d4, B:86:0x01e9, B:88:0x01f7, B:92:0x0210, B:95:0x0219, B:96:0x0221), top: B:101:0x0009 }] */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0203, code lost:
    
        if (r1.oZ7qYn(r10, r9) == r0) goto L90;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.bridgeHandlers.smsSDK.FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((FraudSmsDBBridgeHandler$invokeFraudSmsDbMethods$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
