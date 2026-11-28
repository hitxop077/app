package p206gm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundConsultViewV8;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget;
import net.one97.storefront.utils.SFConstants;
import p298jm.AXWzg4r;
import p298jm.VI3TfJlk;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001BB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0005R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00105\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010@\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lgm/JQAVH;", "Lsd/W7Cnq5;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$AAnYcst;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRInstantRefundWidget$LNd998w;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "jG8vLKI", "eexffCIX", "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;", "njNibPNp", "Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;", "getRefundModal", "()Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;", "setRefundModal", "(Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;)V", "refundModal", "Ljm/AXWzg4r;", "vo5p9AUA", "Ljm/AXWzg4r;", "getWidgetRefreshListener", "()Ljm/AXWzg4r;", "setWidgetRefreshListener", "(Ljm/AXWzg4r;)V", "widgetRefreshListener", "", "gmzPK", "Z", "isRevampOrderSummary", "()Z", "setRevampOrderSummary", "(Z)V", "Ljm/VI3TfJlk;", "zYD7SXW6", "Ljm/VI3TfJlk;", "getImpsProgressListener", "()Ljm/VI3TfJlk;", "oBgel", "(Ljm/VI3TfJlk;)V", "impsProgressListener", "xINpNt2d", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JQAVH extends W7Cnq5 implements CJRInstantRefundWidget.AAnYcst, CJRInstantRefundWidget.LNd998w {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isRevampOrderSummary;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJRImpsRefundConsultViewV8 refundModal;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AXWzg4r widgetRefreshListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public VI3TfJlk impsProgressListener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String fdmP9GD = "refund_modal_key";
    public static String vskcqLTQ = "is_revamp_ordersummary";

    /* JADX INFO: renamed from: gm.JQAVH$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ JQAVH zDWsfFRp(Companion companion, IJRPaytmDataModel iJRPaytmDataModel, Boolean bool, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                bool = Boolean.FALSE;
            }
            return companion.eLbhX59K(iJRPaytmDataModel, bool);
        }

        public final String aXYSYCVY() {
            return JQAVH.fdmP9GD;
        }

        public final JQAVH eLbhX59K(IJRPaytmDataModel iJRPaytmDataModel, Boolean bool) {
            JQAVH jqavh = new JQAVH();
            Bundle bundle = new Bundle();
            bundle.putSerializable(aXYSYCVY(), iJRPaytmDataModel);
            String strEszJ2B0a = eszJ2B0a();
            Intrinsics.checkNotNull(bool);
            bundle.putBoolean(strEszJ2B0a, bool.booleanValue());
            jqavh.setArguments(bundle);
            return jqavh;
        }

        public final String eszJ2B0a() {
            return JQAVH.vskcqLTQ;
        }

        public Companion() {
        }
    }

    public static final void oXxpXY(JQAVH jqavh, View view) {
        jqavh.dismiss();
    }

    @Override // net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget.LNd998w
    public void eexffCIX() {
        if (this.isRevampOrderSummary) {
            FragmentActivity activity = getActivity();
            AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = activity instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) activity : null;
            if (aJRechargeOrderSummaryActivity != null) {
                aJRechargeOrderSummaryActivity.eexffCIX();
            }
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.widget.CJRInstantRefundWidget.AAnYcst
    public void jG8vLKI() {
        try {
            dismissAllowingStateLoss();
        } catch (Throwable unused) {
        }
    }

    public final void oBgel(VI3TfJlk vI3TfJlk) {
        this.impsProgressListener = vI3TfJlk;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        AXWzg4r aXWzg4r = this.widgetRefreshListener;
        if (aXWzg4r != null) {
            aXWzg4r.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(fdmP9GD) : null;
        this.refundModal = serializable instanceof CJRImpsRefundConsultViewV8 ? (CJRImpsRefundConsultViewV8) serializable : null;
        Bundle arguments2 = getArguments();
        Boolean boolValueOf = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean(vskcqLTQ)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        this.isRevampOrderSummary = boolValueOf.booleanValue();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, NUIvmoc.CustomImpsBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        JQAVH jqavh = this.isRevampOrderSummary ? this : null;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        CJRInstantRefundWidget cJRInstantRefundWidget = new CJRInstantRefundWidget(contextRequireContext, container, this.refundModal, Integer.valueOf(SFMiYa.return_imps_widget_layout_v8), this, jqavh, this.impsProgressListener);
        this.widgetRefreshListener = cJRInstantRefundWidget;
        return cJRInstantRefundWidget;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(VVpVRy.img_cross_view);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: gm.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    JQAVH.oXxpXY(this.njNibPNp, view2);
                }
            });
        }
    }
}
