package p678w8;

import C8.RFQ3AA8;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.oauth.models.DeviceBindingError;
import com.paytmbank.oauth.utils.DeviceBindingUtils;
import com.paytmbank.oauth.utils.OAuthUtils;
import com.paytmbank.oauth.view.ProgressViewButton;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p498q8.JQAVH;
import p498q8.XbU7b;
import p619u8.LNd998w;
import p765z8.Bv3FS;
import p765z8.InitiateDebAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 O2\u00020\u0001:\u0001PB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010\u0013J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0003J!\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110,H\u0002¢\u0006\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010B\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0016\u0010D\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010=R\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010=R\u0016\u0010H\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010=R\u0016\u0010K\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lw8/GU39Hcg;", "Lw8/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "oXxpXY", "()Ljava/lang/String;", "Lz8/W7Cnq5;", "initSmsData", "kizXFy", "(Lz8/W7Cnq5;)V", "", "isLoading", "awwDYus", "(Z)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "eYV4OT", "initView", "l67YuttP", "dtqdTx", "sxFvHXY", "k5jtefQd", "oTNo2", "rVUZ0kT", "verQq", "Lkotlin/Triple;", "xdu68", "()Lkotlin/Triple;", "Lu8/LNd998w;", "zYD7SXW6", "Lu8/LNd998w;", "binding", "Lcom/paytmbank/oauth/models/DeviceBindingError;", "xINpNt2d", "Lcom/paytmbank/oauth/models/DeviceBindingError;", "debErrorType", "", "Landroid/telephony/SubscriptionInfo;", "fdmP9GD", "Ljava/util/List;", "subscriptionIds", "vskcqLTQ", "Ljava/lang/String;", "selectedSSId", "pz7TsV", "selectedIccId", "dNE3s", "selectedCarrier", "i2VlO", "alternateSSId", "zigsCJW", "alternateIccId", "ca3iT", "alternateCarrier", "bBHqyf", "Z", "withOtherSim", "xnFvJEz", "I", "OPEN_SETTINGS_CODE", "cOkM2", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GU39Hcg extends p678w8.AAnYcst {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean withOtherSim;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public DeviceBindingError debErrorType;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public LNd998w binding;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public List subscriptionIds = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String selectedSSId = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String selectedIccId = "";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String selectedCarrier = "";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String alternateSSId = "";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String alternateIccId = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String alternateCarrier = "";

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final int OPEN_SETTINGS_CODE = 1001;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[DeviceBindingError.values().length];
            try {
                iArr[DeviceBindingError.NETWORK_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceBindingError.NETWORK_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceBindingError.AIRPLANE_MODE_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceBindingError.NO_SIM_CARD_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeviceBindingError.DUAL_SIM_MISMATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeviceBindingError.SIM_MISMATCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DeviceBindingError.LIMIT_REACHED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DeviceBindingError.UNDEFINED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: w8.GU39Hcg$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg aXYSYCVY() {
            return new GU39Hcg();
        }

        public Companion() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    public static final void bPMWP(GU39Hcg gU39Hcg, View view) {
        gU39Hcg.rVUZ0kT();
    }

    public static final void cHqesYC(GU39Hcg gU39Hcg, View view) {
        gU39Hcg.k5jtefQd();
    }

    public static final void y2LsG(GU39Hcg gU39Hcg, View view) {
        gU39Hcg.oTNo2();
    }

    @Override // p678w8.AAnYcst
    public void awwDYus(boolean isLoading) {
        LNd998w lNd998w = null;
        if (isLoading) {
            LNd998w lNd998w2 = this.binding;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                lNd998w = lNd998w2;
            }
            lNd998w.gmzPK.zPJpxWz();
            return;
        }
        LNd998w lNd998w3 = this.binding;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            lNd998w = lNd998w3;
        }
        lNd998w.gmzPK.qLLw0g();
    }

    public final void dtqdTx() {
        LNd998w lNd998w = this.binding;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998w = null;
        }
        DeviceBindingUtils deviceBindingUtils = DeviceBindingUtils.INSTANCE;
        String mobile = getMobile();
        if (mobile == null) {
            mobile = "";
        }
        String mobileNumber$oauth_consumerAppRelease = deviceBindingUtils.formatMobileNumber$oauth_consumerAppRelease(mobile, "IN");
        String str = mobileNumber$oauth_consumerAppRelease != null ? mobileNumber$oauth_consumerAppRelease : "";
        lNd998w.pz7TsV.setVisibility(0);
        lNd998w.dNE3s.setImageResource(XbU7b.sim_id_not_matched);
        AppCompatTextView appCompatTextView = lNd998w.fdmP9GD;
        OAuthUtils oAuthUtils = OAuthUtils.eszJ2B0a;
        appCompatTextView.setText(oAuthUtils.dUI84() ? getString(JQAVH.verification_failed) : getString(JQAVH.lbl_phone_sim_does_not_match));
        try {
            lNd998w.xINpNt2d.setText(oAuthUtils.dUI84() ? getString(JQAVH.lbl_dual_sim_mismatch_description, str) : getString(JQAVH.lbl_phone_sim_does_not_match_description, str));
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (!OAuthUtils.eszJ2B0a.dUI84()) {
            ProgressViewButton btnProceedAnyway = lNd998w.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(btnProceedAnyway, "btnProceedAnyway");
            C8.AAnYcst.ivfTYNl(btnProceedAnyway);
            lNd998w.gmzPK.setButtonText(getString(JQAVH.sim_mis_match_use_another_device));
            return;
        }
        try {
            lNd998w.gmzPK.setButtonText(getString(JQAVH.lbl_try_with_sim, sxFvHXY()));
            sxFvHXY();
        } catch (Exception e11) {
            e11.getMessage();
        }
        ProgressViewButton btnProceedAnyway2 = lNd998w.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(btnProceedAnyway2, "btnProceedAnyway");
        C8.AAnYcst.oZ7qYn(btnProceedAnyway2);
        lNd998w.zYD7SXW6.setButtonText(getString(JQAVH.sim_mis_match_use_another_device));
    }

    public final void eYV4OT() {
        DeviceBindingError deviceBindingError;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("key_extra_ssid");
            if (string == null) {
                string = "";
            }
            this.selectedSSId = string;
            String string2 = arguments.getString("key_extra_icc_id");
            if (string2 == null) {
                string2 = "";
            }
            this.selectedIccId = string2;
            String string3 = arguments.getString("key_extra_carrier");
            this.selectedCarrier = string3 != null ? string3 : "";
            this.subscriptionIds = OAuthUtils.eszJ2B0a.aXYSYCVY();
            if (Build.VERSION.SDK_INT >= 33) {
                deviceBindingError = (DeviceBindingError) arguments.getSerializable("deb_error_type", DeviceBindingError.class);
            } else {
                Serializable serializable = arguments.getSerializable("deb_error_type");
                deviceBindingError = serializable instanceof DeviceBindingError ? (DeviceBindingError) serializable : null;
            }
            this.debErrorType = deviceBindingError;
            Companion companion = INSTANCE;
            companion.eLbhX59K("debErrorType: " + deviceBindingError + ", selectedSimSSId: " + this.selectedSSId + ", selectedIccId: " + this.selectedIccId + ", selectedCarrier: " + this.selectedCarrier);
            List list = this.subscriptionIds;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Available SIM: ");
            sb2.append(list);
            companion.eLbhX59K(sb2.toString());
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            DeviceBindingError deviceBindingError2 = this.debErrorType;
            String strName = deviceBindingError2 != null ? deviceBindingError2.name() : null;
            RFQ3AA8.aXYSYCVY(rfq3aa8, "debErrorType [" + strName + "] | selectedSimSSId [" + this.selectedSSId + "] | selectedIccId [" + this.selectedIccId + "] | selectedCarrier [" + this.selectedCarrier + "]", null, null, "DeviceBindingErrorFragment | onViewCreated", 6, null);
        }
    }

    public final void initView() {
        LNd998w lNd998w = this.binding;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998w = null;
        }
        lNd998w.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: w8.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.cHqesYC(this.njNibPNp, view);
            }
        });
        lNd998w.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: w8.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.y2LsG(this.njNibPNp, view);
            }
        });
        lNd998w.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: w8.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GU39Hcg.bPMWP(this.njNibPNp, view);
            }
        });
        l67YuttP();
    }

    public final void k5jtefQd() {
        DeviceBindingError deviceBindingError = this.debErrorType;
        switch (deviceBindingError == null ? -1 : AAnYcst.eszJ2B0a[deviceBindingError.ordinal()]) {
            case 1:
                DeviceBindingError deviceBindingError2 = this.debErrorType;
                p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError2 != null ? deviceBindingError2.name() : null, false, 5, null);
                break;
            case 2:
                this.withOtherSim = false;
                verQq();
                break;
            case 3:
                startActivityForResult(new Intent("android.settings.SETTINGS"), this.OPEN_SETTINGS_CODE);
                break;
            case 4:
                DeviceBindingError deviceBindingError3 = this.debErrorType;
                p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError3 != null ? deviceBindingError3.name() : null, true, 1, null);
                break;
            case 5:
                if (!OAuthUtils.eszJ2B0a.dUI84()) {
                    DeviceBindingError deviceBindingError4 = this.debErrorType;
                    p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError4 != null ? deviceBindingError4.name() : null, false, 5, null);
                } else {
                    this.withOtherSim = true;
                    verQq();
                }
                break;
            case 6:
                DeviceBindingError deviceBindingError5 = this.debErrorType;
                p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError5 != null ? deviceBindingError5.name() : null, false, 5, null);
                break;
            case 7:
                DeviceBindingError deviceBindingError6 = this.debErrorType;
                p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError6 != null ? deviceBindingError6.name() : null, false, 5, null);
                break;
            case 8:
                DeviceBindingError deviceBindingError7 = this.debErrorType;
                p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError7 != null ? deviceBindingError7.name() : null, false, 5, null);
                break;
            default:
                DeviceBindingError deviceBindingError8 = this.debErrorType;
                p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError8 != null ? deviceBindingError8.name() : null, false, 5, null);
                break;
        }
    }

    @Override // p678w8.AAnYcst
    public void kizXFy(InitiateDebAPIModel initSmsData) {
        Intrinsics.checkNotNullParameter(initSmsData, "initSmsData");
        Triple tripleXdu68 = xdu68();
        Bv3FS bv3FS = new Bv3FS(getMobile(), (String) tripleXdu68.getFirst(), (String) tripleXdu68.getSecond(), (String) tripleXdu68.getThird(), null, null, 48, null);
        INSTANCE.eLbhX59K("initSmsData: " + initSmsData + ", inputData: " + bv3FS);
        p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.W7Cnq5(initSmsData, bv3FS), false, 2, null);
    }

    public final void l67YuttP() {
        DeviceBindingError deviceBindingError = this.debErrorType;
        if (deviceBindingError != null) {
            LNd998w lNd998w = null;
            switch (deviceBindingError == null ? -1 : AAnYcst.eszJ2B0a[deviceBindingError.ordinal()]) {
                case 1:
                    LNd998w lNd998w2 = this.binding;
                    if (lNd998w2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        lNd998w2 = null;
                    }
                    AppCompatImageView imgCross = lNd998w2.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
                    C8.AAnYcst.oZ7qYn(imgCross);
                    ProgressViewButton btnProceedAnyway = lNd998w2.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway);
                    LNd998w lNd998w3 = this.binding;
                    if (lNd998w3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w3;
                    }
                    lNd998w.dNE3s.setImageResource(XbU7b.no_network);
                    lNd998w2.fdmP9GD.setText(getString(JQAVH.network_error_heading));
                    lNd998w2.xINpNt2d.setText(getString(JQAVH.network_error_message));
                    lNd998w2.gmzPK.setButtonText(getString(JQAVH.ok_text));
                    break;
                case 2:
                    LNd998w lNd998w4 = this.binding;
                    if (lNd998w4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w4;
                    }
                    AppCompatImageView imgCross2 = lNd998w.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross2, "imgCross");
                    C8.AAnYcst.oZ7qYn(imgCross2);
                    ProgressViewButton btnProceedAnyway2 = lNd998w.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway2, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway2);
                    lNd998w.dNE3s.setImageResource(XbU7b.sms_verification_failed);
                    lNd998w.fdmP9GD.setText(getString(JQAVH.verification_failed));
                    lNd998w.xINpNt2d.setText(getString(JQAVH.sms_verification_deb_timeout));
                    lNd998w.gmzPK.setButtonText(getString(JQAVH.lbl_retry));
                    break;
                case 3:
                    LNd998w lNd998w5 = this.binding;
                    if (lNd998w5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w5;
                    }
                    AppCompatImageView imgCross3 = lNd998w.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross3, "imgCross");
                    C8.AAnYcst.oZ7qYn(imgCross3);
                    ProgressViewButton btnProceedAnyway3 = lNd998w.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway3, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway3);
                    lNd998w.dNE3s.setImageResource(XbU7b.airplane_mode_on);
                    lNd998w.fdmP9GD.setText(getString(JQAVH.network_error_airplane));
                    lNd998w.xINpNt2d.setText(getString(JQAVH.network_error_message));
                    lNd998w.gmzPK.setButtonText(getString(JQAVH.go_to_settings));
                    break;
                case 4:
                    LNd998w lNd998w6 = this.binding;
                    if (lNd998w6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w6;
                    }
                    AppCompatImageView imgCross4 = lNd998w.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross4, "imgCross");
                    C8.AAnYcst.ivfTYNl(imgCross4);
                    ProgressViewButton btnProceedAnyway4 = lNd998w.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway4, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway4);
                    lNd998w.dNE3s.setImageResource(XbU7b.sim_not_found);
                    lNd998w.fdmP9GD.setText(getString(JQAVH.no_sim_card_found));
                    lNd998w.xINpNt2d.setText(getString(JQAVH.no_sim_card_found_description));
                    lNd998w.gmzPK.setButtonText(getString(JQAVH.lbl_got_it));
                    break;
                case 5:
                    dtqdTx();
                    break;
                case 6:
                    LNd998w lNd998w7 = this.binding;
                    if (lNd998w7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w7;
                    }
                    AppCompatImageView imgCross5 = lNd998w.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross5, "imgCross");
                    C8.AAnYcst.ivfTYNl(imgCross5);
                    ProgressViewButton btnProceedAnyway5 = lNd998w.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway5, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway5);
                    lNd998w.dNE3s.setImageResource(XbU7b.sim_id_not_matched);
                    lNd998w.fdmP9GD.setText(getString(JQAVH.lbl_phone_sim_does_not_match));
                    try {
                        AppCompatTextView appCompatTextView = lNd998w.xINpNt2d;
                        int i10 = JQAVH.lbl_phone_sim_does_not_match_description;
                        DeviceBindingUtils deviceBindingUtils = DeviceBindingUtils.INSTANCE;
                        String mobile = getMobile();
                        String str = "";
                        if (mobile == null) {
                            mobile = "";
                        }
                        String mobileNumber$oauth_consumerAppRelease = deviceBindingUtils.formatMobileNumber$oauth_consumerAppRelease(mobile, "IN");
                        if (mobileNumber$oauth_consumerAppRelease != null) {
                            str = mobileNumber$oauth_consumerAppRelease;
                        }
                        appCompatTextView.setText(getString(i10, str));
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                    lNd998w.gmzPK.setButtonText(getString(JQAVH.sim_mis_match_use_another_device));
                    break;
                case 7:
                    LNd998w lNd998w8 = this.binding;
                    if (lNd998w8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w8;
                    }
                    ProgressViewButton btnProceedAnyway6 = lNd998w.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway6, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway6);
                    AppCompatImageView imgCross6 = lNd998w.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross6, "imgCross");
                    C8.AAnYcst.ivfTYNl(imgCross6);
                    lNd998w.dNE3s.setImageResource(XbU7b.too_many);
                    lNd998w.fdmP9GD.setText(getString(JQAVH.too_many_deb_attempt));
                    lNd998w.xINpNt2d.setText(getString(JQAVH.too_many_deb_attempt_des));
                    lNd998w.gmzPK.setButtonText(getString(JQAVH.lbl_got_it));
                    break;
                case 8:
                    LNd998w lNd998w9 = this.binding;
                    if (lNd998w9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        lNd998w = lNd998w9;
                    }
                    AppCompatImageView imgCross7 = lNd998w.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(imgCross7, "imgCross");
                    C8.AAnYcst.oZ7qYn(imgCross7);
                    ProgressViewButton btnProceedAnyway7 = lNd998w.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(btnProceedAnyway7, "btnProceedAnyway");
                    C8.AAnYcst.ivfTYNl(btnProceedAnyway7);
                    lNd998w.dNE3s.setImageResource(XbU7b.sms_verification_failed);
                    lNd998w.fdmP9GD.setText(getString(JQAVH.sms_verification_failed));
                    lNd998w.pz7TsV.setVisibility(0);
                    lNd998w.xINpNt2d.setText(getString(JQAVH.sms_verification_failed_msg));
                    lNd998w.gmzPK.setButtonText(getString(JQAVH.lbl_send_sms));
                    break;
            }
        }
    }

    public final void oTNo2() {
        DeviceBindingError deviceBindingError = this.debErrorType;
        if ((deviceBindingError == null ? -1 : AAnYcst.eszJ2B0a[deviceBindingError.ordinal()]) == 5) {
            DeviceBindingError deviceBindingError2 = this.debErrorType;
            p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError2 != null ? deviceBindingError2.name() : null, false, 5, null);
        } else {
            DeviceBindingError deviceBindingError3 = this.debErrorType;
            p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError3 != null ? deviceBindingError3.name() : null, false, 5, null);
        }
    }

    @Override // p678w8.AAnYcst
    public String oXxpXY() {
        String simpleName = GU39Hcg.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.OPEN_SETTINGS_CODE) {
            DeviceBindingError deviceBindingError = this.debErrorType;
            p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError != null ? deviceBindingError.name() : null, false, 5, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LNd998w lNd998wELbhX59K = LNd998w.eLbhX59K(inflater, container, false);
        this.binding = lNd998wELbhX59K;
        if (lNd998wELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998wELbhX59K = null;
        }
        ConstraintLayout root = lNd998wELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        eYV4OT();
        initView();
    }

    public final void rVUZ0kT() {
        DeviceBindingError deviceBindingError = this.debErrorType;
        p678w8.AAnYcst.dxmdhl6(this, false, deviceBindingError != null ? deviceBindingError.name() : null, false, 5, null);
    }

    public final String sxFvHXY() {
        if (this.subscriptionIds.isEmpty()) {
            return "";
        }
        String string = "";
        for (SubscriptionInfo subscriptionInfo : this.subscriptionIds) {
            if (this.selectedIccId.length() > 0 && !Intrinsics.areEqual(subscriptionInfo.getIccId(), this.selectedIccId)) {
                CharSequence carrierName = subscriptionInfo.getCarrierName();
                if (carrierName == null) {
                    carrierName = "";
                }
                string = carrierName.toString();
                this.alternateSSId = String.valueOf(subscriptionInfo.getSubscriptionId());
                this.alternateIccId = subscriptionInfo.getIccId();
                this.alternateCarrier = string;
            } else if (this.selectedSSId.length() > 0 && !Intrinsics.areEqual(this.selectedSSId, String.valueOf(subscriptionInfo.getSubscriptionId()))) {
                CharSequence carrierName2 = subscriptionInfo.getCarrierName();
                if (carrierName2 == null) {
                    carrierName2 = "";
                }
                string = carrierName2.toString();
                this.alternateSSId = String.valueOf(subscriptionInfo.getSubscriptionId());
                this.alternateIccId = subscriptionInfo.getIccId();
                this.alternateCarrier = string;
            }
        }
        return string;
    }

    public final void verQq() {
        if (isAdded()) {
            OAuthUtils oAuthUtils = OAuthUtils.eszJ2B0a;
            if (oAuthUtils.osx7Pl0E(requireContext())) {
                p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.MY3jR.aXYSYCVY), false, 2, null);
                return;
            }
            if (!oAuthUtils.qLLw0g()) {
                p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.W7Cnq5.aXYSYCVY), false, 2, null);
                return;
            }
            if (!PBNetworkAppUtility.isNetworkAvailable(requireContext())) {
                p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.C1272N1vNRFSd.aXYSYCVY), false, 2, null);
                return;
            }
            Triple tripleXdu68 = xdu68();
            INSTANCE.eLbhX59K("Retry with alternate sim " + this.withOtherSim + "[ssId: " + this.alternateSSId + ", iccId: " + this.alternateIccId + ", carrier: " + this.alternateCarrier + "]");
            tGEOvI2((String) tripleXdu68.getFirst(), (String) tripleXdu68.getSecond(), (String) tripleXdu68.getThird());
        }
    }

    public final Triple xdu68() {
        return this.withOtherSim ? new Triple(this.alternateSSId, this.alternateIccId, this.alternateCarrier) : new Triple(this.selectedSSId, this.selectedIccId, this.selectedCarrier);
    }
}
