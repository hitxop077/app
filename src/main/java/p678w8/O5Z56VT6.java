package p678w8;

import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.oauth.utils.OAuthUtils;
import com.paytmbank.oauth.view.ProgressViewButton;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p497q7.Lx1jI;
import p498q8.GU39Hcg;
import p498q8.JQAVH;
import p498q8.W7Cnq5;
import p765z8.Bv3FS;
import p765z8.InitiateDebAPIModel;
import p765z8.PhoneNumberSimMappingData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0003R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'¨\u0006/"}, d2 = {"Lw8/O5Z56VT6;", "Lw8/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "oXxpXY", "()Ljava/lang/String;", "Lz8/W7Cnq5;", "initSmsData", "kizXFy", "(Lz8/W7Cnq5;)V", "", "isLoading", "awwDYus", "(Z)V", "initView", "(Landroid/view/View;)V", "eYV4OT", "bPMWP", "sxFvHXY", "y2LsG", "Lcom/paytmbank/oauth/view/ProgressViewButton;", "zYD7SXW6", "Lcom/paytmbank/oauth/view/ProgressViewButton;", "buttonProceed", "xINpNt2d", "Ljava/lang/String;", "ssId", "fdmP9GD", "iccId", "vskcqLTQ", "carrier", "pz7TsV", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O5Z56VT6 extends AAnYcst {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ProgressViewButton buttonProceed;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String ssId = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String iccId = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String carrier = "";

    /* JADX INFO: renamed from: w8.O5Z56VT6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final O5Z56VT6 aXYSYCVY() {
            return new O5Z56VT6();
        }

        public Companion() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    public static final void cHqesYC(O5Z56VT6 o5z56vt6, View view) {
        AAnYcst.dxmdhl6(o5z56vt6, false, "PROCEED_TO_SEND_SMS", false, 5, null);
    }

    public static final void xdu68(O5Z56VT6 o5z56vt6, View view) {
        if (o5z56vt6.getMobile().length() == 0) {
            Lx1jI.jeZdGEk(o5z56vt6.requireContext(), o5z56vt6.getString(JQAVH.error_mobile_number_empty));
        } else {
            o5z56vt6.eYV4OT();
        }
    }

    @Override // p678w8.AAnYcst
    public void awwDYus(boolean isLoading) {
        ProgressViewButton progressViewButton = null;
        if (isLoading) {
            ProgressViewButton progressViewButton2 = this.buttonProceed;
            if (progressViewButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonProceed");
            } else {
                progressViewButton = progressViewButton2;
            }
            progressViewButton.zPJpxWz();
            return;
        }
        ProgressViewButton progressViewButton3 = this.buttonProceed;
        if (progressViewButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonProceed");
        } else {
            progressViewButton = progressViewButton3;
        }
        progressViewButton.qLLw0g();
    }

    public final void bPMWP() {
        OAuthUtils oAuthUtils;
        String phoneNumber;
        OAuthUtils oAuthUtils2 = OAuthUtils.eszJ2B0a;
        List listIvfTYNl = oAuthUtils2.ivfTYNl();
        INSTANCE.eLbhX59K("phoneValidation listOfPhoneNo: " + listIvfTYNl.size() + " simCardSize: " + oAuthUtils2.aXYSYCVY().size());
        if (listIvfTYNl.isEmpty() || listIvfTYNl.size() != oAuthUtils2.aXYSYCVY().size()) {
            y2LsG();
            return;
        }
        Iterator it2 = listIvfTYNl.iterator();
        boolean z10 = true;
        boolean z11 = true;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            PhoneNumberSimMappingData phoneNumberSimMappingData = (PhoneNumberSimMappingData) it2.next();
            String phoneNumber2 = phoneNumberSimMappingData != null ? phoneNumberSimMappingData.getPhoneNumber() : null;
            if (phoneNumber2 == null || phoneNumber2.length() == 0) {
                z11 = false;
            }
        }
        if (!z11) {
            z10 = false;
            break;
        }
        Iterator it3 = listIvfTYNl.iterator();
        do {
            if (!it3.hasNext()) {
                z10 = false;
                break;
            }
            PhoneNumberSimMappingData phoneNumberSimMappingData2 = (PhoneNumberSimMappingData) it3.next();
            oAuthUtils = OAuthUtils.eszJ2B0a;
            if (phoneNumberSimMappingData2 == null || (phoneNumber = phoneNumberSimMappingData2.getPhoneNumber()) == null) {
                phoneNumber = "";
            }
        } while (!Intrinsics.areEqual(oAuthUtils.rjljd6i(phoneNumber), oAuthUtils.rjljd6i(getMobile())));
        INSTANCE.eLbhX59K("Phone number " + getMobile() + " " + ((z11 && z10) ? "available on device" : "not available on device"));
        if (!z11) {
            y2LsG();
        } else if (z10) {
            y2LsG();
        } else {
            AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.GU39Hcg.aXYSYCVY), false, 2, null);
        }
    }

    public final void eYV4OT() {
        if (isAdded()) {
            OAuthUtils oAuthUtils = OAuthUtils.eszJ2B0a;
            if (oAuthUtils.osx7Pl0E(requireContext())) {
                AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.MY3jR.aXYSYCVY), false, 2, null);
                return;
            }
            if (!oAuthUtils.qLLw0g()) {
                AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.W7Cnq5.aXYSYCVY), false, 2, null);
            } else if (PBNetworkAppUtility.isNetworkAvailable(requireContext())) {
                bPMWP();
            } else {
                AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.C1272N1vNRFSd.aXYSYCVY), false, 2, null);
            }
        }
    }

    public final void initView(View view) {
        ProgressViewButton progressViewButton = (ProgressViewButton) view.findViewById(W7Cnq5.btnProceedSendSms);
        progressViewButton.setOnClickListener(new View.OnClickListener() { // from class: w8.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                O5Z56VT6.xdu68(this.njNibPNp, view2);
            }
        });
        this.buttonProceed = progressViewButton;
        ((AppCompatImageView) view.findViewById(W7Cnq5.imgCross)).setOnClickListener(new View.OnClickListener() { // from class: w8.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                O5Z56VT6.cHqesYC(this.njNibPNp, view2);
            }
        });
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
        String simpleName = O5Z56VT6.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(GU39Hcg.fragment_proceed_to_send_sms, container, false);
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        sxFvHXY();
    }

    public final void sxFvHXY() {
        String string;
        String string2;
        String string3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z10 = arguments.getBoolean("key_extra_init_deb_flag");
            Companion companion = INSTANCE;
            companion.eLbhX59K("checkForResultBackData initApi: " + z10);
            if (z10) {
                Bundle arguments2 = getArguments();
                String str = "";
                if (arguments2 == null || (string = arguments2.getString("key_extra_ssid")) == null) {
                    string = "";
                }
                this.ssId = string;
                Bundle arguments3 = getArguments();
                if (arguments3 == null || (string2 = arguments3.getString("key_extra_icc_id")) == null) {
                    string2 = "";
                }
                this.iccId = string2;
                Bundle arguments4 = getArguments();
                if (arguments4 != null && (string3 = arguments4.getString("key_extra_carrier")) != null) {
                    str = string3;
                }
                this.carrier = str;
                companion.eLbhX59K("ssId: " + this.ssId + ", iccId: " + this.iccId + ", carrier: " + str);
                tGEOvI2(this.ssId, this.iccId, this.carrier);
            }
        }
    }

    public final void y2LsG() {
        OAuthUtils oAuthUtils = OAuthUtils.eszJ2B0a;
        if (oAuthUtils.dUI84()) {
            AAnYcst.nZA6mbkU(this, BankOauthDeBVM.AAnYcst.N1vNRFSd.aXYSYCVY, false, 2, null);
            return;
        }
        List listAXYSYCVY = oAuthUtils.aXYSYCVY();
        if (listAXYSYCVY == null || listAXYSYCVY.isEmpty()) {
            return;
        }
        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) CollectionsKt.first(listAXYSYCVY);
        this.ssId = String.valueOf(subscriptionInfo != null ? Integer.valueOf(subscriptionInfo.getSubscriptionId()) : null);
        SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) CollectionsKt.first(listAXYSYCVY);
        this.iccId = String.valueOf(subscriptionInfo2 != null ? subscriptionInfo2.getIccId() : null);
        SubscriptionInfo subscriptionInfo3 = (SubscriptionInfo) CollectionsKt.first(listAXYSYCVY);
        String strValueOf = String.valueOf(subscriptionInfo3 != null ? subscriptionInfo3.getCarrierName() : null);
        this.carrier = strValueOf;
        INSTANCE.eLbhX59K("ssId: " + this.ssId + ", iccId: " + this.iccId + ", carrier: " + strValueOf);
        tGEOvI2(this.ssId, this.iccId, this.carrier);
    }
}
