package net.one97.paytm.passbook.uthdetails;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010!R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/Gyx10a;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "tGEOvI2", "permissionValue", "nZA6mbkU", "(Ljava/lang/String;)V", "ncaY0ovd", "eventAction", "zECWbFJ", "Landroidx/appcompat/widget/AppCompatImageView;", "njNibPNp", "Landroidx/appcompat/widget/AppCompatImageView;", "mCloseIcon", "vo5p9AUA", "mIcon", "Landroidx/appcompat/widget/AppCompatTextView;", "gmzPK", "Landroidx/appcompat/widget/AppCompatTextView;", "mTitle", "zYD7SXW6", "mSubtitle", "Landroidx/appcompat/widget/AppCompatButton;", "xINpNt2d", "Landroidx/appcompat/widget/AppCompatButton;", "mCta", "Lnet/one97/paytm/passbook/uthdetails/NUIvmoc;", "fdmP9GD", "Lnet/one97/paytm/passbook/uthdetails/NUIvmoc;", "locationPermissionListener", "vskcqLTQ", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Gyx10a extends net.one97.paytm.passbook.base.RFQ3AA8 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public NUIvmoc locationPermissionListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AppCompatTextView mTitle;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AppCompatImageView mCloseIcon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AppCompatImageView mIcon;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public AppCompatButton mCta;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AppCompatTextView mSubtitle;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Bv3FS.values().length];
            try {
                iArr[Bv3FS.PERMISSION_ACCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bv3FS.PERMISSION_GRANTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.Gyx10a$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a eszJ2B0a(Bv3FS permission, NUIvmoc nUIvmoc) {
            Intrinsics.checkNotNullParameter(permission, "permission");
            Gyx10a gyx10a = new Gyx10a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("PERMISSION", permission.name());
            gyx10a.setArguments(bundle);
            gyx10a.locationPermissionListener = nUIvmoc;
            return gyx10a;
        }

        public Companion() {
        }
    }

    public static final void eKMa02P(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior.from(frameLayout).setState(3);
        }
    }

    public static final Unit kizXFy(Gyx10a gyx10a) {
        gyx10a.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final Unit yhZm6(Gyx10a gyx10a) {
        gyx10a.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static final void zQo6G(Gyx10a gyx10a, View view) {
        gyx10a.zECWbFJ("Allow_access_clicked");
        NUIvmoc nUIvmoc = gyx10a.locationPermissionListener;
        if (nUIvmoc != null) {
            nUIvmoc.eszJ2B0a();
        }
        gyx10a.dismissAllowingStateLoss();
    }

    public final void nZA6mbkU(String permissionValue) {
        int i10 = AAnYcst.eszJ2B0a[Bv3FS.valueOf(permissionValue).ordinal()];
        if (i10 == 1) {
            tGEOvI2();
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ncaY0ovd();
        }
    }

    public final void ncaY0ovd() {
        AppCompatButton appCompatButton;
        AppCompatTextView appCompatTextView = this.mTitle;
        AppCompatImageView appCompatImageView = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            appCompatTextView = null;
        }
        net.one97.paytm.passbook.utility.FsJiNjAN.eszJ2B0a(appCompatTextView, Integer.valueOf(Ph.LNd998w.ivfTYNl(16)), Integer.valueOf(Ph.LNd998w.ivfTYNl(14)), Integer.valueOf(Ph.LNd998w.ivfTYNl(16)), Integer.valueOf(Ph.LNd998w.ivfTYNl(0)));
        AppCompatImageView appCompatImageView2 = this.mIcon;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIcon");
            appCompatImageView2 = null;
        }
        net.one97.paytm.passbook.utility.FsJiNjAN.eszJ2B0a(appCompatImageView2, 0, Integer.valueOf(Ph.LNd998w.ivfTYNl(20)), 0, 0);
        AppCompatTextView appCompatTextView2 = this.mTitle;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            appCompatTextView2 = null;
        }
        AppCompatTextView appCompatTextView3 = this.mTitle;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            appCompatTextView3 = null;
        }
        appCompatTextView2.setText(appCompatTextView3.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_location_permission_granted_title));
        AppCompatTextView appCompatTextView4 = this.mSubtitle;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitle");
            appCompatTextView4 = null;
        }
        AppCompatTextView appCompatTextView5 = this.mSubtitle;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitle");
            appCompatTextView5 = null;
        }
        appCompatTextView4.setText(appCompatTextView5.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_location_permission_granted_subtitle));
        AppCompatButton appCompatButton2 = this.mCta;
        if (appCompatButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCta");
            appCompatButton = null;
        } else {
            appCompatButton = appCompatButton2;
        }
        appCompatButton.setText(appCompatButton.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_location_permission_granted_cta_text));
        net.one97.paytm.passbook.utility.NUIvmoc.zPJpxWz(appCompatButton, 0L, new Function0() { // from class: net.one97.paytm.passbook.uthdetails.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.kizXFy(this.njNibPNp);
            }
        }, 1, null);
        AppCompatImageView appCompatImageView3 = this.mIcon;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIcon");
            appCompatImageView3 = null;
        }
        AppCompatImageView appCompatImageView4 = this.mIcon;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIcon");
            appCompatImageView4 = null;
        }
        appCompatImageView3.setImageDrawable(appCompatImageView4.getContext().getDrawable(net.one97.paytm.passbook.SFMiYa.passbook_location_permission_granted_icon));
        AppCompatImageView appCompatImageView5 = this.mCloseIcon;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseIcon");
        } else {
            appCompatImageView = appCompatImageView5;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.c1pvtY(appCompatImageView, false);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.passbook.uthdetails.SFMiYa
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Gyx10a.eKMa02P(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_uth_detail_location_permission, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String string;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("PERMISSION")) == null) {
            string = "";
        }
        if (Bv3FS.valueOf(string) == Bv3FS.PERMISSION_GRANTED) {
            zECWbFJ("location_granted_sheet_close");
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mCloseIcon = (AppCompatImageView) view.findViewById(net.one97.paytm.passbook.U080F.close_icon);
        this.mIcon = (AppCompatImageView) view.findViewById(net.one97.paytm.passbook.U080F.icon);
        this.mTitle = (AppCompatTextView) view.findViewById(net.one97.paytm.passbook.U080F.title);
        this.mSubtitle = (AppCompatTextView) view.findViewById(net.one97.paytm.passbook.U080F.subtitle);
        this.mCta = (AppCompatButton) view.findViewById(net.one97.paytm.passbook.U080F.cta);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("PERMISSION")) == null) {
            string = "";
        }
        nZA6mbkU(string);
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void tGEOvI2() {
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView = this.mTitle;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            appCompatTextView = null;
        }
        AppCompatTextView appCompatTextView2 = this.mTitle;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            appCompatTextView2 = null;
        }
        appCompatTextView.setText(appCompatTextView2.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_location_permission_access_title));
        AppCompatTextView appCompatTextView3 = this.mSubtitle;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitle");
            appCompatTextView3 = null;
        }
        AppCompatTextView appCompatTextView4 = this.mSubtitle;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubtitle");
            appCompatTextView4 = null;
        }
        appCompatTextView3.setText(appCompatTextView4.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_location_permission_access_subtitle));
        AppCompatButton appCompatButton = this.mCta;
        if (appCompatButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCta");
            appCompatButton = null;
        }
        appCompatButton.setText(appCompatButton.getContext().getString(net.one97.paytm.passbook.Gyx10a.passbook_location_permission_access_cta_text));
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthdetails.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.zQo6G(this.njNibPNp, view);
            }
        });
        AppCompatImageView appCompatImageView2 = this.mIcon;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIcon");
            appCompatImageView2 = null;
        }
        AppCompatImageView appCompatImageView3 = this.mIcon;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIcon");
            appCompatImageView3 = null;
        }
        appCompatImageView2.setImageDrawable(appCompatImageView3.getContext().getDrawable(net.one97.paytm.passbook.SFMiYa.passbook_location_permission_icon));
        AppCompatImageView appCompatImageView4 = this.mCloseIcon;
        if (appCompatImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseIcon");
            appCompatImageView = null;
        } else {
            appCompatImageView = appCompatImageView4;
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(appCompatImageView, false, 1, null);
        net.one97.paytm.passbook.utility.NUIvmoc.zPJpxWz(appCompatImageView, 0L, new Function0() { // from class: net.one97.paytm.passbook.uthdetails.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Gyx10a.yhZm6(this.njNibPNp);
            }
        }, 1, null);
    }

    public final void zECWbFJ(String eventAction) {
        net.one97.paytm.passbook.utility.CuakH3s9.eszJ2B0a.eszJ2B0a(getContext(), "uth_passbook", eventAction, null, null, "/uth_passbook_myaccounts/uth_details", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }
}
