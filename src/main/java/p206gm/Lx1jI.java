package p206gm;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import g13xi.W7Cnq5;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.storefront.utils.SFConstants;
import p237hm.QChIE25g;
import p298jm.Bv3FS;
import p360lm.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0003R\u0018\u0010%\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lgm/Lx1jI;", "Lhm/QChIE25g;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "zECWbFJ", "(Landroid/content/DialogInterface$OnClickListener;)V", "Ljm/Bv3FS;", "gtmEventHelper", "tGEOvI2", "(Ljm/Bv3FS;)Lgm/Lx1jI;", "", "action", "oBgel", "(Ljava/lang/String;)Lgm/Lx1jI;", "v", "onClick", "(Landroid/view/View;)V", "onDestroyView", "gmzPK", "Ljava/lang/String;", "gtmCloseEventAction", "zYD7SXW6", "Ljm/Bv3FS;", "xINpNt2d", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Lx1jI extends QChIE25g {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String gtmCloseEventAction;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Bv3FS gtmEventHelper;

    /* JADX INFO: renamed from: gm.Lx1jI$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI aXYSYCVY(String str, boolean z10) {
            Lx1jI lx1jI = new Lx1jI();
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_HTML_MESSAGE", z10);
            bundle.putString("messages", str);
            lx1jI.setArguments(bundle);
            return lx1jI;
        }

        public final Lx1jI eszJ2B0a(String title, String str, String str2, List messages) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Lx1jI lx1jI = new Lx1jI();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("posbtntxt", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("negbtntxt", str2);
            }
            bundle.putSerializable("messages", (Serializable) messages);
            bundle.putInt("bullet_color", JQAVH.v8_recharge_bullet);
            lx1jI.setArguments(bundle);
            return lx1jI;
        }

        public Companion() {
        }
    }

    public final Lx1jI oBgel(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.gtmCloseEventAction = action;
        return this;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        View viewFindViewById = dialog != null ? dialog.findViewById(W7Cnq5.touch_outside) : null;
        View view = viewFindViewById != null ? viewFindViewById : null;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Override // p237hm.QChIE25g, android.view.View.OnClickListener
    public void onClick(View v10) {
        Dialog dialog;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.positive_button;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            Bv3FS bv3FS = this.gtmEventHelper;
            if (bv3FS != null) {
                Bv3FS.MY3jR.eszJ2B0a(bv3FS, this.gtmCloseEventAction, GU39Hcg.xINpNt2d.sMxPLer(), null, null, 12, null);
            }
        } else {
            int i11 = VVpVRy.close_button;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                Bv3FS bv3FS2 = this.gtmEventHelper;
                if (bv3FS2 != null) {
                    Bv3FS.MY3jR.eszJ2B0a(bv3FS2, this.gtmCloseEventAction, GU39Hcg.xINpNt2d.bsO5Vo(), null, null, 12, null);
                }
            } else {
                int i12 = W7Cnq5.touch_outside;
                if (numValueOf != null && numValueOf.intValue() == i12 && isAdded() && (dialog = getDialog()) != null && dialog.isShowing()) {
                    Bv3FS bv3FS3 = this.gtmEventHelper;
                    if (bv3FS3 != null) {
                        Bv3FS.MY3jR.eszJ2B0a(bv3FS3, this.gtmCloseEventAction, GU39Hcg.xINpNt2d.c1pvtY(), null, null, 12, null);
                    }
                    Dialog dialog2 = getDialog();
                    if (dialog2 != null) {
                        dialog2.cancel();
                        return;
                    }
                    return;
                }
            }
        }
        dismiss();
    }

    @Override // p237hm.QChIE25g, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(SFMiYa.content_dialog_message_list_v8, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.gtmCloseEventAction = null;
        this.gtmEventHelper = null;
        super.onDestroyView();
    }

    @Override // p237hm.QChIE25g, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("IS_HTML_MESSAGE", false)) {
            super.onViewCreated(view, savedInstanceState);
            return;
        }
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("messages") : null;
        if (net.one97.paytm.recharge.common.utils.JQAVH.aXYSYCVY(string)) {
            TextView textView = (TextView) view.findViewById(VVpVRy.htmlMessageTv);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(VVpVRy.contentLL);
            if (textView != null) {
                ExtensionsKt.qLLw0g(textView);
            }
            if (textView != null) {
                textView.setText(Html.fromHtml(string, 0));
            }
            if (textView != null) {
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            ((ImageView) view.findViewById(VVpVRy.close_button)).setOnClickListener(this);
            if (linearLayout != null) {
                ExtensionsKt.eszJ2B0a(linearLayout);
            }
        }
    }

    public final Lx1jI tGEOvI2(Bv3FS gtmEventHelper) {
        Intrinsics.checkNotNullParameter(gtmEventHelper, "gtmEventHelper");
        this.gtmEventHelper = gtmEventHelper;
        return this;
    }

    public final void zECWbFJ(DialogInterface.OnClickListener dialogInterface) {
        dxmdhl6(dialogInterface);
    }
}
