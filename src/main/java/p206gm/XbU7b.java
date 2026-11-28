package p206gm;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.storefront.utils.SFConstants;
import p237hm.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010\u0014\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b\u0014\u0010%\"\u0004\b&\u0010\u0016R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lgm/XbU7b;", "Lhm/QChIE25g;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "oXxpXY", "(Landroid/view/View;)V", "", "isOverlapping", "kizXFy", "(Z)V", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "ncaY0ovd", "(Landroid/content/DialogInterface$OnClickListener;)V", "Landroid/content/DialogInterface$OnDismissListener;", "dialogDismissListener", "yhZm6", "(Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "gmzPK", "Z", "()Z", "setOverlapping", "zYD7SXW6", "Landroid/content/DialogInterface$OnDismissListener;", "xINpNt2d", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XbU7b extends QChIE25g {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isOverlapping;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public DialogInterface.OnDismissListener dialogDismissListener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String fdmP9GD = "refund_amt";
    public static String vskcqLTQ = "confirmation_msg";

    /* JADX INFO: renamed from: gm.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return XbU7b.fdmP9GD;
        }

        public final XbU7b eLbhX59K(String title, String positiveButtontext, String str, String messages, String confirmationMsg, String str2) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(positiveButtontext, "positiveButtontext");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(confirmationMsg, "confirmationMsg");
            XbU7b xbU7b = new XbU7b();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            if (!TextUtils.isEmpty(positiveButtontext)) {
                bundle.putString("posbtntxt", positiveButtontext);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("negbtntxt", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString(aXYSYCVY(), str2);
            }
            if (!TextUtils.isEmpty(confirmationMsg)) {
                bundle.putString(eszJ2B0a(), confirmationMsg);
            }
            bundle.putSerializable("messages", messages);
            bundle.putInt("bullet_color", JQAVH.v8_recharge_bullet);
            xbU7b.setArguments(bundle);
            return xbU7b;
        }

        public final String eszJ2B0a() {
            return XbU7b.vskcqLTQ;
        }

        public Companion() {
        }
    }

    public static final void zQo6G(XbU7b xbU7b) {
        Window window;
        Dialog dialog = xbU7b.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawableResource(JQAVH.color_translucent);
    }

    public final void kizXFy(boolean isOverlapping) {
        this.isOverlapping = isOverlapping;
    }

    public final void ncaY0ovd(DialogInterface.OnClickListener dialogInterface) {
        dxmdhl6(dialogInterface);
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
            new Handler().postDelayed(new Runnable() { // from class: gm.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.zQo6G(this.njNibPNp);
                }
            }, 300L);
        }
        return inflater.inflate(SFMiYa.fragment_cancel_insurence_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.dialogDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // p237hm.QChIE25g, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString(fdmP9GD)) == null) {
            string = "";
        }
        String strC1pvtY = AL02fFI.c1pvtY(string, true);
        if (TextUtils.isEmpty(strC1pvtY)) {
            TextView textView = (TextView) view.findViewById(VVpVRy.tv_refund_amt_num);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) view.findViewById(VVpVRy.tv_refund_amt);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        TextView textView3 = (TextView) view.findViewById(VVpVRy.tv_refund_amt_num);
        if (textView3 != null) {
            textView3.setText("₹" + strC1pvtY);
        }
        TextView textView4 = (TextView) view.findViewById(VVpVRy.tv_message_sub);
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString(vskcqLTQ)) != null) {
            str = string2;
        }
        textView4.setText(str);
    }

    public final void yhZm6(DialogInterface.OnDismissListener dialogDismissListener) {
        this.dialogDismissListener = dialogDismissListener;
    }
}
