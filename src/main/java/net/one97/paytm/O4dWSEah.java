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
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lnet/one97/paytm/O4dWSEah;", "Lsd/W7Cnq5;", "<init>", "()V", "", "getTheme", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "", "njNibPNp", "Z", "getOkClicked", "()Z", "dxmdhl6", "(Z)V", "okClicked", "", "vo5p9AUA", "Ljava/lang/String;", "OKAY_CLICKED", "Landroid/widget/Button;", "gmzPK", "Landroid/widget/Button;", "getRecorderOkBtn", "()Landroid/widget/Button;", "setRecorderOkBtn", "(Landroid/widget/Button;)V", "recorderOkBtn", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O4dWSEah extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Button recorderOkBtn;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean okClicked;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String OKAY_CLICKED = "Okay_clicked";

    public static final void wPmIc(O4dWSEah o4dWSEah, View view) {
        o4dWSEah.okClicked = true;
        FragmentActivity activity = o4dWSEah.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.AJRScreenRecordingActivity");
        C6.AAnYcst aAnYcstFdmP9GD = ((AJRScreenRecordingActivity) activity).fdmP9GD();
        aAnYcstFdmP9GD.eImdmIyv(p497q7.SFMiYa.SCREEN_DISABLE_RECORDING, false, true);
        aAnYcstFdmP9GD.nyeBEo(p497q7.SFMiYa.SCREEN_ENABLE_TIME, Calendar.getInstance().getTimeInMillis(), true);
        FragmentActivity activity2 = o4dWSEah.getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.AJRScreenRecordingActivity");
        ((AJRScreenRecordingActivity) activity2).gmzPK(1800000L);
        net.one97.paytm.gtm.LNd998w.tV9jQB5(o4dWSEah.getActivity(), "allow_screen_recording", o4dWSEah.OKAY_CLICKED, "", "", "", "");
        o4dWSEah.dismiss();
    }

    public final void dxmdhl6(boolean z10) {
        this.okClicked = z10;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.ProfileBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        if (this.okClicked) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.AJRScreenRecordingActivity");
        ((AJRScreenRecordingActivity) activity).vo5p9AUA();
        net.one97.paytm.gtm.LNd998w.tV9jQB5(getActivity(), "allow_screen_recording", "popup_closed", "", "", "", "");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        View viewInflate = inflater.inflate(R.layout.screen_recorder_bottom_sheet, container, false);
        this.recorderOkBtn = (Button) viewInflate.findViewById(R.id.recorderOkBtn);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button button = this.recorderOkBtn;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.Xz7dCg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    O4dWSEah.wPmIc(this.njNibPNp, view2);
                }
            });
        }
    }
}
