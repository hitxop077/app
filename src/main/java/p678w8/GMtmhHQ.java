package p678w8;

import C8.RFQ3AA8;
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
import p498q8.JQAVH;
import p619u8.HicDZW;
import p765z8.Bv3FS;
import p765z8.InitiateDebAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010(\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#¨\u0006+"}, d2 = {"Lw8/GMtmhHQ;", "Lw8/AAnYcst;", "<init>", "()V", "", "initView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz8/W7Cnq5;", "initSmsData", "kizXFy", "(Lz8/W7Cnq5;)V", "", "isLoading", "awwDYus", "(Z)V", "", "oXxpXY", "()Ljava/lang/String;", "xdu68", "Lu8/HicDZW;", "zYD7SXW6", "Lu8/HicDZW;", "binding", "xINpNt2d", "Ljava/lang/String;", "ssId", "fdmP9GD", "iccId", "vskcqLTQ", "carrier", "pz7TsV", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GMtmhHQ extends AAnYcst {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public HicDZW binding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String ssId = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String iccId = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String carrier = "";

    /* JADX INFO: renamed from: w8.GMtmhHQ$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GMtmhHQ aXYSYCVY() {
            return new GMtmhHQ();
        }

        public Companion() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    public static final void eYV4OT(GMtmhHQ gMtmhHQ, View view) {
        gMtmhHQ.xdu68();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    private final void initView() {
        String string;
        String string2;
        String string3;
        String string4;
        HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("deb_error_msg")) == null) {
            string = getString(JQAVH.sms_verification_failed_msg);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (string.length() == 0) {
                string = getString(JQAVH.sms_verification_failed_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (string == null) {
                string = getString(JQAVH.sms_verification_failed_msg);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        String str = string;
        Bundle arguments2 = getArguments();
        String str2 = "";
        if (arguments2 == null || (string2 = arguments2.getString("key_extra_ssid")) == null) {
            string2 = "";
        }
        this.ssId = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("key_extra_icc_id")) == null) {
            string3 = "";
        }
        this.iccId = string3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string4 = arguments4.getString("key_extra_carrier")) != null) {
            str2 = string4;
        }
        this.carrier = str2;
        INSTANCE.eLbhX59K("ssId: " + this.ssId + ", iccId: " + this.iccId + ", carrier: " + str2 + ", errorMsg: " + str);
        hicDZW.dNE3s.setText(str);
        hicDZW.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: w8.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GMtmhHQ.sxFvHXY(this.njNibPNp, view);
            }
        });
        hicDZW.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: w8.ItX6BnZf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GMtmhHQ.eYV4OT(this.njNibPNp, view);
            }
        });
        RFQ3AA8.aXYSYCVY(RFQ3AA8.eszJ2B0a, "ssId [" + this.ssId + "] | iccId [" + this.iccId + "] | carrier [" + this.carrier + "]", str, null, "VerificationFailedFragment | onViewCreated", 4, null);
    }

    public static final void sxFvHXY(GMtmhHQ gMtmhHQ, View view) {
        AAnYcst.dxmdhl6(gMtmhHQ, false, "VERIFICATION_FAILED", false, 5, null);
    }

    @Override // p678w8.AAnYcst
    public void awwDYus(boolean isLoading) {
        HicDZW hicDZW = null;
        if (isLoading) {
            HicDZW hicDZW2 = this.binding;
            if (hicDZW2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW = hicDZW2;
            }
            hicDZW.gmzPK.zPJpxWz();
            return;
        }
        HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW = hicDZW3;
        }
        hicDZW.gmzPK.qLLw0g();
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
        String simpleName = GMtmhHQ.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        HicDZW hicDZWELbhX59K = HicDZW.eLbhX59K(inflater, container, false);
        this.binding = hicDZWELbhX59K;
        if (hicDZWELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZWELbhX59K = null;
        }
        ConstraintLayout root = hicDZWELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    public final void xdu68() {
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
