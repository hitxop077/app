package p678w8;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p619u8.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lw8/JQAVH;", "Lw8/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "oXxpXY", "()Ljava/lang/String;", "Lu8/N1vNRFSd;", "zYD7SXW6", "Lu8/N1vNRFSd;", "binding", "xINpNt2d", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JQAVH extends AAnYcst {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public N1vNRFSd binding;

    /* JADX INFO: renamed from: w8.JQAVH$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH aXYSYCVY() {
            return new JQAVH();
        }

        public Companion() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    public static final void sxFvHXY(JQAVH jqavh) {
        if (jqavh.isAdded()) {
            INSTANCE.eLbhX59K("Deb Success returned");
            AAnYcst.nZA6mbkU(jqavh, new BankOauthDeBVM.AAnYcst.GU39Hcg(null, 1, null), false, 2, null);
        }
    }

    @Override // p678w8.AAnYcst
    public String oXxpXY() {
        String simpleName = JQAVH.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        N1vNRFSd n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(inflater, container, false);
        this.binding = n1vNRFSdELbhX59K;
        if (n1vNRFSdELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            n1vNRFSdELbhX59K = null;
        }
        ConstraintLayout root = n1vNRFSdELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        INSTANCE.eLbhX59K("Deb Success launched");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: w8.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.sxFvHXY(this.njNibPNp);
            }
        }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
    }
}
