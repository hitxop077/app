package net.one97.paytm.impsRefund.view;

import Rd.N1vNRFSd;
import Rd.XbU7b;
import Ud.XR9Xco;
import Z1.RXa.UMYqOM;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.impsdatamodel.CJRAddRefundAmount;
import net.one97.paytm.common.entity.impsdatamodel.CJRRefundAccountDetail;
import net.one97.paytm.utils.UvR31Td;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J%\u0010\u000b\u001a\u00020\u00052\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u0017\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u0010\u0004R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010E\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010@R\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006L"}, d2 = {"Lnet/one97/paytm/impsRefund/view/RFQ3AA8;", "Lsd/HicDZW;", "LRd/XbU7b;", "<init>", "()V", "", "awwDYus", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/impsdatamodel/CJRRefundAccountDetail;", "Lkotlin/collections/ArrayList;", "dataList", "k5jtefQd", "(Ljava/util/ArrayList;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "newIndex", "kizXFy", "(I)V", "Landroid/app/Activity;", "activity", "Landroid/app/Dialog;", "zECWbFJ", "(Landroid/app/Activity;)Landroid/app/Dialog;", "", "doShow", "rjljd6i", "(Z)V", "", "msg", "zDWsfFRp", "(Ljava/lang/String;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "hOK23P5", "(Lcom/paytm/network/model/NetworkCustomError;)V", "n84TFkA9", "Lnet/one97/paytm/common/entity/impsdatamodel/CJRAddRefundAmount;", "dataModel", "rJCQt16", "(Lnet/one97/paytm/common/entity/impsdatamodel/CJRAddRefundAmount;)V", "eKMa02P", "nZA6mbkU", "cHqesYC", "njNibPNp", "Ljava/util/ArrayList;", "bankList", "LRd/N1vNRFSd;", "vo5p9AUA", "LRd/N1vNRFSd;", "mPresenter", "gmzPK", "Landroid/app/Dialog;", "mProgressDialogNoText", "zYD7SXW6", "I", "mRefundAccountIndex", "xINpNt2d", "mAccountToBeRemoved", "fdmP9GD", "mAccountToBeSet", "Landroidx/recyclerview/widget/RecyclerView;", "vskcqLTQ", "Landroidx/recyclerview/widget/RecyclerView;", "listRv", "pz7TsV", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends HicDZW implements XbU7b {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Dialog mProgressDialogNoText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList bankList;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public N1vNRFSd mPresenter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public RecyclerView listRv;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int mRefundAccountIndex = -1;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int mAccountToBeRemoved = -1;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int mAccountToBeSet = -1;

    /* JADX INFO: renamed from: net.one97.paytm.impsRefund.view.RFQ3AA8$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(ArrayList dataList) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            Bundle bundle = new Bundle();
            bundle.putSerializable("bank_list", dataList);
            rfq3aa8.setArguments(bundle);
            return rfq3aa8;
        }

        public Companion() {
        }
    }

    private final void awwDYus() {
        View viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.refund_confirm_delete_bottom_sheet, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.recent_delete_btn);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.recent_cancel_btn);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.delete_message);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireActivity());
        bottomSheetDialog.setContentView(viewInflate);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        textView3.setText(getString(R.string.refund_confirm_delete_bank_account));
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetDialog.show();
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Ud.Bv3FS
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.sxFvHXY(bottomSheetBehaviorFrom, dialogInterface);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: Ud.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.eYV4OT(bottomSheetDialog, this, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: Ud.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.xdu68(bottomSheetDialog, view);
            }
        });
    }

    public static final void bPMWP(BottomSheetDialog bottomSheetDialog, RFQ3AA8 rfq3aa8, View view) {
        bottomSheetDialog.dismiss();
        if (rfq3aa8.getActivity() instanceof RefundHomePageActivity) {
            FragmentActivity activity = rfq3aa8.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundHomePageActivity");
            RefundHomePageActivity refundHomePageActivity = (RefundHomePageActivity) activity;
            ArrayList arrayList = rfq3aa8.bankList;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bankList");
                arrayList = null;
            }
            refundHomePageActivity.njNibPNp(((CJRRefundAccountDetail) arrayList.get(0)).getAssetId(), true);
        }
    }

    public static final void eYV4OT(BottomSheetDialog bottomSheetDialog, RFQ3AA8 rfq3aa8, View view) {
        bottomSheetDialog.dismiss();
        N1vNRFSd n1vNRFSd = rfq3aa8.mPresenter;
        ArrayList arrayList = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            n1vNRFSd = null;
        }
        ArrayList arrayList2 = rfq3aa8.bankList;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            arrayList = arrayList2;
        }
        String assetId = ((CJRRefundAccountDetail) arrayList.get(0)).getAssetId();
        Intrinsics.checkNotNullExpressionValue(assetId, "getAssetId(...)");
        n1vNRFSd.aXYSYCVY(assetId);
    }

    public static final void ncaY0ovd(View view, View view2) {
        ((ConstraintLayout) view.findViewById(R.id.i_bottom_strip)).setVisibility(8);
    }

    public static final void rVUZ0kT(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.dismiss();
    }

    public static final void sxFvHXY(BottomSheetBehavior bottomSheetBehavior, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
    }

    public static final void tGEOvI2(RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.cHqesYC();
    }

    public static final void xdu68(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.dismiss();
    }

    public static final void y2LsG(BottomSheetBehavior bottomSheetBehavior, DialogInterface dialogInterface) {
        bottomSheetBehavior.setState(4);
    }

    public static final void yhZm6(RFQ3AA8 rfq3aa8, View view) {
        if (rfq3aa8.getActivity() instanceof RefundHomePageActivity) {
            FragmentActivity activity = rfq3aa8.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundHomePageActivity");
            ((RefundHomePageActivity) activity).c7YX1WU9();
        }
    }

    public static final void zQo6G(RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.awwDYus();
    }

    public final void eKMa02P() {
        ArrayList arrayList = this.bankList;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList = null;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        int i10 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (!TextUtils.isEmpty(((CJRRefundAccountDetail) next).getAssetId())) {
                this.mRefundAccountIndex = i10;
                return;
            }
            i10++;
        }
    }

    @Override // Rd.XbU7b
    public void hOK23P5(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (StringsKt.equals("401", error.getMessage(), true)) {
            UvR31Td.uTIfLNK0(getActivity(), error, RFQ3AA8.class.getName(), null, false);
        } else {
            Lx1jI.iu8f9oI(getActivity(), "Error", error.getAlertMessage());
        }
    }

    public final void k5jtefQd(ArrayList dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.bankList = dataList;
        RecyclerView recyclerView = this.listRv;
        ArrayList arrayList = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listRv");
            recyclerView = null;
        }
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundListAdapter");
        XR9Xco xR9Xco = (XR9Xco) adapter;
        ArrayList arrayList2 = this.bankList;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            arrayList = arrayList2;
        }
        xR9Xco.mTWLV(arrayList);
    }

    public final void kizXFy(int newIndex) {
        int i10 = this.mRefundAccountIndex;
        this.mAccountToBeRemoved = i10;
        this.mAccountToBeSet = newIndex;
        if (i10 == -1) {
            nZA6mbkU();
            return;
        }
        ArrayList arrayList = this.bankList;
        ArrayList arrayList2 = null;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList = null;
        }
        String assetId = ((CJRRefundAccountDetail) arrayList.get(this.mAccountToBeRemoved)).getAssetId();
        if (assetId == null || assetId.length() == 0) {
            return;
        }
        N1vNRFSd n1vNRFSd = this.mPresenter;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            n1vNRFSd = null;
        }
        ArrayList arrayList3 = this.bankList;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            arrayList2 = arrayList3;
        }
        String assetId2 = ((CJRRefundAccountDetail) arrayList2.get(this.mAccountToBeRemoved)).getAssetId();
        Intrinsics.checkNotNullExpressionValue(assetId2, "getAssetId(...)");
        n1vNRFSd.aXYSYCVY(assetId2);
    }

    @Override // Rd.XbU7b
    public void n84TFkA9() {
        RecyclerView recyclerView = this.listRv;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listRv");
            recyclerView = null;
        }
        if (recyclerView.getAdapter() == null || this.mAccountToBeRemoved == -1) {
            return;
        }
        ArrayList arrayList = this.bankList;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList = null;
        }
        ((CJRRefundAccountDetail) arrayList.get(this.mAccountToBeRemoved)).setAssetId(null);
        RecyclerView recyclerView3 = this.listRv;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listRv");
        } else {
            recyclerView2 = recyclerView3;
        }
        RecyclerView.GU39Hcg adapter = recyclerView2.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(this.mAccountToBeRemoved);
        }
        this.mRefundAccountIndex = -1;
        nZA6mbkU();
    }

    public final void nZA6mbkU() {
        N1vNRFSd n1vNRFSd;
        ArrayList arrayList = this.bankList;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList = null;
        }
        String str = ((CJRRefundAccountDetail) arrayList.get(this.mAccountToBeSet)).getHolderName().get(SFMiYa.KEY_SIGN_UP_FIRST_NAME);
        ArrayList arrayList2 = this.bankList;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList2 = null;
        }
        String str2 = ((Object) str) + " " + ((Object) ((CJRRefundAccountDetail) arrayList2.get(this.mAccountToBeSet)).getHolderName().get(SFMiYa.KEY_SIGN_UP_LAST_NAME));
        ArrayList arrayList3 = this.bankList;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList3 = null;
        }
        String maskedAccountNumber = ((CJRRefundAccountDetail) arrayList3.get(this.mAccountToBeSet)).getMaskedAccountNumber();
        ArrayList arrayList4 = this.bankList;
        if (arrayList4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList4 = null;
        }
        String bankName = ((CJRRefundAccountDetail) arrayList4.get(this.mAccountToBeSet)).getBankName();
        ArrayList arrayList5 = this.bankList;
        if (arrayList5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList5 = null;
        }
        String accountId = ((CJRRefundAccountDetail) arrayList5.get(this.mAccountToBeSet)).getAccountId();
        N1vNRFSd n1vNRFSd2 = this.mPresenter;
        if (n1vNRFSd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            n1vNRFSd = null;
        } else {
            n1vNRFSd = n1vNRFSd2;
        }
        n1vNRFSd.eLbhX59K(str2, maskedAccountNumber, null, bankName, accountId);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("bank_list") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.impsdatamodel.CJRRefundAccountDetail>");
        this.bankList = (ArrayList) serializable;
        eKMa02P();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View viewInflate = inflater.inflate(R.layout.fragment_refund_bank_list, container, false);
        Sd.AAnYcst.MY3jR mY3jR = Sd.AAnYcst.dUI84;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mPresenter = new Td.AAnYcst(this, mY3jR.aXYSYCVY(fragmentActivityRequireActivity));
        View viewFindViewById = viewInflate.findViewById(R.id.recycler_view);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.listRv = recyclerView;
        ArrayList arrayList = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listRv");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView2 = this.listRv;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listRv");
            recyclerView2 = null;
        }
        ArrayList arrayList2 = this.bankList;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            arrayList = arrayList2;
        }
        recyclerView2.setAdapter(new XR9Xco(arrayList, this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.change_acc_tv);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: Ud.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.tGEOvI2(this.njNibPNp, view);
            }
        });
        View viewFindViewById3 = viewInflate.findViewById(R.id.delete_acc_tv);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: Ud.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.zQo6G(this.njNibPNp, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_add_account)).setOnClickListener(new View.OnClickListener() { // from class: Ud.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.yhZm6(this.njNibPNp, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tv_ok_got_it)).setOnClickListener(new View.OnClickListener() { // from class: Ud.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.ncaY0ovd(viewInflate, view);
            }
        });
        return viewInflate;
    }

    @Override // Rd.XbU7b
    public void rJCQt16(CJRAddRefundAmount dataModel) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        if (getActivity() instanceof RefundHomePageActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.impsRefund.view.RefundHomePageActivity");
            ((RefundHomePageActivity) activity).showSuccessSnackBar();
            int i10 = this.mAccountToBeSet;
            if (i10 != -1) {
                this.mRefundAccountIndex = i10;
                ArrayList arrayList = this.bankList;
                RecyclerView recyclerView = null;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bankList");
                    arrayList = null;
                }
                ((CJRRefundAccountDetail) arrayList.get(this.mRefundAccountIndex)).setAssetId(dataModel.getBody().getAssetId());
                RecyclerView recyclerView2 = this.listRv;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listRv");
                } else {
                    recyclerView = recyclerView2;
                }
                RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(this.mRefundAccountIndex);
                }
                this.mAccountToBeSet = -1;
            }
        }
    }

    @Override // Rd.XbU7b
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
                this.mProgressDialogNoText = zECWbFJ(getActivity());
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

    @Override // Rd.XbU7b
    public void zDWsfFRp(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (TextUtils.isEmpty(msg)) {
            msg = getString(R.string.something_wrong_try_again);
        }
        Lx1jI.iu8f9oI(getActivity(), getString(R.string.error), msg);
    }

    public final Dialog zECWbFJ(Activity activity) {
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

    public final void cHqesYC() {
        ArrayList arrayList = null;
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.change_refund_account_bottom_sheet, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.bank_name);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.bank_no);
        ArrayList arrayList2 = this.bankList;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
            arrayList2 = null;
        }
        textView.setText(((CJRRefundAccountDetail) arrayList2.get(0)).getBankName());
        ArrayList arrayList3 = this.bankList;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bankList");
        } else {
            arrayList = arrayList3;
        }
        String maskedAccountNumber = ((CJRRefundAccountDetail) arrayList.get(0)).getMaskedAccountNumber();
        if (maskedAccountNumber == null) {
            maskedAccountNumber = UMYqOM.pottopxmFFGH;
        }
        textView2.setText(getString(R.string.money_transfer_acc_no_with_placeholder_without_bold, maskedAccountNumber));
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireActivity());
        bottomSheetDialog.setContentView(viewInflate);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetDialog.show();
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Ud.U080F
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.y2LsG(bottomSheetBehaviorFrom, dialogInterface);
            }
        });
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.recent_delete_btn);
        Intrinsics.checkNotNull(textView3, "null cannot be cast to non-null type android.widget.TextView");
        textView3.setOnClickListener(new View.OnClickListener() { // from class: Ud.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.bPMWP(bottomSheetDialog, this, view);
            }
        });
        View viewFindViewById = viewInflate.findViewById(R.id.recent_cancel_btn);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: Ud.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.impsRefund.view.RFQ3AA8.rVUZ0kT(bottomSheetDialog, view);
            }
        });
    }
}
