package net.one97.paytm.smssdk.fraud.repository;

import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.fraud.db.FraudSmsDb;
import p423nn.FraudSms;
import p452on.FraudSmsNotification;
import p452on.FraudSmsWidget;
import p482pn.MaskRegex;
import p482pn.SmsRegex;
import p482pn.SmsRegexV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final Lazy eLbhX59K;
    public final Context eszJ2B0a;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.osx7Pl0E(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.rJCQt16(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.jAM6dcNA(0, 0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.rtsRj(0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.dUI84(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.ivfTYNl(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.q1ORKN(this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2028RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C2028RFQ3AA8(Continuation<? super C2028RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.oZ7qYn(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa gmzPK;
        public final /* synthetic */ String vo5p9AUA;

        public W7Cnq5(String str, SFMiYa sFMiYa) {
            this.vo5p9AUA = str;
            this.gmzPK = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String unused = RFQ3AA8.this.aXYSYCVY;
            NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            Objects.toString(errorType);
            this.gmzPK.resumeWith(Result.m429constructorimpl(null));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            String path;
            if (iJRPaytmDataModel instanceof SmsRegexV2) {
                String unused = RFQ3AA8.this.aXYSYCVY;
                SmsRegexV2 smsRegexV2 = (SmsRegexV2) iJRPaytmDataModel;
                byte[] data = smsRegexV2.getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                new String(data, charsetForName);
                String senderPosRegex = smsRegexV2.getSenderPosRegex();
                if (senderPosRegex == null || senderPosRegex.length() == 0) {
                    smsRegexV2.setSenderPosRegex(smsRegexV2.getSenderRegex());
                }
                String bodyPosRegex = smsRegexV2.getBodyPosRegex();
                if (bodyPosRegex == null || bodyPosRegex.length() == 0) {
                    smsRegexV2.setBodyPosRegex(smsRegexV2.getBodyRegex());
                }
                try {
                    path = Uri.parse(this.vo5p9AUA).getPath();
                } catch (Exception unused2) {
                    path = null;
                }
                String source = smsRegexV2.getSource();
                if (source == null || source.length() == 0) {
                    smsRegexV2.setSource(path);
                }
                this.gmzPK.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa vo5p9AUA;

        public XbU7b(SFMiYa sFMiYa) {
            this.vo5p9AUA = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String unused = RFQ3AA8.this.aXYSYCVY;
            NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            Objects.toString(errorType);
            this.vo5p9AUA.resumeWith(Result.m429constructorimpl(null));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof MaskRegex) {
                String unused = RFQ3AA8.this.aXYSYCVY;
                byte[] data = ((MaskRegex) iJRPaytmDataModel).getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                new String(data, charsetForName);
                this.vo5p9AUA.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
            }
        }
    }

    public RFQ3AA8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = RFQ3AA8.class.getName();
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.fraud.repository.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.zPJpxWz(this.njNibPNp);
            }
        });
        this.zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.fraud.repository.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.rjljd6i();
            }
        });
    }

    public static final HashMap rjljd6i() {
        return SmsSdkUtils.eszJ2B0a.egsKh(net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs().getStringFromGTM(p497q7.SFMiYa.KEY_FRAUD_SMS_DETECTION_CONFIG, p497q7.SFMiYa.FRAUD_SMS_DETECTION_CONFIG_VALUE));
    }

    public static final p423nn.AAnYcst zPJpxWz(RFQ3AA8 rfq3aa8) {
        return FraudSmsDb.jAM6dcNA(rfq3aa8.eszJ2B0a).rJCQt16();
    }

    public void bsO5Vo() {
        int iIvfTYNl = net.one97.paytm.smssdk.fraud.utils.RFQ3AA8.eszJ2B0a.ivfTYNl("widget_expiry_in_minutes", 10080, qLLw0g());
        net.one97.paytm.smssdk.JQAVH jqavh = net.one97.paytm.smssdk.JQAVH.eszJ2B0a;
        ContextWrapper baseContext = jqavh.oyaOvpOs().getBaseContext(this.eszJ2B0a);
        String string = baseContext.getString(net.one97.paytm.smssdk.XbU7b.fraud_sms_widget_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = baseContext.getString(net.one97.paytm.smssdk.XbU7b.fraud_sms_widget_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = baseContext.getString(net.one97.paytm.smssdk.XbU7b.fraud_sms_widget_cta_text);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String str = (String) qLLw0g().get("miniapp_url");
        if (str == null) {
            str = "paytmmp://mini-app?aId=d8e62877f9af4e9aa33da518a152ed6c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiL2g1c2VjdXJpdHljZW50ZXIvdjEvaW5kZXguaHRtbCJ9";
        }
        String str2 = str;
        String str3 = (String) qLLw0g().get("fraud_widget_image_url");
        if (str3 == null) {
            str3 = "https://webappsstatic.paytm.com/oclassets/sms/phishing/icons/sms_fraud.webp";
        }
        FraudSmsWidget fraudSmsWidget = new FraudSmsWidget(0, string, string2, string3, str2, str3, iIvfTYNl, 1, null);
        fraudSmsWidget.toString();
        jqavh.oyaOvpOs().upsertFraudReminderWidget(fraudSmsWidget);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r6.ivfTYNl(r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object dUI84(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.LNd998w
            if (r0 == 0) goto L13
            r0 = r7
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$LNd998w r0 = (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.LNd998w) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$LNd998w r0 = new net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$LNd998w
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r6 = (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Objects.toString(r6)
            nn.AAnYcst r7 = r5.uTIfLNK0()
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r7.zDWsfFRp(r6, r0)
            if (r7 != r1) goto L51
            goto L64
        L51:
            r6 = r5
        L52:
            java.lang.Number r7 = (java.lang.Number) r7
            r7.intValue()
            java.lang.String r7 = r6.aXYSYCVY
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.ivfTYNl(r0)
            if (r6 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.dUI84(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object ivfTYNl(Continuation continuation) {
        MY3jR mY3jR;
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objAXYSYCVY = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            p423nn.AAnYcst aAnYcstUTIfLNK0 = uTIfLNK0();
            mY3jR.L$0 = this;
            mY3jR.label = 1;
            objAXYSYCVY = aAnYcstUTIfLNK0.aXYSYCVY(mY3jR);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        if (((Number) objAXYSYCVY).intValue() == 0) {
            String str = rfq3aa8.aXYSYCVY;
            net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs().deleteFraudReminderWidget();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object jAM6dcNA(int i10, int i11, Continuation continuation) {
        HicDZW hicDZW;
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i12 = hicDZW.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i12 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object objEszJ2B0a = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = hicDZW.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            p423nn.AAnYcst aAnYcstUTIfLNK0 = uTIfLNK0();
            hicDZW.L$0 = this;
            hicDZW.label = 1;
            objEszJ2B0a = aAnYcstUTIfLNK0.eszJ2B0a(i10, i11, hicDZW);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa8 = (RFQ3AA8) hicDZW.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        List list = (List) objEszJ2B0a;
        String str = rfq3aa8.aXYSYCVY;
        Objects.toString(list);
        return list;
    }

    public Object mTWLV(List list, Continuation continuation) {
        Objects.toString(list);
        Object objELbhX59K = uTIfLNK0().eLbhX59K(list, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public void n84TFkA9(long j10) {
        net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs().putLongFromLaunchPref("fraud_sms_last_scan_timestamp", j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r2.ivfTYNl(r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object oZ7qYn(p423nn.FraudSms r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.C2028RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r7
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$RFQ3AA8 r0 = (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.C2028RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$RFQ3AA8 r0 = new net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$RFQ3AA8
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L70
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$1
            nn.MY3jR r6 = (p423nn.FraudSms) r6
            java.lang.Object r2 = r0.L$0
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r2 = (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L58
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.Objects.toString(r6)
            nn.AAnYcst r7 = r5.uTIfLNK0()
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r7.dUI84(r6, r0)
            if (r7 != r1) goto L57
            goto L6f
        L57:
            r2 = r5
        L58:
            java.lang.Number r7 = (java.lang.Number) r7
            r7.intValue()
            java.lang.String r7 = r2.aXYSYCVY
            java.util.Objects.toString(r6)
            r6 = 0
            r0.L$0 = r6
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r6 = r2.ivfTYNl(r0)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.oZ7qYn(nn.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (r2.ivfTYNl(r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object osx7Pl0E(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.AAnYcst
            if (r0 == 0) goto L13
            r0 = r6
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$AAnYcst r0 = (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$AAnYcst r0 = new net.one97.paytm.smssdk.fraud.repository.RFQ3AA8$AAnYcst
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L62
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r2 = (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            nn.AAnYcst r6 = r5.uTIfLNK0()
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.ivfTYNl(r0)
            if (r6 != r1) goto L4e
            goto L61
        L4e:
            r2 = r5
        L4f:
            java.lang.Number r6 = (java.lang.Number) r6
            r6.intValue()
            java.lang.String r6 = r2.aXYSYCVY
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r2.ivfTYNl(r0)
            if (r6 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.fraud.repository.RFQ3AA8.osx7Pl0E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void oyaOvpOs() {
        net.one97.paytm.smssdk.JQAVH jqavh = net.one97.paytm.smssdk.JQAVH.eszJ2B0a;
        ContextWrapper baseContext = jqavh.oyaOvpOs().getBaseContext(this.eszJ2B0a);
        String string = baseContext.getString(net.one97.paytm.smssdk.XbU7b.fraud_sms_notification_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = baseContext.getString(net.one97.paytm.smssdk.XbU7b.fraud_sms_notification_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = (String) qLLw0g().get("miniapp_url");
        if (str == null) {
            str = "paytmmp://mini-app?aId=d8e62877f9af4e9aa33da518a152ed6c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiL2g1c2VjdXJpdHljZW50ZXIvdjEvaW5kZXguaHRtbCJ9";
        }
        String str2 = str;
        String str3 = (String) qLLw0g().get("notification_large_icon");
        if (str3 == null) {
            str3 = "https://webappsstatic.paytm.com/oclassets/sms/phishing/icons/sms_fraud.webp";
        }
        FraudSmsNotification fraudSmsNotification = new FraudSmsNotification(0, string, string2, str2, str3, 1, null);
        fraudSmsNotification.toString();
        jqavh.oyaOvpOs().showNotification(fraudSmsNotification);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object q1ORKN(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objAXYSYCVY = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            p423nn.AAnYcst aAnYcstUTIfLNK0 = uTIfLNK0();
            n1vNRFSd.L$0 = this;
            n1vNRFSd.label = 1;
            objAXYSYCVY = aAnYcstUTIfLNK0.aXYSYCVY(n1vNRFSd);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa8 = (RFQ3AA8) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        int iIntValue = ((Number) objAXYSYCVY).intValue();
        String str = rfq3aa8.aXYSYCVY;
        return Boxing.boxInt(iIntValue);
    }

    public final HashMap qLLw0g() {
        return (HashMap) this.zDWsfFRp.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object rJCQt16(SmsRegex smsRegex, p452on.MY3jR mY3jR, Function3 function3, Continuation continuation) {
        GU39Hcg gU39Hcg;
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        GU39Hcg gU39Hcg2 = gU39Hcg;
        Object objELbhX59K = gU39Hcg2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            long longFromLaunchPref = net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs().getLongFromLaunchPref("fraud_sms_last_scan_timestamp", 0L);
            long jOsx7Pl0E = net.one97.paytm.smssdk.fraud.utils.RFQ3AA8.eszJ2B0a.osx7Pl0E("fraud_sms_scan_max_age", 1209600000L, qLLw0g());
            net.one97.paytm.smssdk.fraud.utils.LNd998w lNd998w = net.one97.paytm.smssdk.fraud.utils.LNd998w.eszJ2B0a;
            Context context = this.eszJ2B0a;
            gU39Hcg2.L$0 = this;
            gU39Hcg2.label = 1;
            objELbhX59K = lNd998w.eLbhX59K(context, longFromLaunchPref, jOsx7Pl0E, smsRegex, mY3jR, function3, gU39Hcg2);
            if (objELbhX59K == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa8 = (RFQ3AA8) gU39Hcg2.L$0;
            ResultKt.throwOnFailure(objELbhX59K);
        }
        List list = (List) objELbhX59K;
        String str = rfq3aa8.aXYSYCVY;
        list.size();
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f A[PHI: r9
  0x009f: PHI (r9v5 nn.MY3jR) = (r9v4 nn.MY3jR), (r9v14 nn.MY3jR) binds: [B:29:0x009c, B:17:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object rtsRj(int i10, Continuation continuation) {
        JQAVH jqavh;
        RFQ3AA8 rfq3aa8;
        FraudSms fraudSms;
        p056bn.MY3jR mY3jROyaOvpOs;
        Object objELbhX59K;
        p056bn.MY3jR mY3jR;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i11 = jqavh.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i11 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object objOsx7Pl0E = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = jqavh.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            p423nn.AAnYcst aAnYcstUTIfLNK0 = uTIfLNK0();
            jqavh.L$0 = this;
            jqavh.I$0 = i10;
            jqavh.label = 1;
            objOsx7Pl0E = aAnYcstUTIfLNK0.osx7Pl0E(i10, jqavh);
            if (objOsx7Pl0E != coroutine_suspended) {
                rfq3aa8 = this;
            }
            return coroutine_suspended;
        }
        if (i12 == 1) {
            i10 = jqavh.I$0;
            rfq3aa8 = (RFQ3AA8) jqavh.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
        } else {
            if (i12 == 2) {
                fraudSms = (FraudSms) jqavh.L$1;
                rfq3aa8 = (RFQ3AA8) jqavh.L$0;
                ResultKt.throwOnFailure(objOsx7Pl0E);
                ((Number) objOsx7Pl0E).intValue();
                String str = rfq3aa8.aXYSYCVY;
                jqavh.L$0 = fraudSms;
                jqavh.L$1 = null;
                jqavh.label = 3;
                if (rfq3aa8.ivfTYNl(jqavh) != coroutine_suspended) {
                    mY3jROyaOvpOs = net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs();
                    net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.MY3jR mY3jR2 = net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.eszJ2B0a;
                    jqavh.L$0 = mY3jROyaOvpOs;
                    jqavh.label = 4;
                    objELbhX59K = mY3jR2.eLbhX59K(fraudSms, jqavh);
                    if (objELbhX59K != coroutine_suspended) {
                        objOsx7Pl0E = objELbhX59K;
                        mY3jR = mY3jROyaOvpOs;
                    }
                }
                return coroutine_suspended;
            }
            if (i12 == 3) {
                fraudSms = (FraudSms) jqavh.L$0;
                ResultKt.throwOnFailure(objOsx7Pl0E);
                mY3jROyaOvpOs = net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs();
                net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.MY3jR mY3jR3 = net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.eszJ2B0a;
                jqavh.L$0 = mY3jROyaOvpOs;
                jqavh.label = 4;
                objELbhX59K = mY3jR3.eLbhX59K(fraudSms, jqavh);
                if (objELbhX59K != coroutine_suspended) {
                    objOsx7Pl0E = objELbhX59K;
                    mY3jR = mY3jROyaOvpOs;
                }
                return coroutine_suspended;
            }
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p056bn.MY3jR) jqavh.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
        }
        mY3jR.sendPulseEvent((p572sn.MY3jR) objOsx7Pl0E);
        return Unit.INSTANCE;
        FraudSms fraudSms2 = (FraudSms) objOsx7Pl0E;
        p423nn.AAnYcst aAnYcstUTIfLNK1 = rfq3aa8.uTIfLNK0();
        jqavh.L$0 = rfq3aa8;
        jqavh.L$1 = fraudSms2;
        jqavh.I$0 = i10;
        jqavh.label = 2;
        Object objDUI84 = aAnYcstUTIfLNK1.dUI84(fraudSms2, jqavh);
        if (objDUI84 != coroutine_suspended) {
            objOsx7Pl0E = objDUI84;
            fraudSms = fraudSms2;
            ((Number) objOsx7Pl0E).intValue();
            String str2 = rfq3aa8.aXYSYCVY;
            jqavh.L$0 = fraudSms;
            jqavh.L$1 = null;
            jqavh.label = 3;
            if (rfq3aa8.ivfTYNl(jqavh) != coroutine_suspended) {
                mY3jROyaOvpOs = net.one97.paytm.smssdk.JQAVH.eszJ2B0a.oyaOvpOs();
                net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.MY3jR mY3jR4 = net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.eszJ2B0a;
                jqavh.L$0 = mY3jROyaOvpOs;
                jqavh.label = 4;
                objELbhX59K = mY3jR4.eLbhX59K(fraudSms, jqavh);
                if (objELbhX59K != coroutine_suspended) {
                    objOsx7Pl0E = objELbhX59K;
                    mY3jR = mY3jROyaOvpOs;
                    mY3jR.sendPulseEvent((p572sn.MY3jR) objOsx7Pl0E);
                    return Unit.INSTANCE;
                }
            }
        }
        return coroutine_suspended;
    }

    public final p423nn.AAnYcst uTIfLNK0() {
        return (p423nn.AAnYcst) this.eLbhX59K.getValue();
    }

    public Object uYRSwDm(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        String unused = this.aXYSYCVY;
        XbU7b xbU7b = new XbU7b(vI3TfJlk);
        String str = (String) qLLw0g().get("pii_mask_regex_url");
        if (str == null) {
            str = "https://webappsstatic.paytm.com/oclassets/sms/phishing/v1/masking.json";
        }
        CJRCommonNetworkCall cJRCommonNetworkCallOsx7Pl0E = net.one97.paytm.smssdk.MY3jR.osx7Pl0E(net.one97.paytm.smssdk.MY3jR.eszJ2B0a, this.eszJ2B0a, xbU7b, str, null, new MaskRegex(null, 0, 3, null), "fraud-sms-mask", 8, null);
        if (cJRCommonNetworkCallOsx7Pl0E != null) {
            cJRCommonNetworkCallOsx7Pl0E.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public Object yxejkub(p452on.MY3jR mY3jR, Continuation continuation) {
        String string;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        String unused = this.aXYSYCVY;
        String str = (String) qLLw0g().get("fraud_sms_regex_url");
        if (str == null || (string = str.toString()) == null) {
            string = "https://webappsstatic.paytm.com/oclassets/sms/phishing/v1/regex.json";
        }
        String str2 = string;
        CJRCommonNetworkCall cJRCommonNetworkCallIvfTYNl = net.one97.paytm.smssdk.MY3jR.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new W7Cnq5(str2, vI3TfJlk), str2, mY3jR, new SmsRegexV2(null, null, null, null, null, null, null, null, 255, null), "fraud-sms-regex");
        if (cJRCommonNetworkCallIvfTYNl != null) {
            cJRCommonNetworkCallIvfTYNl.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
