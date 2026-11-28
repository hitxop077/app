package net.one97.paytm.upi.onboarding.profile.adhaar.presentation;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import X7.bmQ.LXsi;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.widget.UpiPluginPasscodeEditText;
import net.one97.paytm.pluginupi.onboarding.view.UpiPluginMblCongratsActivity;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;
import net.one97.paytm.upi.onboarding.profile.adhaar.presentation.viewmodel.UpiSetMPinAadhaarCardViewModel;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonDetails;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 [2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J%\u0010\"\u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\rJ\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\rJ\u0019\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b4\u00102J-\u0010:\u001a\u0004\u0018\u0001092\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u0002092\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\t¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0003R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/Q5YIo;", "Lsd/HicDZW;", "<init>", "()V", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "activityResultLauncher", "", "flowName", "", "s6YWl", "(Lby9d0b1/AAnYcst;Ljava/lang/String;)V", "ot8ywK", "()Ljava/lang/String;", "qxaeMne0", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "aI4k8", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "errorFrom", "uzOFe9", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "", "isAutoHitAPI", "mfomz4e", "(Z)V", "qD9SsQx", "frcMSIWS", "k3ZBqHt3", "", "Lnet/one97/paytm/pluginupi/common/model/Gyx10a;", "credList", "Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;", "aotpSupportDataModel", "hb3ZhO", "(Ljava/util/List;Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;)V", "getFormat", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;", "btmDetails", "loOdI", "(Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;)V", "dismissBottomSheet", "eHSR2Y6h", "m8HD8Uh", "()Z", "gqSXcI", "oUtADv", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initView", "onDestroy", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "Lnet/one97/paytm/upi/databinding/RkdvoZ;", "vo5p9AUA", "Lnet/one97/paytm/upi/databinding/RkdvoZ;", "binding", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/viewmodel/UpiSetMPinAadhaarCardViewModel;", "gmzPK", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/viewmodel/UpiSetMPinAadhaarCardViewModel;", "setPinAadhaarCardViewModel", "zYD7SXW6", "Ljava/util/List;", "formats", "Lnet/one97/paytm/pluginupi/common/utils/QChIE25g;", "xINpNt2d", "Lnet/one97/paytm/pluginupi/common/utils/QChIE25g;", "keyboardVisibilityChecker", "Lnet/one97/paytm/pluginupi/selectbank/data/models/W7Cnq5;", "fdmP9GD", "Lnet/one97/paytm/pluginupi/selectbank/data/models/W7Cnq5;", "upiPluginLogoDisplayInfo", "vskcqLTQ", "Lby9d0b1/AAnYcst;", "launchForGenerateOTPDeB", "pz7TsV", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q5YIo extends p562sd.HicDZW {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UpiSetMPinAadhaarCardViewModel setPinAadhaarCardViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.RkdvoZ binding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst launchForGenerateOTPDeB;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.utils.QChIE25g keyboardVisibilityChecker;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List formats;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Zj.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            Q5YIo.this.requireActivity().setResult(0);
            Q5YIo.this.requireActivity().finish();
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (Q5YIo.this.setPinAadhaarCardViewModel == null) {
                Q5YIo.this.requireActivity().setResult(0);
                Q5YIo.this.requireActivity().finish();
                return;
            }
            UpiSetMPinAadhaarCardViewModel upiSetMPinAadhaarCardViewModel = Q5YIo.this.setPinAadhaarCardViewModel;
            List list = null;
            if (upiSetMPinAadhaarCardViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setPinAadhaarCardViewModel");
                upiSetMPinAadhaarCardViewModel = null;
            }
            Context contextRequireContext = Q5YIo.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = Q5YIo.this.userUpiDetails;
            String strOUtADv = Q5YIo.this.oUtADv();
            List list2 = Q5YIo.this.formats;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("formats");
            } else {
                list = list2;
            }
            upiSetMPinAadhaarCardViewModel.wsnPLH(contextRequireContext, itX6BnZf, strOUtADv, list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Q5YIo njNibPNp;

            public MY3jR(Q5YIo q5YIo) {
                this.njNibPNp = q5YIo;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(UpiSetMPinAadhaarCardViewModel.MY3jR mY3jR, Continuation continuation) {
                if (!Intrinsics.areEqual(mY3jR, UpiSetMPinAadhaarCardViewModel.MY3jR.RFQ3AA8.eszJ2B0a)) {
                    if (Intrinsics.areEqual(mY3jR, UpiSetMPinAadhaarCardViewModel.MY3jR.XbU7b.eszJ2B0a)) {
                        p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
                        Context contextRequireContext = this.njNibPNp.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        p746yj.AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, "verifying_your_aadhaar_loader_popup_opened", null, null, "/verifying_your_aadhaar_loader_popup", 12, null);
                        Q5YIo q5YIo = this.njNibPNp;
                        Yn.SFMiYa sFMiYa = Yn.SFMiYa.eszJ2B0a;
                        Context contextRequireContext2 = q5YIo.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        q5YIo.loOdI(sFMiYa.qLLw0g(contextRequireContext2, ""));
                    } else if (Intrinsics.areEqual(mY3jR, UpiSetMPinAadhaarCardViewModel.MY3jR.W7Cnq5.eszJ2B0a)) {
                        this.njNibPNp.dismissBottomSheet();
                    } else if (Intrinsics.areEqual(mY3jR, UpiSetMPinAadhaarCardViewModel.MY3jR.N1vNRFSd.eszJ2B0a)) {
                        p746yj.AfGFIA afGFIA2 = p746yj.AfGFIA.eszJ2B0a;
                        Context contextRequireContext3 = this.njNibPNp.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                        p746yj.AfGFIA.zDWsfFRp(afGFIA2, contextRequireContext3, "generating_otp_loader_popup_opened", null, null, "/generating_otp_loader_popup", 12, null);
                        Q5YIo q5YIo2 = this.njNibPNp;
                        Yn.SFMiYa sFMiYa2 = Yn.SFMiYa.eszJ2B0a;
                        Context contextRequireContext4 = q5YIo2.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                        q5YIo2.loOdI(sFMiYa2.q1ORKN(contextRequireContext4, ""));
                    } else if (Intrinsics.areEqual(mY3jR, UpiSetMPinAadhaarCardViewModel.MY3jR.C2050MY3jR.eszJ2B0a)) {
                        p746yj.AfGFIA afGFIA3 = p746yj.AfGFIA.eszJ2B0a;
                        Context contextRequireContext5 = this.njNibPNp.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                        p746yj.AfGFIA.zDWsfFRp(afGFIA3, contextRequireContext5, "cl_screen_loaded_in_aotp_flow", null, null, "/cl_screen", 12, null);
                        this.njNibPNp.dismissBottomSheet();
                    } else if (mY3jR instanceof UpiSetMPinAadhaarCardViewModel.MY3jR.AAnYcst) {
                        UpiSetMPinAadhaarCardViewModel.MY3jR.AAnYcst aAnYcst = (UpiSetMPinAadhaarCardViewModel.MY3jR.AAnYcst) mY3jR;
                        if (StringsKt.equals(aAnYcst.eszJ2B0a().getmErrorCode(), "1006", true)) {
                            net.one97.paytm.pluginupi.common.utils.ZTkvew3.rrOpSI();
                            String strQxaeMne0 = this.njNibPNp.qxaeMne0();
                            if (strQxaeMne0.length() == 0) {
                                strQxaeMne0 = "reset_pin";
                            }
                            Q5YIo q5YIo3 = this.njNibPNp;
                            q5YIo3.s6YWl(q5YIo3.launchForGenerateOTPDeB, strQxaeMne0);
                        } else {
                            this.njNibPNp.aI4k8(aAnYcst.eszJ2B0a());
                        }
                    } else if (mY3jR instanceof UpiSetMPinAadhaarCardViewModel.MY3jR.LNd998w) {
                        this.njNibPNp.dismissBottomSheet();
                        UpiSetMPinAadhaarCardViewModel.MY3jR.LNd998w lNd998w = (UpiSetMPinAadhaarCardViewModel.MY3jR.LNd998w) mY3jR;
                        this.njNibPNp.hb3ZhO(lNd998w.aXYSYCVY(), lNd998w.eszJ2B0a());
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q5YIo.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiSetMPinAadhaarCardViewModel upiSetMPinAadhaarCardViewModel = Q5YIo.this.setPinAadhaarCardViewModel;
                if (upiSetMPinAadhaarCardViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setPinAadhaarCardViewModel");
                    upiSetMPinAadhaarCardViewModel = null;
                }
                kotlinx.coroutines.flow.CWlPQz9u aadhaarDataState = upiSetMPinAadhaarCardViewModel.getAadhaarDataState();
                MY3jR mY3jR = new MY3jR(Q5YIo.this);
                this.label = 1;
                if (aadhaarDataState.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Q5YIo$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Q5YIo eszJ2B0a() {
            return new Q5YIo();
        }

        public Companion() {
        }
    }

    public Q5YIo() {
        by9d0b1.AAnYcst aAnYcstRegisterForActivityResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.FsJiNjAN
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                Q5YIo.fqMRXWn(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.launchForGenerateOTPDeB = aAnYcstRegisterForActivityResult;
    }

    public static final Unit aDOYv(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/generate_otp_1st_step_retry_via_GO_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit aNX6Tlo(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/aadhaar_number_mismatch_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit b4SuACK(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", "/generate_otp_2nd_step_retry_via_GO_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final boolean bJbjytx9(Q5YIo q5YIo, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        if (i10 != 67) {
            if (!UpiUtilsKT.eszJ2B0a.iQPti(i10)) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ2 = null;
            }
            Editable text = rkdvoZ2.dNE3s.getText();
            if (text == null || text.length() == 0) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ3;
            }
            Editable text2 = rkdvoZ.dNE3s.getText();
            if (text2 == null) {
                return false;
            }
            text2.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = q5YIo.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        Editable text3 = rkdvoZ4.dNE3s.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (text3.length() != 0) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = q5YIo.binding;
            if (rkdvoZ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ5;
            }
            Editable text4 = rkdvoZ.dNE3s.getText();
            if (text4 == null) {
                return false;
            }
            text4.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = q5YIo.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        rkdvoZ6.pz7TsV.requestFocus();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = q5YIo.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ = rkdvoZ7;
        }
        Editable text5 = rkdvoZ.pz7TsV.getText();
        if (text5 == null) {
            return false;
        }
        text5.clear();
        return false;
    }

    public static final Unit bdisc7a(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/aadhaar_verification_limit_exceeded_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit cAStK(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "retry_clicked", str, null, "/generate_otp_2nd_step_retry_via_RA_error_popup", 8, null);
            q5YIo.mfomz4e(true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit dNJwzjp3(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/generate_otp_2nd_step_terminal_error_popup");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissBottomSheet() {
        Fragment fragmentIQPti = requireActivity().getSupportFragmentManager().iQPti(Yn.VVpVRy.class.getCanonicalName());
        if (fragmentIQPti != null) {
            try {
                requireActivity().getSupportFragmentManager().rtsRj().rtsRj(fragmentIQPti).qLLw0g();
            } catch (Exception unused) {
                Toast.makeText(requireContext(), "Exception came", 0).show();
            }
        }
    }

    public static final boolean dmQvF(Q5YIo q5YIo, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0 || !UpiUtilsKT.eszJ2B0a.iQPti(i10)) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = q5YIo.binding;
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = null;
        if (rkdvoZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ = null;
        }
        Editable text = rkdvoZ.zYD7SXW6.getText();
        if (text == null || text.length() == 0) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
        if (rkdvoZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ2 = rkdvoZ3;
        }
        Editable text2 = rkdvoZ2.zYD7SXW6.getText();
        if (text2 == null) {
            return false;
        }
        text2.clear();
        return false;
    }

    private final void eHSR2Y6h() {
        Object objSupclA;
        try {
            List<UpiPluginLogoDisplayInfo> listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            if (listMHsPVeZ1 == null) {
                listMHsPVeZ1 = null;
            }
            String displayName = Rj.RFQ3AA8.AOTP_DETAILS.getDisplayName();
            if (listMHsPVeZ1 != null) {
                for (UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo : listMHsPVeZ1) {
                    if (Intrinsics.areEqual(upiPluginLogoDisplayInfo.getScreen(), displayName)) {
                        this.upiPluginLogoDisplayInfo = upiPluginLogoDisplayInfo;
                        break;
                    }
                }
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = this.binding;
            if (rkdvoZ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ = null;
            }
            UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo2 = this.upiPluginLogoDisplayInfo;
            if (upiPluginLogoDisplayInfo2 != null) {
                if (upiPluginLogoDisplayInfo2.getEnabled()) {
                    ConstraintLayout root = rkdvoZ.ca3iT.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context = rkdvoZ.ca3iT.vo5p9AUA.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), upiPluginLogoDisplayInfo2.getImageLogoUrl(), null, 2, null);
                    int i10 = net.one97.paytm.upi.Lx1jI.paytm_logo;
                    objSupclA = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), rkdvoZ.ca3iT.vo5p9AUA, null, 2, null);
                } else {
                    ConstraintLayout root2 = rkdvoZ.ca3iT.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                    net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root2);
                    objSupclA = Unit.INSTANCE;
                }
                if (objSupclA != null) {
                    return;
                }
            }
            ConstraintLayout root3 = rkdvoZ.ca3iT.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root3);
            rkdvoZ.ca3iT.vo5p9AUA.setImageResource(net.one97.paytm.upi.Lx1jI.paytm_logo);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final Unit eHqOrL0f(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/generate_otp_2nd_step_terminal_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit eQ6LSz5a(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/generate_otp_2nd_step_retry_via_RA_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit f5ULtAb(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/generate_otp_2nd_step_retry_via_GO_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit fHcjTPEy(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/aadhaar_verification_limit_exceeded_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit fXhhr6w(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/aadhaar_verification_limit_exceeded_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final void fqMRXWn(Q5YIo q5YIo, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1) {
            q5YIo.requireActivity().setResult(0);
            q5YIo.requireActivity().finish();
            return;
        }
        UpiSetMPinAadhaarCardViewModel upiSetMPinAadhaarCardViewModel = q5YIo.setPinAadhaarCardViewModel;
        if (upiSetMPinAadhaarCardViewModel != null) {
            List list = null;
            if (upiSetMPinAadhaarCardViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("setPinAadhaarCardViewModel");
                upiSetMPinAadhaarCardViewModel = null;
            }
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = q5YIo.userUpiDetails;
            String strOUtADv = q5YIo.oUtADv();
            List list2 = q5YIo.formats;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("formats");
            } else {
                list = list2;
            }
            upiSetMPinAadhaarCardViewModel.wsnPLH(contextRequireContext, itX6BnZf, strOUtADv, list);
        }
    }

    private final void frcMSIWS() {
        dismissBottomSheet();
        Intent intent = new Intent();
        if (requireActivity().getIntent().getIntExtra("source", -1) != Hj.AXWzg4r.RFQ3AA8.AUTH_UPI_ONBOARDING.getVal()) {
            intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
            requireActivity().setResult(0, intent);
            requireActivity().finish();
        } else {
            intent.setClass(requireContext(), UpiPluginMblCongratsActivity.class);
            intent.setFlags(603979776);
            intent.putExtra("REDIRECT", CJRQRScanResultModel.KEY_ORIGIN);
            startActivity(intent);
        }
    }

    public static final Unit gQPRgpV(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", "/generate_otp_1st_step_retry_via_GO_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit gVPJ4(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/aadhaar_verification_limit_exceeded_error_popup");
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    private final String getFormat() {
        List list = this.formats;
        if (list == null) {
            return "";
        }
        List list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("formats");
            list = null;
        }
        if (list.isEmpty()) {
            return "";
        }
        List list3 = this.formats;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("formats");
        } else {
            list2 = list3;
        }
        return (String) list2.get(0);
    }

    public static final Unit h0P4LE(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "retry_clicked", str, null, "/generate_otp_2nd_step_retry_via_GO_error_popup", 8, null);
            q5YIo.k3ZBqHt3(true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit hjl7J(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/aadhaar_verification_limit_exceeded_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit i73tA(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/generate_otp_2nd_step_retry_via_RA_error_popup");
            q5YIo.requireActivity().finish();
        }
        return Unit.INSTANCE;
    }

    public static final boolean ilErYR(Q5YIo q5YIo, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        if (i10 != 67) {
            if (!UpiUtilsKT.eszJ2B0a.iQPti(i10)) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ2 = null;
            }
            Editable text = rkdvoZ2.fdmP9GD.getText();
            if (text == null || text.length() == 0) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ3;
            }
            Editable text2 = rkdvoZ.fdmP9GD.getText();
            if (text2 == null) {
                return false;
            }
            text2.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = q5YIo.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        Editable text3 = rkdvoZ4.fdmP9GD.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (text3.length() != 0) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = q5YIo.binding;
            if (rkdvoZ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ5;
            }
            Editable text4 = rkdvoZ.fdmP9GD.getText();
            if (text4 == null) {
                return false;
            }
            text4.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = q5YIo.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        Editable text5 = rkdvoZ6.fdmP9GD.getText();
        if (text5 != null) {
            text5.clear();
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = q5YIo.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ7 = null;
        }
        rkdvoZ7.xINpNt2d.requestFocus();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ8 = q5YIo.binding;
        if (rkdvoZ8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ = rkdvoZ8;
        }
        Editable text6 = rkdvoZ.xINpNt2d.getText();
        if (text6 == null) {
            return false;
        }
        text6.clear();
        return false;
    }

    public static final Unit lgDOB(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/generate_otp_2nd_step_terminal_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit m4NIP(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/aadhaar_number_mismatch_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit mCGnzV2j(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "retry_clicked", str, null, "/generate_otp_1st_step_retry_via_GO_error_popup", 8, null);
            q5YIo.k3ZBqHt3(true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit mJ8rD82V(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/generate_otp_2nd_step_retry_via_GO_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit mr1fTNK(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/generate_otp_1st_step_retry_via_RA_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit oc8Tbfa(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/generate_otp_1st_step_retry_via_GO_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit ofGNXQ6U(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/generate_otp_2nd_step_retry_via_GO_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    private final String ot8ywK() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(requireArguments(), "extra_screenName", "set_mpin_screen");
    }

    public static final void pI1P8L2(Q5YIo q5YIo, boolean z10) {
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        if (z10) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ2;
            }
            ConstraintLayout root = rkdvoZ.ca3iT.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
            return;
        }
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo = q5YIo.upiPluginLogoDisplayInfo;
        if (upiPluginLogoDisplayInfo != null ? upiPluginLogoDisplayInfo.getEnabled() : false) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ3;
            }
            ConstraintLayout root2 = rkdvoZ.ca3iT.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root2);
            return;
        }
        p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = q5YIo.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ = rkdvoZ4;
        }
        ConstraintLayout root3 = rkdvoZ.ca3iT.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        mY3jR.eszJ2B0a(root3);
    }

    public static final Unit pkC1aPfm(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", "/generate_otp_1st_step_retry_via_RA_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit qYChtxHu(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/aadhaar_number_mismatch_error_popup");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String qxaeMne0() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(requireArguments(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "reset_pin");
    }

    public static final Unit rDW7xvU(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", "/aadhaar_number_mismatch_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit rTaR0(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/generate_otp_1st_step_retry_via_RA_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit rqdlQdup(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/generate_otp_2nd_step_retry_via_RA_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit t9z87atr(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "set_pin_via_dc_clicked", str, null, "/generate_otp_2nd_step_terminal_error_popup", 8, null);
            q5YIo.qD9SsQx();
        }
        return Unit.INSTANCE;
    }

    public static final Unit te3k8(Q5YIo q5YIo, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str + n1vNRFSd.getmErrorCode(), "via_tapping_on_grey_area", "/getlist_gettoken_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final void uIJsixdt(Q5YIo q5YIo, View view) {
        p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
        Context contextRequireContext = q5YIo.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "screen_closed", "via_back_arrow", null, "/aadhaar_number_entry_screen", 8, null);
        FragmentActivity activity = q5YIo.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final Unit uQYm2Wum(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "retry_clicked", str, null, "/generate_otp_1st_step_retry_via_RA_error_popup", 8, null);
            q5YIo.mfomz4e(true);
        }
        return Unit.INSTANCE;
    }

    public static final Unit uwVTjyq(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/generate_otp_1st_step_retry_via_GO_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit v0f69u99(Q5YIo q5YIo, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str + n1vNRFSd.getmErrorCode(), null, "/getlist_gettoken_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit veWbWp(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/generate_otp_2nd_step_terminal_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit vxViW(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/generate_otp_1st_step_retry_via_RA_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit vxfwH(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/generate_otp_2nd_step_retry_via_GO_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final boolean waq9tYt(Q5YIo q5YIo, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        if (i10 != 67) {
            if (!UpiUtilsKT.eszJ2B0a.iQPti(i10)) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ2 = null;
            }
            Editable text = rkdvoZ2.pz7TsV.getText();
            if (text == null || text.length() == 0) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ3;
            }
            Editable text2 = rkdvoZ.pz7TsV.getText();
            if (text2 == null) {
                return false;
            }
            text2.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = q5YIo.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        Editable text3 = rkdvoZ4.pz7TsV.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (text3.length() != 0) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = q5YIo.binding;
            if (rkdvoZ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ5;
            }
            Editable text4 = rkdvoZ.pz7TsV.getText();
            if (text4 == null) {
                return false;
            }
            text4.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = q5YIo.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        Editable text5 = rkdvoZ6.pz7TsV.getText();
        if (text5 != null) {
            text5.clear();
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = q5YIo.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ7 = null;
        }
        rkdvoZ7.vskcqLTQ.requestFocus();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ8 = q5YIo.binding;
        if (rkdvoZ8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ = rkdvoZ8;
        }
        Editable text6 = rkdvoZ.vskcqLTQ.getText();
        if (text6 == null) {
            return false;
        }
        text6.clear();
        return false;
    }

    public static final Unit wt5kWWR(Q5YIo q5YIo, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str + n1vNRFSd.getmErrorCode(), "via_device_back", "/getlist_gettoken_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final boolean xDJjduz(Q5YIo q5YIo, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        if (i10 != 67) {
            if (!UpiUtilsKT.eszJ2B0a.iQPti(i10)) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ2 = null;
            }
            Editable text = rkdvoZ2.vskcqLTQ.getText();
            if (text == null || text.length() == 0) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ3;
            }
            Editable text2 = rkdvoZ.vskcqLTQ.getText();
            if (text2 == null) {
                return false;
            }
            text2.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = q5YIo.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        Editable text3 = rkdvoZ4.vskcqLTQ.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (text3.length() != 0) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = q5YIo.binding;
            if (rkdvoZ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ5;
            }
            Editable text4 = rkdvoZ.vskcqLTQ.getText();
            if (text4 == null) {
                return false;
            }
            text4.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = q5YIo.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        Editable text5 = rkdvoZ6.vskcqLTQ.getText();
        if (text5 != null) {
            text5.clear();
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = q5YIo.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ7 = null;
        }
        rkdvoZ7.fdmP9GD.requestFocus();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ8 = q5YIo.binding;
        if (rkdvoZ8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ = rkdvoZ8;
        }
        Editable text6 = rkdvoZ.fdmP9GD.getText();
        if (text6 == null) {
            return false;
        }
        text6.clear();
        return false;
    }

    public static final Unit xpUQKT(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/aadhaar_number_mismatch_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit xpah1X(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_cross_cta", "/generate_otp_2nd_step_retry_via_RA_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit ybuvckV(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_device_back", "/generate_otp_1st_step_retry_via_RA_error_popup");
            q5YIo.requireActivity().finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit ydGOtm8(Q5YIo q5YIo, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str + n1vNRFSd.getmErrorCode(), "via_cross_cta", "/getlist_gettoken_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit yhHcx(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", "/aadhaar_verification_limit_exceeded_error_popup");
        }
        return Unit.INSTANCE;
    }

    public static final Unit yxYvjLW(Q5YIo q5YIo, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "retry_clicked", str + n1vNRFSd.getmErrorCode(), null, "/getlist_gettoken_error_popup", 8, null);
            q5YIo.k3ZBqHt3(true);
        }
        return Unit.INSTANCE;
    }

    public static final void zDOLcbc(Q5YIo q5YIo, View view) {
        boolean zM8HD8Uh = q5YIo.m8HD8Uh();
        p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
        Context contextRequireContext = q5YIo.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "proceed_clicked", zM8HD8Uh ? "after_aadhaar_entered_correctly" : "after_aadhaar_entered_incorrectly", null, "/aadhaar_number_entry_screen", 8, null);
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        List list = null;
        if (!zM8HD8Uh) {
            Context contextRequireContext2 = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext2, "enter_aadhaar_to_proceed_error_shown", null, null, "/aadhaar_number_entry_screen", 12, null);
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ2;
            }
            rkdvoZ.bBHqyf.setVisibility(0);
            return;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
        if (rkdvoZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ3 = null;
        }
        rkdvoZ3.bBHqyf.setVisibility(8);
        UpiSetMPinAadhaarCardViewModel upiSetMPinAadhaarCardViewModel = q5YIo.setPinAadhaarCardViewModel;
        if (upiSetMPinAadhaarCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setPinAadhaarCardViewModel");
            upiSetMPinAadhaarCardViewModel = null;
        }
        Context contextRequireContext3 = q5YIo.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = q5YIo.userUpiDetails;
        String strOUtADv = q5YIo.oUtADv();
        List list2 = q5YIo.formats;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("formats");
        } else {
            list = list2;
        }
        upiSetMPinAadhaarCardViewModel.wsnPLH(contextRequireContext3, itX6BnZf, strOUtADv, list);
    }

    public static final boolean zYSqZs0r(Q5YIo q5YIo, View view, int i10, KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 0) {
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = null;
        if (i10 != 67) {
            if (!UpiUtilsKT.eszJ2B0a.iQPti(i10)) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = q5YIo.binding;
            if (rkdvoZ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ2 = null;
            }
            Editable text = rkdvoZ2.xINpNt2d.getText();
            if (text == null || text.length() == 0) {
                return false;
            }
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = q5YIo.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ3;
            }
            Editable text2 = rkdvoZ.xINpNt2d.getText();
            if (text2 == null) {
                return false;
            }
            text2.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = q5YIo.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        Editable text3 = rkdvoZ4.xINpNt2d.getText();
        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
        if (text3.length() != 0) {
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = q5YIo.binding;
            if (rkdvoZ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                rkdvoZ = rkdvoZ5;
            }
            Editable text4 = rkdvoZ.xINpNt2d.getText();
            if (text4 == null) {
                return false;
            }
            text4.clear();
            return false;
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = q5YIo.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        Editable text5 = rkdvoZ6.xINpNt2d.getText();
        if (text5 != null) {
            text5.clear();
        }
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = q5YIo.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ7 = null;
        }
        rkdvoZ7.zYD7SXW6.requestFocus();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ8 = q5YIo.binding;
        if (rkdvoZ8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ = rkdvoZ8;
        }
        Editable text6 = rkdvoZ.zYD7SXW6.getText();
        if (text6 == null) {
            return false;
        }
        text6.clear();
        return false;
    }

    public static final Unit zYX19F2d(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "re_enter_aadhaar_clicked", str, null, "/aadhaar_number_mismatch_error_popup", 8, null);
            q5YIo.k3ZBqHt3(false);
        }
        return Unit.INSTANCE;
    }

    public final void gqSXcI() {
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        this.keyboardVisibilityChecker = new net.one97.paytm.pluginupi.common.utils.QChIE25g((activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getRootView(), new net.one97.paytm.pluginupi.common.utils.QChIE25g.MY3jR() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.VX4rr
            @Override // net.one97.paytm.pluginupi.common.utils.QChIE25g.MY3jR
            public final void eszJ2B0a(boolean z10) {
                Q5YIo.pI1P8L2(this.eszJ2B0a, z10);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void hb3ZhO(List credList, UpiPluginAOTPSupportDataModel aotpSupportDataModel) {
        if (credList.isEmpty()) {
            return;
        }
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        Iterator it2 = credList.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            String subtype = gyx10a.getSubtype();
            if (subtype != null) {
                switch (subtype.hashCode()) {
                    case -515899122:
                        if (!subtype.equals("AADHAAR")) {
                            continue;
                        } else {
                            n1vNRFSd.setAotp(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                        }
                        break;
                    case 78603:
                        if (!subtype.equals(p497q7.SFMiYa.KEY_VAL_OTP)) {
                        }
                        break;
                    case 82233:
                        if (!subtype.equals("SMS")) {
                        }
                        break;
                    case 2373128:
                        if (!subtype.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN)) {
                            continue;
                        } else {
                            n1vNRFSd.setMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                        }
                        break;
                    case 1940843707:
                        if (!subtype.equals("ATMPIN")) {
                            continue;
                        } else {
                            n1vNRFSd.setAtmPin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                        }
                        break;
                    default:
                        continue;
                }
                n1vNRFSd.setOtp(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            }
        }
        dismissBottomSheet();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intent intent = new Intent(requireActivity(), (Class<?>) UpiSetMPinResultActivity.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            intent.putExtras(arguments);
        }
        intent.putExtra("key_mpin_details", n1vNRFSd);
        intent.putExtra(SDKConstants.NATIVESDK_USER_UPI_DETAILS, this.userUpiDetails);
        intent.putExtra("key_aotp_support_data", aotpSupportDataModel);
        intent.putExtra("key_supported_bank_format", getFormat());
        fragmentActivityRequireActivity.startActivityForResult(intent, 101);
    }

    public final void k3ZBqHt3(boolean isAutoHitAPI) {
        if (!isAutoHitAPI) {
            dismissBottomSheet();
            return;
        }
        UpiSetMPinAadhaarCardViewModel upiSetMPinAadhaarCardViewModel = this.setPinAadhaarCardViewModel;
        List list = null;
        if (upiSetMPinAadhaarCardViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setPinAadhaarCardViewModel");
            upiSetMPinAadhaarCardViewModel = null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
        String strOUtADv = oUtADv();
        List list2 = this.formats;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("formats");
        } else {
            list = list2;
        }
        upiSetMPinAadhaarCardViewModel.wsnPLH(contextRequireContext, itX6BnZf, strOUtADv, list);
    }

    public final void loOdI(AOTPBottomSheetDetails btmDetails) {
        String text;
        String text2;
        dismissBottomSheet();
        Yn.VVpVRy vVpVRy = new Yn.VVpVRy();
        Bundle bundle = new Bundle();
        bundle.putParcelable(Yn.VVpVRy.INSTANCE.eszJ2B0a(), btmDetails);
        vVpVRy.setArguments(bundle);
        if (isAdded() && getContext() != null && Yn.U080F.aXYSYCVY(btmDetails)) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ButtonDetails primaryButton = btmDetails.getPrimaryButton();
            String str = (primaryButton == null || (text2 = primaryButton.getText()) == null) ? "" : text2;
            ButtonDetails secondaryButton = btmDetails.getSecondaryButton();
            afGFIA.ivfTYNl(contextRequireContext, "error_sheet_two_cta_shown", str, (secondaryButton == null || (text = secondaryButton.getText()) == null) ? "" : text, "/upi_aotp_error_sheet_generic");
        }
        if (isAdded()) {
            FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            vVpVRy.show(supportFragmentManager, Yn.VVpVRy.class.getCanonicalName());
        }
    }

    public final boolean m8HD8Uh() {
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = this.binding;
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = null;
        if (rkdvoZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ = null;
        }
        if (rkdvoZ.zYD7SXW6.getText().toString().length() == 1) {
            UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = this.binding;
            if (rkdvoZ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                rkdvoZ3 = null;
            }
            if (upiUtilsKT.rCZ0V(rkdvoZ3.zYD7SXW6.getText().toString())) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = this.binding;
                if (rkdvoZ4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ4 = null;
                }
                if (rkdvoZ4.xINpNt2d.getText().toString().length() == 1) {
                    net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = this.binding;
                    if (rkdvoZ5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        rkdvoZ5 = null;
                    }
                    if (upiUtilsKT.rCZ0V(rkdvoZ5.zYD7SXW6.getText().toString())) {
                        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = this.binding;
                        if (rkdvoZ6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            rkdvoZ6 = null;
                        }
                        if (rkdvoZ6.fdmP9GD.getText().toString().length() == 1) {
                            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = this.binding;
                            if (rkdvoZ7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                rkdvoZ7 = null;
                            }
                            if (upiUtilsKT.rCZ0V(rkdvoZ7.zYD7SXW6.getText().toString())) {
                                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ8 = this.binding;
                                if (rkdvoZ8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    rkdvoZ8 = null;
                                }
                                if (rkdvoZ8.vskcqLTQ.getText().toString().length() == 1) {
                                    net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ9 = this.binding;
                                    if (rkdvoZ9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        rkdvoZ9 = null;
                                    }
                                    if (upiUtilsKT.rCZ0V(rkdvoZ9.zYD7SXW6.getText().toString())) {
                                        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ10 = this.binding;
                                        if (rkdvoZ10 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            rkdvoZ10 = null;
                                        }
                                        if (rkdvoZ10.pz7TsV.getText().toString().length() == 1) {
                                            net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ11 = this.binding;
                                            if (rkdvoZ11 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                rkdvoZ11 = null;
                                            }
                                            if (upiUtilsKT.rCZ0V(rkdvoZ11.zYD7SXW6.getText().toString())) {
                                                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ12 = this.binding;
                                                if (rkdvoZ12 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    rkdvoZ12 = null;
                                                }
                                                if (rkdvoZ12.dNE3s.getText().toString().length() == 1) {
                                                    net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ13 = this.binding;
                                                    if (rkdvoZ13 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    } else {
                                                        rkdvoZ2 = rkdvoZ13;
                                                    }
                                                    if (upiUtilsKT.rCZ0V(rkdvoZ2.zYD7SXW6.getText().toString())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void mfomz4e(boolean isAutoHitAPI) {
        dismissBottomSheet();
        Intent intent = new Intent();
        intent.putExtra("AUTO_REFRESH", isAutoHitAPI);
        requireActivity().setResult(0, intent);
        requireActivity().finish();
    }

    public final String oUtADv() {
        StringBuilder sb2 = new StringBuilder();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = this.binding;
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = null;
        if (rkdvoZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ = null;
        }
        sb2.append((CharSequence) rkdvoZ.zYD7SXW6.getText());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = this.binding;
        if (rkdvoZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ3 = null;
        }
        sb2.append((CharSequence) rkdvoZ3.xINpNt2d.getText());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = this.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        sb2.append((CharSequence) rkdvoZ4.fdmP9GD.getText());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = this.binding;
        if (rkdvoZ5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ5 = null;
        }
        sb2.append((CharSequence) rkdvoZ5.vskcqLTQ.getText());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = this.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        sb2.append((CharSequence) rkdvoZ6.pz7TsV.getText());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = this.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ2 = rkdvoZ7;
        }
        sb2.append((CharSequence) rkdvoZ2.dNE3s.getText());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.setPinAadhaarCardViewModel = (UpiSetMPinAadhaarCardViewModel) new androidx.lifecycle.KpPYc30(this).eszJ2B0a(UpiSetMPinAadhaarCardViewModel.class);
        if (savedInstanceState != null) {
            List stringArrayList = savedInstanceState.getStringArrayList("key_supported_bank_format");
            if (stringArrayList == null) {
                stringArrayList = CollectionsKt.emptyList();
            }
            this.formats = stringArrayList;
            Serializable serializable = savedInstanceState.getSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
            this.userUpiDetails = serializable instanceof net.one97.paytm.pluginupi.common.model.ItX6BnZf ? (net.one97.paytm.pluginupi.common.model.ItX6BnZf) serializable : null;
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            List stringArrayList2 = arguments.getStringArrayList("key_supported_bank_format");
            if (stringArrayList2 == null) {
                stringArrayList2 = CollectionsKt.emptyList();
            }
            this.formats = stringArrayList2;
            Serializable serializable2 = arguments.getSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS);
            this.userUpiDetails = serializable2 instanceof net.one97.paytm.pluginupi.common.model.ItX6BnZf ? (net.one97.paytm.pluginupi.common.model.ItX6BnZf) serializable2 : null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.upi.SFMiYa.fragment_aadhaar_card, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        net.one97.paytm.pluginupi.common.utils.QChIE25g qChIE25g = this.keyboardVisibilityChecker;
        if (qChIE25g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keyboardVisibilityChecker");
            qChIE25g = null;
        }
        qChIE25g.eszJ2B0a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        List list = this.formats;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("formats");
            list = null;
        }
        outState.putStringArrayList("key_supported_bank_format", new ArrayList<>(list));
        outState.putSerializable(SDKConstants.NATIVESDK_USER_UPI_DETAILS, this.userUpiDetails);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.binding = net.one97.paytm.upi.databinding.RkdvoZ.eszJ2B0a(view);
        initView();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new HicDZW(null), 3, null);
        p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        p746yj.AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, "aadhaar_number_entry_screen_opened", null, null, "/aadhaar_number_entry_screen", 12, null);
    }

    public final void qD9SsQx() {
        dismissBottomSheet();
        Intent intent = new Intent();
        intent.putExtra("REDIRECT", "DC");
        requireActivity().setResult(0, intent);
        requireActivity().finish();
    }

    public final void s6YWl(by9d0b1.AAnYcst activityResultLauncher, String flowName) {
        String pspName;
        UpiSinglePspBankAccount selectedBankAccount;
        UpiBankPspDetail pspLinkedAccount;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            AAnYcst aAnYcst = new AAnYcst();
            String strOt8ywK = ot8ywK();
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
            if (itX6BnZf == null || (selectedBankAccount = itX6BnZf.getSelectedBankAccount()) == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                pspName = "";
            }
            Zj.LNd998w.zDWsfFRp(paytmActivity, aAnYcst, false, true, flowName, strOt8ywK, "", "", pspName, null, null, 1536, null);
        }
    }

    public final void uzOFe9(final String errorFrom, final net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        p746yj.AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, "getlist_gettoken_error_popup_opened", errorFrom + error.getmErrorCode(), null, "/getlist_gettoken_error_popup", 8, null);
        Yn.SFMiYa sFMiYa = Yn.SFMiYa.eszJ2B0a;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        loOdI(sFMiYa.rjljd6i(contextRequireContext2, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.yxYvjLW(this.njNibPNp, errorFrom, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.v0f69u99(this.njNibPNp, errorFrom, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.ydGOtm8(this.njNibPNp, errorFrom, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.ZQB7k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.te3k8(this.njNibPNp, errorFrom, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.AL02fFI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.wt5kWWR(this.njNibPNp, errorFrom, error);
            }
        }));
    }

    public final void aI4k8(final net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String fullUrl;
        String fullUrl2;
        UpiSinglePspBankAccount selectedBankAccount;
        String accountType;
        String str;
        UpiSinglePspBankAccount selectedBankAccount2;
        String accountType2;
        String str2;
        UpiSinglePspBankAccount selectedBankAccount3;
        String accountType3;
        String str3;
        UpiSinglePspBankAccount selectedBankAccount4;
        String accountType4;
        String str4;
        UpiSinglePspBankAccount selectedBankAccount5;
        String accountType5;
        String str5;
        UpiSinglePspBankAccount selectedBankAccount6;
        String accountType6;
        String str6;
        UpiSinglePspBankAccount selectedBankAccount7;
        String accountType7;
        String str7;
        UpiSinglePspBankAccount selectedBankAccount8;
        Boolean setMpinViaDebit;
        if (!isAdded() || getContext() == null) {
            return;
        }
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
        boolean zBooleanValue = (itX6BnZf == null || (selectedBankAccount8 = itX6BnZf.getSelectedBankAccount()) == null || (setMpinViaDebit = selectedBankAccount8.getSetMpinViaDebit()) == null) ? true : setMpinViaDebit.booleanValue();
        if (StringsKt.equals$default(error != null ? error.getFullUrl() : null, net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.aXYSYCVY(), false, 2, null)) {
            if (UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_aotp_incorrect_aadhaar_error_codes", CollectionsKt.listOf((Object[]) new String[]{"INT-2031", "INT-2036"})).contains(error != null ? error.getmErrorCode() : null)) {
                if (!isAdded() || getContext() == null) {
                    return;
                }
                p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                p746yj.AfGFIA.zDWsfFRp(afGFIA, contextRequireContext, "aadhaar_number_mismatch_error_popup_opened", (error == null || (str7 = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str7, null, "/aadhaar_number_mismatch_error_popup", 8, null);
                Yn.SFMiYa sFMiYa = Yn.SFMiYa.eszJ2B0a;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                String strValueOf = String.valueOf(error != null ? error.getAlertMessage() : null);
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = this.userUpiDetails;
                loOdI(sFMiYa.zPJpxWz(contextRequireContext2, strValueOf, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.zYX19F2d(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.aNX6Tlo(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.U080F
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.qYChtxHu(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.IMpOqqn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.rDW7xvU(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.m4NIP(this.njNibPNp, error);
                    }
                }, (itX6BnZf2 == null || (selectedBankAccount7 = itX6BnZf2.getSelectedBankAccount()) == null || (accountType7 = selectedBankAccount7.getAccountType()) == null) ? "" : accountType7, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.xpUQKT(this.njNibPNp, error);
                    }
                }));
                return;
            }
            if (UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_aotp_aadhaar_attempt_exhausted_error_codes", CollectionsKt.listOf((Object[]) new String[]{"INT-1095", "INT-1096", "INT-2033", "INT-2034"})).contains(error != null ? error.getmErrorCode() : null)) {
                if (!isAdded() || getContext() == null) {
                    return;
                }
                p746yj.AfGFIA afGFIA2 = p746yj.AfGFIA.eszJ2B0a;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                p746yj.AfGFIA.zDWsfFRp(afGFIA2, contextRequireContext3, "aadhaar_verification_limit_exceeded_error_popup_opened", (error == null || (str6 = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str6, null, "/aadhaar_verification_limit_exceeded_error_popup", 8, null);
                Yn.SFMiYa sFMiYa2 = Yn.SFMiYa.eszJ2B0a;
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                String strValueOf2 = String.valueOf(error != null ? error.getAlertMessage() : null);
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf3 = this.userUpiDetails;
                loOdI(sFMiYa2.aXYSYCVY(contextRequireContext4, strValueOf2, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.ZKBAd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.hjl7J(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.EY5bX
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.fXhhr6w(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.AfGFIA
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.yhHcx(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.RNKsLmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.gVPJ4(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.bdisc7a(this.njNibPNp, error);
                    }
                }, (itX6BnZf3 == null || (selectedBankAccount6 = itX6BnZf3.getSelectedBankAccount()) == null || (accountType6 = selectedBankAccount6.getAccountType()) == null) ? "" : accountType6, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.XR9Xco
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.fHcjTPEy(this.njNibPNp, error);
                    }
                }));
                return;
            }
            if (UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_aotp_generate_otp_1st_step_failed_retry_via_generate_otp_error_codes", CollectionsKt.listOf("INT-1007")).contains(error != null ? error.getmErrorCode() : null)) {
                if (!isAdded() || getContext() == null) {
                    return;
                }
                p746yj.AfGFIA afGFIA3 = p746yj.AfGFIA.eszJ2B0a;
                Context contextRequireContext5 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                p746yj.AfGFIA.zDWsfFRp(afGFIA3, contextRequireContext5, "generate_otp_1st_step_retry_via_GO_error_popup_opened", (error == null || (str5 = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str5, null, "/generate_otp_1st_step_retry_via_GO_error_popup", 8, null);
                Yn.SFMiYa sFMiYa3 = Yn.SFMiYa.eszJ2B0a;
                Context contextRequireContext6 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf4 = this.userUpiDetails;
                loOdI(sFMiYa3.zDWsfFRp(contextRequireContext6, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.mCGnzV2j(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.BgOcqi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.oc8Tbfa(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.aDOYv(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.DrXCNOo9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.gQPRgpV(this.njNibPNp, error);
                    }
                }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.B7egvu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.uwVTjyq(this.njNibPNp, error);
                    }
                }, (itX6BnZf4 == null || (selectedBankAccount5 = itX6BnZf4.getSelectedBankAccount()) == null || (accountType5 = selectedBankAccount5.getAccountType()) == null) ? "" : accountType5, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Db8eU7XV
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Q5YIo.odQfI1(this.njNibPNp, error);
                    }
                }));
                return;
            }
            if (!isAdded() || getContext() == null) {
                return;
            }
            p746yj.AfGFIA afGFIA4 = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            p746yj.AfGFIA.zDWsfFRp(afGFIA4, contextRequireContext7, "generate_otp_1st_step_retry_via_RA_error_popup_opened", (error == null || (str4 = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str4, null, "/generate_otp_1st_step_retry_via_RA_error_popup", 8, null);
            Yn.SFMiYa sFMiYa4 = Yn.SFMiYa.eszJ2B0a;
            Context contextRequireContext8 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf5 = this.userUpiDetails;
            loOdI(sFMiYa4.ivfTYNl(contextRequireContext8, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.TPlO3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.uQYm2Wum(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.mr1fTNK(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.pkC1aPfm(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.ybuvckV(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.rTaR0(this.njNibPNp, error);
                }
            }, (itX6BnZf5 == null || (selectedBankAccount4 = itX6BnZf5.getSelectedBankAccount()) == null || (accountType4 = selectedBankAccount4.getAccountType()) == null) ? "" : accountType4, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.vxViW(this.njNibPNp, error);
                }
            }));
            return;
        }
        if (!StringsKt.equals$default(error != null ? error.getFullUrl() : null, net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a(), false, 2, null)) {
            if (error != null && (fullUrl2 = error.getFullUrl()) != null) {
                String strWbdsoq = UpiGTMLoader.pv6OM().wbdsoq();
                Intrinsics.checkNotNullExpressionValue(strWbdsoq, "getUpiListKeys(...)");
                if (StringsKt.contains$default((CharSequence) fullUrl2, (CharSequence) strWbdsoq, false, 2, (Object) null)) {
                    uzOFe9("getList - ", error);
                    return;
                }
            }
            if (error != null && (fullUrl = error.getFullUrl()) != null && StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) "get-token", false, 2, (Object) null)) {
                uzOFe9("getToken - ", error);
                return;
            } else {
                if (error != null) {
                    uzOFe9(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, error);
                    return;
                }
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setmErrorCode(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
                uzOFe9(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, n1vNRFSd);
                return;
            }
        }
        if (UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_aotp_generate_otp_2nd_step_failed_retry_via_generate_otp_error_codes", CollectionsKt.listOf((Object[]) new String[]{"106", "INT-1007", RMYshdd.RFNB, "INT-2037"})).contains(error != null ? error.getmErrorCode() : null)) {
            if (!isAdded() || getContext() == null) {
                return;
            }
            p746yj.AfGFIA afGFIA5 = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            p746yj.AfGFIA.zDWsfFRp(afGFIA5, contextRequireContext9, "generate_otp_2nd_step_retry_via_GO_error_popup_opened", (error == null || (str3 = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str3, null, "/generate_otp_2nd_step_retry_via_GO_error_popup", 8, null);
            Yn.SFMiYa sFMiYa5 = Yn.SFMiYa.eszJ2B0a;
            Context contextRequireContext10 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext10, "requireContext(...)");
            String strValueOf3 = String.valueOf(error != null ? error.getAlertMessage() : null);
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf6 = this.userUpiDetails;
            loOdI(sFMiYa5.osx7Pl0E(contextRequireContext10, strValueOf3, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.h0P4LE(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.mJ8rD82V(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.b4SuACK(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.vxfwH(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.VVpVRy
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.f5ULtAb(this.njNibPNp, error);
                }
            }, (itX6BnZf6 == null || (selectedBankAccount3 = itX6BnZf6.getSelectedBankAccount()) == null || (accountType3 = selectedBankAccount3.getAccountType()) == null) ? "" : accountType3, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.ofGNXQ6U(this.njNibPNp, error);
                }
            }));
            return;
        }
        if (UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_aotp_generate_otp_2nd_step_failed_retry_via_refresh_account_error_codes", CollectionsKt.listOf((Object[]) new String[]{"INT-1611", "U13", RMYshdd.RFNB, "INT-1057", "INT-1610", "U01", "INT-2026", "INT-2028", "INT-2031", "INT-2032", "INT-2036", "INT-2154", "INT-2140", "INT-2141", "INT-2045", "INT-2058"})).contains(error != null ? error.getmErrorCode() : null)) {
            if (!isAdded() || getContext() == null) {
                return;
            }
            p746yj.AfGFIA afGFIA6 = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext11 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext11, "requireContext(...)");
            p746yj.AfGFIA.zDWsfFRp(afGFIA6, contextRequireContext11, "generate_otp_2nd_step_retry_via_RA_error_popup_opened", (error == null || (str2 = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str2, null, "/generate_otp_2nd_step_retry_via_RA_error_popup", 8, null);
            Yn.SFMiYa sFMiYa6 = Yn.SFMiYa.eszJ2B0a;
            Context contextRequireContext12 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext12, "requireContext(...)");
            String strValueOf4 = String.valueOf(error != null ? error.getAlertMessage() : null);
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf7 = this.userUpiDetails;
            loOdI(sFMiYa6.dUI84(contextRequireContext12, strValueOf4, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.VI3TfJlk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.cAStK(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Gyx10a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.rqdlQdup(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.NUIvmoc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.i73tA(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.O5Z56VT6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.tfU2Um2C(this.njNibPNp, error);
                }
            }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.AXWzg4r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.xpah1X(this.njNibPNp, error);
                }
            }, (itX6BnZf7 == null || (selectedBankAccount2 = itX6BnZf7.getSelectedBankAccount()) == null || (accountType2 = selectedBankAccount2.getAccountType()) == null) ? "" : accountType2, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.JmXmcSi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Q5YIo.eQ6LSz5a(this.njNibPNp, error);
                }
            }));
            return;
        }
        if (!isAdded() || getContext() == null) {
            return;
        }
        p746yj.AfGFIA afGFIA7 = p746yj.AfGFIA.eszJ2B0a;
        Context contextRequireContext13 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext13, "requireContext(...)");
        p746yj.AfGFIA.zDWsfFRp(afGFIA7, contextRequireContext13, "generate_otp_2nd_step_terminal_error_popup_opened", (error == null || (str = error.getmErrorCode()) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : str, null, "/generate_otp_2nd_step_terminal_error_popup", 8, null);
        Yn.SFMiYa sFMiYa7 = Yn.SFMiYa.eszJ2B0a;
        Context contextRequireContext14 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext14, "requireContext(...)");
        String strValueOf5 = String.valueOf(error != null ? error.getAlertMessage() : null);
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf8 = this.userUpiDetails;
        loOdI(sFMiYa7.oZ7qYn(contextRequireContext14, strValueOf5, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.t9z87atr(this.njNibPNp, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.lgDOB(this.njNibPNp, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.eHqOrL0f(this.njNibPNp, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.pjQhqb(this.njNibPNp, error);
            }
        }, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.dNJwzjp3(this.njNibPNp, error);
            }
        }, (itX6BnZf8 == null || (selectedBankAccount = itX6BnZf8.getSelectedBankAccount()) == null || (accountType = selectedBankAccount.getAccountType()) == null) ? "" : accountType, zBooleanValue, new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Q5YIo.veWbWp(this.njNibPNp, error);
            }
        }));
    }

    public static final Unit odQfI1(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = pdEt.bGsP;
            }
            p746yj.AfGFIA.osx7Pl0E(afGFIA, contextRequireContext, "will_do_it_later_clicked", str, null, "/generate_otp_1st_step_retry_via_GO_error_popup", 8, null);
            q5YIo.frcMSIWS();
        }
        return Unit.INSTANCE;
    }

    public static final Unit pjQhqb(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", LXsi.kVnYTetVUsO);
        }
        return Unit.INSTANCE;
    }

    public static final Unit tfU2Um2C(Q5YIo q5YIo, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String str;
        if (q5YIo.isAdded() && q5YIo.getContext() != null) {
            p746yj.AfGFIA afGFIA = p746yj.AfGFIA.eszJ2B0a;
            Context contextRequireContext = q5YIo.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, YiyAhAFssd.CZB);
            if (n1vNRFSd == null || (str = n1vNRFSd.getmErrorCode()) == null) {
                str = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
            }
            afGFIA.ivfTYNl(contextRequireContext, "error_popup_closed", str, "via_tapping_on_grey_area", "/generate_otp_2nd_step_retry_via_RA_error_popup");
        }
        return Unit.INSTANCE;
    }

    public final void initView() {
        String bank;
        String bank2;
        String string;
        UpiSinglePspBankAccount selectedBankAccount;
        UpiSinglePspBankAccount selectedBankAccount2;
        eHSR2Y6h();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = this.binding;
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = null;
        if (rkdvoZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ = null;
        }
        AppCompatTextView appCompatTextView = rkdvoZ.cOkM2;
        net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.userUpiDetails;
        if (itX6BnZf != null && (selectedBankAccount2 = itX6BnZf.getSelectedBankAccount()) != null) {
            bank = selectedBankAccount2.getBank();
        } else {
            bank = null;
        }
        if (String.valueOf(bank).length() == 0) {
            string = getString(net.one97.paytm.upi.Gyx10a.upi_validate_adhaar_sub_heading, "Bank");
        } else {
            int i10 = net.one97.paytm.upi.Gyx10a.upi_validate_adhaar_sub_heading;
            net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf2 = this.userUpiDetails;
            if (itX6BnZf2 != null && (selectedBankAccount = itX6BnZf2.getSelectedBankAccount()) != null) {
                bank2 = selectedBankAccount.getBank();
            } else {
                bank2 = null;
            }
            string = getString(i10, String.valueOf(bank2));
        }
        appCompatTextView.setText(string);
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = this.binding;
        if (rkdvoZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ3 = null;
        }
        rkdvoZ3.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.I1KGSb0S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Q5YIo.uIJsixdt(this.njNibPNp, view);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ4 = this.binding;
        if (rkdvoZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ4 = null;
        }
        rkdvoZ4.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.UjGBKKw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Q5YIo.zDOLcbc(this.njNibPNp, view);
            }
        });
        gqSXcI();
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ5 = this.binding;
        if (rkdvoZ5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ5 = null;
        }
        UpiPluginPasscodeEditText upiPluginPasscodeEditText = rkdvoZ5.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(upiPluginPasscodeEditText, meAnPBps.AwkOZFFUxTSh);
        upiPluginPasscodeEditText.addTextChangedListener(new RFQ3AA8());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ6 = this.binding;
        if (rkdvoZ6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ6 = null;
        }
        rkdvoZ6.zYD7SXW6.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.QChIE25g
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return Q5YIo.dmQvF(this.njNibPNp, view, i11, keyEvent);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ7 = this.binding;
        if (rkdvoZ7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ7 = null;
        }
        UpiPluginPasscodeEditText et2 = rkdvoZ7.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(et2, "et2");
        et2.addTextChangedListener(new LNd998w());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ8 = this.binding;
        if (rkdvoZ8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ8 = null;
        }
        rkdvoZ8.xINpNt2d.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.UvR31Td
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return Q5YIo.zYSqZs0r(this.njNibPNp, view, i11, keyEvent);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ9 = this.binding;
        if (rkdvoZ9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ9 = null;
        }
        UpiPluginPasscodeEditText et3 = rkdvoZ9.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(et3, "et3");
        et3.addTextChangedListener(new N1vNRFSd());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ10 = this.binding;
        if (rkdvoZ10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ10 = null;
        }
        rkdvoZ10.fdmP9GD.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.O0DWnU
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return Q5YIo.ilErYR(this.njNibPNp, view, i11, keyEvent);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ11 = this.binding;
        if (rkdvoZ11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ11 = null;
        }
        UpiPluginPasscodeEditText et4 = rkdvoZ11.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(et4, "et4");
        et4.addTextChangedListener(new XbU7b());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ12 = this.binding;
        if (rkdvoZ12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ12 = null;
        }
        rkdvoZ12.vskcqLTQ.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.QLaNltKD
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return Q5YIo.xDJjduz(this.njNibPNp, view, i11, keyEvent);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ13 = this.binding;
        if (rkdvoZ13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ13 = null;
        }
        UpiPluginPasscodeEditText et5 = rkdvoZ13.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(et5, "et5");
        et5.addTextChangedListener(new W7Cnq5());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ14 = this.binding;
        if (rkdvoZ14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ14 = null;
        }
        rkdvoZ14.pz7TsV.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.YcaGN
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return Q5YIo.waq9tYt(this.njNibPNp, view, i11, keyEvent);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ15 = this.binding;
        if (rkdvoZ15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ15 = null;
        }
        rkdvoZ15.dNE3s.setOnKeyListener(new View.OnKeyListener() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.CWlPQz9u
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return Q5YIo.bJbjytx9(this.njNibPNp, view, i11, keyEvent);
            }
        });
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ16 = this.binding;
        if (rkdvoZ16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            rkdvoZ16 = null;
        }
        UpiPluginPasscodeEditText et6 = rkdvoZ16.dNE3s;
        Intrinsics.checkNotNullExpressionValue(et6, "et6");
        et6.addTextChangedListener(new GU39Hcg());
        net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ17 = this.binding;
        if (rkdvoZ17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            rkdvoZ2 = rkdvoZ17;
        }
        rkdvoZ2.zYD7SXW6.requestFocus();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements TextWatcher {
        public GU39Hcg() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (i12 == 1) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = Q5YIo.this.binding;
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ2 = null;
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ = null;
                }
                UpiPluginPasscodeEditText et6 = rkdvoZ.dNE3s;
                Intrinsics.checkNotNullExpressionValue(et6, "et6");
                net.one97.paytm.upi.common.util.W7Cnq5.aXYSYCVY(et6);
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ3 = Q5YIo.this.binding;
                if (rkdvoZ3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    rkdvoZ2 = rkdvoZ3;
                }
                rkdvoZ2.vo5p9AUA.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (i12 == 1) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = Q5YIo.this.binding;
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ = null;
                }
                rkdvoZ.fdmP9GD.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (i12 == 1) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = Q5YIo.this.binding;
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ = null;
                }
                rkdvoZ.vskcqLTQ.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (i12 == 1) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = Q5YIo.this.binding;
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ = null;
                }
                rkdvoZ.xINpNt2d.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements TextWatcher {
        public W7Cnq5() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (i12 == 1) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = Q5YIo.this.binding;
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ = null;
                }
                rkdvoZ.dNE3s.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextWatcher {
        public XbU7b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (i12 == 1) {
                net.one97.paytm.upi.databinding.RkdvoZ rkdvoZ = Q5YIo.this.binding;
                if (rkdvoZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    rkdvoZ = null;
                }
                rkdvoZ.pz7TsV.requestFocus();
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
