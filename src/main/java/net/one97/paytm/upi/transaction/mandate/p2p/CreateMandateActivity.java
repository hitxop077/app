package net.one97.paytm.upi.transaction.mandate.p2p;

import Co.LNd998w;
import Hj.GU39Hcg;
import Hj.W7Cnq5;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import To.NUIvmoc;
import android.app.Application;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.XbU7b;
import net.one97.paytm.upi.databinding.RFQ3AA8;
import net.one97.paytm.upi.onboarding.registration.view.UpiLandingPageActivity;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.paytm.upi.transaction.mandate.base.MandateBaseActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.p2p.CreateMandateActivity;
import p780zo.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0005J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010\u0014J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0005J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0005J\u0017\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR!\u0010Q\u001a\b\u0012\u0004\u0012\u00020M0L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010H\u001a\u0004\bO\u0010PR!\u0010T\u001a\b\u0012\u0004\u0012\u00020M0L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010PR!\u0010W\u001a\b\u0012\u0004\u0012\u00020M0L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010H\u001a\u0004\bV\u0010PR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010a\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bb\u0010`R\u0016\u0010f\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010e¨\u0006i"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/p2p/CreateMandateActivity;", "Lnet/one97/paytm/upi/transaction/mandate/base/MandateBaseActivity;", "LTo/NUIvmoc;", "LCo/LNd998w$AAnYcst;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "index", "pjLCAo", "(I)V", "gUh8W", "iQJlO", "LMj/AXWzg4r;", "bank", "r1Qlf", "(LMj/AXWzg4r;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/widget/CheckBox;", "amountRuleCheckbox", "vuQglJb", "(Landroid/widget/CheckBox;)V", "Landroid/widget/RadioGroup;", "typeRadioGroup", "xcLzV", "(Landroid/widget/RadioGroup;)V", "v8p4FNN", "pShAnnp", "gWHlGdCk", "nQhc4EwB", "", "showLoading", "iKLSkMU1", "(Z)V", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "qfNLGfG", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "xDFeab8G", "upiProfileDefaultBank", "rpQQ1bZ", "pnM8H", "fUgw8K", "sKXAQ1t", "v5dmPkk", "onProceedClicked", "lMYBjm1Z", "rIHX3", "Landroid/widget/TextView;", "textView", "e6J7pX", "(Landroid/widget/TextView;)V", "dUMDR3", "pJRO5", "j22Ow9vN", "pLwVUFgf", "rVVCuD", "Lnet/one97/paytm/upi/databinding/RFQ3AA8;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/RFQ3AA8;", "binding", "Lnet/one97/paytm/upi/transaction/mandate/p2p/CreateMandateViewModel;", "vo5p9AUA", "Lkotlin/Lazy;", "tsE7SX", "()Lnet/one97/paytm/upi/transaction/mandate/p2p/CreateMandateViewModel;", "createMandateViewModel", "", "", "gmzPK", "rNBr2J6", "()[Ljava/lang/String;", "frequencyArray", "zYD7SXW6", "getWeeklyArray", "weeklyArray", "xINpNt2d", "jjhZYMmG", "paymentScheduleArray", "fdmP9GD", "Landroid/os/Bundle;", "payeeDetails", "Lzo/N1vNRFSd;", "vskcqLTQ", "Lzo/N1vNRFSd;", "validateVpaResponse", "pz7TsV", "I", "ADD_BANK_REQ_CODE", "dNE3s", "SELECT_BANK_REQ_CODE", "i2VlO", "Ljava/lang/String;", "payeeName", "zigsCJW", SDKConstants.PAYEE_VPA, "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CreateMandateActivity extends MandateBaseActivity implements NUIvmoc, LNd998w.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Bundle payeeDetails;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String payeeName;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RFQ3AA8 binding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ValidateVpaResponse validateVpaResponse;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String payeeVpa;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy createMandateViewModel = LazyKt.lazy(new Function0() { // from class: To.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CreateMandateActivity.tEbMphw(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy frequencyArray = LazyKt.lazy(new Function0() { // from class: To.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CreateMandateActivity.vzUOf(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy weeklyArray = LazyKt.lazy(new Function0() { // from class: To.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CreateMandateActivity.jbJcSKo(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy paymentScheduleArray = LazyKt.lazy(new Function0() { // from class: To.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CreateMandateActivity.fuOP47Cb(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final int ADD_BANK_REQ_CODE = 1008;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final int SELECT_BANK_REQ_CODE = 1009;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ho.MY3jR.AAnYcst.values().length];
            try {
                iArr[Ho.MY3jR.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ho.MY3jR.AAnYcst.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[GU39Hcg.values().length];
            try {
                iArr2[GU39Hcg.WEEKLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GU39Hcg.FORTNIGHTLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public static final void b1ifR025(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.pLwVUFgf();
    }

    public static final void d2pAT(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.rIHX3();
    }

    public static final void dJso1(RadioGroup radioGroup, CreateMandateActivity createMandateActivity, RadioGroup radioGroup2, int i10) {
        Intrinsics.checkNotNullParameter(radioGroup2, "<unused var>");
        int iZDWsfFRp = ExtensionsKt.zDWsfFRp(radioGroup);
        createMandateActivity.tsE7SX().aaT6EaG(iZDWsfFRp);
        RFQ3AA8 rfq3aa8 = createMandateActivity.binding;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        androidx.transition.RFQ3AA8.eszJ2B0a(rfq3aa8.getRoot());
        if (iZDWsfFRp == 0) {
            RFQ3AA8 rfq3aa10 = createMandateActivity.binding;
            if (rfq3aa10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa10 = null;
            }
            Group paymentFrequencyGroup = rfq3aa10.gWHlGdCk;
            Intrinsics.checkNotNullExpressionValue(paymentFrequencyGroup, "paymentFrequencyGroup");
            ZKBAd.osx7Pl0E(paymentFrequencyGroup);
            RFQ3AA8 rfq3aa11 = createMandateActivity.binding;
            if (rfq3aa11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rfq3aa9 = rfq3aa11;
            }
            Group dailyPaymentFrequencyHidingGroup = rfq3aa9.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(dailyPaymentFrequencyHidingGroup, "dailyPaymentFrequencyHidingGroup");
            ZKBAd.osx7Pl0E(dailyPaymentFrequencyHidingGroup);
            RadioButton radioButtonELbhX59K = ExtensionsKt.eLbhX59K(radioGroup, 0);
            if (radioButtonELbhX59K != null) {
                radioButtonELbhX59K.setTypeface(Typeface.SANS_SERIF, 1);
            }
            RadioButton radioButtonELbhX59K2 = ExtensionsKt.eLbhX59K(radioGroup, 1);
            if (radioButtonELbhX59K2 != null) {
                radioButtonELbhX59K2.setTypeface(Typeface.SANS_SERIF, 0);
            }
        } else {
            RFQ3AA8 rfq3aa12 = createMandateActivity.binding;
            if (rfq3aa12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa12 = null;
            }
            Group paymentFrequencyGroup2 = rfq3aa12.gWHlGdCk;
            Intrinsics.checkNotNullExpressionValue(paymentFrequencyGroup2, "paymentFrequencyGroup");
            ZKBAd.eszJ2B0a(paymentFrequencyGroup2);
            RFQ3AA8 rfq3aa13 = createMandateActivity.binding;
            if (rfq3aa13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa13 = null;
            }
            Group dailyPaymentFrequencyHidingGroup2 = rfq3aa13.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(dailyPaymentFrequencyHidingGroup2, "dailyPaymentFrequencyHidingGroup");
            ZKBAd.eszJ2B0a(dailyPaymentFrequencyHidingGroup2);
            RadioButton radioButtonELbhX59K3 = ExtensionsKt.eLbhX59K(radioGroup, 1);
            if (radioButtonELbhX59K3 != null) {
                radioButtonELbhX59K3.setTypeface(Typeface.SANS_SERIF, 1);
            }
            RadioButton radioButtonELbhX59K4 = ExtensionsKt.eLbhX59K(radioGroup, 0);
            if (radioButtonELbhX59K4 != null) {
                radioButtonELbhX59K4.setTypeface(Typeface.SANS_SERIF, 0);
            }
            RFQ3AA8 rfq3aa14 = createMandateActivity.binding;
            if (rfq3aa14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa14 = null;
            }
            TextView startDateError = rfq3aa14.rVVCuD;
            Intrinsics.checkNotNullExpressionValue(startDateError, "startDateError");
            ZKBAd.eszJ2B0a(startDateError);
            RFQ3AA8 rfq3aa15 = createMandateActivity.binding;
            if (rfq3aa15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa15 = null;
            }
            TextView endDateError = rfq3aa15.cOkM2;
            Intrinsics.checkNotNullExpressionValue(endDateError, "endDateError");
            ZKBAd.eszJ2B0a(endDateError);
            RFQ3AA8 rfq3aa16 = createMandateActivity.binding;
            if (rfq3aa16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rfq3aa9 = rfq3aa16;
            }
            TextView paymentDayError = rfq3aa9.vzUOf;
            Intrinsics.checkNotNullExpressionValue(paymentDayError, "paymentDayError");
            ZKBAd.eszJ2B0a(paymentDayError);
        }
        if (createMandateActivity.tsE7SX().rOicYIrx()) {
            createMandateActivity.tsE7SX().n40GqHTQ();
        }
    }

    public static final String[] fuOP47Cb(CreateMandateActivity createMandateActivity) {
        return createMandateActivity.getResources().getStringArray(XbU7b.upi_mandate_schedule_payment_array);
    }

    private final void gWHlGdCk() {
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        Bundle bundleExtra = intent.getBundleExtra("payee_details");
        Intrinsics.checkNotNull(bundleExtra);
        this.payeeDetails = bundleExtra;
        Serializable serializableExtra = getIntent().getSerializableExtra("KEY_VERIFIED_VPA_RESPONSE");
        Bundle bundle = null;
        this.validateVpaResponse = serializableExtra instanceof ValidateVpaResponse ? (ValidateVpaResponse) serializableExtra : null;
        Bundle bundle2 = this.payeeDetails;
        if (bundle2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payeeDetails");
            bundle2 = null;
        }
        this.payeeName = ZKBAd.dUI84(bundle2.getString("payee_name"));
        Bundle bundle3 = this.payeeDetails;
        if (bundle3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payeeDetails");
        } else {
            bundle = bundle3;
        }
        String string = bundle.getString(SDKConstants.NATIVESDK_PAYEE_VPA);
        if (string == null) {
            string = "";
        }
        this.payeeVpa = string;
    }

    public static final void gYrer6(CreateMandateActivity createMandateActivity, Ho.MY3jR mY3jR) {
        int i10 = MY3jR.eszJ2B0a[mY3jR.eLbhX59K().ordinal()];
        if (i10 == 1) {
            createMandateActivity.xDFeab8G();
        } else if (i10 == 2) {
            createMandateActivity.qfNLGfG(mY3jR.aXYSYCVY());
        } else {
            if (i10 != 3) {
                return;
            }
            createMandateActivity.iKLSkMU1(true);
        }
    }

    private final void iKLSkMU1(boolean showLoading) {
        RFQ3AA8 rfq3aa8 = null;
        if (showLoading) {
            RFQ3AA8 rfq3aa9 = this.binding;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            SFMiYa.aXYSYCVY(rfq3aa8.qLTwSRg);
            return;
        }
        RFQ3AA8 rfq3aa10 = this.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa8 = rfq3aa10;
        }
        SFMiYa.eLbhX59K(rfq3aa8.qLTwSRg);
    }

    public static final void jLPNJQ(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.pJRO5();
    }

    public static final void jMJwZ(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.lMYBjm1Z();
    }

    public static final String[] jbJcSKo(CreateMandateActivity createMandateActivity) {
        return createMandateActivity.getResources().getStringArray(XbU7b.upi_mandate_weekly_array);
    }

    public static final void kZTVc(CreateMandateActivity createMandateActivity, View view) {
        UpiPluginBankLAPActivity.Companion.ivfTYNl(UpiPluginBankLAPActivity.INSTANCE, createMandateActivity, createMandateActivity.SELECT_BANK_REQ_CODE, null, null, null, null, false, null, false, false, false, null, 4092, null);
    }

    private final void nQhc4EwB() {
        tsE7SX().wsnPLH(this);
        tsE7SX().pRC4y().observe(this, new RNKsLmd() { // from class: To.HicDZW
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                CreateMandateActivity.gYrer6(this.njNibPNp, (Ho.MY3jR) obj);
            }
        });
    }

    private final void onProceedClicked() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        Editable text = rfq3aa8.vo5p9AUA.getText();
        if (text == null || StringsKt.isBlank(text)) {
            TextView amountError = rfq3aa8.gmzPK;
            Intrinsics.checkNotNullExpressionValue(amountError, "amountError");
            ZKBAd.osx7Pl0E(amountError);
            return;
        }
        if (StringsKt.isBlank(tsE7SX().getValidityStartDate())) {
            TextView startDateError = rfq3aa8.rVVCuD;
            Intrinsics.checkNotNullExpressionValue(startDateError, "startDateError");
            ZKBAd.osx7Pl0E(startDateError);
            return;
        }
        if (StringsKt.isBlank(tsE7SX().getValidityEndDate())) {
            TextView endDateError = rfq3aa8.cOkM2;
            Intrinsics.checkNotNullExpressionValue(endDateError, "endDateError");
            ZKBAd.osx7Pl0E(endDateError);
            return;
        }
        if (tsE7SX().getSelectedPaymentDayIndex() == -1 && tsE7SX().getSelectedMandateMode() == W7Cnq5.RECURRING) {
            TextView paymentDayError = rfq3aa8.vzUOf;
            Intrinsics.checkNotNullExpressionValue(paymentDayError, "paymentDayError");
            ZKBAd.osx7Pl0E(paymentDayError);
            return;
        }
        String str = null;
        MandateConfirmationDetailActivity.Companion companion = MandateConfirmationDetailActivity.INSTANCE;
        CreateMandateViewModel createMandateViewModelTsE7SX = tsE7SX();
        RFQ3AA8 rfq3aa9 = this.binding;
        if (rfq3aa9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa9 = null;
        }
        String cleanString = rfq3aa9.vo5p9AUA.getCleanString();
        Intrinsics.checkNotNullExpressionValue(cleanString, "getCleanString(...)");
        String str2 = this.payeeVpa;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SDKConstants.PAYEE_VPA);
            str2 = null;
        }
        String str3 = this.payeeName;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payeeName");
        } else {
            str = str3;
        }
        MandateConfirmationDetailActivity.Companion.eLbhX59K(companion, createMandateViewModelTsE7SX.hk3cm(this, cleanString, str2, str), Hj.LNd998w.INTENT, 0L, so.RFQ3AA8.MY3jR.INSTANCE, 4, null);
    }

    private final void pShAnnp() {
        RFQ3AA8 rfq3aa8 = this.binding;
        String str = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        TextView textView = rfq3aa8.egwiL;
        String str2 = this.payeeName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payeeName");
            str2 = null;
        }
        textView.setText(str2);
        TextView textView2 = rfq3aa8.hPPIn;
        int i10 = Gyx10a.upi_id_placeholder;
        String str3 = this.payeeVpa;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SDKConstants.PAYEE_VPA);
            str3 = null;
        }
        textView2.setText(getString(i10, str3));
        TextView textView3 = rfq3aa8.nhkrxQ;
        String str4 = this.payeeName;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payeeName");
        } else {
            str = str4;
        }
        textView3.setText(ZTkvew3.egsKh(str));
    }

    public static final void qOG2riO(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.rVVCuD();
    }

    public static final void t6vEnjR(CreateMandateActivity createMandateActivity, DatePicker datePicker, int i10, int i11, int i12) {
        RFQ3AA8 rfq3aa8 = createMandateActivity.binding;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        TextView textView = rfq3aa8.qIFPdAS;
        textView.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
        textView.setTypeface(Typeface.SANS_SERIF, 0);
        String strI8UtiT = createMandateActivity.tsE7SX().i8UtiT(i10, i11, i12, Hj.RFQ3AA8.START_DATE);
        int i13 = Gyx10a.upi_mandate_starting_date_format;
        if (!Intrinsics.areEqual(createMandateActivity.getString(i13, strI8UtiT), textView.getText().toString())) {
            textView.setText(createMandateActivity.getString(i13, strI8UtiT));
            createMandateActivity.j22Ow9vN();
        }
        RFQ3AA8 rfq3aa10 = createMandateActivity.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        TextView startDateError = rfq3aa9.rVVCuD;
        Intrinsics.checkNotNullExpressionValue(startDateError, "startDateError");
        ZKBAd.eszJ2B0a(startDateError);
    }

    public static final CreateMandateViewModel tEbMphw(CreateMandateActivity createMandateActivity) {
        Application application = createMandateActivity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return (CreateMandateViewModel) new KpPYc30(createMandateActivity, new net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5(application)).eszJ2B0a(CreateMandateViewModel.class);
    }

    public static final void utI2b6(CreateMandateActivity createMandateActivity, DatePicker datePicker, int i10, int i11, int i12) {
        RFQ3AA8 rfq3aa8 = createMandateActivity.binding;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        TextView textView = rfq3aa8.bBHqyf;
        textView.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
        textView.setTypeface(Typeface.SANS_SERIF, 0);
        textView.setText(createMandateActivity.getString(Gyx10a.upi_mandate_ending_date_format, createMandateActivity.tsE7SX().i8UtiT(i10, i11, i12, Hj.RFQ3AA8.END_DATE)));
        RFQ3AA8 rfq3aa10 = createMandateActivity.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        TextView endDateError = rfq3aa9.cOkM2;
        Intrinsics.checkNotNullExpressionValue(endDateError, "endDateError");
        ZKBAd.eszJ2B0a(endDateError);
    }

    public static final void uvpAZ(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.onProceedClicked();
    }

    private final void v5dmPkk() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.ytgMq.setOnClickListener(new View.OnClickListener() { // from class: To.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.qOG2riO(this.njNibPNp, view);
            }
        });
        rfq3aa8.utI2b6.setOnClickListener(new View.OnClickListener() { // from class: To.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.b1ifR025(this.njNibPNp, view);
            }
        });
        rfq3aa8.qIFPdAS.setOnClickListener(new View.OnClickListener() { // from class: To.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.jLPNJQ(this.njNibPNp, view);
            }
        });
        rfq3aa8.bBHqyf.setOnClickListener(new View.OnClickListener() { // from class: To.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.x1WJE9FH(this.njNibPNp, view);
            }
        });
        rfq3aa8.rNBr2J6.setOnClickListener(new View.OnClickListener() { // from class: To.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.d2pAT(this.njNibPNp, view);
            }
        });
        rfq3aa8.c7YX1WU9.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: To.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.kZTVc(this.njNibPNp, view);
            }
        });
        rfq3aa8.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: To.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.jMJwZ(this.njNibPNp, view);
            }
        });
        rfq3aa8.iAc5tE.setOnClickListener(new View.OnClickListener() { // from class: To.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateMandateActivity.uvpAZ(this.njNibPNp, view);
            }
        });
    }

    public static final String[] vzUOf(CreateMandateActivity createMandateActivity) {
        return createMandateActivity.getResources().getStringArray(XbU7b.upi_mandate_frequency_array);
    }

    public static final void wF4dOnYr(CreateMandateActivity createMandateActivity, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (z10) {
            createMandateActivity.tsE7SX().dQccS3("MAX");
        } else {
            createMandateActivity.tsE7SX().dQccS3("EXACT");
        }
    }

    public static final void x1WJE9FH(CreateMandateActivity createMandateActivity, View view) {
        createMandateActivity.dUMDR3();
    }

    public final void dUMDR3() {
        if (!StringsKt.isBlank(tsE7SX().getValidityStartDate())) {
            net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.f4bPf(this);
            net.one97.paytm.upi.transaction.mandate.utils.AAnYcst aAnYcst = new net.one97.paytm.upi.transaction.mandate.utils.AAnYcst(this, new DatePickerDialog.OnDateSetListener() { // from class: To.GU39Hcg
                @Override // android.app.DatePickerDialog.OnDateSetListener
                public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
                    CreateMandateActivity.utI2b6(this.njNibPNp, datePicker, i10, i11, i12);
                }
            }, Calendar.getInstance().get(1), Calendar.getInstance().get(2), Calendar.getInstance().get(5), false, 32, null);
            aAnYcst.getDatePicker().setMinDate(tsE7SX().pYrsb());
            aAnYcst.show();
            return;
        }
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        TextView startDateError = rfq3aa8.rVVCuD;
        Intrinsics.checkNotNullExpressionValue(startDateError, "startDateError");
        ZKBAd.osx7Pl0E(startDateError);
    }

    public final void e6J7pX(TextView textView) {
        textView.setTextColor(ExtensionsKt.ceTXybVl("#8ba6c1"));
        textView.setTypeface(Typeface.SANS_SERIF, 1);
    }

    public final void fUgw8K() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        TextView frequencyTextView = rfq3aa8.ytgMq;
        Intrinsics.checkNotNullExpressionValue(frequencyTextView, "frequencyTextView");
        int i10 = Lx1jI.upi_mandate_down_arrow;
        ExtensionsKt.jAM6dcNA(frequencyTextView, i10);
        TextView schedulePaymentType = rfq3aa8.utI2b6;
        Intrinsics.checkNotNullExpressionValue(schedulePaymentType, "schedulePaymentType");
        ExtensionsKt.jAM6dcNA(schedulePaymentType, i10);
        TextView paymentDayValue = rfq3aa8.rNBr2J6;
        Intrinsics.checkNotNullExpressionValue(paymentDayValue, "paymentDayValue");
        ExtensionsKt.jAM6dcNA(paymentDayValue, i10);
        TextView tvImportantLabel = rfq3aa8.pLwVUFgf;
        Intrinsics.checkNotNullExpressionValue(tvImportantLabel, "tvImportantLabel");
        ExtensionsKt.rtsRj(tvImportantLabel, Lx1jI.upi_ic_important);
    }

    @Override // To.NUIvmoc
    public void gUh8W(int index) {
        tsE7SX().hOufK(index);
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.utI2b6.setText(jjhZYMmG()[index]);
    }

    @Override // To.NUIvmoc
    public void iQJlO(int index) {
        tsE7SX().m8rcW6(index);
        RFQ3AA8 rfq3aa8 = this.binding;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        TextView textView = rfq3aa8.rNBr2J6;
        textView.setText(String.valueOf(index));
        textView.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
        textView.setTypeface(Typeface.SANS_SERIF, 0);
        RFQ3AA8 rfq3aa10 = this.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        TextView paymentDayError = rfq3aa9.vzUOf;
        Intrinsics.checkNotNullExpressionValue(paymentDayError, "paymentDayError");
        ZKBAd.eszJ2B0a(paymentDayError);
    }

    public final void j22Ow9vN() {
        RFQ3AA8 rfq3aa8 = this.binding;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.bBHqyf.setText(getString(Gyx10a.select_date));
        RFQ3AA8 rfq3aa10 = this.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa9 = rfq3aa10;
        }
        TextView endDate = rfq3aa9.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(endDate, "endDate");
        e6J7pX(endDate);
        tsE7SX().q621agW();
    }

    public final String[] jjhZYMmG() {
        Object value = this.paymentScheduleArray.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String[]) value;
    }

    public final void lMYBjm1Z() {
        if (tsE7SX().getCurrentSelectedBank() != null) {
            LNd998w.Companion companion = LNd998w.INSTANCE;
            String strP5ixf7A = tsE7SX().p5ixf7A();
            RFQ3AA8 rfq3aa8 = this.binding;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa8 = null;
            }
            String cleanString = rfq3aa8.vo5p9AUA.getCleanString();
            Intrinsics.checkNotNullExpressionValue(cleanString, "getCleanString(...)");
            companion.eszJ2B0a("", strP5ixf7A, false, Double.parseDouble(cleanString)).show(getSupportFragmentManager(), "");
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != this.SELECT_BANK_REQ_CODE || resultCode != -1) {
            if (requestCode == this.ADD_BANK_REQ_CODE && resultCode == -1) {
                tsE7SX().wsnPLH(this);
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(data);
        Serializable serializableExtra = data.getSerializableExtra("account_provider");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra;
        SingleBankLinkingActivity.Companion companion = SingleBankLinkingActivity.INSTANCE;
        UpiBankPspDetail pspLinkedAccount = tsE7SX().t6NhO2().getPspLinkedAccount();
        SingleBankLinkingActivity.Companion.zPJpxWz(companion, this, c1889MY3jR, pspLinkedAccount != null ? pspLinkedAccount.getVpa() : null, this.ADD_BANK_REQ_CODE, null, 16, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RFQ3AA8 rfq3aa8ELbhX59K = RFQ3AA8.eLbhX59K(getLayoutInflater());
        this.binding = rfq3aa8ELbhX59K;
        RFQ3AA8 rfq3aa8 = null;
        if (rfq3aa8ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8ELbhX59K = null;
        }
        setContentView(rfq3aa8ELbhX59K.getRoot());
        nQhc4EwB();
        gWHlGdCk();
        sKXAQ1t();
        pShAnnp();
        v5dmPkk();
        fUgw8K();
        RFQ3AA8 rfq3aa9 = this.binding;
        if (rfq3aa9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa9 = null;
        }
        TextView startDate = rfq3aa9.qIFPdAS;
        Intrinsics.checkNotNullExpressionValue(startDate, "startDate");
        e6J7pX(startDate);
        RFQ3AA8 rfq3aa10 = this.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa10 = null;
        }
        TextView endDate = rfq3aa10.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(endDate, "endDate");
        e6J7pX(endDate);
        RFQ3AA8 rfq3aa11 = this.binding;
        if (rfq3aa11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa11 = null;
        }
        TextView paymentDayValue = rfq3aa11.rNBr2J6;
        Intrinsics.checkNotNullExpressionValue(paymentDayValue, "paymentDayValue");
        e6J7pX(paymentDayValue);
        RFQ3AA8 rfq3aa12 = this.binding;
        if (rfq3aa12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa12 = null;
        }
        RadioGroup typeRadioGroup = rfq3aa12.x7Pg0Y;
        Intrinsics.checkNotNullExpressionValue(typeRadioGroup, "typeRadioGroup");
        xcLzV(typeRadioGroup);
        RFQ3AA8 rfq3aa13 = this.binding;
        if (rfq3aa13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rfq3aa8 = rfq3aa13;
        }
        CheckBox amountRuleCheckbox = rfq3aa8.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(amountRuleCheckbox, "amountRuleCheckbox");
        vuQglJb(amountRuleCheckbox);
        v8p4FNN();
    }

    public final void pJRO5() {
        net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.f4bPf(this);
        net.one97.paytm.upi.transaction.mandate.utils.AAnYcst aAnYcst = new net.one97.paytm.upi.transaction.mandate.utils.AAnYcst(this, new DatePickerDialog.OnDateSetListener() { // from class: To.W7Cnq5
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
                CreateMandateActivity.t6vEnjR(this.njNibPNp, datePicker, i10, i11, i12);
            }
        }, Calendar.getInstance().get(1), Calendar.getInstance().get(2), Calendar.getInstance().get(5), false, 32, null);
        aAnYcst.getDatePicker().setMinDate(new Date().getTime());
        aAnYcst.show();
    }

    public final void pLwVUFgf() {
        net.one97.paytm.upi.transaction.mandate.p2p.AAnYcst.Companion companion = net.one97.paytm.upi.transaction.mandate.p2p.AAnYcst.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion.eszJ2B0a(supportFragmentManager, tsE7SX().getSelectedPaymentSchedule().getIndex());
    }

    @Override // To.NUIvmoc
    public void pjLCAo(int index) {
        tsE7SX().cS1hSU(index);
        RFQ3AA8 rfq3aa8 = this.binding;
        RFQ3AA8 rfq3aa9 = null;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.ytgMq.setText(rNBr2J6()[index]);
        RFQ3AA8 rfq3aa10 = this.binding;
        if (rfq3aa10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa10 = null;
        }
        androidx.transition.RFQ3AA8.eszJ2B0a(rfq3aa10.getRoot());
        tsE7SX().m8rcW6(-1);
        RFQ3AA8 rfq3aa11 = this.binding;
        if (rfq3aa11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa11 = null;
        }
        rfq3aa11.rNBr2J6.setText(getString(Gyx10a.upi_mandate_payment_day));
        if (index == 1) {
            RFQ3AA8 rfq3aa12 = this.binding;
            if (rfq3aa12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rfq3aa9 = rfq3aa12;
            }
            Group dailyPaymentFrequencyHidingGroup = rfq3aa9.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(dailyPaymentFrequencyHidingGroup, "dailyPaymentFrequencyHidingGroup");
            ZKBAd.eszJ2B0a(dailyPaymentFrequencyHidingGroup);
        } else {
            RFQ3AA8 rfq3aa13 = this.binding;
            if (rfq3aa13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rfq3aa9 = rfq3aa13;
            }
            Group dailyPaymentFrequencyHidingGroup2 = rfq3aa9.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(dailyPaymentFrequencyHidingGroup2, "dailyPaymentFrequencyHidingGroup");
            ZKBAd.osx7Pl0E(dailyPaymentFrequencyHidingGroup2);
        }
        j22Ow9vN();
    }

    public final void pnM8H() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        rfq3aa8.c7YX1WU9.gmzPK.setAdapter(null);
        rfq3aa8.c7YX1WU9.gmzPK.setAdapter(new Co.MY3jR(tsE7SX().vZ7b2()));
    }

    public final void qfNLGfG(N1vNRFSd error) {
        String str;
        iKLSkMU1(false);
        if (error == null || (str = error.getmErrorCode()) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str) && Intrinsics.areEqual(p497q7.SFMiYa.NETWORK_ERROR_CODE, str)) {
            IMpOqqn.rjljd6i(this, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
        } else if (StringsKt.equals("401", str, true) || "410".equals(error)) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(this, new N1vNRFSd(), UpiLandingPageActivity.class.getName(), null, "");
        } else {
            Toast.makeText(this, Gyx10a.upi_some_went_wrong, 1).show();
        }
    }

    @Override // Co.LNd998w.AAnYcst
    public void r1Qlf(UpiSinglePspBankAccount bank) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        rpQQ1bZ(bank);
    }

    public final void rIHX3() {
        int i10 = MY3jR.aXYSYCVY[tsE7SX().getSelectedPaymentFrequency().ordinal()];
        if (i10 == 1) {
            Uo.SFMiYa.Companion companion = Uo.SFMiYa.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            companion.eszJ2B0a(supportFragmentManager, tsE7SX().getSelectedPaymentDayIndex());
            return;
        }
        if (i10 != 2) {
            Uo.GU39Hcg.Companion companion2 = Uo.GU39Hcg.INSTANCE;
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            companion2.eszJ2B0a(supportFragmentManager2, tsE7SX().getSelectedPaymentDayIndex());
            return;
        }
        Uo.N1vNRFSd.Companion companion3 = Uo.N1vNRFSd.INSTANCE;
        FragmentManager supportFragmentManager3 = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
        companion3.eszJ2B0a(supportFragmentManager3, tsE7SX().getSelectedPaymentDayIndex());
    }

    public final String[] rNBr2J6() {
        Object value = this.frequencyArray.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String[]) value;
    }

    public final void rVVCuD() {
        net.one97.paytm.upi.transaction.mandate.p2p.MY3jR.Companion companion = net.one97.paytm.upi.transaction.mandate.p2p.MY3jR.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion.eszJ2B0a(supportFragmentManager, tsE7SX().getSelectedPaymentFrequency().getIndex());
    }

    public final void rpQQ1bZ(UpiSinglePspBankAccount upiProfileDefaultBank) {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        ConstraintLayout root = rfq3aa8.c7YX1WU9.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ZKBAd.eszJ2B0a(root);
        Group noBanksGroup = rfq3aa8.unpHX;
        Intrinsics.checkNotNullExpressionValue(noBanksGroup, "noBanksGroup");
        ZKBAd.osx7Pl0E(noBanksGroup);
        rfq3aa8.dNE3s.setText(upiProfileDefaultBank.getBank() + ZTkvew3.eTQUrp(upiProfileDefaultBank.getMaskedAccountNumber()));
        ZTkvew3.pXVfQS(rfq3aa8.pz7TsV, upiProfileDefaultBank, this, "TPAP_UPI", "/upi-create-mandate");
        tsE7SX().rGuJugJ(upiProfileDefaultBank);
    }

    public final void sKXAQ1t() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        CustomAmountTextInputEditText amountEditText = rfq3aa8.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(amountEditText, "amountEditText");
        amountEditText.addTextChangedListener(new AAnYcst(rfq3aa8, this));
    }

    public final CreateMandateViewModel tsE7SX() {
        return (CreateMandateViewModel) this.createMandateViewModel.getValue();
    }

    public final void v8p4FNN() {
        RFQ3AA8 rfq3aa8 = this.binding;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rfq3aa8 = null;
        }
        RadioGroup typeRadioGroup = rfq3aa8.x7Pg0Y;
        Intrinsics.checkNotNullExpressionValue(typeRadioGroup, "typeRadioGroup");
        RadioButton radioButtonELbhX59K = ExtensionsKt.eLbhX59K(typeRadioGroup, tsE7SX().getSelectedMandateMode().getIndex());
        if (radioButtonELbhX59K != null) {
            radioButtonELbhX59K.setChecked(true);
        }
        rfq3aa8.ytgMq.setText(rNBr2J6()[tsE7SX().getSelectedPaymentFrequency().getIndex()]);
        rfq3aa8.utI2b6.setText(jjhZYMmG()[tsE7SX().getSelectedPaymentSchedule().getIndex()]);
    }

    public final void vuQglJb(CheckBox amountRuleCheckbox) {
        amountRuleCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: To.MY3jR
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                CreateMandateActivity.wF4dOnYr(this.njNibPNp, compoundButton, z10);
            }
        });
    }

    public final void xDFeab8G() {
        iKLSkMU1(false);
        List listN40GqHTQ = tsE7SX().n40GqHTQ();
        if (listN40GqHTQ.isEmpty()) {
            pnM8H();
        } else {
            rpQQ1bZ((UpiSinglePspBankAccount) listN40GqHTQ.get(0));
        }
    }

    public final void xcLzV(final RadioGroup typeRadioGroup) {
        typeRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: To.JQAVH
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
                CreateMandateActivity.dJso1(typeRadioGroup, this, radioGroup, i10);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public final /* synthetic */ RFQ3AA8 njNibPNp;
        public final /* synthetic */ CreateMandateActivity vo5p9AUA;

        public AAnYcst(RFQ3AA8 rfq3aa8, CreateMandateActivity createMandateActivity) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = createMandateActivity;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null || StringsKt.isBlank(editable)) {
                this.njNibPNp.xINpNt2d.setText(this.vo5p9AUA.getString(Gyx10a.upi_enable_any_amt_empty));
                this.njNibPNp.zYD7SXW6.setText("");
                this.njNibPNp.pl7gz.setTextColor(ExtensionsKt.ceTXybVl("#8ba6c1"));
                return;
            }
            TextView amountError = this.njNibPNp.gmzPK;
            Intrinsics.checkNotNullExpressionValue(amountError, "amountError");
            ZKBAd.eszJ2B0a(amountError);
            this.njNibPNp.xINpNt2d.setText(this.vo5p9AUA.getString(Gyx10a.upi_enable_any_amt, ExtensionsKt.d3penA(editable.toString())));
            TextView textView = this.njNibPNp.zYD7SXW6;
            CreateMandateActivity createMandateActivity = this.vo5p9AUA;
            int i10 = Gyx10a.mt_amount_in_words_placeholder;
            RFQ3AA8 rfq3aa8 = createMandateActivity.binding;
            if (rfq3aa8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rfq3aa8 = null;
            }
            textView.setText(createMandateActivity.getString(i10, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(rfq3aa8.vo5p9AUA.getCleanString())));
            this.njNibPNp.pl7gz.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
