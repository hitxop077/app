package p206gm;

import Ql.AAnYcst;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.storefront.utils.SFConstants;
import p237hm.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0012R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lgm/NUIvmoc;", "Lhm/QChIE25g;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "oXxpXY", "(Landroid/view/View;)V", "v", "onClick", "", "gmzPK", "Ljava/lang/String;", "getCategoryId", "()Ljava/lang/String;", "setCategoryId", "(Ljava/lang/String;)V", "categoryId", "zYD7SXW6", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NUIvmoc extends QChIE25g {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String categoryId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String xINpNt2d = "refund_amount";
    public static String fdmP9GD = "category_id";

    /* JADX INFO: renamed from: gm.NUIvmoc$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return NUIvmoc.xINpNt2d;
        }

        public final NUIvmoc eLbhX59K(String title, String str, String str2, List messages, DialogInterface.OnClickListener onClickListener, Double d10, String str3) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(messages, "messages");
            NUIvmoc nUIvmoc = new NUIvmoc();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("posbtntxt", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("negbtntxt", str2);
            }
            if (d10 != null) {
                bundle.putDouble(NUIvmoc.INSTANCE.aXYSYCVY(), d10.doubleValue());
            }
            if (str3 != null) {
                bundle.putString(NUIvmoc.INSTANCE.eszJ2B0a(), str3);
            }
            bundle.putSerializable("messages", (Serializable) messages);
            nUIvmoc.setArguments(bundle);
            nUIvmoc.dxmdhl6(onClickListener);
            return nUIvmoc;
        }

        public final String eszJ2B0a() {
            return NUIvmoc.fdmP9GD;
        }

        public Companion() {
        }
    }

    @Override // p237hm.QChIE25g
    public void oXxpXY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p237hm.QChIE25g, android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.positive_button;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            try {
                AAnYcst.eszJ2B0a.rjljd6i(getContext(), AL02fFI.rJCQt16(this.categoryId), "popup_cancel_clicked", null);
            } catch (Throwable unused) {
            }
            DialogInterface.OnClickListener dialogInterface = getDialogInterface();
            if (dialogInterface != null) {
                dialogInterface.onClick(getDialog(), -1);
            }
        } else {
            int i11 = VVpVRy.negative_button;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                try {
                    AAnYcst.eszJ2B0a.rjljd6i(getContext(), AL02fFI.rJCQt16(this.categoryId), "popup_wait_for_confirmation_clicked", null);
                } catch (Throwable unused2) {
                }
                DialogInterface.OnClickListener dialogInterface2 = getDialogInterface();
                if (dialogInterface2 != null) {
                    dialogInterface2.onClick(getDialog(), -2);
                }
            }
        }
        dismiss();
    }

    @Override // p237hm.QChIE25g, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(SFMiYa.fragment_recharge_imps_bottom_sheet, container, false);
    }

    @Override // p237hm.QChIE25g, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Double dValueOf = arguments != null ? Double.valueOf(arguments.getDouble(xINpNt2d)) : null;
        Bundle arguments2 = getArguments();
        this.categoryId = arguments2 != null ? arguments2.getString(fdmP9GD) : null;
        try {
            String strMyMyVU = AL02fFI.myMyVU(String.valueOf(dValueOf));
            View viewFindViewById = view.findViewById(VVpVRy.tv_instant_refund_amt);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewFindViewById).setText("₹" + strMyMyVU);
        } catch (Exception unused) {
            View viewFindViewById2 = view.findViewById(VVpVRy.tv_instant_refund_amt);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewFindViewById2).setText("₹" + dValueOf);
        }
    }
}
