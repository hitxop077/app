package Wo;

import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import android.app.Application;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.paytm.upi.transaction.mandate.update.UpdateMandateViewModel;
import net.one97.paytm.upi.transaction.mandate.view.MandatePostTransactionActivity;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 q2\u00020\u0001:\u0001rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u00108J\u0019\u0010<\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J+\u0010F\u001a\u00020E2\u0006\u0010B\u001a\u00020A2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u00020\u00042\u0006\u0010H\u001a\u00020E2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010\u0003J=\u0010R\u001a\u00020\u00042\u0006\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\u000b¢\u0006\u0004\bR\u0010SJ)\u0010W\u001a\u00020\u00042\u0006\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020>2\b\u0010$\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010p\u001a\u00020]8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010o¨\u0006s"}, d2 = {"LWo/Bv3FS;", "LSj/AAnYcst;", "<init>", "()V", "", "ujRx4Hw0", "aIDER", "kNsovV", "gPR8wSDL", "zqnm7T", "ii763sXT", "", "ipoTitle", "mandateTitle", "r3XKhbvb", "(Ljava/lang/String;Ljava/lang/String;)V", "impInfo", "Landroid/text/Spanned;", "sxFvHXY", "(Ljava/lang/String;)Landroid/text/Spanned;", "k5jtefQd", "egPsQi", "kizXFy", "Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;", "uiError", "eYV4OT", "(Lnet/one97/paytm/upi/transaction/mandate/utils/Lx1jI;)V", "Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa;", "type", "cHqesYC", "(Lnet/one97/paytm/upi/transaction/mandate/utils/SFMiYa;)V", "", "show", "yuVF0a", "(Z)V", "LIo/W7Cnq5;", "data", "xdu68", "(LIo/W7Cnq5;)V", "eLTtT", "rVUZ0kT", "()Z", "LHj/Lx1jI;", "primaryUpdateTypeUI", "intentUpdateType", "verQq", "(LHj/Lx1jI;LHj/Lx1jI;)V", "flowname", "eeNMl", "(Ljava/lang/String;)V", "y2LsG", "iQdQxA", "l67YuttP", "wfoNLtWI", "zHXKq7", "bPMWP", "()Ljava/lang/String;", "oTNo2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "wPmIc", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "action", "eventLabel", "eventLabel2", "eventLabel3", "eventLabel4", "eventValue", "aDAs2Wj", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Lnet/one97/paytm/upi/databinding/Lx1jI;", "gmzPK", "Lnet/one97/paytm/upi/databinding/Lx1jI;", "_binding", "zYD7SXW6", "LHj/Lx1jI;", "updateType", "xINpNt2d", "primaryUpdateType", "LIo/HicDZW;", "fdmP9GD", "LIo/HicDZW;", "mandateItem", "Lnet/one97/paytm/upi/transaction/mandate/update/UpdateMandateViewModel;", "vskcqLTQ", "Lnet/one97/paytm/upi/transaction/mandate/update/UpdateMandateViewModel;", "updateMandateViewModel", "awwDYus", "()Lnet/one97/paytm/upi/databinding/Lx1jI;", "binding", "pz7TsV", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends Sj.AAnYcst {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public MandateItem mandateItem;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.Lx1jI _binding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public UpdateMandateViewModel updateMandateViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Hj.Lx1jI primaryUpdateType;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Hj.Lx1jI updateType;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Hj.Lx1jI.values().length];
            try {
                iArr[Hj.Lx1jI.RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Hj.Lx1jI.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Hj.Lx1jI.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Hj.Lx1jI.UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.values().length];
            try {
                iArr2[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[net.one97.paytm.upi.transaction.mandate.utils.Bv3FS.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[Ho.MY3jR.AAnYcst.values().length];
            try {
                iArr3[Ho.MY3jR.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            eLbhX59K = iArr3;
        }
    }

    /* JADX INFO: renamed from: Wo.Bv3FS$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(MandateItem mandateItem, Hj.Lx1jI updateType, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            Intrinsics.checkNotNullParameter(updateType, "updateType");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Bv3FS bv3FS = new Bv3FS();
            Bundle bundle = new Bundle();
            bundle.putSerializable("mandate_item", mandateItem);
            bundle.putSerializable("update_type", updateType);
            bv3FS.setArguments(bundle);
            bv3FS.show(fragmentManager, "");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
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

    public Bv3FS() {
        super(true, false);
    }

    public static final Unit b2Rm3GCi(Bv3FS bv3FS, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Hj.Lx1jI lx1jI = bv3FS.primaryUpdateType;
        Hj.Lx1jI lx1jI2 = null;
        if (lx1jI != null) {
            if (lx1jI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("primaryUpdateType");
                lx1jI = null;
            }
            Hj.Lx1jI lx1jI3 = bv3FS.updateType;
            if (lx1jI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateType");
            } else {
                lx1jI2 = lx1jI3;
            }
            bv3FS.verQq(lx1jI, lx1jI2);
        } else if (bv3FS.rVUZ0kT()) {
            UpdateMandateViewModel updateMandateViewModel = bv3FS.updateMandateViewModel;
            if (updateMandateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                updateMandateViewModel = null;
            }
            updateMandateViewModel.rOicYIrx(null);
            bv3FS.iQdQxA();
        } else {
            bv3FS.eeNMl("pause_mandate");
        }
        return Unit.INSTANCE;
    }

    private final String bPMWP() {
        Hj.Lx1jI lx1jI = this.updateType;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        return "/mt_ipo_mandate_payments_" + ZKBAd.dUI84(lx1jI.name()) + "_bottomsheet";
    }

    public static final Unit bbm3Ae8Q(Bv3FS bv3FS, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Hj.Lx1jI lx1jI = bv3FS.updateType;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        if (lx1jI == Hj.Lx1jI.CANCEL) {
            if (bv3FS.rVUZ0kT()) {
                UpdateMandateViewModel updateMandateViewModel = bv3FS.updateMandateViewModel;
                if (updateMandateViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                    updateMandateViewModel = null;
                }
                updateMandateViewModel.rOicYIrx(null);
                bv3FS.iQdQxA();
            } else {
                bv3FS.eeNMl("cancel_mandate");
            }
        }
        return Unit.INSTANCE;
    }

    public static final void dtqdTx(Bv3FS bv3FS, DatePicker datePicker, int i10, int i11, int i12) {
        UpdateMandateViewModel updateMandateViewModel = bv3FS.updateMandateViewModel;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        bv3FS.awwDYus().qLTwSRg.setText(updateMandateViewModel.lRish(i10, i11, i12));
        bv3FS.awwDYus().qLTwSRg.setTextColor(ExtensionsKt.ceTXybVl("#1d252d"));
        bv3FS.awwDYus().dNE3s.setBackgroundColor(ExtensionsKt.ceTXybVl("#dde5ed"));
        TextView dateError = bv3FS.awwDYus().xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(dateError, "dateError");
        ZKBAd.eszJ2B0a(dateError);
        bv3FS.wfoNLtWI();
    }

    public static final Unit eKMa02P(Bv3FS bv3FS, net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg gU39Hcg) {
        net.one97.paytm.upi.transaction.mandate.utils.Bv3FS bv3FSELbhX59K = gU39Hcg != null ? gU39Hcg.eLbhX59K() : null;
        int i10 = bv3FSELbhX59K == null ? -1 : AAnYcst.aXYSYCVY[bv3FSELbhX59K.ordinal()];
        if (i10 == 1) {
            bv3FS.yuVF0a(true);
        } else if (i10 == 2) {
            Object objEszJ2B0a = gU39Hcg.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            bv3FS.xdu68((MandateDefaultResponseModelPlugin) objEszJ2B0a);
        } else if (i10 == 3) {
            net.one97.paytm.upi.transaction.mandate.utils.Lx1jI lx1jIAXYSYCVY = gU39Hcg.aXYSYCVY();
            Intrinsics.checkNotNull(lx1jIAXYSYCVY);
            bv3FS.eYV4OT(lx1jIAXYSYCVY);
        }
        return Unit.INSTANCE;
    }

    private final void eLTtT() {
        awwDYus();
        awwDYus().zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Wo.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.xUx1Ru(this.njNibPNp, view);
            }
        });
        TextView primaryButton = awwDYus().nhkrxQ;
        Intrinsics.checkNotNullExpressionValue(primaryButton, "primaryButton");
        net.one97.paytm.upi.common.util.W7Cnq5.eLbhX59K(primaryButton, 500, new Function1() { // from class: Wo.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.b2Rm3GCi(this.njNibPNp, (View) obj);
            }
        });
        TextView secondaryButton = awwDYus().lxTJQA;
        Intrinsics.checkNotNullExpressionValue(secondaryButton, "secondaryButton");
        net.one97.paytm.upi.common.util.W7Cnq5.eLbhX59K(secondaryButton, 1000, new Function1() { // from class: Wo.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.bbm3Ae8Q(this.njNibPNp, (View) obj);
            }
        });
        TextView pauseDate = awwDYus().qLTwSRg;
        Intrinsics.checkNotNullExpressionValue(pauseDate, "pauseDate");
        net.one97.paytm.upi.common.util.W7Cnq5.eLbhX59K(pauseDate, 1000, new Function1() { // from class: Wo.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.nixfT0(this.njNibPNp, (View) obj);
            }
        });
        y2LsG();
        Hj.Lx1jI lx1jI = this.updateType;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        int i10 = AAnYcst.eszJ2B0a[lx1jI.ordinal()];
        if (i10 == 1) {
            gPR8wSDL();
            return;
        }
        if (i10 == 2) {
            zqnm7T();
        } else if (i10 == 3) {
            kNsovV();
        } else {
            if (i10 != 4) {
                return;
            }
            aIDER();
        }
    }

    private final void eYV4OT(net.one97.paytm.upi.transaction.mandate.utils.Lx1jI uiError) {
        yuVF0a(false);
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.MY3jR) {
            String strEszJ2B0a = ((net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.MY3jR) uiError).eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = getString(Gyx10a.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
            }
            Context context = getContext();
            if (context != null) {
                ExtensionsKt.nyeBEo(context, strEszJ2B0a, 1);
                return;
            }
            return;
        }
        if ((uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.C2066Lx1jI) || Intrinsics.areEqual(uiError, net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.GU39Hcg.eszJ2B0a)) {
            Context context2 = getContext();
            if (context2 != null) {
                ExtensionsKt.eTQUrp(context2, Gyx10a.error_fetching_profile_details, 1);
                return;
            }
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.HicDZW) {
            Context context3 = getContext();
            if (context3 != null) {
                ExtensionsKt.eTQUrp(context3, Gyx10a.no_connection, 1);
                return;
            }
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.XbU7b) {
            Context context4 = getContext();
            if (context4 != null) {
                String strEszJ2B0a2 = ((net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.XbU7b) uiError).eszJ2B0a();
                if (strEszJ2B0a2 == null) {
                    strEszJ2B0a2 = getString(Gyx10a.something_went_wrong);
                    Intrinsics.checkNotNullExpressionValue(strEszJ2B0a2, "getString(...)");
                }
                ExtensionsKt.nyeBEo(context4, strEszJ2B0a2, 1);
                return;
            }
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.JQAVH) {
            QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(getActivity(), new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), MandateConfirmationDetailActivity.class.getName(), null, "");
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.W7Cnq5) {
            Context context5 = getContext();
            if (context5 != null) {
                ExtensionsKt.eTQUrp(context5, Gyx10a.no_connection, 1);
                return;
            }
            return;
        }
        if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.RFQ3AA8) {
            eeNMl("mandate_proceed_to_pay");
        } else if (uiError instanceof net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst) {
            cHqesYC(((net.one97.paytm.upi.transaction.mandate.utils.Lx1jI.AAnYcst) uiError).eszJ2B0a());
        }
    }

    private final void eeNMl(String flowname) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new LNd998w(), true, true, flowname, "update_mandate_bottomsheet", "", "", null, null, null, 1792, null);
        }
    }

    private final void egPsQi() {
        Application application;
        FragmentActivity activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        UpdateMandateViewModel updateMandateViewModel = (UpdateMandateViewModel) new KpPYc30(fragmentActivityRequireActivity, new net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5(application)).eszJ2B0a(UpdateMandateViewModel.class);
        this.updateMandateViewModel = updateMandateViewModel;
        MandateItem mandateItem = null;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        Hj.Lx1jI lx1jI = this.updateType;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        MandateItem mandateItem2 = this.mandateItem;
        if (mandateItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem = mandateItem2;
        }
        updateMandateViewModel.lLajV96G(lx1jI, mandateItem);
        kizXFy();
    }

    private final void kizXFy() {
        UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
        UpdateMandateViewModel updateMandateViewModel2 = null;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        updateMandateViewModel.znIff().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: Wo.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.eKMa02P(this.njNibPNp, (net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg) obj);
            }
        }));
        UpdateMandateViewModel updateMandateViewModel3 = this.updateMandateViewModel;
        if (updateMandateViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
        } else {
            updateMandateViewModel2 = updateMandateViewModel3;
        }
        updateMandateViewModel2.getOpenSetMpinScreen().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: Wo.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.nZA6mbkU((Ho.MY3jR) obj);
            }
        }));
    }

    public static final Unit nZA6mbkU(Ho.MY3jR mY3jR) {
        if (AAnYcst.eLbhX59K[mY3jR.eLbhX59K().ordinal()] != 1) {
            O0DWnU.aXYSYCVY("PaytmTrace", "Forgot Mpin Error");
        }
        return Unit.INSTANCE;
    }

    public static final Unit nixfT0(Bv3FS bv3FS, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        bv3FS.l67YuttP();
        return Unit.INSTANCE;
    }

    private final String oTNo2() {
        Hj.Lx1jI lx1jI = this.updateType;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        return "/mt_upi_automatic_payments_" + ZKBAd.dUI84(lx1jI.name()) + "_bottomsheet";
    }

    private final boolean rVUZ0kT() {
        return ZTkvew3.gOqrBax(getContext());
    }

    public static final void xUx1Ru(Bv3FS bv3FS, View view) {
        bv3FS.dismiss();
        Zj.N1vNRFSd.eszJ2B0a.eLbhX59K();
    }

    public final void aDAs2Wj(String action, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventValue) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        if (mandateItem.checkIsIpoTxn()) {
            Qq2TyU2J.zDWsfFRp(requireContext(), "/IPO_Payment_Scheduled_Mandate_Section", action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, bPMWP(), "TPAP_UPI");
        } else {
            Qq2TyU2J.zDWsfFRp(requireContext(), "/Automatic_Scheduled_Payment_Section", action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, oTNo2(), "TPAP_UPI");
        }
    }

    public final void aIDER() {
        String string = getString(Gyx10a.ipo_update_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Gyx10a.mt_automatic_update_automatic_payment);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        r3XKhbvb(string, string2);
        awwDYus().nhkrxQ.setText(getString(Gyx10a.upi_proceed_automatic_payment));
        ii763sXT();
    }

    public final net.one97.paytm.upi.databinding.Lx1jI awwDYus() {
        net.one97.paytm.upi.databinding.Lx1jI lx1jI = this._binding;
        Intrinsics.checkNotNull(lx1jI);
        return lx1jI;
    }

    public final void cHqesYC(net.one97.paytm.upi.transaction.mandate.utils.SFMiYa type) {
        if (type instanceof net.one97.paytm.upi.transaction.mandate.utils.SFMiYa.AAnYcst) {
            TextView dateError = awwDYus().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(dateError, "dateError");
            ZKBAd.osx7Pl0E(dateError);
            awwDYus().dNE3s.setBackgroundColor(ExtensionsKt.ivfTYNl(this, net.one97.paytm.upi.HicDZW.error_separator_view_color));
        }
    }

    public final void gPR8wSDL() {
        this.updateType = Hj.Lx1jI.RESUME;
        UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
        MandateItem mandateItem = null;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        Hj.Lx1jI lx1jI = this.updateType;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        updateMandateViewModel.lAA5v0F(lx1jI);
        k5jtefQd();
        String string = getString(Gyx10a.ipo_resume_scheduled_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Gyx10a.mt_automatic_resume_automatic_payment);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        r3XKhbvb(string, string2);
        awwDYus().nhkrxQ.setText(getString(Gyx10a.upi_proceed_automatic_payment));
        TextView secondaryButton = awwDYus().lxTJQA;
        Intrinsics.checkNotNullExpressionValue(secondaryButton, "secondaryButton");
        ZKBAd.eszJ2B0a(secondaryButton);
        Context context = getContext();
        if (context != null) {
            TextView textView = awwDYus().ytgMq;
            int i10 = Gyx10a.mandate_update_resume_imp_mssg_desc;
            MandateItem mandateItem2 = this.mandateItem;
            if (mandateItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem2 = null;
            }
            String recurrence = mandateItem2.getRecurrence();
            MandateItem mandateItem3 = this.mandateItem;
            if (mandateItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem3 = null;
            }
            String strIvfTYNl = Oo.MY3jR.ivfTYNl(context, recurrence, mandateItem3.checkIsIpoTxn());
            MandateItem mandateItem4 = this.mandateItem;
            if (mandateItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem = mandateItem4;
            }
            textView.setText(getString(i10, strIvfTYNl, ZTkvew3.wtGiK9b(mandateItem.getValidityEndDate())));
        }
    }

    public final void iQdQxA() {
        Hj.Lx1jI lx1jI = this.updateType;
        MandateItem mandateItem = null;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        int i10 = AAnYcst.eszJ2B0a[lx1jI.ordinal()];
        if (i10 == 1) {
            Context contextRequireContext = requireContext();
            MandateItem mandateItem2 = this.mandateItem;
            if (mandateItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem2 = null;
            }
            String state = mandateItem2.getState();
            String str = state == null ? "" : state;
            MandateItem mandateItem3 = this.mandateItem;
            if (mandateItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem3 = null;
            }
            String vpa = mandateItem3.getPayee().getVpa();
            String str2 = vpa == null ? "" : vpa;
            MandateItem mandateItem4 = this.mandateItem;
            if (mandateItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem4 = null;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Section", "Resume_proceed_bottomsheet_clicked", str, "", "", str2, mandateItem4.getAmount(), "/mt_upi_automatic_payments_Resume_bottomsheet", "TPAP_UPI");
            Context contextRequireContext2 = requireContext();
            MandateItem mandateItem5 = this.mandateItem;
            if (mandateItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem5 = null;
            }
            String state2 = mandateItem5.getState();
            String str3 = state2 == null ? "" : state2;
            MandateItem mandateItem6 = this.mandateItem;
            if (mandateItem6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem6 = null;
            }
            String vpa2 = mandateItem6.getPayee().getVpa();
            String str4 = vpa2 == null ? "" : vpa2;
            MandateItem mandateItem7 = this.mandateItem;
            if (mandateItem7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem = mandateItem7;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext2, "/Automatic_Payment_Section", "Resume_proceed_bottomsheet_clicked", str3, "", "", str4, mandateItem.getAmount(), "/mt_upi_automatic_payments_payer-update_bottomsheet", "TPAP_UPI");
        } else if (i10 == 2) {
            Context contextRequireContext3 = requireContext();
            MandateItem mandateItem8 = this.mandateItem;
            if (mandateItem8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem8 = null;
            }
            String state3 = mandateItem8.getState();
            String str5 = state3 == null ? "" : state3;
            MandateItem mandateItem9 = this.mandateItem;
            if (mandateItem9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem9 = null;
            }
            String vpa3 = mandateItem9.getPayee().getVpa();
            String str6 = vpa3 == null ? "" : vpa3;
            MandateItem mandateItem10 = this.mandateItem;
            if (mandateItem10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem10 = null;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext3, "/Automatic_Payment_Section", "Pause_proceed_bottomsheet_clicked", str5, "", "", str6, mandateItem10.getAmount(), "/mt_upi_automatic_payments_pause_bottomsheet", "TPAP_UPI");
            Context contextRequireContext4 = requireContext();
            MandateItem mandateItem11 = this.mandateItem;
            if (mandateItem11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem11 = null;
            }
            String state4 = mandateItem11.getState();
            String str7 = state4 == null ? "" : state4;
            MandateItem mandateItem12 = this.mandateItem;
            if (mandateItem12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem12 = null;
            }
            String vpa4 = mandateItem12.getPayee().getVpa();
            String str8 = vpa4 == null ? "" : vpa4;
            MandateItem mandateItem13 = this.mandateItem;
            if (mandateItem13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem13 = null;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext4, "/Automatic_Payment_Section", "Pause_proceed_bottomsheet_clicked", str7, "", "", str8, mandateItem13.getAmount(), "/mt_upi_automatic_payments_payer-update_bottomsheet", "TPAP_UPI");
            Context contextRequireContext5 = requireContext();
            MandateItem mandateItem14 = this.mandateItem;
            if (mandateItem14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem14 = null;
            }
            String state5 = mandateItem14.getState();
            String str9 = state5 == null ? "" : state5;
            MandateItem mandateItem15 = this.mandateItem;
            if (mandateItem15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem15 = null;
            }
            String vpa5 = mandateItem15.getPayee().getVpa();
            String str10 = vpa5 == null ? "" : vpa5;
            MandateItem mandateItem16 = this.mandateItem;
            if (mandateItem16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem = mandateItem16;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext5, "/Automatic_Payment_Section", "Revoke_pause_bottomsheet_clicked", str9, "", "", str10, mandateItem.getAmount(), "/mt_upi_automatic_payments_payer-update_bottomsheet", "TPAP_UPI");
        } else if (i10 == 3) {
            Context contextRequireContext6 = requireContext();
            MandateItem mandateItem17 = this.mandateItem;
            if (mandateItem17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem17 = null;
            }
            String state6 = mandateItem17.getState();
            String str11 = state6 == null ? "" : state6;
            MandateItem mandateItem18 = this.mandateItem;
            if (mandateItem18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem18 = null;
            }
            String vpa6 = mandateItem18.getPayee().getVpa();
            String str12 = vpa6 == null ? "" : vpa6;
            MandateItem mandateItem19 = this.mandateItem;
            if (mandateItem19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem = mandateItem19;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext6, "/Automatic_Payment_Section", "Revoke_proceed_bottomsheet_clicked", str11, "", "", str12, mandateItem.getAmount(), "/mt_upi_automatic_payments_Revoke_bottomsheet", "TPAP_UPI");
        } else if (i10 == 4) {
            Context contextRequireContext7 = requireContext();
            MandateItem mandateItem20 = this.mandateItem;
            if (mandateItem20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem20 = null;
            }
            String state7 = mandateItem20.getState();
            String str13 = state7 == null ? "" : state7;
            MandateItem mandateItem21 = this.mandateItem;
            if (mandateItem21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem21 = null;
            }
            String vpa7 = mandateItem21.getPayee().getVpa();
            String str14 = vpa7 == null ? "" : vpa7;
            MandateItem mandateItem22 = this.mandateItem;
            if (mandateItem22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem = mandateItem22;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext7, "/Automatic_Payment_Section", "Payer-Update_proceed_bottomsheet_clicked", str13, "", "", str14, mandateItem.getAmount(), "/mt_upi_automatic_payments_payer-update_bottomsheet", "TPAP_UPI");
        }
        zHXKq7();
    }

    public final void ii763sXT() {
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem != null) {
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            Spanned spannedSxFvHXY = sxFvHXY(mandateItem.getImpInfo());
            if (spannedSxFvHXY == null || StringsKt.isBlank(spannedSxFvHXY)) {
                return;
            }
            awwDYus().ytgMq.setText(spannedSxFvHXY);
            TextView importantMessage = awwDYus().ytgMq;
            Intrinsics.checkNotNullExpressionValue(importantMessage, "importantMessage");
            ZKBAd.osx7Pl0E(importantMessage);
            TextView importantLabel = awwDYus().sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(importantLabel, "importantLabel");
            ZKBAd.osx7Pl0E(importantLabel);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, java.util.ArrayList, java.util.Collection] */
    public final void kNsovV() {
        String str;
        TextView secondaryButton = awwDYus().lxTJQA;
        Intrinsics.checkNotNullExpressionValue(secondaryButton, "secondaryButton");
        ZKBAd.osx7Pl0E(secondaryButton);
        k5jtefQd();
        String string = getString(Gyx10a.ipo_cancel_scheduled_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Gyx10a.mt_automatic_cancel_automatic_payment);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        r3XKhbvb(string, string2);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        MandateItem mandateItem = this.mandateItem;
        Unit unit = null;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        ?? operationsAllowed = mandateItem.getOperationsAllowed();
        if (operationsAllowed != 0) {
            if (operationsAllowed.size() == 1 && StringsKt.equals((String) operationsAllowed.get(0), "REVOKE_ALLOWED", true)) {
                objectRef.element = operationsAllowed;
            } else {
                ?? arrayList = new ArrayList();
                for (Object obj : (Iterable) operationsAllowed) {
                    if (!StringsKt.equals((String) obj, "REVOKE_ALLOWED", true)) {
                        arrayList.add(obj);
                    }
                }
                objectRef.element = arrayList;
            }
        }
        List list = (List) objectRef.element;
        if (list == null || (str = (String) CollectionsKt.firstOrNull(list)) == null) {
            TextView primaryButton = awwDYus().nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(primaryButton, "primaryButton");
            ZKBAd.eszJ2B0a(primaryButton);
        } else {
            UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
            if (updateMandateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                updateMandateViewModel = null;
            }
            Hj.Lx1jI lx1jIKHUok5hr = updateMandateViewModel.kHUok5hr(str);
            int i10 = lx1jIKHUok5hr == null ? -1 : AAnYcst.eszJ2B0a[lx1jIKHUok5hr.ordinal()];
            if (i10 == 1) {
                this.primaryUpdateType = Hj.Lx1jI.RESUME;
                awwDYus().nhkrxQ.setText(getString(Gyx10a.mt_automatic_resume_automatic_payment));
                Context context = getContext();
                if (context != null) {
                    TextView textView = awwDYus().ytgMq;
                    int i11 = Gyx10a.mandate_update_cancel_resume_imp_mssg_desc;
                    MandateItem mandateItem3 = this.mandateItem;
                    if (mandateItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                        mandateItem3 = null;
                    }
                    String recurrence = mandateItem3.getRecurrence();
                    MandateItem mandateItem4 = this.mandateItem;
                    if (mandateItem4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                        mandateItem4 = null;
                    }
                    String strIvfTYNl = Oo.MY3jR.ivfTYNl(context, recurrence, mandateItem4.checkIsIpoTxn());
                    MandateItem mandateItem5 = this.mandateItem;
                    if (mandateItem5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                    } else {
                        mandateItem2 = mandateItem5;
                    }
                    textView.setText(getString(i11, strIvfTYNl, ZTkvew3.wtGiK9b(mandateItem2.getValidityEndDate())));
                    unit = Unit.INSTANCE;
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    TextView primaryButton2 = awwDYus().nhkrxQ;
                    Intrinsics.checkNotNullExpressionValue(primaryButton2, "primaryButton");
                    ZKBAd.eszJ2B0a(primaryButton2);
                    awwDYus().ytgMq.setText(getString(Gyx10a.mandate_update_cancel_imp_mssg_desc));
                }
                unit = Unit.INSTANCE;
            } else {
                this.primaryUpdateType = Hj.Lx1jI.PAUSE;
                awwDYus().nhkrxQ.setText(getString(Gyx10a.mt_automatic_pause_automatic_payment));
                awwDYus().ytgMq.setText(getString(Gyx10a.mandate_update_cancel_pause_imp_mssg_desc));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                TextView primaryButton3 = awwDYus().nhkrxQ;
                Intrinsics.checkNotNullExpressionValue(primaryButton3, "primaryButton");
                ZKBAd.eszJ2B0a(primaryButton3);
            }
        }
        awwDYus().lxTJQA.setText(getString(Gyx10a.mt_automatic_cancel_automatic_payment));
    }

    public final void l67YuttP() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.f4bPf(activity);
        }
        Context context = getContext();
        if (context != null) {
            net.one97.paytm.upi.transaction.mandate.utils.AAnYcst aAnYcst = new net.one97.paytm.upi.transaction.mandate.utils.AAnYcst(context, new DatePickerDialog.OnDateSetListener() { // from class: Wo.Lx1jI
                @Override // android.app.DatePickerDialog.OnDateSetListener
                public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
                    Bv3FS.dtqdTx(this.njNibPNp, datePicker, i10, i11, i12);
                }
            }, Calendar.getInstance().get(1), Calendar.getInstance().get(2), Calendar.getInstance().get(5), false, 32, null);
            aAnYcst.getDatePicker().setMinDate(new Date().getTime());
            DatePicker datePicker = aAnYcst.getDatePicker();
            UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
            if (updateMandateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                updateMandateViewModel = null;
            }
            datePicker.setMaxDate(updateMandateViewModel.pYrsb());
            aAnYcst.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 80 && resultCode == -1) {
            UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
            if (updateMandateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
                updateMandateViewModel = null;
            }
            updateMandateViewModel.rOicYIrx(null);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        Zj.N1vNRFSd.eszJ2B0a.eLbhX59K();
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("mandate_item");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
            this.mandateItem = (MandateItem) serializable;
            Serializable serializable2 = arguments.getSerializable("update_type");
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.constants.UpdateType");
            this.updateType = (Hj.Lx1jI) serializable2;
        }
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = net.one97.paytm.upi.databinding.Lx1jI.eLbhX59K(inflater, container, false);
        ConstraintLayout root = awwDYus().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        egPsQi();
        eLTtT();
        ujRx4Hw0();
    }

    public final void r3XKhbvb(String ipoTitle, String mandateTitle) {
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            awwDYus().tEbMphw.setText(mandateTitle);
            return;
        }
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        if (mandateItem.checkIsIpoTxn()) {
            awwDYus().tEbMphw.setText(ipoTitle);
        } else {
            awwDYus().tEbMphw.setText(mandateTitle);
        }
    }

    public final Spanned sxFvHXY(String impInfo) {
        if (impInfo == null || StringsKt.isBlank(impInfo)) {
            return null;
        }
        return Html.fromHtml(impInfo, 0);
    }

    public final void verQq(Hj.Lx1jI primaryUpdateTypeUI, Hj.Lx1jI intentUpdateType) {
        if (intentUpdateType == Hj.Lx1jI.CANCEL) {
            int i10 = AAnYcst.eszJ2B0a[primaryUpdateTypeUI.ordinal()];
            if (i10 == 1) {
                gPR8wSDL();
                return;
            } else {
                if (i10 != 2) {
                    return;
                }
                zqnm7T();
                return;
            }
        }
        if (!rVUZ0kT()) {
            eeNMl("pause_mandate");
            return;
        }
        UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        updateMandateViewModel.rOicYIrx(null);
        iQdQxA();
    }

    @Override // Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.automatic_payment_btm_sheet_fragment;
    }

    public final void wfoNLtWI() {
        Hj.Lx1jI lx1jI = this.updateType;
        MandateItem mandateItem = null;
        if (lx1jI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI = null;
        }
        int i10 = AAnYcst.eszJ2B0a[lx1jI.ordinal()];
        if (i10 == 2) {
            Context contextRequireContext = requireContext();
            MandateItem mandateItem2 = this.mandateItem;
            if (mandateItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem2 = null;
            }
            String state = mandateItem2.getState();
            String str = state == null ? "" : state;
            MandateItem mandateItem3 = this.mandateItem;
            if (mandateItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem3 = null;
            }
            String vpa = mandateItem3.getPayee().getVpa();
            String str2 = vpa == null ? "" : vpa;
            MandateItem mandateItem4 = this.mandateItem;
            if (mandateItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem4 = null;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Section", "Pause_Validity_End_Date", str, "", "", str2, mandateItem4.getAmount(), "/mt_upi_automatic_payments_pause_bottomsheet", "TPAP_UPI");
        } else if (i10 == 4) {
            Context contextRequireContext2 = requireContext();
            MandateItem mandateItem5 = this.mandateItem;
            if (mandateItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem5 = null;
            }
            String state2 = mandateItem5.getState();
            String str3 = state2 == null ? "" : state2;
            MandateItem mandateItem6 = this.mandateItem;
            if (mandateItem6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem6 = null;
            }
            String vpa2 = mandateItem6.getPayee().getVpa();
            String str4 = vpa2 == null ? "" : vpa2;
            MandateItem mandateItem7 = this.mandateItem;
            if (mandateItem7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem7 = null;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext2, "/Automatic_Payment_Section", "Payer-Update_Validity_End_Date", str3, "", "", str4, mandateItem7.getAmount(), "/mt_upi_automatic_payments_payer-update_bottomsheet", "TPAP_UPI");
        }
        Hj.Lx1jI lx1jI2 = this.updateType;
        if (lx1jI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI2 = null;
        }
        String str5 = ZKBAd.dUI84(lx1jI2.name()) + "_proceed_bottomsheet_clicked";
        MandateItem mandateItem8 = this.mandateItem;
        if (mandateItem8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem = mandateItem8;
        }
        String vpa3 = mandateItem.getPayee().getVpa();
        aDAs2Wj(str5, "", "", "", vpa3 != null ? vpa3 : "", "");
    }

    public final void xdu68(MandateDefaultResponseModelPlugin data) {
        yuVF0a(false);
        MandatePostTransactionActivity.Companion companion = MandatePostTransactionActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        companion.eszJ2B0a(contextRequireContext, data, updateMandateViewModel.vY04b(), Hj.LNd998w.PAYER_UPDATE);
        dismissAllowingStateLoss();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void y2LsG() {
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        TextView textView = awwDYus().lw3QOa;
        String userName = mandateItem.getPayee().getUserName();
        textView.setText(userName != null ? ZKBAd.dUI84(userName) : null);
        awwDYus().xnFvJEz.setText(mandateItem.getPayee().getVpa());
        TextView textView2 = awwDYus().vo5p9AUA;
        String strZPJpxWz = net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateItem.getTransactionalAmount());
        Intrinsics.checkNotNullExpressionValue(strZPJpxWz, "formatNumber(...)");
        textView2.setText(ExtensionsKt.d3penA(strZPJpxWz));
        TextView textView3 = awwDYus().jac3rpKK;
        UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        String validityStartDate = mandateItem.getValidityStartDate();
        textView3.setText(updateMandateViewModel.hk3cm(validityStartDate != null ? Long.valueOf(Long.parseLong(validityStartDate)) : null));
        TextView textView4 = awwDYus().vskcqLTQ;
        UpdateMandateViewModel updateMandateViewModel2 = this.updateMandateViewModel;
        if (updateMandateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel2 = null;
        }
        String validityEndDate = mandateItem.getValidityEndDate();
        textView4.setText(updateMandateViewModel2.hk3cm(validityEndDate != null ? Long.valueOf(Long.parseLong(validityEndDate)) : null));
        Context context = getContext();
        if (context != null) {
            awwDYus().zigsCJW.setText(Oo.MY3jR.zDWsfFRp(context, mandateItem.getRecurrence(), mandateItem.checkIsIpoTxn()));
        }
        awwDYus().cOkM2.q1ORKN(mandateItem.getPayee().getImageUrl(), mandateItem.getPayee().getUserName(), "#00baf2");
    }

    public final void yuVF0a(boolean show) {
        Hj.Lx1jI lx1jI = null;
        if (show) {
            Hj.Lx1jI lx1jI2 = this.updateType;
            if (lx1jI2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateType");
            } else {
                lx1jI = lx1jI2;
            }
            if (lx1jI != Hj.Lx1jI.CANCEL) {
                awwDYus().nhkrxQ.setVisibility(4);
                FrameLayout proceedButtonLoaderParent = awwDYus().aunfN;
                Intrinsics.checkNotNullExpressionValue(proceedButtonLoaderParent, "proceedButtonLoaderParent");
                ZKBAd.osx7Pl0E(proceedButtonLoaderParent);
                net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(awwDYus().gzG2nSGx);
                return;
            }
            awwDYus().lxTJQA.setVisibility(4);
            FrameLayout secondaryButtonLoaderParent = awwDYus().unpHX;
            Intrinsics.checkNotNullExpressionValue(secondaryButtonLoaderParent, "secondaryButtonLoaderParent");
            ZKBAd.osx7Pl0E(secondaryButtonLoaderParent);
            net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(awwDYus().c7YX1WU9);
            awwDYus().nhkrxQ.setEnabled(false);
            return;
        }
        Hj.Lx1jI lx1jI3 = this.updateType;
        if (lx1jI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
        } else {
            lx1jI = lx1jI3;
        }
        if (lx1jI == Hj.Lx1jI.CANCEL) {
            TextView secondaryButton = awwDYus().lxTJQA;
            Intrinsics.checkNotNullExpressionValue(secondaryButton, "secondaryButton");
            ZKBAd.osx7Pl0E(secondaryButton);
            FrameLayout secondaryButtonLoaderParent2 = awwDYus().unpHX;
            Intrinsics.checkNotNullExpressionValue(secondaryButtonLoaderParent2, "secondaryButtonLoaderParent");
            ZKBAd.eszJ2B0a(secondaryButtonLoaderParent2);
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(awwDYus().c7YX1WU9);
        } else {
            TextView primaryButton = awwDYus().nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(primaryButton, "primaryButton");
            ZKBAd.osx7Pl0E(primaryButton);
            FrameLayout proceedButtonLoaderParent2 = awwDYus().aunfN;
            Intrinsics.checkNotNullExpressionValue(proceedButtonLoaderParent2, "proceedButtonLoaderParent");
            ZKBAd.eszJ2B0a(proceedButtonLoaderParent2);
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(awwDYus().gzG2nSGx);
        }
        awwDYus().nhkrxQ.setEnabled(true);
    }

    public final void zHXKq7() {
        MandateItem mandateItem = this.mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        if (mandateItem.checkIsIpoTxn()) {
            Hj.Lx1jI lx1jI = this.updateType;
            if (lx1jI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateType");
                lx1jI = null;
            }
            String str = ZKBAd.dUI84(lx1jI.name()) + "_proceed_bottomsheet_clicked";
            MandateItem mandateItem3 = this.mandateItem;
            if (mandateItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem2 = mandateItem3;
            }
            String vpa = mandateItem2.getPayee().getVpa();
            aDAs2Wj(str, "", "", "", vpa == null ? "" : vpa, "");
            return;
        }
        Hj.Lx1jI lx1jI2 = this.updateType;
        if (lx1jI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
            lx1jI2 = null;
        }
        String str2 = ZKBAd.dUI84(lx1jI2.name()) + "_proceed_bottomsheet_clicked";
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem2 = mandateItem4;
        }
        String vpa2 = mandateItem2.getPayee().getVpa();
        aDAs2Wj(str2, "", "", "", vpa2 == null ? "" : vpa2, "");
    }

    public final void zqnm7T() {
        this.updateType = Hj.Lx1jI.PAUSE;
        UpdateMandateViewModel updateMandateViewModel = this.updateMandateViewModel;
        Hj.Lx1jI lx1jI = null;
        if (updateMandateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateMandateViewModel");
            updateMandateViewModel = null;
        }
        Hj.Lx1jI lx1jI2 = this.updateType;
        if (lx1jI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateType");
        } else {
            lx1jI = lx1jI2;
        }
        updateMandateViewModel.lAA5v0F(lx1jI);
        k5jtefQd();
        String string = getString(Gyx10a.ipo_pause_scheduled_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(Gyx10a.pause_scheduled_payment);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        r3XKhbvb(string, string2);
        TextView pauseDateTitle = awwDYus().kEFka3;
        Intrinsics.checkNotNullExpressionValue(pauseDateTitle, "pauseDateTitle");
        ZKBAd.osx7Pl0E(pauseDateTitle);
        TextView pauseDate = awwDYus().qLTwSRg;
        Intrinsics.checkNotNullExpressionValue(pauseDate, "pauseDate");
        ZKBAd.osx7Pl0E(pauseDate);
        TextView secondaryButton = awwDYus().lxTJQA;
        Intrinsics.checkNotNullExpressionValue(secondaryButton, "secondaryButton");
        ZKBAd.eszJ2B0a(secondaryButton);
        awwDYus().nhkrxQ.setText(getString(Gyx10a.upi_proceed_automatic_payment));
        awwDYus().ytgMq.setText(getString(Gyx10a.mandate_update_pause_imp_mssg_desc));
    }

    private final void ujRx4Hw0() {
    }

    public final void k5jtefQd() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
