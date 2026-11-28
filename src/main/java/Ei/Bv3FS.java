package Ei;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.phoenix.util.LksRT6;
import net.one97.paytm.phoenix.util.QChIE25g;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010$R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"LEi/Bv3FS;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroidx/fragment/app/VVpVRy;", "fragment", "", "yhZm6", "(Landroidx/fragment/app/VVpVRy;)V", "LFi/RFQ3AA8;", "bridgeCtx", "zQo6G", "(LFi/RFQ3AA8;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "", "njNibPNp", "Ljava/lang/String;", "appName", "vo5p9AUA", "redirectionScreen", "Lorg/json/JSONObject;", "gmzPK", "Lorg/json/JSONObject;", "data", "zYD7SXW6", "appUniqueId", "xINpNt2d", "LFi/RFQ3AA8;", "fdmP9GD", "stateToken", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "vskcqLTQ", "Lkotlin/Lazy;", "oXxpXY", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "pz7TsV", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String appName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Fi.RFQ3AA8 bridgeCtx;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int dNE3s = 8;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String redirectionScreen = "";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public JSONObject data = new JSONObject();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String appUniqueId = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String stateToken = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: Ei.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.tGEOvI2(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: Ei.Bv3FS$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bv3FS eszJ2B0a(String str, String redirectionScreen, JSONObject data, String appUniqueId, String stateToken) {
            Intrinsics.checkNotNullParameter(redirectionScreen, "redirectionScreen");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            Intrinsics.checkNotNullParameter(stateToken, "stateToken");
            Bv3FS bv3FS = new Bv3FS();
            Bundle bundle = new Bundle();
            bundle.putString("app_name", str);
            bundle.putString("redirection_screen", redirectionScreen);
            bundle.putString("data", data.toString());
            bundle.putString("app_unique_id", appUniqueId);
            bundle.putString("state_token", stateToken);
            bv3FS.setArguments(bundle);
            return bv3FS;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void oBgel(Bv3FS bv3FS, View view) {
        String str = bv3FS.redirectionScreen;
        switch (str.hashCode()) {
            case -761365752:
                if (str.equals("EmailScreen")) {
                    bv3FS.dismiss();
                    Gyx10a gyx10aEszJ2B0a = Gyx10a.INSTANCE.eszJ2B0a(bv3FS.stateToken, bv3FS.appName, bv3FS.data, bv3FS.appUniqueId);
                    gyx10aEszJ2B0a.wfoNLtWI(bv3FS.bridgeCtx);
                    bv3FS.yhZm6(gyx10aEszJ2B0a);
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Try Again Tapped", bv3FS.oXxpXY().getPhoenixContainerData().wtGiK9b(), bv3FS.oXxpXY().getPhoenixContainerData().eTQUrp(), bv3FS.oXxpXY().getPhoenixContainerData().jdF33N(), "Server Error", bv3FS.oXxpXY().getPhoenixContainerData().fk0tr());
                    break;
                }
                break;
            case -540973942:
                if (str.equals("EmailAccountLinked")) {
                    bv3FS.dismiss();
                    N1vNRFSd n1vNRFSdEszJ2B0a = N1vNRFSd.INSTANCE.eszJ2B0a(bv3FS.data, bv3FS.appUniqueId);
                    n1vNRFSdEszJ2B0a.egPsQi(bv3FS.bridgeCtx);
                    bv3FS.yhZm6(n1vNRFSdEszJ2B0a);
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Try Again Tapped", bv3FS.oXxpXY().getPhoenixContainerData().wtGiK9b(), bv3FS.oXxpXY().getPhoenixContainerData().eTQUrp(), bv3FS.oXxpXY().getPhoenixContainerData().jdF33N(), "Duplicate Email", bv3FS.oXxpXY().getPhoenixContainerData().fk0tr());
                    break;
                }
                break;
            case -230806697:
                if (str.equals("OTPScreen")) {
                    bv3FS.dismiss();
                    Jg4Z0Io9 jg4Z0Io9EszJ2B0a = Jg4Z0Io9.INSTANCE.eszJ2B0a(bv3FS.appName, bv3FS.data, bv3FS.appUniqueId);
                    jg4Z0Io9EszJ2B0a.aDAs2Wj(bv3FS.bridgeCtx);
                    bv3FS.yhZm6(jg4Z0Io9EszJ2B0a);
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Try Again Tapped", bv3FS.oXxpXY().getPhoenixContainerData().wtGiK9b(), bv3FS.oXxpXY().getPhoenixContainerData().eTQUrp(), bv3FS.oXxpXY().getPhoenixContainerData().jdF33N(), "Server Error", bv3FS.oXxpXY().getPhoenixContainerData().fk0tr());
                    break;
                }
                break;
            case 764778146:
                if (str.equals("UserNameUpdation")) {
                    bv3FS.dismiss();
                    N1vNRFSd n1vNRFSdEszJ2B0a2 = N1vNRFSd.INSTANCE.eszJ2B0a(bv3FS.data, bv3FS.appUniqueId);
                    n1vNRFSdEszJ2B0a2.egPsQi(bv3FS.bridgeCtx);
                    bv3FS.yhZm6(n1vNRFSdEszJ2B0a2);
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Try Again Tapped", bv3FS.oXxpXY().getPhoenixContainerData().wtGiK9b(), bv3FS.oXxpXY().getPhoenixContainerData().eTQUrp(), bv3FS.oXxpXY().getPhoenixContainerData().jdF33N(), "Server Error", bv3FS.oXxpXY().getPhoenixContainerData().fk0tr());
                    break;
                }
                break;
        }
    }

    private final PhoenixViewModel oXxpXY() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final PhoenixViewModel tGEOvI2(Bv3FS bv3FS) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(bv3FS));
    }

    private final void yhZm6(androidx.fragment.app.VVpVRy fragment) {
        if (!isAdded() || getParentFragmentManager().ixFdeR()) {
            return;
        }
        fragment.show(getParentFragmentManager(), fragment.getTag());
    }

    public static final void zECWbFJ(Bv3FS bv3FS, View view) {
        bv3FS.dismiss();
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.aXYSYCVY(false);
        }
        if (bv3FS.redirectionScreen.equals("EmailAccountLinked")) {
            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", bv3FS.oXxpXY().getPhoenixContainerData().wtGiK9b(), bv3FS.oXxpXY().getPhoenixContainerData().eTQUrp(), bv3FS.oXxpXY().getPhoenixContainerData().jdF33N(), "Duplicate Email", bv3FS.oXxpXY().getPhoenixContainerData().fk0tr());
        } else {
            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", bv3FS.oXxpXY().getPhoenixContainerData().wtGiK9b(), bv3FS.oXxpXY().getPhoenixContainerData().eTQUrp(), bv3FS.oXxpXY().getPhoenixContainerData().jdF33N(), "Server Error", bv3FS.oXxpXY().getPhoenixContainerData().fk0tr());
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.AppBottomSheetDialogTheme;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.aXYSYCVY(false);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.appName = arguments.getString("app_name");
            String string = arguments.getString("redirection_screen");
            if (string == null) {
                string = "";
            }
            this.redirectionScreen = string;
            String string2 = arguments.getString("data");
            if (string2 == null) {
                string2 = "{}";
            }
            this.data = new JSONObject(string2);
            String string3 = arguments.getString("app_unique_id");
            if (string3 == null) {
                string3 = "";
            }
            this.appUniqueId = string3;
            String string4 = arguments.getString("state_token");
            this.stateToken = string4 != null ? string4 : "";
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        QChIE25g.eszJ2B0a.uYRSwDm(bottomSheetDialog);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_error_screen, container, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvEmailVerificationStatus);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvErrorMessage);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.btnTryAgain);
        if (this.redirectionScreen.equals("EmailAccountLinked")) {
            textView.setText(getResources().getString(R.string.jr_h5_ErrorInUpdatingEmail));
            textView2.setText(getResources().getString(R.string.jr_h5_EmailLinkedToAnotherAccount));
            textView3.setVisibility(0);
        } else if (this.redirectionScreen.equals("OTPLimitExceeded")) {
            textView.setText(getResources().getString(R.string.jr_h5_OTPLimitExceededTitle));
            textView2.setText(getResources().getString(R.string.jr_h5_OTPLimitExceededMessage));
            textView3.setVisibility(8);
        } else {
            textView.setText(getResources().getString(R.string.jr_h5_SomethingWentWrong));
            textView2.setText(getResources().getString(R.string.jr_h5_serverConnectionFailed));
            textView3.setVisibility(0);
        }
        ((Button) viewInflate.findViewById(R.id.btnTryAgain)).setOnClickListener(new View.OnClickListener() { // from class: Ei.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.oBgel(this.njNibPNp, view);
            }
        });
        ((Button) viewInflate.findViewById(R.id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: Ei.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Bv3FS.zECWbFJ(this.njNibPNp, view);
            }
        });
        return viewInflate;
    }

    public final void zQo6G(Fi.RFQ3AA8 bridgeCtx) {
        this.bridgeCtx = bridgeCtx;
    }
}
