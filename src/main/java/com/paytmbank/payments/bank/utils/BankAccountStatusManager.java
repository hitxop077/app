package com.paytmbank.payments.bank.utils;

import G8.BankStatusModel;
import G8.C7hy1o;
import G8.CPitRVD;
import G8.EzDLb;
import G8.GJpNs6;
import G8.IGWlX;
import G8.IMpOqqn;
import G8.RkdvoZ;
import G8.YcaGN;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.paymentsBank.Bv3FS;
import com.paytmbank.paymentsBank.JQAVH;
import com.paytmbank.paymentsBank.K0;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 +2\u00020\u00012\u0010\u0012\f\u0012\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00040\u0002:\u0005,-./+B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u000e\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager;", "LG8/EzDLb;", "LG8/AAnYcst;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "<init>", "()V", "response", "", "onResponse", "(Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;)V", "", "status", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onErrorResponse", "(ILcom/paytmbank/networkmodule/model/PBNetworkDataModel;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "Landroid/content/Context;", "context", "", "screenName", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$NewBankAccStatusListener;", "newBankAccStatusListener", "getBankAccStatus", "(Landroid/content/Context;Ljava/lang/String;Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$NewBankAccStatusListener;)V", "Landroid/app/Activity;", "activity", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$PasscodeStatusListener;", "passcodeStatusListener", "getPasscodeStatus", "(Landroid/app/Activity;Ljava/lang/String;Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$PasscodeStatusListener;)V", "logoutAndNavigateToLogoutScreen", "(Landroid/app/Activity;Ljava/lang/String;)V", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$MY3jR;", "mListener", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$MY3jR;", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$AAnYcst;", "mListenerWithAcc", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$AAnYcst;", "isaAccountNumber", "Ljava/lang/String;", "Companion", "MY3jR", "AAnYcst", "NewBankAccStatusListener", "PasscodeStatusListener", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankAccountStatusManager implements EzDLb, G8.AAnYcst {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile BankAccountStatusManager mInstance;
    private String isaAccountNumber;
    private MY3jR mListener;
    private AAnYcst mListenerWithAcc;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager;", "instance", "getInstance", "()Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager;", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BankAccountStatusManager getInstance() {
            if (BankAccountStatusManager.mInstance == null) {
                BankAccountStatusManager.mInstance = new BankAccountStatusManager(null);
            }
            return BankAccountStatusManager.mInstance;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements EzDLb {
        public final /* synthetic */ NewBankAccStatusListener njNibPNp;

        public LNd998w(NewBankAccStatusListener newBankAccStatusListener) {
            this.njNibPNp = newBankAccStatusListener;
        }

        @Override // G8.EzDLb
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onAccStatusFailure(pBNetworkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements G8.AAnYcst {
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ PasscodeStatusListener vo5p9AUA;

        public N1vNRFSd(Activity activity, PasscodeStatusListener passcodeStatusListener) {
            this.njNibPNp = activity;
            this.vo5p9AUA = passcodeStatusListener;
        }

        @Override // G8.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof K0)) {
                PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                pBNetworkCustomError.setAlertMessage(this.njNibPNp.getString(YcaGN.some_went_wrong));
                this.vo5p9AUA.onPasscodeStatusFailure(PasscodeSetStatus.PASSCODE_SET_UNKNOWN, pBNetworkCustomError);
                return;
            }
            K0 k10 = response != null ? (K0) response : null;
            Integer numValueOf = k10 != null ? Integer.valueOf(k10.getResponseCode()) : null;
            if (numValueOf != null && numValueOf.intValue() == 1100) {
                BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
                Activity activity = this.njNibPNp;
                PasscodeSetStatus passcodeSetStatus = PasscodeSetStatus.PASSCODE_SET;
                bankSharedPrefs.set2FAPasscodeStatus(activity, passcodeSetStatus.getPasscodeStatus());
                this.vo5p9AUA.onPasscodeStatusReceive(passcodeSetStatus, true);
                return;
            }
            if (numValueOf != null && numValueOf.intValue() == 1101) {
                BankSharedPrefs bankSharedPrefs2 = BankSharedPrefs.INSTANCE;
                Activity activity2 = this.njNibPNp;
                PasscodeSetStatus passcodeSetStatus2 = PasscodeSetStatus.PASSCODE_NOT_SET;
                bankSharedPrefs2.set2FAPasscodeStatus(activity2, passcodeSetStatus2.getPasscodeStatus());
                this.vo5p9AUA.onPasscodeStatusReceive(passcodeSetStatus2, false);
                return;
            }
            PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
            if (TextUtils.isEmpty(k10 != null ? k10.getMessage() : null)) {
                pBNetworkCustomError2.setAlertMessage(this.njNibPNp.getString(YcaGN.some_went_wrong));
            } else {
                pBNetworkCustomError2.setAlertMessage(k10 != null ? k10.getMessage() : null);
            }
            this.vo5p9AUA.onPasscodeStatusFailure(PasscodeSetStatus.PASSCODE_SET_UNKNOWN, pBNetworkCustomError2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$NewBankAccStatusListener;", "", "onAccStatusSuccess", "", "accStatus", "", "isBankAccountIssued", "", "accType", "onAccStatusFailure", "networkCustomError", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", "networkNotAvailable", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface NewBankAccStatusListener {
        void networkNotAvailable();

        void onAccStatusFailure(PBNetworkCustomError networkCustomError);

        void onAccStatusSuccess(String accStatus, boolean isBankAccountIssued, String accType);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\r"}, d2 = {"Lcom/paytmbank/payments/bank/utils/BankAccountStatusManager$PasscodeStatusListener;", "", "onPasscodeStatusReceive", "", "passcodeStatus", "Lcom/paytmbank/paymentsBank/twofa/PasscodeSetStatus;", "isPasscodeSet", "", "onPasscodeStatusFailure", "networkCustomError", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", "networkNotAvailable", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PasscodeStatusListener {
        void networkNotAvailable();

        void onPasscodeStatusFailure(PasscodeSetStatus passcodeStatus, PBNetworkCustomError networkCustomError);

        void onPasscodeStatusReceive(PasscodeSetStatus passcodeStatus, boolean isPasscodeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements G8.AAnYcst {
        public final /* synthetic */ NewBankAccStatusListener njNibPNp;

        public RFQ3AA8(NewBankAccStatusListener newBankAccStatusListener) {
            this.njNibPNp = newBankAccStatusListener;
        }

        @Override // G8.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel response) {
            Context applicationContext;
            Context applicationContext2;
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof BankStatusModel)) {
                this.njNibPNp.onAccStatusFailure(null);
                return;
            }
            BankStatusModel bankStatusModel = response != null ? (BankStatusModel) response : null;
            if (bankStatusModel == null || !TextUtils.isEmpty(bankStatusModel.getErrorMessage()) || !TextUtils.isEmpty(bankStatusModel.getErrorCode())) {
                this.njNibPNp.onAccStatusFailure(null);
                return;
            }
            if (StringsKt.equals$default(bankStatusModel.getAccountStatus(), "ISSUED", false, 2, null) && (applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext()) != null) {
                BankSharedPrefs.INSTANCE.setBankAccStatus(applicationContext2, CPitRVD.ISSUED.b());
            }
            String accountType = bankStatusModel.getAccountType();
            if (accountType != null && accountType.length() != 0 && (applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext()) != null) {
                BankSharedPrefs.INSTANCE.setBankTypeOnly(applicationContext, bankStatusModel.getAccountType());
            }
            this.njNibPNp.onAccStatusSuccess(bankStatusModel.getAccountStatus(), StringsKt.equals$default(bankStatusModel.getAccountStatus(), "ISSUED", false, 2, null), bankStatusModel.getAccountType());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bv3FS f1910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Activity f1912d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Bv3FS bv3FS, String str, Activity activity, Continuation continuation) {
            super(2, continuation);
            this.f1910b = bv3FS;
            this.f1911c = str;
            this.f1912d = activity;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new W7Cnq5(this.f1910b, this.f1911c, this.f1912d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1909a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = this.f1910b;
                String str = this.f1911c;
                this.f1909a = 1;
                obj = bv3FS.eszJ2B0a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            aedbszp.MY3jR.aXYSYCVY(this.f1912d).zDWsfFRp(new Intent(PaymentBankConstants.TEMP_LOGOUT));
            C7hy1o.eszJ2B0a = false;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements EzDLb {
        public final /* synthetic */ PasscodeStatusListener njNibPNp;

        public XbU7b(PasscodeStatusListener passcodeStatusListener) {
            this.njNibPNp = passcodeStatusListener;
        }

        @Override // G8.EzDLb
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onPasscodeStatusFailure(PasscodeSetStatus.PASSCODE_SET_UNKNOWN, pBNetworkCustomError);
        }
    }

    public /* synthetic */ BankAccountStatusManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void getBankAccStatus(Context context, String screenName, NewBankAccStatusListener newBankAccStatusListener) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(newBankAccStatusListener, "newBankAccStatusListener");
        if (context == null) {
            newBankAccStatusListener.onAccStatusFailure(null);
            return;
        }
        BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
        if (bankSharedPrefs.isBankAccountIssued(context)) {
            newBankAccStatusListener.onAccStatusSuccess("ISSUED", true, bankSharedPrefs.getBankTypeOnly(context));
            return;
        }
        HashMap map = new HashMap();
        map.put("screen_name", screenName);
        IGWlX iGWlXEszJ2B0a = GJpNs6.eszJ2B0a.eszJ2B0a(context, new RFQ3AA8(newBankAccStatusListener), new LNd998w(newBankAccStatusListener), PBCommonNetworkCall.VerticalId.PB_CASA, PBCommonNetworkCall.UserFacing.SILENT, map);
        if (Lx1jI.eGN7m5(context)) {
            RkdvoZ.eszJ2B0a(context.getApplicationContext()).aXYSYCVY(iGWlXEszJ2B0a);
        } else {
            newBankAccStatusListener.networkNotAvailable();
        }
    }

    public final void getPasscodeStatus(Activity activity, String screenName, PasscodeStatusListener passcodeStatusListener) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(passcodeStatusListener, "passcodeStatusListener");
        if (activity == null) {
            return;
        }
        String str = BankSharedPrefs.INSTANCE.get2FAPasscodeStatus(activity, PasscodeSetStatus.PASSCODE_SET_UNKNOWN.getPasscodeStatus());
        if (str != null && str.length() != 0) {
            PasscodeSetStatus passcodeSetStatus = PasscodeSetStatus.PASSCODE_SET;
            if (Intrinsics.areEqual(str, passcodeSetStatus.getPasscodeStatus())) {
                passcodeStatusListener.onPasscodeStatusReceive(passcodeSetStatus, true);
                return;
            }
        }
        IGWlX iGWlXEszJ2B0a = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a.eszJ2B0a(activity, new N1vNRFSd(activity, passcodeStatusListener), new XbU7b(passcodeStatusListener), PBCommonNetworkCall.VerticalId.PB_CASA, PBCommonNetworkCall.UserFacing.USER_FACING, screenName, (64 & 64) != 0 ? SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH : null);
        if (Lx1jI.eGN7m5(activity)) {
            RkdvoZ.eszJ2B0a(activity.getApplicationContext()).aXYSYCVY(iGWlXEszJ2B0a);
        } else {
            passcodeStatusListener.networkNotAvailable();
        }
    }

    public final void logoutAndNavigateToLogoutScreen(Activity activity, String screenName) {
        Application application;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        new HashMap().put("screen_name", screenName);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, null, null, new W7Cnq5(Bv3FS.eLbhX59K.aXYSYCVY(JQAVH.aXYSYCVY.eszJ2B0a(application), com.paytmbank.paymentsBank.Lx1jI.aXYSYCVY.eszJ2B0a(application)), screenName, activity, null), 3, null);
        PaymentsBankHelper.getImplListener().navigateToLogoutScreen(activity);
    }

    private BankAccountStatusManager() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // G8.AAnYcst
    public void onResponse(PBNetworkDataModel response) {
        String strB;
        if (response instanceof IMpOqqn) {
            IMpOqqn iMpOqqn = (IMpOqqn) response;
            CPitRVD cPitRVD = CPitRVD.DEFAULT;
            if (TextUtils.isEmpty(iMpOqqn.b()) || (strB = iMpOqqn.b()) == null) {
                return;
            }
            switch (strB.hashCode()) {
                case -2125830485:
                    if (strB.equals("ISSUED")) {
                        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext);
                        BankSharedPrefs.setBankAccStatusIssued(applicationContext);
                        this.isaAccountNumber = iMpOqqn.a();
                        return;
                    }
                    return;
                case -1757359925:
                    if (!strB.equals("INITIATED")) {
                        return;
                    }
                    Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext2);
                    BankSharedPrefs.setBankAccStatusProcessing(applicationContext2);
                    return;
                case -604548089:
                    if (!strB.equals("IN_PROGRESS")) {
                        return;
                    }
                    Context applicationContext3 = PaymentsBankHelper.getImplListener().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext3);
                    BankSharedPrefs.setBankAccStatusProcessing(applicationContext3);
                    return;
                case -287297839:
                    if (!strB.equals("NOT_APPLIED")) {
                        return;
                    }
                    break;
                case 2332508:
                    if (!strB.equals("LEAD")) {
                        return;
                    }
                    break;
                case 35394935:
                    if (!strB.equals("PENDING")) {
                        return;
                    }
                    Context applicationContext4 = PaymentsBankHelper.getImplListener().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext4);
                    BankSharedPrefs.setBankAccStatusProcessing(applicationContext4);
                    return;
                case 2066319421:
                    if (!strB.equals("FAILED")) {
                        return;
                    }
                    Context applicationContext5 = PaymentsBankHelper.getImplListener().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext5);
                    BankSharedPrefs.setBankAccStatusProcessing(applicationContext5);
                    return;
                default:
                    return;
            }
            Context applicationContext6 = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext6);
            BankSharedPrefs.setBankAccStatusNotApplied(applicationContext6);
        }
    }

    @Override // G8.EzDLb
    public void onErrorResponse(int status, PBNetworkDataModel model, PBNetworkCustomError error) {
    }
}
