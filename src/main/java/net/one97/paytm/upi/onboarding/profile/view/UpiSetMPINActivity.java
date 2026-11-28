package net.one97.paytm.upi.onboarding.profile.view;

import Hj.AXWzg4r;
import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.setmpin.usecases.UpiPluginChangePinUseCase;
import net.one97.paytm.pluginupi.setmpin.view.UpiPluginSetMPINDebitCardActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.onboarding.profile.setpin.view.SetPinOptionActivity;
import net.one97.paytm.upi.onboarding.profile.viewmodel.UpiSetMPINViewModel;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;
import p746yj.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010'R\u0016\u00108\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010'R\u0016\u0010;\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:¨\u0006@"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/view/UpiSetMPINActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "unpHX", "c7YX1WU9", "qLTwSRg", "nhkrxQ", "", "showLoader", "vzUOf", "(Z)V", "xnFvJEz", "Ljava/lang/Class;", "targetClass", "rNBr2J6", "(Ljava/lang/Class;)V", "", "pspName", "forceDeviceBinding", "jac3rpKK", "(Ljava/lang/String;Z)V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "upiDetails", "vo5p9AUA", "Ljava/lang/String;", "selectedAccRefID", "Lnet/one97/paytm/upi/databinding/W7Cnq5;", "gmzPK", "Lnet/one97/paytm/upi/databinding/W7Cnq5;", "ytgMq", "()Lnet/one97/paytm/upi/databinding/W7Cnq5;", "tEbMphw", "(Lnet/one97/paytm/upi/databinding/W7Cnq5;)V", "binding", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiSetMPINViewModel;", "zYD7SXW6", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiSetMPINViewModel;", "setMPINViewModel", "xINpNt2d", "sourceScreenName", "fdmP9GD", "flowName", "vskcqLTQ", "Z", "openForChangePin", "pz7TsV", "isFromMerchantSDK", "dNE3s", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetMPINActivity extends PaytmActivity {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.W7Cnq5 binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ItX6BnZf upiDetails;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isFromMerchantSDK;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String selectedAccRefID;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean openForChangePin;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public UpiSetMPINViewModel setMPINViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String sourceScreenName = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ UpiSetMPINActivity njNibPNp;

            public MY3jR(UpiSetMPINActivity upiSetMPINActivity) {
                this.njNibPNp = upiSetMPINActivity;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(UpiSetMPINViewModel.MY3jR mY3jR, Continuation continuation) {
                UpiBankPspDetail pspLinkedAccount;
                String pspName;
                if (!Intrinsics.areEqual(mY3jR, UpiSetMPINViewModel.MY3jR.LNd998w.eszJ2B0a)) {
                    if (Intrinsics.areEqual(mY3jR, UpiSetMPINViewModel.MY3jR.N1vNRFSd.eszJ2B0a)) {
                        this.njNibPNp.vzUOf(true);
                    } else if (Intrinsics.areEqual(mY3jR, UpiSetMPINViewModel.MY3jR.XbU7b.eszJ2B0a)) {
                        this.njNibPNp.vzUOf(false);
                        this.njNibPNp.setResult(-1);
                        this.njNibPNp.finish();
                    } else if (mY3jR instanceof UpiSetMPINViewModel.MY3jR.RFQ3AA8) {
                        this.njNibPNp.vzUOf(false);
                        String message = ((UpiSetMPINViewModel.MY3jR.RFQ3AA8) mY3jR).eszJ2B0a().getMessage();
                        if (message == null) {
                            message = "";
                        }
                        O0DWnU.eszJ2B0a("ChangePinTag", message);
                        this.njNibPNp.setResult(0);
                        this.njNibPNp.finish();
                    } else {
                        ItX6BnZf itX6BnZf = null;
                        if (Intrinsics.areEqual(mY3jR, UpiSetMPINViewModel.MY3jR.AAnYcst.eszJ2B0a)) {
                            this.njNibPNp.vzUOf(false);
                            O0DWnU.eszJ2B0a("ChangePinTag", "Deb Error");
                            ZTkvew3.rrOpSI();
                            ItX6BnZf itX6BnZf2 = this.njNibPNp.upiDetails;
                            if (itX6BnZf2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                            } else {
                                itX6BnZf = itX6BnZf2;
                            }
                            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
                            if (selectedBankAccount != null && (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) != null && (pspName = pspLinkedAccount.getPspName()) != null) {
                                this.njNibPNp.jac3rpKK(pspName, true);
                            }
                        } else if (Intrinsics.areEqual(mY3jR, UpiSetMPINViewModel.MY3jR.C2060MY3jR.eszJ2B0a)) {
                            this.njNibPNp.vzUOf(false);
                            O0DWnU.eszJ2B0a("ChangePinTag", "AuthenticationError");
                            ExtensionsKt.rjljd6i(this.njNibPNp, null, false, true, 12);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpiSetMPINActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiSetMPINViewModel upiSetMPINViewModel = UpiSetMPINActivity.this.setMPINViewModel;
                if (upiSetMPINViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPINViewModel");
                    upiSetMPINViewModel = null;
                }
                CWlPQz9u cWlPQz9uMdZSo = upiSetMPINViewModel.getChangePinState();
                MY3jR mY3jR = new MY3jR(UpiSetMPINActivity.this);
                this.label = 1;
                if (cWlPQz9uMdZSo.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Zj.RFQ3AA8 {
        public LNd998w() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            UpiSetMPINActivity.this.vzUOf(false);
            O0DWnU.eszJ2B0a("DEB_ERROR", String.valueOf(debError));
            UpiSetMPINActivity.this.finish();
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            UpiSetMPINActivity.this.xnFvJEz();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.view.UpiSetMPINActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void zDWsfFRp(Companion companion, Activity activity, String str, int i10, boolean z10, boolean z11, String str2, String str3, boolean z12, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                str2 = "";
            }
            if ((i11 & 64) != 0) {
                str3 = "";
            }
            if ((i11 & 128) != 0) {
                z12 = false;
            }
            companion.aXYSYCVY(activity, str, i10, z10, z11, str2, str3, z12);
        }

        public final void eLbhX59K(Fragment fragment, String accRefId, int i10, boolean z10, boolean z11, String screenName, String flowName, boolean z12) {
            Intrinsics.checkNotNullParameter(accRefId, "accRefId");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intent intent = new Intent(fragment != null ? fragment.getContext() : null, (Class<?>) UpiSetMPINActivity.class);
            intent.putExtra("extra_screenName", screenName);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, flowName);
            intent.putExtra("selected_acc_ref_id", accRefId);
            intent.putExtra("forgot_mpin", z10);
            intent.putExtra("came_from_incorrect_mpin_dialog", z11);
            intent.putExtra("change_mpin", z12);
            if (fragment != null) {
                fragment.startActivityForResult(intent, i10);
            }
        }

        public final void eszJ2B0a(Activity activity, String accRefId, int i10, boolean z10, boolean z11, String screenName, String flowName) {
            Intrinsics.checkNotNullParameter(accRefId, "accRefId");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            zDWsfFRp(this, activity, accRefId, i10, z10, z11, screenName, flowName, false, 128, null);
        }

        public Companion() {
        }

        public final void aXYSYCVY(Activity activity, String accRefId, int i10, boolean z10, boolean z11, String screenName, String str, boolean z12) {
            Intrinsics.checkNotNullParameter(accRefId, "accRefId");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(str, LwAUqfUpxBRxY.RkfoyQhEmUjAbq);
            Intent intent = new Intent(activity, (Class<?>) UpiSetMPINActivity.class);
            intent.putExtra("extra_screenName", screenName);
            intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str);
            intent.putExtra("selected_acc_ref_id", accRefId);
            intent.putExtra("forgot_mpin", z10);
            intent.putExtra("came_from_incorrect_mpin_dialog", z11);
            intent.putExtra("change_mpin", z12);
            if (activity != null) {
                activity.startActivityForResult(intent, i10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ UpiSetMPINActivity njNibPNp;

            public MY3jR(UpiSetMPINActivity upiSetMPINActivity) {
                this.njNibPNp = upiSetMPINActivity;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(UpiSetMPINViewModel.AAnYcst aAnYcst, Continuation continuation) {
                if (Intrinsics.areEqual(aAnYcst, UpiSetMPINViewModel.AAnYcst.RFQ3AA8.eszJ2B0a)) {
                    this.njNibPNp.vzUOf(true);
                } else if (aAnYcst instanceof UpiSetMPINViewModel.AAnYcst.MY3jR) {
                    this.njNibPNp.vzUOf(false);
                    try {
                        this.njNibPNp.upiDetails = UpiUtilsKT.eszJ2B0a.pXVfQS(((UpiSetMPINViewModel.AAnYcst.MY3jR) aAnYcst).eszJ2B0a(), ((UpiSetMPINViewModel.AAnYcst.MY3jR) aAnYcst).aXYSYCVY(), Boxing.boxBoolean(this.njNibPNp.isFromMerchantSDK));
                        this.njNibPNp.c7YX1WU9();
                    } catch (Exception unused) {
                        this.njNibPNp.rNBr2J6(UpiPluginSetMPINDebitCardActivity.class);
                    }
                } else {
                    if (!(aAnYcst instanceof UpiSetMPINViewModel.AAnYcst.C2059AAnYcst)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.njNibPNp.vzUOf(false);
                    O0DWnU.eszJ2B0a("UPI_PROFILE", String.valueOf(((UpiSetMPINViewModel.AAnYcst.C2059AAnYcst) aAnYcst).eszJ2B0a().getMessage()));
                    this.njNibPNp.finish();
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpiSetMPINActivity.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiSetMPINViewModel upiSetMPINViewModel = UpiSetMPINActivity.this.setMPINViewModel;
                if (upiSetMPINViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPINViewModel");
                    upiSetMPINViewModel = null;
                }
                CWlPQz9u cWlPQz9uPRC4y = upiSetMPINViewModel.getFetchBankDetails();
                MY3jR mY3jR = new MY3jR(UpiSetMPINActivity.this);
                this.label = 1;
                if (cWlPQz9uPRC4y.collect(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void nhkrxQ() {
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        this.sourceScreenName = upiUtilsKT.htsFy(getIntent(), "extra_screenName", "set_mpin_screen");
        String strHtsFy = upiUtilsKT.htsFy(getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "reset_pin");
        this.flowName = strHtsFy;
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiSetMPINActivity#[screenName= " + this.sourceScreenName + ", flowName= " + strHtsFy + "]");
    }

    public static final void sRtu3PUY(UpiSetMPINActivity upiSetMPINActivity) {
        upiSetMPINActivity.finish();
    }

    public static final void tsE7SX(Activity activity, String str, int i10, boolean z10, boolean z11, String str2, String str3) {
        INSTANCE.eszJ2B0a(activity, str, i10, z10, z11, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    public final void c7YX1WU9() {
        String bank;
        boolean z10;
        UpiBankPspDetail pspLinkedAccount;
        Intent intent = getIntent();
        ItX6BnZf itX6BnZf = this.upiDetails;
        ItX6BnZf itX6BnZf2 = null;
        if (itX6BnZf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
            itX6BnZf = null;
        }
        intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, itX6BnZf);
        this.openForChangePin = getIntent().getBooleanExtra("change_mpin", false);
        ItX6BnZf itX6BnZf3 = this.upiDetails;
        if (itX6BnZf3 != null) {
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                itX6BnZf3 = null;
            }
            if (itX6BnZf3.getSelectedBankAccount() != null) {
                ItX6BnZf itX6BnZf4 = this.upiDetails;
                if (itX6BnZf4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                    itX6BnZf4 = null;
                }
                UpiSinglePspBankAccount selectedBankAccount = itX6BnZf4.getSelectedBankAccount();
                bank = selectedBankAccount != null ? selectedBankAccount.getBank() : null;
            } else {
                bank = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            if (bank != null) {
                AfGFIA.eszJ2B0a.rjljd6i(bank);
            }
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            ItX6BnZf itX6BnZf5 = this.upiDetails;
            if (itX6BnZf5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                itX6BnZf5 = null;
            }
            if (itX6BnZf5.getSelectedBankAccount() == null) {
                z10 = false;
            } else {
                ItX6BnZf itX6BnZf6 = this.upiDetails;
                if (itX6BnZf6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                } else {
                    itX6BnZf2 = itX6BnZf6;
                }
                UpiSinglePspBankAccount selectedBankAccount2 = itX6BnZf2.getSelectedBankAccount();
                if (selectedBankAccount2 == null || (pspLinkedAccount = selectedBankAccount2.getPspLinkedAccount()) == null || !pspLinkedAccount.isMpinSet()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            afGFIA.oZ7qYn(z10);
        }
        AfGFIA.eszJ2B0a.dUI84(getIntent().getIntExtra("source", -1) == AXWzg4r.RFQ3AA8.AUTH_UPI_ONBOARDING.getVal());
        nhkrxQ();
        xnFvJEz();
    }

    public final void jac3rpKK(String pspName, boolean forceDeviceBinding) {
        Zj.LNd998w.zDWsfFRp(this, new LNd998w(), false, forceDeviceBinding, this.flowName, this.sourceScreenName, "", "", pspName, null, null, 1536, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            switch (requestCode) {
                case 10:
                    xnFvJEz();
                    break;
                case 11:
                    setResult(-1, data);
                    finish();
                    break;
                case 12:
                    xnFvJEz();
                    break;
            }
            return;
        }
        if (StringsKt.equals(data != null ? data.getStringExtra("REDIRECT") : null, CJRQRScanResultModel.KEY_ORIGIN, true)) {
            setResult(0, data);
            finish();
        } else if (!this.openForChangePin) {
            finish();
        } else {
            setResult(0, data);
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        tEbMphw(net.one97.paytm.upi.databinding.W7Cnq5.eLbhX59K(getLayoutInflater()));
        setContentView(ytgMq().getRoot());
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        ZTkvew3.gbFHS2(getResources().getColor(net.one97.paytm.upi.HicDZW.white), this);
        net.one97.paytm.pluginupi.common.repository.HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(this);
        String str = null;
        p539rk.W7Cnq5 w7Cnq5AXYSYCVY = Vj.MY3jR.aXYSYCVY(this, null);
        Intrinsics.checkNotNull(w7Cnq5AXYSYCVY);
        Intrinsics.checkNotNull(hicDZWOZ7qYn);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdZDWsfFRp = Vj.MY3jR.zDWsfFRp(this, null);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdZDWsfFRp, "providePluginCommonRepository(...)");
        UpiPluginChangePinUseCase upiPluginChangePinUseCase = new UpiPluginChangePinUseCase(this, w7Cnq5AXYSYCVY, hicDZWOZ7qYn, "", n1vNRFSdZDWsfFRp);
        Bundle extras = getIntent().getExtras();
        this.isFromMerchantSDK = extras != null && extras.getBoolean("is_from_merchant_sdk", false);
        this.setMPINViewModel = (UpiSetMPINViewModel) new KpPYc30(this, new net.one97.paytm.upi.onboarding.profile.viewmodel.MY3jR(upiPluginChangePinUseCase)).eszJ2B0a(UpiSetMPINViewModel.class);
        unpHX();
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null && extras2.containsKey(AXWzg4r.ivfTYNl)) {
            Bundle extras3 = getIntent().getExtras();
            if ((extras3 != null ? extras3.getString(AXWzg4r.ivfTYNl) : null) != null) {
                Bundle extras4 = getIntent().getExtras();
                this.selectedAccRefID = String.valueOf(extras4 != null ? extras4.getString(AXWzg4r.ivfTYNl, "") : null);
                UpiSetMPINViewModel upiSetMPINViewModel = this.setMPINViewModel;
                if (upiSetMPINViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPINViewModel");
                    upiSetMPINViewModel = null;
                }
                String str2 = this.selectedAccRefID;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedAccRefID");
                } else {
                    str = str2;
                }
                upiSetMPINViewModel.vY04b(str);
                return;
            }
        }
        Toast.makeText(this, getString(Gyx10a.something_went_wrong), 0).show();
        finish();
    }

    public final void qLTwSRg() {
        UpiBankPspDetail pspLinkedAccount;
        UpiBankPspDetail pspLinkedAccount2;
        if (this.upiDetails == null) {
            Toast.makeText(this, getString(Gyx10a.something_went_wrong), 0).show();
            finish();
            return;
        }
        ItX6BnZf itX6BnZf = null;
        if (UpiGTMLoader.pv6OM().uGNMI().booleanValue()) {
            ItX6BnZf itX6BnZf2 = this.upiDetails;
            if (itX6BnZf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                itX6BnZf2 = null;
            }
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf2.getSelectedBankAccount();
            if ((selectedBankAccount == null || (pspLinkedAccount2 = selectedBankAccount.getPspLinkedAccount()) == null) ? false : Intrinsics.areEqual(pspLinkedAccount2.isAOTPSupportedOnBank(), Boolean.TRUE)) {
                rNBr2J6(SetPinOptionActivity.class);
                return;
            }
        }
        if (UpiGTMLoader.pv6OM().akPTh9t().booleanValue()) {
            ItX6BnZf itX6BnZf3 = this.upiDetails;
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                itX6BnZf3 = null;
            }
            UpiSinglePspBankAccount selectedBankAccount2 = itX6BnZf3.getSelectedBankAccount();
            if ((selectedBankAccount2 == null || (pspLinkedAccount = selectedBankAccount2.getPspLinkedAccount()) == null) ? false : Intrinsics.areEqual(pspLinkedAccount.isAOTPSupportedOnBank(), Boolean.FALSE)) {
                ItX6BnZf itX6BnZf4 = this.upiDetails;
                if (itX6BnZf4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                } else {
                    itX6BnZf = itX6BnZf4;
                }
                UpiSinglePspBankAccount selectedBankAccount3 = itX6BnZf.getSelectedBankAccount();
                if (selectedBankAccount3 != null ? Intrinsics.areEqual(selectedBankAccount3.getSetMpinViaDebit(), Boolean.FALSE) : false) {
                    rNBr2J6(SetPinOptionActivity.class);
                    return;
                }
            }
        }
        rNBr2J6(UpiPluginSetMPINDebitCardActivity.class);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public final void rNBr2J6(Class targetClass) {
        String str;
        String str2;
        UpiSetMPINActivity upiSetMPINActivity;
        UpiBankPspDetail pspLinkedAccount;
        ItX6BnZf itX6BnZf = this.upiDetails;
        if (itX6BnZf == null) {
            str = "/upi_mpin_set_flow_invocation_loader_screen";
            str2 = "upi_mpin_set_flow_invocation_loader_screen_opened";
        } else {
            if (itX6BnZf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                itX6BnZf = null;
            }
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            if (selectedBankAccount == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || !pspLinkedAccount.isMpinSet()) {
                str = "/upi_mpin_set_flow_invocation_loader_screen";
                str2 = "upi_mpin_set_flow_invocation_loader_screen_opened";
            } else {
                str = "/upi_mpin_reset_flow_invocation_loader_screen";
                str2 = "upi_mpin_reset_flow_invocation_loader_screen_opened";
            }
        }
        String str3 = str;
        String str4 = str2;
        if (Intrinsics.areEqual(targetClass, SetPinOptionActivity.class)) {
            upiSetMPINActivity = this;
            AfGFIA.zDWsfFRp(AfGFIA.eszJ2B0a, upiSetMPINActivity, str4, "is_aotp_supported_true", null, str3, 8, null);
        } else {
            upiSetMPINActivity = this;
            AfGFIA.zDWsfFRp(AfGFIA.eszJ2B0a, upiSetMPINActivity, str4, "is_aotp_supported_false", null, str3, 8, null);
        }
        vzUOf(false);
        Intent intent = new Intent(this, (Class<?>) targetClass);
        getIntent().putExtra("extra_screenName", upiSetMPINActivity.sourceScreenName);
        getIntent().putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, upiSetMPINActivity.flowName);
        intent.putExtras(getIntent());
        startActivityForResult(intent, 11);
    }

    public final void tEbMphw(net.one97.paytm.upi.databinding.W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<set-?>");
        this.binding = w7Cnq5;
    }

    public final void unpHX() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    public final void vzUOf(boolean showLoader) {
        if (showLoader) {
            net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(ytgMq().vo5p9AUA);
        } else {
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(ytgMq().vo5p9AUA);
        }
    }

    public final void xnFvJEz() {
        UpiBankPspDetail pspLinkedAccount;
        String pspName;
        UpiBankPspDetail pspLinkedAccount2;
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this)) {
            net.one97.paytm.pluginupi.common.utils.IMpOqqn.qLLw0g(this, getString(Gyx10a.no_connection), getString(Gyx10a.no_internet_new_message), false, "OK", new net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR() { // from class: net.one97.paytm.upi.onboarding.profile.view.Bv3FS
                @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
                public final void onDialogDismissed() {
                    UpiSetMPINActivity.sRtu3PUY(this.eszJ2B0a);
                }
            });
            return;
        }
        vzUOf(true);
        UpiSetMPINViewModel upiSetMPINViewModel = this.setMPINViewModel;
        ItX6BnZf itX6BnZf = null;
        if (upiSetMPINViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setMPINViewModel");
            upiSetMPINViewModel = null;
        }
        ItX6BnZf itX6BnZf2 = this.upiDetails;
        if (itX6BnZf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
            itX6BnZf2 = null;
        }
        if (!upiSetMPINViewModel.vZ7b2(itX6BnZf2.getSelectedBankAccount(), this.flowName, this.sourceScreenName)) {
            ItX6BnZf itX6BnZf3 = this.upiDetails;
            if (itX6BnZf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
            } else {
                itX6BnZf = itX6BnZf3;
            }
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            if (selectedBankAccount == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                return;
            }
            jac3rpKK(pspName, false);
            return;
        }
        if (this.openForChangePin && this.selectedAccRefID != null) {
            ItX6BnZf itX6BnZf4 = this.upiDetails;
            if (itX6BnZf4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                itX6BnZf4 = null;
            }
            UpiSinglePspBankAccount selectedBankAccount2 = itX6BnZf4.getSelectedBankAccount();
            if (selectedBankAccount2 != null && (pspLinkedAccount2 = selectedBankAccount2.getPspLinkedAccount()) != null && pspLinkedAccount2.isMpinSet()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
                UpiSetMPINViewModel upiSetMPINViewModel2 = this.setMPINViewModel;
                if (upiSetMPINViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMPINViewModel");
                    upiSetMPINViewModel2 = null;
                }
                ItX6BnZf itX6BnZf5 = this.upiDetails;
                if (itX6BnZf5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiDetails");
                } else {
                    itX6BnZf = itX6BnZf5;
                }
                upiSetMPINViewModel2.n40GqHTQ(itX6BnZf);
                return;
            }
        }
        qLTwSRg();
    }

    public final net.one97.paytm.upi.databinding.W7Cnq5 ytgMq() {
        net.one97.paytm.upi.databinding.W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }
}
