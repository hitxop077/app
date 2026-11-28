package net.one97.paytm.passbook.base;

import Ac.HicDZW;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.NUIvmoc;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.storefront.modal.sfcommon.Item;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/passbook/base/RFQ3AA8;", "Lsd/W7Cnq5;", "<init>", "()V", "", "getTheme", "()I", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/LayoutInflater;", "onGetLayoutInflater", "(Landroid/os/Bundle;)Landroid/view/LayoutInflater;", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "onStart", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class RFQ3AA8 extends W7Cnq5 {
    public static final int $stable = 0;

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return BgOcqi.eszJ2B0a.osx7Pl0E() ? NUIvmoc.PassbookPaytmV3BottomSheetDialogThemeNight : NUIvmoc.PassbookPaytmV3BottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle savedInstanceState) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "onGetLayoutInflater(...)");
        LayoutInflater layoutInflaterCloneInContext = layoutInflaterOnGetLayoutInflater.cloneInContext(new ContextThemeWrapper(requireContext(), getTheme()));
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Context context;
        try {
            super.onStart();
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                dismissAllowingStateLoss();
                return;
            }
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (context = dialog2.getContext()) != null) {
                window.setNavigationBarColor(UvR31Td.dUI84(context, Bv3FS.surface4));
            }
            View decorView = window.getDecorView();
            if (decorView != null) {
                ZIAa4n.aXYSYCVY(window, decorView).zDWsfFRp(!BgOcqi.eszJ2B0a.osx7Pl0E());
            }
        } catch (WindowManager.BadTokenException e10) {
            HicDZW.zDWsfFRp(e10);
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.tV9jQB5()) {
            return;
        }
        try {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }
}
