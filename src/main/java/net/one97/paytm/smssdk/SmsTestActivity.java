package net.one97.paytm.smssdk;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\b\u0005*\u0001Q\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0016\u0010\u001a\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0016\u0010\u001c\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010&\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0016\u0010(\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0016\u0010*\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0016\u0010,\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0016\u0010.\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00105R\u0016\u0010;\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0016\u0010=\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00105R\u0016\u0010>\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0016\u0010@\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u00105R\u0016\u0010B\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00105R\u0016\u0010D\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00105R\u0016\u0010F\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00105R\u0016\u0010H\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u00105R\u0014\u0010L\u001a\u00020I8\u0002X\u0082D¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020I8\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u0010KR\u0014\u0010P\u001a\u00020I8\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010KR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lnet/one97/paytm/smssdk/SmsTestActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isChecked", "qLTwSRg", "(Z)V", "dUMDR3", "nhkrxQ", "Landroidx/appcompat/widget/SwitchCompat;", "njNibPNp", "Landroidx/appcompat/widget/SwitchCompat;", "whatsappSwitch", "vo5p9AUA", "smsSwitch", "gmzPK", "globalConsentSwitch", "zYD7SXW6", "frequencyCheckSwitch", "xINpNt2d", "personalCheckSwitch", "fdmP9GD", "ackDisplaySwitch", "Landroid/widget/Button;", "vskcqLTQ", "Landroid/widget/Button;", "combinedConsentDialogDeeplinkBtn", "pz7TsV", "smsConsentDialogDeeplinkBtn", "dNE3s", "whatsappConsentDialogDeeplinkBtn", "i2VlO", "openDeeplinkDialogBtn", "zigsCJW", "reloadConsentBtn", "ca3iT", "lastRtSmsUpload", "bBHqyf", "runSmsUpload", "xnFvJEz", "consentMetadataDialogBtn", "Landroid/widget/TextView;", "cOkM2", "Landroid/widget/TextView;", "lastRtSmsUploadStatus", "Landroid/widget/EditText;", "sRtu3PUY", "Landroid/widget/EditText;", "deeplinkDialogEditText", "ytgMq", "consentKeyEditText", "lw3QOa", "seekTitleEditText", "seekDescriptionEditText", "kEFka3", "seekButtonTextEditText", "seekImageUrlEditText", "gzG2nSGx", "ackTitleEditText", "aunfN", "ackDescriptionEditText", "lxTJQA", "ackButtonTextEditText", "c7YX1WU9", "ackImageUrlEditText", "unpHX", "consentPrefArrayEditText", "", "jac3rpKK", "Ljava/lang/String;", "COMBINED_CONSENT_DEEPLINK", "egwiL", "SMS_CONSENT_DEEPLINK", "hPPIn", "WHATSAPP_CONSENT_DEEPLINK", "net/one97/paytm/smssdk/SmsTestActivity$RFQ3AA8", "tEbMphw", "Lnet/one97/paytm/smssdk/SmsTestActivity$RFQ3AA8;", "singleConsentListener", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsTestActivity extends PaytmActivity {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public EditText ackDescriptionEditText;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Button runSmsUpload;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public EditText ackImageUrlEditText;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView lastRtSmsUploadStatus;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Button lastRtSmsUpload;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Button whatsappConsentDialogDeeplinkBtn;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public SwitchCompat ackDisplaySwitch;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public SwitchCompat globalConsentSwitch;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public EditText ackTitleEditText;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Button openDeeplinkDialogBtn;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public EditText seekButtonTextEditText;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public EditText seekTitleEditText;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public EditText ackButtonTextEditText;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public EditText seekImageUrlEditText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SwitchCompat whatsappSwitch;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Button smsConsentDialogDeeplinkBtn;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public EditText seekDescriptionEditText;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public EditText deeplinkDialogEditText;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public EditText consentPrefArrayEditText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public SwitchCompat smsSwitch;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Button combinedConsentDialogDeeplinkBtn;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public SwitchCompat personalCheckSwitch;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public Button consentMetadataDialogBtn;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public EditText consentKeyEditText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SwitchCompat frequencyCheckSwitch;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Button reloadConsentBtn;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final String COMBINED_CONSENT_DEEPLINK = "paytm://global-sms-wa-consent?consent_pref_array=ocl.permission.universal.whatsapp_consent,ocl.permission.universal.sms_read_consent&screen_name=smsTestActivity";

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final String SMS_CONSENT_DEEPLINK = "paytm://global-sms-wa-consent?consent_pref_array=ocl.permission.universal.sms_read_consent&screen_name=smsTestActivity";

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final String WHATSAPP_CONSENT_DEEPLINK = "paytm://global-sms-wa-consent?consent_pref_array=ocl.permission.universal.whatsapp_consent&screen_name=smsTestActivity";

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final RFQ3AA8 singleConsentListener = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst aAnYcst = new net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst(dn.RFQ3AA8.MY3jR.eLbhX59K);
                this.label = 1;
                if (aAnYcst.mTWLV(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ StringBuilder $stringBuilder;
            int label;
            final /* synthetic */ SmsTestActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(SmsTestActivity smsTestActivity, StringBuilder sb2, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = smsTestActivity;
                this.$stringBuilder = sb2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$stringBuilder, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.this$0.lastRtSmsUploadStatus;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastRtSmsUploadStatus");
                    textView = null;
                }
                textView.setText(this.$stringBuilder.toString());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.SmsTestActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2012MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SmsTestActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2012MY3jR(SmsTestActivity smsTestActivity, Continuation<? super C2012MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = smsTestActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2012MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TextView textView = this.this$0.lastRtSmsUploadStatus;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastRtSmsUploadStatus");
                    textView = null;
                }
                textView.setText("Realtime SMS DB Empty");
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C2012MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SmsTestActivity.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0070  */
        /* JADX WARN: Code duplicated, block: B:26:0x0084  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r10, r1, r9) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ba, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r10, r1, r9) == r0) goto L28;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:26:0x0084, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L31
                if (r1 == r5) goto L29
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                goto L1e
            L16:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1e:
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lbd
            L23:
                int r1 = r9.I$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L66
            L29:
                java.lang.Object r1 = r9.L$0
                fn.MY3jR r1 = (p176fn.MY3jR) r1
                kotlin.ResultKt.throwOnFailure(r10)
                goto L50
            L31:
                kotlin.ResultKt.throwOnFailure(r10)
                net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb$MY3jR r10 = net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb.INSTANCE
                net.one97.paytm.smssdk.SmsTestActivity r1 = net.one97.paytm.smssdk.SmsTestActivity.this
                android.content.Context r1 = r1.getApplicationContext()
                java.lang.String r7 = "getApplicationContext(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
                fn.MY3jR r1 = r10.zDWsfFRp(r1)
                r9.L$0 = r1
                r9.label = r5
                java.lang.Object r10 = r1.aXYSYCVY(r9)
                if (r10 != r0) goto L50
                goto Lbc
            L50:
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                r9.L$0 = r6
                r9.I$0 = r10
                r9.label = r4
                java.lang.Object r1 = r1.zDWsfFRp(r9)
                if (r1 != r0) goto L63
                goto Lbc
            L63:
                r8 = r1
                r1 = r10
                r10 = r8
            L66:
                java.util.List r10 = (java.util.List) r10
                java.lang.Object r10 = kotlin.collections.CollectionsKt.firstOrNull(r10)
                fn.JQAVH r10 = (p176fn.RealtimeSmsUploadEntity) r10
                if (r10 != 0) goto L84
                kotlinx.coroutines.MNBnd r10 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.smssdk.SmsTestActivity$MY3jR$MY3jR r1 = new net.one97.paytm.smssdk.SmsTestActivity$MY3jR$MY3jR
                net.one97.paytm.smssdk.SmsTestActivity r2 = net.one97.paytm.smssdk.SmsTestActivity.this
                r1.<init>(r2, r6)
                r9.label = r3
                java.lang.Object r10 = kotlinx.coroutines.HicDZW.dUI84(r10, r1, r9)
                if (r10 != r0) goto Lbd
                goto Lbc
            L84:
                r10.toString()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r10 = r10.toString()
                r3.<init>(r10)
                java.lang.String r10 = "\n"
                r3.append(r10)
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                r10.<init>()
                java.lang.String r4 = "Total Realtime SMS Upload Count: "
                r10.append(r4)
                r10.append(r1)
                java.lang.String r10 = r10.toString()
                r3.append(r10)
                kotlinx.coroutines.MNBnd r10 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                net.one97.paytm.smssdk.SmsTestActivity$MY3jR$AAnYcst r1 = new net.one97.paytm.smssdk.SmsTestActivity$MY3jR$AAnYcst
                net.one97.paytm.smssdk.SmsTestActivity r4 = net.one97.paytm.smssdk.SmsTestActivity.this
                r1.<init>(r4, r3, r6)
                r9.label = r2
                java.lang.Object r10 = kotlinx.coroutines.HicDZW.dUI84(r10, r1, r9)
                if (r10 != r0) goto Lbd
            Lbc:
                return r0
            Lbd:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.SmsTestActivity.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void c7YX1WU9(SmsTestActivity smsTestActivity, View view) {
        SwitchCompat switchCompat = smsTestActivity.whatsappSwitch;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("whatsappSwitch");
            switchCompat = null;
        }
        boolean zIsChecked = switchCompat.isChecked();
        net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
        Context applicationContext = smsTestActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        rfq3aa8.rJCQt16(applicationContext, "ocl.permission.universal.whatsapp_consent", zIsChecked, smsTestActivity.singleConsentListener);
    }

    public static final void gWHlGdCk(SmsTestActivity smsTestActivity, View view) {
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, smsTestActivity, smsTestActivity.WHATSAPP_CONSENT_DEEPLINK, null, null, 8, null);
    }

    public static final void iKLSkMU1(SmsTestActivity smsTestActivity, View view) {
        smsTestActivity.nhkrxQ();
    }

    public static final void jac3rpKK(SmsTestActivity smsTestActivity, View view) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(smsTestActivity), Q5YIo.aXYSYCVY(), null, smsTestActivity.new MY3jR(null), 2, null);
    }

    public static final void jjhZYMmG(SmsTestActivity smsTestActivity, View view) {
        EditText editText = smsTestActivity.deeplinkDialogEditText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deeplinkDialogEditText");
            editText = null;
        }
        String string = editText.getText().toString();
        if (string.length() == 0) {
            Toast.makeText(smsTestActivity, "Please enter a deeplink", 0).show();
        } else {
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, smsTestActivity, string, null, null, 8, null);
        }
    }

    public static final void qfNLGfG(SmsTestActivity smsTestActivity, View view) throws JSONException {
        smsTestActivity.dUMDR3();
    }

    public static final void rNBr2J6(SmsTestActivity smsTestActivity, View view) {
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, smsTestActivity, smsTestActivity.SMS_CONSENT_DEEPLINK, null, null, 8, null);
    }

    public static final void tEbMphw(SmsTestActivity smsTestActivity, View view) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(smsTestActivity), null, null, new AAnYcst(null), 3, null);
    }

    public static final void tsE7SX(SmsTestActivity smsTestActivity, View view) {
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, smsTestActivity, smsTestActivity.COMBINED_CONSENT_DEEPLINK, null, null, 8, null);
    }

    public static final void unpHX(SmsTestActivity smsTestActivity, View view) {
        SwitchCompat switchCompat = smsTestActivity.smsSwitch;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsSwitch");
            switchCompat = null;
        }
        boolean zIsChecked = switchCompat.isChecked();
        net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
        Context applicationContext = smsTestActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        rfq3aa8.rJCQt16(applicationContext, "ocl.permission.universal.sms_read_consent", zIsChecked, smsTestActivity.singleConsentListener);
    }

    public static final void vzUOf(SmsTestActivity smsTestActivity, View view) {
        SwitchCompat switchCompat = smsTestActivity.personalCheckSwitch;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personalCheckSwitch");
            switchCompat = null;
        }
        net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(smsTestActivity).eImdmIyv("isPersonalNumberCheckDisabled", switchCompat.isChecked(), false);
    }

    public static final void xDFeab8G(SmsTestActivity smsTestActivity, CompoundButton buttonView, boolean z10) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        smsTestActivity.qLTwSRg(z10);
    }

    public final void dUMDR3() throws JSONException {
        SwitchCompat switchCompat = this.globalConsentSwitch;
        EditText editText = null;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("globalConsentSwitch");
            switchCompat = null;
        }
        boolean zIsChecked = switchCompat.isChecked();
        SwitchCompat switchCompat2 = this.frequencyCheckSwitch;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frequencyCheckSwitch");
            switchCompat2 = null;
        }
        boolean zIsChecked2 = switchCompat2.isChecked();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isGlobalConsent", zIsChecked);
        jSONObject.put("frequencyCheck", zIsChecked2);
        if (zIsChecked) {
            EditText editText2 = this.consentPrefArrayEditText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentPrefArrayEditText");
            } else {
                editText = editText2;
            }
            String string = editText.getText().toString();
            if (string.length() > 0) {
                String[] strArr = (String[]) StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(str);
                }
                jSONObject.put("consentPrefArray", jSONArray);
            }
        } else {
            EditText editText3 = this.consentKeyEditText;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consentKeyEditText");
                editText3 = null;
            }
            String string2 = editText3.getText().toString();
            EditText editText4 = this.seekTitleEditText;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekTitleEditText");
                editText4 = null;
            }
            String string3 = editText4.getText().toString();
            EditText editText5 = this.seekDescriptionEditText;
            if (editText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekDescriptionEditText");
                editText5 = null;
            }
            String string4 = editText5.getText().toString();
            EditText editText6 = this.seekButtonTextEditText;
            if (editText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekButtonTextEditText");
                editText6 = null;
            }
            String string5 = editText6.getText().toString();
            EditText editText7 = this.seekImageUrlEditText;
            if (editText7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekImageUrlEditText");
                editText7 = null;
            }
            String string6 = editText7.getText().toString();
            SwitchCompat switchCompat3 = this.ackDisplaySwitch;
            if (switchCompat3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ackDisplaySwitch");
                switchCompat3 = null;
            }
            boolean zIsChecked3 = switchCompat3.isChecked();
            EditText editText8 = this.ackTitleEditText;
            if (editText8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ackTitleEditText");
                editText8 = null;
            }
            String string7 = editText8.getText().toString();
            EditText editText9 = this.ackDescriptionEditText;
            if (editText9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ackDescriptionEditText");
                editText9 = null;
            }
            String string8 = editText9.getText().toString();
            EditText editText10 = this.ackButtonTextEditText;
            if (editText10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ackButtonTextEditText");
                editText10 = null;
            }
            String string9 = editText10.getText().toString();
            EditText editText11 = this.ackImageUrlEditText;
            if (editText11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ackImageUrlEditText");
            } else {
                editText = editText11;
            }
            String string10 = editText.getText().toString();
            jSONObject.put("consentKey", string2);
            jSONObject.put("seekTitle", string3);
            jSONObject.put("seekDescription", string4);
            jSONObject.put("seekButtonText", string5);
            jSONObject.put("seekImageUrl", string6);
            jSONObject.put("ackDisplay", zIsChecked3);
            jSONObject.put("ackTitle", string7);
            jSONObject.put("ackDescription", string8);
            jSONObject.put("ackButtonText", string9);
            jSONObject.put("ackImageUrl", string10);
        }
        JQAVH jqavh = JQAVH.eszJ2B0a;
        String string11 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
        jqavh.sVizei(this, string11, this.singleConsentListener);
    }

    public final void nhkrxQ() {
        Boolean bool;
        Boolean bool2;
        net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Map mapIvfTYNl = rfq3aa8.ivfTYNl(applicationContext, CollectionsKt.listOf((Object[]) new String[]{"ocl.permission.universal.sms_read_consent", "ocl.permission.universal.whatsapp_consent"}));
        SwitchCompat switchCompat = this.whatsappSwitch;
        SwitchCompat switchCompat2 = null;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("whatsappSwitch");
            switchCompat = null;
        }
        boolean zBooleanValue = false;
        switchCompat.setChecked((mapIvfTYNl == null || (bool2 = (Boolean) mapIvfTYNl.get("ocl.permission.universal.whatsapp_consent")) == null) ? false : bool2.booleanValue());
        SwitchCompat switchCompat3 = this.smsSwitch;
        if (switchCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsSwitch");
        } else {
            switchCompat2 = switchCompat3;
        }
        if (mapIvfTYNl != null && (bool = (Boolean) mapIvfTYNl.get("ocl.permission.universal.sms_read_consent")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        switchCompat2.setChecked(zBooleanValue);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sms_test);
        this.whatsappSwitch = (SwitchCompat) findViewById(R.id.whatsapp_switch);
        this.smsSwitch = (SwitchCompat) findViewById(R.id.sms_switch);
        this.globalConsentSwitch = (SwitchCompat) findViewById(R.id.global_consent_switch);
        this.frequencyCheckSwitch = (SwitchCompat) findViewById(R.id.frequency_check_switch);
        this.personalCheckSwitch = (SwitchCompat) findViewById(R.id.personalCheckSwitch);
        this.combinedConsentDialogDeeplinkBtn = (Button) findViewById(R.id.open_combined_consent_dialog);
        this.smsConsentDialogDeeplinkBtn = (Button) findViewById(R.id.sms_consent_dialog);
        this.whatsappConsentDialogDeeplinkBtn = (Button) findViewById(R.id.whatsapp_consent_dialog);
        this.openDeeplinkDialogBtn = (Button) findViewById(R.id.deeplinkDialogBtn);
        this.consentMetadataDialogBtn = (Button) findViewById(R.id.consentMetadataDialogBtn);
        this.deeplinkDialogEditText = (EditText) findViewById(R.id.other_deeplink);
        this.consentKeyEditText = (EditText) findViewById(R.id.consentKeyEditText);
        this.seekTitleEditText = (EditText) findViewById(R.id.seekTitleEditText);
        this.seekDescriptionEditText = (EditText) findViewById(R.id.seekDescriptionEditText);
        this.seekButtonTextEditText = (EditText) findViewById(R.id.seekButtonEditText);
        this.seekImageUrlEditText = (EditText) findViewById(R.id.seekImageEditText);
        this.ackTitleEditText = (EditText) findViewById(R.id.ackTitleEditText);
        this.ackDescriptionEditText = (EditText) findViewById(R.id.ackDescriptionEditText);
        this.ackButtonTextEditText = (EditText) findViewById(R.id.ackButtonEditText);
        this.ackImageUrlEditText = (EditText) findViewById(R.id.ackImageEditText);
        this.consentPrefArrayEditText = (EditText) findViewById(R.id.consentPrefArrayEditText);
        this.ackDisplaySwitch = (SwitchCompat) findViewById(R.id.ack_enable_switch);
        this.reloadConsentBtn = (Button) findViewById(R.id.reloadConsentBtn);
        this.lastRtSmsUpload = (Button) findViewById(R.id.lastRtSmsUpload);
        this.runSmsUpload = (Button) findViewById(R.id.triggerSmsUpload);
        this.lastRtSmsUploadStatus = (TextView) findViewById(R.id.lastRtSmsUploadStatus);
        nhkrxQ();
        SwitchCompat switchCompat = this.whatsappSwitch;
        Button button = null;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("whatsappSwitch");
            switchCompat = null;
        }
        switchCompat.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.c7YX1WU9(this.njNibPNp, view);
            }
        });
        SwitchCompat switchCompat2 = this.smsSwitch;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsSwitch");
            switchCompat2 = null;
        }
        switchCompat2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.unpHX(this.njNibPNp, view);
            }
        });
        SwitchCompat switchCompat3 = this.personalCheckSwitch;
        if (switchCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personalCheckSwitch");
            switchCompat3 = null;
        }
        switchCompat3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.vzUOf(this.njNibPNp, view);
            }
        });
        Button button2 = this.combinedConsentDialogDeeplinkBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("combinedConsentDialogDeeplinkBtn");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.tsE7SX(this.njNibPNp, view);
            }
        });
        Button button3 = this.smsConsentDialogDeeplinkBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsConsentDialogDeeplinkBtn");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.rNBr2J6(this.njNibPNp, view);
            }
        });
        Button button4 = this.whatsappConsentDialogDeeplinkBtn;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("whatsappConsentDialogDeeplinkBtn");
            button4 = null;
        }
        button4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.gWHlGdCk(this.njNibPNp, view);
            }
        });
        Button button5 = this.openDeeplinkDialogBtn;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openDeeplinkDialogBtn");
            button5 = null;
        }
        button5.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.jjhZYMmG(this.njNibPNp, view);
            }
        });
        SwitchCompat switchCompat4 = this.globalConsentSwitch;
        if (switchCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("globalConsentSwitch");
            switchCompat4 = null;
        }
        switchCompat4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.smssdk.IMpOqqn
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SmsTestActivity.xDFeab8G(this.njNibPNp, compoundButton, z10);
            }
        });
        Button button6 = this.consentMetadataDialogBtn;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentMetadataDialogBtn");
            button6 = null;
        }
        button6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                SmsTestActivity.qfNLGfG(this.njNibPNp, view);
            }
        });
        Button button7 = this.reloadConsentBtn;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reloadConsentBtn");
            button7 = null;
        }
        button7.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.iKLSkMU1(this.njNibPNp, view);
            }
        });
        Button button8 = this.lastRtSmsUpload;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastRtSmsUpload");
            button8 = null;
        }
        button8.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.jac3rpKK(this.njNibPNp, view);
            }
        });
        Button button9 = this.runSmsUpload;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("runSmsUpload");
        } else {
            button = button9;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.smssdk.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmsTestActivity.tEbMphw(this.njNibPNp, view);
            }
        });
    }

    public final void qLTwSRg(boolean isChecked) {
        EditText editText = this.consentKeyEditText;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentKeyEditText");
            editText = null;
        }
        editText.setEnabled(!isChecked);
        EditText editText3 = this.seekTitleEditText;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekTitleEditText");
            editText3 = null;
        }
        editText3.setEnabled(!isChecked);
        EditText editText4 = this.seekDescriptionEditText;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekDescriptionEditText");
            editText4 = null;
        }
        editText4.setEnabled(!isChecked);
        EditText editText5 = this.seekButtonTextEditText;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekButtonTextEditText");
            editText5 = null;
        }
        editText5.setEnabled(!isChecked);
        EditText editText6 = this.seekImageUrlEditText;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekImageUrlEditText");
            editText6 = null;
        }
        editText6.setEnabled(!isChecked);
        SwitchCompat switchCompat = this.ackDisplaySwitch;
        if (switchCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ackDisplaySwitch");
            switchCompat = null;
        }
        switchCompat.setEnabled(!isChecked);
        EditText editText7 = this.ackTitleEditText;
        if (editText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ackTitleEditText");
            editText7 = null;
        }
        editText7.setEnabled(!isChecked);
        EditText editText8 = this.ackDescriptionEditText;
        if (editText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ackDescriptionEditText");
            editText8 = null;
        }
        editText8.setEnabled(!isChecked);
        EditText editText9 = this.ackButtonTextEditText;
        if (editText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ackButtonTextEditText");
            editText9 = null;
        }
        editText9.setEnabled(!isChecked);
        EditText editText10 = this.ackImageUrlEditText;
        if (editText10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ackImageUrlEditText");
            editText10 = null;
        }
        editText10.setEnabled(!isChecked);
        EditText editText11 = this.consentPrefArrayEditText;
        if (editText11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consentPrefArrayEditText");
        } else {
            editText2 = editText11;
        }
        editText2.setEnabled(isChecked);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.smssdk.consent.LNd998w {
        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void aXYSYCVY(boolean z10, int i10, String str, String str2, String str3) {
        }

        @Override // net.one97.paytm.smssdk.consent.LNd998w
        public void eszJ2B0a(Map map, int i10, String str, String str2, String str3) {
        }
    }
}
