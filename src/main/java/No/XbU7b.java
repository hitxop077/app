package No;

import Io.MandateItem;
import Io.MandatePayee;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.model.VI3TfJlk;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.YcaGN;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.MandateViewDetailFragmentBinding;
import net.one97.paytm.upi.onboarding.registration.view.UPISettingsActivity;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.detail.viewmodel.MandateViewDetailViewModel;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg;
import net.one97.paytm.upi.transaction.mandate.utils.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 S2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001TB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0005J\u0017\u0010(\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b(\u0010\u001dJ\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0005J\u001f\u0010-\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001aH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J+\u00106\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\u001a2\b\u00104\u001a\u0004\u0018\u00010\u001a2\u0006\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001aH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\u001aH\u0016¢\u0006\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006U"}, d2 = {"LNo/XbU7b;", "LDo/N1vNRFSd;", "LLo/MY3jR;", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceListener;", "<init>", "()V", "Lnet/one97/paytm/upi/databinding/MandateViewDetailFragmentBinding;", "dtqdTx", "()Lnet/one97/paytm/upi/databinding/MandateViewDetailFragmentBinding;", "", "initViewModel", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", "uiError", "aDAs2Wj", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "", "showWithoutReEnter", "yuVF0a", "(Z)V", "b2Rm3GCi", "aIDER", "bbm3Ae8Q", "kNsovV", "zqnm7T", "gPR8wSDL", "xUx1Ru", "", "type", "egPsQi", "(Ljava/lang/String;)V", "eLTtT", "nixfT0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroidx/databinding/VI3TfJlk;", "kizXFy", "()Landroidx/databinding/VI3TfJlk;", "initViews", "utI2b6", "wZvYQ", "hE6Cgm", "text", "label", "ygu2r", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "errorUPI", "onError", "(Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;)V", "totalBalance", PayUtility.AVAILABLE_BALANCE, CJRConstants.PASS_ACCT_TYPE, "onFetchBalanceSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onRequestEnd", "onRequestStart", "zECWbFJ", "()Z", "oBgel", "()Ljava/lang/String;", "zQo6G", "wPmIc", "LMo/MY3jR;", "xINpNt2d", "LMo/MY3jR;", "mandateDetailViewAdapter", "Lnet/one97/paytm/upi/transaction/mandate/detail/viewmodel/MandateViewDetailViewModel;", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/mandate/detail/viewmodel/MandateViewDetailViewModel;", "viewModel", "vskcqLTQ", "Landroid/content/Context;", "mContext", "Lnet/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper;", "pz7TsV", "Lnet/one97/paytm/pluginupi/checkbalance/UPICheckBalanceHelper;", "upiCheckBalanceHelper", "LIo/HicDZW;", "dNE3s", "LIo/HicDZW;", "mSelectedMandateItem", "i2VlO", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends Do.N1vNRFSd implements Lo.MY3jR, UPICheckBalanceWrapper.UPICheckBalanceListener {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public MandateItem mSelectedMandateItem;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public MandateViewDetailViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public UPICheckBalanceHelper upiCheckBalanceHelper;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Mo.MY3jR mandateDetailViewAdapter;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            try {
                iArr[Bv3FS.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bv3FS.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bv3FS.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[VI3TfJlk.values().length];
            try {
                iArr2[VI3TfJlk.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[VI3TfJlk.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.values().length];
            try {
                iArr3[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_BACK_PRESSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: No.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(Bundle bundle) {
            XbU7b xbU7b = new XbU7b();
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements KpPYc30.RFQ3AA8 {
        public final /* synthetic */ MandateItem eLbhX59K;

        public RFQ3AA8(MandateItem mandateItem) {
            this.eLbhX59K = mandateItem;
        }

        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            FragmentActivity activity = XbU7b.this.getActivity();
            Intrinsics.checkNotNull(activity);
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            MandateItem mandateItem = this.eLbhX59K;
            Context context = XbU7b.this.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(context);
            Intrinsics.checkNotNullExpressionValue(hicDZWOZ7qYn, "provideUpiProfileRepository(...)");
            FragmentActivity activity2 = XbU7b.this.getActivity();
            Intrinsics.checkNotNull(activity2);
            Ho.AAnYcst aAnYcstAXYSYCVY = Rn.MY3jR.aXYSYCVY(activity2.getApplication());
            Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "provideUpiMandateRepository(...)");
            return new MandateViewDetailViewModel(application, mandateItem, hicDZWOZ7qYn, aAnYcstAXYSYCVY);
        }
    }

    public static final Unit iQdQxA(XbU7b xbU7b, ArrayList arrayList) {
        Mo.MY3jR mY3jR = xbU7b.mandateDetailViewAdapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
            mY3jR = null;
        }
        Intrinsics.checkNotNull(arrayList);
        mY3jR.updateList(arrayList);
        return Unit.INSTANCE;
    }

    public static final Unit ii763sXT(XbU7b xbU7b, GU39Hcg gU39Hcg) {
        int i10 = AAnYcst.eszJ2B0a[gU39Hcg.eLbhX59K().ordinal()];
        if (i10 != 1) {
            Mo.MY3jR mY3jR = null;
            if (i10 == 2) {
                MandateViewDetailViewModel mandateViewDetailViewModel = xbU7b.viewModel;
                if (mandateViewDetailViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mandateViewDetailViewModel = null;
                }
                ArrayList arrayList = (ArrayList) mandateViewDetailViewModel.mdZSo().getValue();
                Object obj = arrayList != null ? arrayList.get(0) : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
                MandateItem mandateItem = (MandateItem) obj;
                mandateItem.setTimeLineList((ArrayList) gU39Hcg.eszJ2B0a());
                arrayList.set(0, mandateItem);
                xbU7b.mSelectedMandateItem = mandateItem;
                Mo.MY3jR mY3jR2 = xbU7b.mandateDetailViewAdapter;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
                } else {
                    mY3jR = mY3jR2;
                }
                mY3jR.uTIfLNK0(0);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Mo.MY3jR mY3jR3 = xbU7b.mandateDetailViewAdapter;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
                } else {
                    mY3jR = mY3jR3;
                }
                mY3jR.uTIfLNK0(0);
                xbU7b.aDAs2Wj(gU39Hcg.aXYSYCVY());
            }
        }
        return Unit.INSTANCE;
    }

    private final void initViewModel() {
        Serializable serializable = requireArguments().getSerializable("mandateItem");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        this.viewModel = (MandateViewDetailViewModel) new KpPYc30(this, new RFQ3AA8((MandateItem) serializable)).eszJ2B0a(MandateViewDetailViewModel.class);
    }

    public static final void ujRx4Hw0(XbU7b xbU7b, YcaGN ycaGN) {
        Context context = null;
        VI3TfJlk vI3TfJlkELbhX59K = ycaGN != null ? ycaGN.eLbhX59K() : null;
        int i10 = vI3TfJlkELbhX59K == null ? -1 : AAnYcst.aXYSYCVY[vI3TfJlkELbhX59K.ordinal()];
        if (i10 == 1) {
            if (xbU7b.upiCheckBalanceHelper == null) {
                Context contextRequireContext = xbU7b.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                xbU7b.upiCheckBalanceHelper = new UPICheckBalanceHelper.MY3jR(contextRequireContext, xbU7b, "mandate_detail", null, 8, null).eLbhX59K(100).osx7Pl0E(xbU7b).oZ7qYn(XbU7b.class.getName()).rjljd6i(XbU7b.class.getName()).eszJ2B0a();
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        Mo.MY3jR mY3jR = xbU7b.mandateDetailViewAdapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
            mY3jR = null;
        }
        mY3jR.uTIfLNK0(0);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ycaGN.aXYSYCVY();
        if (n1vNRFSdAXYSYCVY != null && (StringsKt.equals("401", n1vNRFSdAXYSYCVY.getMessage(), true) || StringsKt.equals("401", n1vNRFSdAXYSYCVY.getmErrorCode(), true) || StringsKt.equals("410", n1vNRFSdAXYSYCVY.getmErrorCode(), true))) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(xbU7b.getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), UPISettingsActivity.class.getName(), null, "");
            return;
        }
        Context context2 = xbU7b.mContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
        } else {
            context = context2;
        }
        Toast.makeText(context, Gyx10a.upi_some_went_wrong, 1).show();
    }

    public static final void wfoNLtWI(XbU7b xbU7b, View view) {
        MandateViewDetailViewModel mandateViewDetailViewModel = xbU7b.viewModel;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        mandateViewDetailViewModel.p5ixf7A();
        FragmentActivity activity = xbU7b.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        xbU7b.eLTtT();
    }

    public static final void zHXKq7(XbU7b xbU7b, View view) {
        QChIE25g.zDWsfFRp().ivfTYNl().egsKh(xbU7b.getActivity(), "paytmmp://cst_flow?featuretype=vertical_detail&verticalId=5");
        xbU7b.bbm3Ae8Q();
    }

    public final void aDAs2Wj(Lx1jI uiError) {
        Context context;
        if (uiError instanceof Lx1jI.MY3jR) {
            String strEszJ2B0a = ((Lx1jI.MY3jR) uiError).eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = getString(Gyx10a.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
            }
            Context context2 = getContext();
            if (context2 != null) {
                ExtensionsKt.nyeBEo(context2, strEszJ2B0a, 1);
                return;
            }
            return;
        }
        if ((uiError instanceof Lx1jI.C2066Lx1jI) || Intrinsics.areEqual(uiError, Lx1jI.GU39Hcg.eszJ2B0a)) {
            Context context3 = getContext();
            if (context3 != null) {
                ExtensionsKt.eTQUrp(context3, Gyx10a.error_fetching_profile_details, 1);
                return;
            }
            return;
        }
        if (uiError instanceof Lx1jI.HicDZW) {
            IMpOqqn.rjljd6i(getActivity(), getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
            return;
        }
        if (!(uiError instanceof Lx1jI.XbU7b)) {
            if (uiError instanceof Lx1jI.JQAVH) {
                QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), MandateConfirmationDetailActivity.class.getName(), null, "");
                return;
            } else {
                if (!(uiError instanceof Lx1jI.W7Cnq5) || (context = getContext()) == null) {
                    return;
                }
                ExtensionsKt.eTQUrp(context, Gyx10a.something_went_wrong, 1);
                return;
            }
        }
        Context context4 = getContext();
        if (context4 != null) {
            String strEszJ2B0a2 = ((Lx1jI.XbU7b) uiError).eszJ2B0a();
            if (strEszJ2B0a2 == null) {
                strEszJ2B0a2 = getString(Gyx10a.something_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a2, "getString(...)");
            }
            ExtensionsKt.nyeBEo(context4, strEszJ2B0a2, 1);
        }
    }

    public final void aIDER() {
        MandatePayee payee;
        String vpa;
        MandatePayee payee2;
        String vpa2;
        if (zECWbFJ()) {
            MandateItem mandateItem = this.mSelectedMandateItem;
            eKMa02P("Scheduled_IPO_mandate_view_history_clicked", "", "", "", (mandateItem == null || (payee2 = mandateItem.getPayee()) == null || (vpa2 = payee2.getVpa()) == null) ? "" : vpa2, "");
        } else {
            MandateItem mandateItem2 = this.mSelectedMandateItem;
            eKMa02P("Scheduled_mandate_view_history_clicked", "", "", "", (mandateItem2 == null || (payee = mandateItem2.getPayee()) == null || (vpa = payee.getVpa()) == null) ? "" : vpa, "");
        }
    }

    public final void b2Rm3GCi() {
        MandatePayee payee;
        String vpa;
        MandatePayee payee2;
        String vpa2;
        if (zECWbFJ()) {
            MandateItem mandateItem = this.mSelectedMandateItem;
            eKMa02P("Scheduled_IPO_mandate_check_balance_clicked", "", "", "", (mandateItem == null || (payee2 = mandateItem.getPayee()) == null || (vpa2 = payee2.getVpa()) == null) ? "" : vpa2, "");
        } else {
            MandateItem mandateItem2 = this.mSelectedMandateItem;
            eKMa02P("Scheduled_mandate_check_balance_clicked", "", "", "", (mandateItem2 == null || (payee = mandateItem2.getPayee()) == null || (vpa = payee.getVpa()) == null) ? "" : vpa, "");
        }
    }

    public final void bbm3Ae8Q() {
        MandatePayee payee;
        String vpa;
        MandatePayee payee2;
        String vpa2;
        if (zECWbFJ()) {
            MandateItem mandateItem = this.mSelectedMandateItem;
            eKMa02P("Scheduled_IPO_mandate_help_clicked", "", "", "", (mandateItem == null || (payee2 = mandateItem.getPayee()) == null || (vpa2 = payee2.getVpa()) == null) ? "" : vpa2, "");
        } else {
            MandateItem mandateItem2 = this.mSelectedMandateItem;
            eKMa02P("Scheduled_mandate_help_clicked", "", "", "", (mandateItem2 == null || (payee = mandateItem2.getPayee()) == null || (vpa = payee.getVpa()) == null) ? "" : vpa, "");
        }
    }

    public final MandateViewDetailFragmentBinding dtqdTx() {
        if (mEx3H() instanceof MandateViewDetailFragmentBinding) {
            androidx.databinding.VI3TfJlk vI3TfJlkMEx3H = mEx3H();
            Intrinsics.checkNotNull(vI3TfJlkMEx3H, "null cannot be cast to non-null type net.one97.paytm.upi.databinding.MandateViewDetailFragmentBinding");
            return (MandateViewDetailFragmentBinding) vI3TfJlkMEx3H;
        }
        MandateViewDetailFragmentBinding mandateViewDetailFragmentBindingInflate = MandateViewDetailFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mandateViewDetailFragmentBindingInflate, "inflate(...)");
        return mandateViewDetailFragmentBindingInflate;
    }

    public final void eLTtT() {
        MandatePayee payee;
        String vpa;
        MandatePayee payee2;
        String vpa2;
        if (zECWbFJ()) {
            MandateItem mandateItem = this.mSelectedMandateItem;
            eKMa02P("Back_arrow_clicked", "", "", "", (mandateItem == null || (payee2 = mandateItem.getPayee()) == null || (vpa2 = payee2.getVpa()) == null) ? "" : vpa2, "");
        } else {
            MandateItem mandateItem2 = this.mSelectedMandateItem;
            eKMa02P("Back_arrow_clicked", "", "", "", (mandateItem2 == null || (payee = mandateItem2.getPayee()) == null || (vpa = payee.getVpa()) == null) ? "" : vpa, "");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void egPsQi(String type) {
        switch (type.hashCode()) {
            case -1740166113:
                if (type.equals("PAUSE_ALLOWED")) {
                    zqnm7T();
                    break;
                }
                break;
            case 7047186:
                if (type.equals("UPDATE_ALLOWED")) {
                    kNsovV();
                    break;
                }
                break;
            case 865816783:
                if (type.equals("REVOKE_ALLOWED")) {
                    xUx1Ru();
                    break;
                }
                break;
            case 1068818982:
                if (type.equals("UNPAUSE_ALLOWED")) {
                    gPR8wSDL();
                    break;
                }
                break;
        }
    }

    public final void gPR8wSDL() {
        String vpa;
        MandatePayee payee;
        if (zECWbFJ()) {
            return;
        }
        MandateItem mandateItem = this.mSelectedMandateItem;
        if (mandateItem == null || (payee = mandateItem.getPayee()) == null || (vpa = payee.getVpa()) == null) {
            vpa = "";
        }
        eKMa02P("Scheduled_mandate_Resume", "", "", "", vpa, "");
    }

    @Override // Lo.MY3jR
    public void hE6Cgm() {
        MandateViewDetailViewModel mandateViewDetailViewModel = this.viewModel;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        mandateViewDetailViewModel.wsnPLH();
        aIDER();
    }

    @Override // Do.N1vNRFSd
    public void initViews() {
        initViewModel();
        this.mandateDetailViewAdapter = new Mo.MY3jR(new ArrayList(), this);
        RecyclerView recyclerView = dtqdTx().recyclerViewMandate;
        Context context = this.mContext;
        MandateViewDetailViewModel mandateViewDetailViewModel = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        Mo.MY3jR mY3jR = this.mandateDetailViewAdapter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
            mY3jR = null;
        }
        recyclerView.setAdapter(mY3jR);
        dtqdTx().helpButton.setOnClickListener(new View.OnClickListener() { // from class: No.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.zHXKq7(this.njNibPNp, view);
            }
        });
        dtqdTx().backArrow.setOnClickListener(new View.OnClickListener() { // from class: No.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.wfoNLtWI(this.njNibPNp, view);
            }
        });
        TextView textView = dtqdTx().titleToolBar;
        MandateViewDetailViewModel mandateViewDetailViewModel2 = this.viewModel;
        if (mandateViewDetailViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel2 = null;
        }
        textView.setText(mandateViewDetailViewModel2.vY04b());
        MandateViewDetailViewModel mandateViewDetailViewModel3 = this.viewModel;
        if (mandateViewDetailViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel3 = null;
        }
        mandateViewDetailViewModel3.mdZSo().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: No.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.iQdQxA(this.njNibPNp, (ArrayList) obj);
            }
        }));
        MandateViewDetailViewModel mandateViewDetailViewModel4 = this.viewModel;
        if (mandateViewDetailViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel4 = null;
        }
        mandateViewDetailViewModel4.ueK9oLv().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: No.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.ii763sXT(this.njNibPNp, (GU39Hcg) obj);
            }
        }));
        MandateViewDetailViewModel mandateViewDetailViewModel5 = this.viewModel;
        if (mandateViewDetailViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mandateViewDetailViewModel = mandateViewDetailViewModel5;
        }
        mandateViewDetailViewModel.vZ7b2().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: No.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                XbU7b.ujRx4Hw0(this.njNibPNp, (YcaGN) obj);
            }
        });
        nixfT0();
    }

    public final void kNsovV() {
        String vpa;
        MandatePayee payee;
        if (zECWbFJ()) {
            return;
        }
        MandateItem mandateItem = this.mSelectedMandateItem;
        if (mandateItem == null || (payee = mandateItem.getPayee()) == null || (vpa = payee.getVpa()) == null) {
            vpa = "";
        }
        eKMa02P("Scheduled_mandate_update", "", "", "", vpa, "");
    }

    @Override // Do.N1vNRFSd
    public androidx.databinding.VI3TfJlk kizXFy() {
        MandateViewDetailFragmentBinding mandateViewDetailFragmentBindingInflate = MandateViewDetailFragmentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mandateViewDetailFragmentBindingInflate, "inflate(...)");
        return mandateViewDetailFragmentBindingInflate;
    }

    public final void nixfT0() {
        MandatePayee payee;
        String vpa;
        MandatePayee payee2;
        String vpa2;
        if (zECWbFJ()) {
            MandateItem mandateItem = this.mSelectedMandateItem;
            eKMa02P("Ipo_bid_requests_clicked", "", "", "", (mandateItem == null || (payee2 = mandateItem.getPayee()) == null || (vpa2 = payee2.getVpa()) == null) ? "" : vpa2, "");
        } else {
            MandateItem mandateItem2 = this.mSelectedMandateItem;
            eKMa02P("Upi_automatic_clicked", "", "", "", (mandateItem2 == null || (payee = mandateItem2.getPayee()) == null || (vpa = payee.getVpa()) == null) ? "" : vpa, "");
        }
    }

    @Override // Do.N1vNRFSd
    public String oBgel() {
        return "/mt_ipo_bid_requests";
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
    }

    @Override // Do.N1vNRFSd, net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
        Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
        O0DWnU.aXYSYCVY("MandateViewDetailFragment", "onError called");
        int i10 = AAnYcst.eLbhX59K[errorUPI.ordinal()];
        if (i10 == 1) {
            yuVF0a(false);
        } else if (i10 == 2) {
            yuVF0a(true);
        } else if (i10 != 3) {
            ZTkvew3.m7KrVcu(getActivity(), errorUPI);
        }
    }

    @Override // Do.N1vNRFSd, net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onFetchBalanceSuccess(String totalBalance, String availableBalance, String accountType) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        O0DWnU.aXYSYCVY("MandateViewDetailFragment", "onFetchBalanceSuccess called");
        MandateViewDetailViewModel mandateViewDetailViewModel = this.viewModel;
        Mo.MY3jR mY3jR = null;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        ArrayList arrayList = (ArrayList) mandateViewDetailViewModel.mdZSo().getValue();
        Object obj = arrayList != null ? arrayList.get(0) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        MandateItem mandateItem = (MandateItem) obj;
        mandateItem.setBalance(availableBalance);
        mandateItem.setShowBalanceLoader(false);
        arrayList.set(0, mandateItem);
        Mo.MY3jR mY3jR2 = this.mandateDetailViewAdapter;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.uTIfLNK0(0);
    }

    @Override // Do.N1vNRFSd, net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestEnd() {
        O0DWnU.aXYSYCVY("MandateViewDetailFragment", "onRequestEnd called");
        MandateViewDetailViewModel mandateViewDetailViewModel = this.viewModel;
        Mo.MY3jR mY3jR = null;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        ArrayList arrayList = (ArrayList) mandateViewDetailViewModel.mdZSo().getValue();
        Object obj = arrayList != null ? arrayList.get(0) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        MandateItem mandateItem = (MandateItem) obj;
        mandateItem.setShowBalanceLoader(false);
        arrayList.set(0, mandateItem);
        Mo.MY3jR mY3jR2 = this.mandateDetailViewAdapter;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.uTIfLNK0(0);
    }

    @Override // Do.N1vNRFSd, net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
    public void onRequestStart() {
        O0DWnU.aXYSYCVY("MandateViewDetailFragment", "onRequestStart called");
        MandateViewDetailViewModel mandateViewDetailViewModel = this.viewModel;
        Mo.MY3jR mY3jR = null;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        ArrayList arrayList = (ArrayList) mandateViewDetailViewModel.mdZSo().getValue();
        Object obj = arrayList != null ? arrayList.get(0) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        MandateItem mandateItem = (MandateItem) obj;
        mandateItem.setShowBalanceLoader(true);
        arrayList.set(0, mandateItem);
        Mo.MY3jR mY3jR2 = this.mandateDetailViewAdapter;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateDetailViewAdapter");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.uTIfLNK0(0);
    }

    @Override // Lo.MY3jR
    public void utI2b6(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        MandateViewDetailViewModel mandateViewDetailViewModel = this.viewModel;
        MandateViewDetailViewModel mandateViewDetailViewModel2 = null;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        Hj.Lx1jI lx1jII8UtiT = mandateViewDetailViewModel.i8UtiT(type);
        if (lx1jII8UtiT != null) {
            Wo.Bv3FS.Companion companion = Wo.Bv3FS.INSTANCE;
            MandateViewDetailViewModel mandateViewDetailViewModel3 = this.viewModel;
            if (mandateViewDetailViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mandateViewDetailViewModel2 = mandateViewDetailViewModel3;
            }
            MandateItem mandateItem = mandateViewDetailViewModel2.getMandateItem();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            companion.eszJ2B0a(mandateItem, lx1jII8UtiT, childFragmentManager);
            egPsQi(type);
        }
    }

    @Override // Do.N1vNRFSd
    public String wPmIc() {
        return zECWbFJ() ? "/IPO_Payment_create_cashier_screen" : "/Automatic_Scheduled_Payment_Section";
    }

    @Override // Lo.MY3jR
    public void wZvYQ() {
        Context context = this.mContext;
        Context context2 = null;
        MandateViewDetailViewModel mandateViewDetailViewModel = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(context)) {
            Context context3 = this.mContext;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
            } else {
                context2 = context3;
            }
            IMpOqqn.rjljd6i(context2, getResources().getString(Gyx10a.no_connection), getResources().getString(Gyx10a.no_internet));
            return;
        }
        MandateViewDetailViewModel mandateViewDetailViewModel2 = this.viewModel;
        if (mandateViewDetailViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mandateViewDetailViewModel = mandateViewDetailViewModel2;
        }
        mandateViewDetailViewModel.n40GqHTQ();
        b2Rm3GCi();
    }

    public final void xUx1Ru() {
        String vpa;
        MandatePayee payee;
        if (zECWbFJ()) {
            return;
        }
        MandateItem mandateItem = this.mSelectedMandateItem;
        if (mandateItem == null || (payee = mandateItem.getPayee()) == null || (vpa = payee.getVpa()) == null) {
            vpa = "";
        }
        eKMa02P("Scheduled_mandate_Revoke", "", "", "", vpa, "");
    }

    @Override // Lo.MY3jR
    public void ygu2r(String text, String label) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(label, "label");
        Context context = this.mContext;
        MandateViewDetailViewModel mandateViewDetailViewModel = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(label, text);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        Context context2 = this.mContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context2 = null;
        }
        ExtensionsKt.fk0tr(context2, label, 0, 2, null);
        if (label.equals(getResources().getString(Gyx10a.mt_automatic_ref_no_copied)) || label.equals(getResources().getString(Gyx10a.mt_ipo_ref_no_copied))) {
            MandateViewDetailViewModel mandateViewDetailViewModel2 = this.viewModel;
            if (mandateViewDetailViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mandateViewDetailViewModel = mandateViewDetailViewModel2;
            }
            mandateViewDetailViewModel.t6NhO2();
            return;
        }
        if (label.equals(getResources().getString(Gyx10a.mt_automatic_umn_no_copied)) || label.equals(getResources().getString(Gyx10a.mt_ipo_umn_no_copied))) {
            MandateViewDetailViewModel mandateViewDetailViewModel3 = this.viewModel;
            if (mandateViewDetailViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mandateViewDetailViewModel = mandateViewDetailViewModel3;
            }
            mandateViewDetailViewModel.pYrsb();
        }
    }

    public final void yuVF0a(boolean showWithoutReEnter) {
        O0DWnU.aXYSYCVY("MandateViewDetailFragment", "showIncorrectMPINFragment called");
        try {
            net.one97.paytm.upi.common.util.Bv3FS.Companion companion = net.one97.paytm.upi.common.util.Bv3FS.INSTANCE;
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            companion.eszJ2B0a(n1vNRFSd, childFragmentManager, showWithoutReEnter);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // Do.N1vNRFSd
    public boolean zECWbFJ() {
        MandateViewDetailViewModel mandateViewDetailViewModel = this.viewModel;
        if (mandateViewDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mandateViewDetailViewModel = null;
        }
        return mandateViewDetailViewModel.getMandateItem().checkIsIpoTxn();
    }

    @Override // Do.N1vNRFSd
    public String zQo6G() {
        return "/mt_upi_automatic_payments";
    }

    public final void zqnm7T() {
        String vpa;
        MandatePayee payee;
        if (zECWbFJ()) {
            return;
        }
        MandateItem mandateItem = this.mSelectedMandateItem;
        if (mandateItem == null || (payee = mandateItem.getPayee()) == null || (vpa = payee.getVpa()) == null) {
            vpa = "";
        }
        eKMa02P("Scheduled_mandate_Pause", "", "", "", vpa, "");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements net.one97.paytm.upi.common.util.Bv3FS.AAnYcst {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            O0DWnU.aXYSYCVY("MandateViewDetailFragment", "onReEnterClicked called");
            XbU7b.this.wZvYQ();
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
        }
    }
}
