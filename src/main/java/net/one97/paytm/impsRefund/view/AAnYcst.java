package net.one97.paytm.impsRefund.view;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.impsdatamodel.CJRAddRefundAmount;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0004R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lnet/one97/paytm/impsRefund/view/AAnYcst;", "Lnet/one97/paytm/impsRefund/view/MY3jR;", "LRd/AAnYcst;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "oXxpXY", "(Landroid/view/View;)V", "l67YuttP", "n84TFkA9", "Landroid/app/Activity;", "activity", "Landroid/app/Dialog;", "lJbmTkk", "(Landroid/app/Activity;)Landroid/app/Dialog;", "", "doShow", "rjljd6i", "(Z)V", "", "msg", "zDWsfFRp", "(Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/impsdatamodel/CJRAddRefundAmount;", "dataModel", "rJCQt16", "(Lnet/one97/paytm/common/entity/impsdatamodel/CJRAddRefundAmount;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "hOK23P5", "(Lcom/paytm/network/model/NetworkCustomError;)V", "onDestroy", "nXpFZpm", "LRd/MY3jR;", "qLTwSRg", "LRd/MY3jR;", "mPresenter", "kEFka3", "Landroid/app/Dialog;", "mProgressDialogNoText", "nhkrxQ", "Ljava/lang/String;", "assetId", "gzG2nSGx", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends MY3jR implements Rd.AAnYcst {

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Dialog mProgressDialogNoText;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public String assetId;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Rd.MY3jR mPresenter;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int aunfN = 8;

    /* JADX INFO: renamed from: net.one97.paytm.impsRefund.view.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(String str) {
            AAnYcst aAnYcst = new AAnYcst();
            Bundle bundle = new Bundle();
            bundle.putString("bank_assetId", str);
            aAnYcst.setArguments(bundle);
            return aAnYcst;
        }

        public Companion() {
        }
    }

    public static final void jMuFaJ(AAnYcst aAnYcst, View view) {
        aAnYcst.nXpFZpm();
    }

    @Override // Rd.AAnYcst
    public void hOK23P5(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        aIDER(error);
    }

    @Override // net.one97.paytm.impsRefund.view.MY3jR
    public void l67YuttP() {
        String str = this.assetId;
        if (str != null) {
            Rd.MY3jR mY3jR = null;
            if (str.length() == 0) {
                Rd.MY3jR mY3jR2 = this.mPresenter;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                } else {
                    mY3jR = mY3jR2;
                }
                mY3jR.eLbhX59K(getMAccountName(), getMAccountNoOrVpa(), getMIfscCode(), getMBankName());
                return;
            }
            Rd.MY3jR mY3jR3 = this.mPresenter;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                mY3jR = mY3jR3;
            }
            mY3jR.aXYSYCVY(str);
        }
    }

    public final Dialog lJbmTkk(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.lyt_progress_bar);
            Window window = dialog.getWindow();
            if (window == null) {
                return dialog;
            }
            window.setBackgroundDrawableResource(android.R.color.transparent);
            return dialog;
        } catch (Exception e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    @Override // Rd.AAnYcst
    public void n84TFkA9() {
        Rd.MY3jR mY3jR = this.mPresenter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            mY3jR = null;
        }
        mY3jR.eLbhX59K(getMAccountName(), getMAccountNoOrVpa(), getMIfscCode(), getMBankName());
    }

    public final void nXpFZpm() {
        if (hKDYFgjB()) {
            o5jRF();
        }
    }

    @Override // net.one97.paytm.impsRefund.view.MY3jR
    public void oXxpXY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.oXxpXY(view);
        View viewFindViewById = view.findViewById(R.id.proceedbutton);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: Ud.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                net.one97.paytm.impsRefund.view.AAnYcst.jMuFaJ(this.njNibPNp, view2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.assetId = arguments != null ? arguments.getString("bank_assetId") : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_refund_add_bank, container, false);
        Sd.AAnYcst.MY3jR mY3jR = Sd.AAnYcst.dUI84;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mPresenter = new Td.MY3jR(this, mY3jR.aXYSYCVY(fragmentActivityRequireActivity));
        Intrinsics.checkNotNull(viewInflate);
        oXxpXY(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Rd.MY3jR mY3jR = this.mPresenter;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            mY3jR = null;
        }
        mY3jR.destroy();
    }

    @Override // Rd.AAnYcst
    public void rJCQt16(CJRAddRefundAmount dataModel) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        if (getActivity() instanceof RefundHomePageActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundHomePageActivity");
            ((RefundHomePageActivity) activity).showSuccessSnackBar();
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundHomePageActivity");
            ((RefundHomePageActivity) activity2).xINpNt2d();
        }
    }

    @Override // Rd.AAnYcst
    public void rjljd6i(boolean doShow) {
        Dialog dialog;
        Dialog dialog2;
        try {
            if (!doShow) {
                Dialog dialog3 = this.mProgressDialogNoText;
                if (dialog3 == null || dialog3 == null || !dialog3.isShowing() || (dialog = this.mProgressDialogNoText) == null) {
                    return;
                }
                dialog.dismiss();
                return;
            }
            if (this.mProgressDialogNoText == null) {
                this.mProgressDialogNoText = lJbmTkk(getActivity());
            }
            Dialog dialog4 = this.mProgressDialogNoText;
            if (dialog4 != null) {
                if ((dialog4 == null || !dialog4.isShowing()) && (dialog2 = this.mProgressDialogNoText) != null) {
                    dialog2.show();
                }
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    @Override // Rd.AAnYcst
    public void zDWsfFRp(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (TextUtils.isEmpty(msg)) {
            msg = getString(R.string.something_wrong_try_again);
        }
        Lx1jI.iu8f9oI(getActivity(), getString(R.string.error), msg);
    }
}
