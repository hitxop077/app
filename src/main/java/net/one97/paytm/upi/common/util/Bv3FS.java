package net.one97.paytm.upi.common.util;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 42\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010!R\u0016\u0010*\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010!R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u00102¨\u00067"}, d2 = {"Lnet/one97/paytm/upi/common/util/Bv3FS;", "Lsd/W7Cnq5;", "<init>", "()V", "", "zECWbFJ", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "getTheme", "()I", "onDestroy", "Lnet/one97/paytm/upi/common/util/Bv3FS$AAnYcst;", "onItemClick", "zQo6G", "(Lnet/one97/paytm/upi/common/util/Bv3FS$AAnYcst;)V", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "tGEOvI2", "njNibPNp", "Lnet/one97/paytm/upi/common/util/Bv3FS$AAnYcst;", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "tvReEnterMpin", "gmzPK", "tvCreateNewMpin", "zYD7SXW6", "primaryButton", "xINpNt2d", "secondaryButton", "fdmP9GD", "title", "Landroidx/constraintlayout/widget/Group;", "vskcqLTQ", "Landroidx/constraintlayout/widget/Group;", "groupReEnterPin", "pz7TsV", "createUpiPinGroup", "dNE3s", "Ljava/lang/String;", "SHOW_WITHOUT_RE_ENTER", "i2VlO", "AAnYcst", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final String SHOW_WITHOUT_RE_ENTER = "show_without_re_enter";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView tvCreateNewMpin;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AAnYcst onItemClick;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Group createUpiPinGroup;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView tvReEnterMpin;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Group groupReEnterPin;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView secondaryButton;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView primaryButton;

    /* JADX INFO: renamed from: net.one97.paytm.upi.common.util.Bv3FS$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(AAnYcst onItemClick, FragmentManager fragmentManager, boolean z10) {
            Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Fragment fragmentIQPti = fragmentManager.iQPti(Reflection.getOrCreateKotlinClass(Bv3FS.class).getSimpleName());
            if (fragmentIQPti == null) {
                Bv3FS bv3FS = new Bv3FS();
                bv3FS.zQo6G(onItemClick);
                Bundle bundle = new Bundle();
                bundle.putBoolean(bv3FS.SHOW_WITHOUT_RE_ENTER, z10);
                bv3FS.setArguments(bundle);
                bv3FS.show(fragmentManager, Reflection.getOrCreateKotlinClass(Bv3FS.class).getSimpleName());
                return;
            }
            if (fragmentIQPti instanceof Bv3FS) {
                Bv3FS bv3FS2 = (Bv3FS) fragmentIQPti;
                if (bv3FS2.isVisible()) {
                    bv3FS2.dismiss();
                }
            }
        }

        public Companion() {
        }
    }

    public static final void eKMa02P(Bv3FS bv3FS, View view) {
        bv3FS.zECWbFJ();
    }

    public static final void kizXFy(Bv3FS bv3FS, View view) {
        AAnYcst aAnYcst = bv3FS.onItemClick;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
        bv3FS.zECWbFJ();
    }

    public static final void nZA6mbkU(AAnYcst aAnYcst, FragmentManager fragmentManager, boolean z10) {
        INSTANCE.eszJ2B0a(aAnYcst, fragmentManager, z10);
    }

    public static final void ncaY0ovd(Bv3FS bv3FS, View view) {
        AAnYcst aAnYcst = bv3FS.onItemClick;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
        bv3FS.zECWbFJ();
    }

    public static final void yhZm6(Bv3FS bv3FS, View view) {
        AAnYcst aAnYcst = bv3FS.onItemClick;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K();
        }
        bv3FS.zECWbFJ();
    }

    private final void zECWbFJ() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() || !isAdded()) {
                return;
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.upi.NUIvmoc.MoneyTransferBottomSheetDialogStyle;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        AAnYcst aAnYcst = this.onItemClick;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.onItemClick = null;
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        TextView textView = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.upi.SFMiYa.bottom_sheet_incorrect_upi_pin, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), R.color.transparent));
        this.tvReEnterMpin = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.reEnterUpiPin);
        this.tvCreateNewMpin = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.createNewPin);
        this.primaryButton = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.primaryButton);
        this.secondaryButton = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.secondaryButton);
        this.title = (TextView) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.tvTitle);
        this.groupReEnterPin = (Group) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.reEnterUpiPinGroup);
        this.createUpiPinGroup = (Group) viewInflate.findViewById(net.one97.paytm.upi.Bv3FS.createUpiPinGroup);
        TextView textView2 = this.tvReEnterMpin;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvReEnterMpin");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.common.util.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.yhZm6(this.njNibPNp, view);
            }
        });
        TextView textView3 = this.tvCreateNewMpin;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCreateNewMpin");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.common.util.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.ncaY0ovd(this.njNibPNp, view);
            }
        });
        TextView textView4 = this.primaryButton;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryButton");
            textView4 = null;
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.common.util.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.kizXFy(this.njNibPNp, view);
            }
        });
        TextView textView5 = this.secondaryButton;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("secondaryButton");
        } else {
            textView = textView5;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.common.util.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.eKMa02P(this.njNibPNp, view);
            }
        });
        tGEOvI2();
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.tV9jQB5() || manager.ixFdeR()) {
            return;
        }
        super.show(manager, tag);
    }

    public final void tGEOvI2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            TextView textView = null;
            if (arguments.getBoolean(this.SHOW_WITHOUT_RE_ENTER)) {
                Group group = this.groupReEnterPin;
                if (group == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupReEnterPin");
                    group = null;
                }
                group.setVisibility(8);
                Group group2 = this.createUpiPinGroup;
                if (group2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("createUpiPinGroup");
                    group2 = null;
                }
                group2.setVisibility(0);
                TextView textView2 = this.title;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("title");
                } else {
                    textView = textView2;
                }
                textView.setText(getString(net.one97.paytm.upi.Gyx10a.upi_incorrect_mpin_added_many_times));
                return;
            }
            Group group3 = this.groupReEnterPin;
            if (group3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupReEnterPin");
                group3 = null;
            }
            group3.setVisibility(0);
            Group group4 = this.createUpiPinGroup;
            if (group4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createUpiPinGroup");
                group4 = null;
            }
            group4.setVisibility(8);
            TextView textView3 = this.title;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
            } else {
                textView = textView3;
            }
            textView.setText(getString(net.one97.paytm.upi.Gyx10a.the_upi_pin_you_have_entered_is_incorrect));
        }
    }

    public final void zQo6G(AAnYcst onItemClick) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.onItemClick = onItemClick;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY();

        void eLbhX59K();

        void eszJ2B0a();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public static void eszJ2B0a(AAnYcst aAnYcst) {
            }
        }
    }
}
