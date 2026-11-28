package com.paytmbank.bankmt.moneytransfer;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import com.paytmbank.bankmt.BgOcqi;
import com.paytmbank.bankmt.CWlPQz9u;
import com.paytmbank.bankmt.Gyx10a;
import com.paytmbank.bankmt.KPH7ZX6;
import com.paytmbank.bankmt.NUIvmoc;
import com.paytmbank.bankmt.ROakya;
import com.paytmbank.bankmt.Xad7syi;
import com.paytmbank.bankmt.i;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.y;
import com.paytmbank.bankmt.z;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.di.BankPPSViewModelModule;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J)\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0019\u001a\u00020\u00062\u000e\u0010\u0018\u001a\n\u0018\u00010\u0016j\u0004\u0018\u0001`\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010,R\u001e\u00102\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/BankMoneyTransferEnterAmountActivity;", "Lcom/paytmbank/bankmt/i;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "c", "e", "d", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/bankmt/libalias/MTDeepLinkData;", "deepLinkData", "njNibPNp", "(Lnet/one97/paytm/deeplink/DeepLinkData;)V", "Lcom/paytmbank/bankmt/z;", "deeplinkPaymentModel", "ldrPnFf5", "(Lcom/paytmbank/bankmt/z;)V", "Lcom/paytmbank/bankmt/y;", "model", "nimiGA", "(Lcom/paytmbank/bankmt/y;)V", SDKConstants.PUSH_FROM_INTENT, "vo5p9AUA", "(ILandroid/content/Intent;)V", "kbvYIwF", "b", "Lcom/paytmbank/bankmt/Gyx10a;", "Lcom/paytmbank/bankmt/Gyx10a;", "flowType", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnViewModelBankPPS;", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnViewModelBankPPS;", "viewModel", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "gmzPK", "Lnet/one97/paytm/common/entity/IJRDataModel;", "searchScreenResponse", "Landroidx/fragment/app/Fragment;", "zYD7SXW6", "Landroidx/fragment/app/Fragment;", "currentFragment", "xINpNt2d", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMoneyTransferEnterAmountActivity extends i {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public IJRDataModel searchScreenResponse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Gyx10a flowType;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public BankPPSPostTxnViewModelBankPPS viewModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Fragment currentFragment;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1607a;

        public AAnYcst(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMoneyTransferEnterAmountActivity.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
        
            if (r6.startProcessingThemeJsonDownload(r5) == r0) goto L32;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.f1607a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L82
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L61
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L44
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils r6 = com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils.INSTANCE
                com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity r1 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.this
                boolean r6 = r6.areAnimationAndSoundFileExist(r1)
                if (r6 != 0) goto L44
                com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity r6 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.this
                com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS r6 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.z4RQA(r6)
                if (r6 == 0) goto L44
                r5.f1607a = r4
                java.lang.Object r6 = r6.startAnimationFileDownload(r5)
                if (r6 != r0) goto L44
                goto L81
            L44:
                com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils r6 = com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils.INSTANCE
                com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity r1 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.this
                java.lang.String r4 = "https://static.paytmbank.com/MT/animations/pps/pps_success_animation_fast.json"
                boolean r6 = r6.fileExists(r1, r4)
                if (r6 != 0) goto L61
                com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity r6 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.this
                com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS r6 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.z4RQA(r6)
                if (r6 == 0) goto L61
                r5.f1607a = r3
                java.lang.Object r6 = r6.startSuccessAnimationFileDownload(r5)
                if (r6 != r0) goto L61
                goto L81
            L61:
                com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils r6 = com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils.INSTANCE
                com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity r1 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.this
                com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper r3 = com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper.INSTANCE
                java.lang.String r3 = r3.getProcessingBottomThemeUrl()
                boolean r6 = r6.fileExists(r1, r3)
                if (r6 != 0) goto L82
                com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity r6 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.this
                com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS r6 = com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.z4RQA(r6)
                if (r6 == 0) goto L82
                r5.f1607a = r2
                java.lang.Object r6 = r6.startProcessingThemeJsonDownload(r5)
                if (r6 != r0) goto L82
            L81:
                return r0
            L82:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.BankMoneyTransferEnterAmountActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent aXYSYCVY(Context context, int i10, IJRDataModel response, Gyx10a enterAmountFlow) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            Intent intent = new Intent(context, (Class<?>) BankMoneyTransferEnterAmountActivity.class);
            intent.putExtra(Gyx10a.class.getSimpleName(), enterAmountFlow);
            intent.putExtra(IJRDataModel.class.getSimpleName(), response);
            return intent;
        }

        public final Intent eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) BankMoneyTransferEnterAmountActivity.class);
            intent.putExtra(Gyx10a.class.getSimpleName(), Gyx10a.MY3jR.f1203a);
            return intent;
        }

        public Companion() {
        }
    }

    public final void a() {
        if (this.flowType == null) {
            super.onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    public final void b() {
        KPH7ZX6 kph7zx6 = KPH7ZX6.eszJ2B0a;
        int i10 = CWlPQz9u.container;
        Fragment fragment = this.currentFragment;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragment");
            fragment = null;
        }
        kph7zx6.ivfTYNl(i10, fragment, getSupportFragmentManager());
    }

    public final void c() {
        if (getIntent().hasExtra(Gyx10a.class.getSimpleName())) {
            Serializable serializableExtra = getIntent().getSerializableExtra(Gyx10a.class.getSimpleName());
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.paytmbank.bankmt.moneytransfer.model.BankMtEnterAmountFlows");
            Gyx10a gyx10a = (Gyx10a) serializableExtra;
            this.flowType = gyx10a;
            if (gyx10a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flowType");
                gyx10a = null;
            }
            if (gyx10a instanceof Gyx10a.MY3jR) {
                d();
                return;
            }
            if (gyx10a instanceof Gyx10a.AAnYcst) {
                e();
                return;
            }
            BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
            if (bankMTInterfaceEszJ2B0a != null) {
                String localClassName = getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(this, "EAS Landing Activity", localClassName, "flow type mismatch", PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
            }
        }
    }

    public final void d() {
        if (getIntent() == null || !getIntent().hasExtra("EXTRA_DEEP_LINK_DATA") || getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA") == null) {
            return;
        }
        njNibPNp((DeepLinkData) getIntent().getParcelableExtra("EXTRA_DEEP_LINK_DATA"));
    }

    public final void e() {
        Serializable serializableExtra = getIntent().getSerializableExtra(IJRDataModel.class.getSimpleName());
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.common.entity.IJRDataModel");
        IJRDataModel iJRDataModel = (IJRDataModel) serializableExtra;
        this.searchScreenResponse = iJRDataModel;
        if (iJRDataModel != null) {
            nimiGA(ROakya.eszJ2B0a.eszJ2B0a((ContactDetail) iJRDataModel));
        }
    }

    public final void kbvYIwF(int resultCode, Intent intent) {
        List<Fragment> listOG3PNj = getSupportFragmentManager().oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        for (Fragment fragment : listOG3PNj) {
            if (fragment instanceof MY3jR) {
                ((MY3jR) fragment).wfoNLtWI(resultCode, intent);
                return;
            }
        }
    }

    public final void ldrPnFf5(z deeplinkPaymentModel) {
        MY3jR.Companion companion = MY3jR.INSTANCE;
        Gyx10a gyx10a = this.flowType;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
            gyx10a = null;
        }
        this.currentFragment = companion.aXYSYCVY(deeplinkPaymentModel, gyx10a);
        b();
    }

    public final void nimiGA(y model) {
        MY3jR.Companion companion = MY3jR.INSTANCE;
        Gyx10a gyx10a = this.flowType;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
            gyx10a = null;
        }
        this.currentFragment = companion.eszJ2B0a(model, gyx10a, false);
        b();
    }

    public final void njNibPNp(DeepLinkData deepLinkData) {
        String mDeepLinkUrl;
        Uri uri;
        if (deepLinkData != null) {
            try {
                if (!KPH7ZX6.eszJ2B0a.uTIfLNK0(deepLinkData) || (mDeepLinkUrl = deepLinkData.getMDeepLinkUrl()) == null || (uri = Uri.parse(mDeepLinkUrl)) == null) {
                    return;
                }
                ldrPnFf5(new z().oyaOvpOs(uri));
            } catch (Exception e10) {
                BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
                if (bankMTInterfaceEszJ2B0a != null) {
                    String localClassName = getLocalClassName();
                    Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
                    bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(this, "EAS Landing Activity checkDeeplink", localClassName, String.valueOf(e10.getMessage()), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
                BankPpsExtensions.INSTANCE.printStackTraceIfDebug(e10);
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Objects.toString(data);
        if (requestCode == 104) {
            vo5p9AUA(resultCode, data);
            return;
        }
        if (requestCode != 1701) {
            if (resultCode == -1 && requestCode == 2002) {
                setResult(-1, data);
                finish();
                return;
            }
            return;
        }
        if (resultCode == -1) {
            kbvYIwF(resultCode, data);
            return;
        }
        List<Fragment> listOG3PNj = getSupportFragmentManager().oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        for (Fragment fragment : listOG3PNj) {
            if (fragment instanceof MY3jR) {
                MY3jR mY3jR = (MY3jR) fragment;
                mY3jR.f4bPf();
                MY3jR.yuVF0a(mY3jR, false, 1, null);
                mY3jR.n();
                return;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragment = this.currentFragment;
        if (fragment != null && (fragment instanceof MY3jR) && ((MY3jR) fragment).getIsBackDisabled()) {
            return;
        }
        super.onBackPressed();
        Xad7syi.eszJ2B0a.eszJ2B0a(null);
        try {
            Fragment fragment2 = this.currentFragment;
            if (fragment2 != null) {
                MY3jR mY3jR = fragment2 instanceof MY3jR ? (MY3jR) fragment2 : null;
                if (mY3jR != null) {
                    mY3jR.a();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        a();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
        } catch (Exception unused) {
            finish();
        }
        setContentView(BgOcqi.bank_money_transfer_enter_amount_activity);
        KPH7ZX6.eszJ2B0a.zDWsfFRp(R.color.white, this);
        if (savedInstanceState == null) {
            Xad7syi.eszJ2B0a.eszJ2B0a(null);
            c();
        }
        this.viewModel = (BankPPSPostTxnViewModelBankPPS) new KpPYc30(this, BankPPSViewModelModule.INSTANCE.getBankPPSPostTxnViewModelFactory()).eszJ2B0a(BankPPSPostTxnViewModelBankPPS.class);
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    public final void vo5p9AUA(int resultCode, Intent intent) {
        List listOG3PNj = getSupportFragmentManager().oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        Iterator it2 = listOG3PNj.iterator();
        while (it2.hasNext() && !(((Fragment) it2.next()) instanceof MY3jR)) {
        }
    }
}
