package net.one97.paytm.upi.transaction.paytmhome;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.GU39Hcg;
import net.one97.paytm.upi.transaction.paytmhome.UpiHomeQREducation;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/upi/transaction/paytmhome/UpiHomeQREducation;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/upi/databinding/GU39Hcg;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/GU39Hcg;", "nimiGA", "()Lnet/one97/paytm/upi/databinding/GU39Hcg;", "vo5p9AUA", "(Lnet/one97/paytm/upi/databinding/GU39Hcg;)V", "binding", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiHomeQREducation extends PaytmActivity {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public GU39Hcg binding;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.paytmhome.UpiHomeQREducation$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            activity.startActivity(new Intent(activity, (Class<?>) UpiHomeQREducation.class));
        }

        public Companion() {
        }
    }

    public static final void ldrPnFf5(UpiHomeQREducation upiHomeQREducation, View view) {
        upiHomeQREducation.finish();
    }

    public static final void njNibPNp(UpiHomeQREducation upiHomeQREducation, View view) {
        Qq2TyU2J.aXYSYCVY(upiHomeQREducation, "paytm_bhim_upi", "upi_education_dialog_click", "", "", "", "/bhim-upi/upi-education", "wallet");
        QChIE25g.zDWsfFRp().ivfTYNl().sVizei(upiHomeQREducation);
        upiHomeQREducation.finish();
    }

    public final GU39Hcg nimiGA() {
        GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vo5p9AUA(GU39Hcg.eLbhX59K(getLayoutInflater()));
        setContentView(nimiGA().getRoot());
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        nimiGA().zigsCJW.setText(UpiGTMLoader.pv6OM().gQqCm());
        nimiGA().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: bp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiHomeQREducation.ldrPnFf5(this.njNibPNp, view);
            }
        });
        nimiGA().i2VlO.setOnClickListener(new View.OnClickListener() { // from class: bp.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiHomeQREducation.njNibPNp(this.njNibPNp, view);
            }
        });
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(applicationContext).bJd1xA("TPAP_UPI", "/bhim-upi/upi-education"), JQAVH.eszJ2B0a.zPJpxWz(), null, 2, null), nimiGA().gmzPK, null, 2, null);
        Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "upi_education_dialog", "", "", "", "/bhim-upi/upi-education", "wallet");
    }

    public final void vo5p9AUA(GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<set-?>");
        this.binding = gU39Hcg;
    }
}
