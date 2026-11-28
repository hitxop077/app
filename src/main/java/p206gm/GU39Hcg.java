package p206gm;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.storefront.utils.SFConstants;
import p237hm.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lgm/GU39Hcg;", "Lhm/QChIE25g;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "oXxpXY", "(Landroid/view/View;)V", "", "gmzPK", "Z", "isOverlapping", "()Z", "setOverlapping", "(Z)V", "zYD7SXW6", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GU39Hcg extends QChIE25g {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isOverlapping;

    public static final void zECWbFJ(GU39Hcg gU39Hcg) {
        Window window;
        Dialog dialog = gU39Hcg.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(JQAVH.color_translucent);
    }

    @Override // p237hm.QChIE25g
    public void oXxpXY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get("messages") : null;
        String str = obj instanceof String ? (String) obj : null;
        TextView textView = (TextView) view.findViewById(VVpVRy.messages);
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    @Override // p237hm.QChIE25g, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.isOverlapping) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.clearFlags(2);
            }
            new Handler().postDelayed(new Runnable() { // from class: gm.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.zECWbFJ(this.njNibPNp);
                }
            }, 300L);
        }
        return inflater.inflate(SFMiYa.content_dialog_alert_v8, container, false);
    }
}
