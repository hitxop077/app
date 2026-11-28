package net.one97.paytm.passbook.uthdetails;

import Hg.RefundOrOriginalPaymentDetailsDto;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.utility.RoboTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010,R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010 \u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/JnxaAci;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", "initViews", "(Landroid/view/View;)V", "", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LMg/NUIvmoc;", "bottomSheetModel", "LMg/O5Z56VT6;", "zECWbFJ", "(LMg/NUIvmoc;)LMg/O5Z56VT6;", "zQo6G", "(LMg/NUIvmoc;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "njNibPNp", "Landroidx/appcompat/widget/AppCompatImageView;", "closeIcon", "Landroidx/recyclerview/widget/RecyclerView;", "vo5p9AUA", "Landroidx/recyclerview/widget/RecyclerView;", "detailsRV", "Lcom/paytm/utility/RoboTextView;", "gmzPK", "Lcom/paytm/utility/RoboTextView;", "titleTV", "zYD7SXW6", "amountSplitRV", "Lnet/one97/paytm/passbook/uthdetails/AAnYcst;", "xINpNt2d", "Lnet/one97/paytm/passbook/uthdetails/AAnYcst;", "listener", "fdmP9GD", "LMg/O5Z56VT6;", "Lnet/one97/paytm/passbook/uthdetails/adapter/Lx1jI;", "vskcqLTQ", "Lkotlin/Lazy;", "tGEOvI2", "()Lnet/one97/paytm/passbook/uthdetails/adapter/Lx1jI;", "uthDetailsBottomSheetAdapter", "pz7TsV", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JnxaAci extends net.one97.paytm.passbook.base.RFQ3AA8 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Mg.O5Z56VT6 bottomSheetModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RoboTextView titleTV;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AppCompatImageView closeIcon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RecyclerView detailsRV;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy uthDetailsBottomSheetAdapter = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.uthdetails.S9Hj6Bxi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JnxaAci.kizXFy(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public net.one97.paytm.passbook.uthdetails.AAnYcst listener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RecyclerView amountSplitRV;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements net.one97.paytm.passbook.uthdetails.adapter.Bv3FS {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.passbook.uthdetails.adapter.Bv3FS
        public void eszJ2B0a(RefundOrOriginalPaymentDetailsDto refundDetail) {
            Intrinsics.checkNotNullParameter(refundDetail, "refundDetail");
            net.one97.paytm.passbook.uthdetails.AAnYcst aAnYcst = JnxaAci.this.listener;
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a(refundDetail);
            }
            JnxaAci.this.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.JnxaAci$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JnxaAci eszJ2B0a(Mg.NUIvmoc bottomSheetItem, net.one97.paytm.passbook.uthdetails.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(bottomSheetItem, "bottomSheetItem");
            JnxaAci jnxaAci = new JnxaAci();
            Bundle bundle = new Bundle();
            bundle.putSerializable("BottomSheet Item", bottomSheetItem);
            jnxaAci.setArguments(bundle);
            jnxaAci.listener = aAnYcst;
            return jnxaAci;
        }

        public Companion() {
        }
    }

    private final void initViews(View view) {
        AppCompatImageView appCompatImageView;
        this.closeIcon = (AppCompatImageView) view.findViewById(net.one97.paytm.passbook.U080F.closeIcon);
        this.detailsRV = (RecyclerView) view.findViewById(net.one97.paytm.passbook.U080F.detailsRV);
        this.amountSplitRV = (RecyclerView) view.findViewById(net.one97.paytm.passbook.U080F.amountSplitRV);
        RoboTextView roboTextView = (RoboTextView) view.findViewById(net.one97.paytm.passbook.U080F.titleTV);
        this.titleTV = roboTextView;
        net.one97.paytm.passbook.utility.RNKsLmd rNKsLmd = net.one97.paytm.passbook.utility.RNKsLmd.eszJ2B0a;
        if (roboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTV");
            roboTextView = null;
        }
        Mg.O5Z56VT6 o5z56vt6 = this.bottomSheetModel;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetModel");
            o5z56vt6 = null;
        }
        rNKsLmd.ixFdeR(roboTextView, o5z56vt6.eszJ2B0a().getTitle());
        AppCompatImageView appCompatImageView2 = this.closeIcon;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeIcon");
            appCompatImageView = null;
        } else {
            appCompatImageView = appCompatImageView2;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.zPJpxWz(appCompatImageView, 0L, new Function0() { // from class: net.one97.paytm.passbook.uthdetails.SvaBAkIt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JnxaAci.yhZm6(this.njNibPNp);
            }
        }, 1, null);
    }

    public static final net.one97.paytm.passbook.uthdetails.adapter.Lx1jI kizXFy(JnxaAci jnxaAci) {
        Mg.O5Z56VT6 o5z56vt6 = jnxaAci.bottomSheetModel;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetModel");
            o5z56vt6 = null;
        }
        return new net.one97.paytm.passbook.uthdetails.adapter.Lx1jI(jnxaAci.new AAnYcst(), o5z56vt6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ncaY0ovd(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    public static final Unit yhZm6(JnxaAci jnxaAci) {
        jnxaAci.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.passbook.NUIvmoc.PassbookMaterialBottomSheetDialogTheme;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Mg.NUIvmoc nUIvmoc;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            nUIvmoc = new Mg.NUIvmoc("");
        } else {
            nUIvmoc = (Mg.NUIvmoc) (Build.VERSION.SDK_INT >= 33 ? arguments.getSerializable("BottomSheet Item", Mg.NUIvmoc.class) : (Mg.NUIvmoc) arguments.getSerializable("BottomSheet Item"));
            if (nUIvmoc == null) {
                nUIvmoc = new Mg.NUIvmoc("");
            }
        }
        this.bottomSheetModel = zECWbFJ(nUIvmoc);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.passbook.uthdetails.KeEzd6Yp
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                JnxaAci.ncaY0ovd(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_uth_detail_bottom_dialog, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        net.one97.paytm.passbook.uthdetails.AAnYcst aAnYcst = this.listener;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Mg.NUIvmoc nUIvmoc;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViews(view);
        Bundle arguments = getArguments();
        if (arguments == null) {
            nUIvmoc = new Mg.NUIvmoc("");
        } else {
            nUIvmoc = (Mg.NUIvmoc) (Build.VERSION.SDK_INT >= 33 ? arguments.getSerializable("BottomSheet Item", Mg.NUIvmoc.class) : (Mg.NUIvmoc) arguments.getSerializable("BottomSheet Item"));
            if (nUIvmoc == null) {
                nUIvmoc = new Mg.NUIvmoc("");
            }
        }
        zQo6G(nUIvmoc);
    }

    public final net.one97.paytm.passbook.uthdetails.adapter.Lx1jI tGEOvI2() {
        return (net.one97.paytm.passbook.uthdetails.adapter.Lx1jI) this.uthDetailsBottomSheetAdapter.getValue();
    }

    public final Mg.O5Z56VT6 zECWbFJ(Mg.NUIvmoc bottomSheetModel) {
        if (bottomSheetModel instanceof Mg.AXWzg4r) {
            return new Mg.O5Z56VT6(0, bottomSheetModel);
        }
        if (bottomSheetModel instanceof Mg.Gyx10a) {
            return new Mg.O5Z56VT6(1, bottomSheetModel);
        }
        return bottomSheetModel instanceof Mg.VI3TfJlk ? new Mg.O5Z56VT6(2, bottomSheetModel) : new Mg.O5Z56VT6(3, bottomSheetModel);
    }

    public final void zQo6G(Mg.NUIvmoc bottomSheetModel) {
        if (bottomSheetModel instanceof Mg.VI3TfJlk) {
            RecyclerView recyclerView = this.amountSplitRV;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountSplitRV");
                recyclerView = null;
            }
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(recyclerView, false, 1, null);
            net.one97.paytm.passbook.utility.NUIvmoc.nyeBEo(recyclerView, tGEOvI2());
            return;
        }
        RecyclerView recyclerView2 = this.detailsRV;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailsRV");
            recyclerView2 = null;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(recyclerView2, false, 1, null);
        net.one97.paytm.passbook.utility.NUIvmoc.nyeBEo(recyclerView2, tGEOvI2());
    }
}
