package p678w8;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytmbank.oauth.view.ProgressViewButton;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lw8/VVpVRy;", "Lw8/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "oXxpXY", "()Ljava/lang/String;", "zYD7SXW6", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VVpVRy extends AAnYcst {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w8.VVpVRy$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy eszJ2B0a() {
            return new VVpVRy();
        }

        public Companion() {
        }
    }

    public static final void eYV4OT(VVpVRy vVpVRy, View view) {
        AAnYcst.dxmdhl6(vVpVRy, false, "PHONE_STATE_PERMISSION_NOT_AVAILABLE", false, 5, null);
    }

    public static final void sxFvHXY(VVpVRy vVpVRy, View view) {
        AAnYcst.dxmdhl6(vVpVRy, false, null, false, 6, null);
        BankOauthDeBVM debApiViewModel = vVpVRy.getDebApiViewModel();
        if (debApiViewModel != null) {
            debApiViewModel.wsnPLH(new BankOauthDeBVM.XbU7b.MY3jR(true));
        }
    }

    @Override // p678w8.AAnYcst
    public String oXxpXY() {
        String simpleName = VVpVRy.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(GU39Hcg.fragment_permission_consent, container, false);
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ProgressViewButton) view.findViewById(W7Cnq5.btnActionCTA)).setOnClickListener(new View.OnClickListener() { // from class: w8.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VVpVRy.sxFvHXY(this.njNibPNp, view2);
            }
        });
        ((AppCompatImageView) view.findViewById(W7Cnq5.imgCross)).setOnClickListener(new View.OnClickListener() { // from class: w8.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VVpVRy.eYV4OT(this.njNibPNp, view2);
            }
        });
    }
}
