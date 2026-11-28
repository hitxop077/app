package net.one97.paytm.smssdk.common.arch.task.smsupload;

import Ac.HicDZW;
import android.content.Context;
import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.nio.charset.Charset;
import java.util.Objects;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import p482pn.JmXmcSi;
import p482pn.SmsRegexV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa gmzPK;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public AAnYcst(Ref.ObjectRef objectRef, SFMiYa sFMiYa, String str) {
            this.vo5p9AUA = objectRef;
            this.gmzPK = sFMiYa;
            this.zYD7SXW6 = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [T, pn.AXWzg4r] */
        /* JADX WARN: Type inference failed for: r12v3, types: [T, pn.AXWzg4r] */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String unused = RFQ3AA8.this.aXYSYCVY;
            JQAVH jqavh = JQAVH.eszJ2B0a;
            if (jqavh.bsO5Vo() == null) {
                this.vo5p9AUA.element = new SmsRegexV2(null, null, "iob|bfc|dmi|ujji|adhaar|pli|pol|hts|crd|medi|kart|tata|car|flpkrt|port|cd|lom|krdbee|611126|gst|boi|pytm|bk|bup|tech|zomato|pack|pytmps|sbi|dms|611112|gov|indane|loan|idea|hsbc|poona|sms|ibibo|ixigo|voda|kotak|elec|mala|gen|rbi|maha|amc|6200|bse|mobikw|vi|one|aditiya|csb|corp|mmt|bob|axa|sbm|ujjivn|cc|bnk|ipb|niv|insure|fino|navi|nse|yes|bus|ins|nsdl|mf|fed|ipaytm|amex|rbl|baroda|pe|can|hdb|upi|ind|max|kredit|dot|trip|idfc|card|vaahan|power|karur|esi|gas|citi|hdfc|6500|cred|life|money|it|star|icici|pfl|met|air|6123|smfg|irctc|kseb|lend|tag|inf|fin|axio|uco|krzbee|credit|mobi|indus|indian|txn|fnd|mtnl|bn|jio|tel|bank|his|baz|dbs|phonpe|cdsl|anie|6111|acko|axis|tvs|art|swiggy|pay|56321|inpost|idbi|dotgoi|mov|dcb|fis|hfc|tpcod|union|mon|bsnl|psb|data|wnf|du|rel|bajaj|abfl|hero|go|aviva|care|trai|epfo|slce|650022|itr|lic|pnb|gpay|kyc|early|pesa|mut|au|ltd|equtas", null, null, "pin|otp|password|verification code|authentication|passcode|safety code|activation code|share code|delivery code|reset code|client code|paytm code|clientcode|app code", SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET, "hardcoded_v12", 27, null);
                jqavh.aNB31q((SmsRegexV2) this.vo5p9AUA.element);
            } else {
                this.vo5p9AUA.element = jqavh.bsO5Vo();
            }
            Ref.ObjectRef objectRef = this.vo5p9AUA;
            SmsRegexV2 smsRegexV2 = (SmsRegexV2) objectRef.element;
            objectRef.element = smsRegexV2 != null ? RFQ3AA8.this.osx7Pl0E(smsRegexV2) : 0;
            String unused2 = RFQ3AA8.this.aXYSYCVY;
            T t10 = this.vo5p9AUA.element;
            SmsRegexV2 smsRegexV3 = (SmsRegexV2) t10;
            if (smsRegexV3 != null) {
                smsRegexV3.getSenderPosRegex();
            }
            SmsRegexV2 smsRegexV4 = (SmsRegexV2) this.vo5p9AUA.element;
            if (smsRegexV4 != null) {
                smsRegexV4.getBodyNegRegex();
            }
            Objects.toString(t10);
            String unused3 = RFQ3AA8.this.aXYSYCVY;
            T t11 = this.vo5p9AUA.element;
            SmsRegexV2 smsRegexV5 = (SmsRegexV2) t11;
            if (smsRegexV5 != null) {
                smsRegexV5.getSenderPosRegex();
            }
            SmsRegexV2 smsRegexV6 = (SmsRegexV2) this.vo5p9AUA.element;
            if (smsRegexV6 != null) {
                smsRegexV6.getBodyNegRegex();
            }
            Objects.toString(t11);
            SFMiYa sFMiYa = this.gmzPK;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(this.vo5p9AUA.element));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            String path;
            SmsRegexV2 smsRegexV2;
            if (iJRPaytmDataModel instanceof SmsRegexV2) {
                SmsRegexV2 smsRegexV3 = (SmsRegexV2) iJRPaytmDataModel;
                if (smsRegexV3.getNetworkResponse().statusCode == 200 || smsRegexV3.getNetworkResponse().statusCode == 304) {
                    this.vo5p9AUA.element = iJRPaytmDataModel;
                    String unused = RFQ3AA8.this.aXYSYCVY;
                    byte[] data = smsRegexV3.getNetworkResponse().data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    new String(data, charsetForName);
                    Ref.ObjectRef objectRef = this.vo5p9AUA;
                    SmsRegexV2 smsRegexV4 = (SmsRegexV2) objectRef.element;
                    objectRef.element = smsRegexV4 != null ? RFQ3AA8.this.osx7Pl0E(smsRegexV4) : 0;
                    try {
                        path = Uri.parse(this.zYD7SXW6).getPath();
                    } catch (Exception unused2) {
                        path = null;
                    }
                    SmsRegexV2 smsRegexV5 = (SmsRegexV2) this.vo5p9AUA.element;
                    String source = smsRegexV5 != null ? smsRegexV5.getSource() : null;
                    if ((source == null || source.length() == 0) && (smsRegexV2 = (SmsRegexV2) this.vo5p9AUA.element) != null) {
                        smsRegexV2.setSource(path);
                    }
                    SFMiYa sFMiYa = this.gmzPK;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(this.vo5p9AUA.element));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.oZ7qYn(0L, null, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa fdmP9GD;
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ long njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;
        public final /* synthetic */ JmXmcSi xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;

        public N1vNRFSd(long j10, RFQ3AA8 rfq3aa8, Context context, long j11, JmXmcSi jmXmcSi, SFMiYa sFMiYa) {
            this.njNibPNp = j10;
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = context;
            this.zYD7SXW6 = j11;
            this.xINpNt2d = jmXmcSi;
            this.fdmP9GD = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkCustomError.ErrorType errorType;
            String unused = this.vo5p9AUA.aXYSYCVY;
            this.xINpNt2d.setApiStatusCode(Integer.valueOf(i10));
            this.xINpNt2d.setApiErrorMessage((networkCustomError == null || (errorType = networkCustomError.getErrorType()) == null) ? null : errorType.name());
            JQAVH.eszJ2B0a.oyaOvpOs().pushEvent(this.xINpNt2d);
            this.fdmP9GD.resumeWith(Result.m429constructorimpl(Integer.valueOf(i10)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) throws JSONException {
            if (this.njNibPNp == 0) {
                String unused = this.vo5p9AUA.aXYSYCVY;
                if (iJRPaytmDataModel != null) {
                    iJRPaytmDataModel.getNetworkResponse();
                }
            } else {
                String unused2 = this.vo5p9AUA.aXYSYCVY;
                if (iJRPaytmDataModel != null) {
                    iJRPaytmDataModel.getNetworkResponse();
                }
            }
            SmsSdkUtils.eszJ2B0a.aNB31q(this.gmzPK, this.zYD7SXW6);
            this.xINpNt2d.setApiStatusCode(200);
            JQAVH.eszJ2B0a.oyaOvpOs().pushEvent(this.xINpNt2d);
            SFMiYa sFMiYa = this.fdmP9GD;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(200));
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2015RFQ3AA8 implements p056bn.LNd998w {
        public final /* synthetic */ SFMiYa aXYSYCVY;

        public C2015RFQ3AA8(SFMiYa sFMiYa) {
            this.aXYSYCVY = sFMiYa;
        }

        @Override // p056bn.LNd998w
        public void eszJ2B0a() {
            String unused = RFQ3AA8.this.aXYSYCVY;
            SFMiYa sFMiYa = this.aXYSYCVY;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
        }

        @Override // p056bn.LNd998w
        public void onSuccess() {
            String unused = RFQ3AA8.this.aXYSYCVY;
            SFMiYa sFMiYa = this.aXYSYCVY;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.TRUE));
        }
    }

    public RFQ3AA8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = RFQ3AA8.class.getSimpleName();
    }

    public final Object dUI84(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        JQAVH.eszJ2B0a.oyaOvpOs().handleSessionExpired(new C2015RFQ3AA8(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public Object eLbhX59K(Continuation continuation) {
        SmsRegexV2 smsRegexV2ZDWsfFRp = zDWsfFRp();
        return smsRegexV2ZDWsfFRp != null ? smsRegexV2ZDWsfFRp : ivfTYNl(this.eszJ2B0a, continuation);
    }

    public final Object ivfTYNl(Context context, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String strDUI84 = JQAVH.eszJ2B0a.dUI84();
        CJRCommonNetworkCall cJRCommonNetworkCallIvfTYNl = net.one97.paytm.smssdk.MY3jR.eszJ2B0a.ivfTYNl(context, new AAnYcst(objectRef, vI3TfJlk, strDUI84), strDUI84, null, new SmsRegexV2(null, null, null, null, null, null, null, null, 255, null), "sms-deferred-upload");
        if (cJRCommonNetworkCallIvfTYNl != null) {
            cJRCommonNetworkCallIvfTYNl.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a9, code lost:
    
        if (r7.rjljd6i(r5, r13, r8, r9, r10, r11) == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object oZ7qYn(long r17, java.util.List r19, java.lang.String r20, p482pn.JmXmcSi r21, boolean r22, kotlin.coroutines.Continuation r23) throws java.lang.Throwable {
        /*
            r16 = this;
            r0 = r16
            r1 = r23
            boolean r2 = r1 instanceof net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8.LNd998w
            if (r2 == 0) goto L18
            r2 = r1
            net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8$LNd998w r2 = (net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8.LNd998w) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.label = r3
        L16:
            r11 = r2
            goto L1e
        L18:
            net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8$LNd998w r2 = new net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8$LNd998w
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r11.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r11.label
            r4 = 2
            r12 = 1
            if (r3 == 0) goto L55
            if (r3 == r12) goto L3b
            if (r3 != r4) goto L33
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lac
        L33:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3b:
            long r5 = r11.J$0
            java.lang.Object r3 = r11.L$3
            pn.JmXmcSi r3 = (p482pn.JmXmcSi) r3
            java.lang.Object r7 = r11.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r11.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r11.L$0
            net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8 r9 = (net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8) r9
            kotlin.ResultKt.throwOnFailure(r1)
            r15 = r9
            r9 = r3
            r3 = r7
            r7 = r15
            goto L7b
        L55:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r22 != 0) goto Lb1
            r11.L$0 = r0
            r1 = r19
            r11.L$1 = r1
            r3 = r20
            r11.L$2 = r3
            r5 = r21
            r11.L$3 = r5
            r6 = r17
            r11.J$0 = r6
            r11.label = r12
            java.lang.Object r8 = r0.dUI84(r11)
            if (r8 != r2) goto L75
            goto Lab
        L75:
            r9 = r8
            r8 = r1
            r1 = r9
            r9 = r5
            r5 = r6
            r7 = r0
        L7b:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lb1
            java.lang.String r1 = r7.aXYSYCVY
            int r1 = r8.size()
            int r1 = r1 - r12
            java.lang.Object r1 = r8.get(r1)
            en.AAnYcst r1 = (p146en.AAnYcst) r1
            long r13 = r1.getSmsDateTime()
            android.content.Context r10 = r7.eszJ2B0a
            r1 = 0
            r11.L$0 = r1
            r11.L$1 = r1
            r11.L$2 = r1
            r11.L$3 = r1
            r11.label = r4
            r8 = r3
            r4 = r5
            r3 = r7
            r6 = r13
            java.lang.Object r1 = r3.rjljd6i(r4, r6, r8, r9, r10, r11)
            if (r1 != r2) goto Lac
        Lab:
            return r2
        Lac:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r12)
            return r1
        Lb1:
            r1 = 0
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8.oZ7qYn(long, java.util.List, java.lang.String, pn.JmXmcSi, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final SmsRegexV2 osx7Pl0E(SmsRegexV2 smsRegexV2) {
        String senderPosRegex = smsRegexV2.getSenderPosRegex();
        if (senderPosRegex == null || senderPosRegex.length() == 0) {
            smsRegexV2.setSenderPosRegex(smsRegexV2.getSenderRegex());
        }
        String bodyNegRegex = smsRegexV2.getBodyNegRegex();
        if (bodyNegRegex != null && bodyNegRegex.length() != 0) {
            return smsRegexV2;
        }
        smsRegexV2.setBodyNegRegex(smsRegexV2.getBodyRegex());
        return smsRegexV2;
    }

    public final Object rjljd6i(long j10, long j11, String str, JmXmcSi jmXmcSi, Context context, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        CJRCommonNetworkCall cJRCommonNetworkCallOZ7qYn = net.one97.paytm.smssdk.MY3jR.eszJ2B0a.oZ7qYn(context, JQAVH.eszJ2B0a.uTIfLNK0(), str, null, null, null, new N1vNRFSd(j10, this, context, j11, jmXmcSi, vI3TfJlk));
        if (cJRCommonNetworkCallOZ7qYn != null) {
            cJRCommonNetworkCallOZ7qYn.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final SmsRegexV2 zDWsfFRp() {
        String string;
        Integer intOrNull;
        try {
            String str = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) JQAVH.eszJ2B0a.n84TFkA9(), new String[]{","}, false, 2, 2, (Object) null), 0);
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null || intOrNull.intValue() > 12) {
                return null;
            }
            return new SmsRegexV2(null, null, "iob|bfc|dmi|ujji|adhaar|pli|pol|hts|crd|medi|kart|tata|car|flpkrt|port|cd|lom|krdbee|611126|gst|boi|pytm|bk|bup|tech|zomato|pack|pytmps|sbi|dms|611112|gov|indane|loan|idea|hsbc|poona|sms|ibibo|ixigo|voda|kotak|elec|mala|gen|rbi|maha|amc|6200|bse|mobikw|vi|one|aditiya|csb|corp|mmt|bob|axa|sbm|ujjivn|cc|bnk|ipb|niv|insure|fino|navi|nse|yes|bus|ins|nsdl|mf|fed|ipaytm|amex|rbl|baroda|pe|can|hdb|upi|ind|max|kredit|dot|trip|idfc|card|vaahan|power|karur|esi|gas|citi|hdfc|6500|cred|life|money|it|star|icici|pfl|met|air|6123|smfg|irctc|kseb|lend|tag|inf|fin|axio|uco|krzbee|credit|mobi|indus|indian|txn|fnd|mtnl|bn|jio|tel|bank|his|baz|dbs|phonpe|cdsl|anie|6111|acko|axis|tvs|art|swiggy|pay|56321|inpost|idbi|dotgoi|mov|dcb|fis|hfc|tpcod|union|mon|bsnl|psb|data|wnf|du|rel|bajaj|abfl|hero|go|aviva|care|trai|epfo|slce|650022|itr|lic|pnb|gpay|kyc|early|pesa|mut|au|ltd|equtas", null, null, "pin|otp|password|verification code|authentication|passcode|safety code|activation code|share code|delivery code|reset code|client code|paytm code|clientcode|app code", SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET, "hardcoded_v12", 27, null);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return null;
        }
    }
}
