package net.one97.paytm;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.viewmodel.RemoteAppSettingViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010 R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010/\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*¨\u00060"}, d2 = {"Lnet/one97/paytm/XlD7V;", "Lsd/W7Cnq5;", "<init>", "()V", "", "getTheme", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "", "njNibPNp", "Z", "cancelClicked", "vo5p9AUA", "proceedClicked", "", "gmzPK", "Ljava/lang/String;", "POPUP_CANCEL_CLICKED", "zYD7SXW6", "PROCEED_CLICKED", "Landroid/widget/Button;", "xINpNt2d", "Landroid/widget/Button;", "getProceedBtn", "()Landroid/widget/Button;", "setProceedBtn", "(Landroid/widget/Button;)V", "proceedBtn", "fdmP9GD", "getCancelBtn", "setCancelBtn", "cancelBtn", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XlD7V extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Button cancelBtn;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean cancelClicked;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean proceedClicked;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Button proceedBtn;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String POPUP_CANCEL_CLICKED = "popup_cancel_clicked";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String PROCEED_CLICKED = "proceed_clicked";

    public static final void dxmdhl6(XlD7V xlD7V, View view) {
        RemoteAppSettingViewModel remoteAppSettingViewModelLdrPnFf5;
        xlD7V.proceedClicked = true;
        FragmentActivity activity = xlD7V.getActivity();
        AJRScanSettingsActivity aJRScanSettingsActivity = activity instanceof AJRScanSettingsActivity ? (AJRScanSettingsActivity) activity : null;
        if (aJRScanSettingsActivity != null && (remoteAppSettingViewModelLdrPnFf5 = aJRScanSettingsActivity.getMRemoteAppSettingViewModel()) != null) {
            remoteAppSettingViewModelLdrPnFf5.q621agW(true);
        }
        net.one97.paytm.gtm.LNd998w.tV9jQB5(xlD7V.getActivity(), "allow_remote_desktop_apps", xlD7V.PROCEED_CLICKED, "", "", "", "");
        xlD7V.dismiss();
    }

    public static final void oXxpXY(XlD7V xlD7V, View view) {
        RemoteAppSettingViewModel remoteAppSettingViewModelLdrPnFf5;
        xlD7V.cancelClicked = true;
        FragmentActivity activity = xlD7V.getActivity();
        AJRScanSettingsActivity aJRScanSettingsActivity = activity instanceof AJRScanSettingsActivity ? (AJRScanSettingsActivity) activity : null;
        if (aJRScanSettingsActivity != null && (remoteAppSettingViewModelLdrPnFf5 = aJRScanSettingsActivity.getMRemoteAppSettingViewModel()) != null) {
            remoteAppSettingViewModelLdrPnFf5.q621agW(false);
        }
        net.one97.paytm.gtm.LNd998w.tV9jQB5(xlD7V.getActivity(), "allow_remote_desktop_apps", xlD7V.POPUP_CANCEL_CLICKED, "", "", "", "");
        xlD7V.dismiss();
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.ProfileBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        if (this.proceedClicked || this.cancelClicked) {
            return;
        }
        net.one97.paytm.gtm.LNd998w.tV9jQB5(getActivity(), "allow_remote_desktop_apps", "popup_closed", "", "", "", "");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        View viewInflate = inflater.inflate(R.layout.layout_scan_settings_bottom_sheet, container, false);
        this.proceedBtn = (Button) viewInflate.findViewById(R.id.proceedBtn);
        this.cancelBtn = (Button) viewInflate.findViewById(R.id.cancelBtn);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button button = this.proceedBtn;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.T7aDR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XlD7V.dxmdhl6(this.njNibPNp, view2);
                }
            });
        }
        Button button2 = this.cancelBtn;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Acgsei
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    XlD7V.oXxpXY(this.njNibPNp, view2);
                }
            });
        }
    }
}
