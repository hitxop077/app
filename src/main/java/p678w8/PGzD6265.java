package p678w8;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.oauth.utils.OAuthUtils;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p619u8.GU39Hcg;
import p765z8.Bv3FS;
import p765z8.InitiateDebAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#¨\u0006+"}, d2 = {"Lw8/PGzD6265;", "Lw8/AAnYcst;", "<init>", "()V", "", "initView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz8/W7Cnq5;", "initSmsData", "kizXFy", "(Lz8/W7Cnq5;)V", "", "isLoading", "awwDYus", "(Z)V", "", "oXxpXY", "()Ljava/lang/String;", "tF6en9aP", "Lu8/GU39Hcg;", "zYD7SXW6", "Lu8/GU39Hcg;", "binding", "xINpNt2d", "Ljava/lang/String;", "ssId", "fdmP9GD", "iccId", "vskcqLTQ", "carrier", "pz7TsV", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PGzD6265 extends AAnYcst {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public GU39Hcg binding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String ssId = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String iccId = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String carrier = "";

    /* JADX INFO: renamed from: w8.PGzD6265$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PGzD6265 aXYSYCVY() {
            return new PGzD6265();
        }

        public Companion() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    public static final void eYV4OT(PGzD6265 pGzD6265, View view) {
        pGzD6265.tF6en9aP();
    }

    private final void initView() {
        String string;
        String string2;
        String string3;
        GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39Hcg = null;
        }
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("key_extra_ssid")) == null) {
            string = "";
        }
        this.ssId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("key_extra_icc_id")) == null) {
            string2 = "";
        }
        this.iccId = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("key_extra_carrier")) != null) {
            str = string3;
        }
        this.carrier = str;
        INSTANCE.eLbhX59K("ssId: " + this.ssId + ", iccId: " + this.iccId + ", carrier: " + str);
        gU39Hcg.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: w8.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGzD6265.sxFvHXY(this.njNibPNp, view);
            }
        });
        gU39Hcg.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: w8.IMpOqqn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PGzD6265.eYV4OT(this.njNibPNp, view);
            }
        });
    }

    public static final void sxFvHXY(PGzD6265 pGzD6265, View view) {
        AAnYcst.dxmdhl6(pGzD6265, false, "SMS_SENDING_FAILED", false, 5, null);
    }

    @Override // p678w8.AAnYcst
    public void awwDYus(boolean isLoading) {
        GU39Hcg gU39Hcg = this.binding;
        if (gU39Hcg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39Hcg = null;
        }
        if (isLoading) {
            gU39Hcg.gmzPK.zPJpxWz();
        } else {
            gU39Hcg.gmzPK.qLLw0g();
        }
    }

    @Override // p678w8.AAnYcst
    public void kizXFy(InitiateDebAPIModel initSmsData) {
        Intrinsics.checkNotNullParameter(initSmsData, "initSmsData");
        Bv3FS bv3FS = new Bv3FS(getMobile(), this.ssId, this.iccId, this.carrier, null, null, 48, null);
        INSTANCE.eLbhX59K("initSmsData: " + initSmsData + ", inputData: " + bv3FS);
        AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.W7Cnq5(initSmsData, bv3FS), false, 2, null);
    }

    @Override // p678w8.AAnYcst
    public String oXxpXY() {
        String simpleName = PGzD6265.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        GU39Hcg gU39HcgELbhX59K = GU39Hcg.eLbhX59K(inflater, container, false);
        this.binding = gU39HcgELbhX59K;
        if (gU39HcgELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gU39HcgELbhX59K = null;
        }
        ConstraintLayout root = gU39HcgELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    public final void tF6en9aP() {
        if (isAdded()) {
            OAuthUtils oAuthUtils = OAuthUtils.eszJ2B0a;
            if (oAuthUtils.osx7Pl0E(requireContext())) {
                AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.MY3jR.aXYSYCVY), false, 2, null);
                return;
            }
            if (!oAuthUtils.qLLw0g()) {
                AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.W7Cnq5.aXYSYCVY), false, 2, null);
                return;
            }
            if (!PBNetworkAppUtility.isNetworkAvailable(requireContext())) {
                AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.C1272N1vNRFSd.aXYSYCVY), false, 2, null);
                return;
            }
            INSTANCE.eLbhX59K("Retry with ssId: " + this.ssId + ", iccId: " + this.iccId + ", carrier: " + this.carrier);
            tGEOvI2(this.ssId, this.iccId, this.carrier);
        }
    }
}
