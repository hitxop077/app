package net.one97.paytm.nativesdk.paymethods.datasource;

import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.crypto.CryptoHelper;
import net.one97.paytm.nativesdk.crypto.KeyUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/datasource/PTCRequestPreProcessor;", "", "<init>", "()V", "preProcessRequest", "", "isAddNewCardFlow", "", "requestBodyJson", "", "requestLambda", "Lkotlin/Function1;", "(Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "addEncryptedParams", "bodyJsonObject", "Lorg/json/JSONObject;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PTCRequestPreProcessor {
    public static final int $stable = 0;
    public static final PTCRequestPreProcessor INSTANCE = new PTCRequestPreProcessor();

    private PTCRequestPreProcessor() {
    }

    private final String addEncryptedParams(JSONObject bodyJsonObject) {
        try {
            CryptoHelper cryptoHelper = new CryptoHelper();
            Object obj = bodyJsonObject.get("cardInfo");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cardInfo", obj.toString());
            if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                jSONObject.put("txnAmount", bodyJsonObject.get("txnAmount"));
            }
            new Gson().toJson(jSONObject);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strPerformEncryption = cryptoHelper.performEncryption(string);
            bodyJsonObject.remove("cardInfo");
            if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                bodyJsonObject.remove("txnAmount");
            }
            bodyJsonObject.put("encryptedParams", strPerformEncryption);
            bodyJsonObject.put("encKeyId", cryptoHelper.getKeyId());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        String string2 = bodyJsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit preProcessRequest$lambda$0(String str, Boolean bool, Function1 function1) {
        boolean z10 = GTMLoader.getBoolean(SDKConstants.GTM_KEY_PREF_ENC_ENABLE, true);
        String publicKeyString = KeyUtils.INSTANCE.getPublicKeyString();
        if ((Intrinsics.areEqual(bool, Boolean.TRUE) || DirectPaymentBL.getInstance().isPennyDropFlow()) && z10 && publicKeyString != null && publicKeyString.length() > 0) {
            str = INSTANCE.addEncryptedParams(new JSONObject(str));
        }
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public final void preProcessRequest(final Boolean isAddNewCardFlow, final String requestBodyJson, final Function1<? super String, Unit> requestLambda) {
        Intrinsics.checkNotNullParameter(requestLambda, "requestLambda");
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.datasource.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PTCRequestPreProcessor.preProcessRequest$lambda$0(requestBodyJson, isAddNewCardFlow, requestLambda);
            }
        }, 31, null);
    }
}
