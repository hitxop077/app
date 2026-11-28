package com.paytmbank.paymentsBank;

import G8.ANa7XE;
import G8.AjKBk;
import G8.C7hy1o;
import G8.FOuNY;
import G8.FtzTzIH2;
import G8.GMtmhHQ;
import G8.H8UuVVi;
import G8.ItX6BnZf;
import G8.JmXmcSi;
import G8.Kuh1mAB7;
import G8.MCUSO;
import G8.MkXy0K3;
import G8.O0DWnU;
import G8.PGzD6265;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.YcaGN;
import G8.ZIAa4n;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.bankCommon.utils.PinEntryView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.activity.BlockedActivity;
import com.paytmbank.paymentsBank.activity.PBEnteringFlowPasscodeActivity;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class w extends ANa7XE implements com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR, PBServiceDelegate, JmXmcSi {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f2108A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fragment f2112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ProgressDialog f2114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f2116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PinEntryView f2117f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Intent f2120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public v f2121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f2122k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CheckBox f2127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f2128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public E f2129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f2130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f2131t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f2132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f2133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView f2134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2137z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f2118g = new Handler();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2119h = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2123l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2124m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2125n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public BroadcastReceiver f2126o = new a();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public BroadcastReceiver f2109B = new b();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Runnable f2110C = new MY3jR();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Runnable f2111D = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(U080F u080f) {
            w.this.c(false);
            if (u080f != null) {
                if (!u080f.eLbhX59K().equals(G8.U080F.SUCCESS)) {
                    if (u080f.eLbhX59K().equals(G8.U080F.ERROR)) {
                        v vVar = w.this.f2121j;
                        if (vVar != null) {
                            vVar.pRC4y("BankFlow", "getValidationResponse : Error ");
                        }
                        w.this.c(false);
                        PBUtils.INSTANCE.casteAndHandleErrorV2(w.this.getActivity(), u080f.aXYSYCVY());
                        return;
                    }
                    return;
                }
                PGzD6265 pGzD6265 = (PGzD6265) u080f.eszJ2B0a();
                if (pGzD6265 != null) {
                    if (pGzD6265.getData() != null && pGzD6265.getData().getAccessToken() != null) {
                        VI3TfJlk.eszJ2B0a.zPJpxWz(PBCommonNetworkCall.VerticalId.PB_CASA);
                        BankTokenManager.INSTANCE.setToken(pGzD6265.getData().getAccessToken());
                    }
                    v vVar2 = w.this.f2121j;
                    if (vVar2 != null) {
                        vVar2.pRC4y("BankFlow", "getValidationResponse : Success Response code :  " + pGzD6265.getResponseCode());
                    }
                    if (pGzD6265.getResponseCode() == null || pGzD6265.getResponseCode().intValue() != 200) {
                        H8UuVVi.eszJ2B0a(w.this.getActivity(), w.this.f2121j.hk3cm() ? "biometric_login" : "normal_login", "login_failure", pGzD6265.getMessage(), "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                        FtzTzIH2.eszJ2B0a(w.this.getActivity(), "passcode_wrong", "passcode ppbl", "login", "", w.this.f2108A);
                        if (pGzD6265.getResponseCode() != null && pGzD6265.getResponseCode().intValue() == 4003) {
                            Intent intent = new Intent(w.this.getActivity(), (Class<?>) BlockedActivity.class);
                            intent.putExtra("message", pGzD6265.getMessage());
                            w.this.startActivity(intent);
                            w.this.getActivity().finish();
                            return;
                        }
                        if (w.this.f2124m && pGzD6265.getResponseCode() != null && (pGzD6265.getResponseCode().intValue() == 4051 || pGzD6265.getResponseCode().intValue() == 1919)) {
                            w.this.c();
                            return;
                        }
                        if (pGzD6265.getResponseCode() != null && pGzD6265.getResponseCode().intValue() == 1103 && w.this.f2121j.hk3cm()) {
                            w wVar = w.this;
                            wVar.f2116e.setText(wVar.getString(YcaGN.pb_passcode_changed));
                            BankSharedPrefs.clearPreviousBiometricCaches(PaymentsBankHelper.getImplListener().getApplicationContext(), PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET);
                            w.this.f2130s.setVisibility(8);
                            w.this.f2131t.setVisibility(8);
                        } else {
                            w.this.f2116e.setText(pGzD6265.getMessage());
                        }
                        w.this.a(true);
                        if (pGzD6265.getResponseCode() == null || pGzD6265.getResponseCode().intValue() != 1903) {
                            return;
                        }
                        w.this.startActivity(new Intent(w.this.getActivity(), (Class<?>) PBEnteringFlowPasscodeActivity.class));
                        return;
                    }
                    w.this.a(false);
                    w.this.f2117f.setText("");
                    H8UuVVi.eszJ2B0a(w.this.getActivity(), w.this.f2121j.hk3cm() ? "biometric_login" : "normal_login", p497q7.SFMiYa.SIGN_UP_SUCCESS, "", "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
                    if (w.this.f2121j.hk3cm()) {
                        FtzTzIH2.eszJ2B0a(w.this.getActivity(), "biometric_validated", "biometric passcode", "", "", w.this.f2108A);
                    } else {
                        FtzTzIH2.eszJ2B0a(w.this.getActivity(), "passcode_right", "passcode ppbl", "login", "", w.this.f2108A);
                    }
                    v vVar3 = w.this.f2121j;
                    if (vVar3 != null) {
                        vVar3.pRC4y("BankFlow", "getValidationResponse : mRedirectTo:  " + w.this.f2115d);
                    }
                    w wVar2 = w.this;
                    int i10 = wVar2.f2115d;
                    if (i10 != 0) {
                        if (i10 != 100) {
                            return;
                        }
                        wVar2.f(wVar2.f2121j.vZ7b2());
                        w.this.f2116e.setText("");
                        return;
                    }
                    Intent intent2 = wVar2.f2120i;
                    if (intent2 != null) {
                        intent2.putExtra(PaymentBankConstants.BIOMETRIC_XCODE, wVar2.f2121j.vZ7b2());
                        w wVar3 = w.this;
                        wVar3.startActivity(wVar3.f2120i);
                        ((Activity) w.this.f2113b).finish();
                        return;
                    }
                    Intent intent3 = new Intent();
                    intent3.putExtra("passcode", "");
                    intent3.putExtra("loginStatus", true);
                    ((Activity) w.this.f2113b).setResult(-1, intent3);
                    ((Activity) w.this.f2113b).finish();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w.this.getActivity() != null) {
                w.this.getActivity().onBackPressed();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (w.this.getUserVisibleHint()) {
                w wVar = w.this;
                if (wVar.f2119h) {
                    wVar.f2117f.setText("");
                    w.this.f2116e.setText("");
                    w.this.a(false);
                    w wVar2 = w.this;
                    wVar2.i(wVar2.f2117f.getEditText());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w.this.h();
            w.this.f2117f.clearFocus();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements PinEntryView.RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.bankCommon.utils.PinEntryView.RFQ3AA8
        public void a(String str) {
            w.this.a(false);
        }

        @Override // com.paytmbank.bankCommon.utils.PinEntryView.RFQ3AA8
        public void c(String str) {
            if (w.this.getArguments() != null && w.this.getArguments().containsKey(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS)) {
                String string = w.this.getArguments().getString(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS);
                if (!TextUtils.isEmpty(string)) {
                    MkXy0K3.eszJ2B0a(w.this.getContext(), string, "pc_enter_passcode");
                }
            }
            w.this.h();
            w.this.a(str, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if (PaymentBankConstants.TEMP_LOGOUT.equalsIgnoreCase(intent.getAction())) {
                    w.this.f2117f.setText("");
                    w.this.v();
                    if (w.this.getActivity() == null || !PaymentsBankHelper.getImplListener().isInstanceOfAJRMainActivity(w.this.getActivity())) {
                        return;
                    }
                    PaymentsBankHelper.getImplListener().setBankPassCodeInAJRMainActivity(w.this.getActivity(), true);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class b extends BroadcastReceiver {
        public b() {
        }

        public final /* synthetic */ void eszJ2B0a() {
            try {
                w.this.f2117f.getEditText().requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) w.this.f2113b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(w.this.f2117f.getEditText(), 0);
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if (w.this.isAdded() && "open_keyboard_bank_action".equalsIgnoreCase(intent.getAction())) {
                    w.this.f2117f.getEditText().postDelayed(new Runnable() { // from class: G8.MHwrO
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.eszJ2B0a();
                        }
                    }, 200L);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static float a(float f10, Context context) {
        return f10 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public final /* synthetic */ void b(View view) {
        this.f2119h = false;
        this.f2118g.removeCallbacks(this.f2111D);
        this.f2118g.removeCallbacks(this.f2110C);
        this.f2118g.postDelayed(this.f2111D, 100L);
        l();
    }

    public final void c() {
        v vVar = this.f2121j;
        if (vVar != null) {
            vVar.pRC4y("BankFlow", "Bank tab passcode fragment :: forceDeviceBinding");
        }
        DeviceBindingConfig deviceBindingConfig = new DeviceBindingConfig("login", "passcode ppbl", MCUSO.eszJ2B0a());
        deviceBindingConfig.setForceDeviceBinding(true);
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(deviceBindingConfig);
        if (FOuNY.rJCQt16()) {
            deviceBindingManager.initiateBankDeviceBinding((AppCompatActivity) this.f2113b, this);
        } else {
            deviceBindingManager.initiateDeviceBinding((AppCompatActivity) this.f2113b, this);
        }
    }

    public final boolean d() {
        Set<String> queryParameterNames;
        return (PDCSingletonHolder.getInstance().getDeeplink() == null || (queryParameterNames = Uri.parse(PDCSingletonHolder.getInstance().getDeeplink()).getQueryParameterNames()) == null || queryParameterNames.isEmpty() || queryParameterNames.size() <= 1) ? false : true;
    }

    public final void e() {
        this.f2130s.setVisibility(8);
        this.f2131t.setVisibility(8);
    }

    public final void f(String str) {
        if (getView() == null) {
            FtzTzIH2.eszJ2B0a(getActivity(), "passcode_unsuccessful", "passcode ppbl", "login", "", this.f2108A);
            return;
        }
        getView().findViewById(O0DWnU.fragment_enter_passcode_lyt_bank_tab).setVisibility(0);
        if (getChildFragmentManager().iQPti(PaymentBankConstants.BANK_TAB_TAG) == null && HicDZW.eszJ2B0a.yxejkub()) {
            if (!PBUtils.INSTANCE.biometricNotRequiredOrCannotEnable()) {
                GMtmhHQ.eszJ2B0a.aXYSYCVY(str);
            }
            b();
        }
        getView().findViewById(O0DWnU.fragment_enter_passcode_lyt).setVisibility(8);
        FtzTzIH2.eszJ2B0a(getActivity(), "passcode_successful", "passcode ppbl", "login", "", this.f2108A);
        if (PaymentsBankHelper.getImplListener().isInstanceOfAJRMainActivity(getActivity())) {
            PaymentsBankHelper.getImplListener().setBankPassCodeInAJRMainActivity(getActivity(), false);
        }
    }

    public final /* synthetic */ void g(View view) {
        view.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) this.f2113b.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput((EditText) view, 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean getUserVisibleHint() {
        return super.getUserVisibleHint();
    }

    public final void h(View view) {
        if (view == null) {
            return;
        }
        view.findViewById(O0DWnU.fragment_enter_passcode_lyt_bank_tab).setVisibility(0);
        Fragment fragmentIQPti = getChildFragmentManager().iQPti(PaymentBankConstants.BANK_TAB_TAG);
        view.findViewById(O0DWnU.fragment_enter_passcode_lyt).setVisibility(8);
        if (fragmentIQPti == null && HicDZW.eszJ2B0a.yxejkub()) {
            b();
        }
    }

    public final void i() {
        if (PBUtils.haveBiometricAuthenticationCompatibility() && getActivity() != null && this.f2129r == null) {
            this.f2129r = (E) new KpPYc30(this).eszJ2B0a(E.class);
            s();
            this.f2130s.setOnClickListener(new View.OnClickListener() { // from class: G8.Sk4GIh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.b(view);
                }
            });
        }
    }

    public final void k() {
        if (PBUtils.haveBiometricAuthenticationCompatibility()) {
            t();
        } else {
            e();
            u();
        }
    }

    public final void l() {
        if (BankSharedPrefs.getEncryptedXCode(PaymentsBankHelper.getImplListener().getApplicationContext()) != null && !BankSharedPrefs.getEncryptedXCode(PaymentsBankHelper.getImplListener().getApplicationContext()).isEmpty()) {
            new com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst(this, com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.rjljd6i.eszJ2B0a(getString(YcaGN.pb_finger_print_login_header), "", getString(YcaGN.pb_finger_print_login_desc), getString(YcaGN.pb_use_passcode))).dUI84(this, BankSharedPrefs.getIv(PaymentsBankHelper.getImplListener().getApplicationContext()), BankSharedPrefs.getEncryptedXCode(PaymentsBankHelper.getImplListener().getApplicationContext()), null);
            return;
        }
        this.f2131t.setText("");
        this.f2131t.setVisibility(8);
        this.f2130s.setVisibility(8);
    }

    public final void m() {
        this.f2121j.ueK9oLv().observe(getViewLifecycleOwner(), new AAnYcst());
    }

    public final void n() {
        aedbszp.MY3jR.aXYSYCVY(this.f2113b).eLbhX59K(this.f2126o, new IntentFilter(PaymentBankConstants.TEMP_LOGOUT));
        fc6oya3h.RFQ3AA8.yxejkub(this.f2113b, this.f2109B, new IntentFilter("open_keyboard_bank_action"), ItX6BnZf.eszJ2B0a.ivfTYNl(), null, 4);
    }

    public final void o() {
        this.f2117f.setText("");
        this.f2117f.requestFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 9856 && i11 != -1 && PaymentsBankHelper.getImplListener().isInstanceOfAJRMainActivity(getActivity())) {
            ((Activity) this.f2113b).onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f2113b = context;
        ssvz6b3.MY3jR.eszJ2B0a(context);
        ssvz6b3.MY3jR.aXYSYCVY(this.f2113b);
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onBankPasscodeBackPressed() {
        PBServiceDelegate.MY3jR.eszJ2B0a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(QLaNltKD.fragment_bank_enter_passcode, viewGroup, false);
        viewInflate.setFilterTouchesWhenObscured(FOuNY.c1pvtY());
        this.f2113b = getContext();
        this.f2108A = PDCSingletonHolder.getInstance().getSource();
        PBUtils.INSTANCE.setEvents("screen_opened", "BankTabPasscodeFragment");
        if (bundle != null && PaymentsBankHelper.getImplListener().isInstanceOfAJRMainActivity(getActivity())) {
            PaymentsBankHelper.getImplListener().setBankPassCodeInAJRMainActivity(getActivity(), bundle.getBoolean("showPasscode"));
        }
        this.f2130s = viewInflate.findViewById(O0DWnU.iv_fingerprint_validate);
        this.f2131t = (TextView) viewInflate.findViewById(O0DWnU.tv_fingerprint_error);
        a(viewInflate);
        this.f2114c = new ProgressDialog(this.f2113b);
        n();
        i();
        if (ZIAa4n.uTIfLNK0().uYRSwDm().booleanValue() && getActivity() != null && getActivity().getApplication() != null) {
            v vVar = (v) new KpPYc30(getActivity(), GU39Hcg.aXYSYCVY(getActivity().getApplication())).eszJ2B0a(v.class);
            this.f2121j = vVar;
            vVar.wsnPLH(this);
            this.f2121j.pRC4y("BankFlow", "BankTabPasscodeFragment :: onCreateView");
            m();
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("action")) {
            String string = arguments.getString("action");
            if (PaymentBankConstants.ACTION_OPEN_PASSCODE_SCREEN.equals(string)) {
                this.f2136y = true;
            }
            if (PaymentBankConstants.ACTION_OPEN_PASSCODE_SCREEN.equals(string) || PaymentBankConstants.ACTION_PASSCODE_ACTIVITY.equals(string)) {
                this.f2137z = true;
            }
        }
        if (getActivity() != null && !W7Cnq5.eszJ2B0a(getActivity()).isEmpty() && !this.f2137z && C7hy1o.eszJ2B0a && this.f2123l && (!PDCSingletonHolder.getInstance().getFeatureType().equalsIgnoreCase("bank_landing") || d())) {
            h(viewInflate);
            return viewInflate;
        }
        FtzTzIH2.eszJ2B0a(getActivity(), "passcode_screen_load_successful", "passcode ppbl", "login", "", this.f2108A);
        boolean zJAM6dcNA = FOuNY.jAM6dcNA();
        v vVar2 = this.f2121j;
        if (vVar2 != null) {
            vVar2.pRC4y("BankFlow", "BankTabPasscodeFragment :: isGTMDeviceBindingEnabled::" + zJAM6dcNA);
        }
        if (zJAM6dcNA) {
            j();
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f2113b.unregisterReceiver(this.f2109B);
        aedbszp.MY3jR.aXYSYCVY(this.f2113b).osx7Pl0E(this.f2126o);
        super.onDestroyView();
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onError(boolean z10, PBFailure pBFailure) {
        this.f2125n = false;
        v vVar = this.f2121j;
        if (vVar != null) {
            vVar.pRC4y("BankFlow", "BankTabPasscodeFragment :: isBankDeviceBindingSuccess : false");
        }
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        c(false);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ssvz6b3.MY3jR.eszJ2B0a(this.f2113b);
        ssvz6b3.MY3jR.aXYSYCVY(this.f2113b);
        if (!FOuNY.jAM6dcNA()) {
            this.f2125n = true;
        }
        p();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (PaymentsBankHelper.getImplListener().isInstanceOfAJRMainActivity(getActivity())) {
            bundle.putBoolean("showPasscode", PaymentsBankHelper.getImplListener().showBankPassCode(getActivity()));
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        try {
            if (!this.f2135x || getActivity() == null) {
                return;
            }
            requireActivity().finish();
        } catch (Exception unused) {
        }
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onSuccess(PBSucess pBSucess) {
        v vVar = this.f2121j;
        if (vVar != null) {
            vVar.pRC4y("BankFlow", "BankTabPasscodeFragment :: isBankDeviceBindingSuccess : true");
        }
        this.f2125n = true;
        p();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public final void p() {
        if (this.f2125n) {
            if (getView() == null || getView().findViewById(O0DWnU.fragment_enter_passcode_lyt).getVisibility() == 8) {
                g();
            } else {
                k();
            }
        }
    }

    public void q() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2128q.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, (int) a(60.0f, this.f2113b));
        this.f2128q.setLayoutParams(layoutParams);
    }

    public final void r() {
        if (getArguments() != null) {
            if (getArguments().containsKey("is_from_passbook")) {
                if (getArguments().getBoolean("is_from_passbook")) {
                    this.f2132u.setText(getString(YcaGN.pb_fd_enter_paytm_payments_bank_npasscode_to_view_passbook));
                    return;
                }
                return;
            }
            if (getArguments().getBoolean("isFromH5", false)) {
                this.f2132u.setText(getString(YcaGN.login_enter_passcode_title));
                this.f2133v.setVisibility(0);
                return;
            }
            if (getArguments() == null || !getArguments().containsKey(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS)) {
                return;
            }
            String string = getArguments().getString(PaymentBankConstants.EXTRA_FEATURE_SPECIFIC_VIEWS);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            if (string.equals(PaymentBankConstants.AAnYcst.DEVICE_BINDING_WALLET.name())) {
                this.f2132u.setText(getString(YcaGN.pb_passcode_device_binding_title));
                this.f2122k.setText(getString(YcaGN.pb_passcode_device_binding_bottom_text));
                this.f2122k.setVisibility(0);
            } else if (string.equals(PaymentBankConstants.AAnYcst.DEVICE_BINDING_PASSBOOK.name())) {
                this.f2132u.setText(getString(YcaGN.pb_passcode_consent_passbook_device_binding_title));
                this.f2122k.setText(getString(YcaGN.pb_setpasscode_device_binding_bottom_text));
                this.f2122k.setVisibility(0);
            }
        }
    }

    public final void s() {
        this.f2129r.hdY4U1I().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: G8.Wl27nX2
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.a((Kuh1mAB7) obj);
            }
        });
    }

    public final void t() {
        if (!isAdded() || getActivity() == null) {
            return;
        }
        if (!BankSharedPrefs.checkBioMetricSettings(PaymentsBankHelper.getImplListener().getApplicationContext(), PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET).equals(PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON)) {
            e();
            u();
        } else {
            this.f2130s.setVisibility(0);
            this.f2131t.setVisibility(0);
            this.f2131t.setText("");
            l();
        }
    }

    public final void u() {
        this.f2119h = true;
        this.f2118g.removeCallbacks(this.f2110C);
        this.f2118g.removeCallbacks(this.f2111D);
        this.f2118g.postDelayed(this.f2110C, 100L);
    }

    public final void v() {
        View view = getView();
        if (view == null) {
            return;
        }
        view.findViewById(O0DWnU.fragment_enter_passcode_lyt_bank_tab).setVisibility(8);
        view.findViewById(O0DWnU.fragment_enter_passcode_lyt).setVisibility(0);
        if (this.f2112a != null) {
            getChildFragmentManager().rtsRj().rtsRj(this.f2112a).qLLw0g();
        }
    }

    public void j() {
        if (!FOuNY.rJCQt16()) {
            DeviceBindingManager deviceBindingManager = new DeviceBindingManager(new DeviceBindingConfig("login", "passcode ppbl", MCUSO.eszJ2B0a()));
            if (deviceBindingManager.isDeviceBindingExist()) {
                this.f2125n = true;
                return;
            } else {
                this.f2125n = false;
                deviceBindingManager.initiateDeviceBinding((AppCompatActivity) getContext(), this);
                return;
            }
        }
        DeviceBindingManager deviceBindingManager2 = new DeviceBindingManager(new DeviceBindingConfig("login", "passcode ppbl", MCUSO.eszJ2B0a()));
        if (deviceBindingManager2.isBankDeviceBindingExist()) {
            this.f2125n = true;
            v vVar = this.f2121j;
            if (vVar != null) {
                vVar.pRC4y("BankFlow", "BankTabPasscodeFragment :: isBankDeviceBindingExist::true");
                return;
            }
            return;
        }
        this.f2125n = false;
        v vVar2 = this.f2121j;
        if (vVar2 != null) {
            vVar2.pRC4y("BankFlow", "BankTabPasscodeFragment :: isBankDeviceBindingExist::false");
        }
        deviceBindingManager2.initiateBankDeviceBinding((AppCompatActivity) this.f2113b, this);
    }

    public final /* synthetic */ void e(View view) {
        String string = this.f2117f.getText().toString();
        if (!this.f2127p.isChecked()) {
            this.f2127p.setContentDescription(getString(YcaGN.pb_accessibility_hide_passcode));
            FtzTzIH2.eszJ2B0a(getActivity(), "passcode_hide", "forgot passcode", "login", "", this.f2108A);
            this.f2117f.setMask(ku.XbU7b.ANY_MARKER);
            this.f2117f.setText(string);
            return;
        }
        this.f2127p.setContentDescription(getString(YcaGN.pb_accessibility_show_passcode));
        this.f2117f.setMask(null);
        FtzTzIH2.eszJ2B0a(getActivity(), "passcode_show", "forgot passcode", "login", "", this.f2108A);
        this.f2117f.setText(string);
    }

    private void g() {
        this.f2119h = false;
        this.f2118g.removeCallbacks(this.f2110C);
        this.f2118g.removeCallbacks(this.f2111D);
        this.f2118g.postDelayed(this.f2111D, 500L);
    }

    public void a(int i10) {
        PinEntryView pinEntryView = this.f2117f;
        if (pinEntryView != null) {
            pinEntryView.setDigitBackground(i10);
        }
    }

    public final /* synthetic */ void d(View view) {
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        if (hicDZW.rJCQt16()) {
            hicDZW.zPJpxWz(this.f2113b, new Bundle(), PaymentBankConstants.DEFAULT_FLOW_TYPE_FORGOT_PASSCODE);
        }
    }

    public final void a(String str, boolean z10) {
        b(str, z10);
    }

    public final void b(String str, boolean z10) {
        v vVar = this.f2121j;
        if (vVar == null) {
            return;
        }
        vVar.n40GqHTQ(z10);
        this.f2121j.vY04b(str);
        try {
            String encryptedString = PasscodeEncryption.getEncryptedString(str);
            c(true);
            a(false);
            b(false);
            this.f2121j.i8UtiT(encryptedString, getClass().getSimpleName());
        } catch (Exception unused) {
        }
    }

    public final void h() {
        if (getActivity() == null) {
            return;
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f2117f.getWindowToken(), 0);
    }

    public final void i(final View view) {
        if (view == null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: G8.Xad7syi
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.g(view);
            }
        }, 100L);
    }

    public final void a(PDCSingletonHolder pDCSingletonHolder, Bundle bundle, Uri.Builder builder) {
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        hicDZW.q1ORKN(this.f2113b, bundle, hicDZW.aXYSYCVY(builder, pDCSingletonHolder.getDeeplink(), ""));
        this.f2135x = true;
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void d(String str) {
        if (str.equals("encryption_flow")) {
            a((Integer) (-1), "onAuthenticationFailed");
        } else {
            H8UuVVi.eszJ2B0a(getActivity(), "biometric_login", "login_failure", "onAuthenticationFailed", "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
            FtzTzIH2.eszJ2B0a(getActivity(), "passcode_unsuccessful", "passcode ppbl", "login", "", this.f2108A);
        }
    }

    public final void a(View view) {
        this.f2128q = (RelativeLayout) view.findViewById(O0DWnU.scrollview_child);
        this.f2122k = (TextView) view.findViewById(O0DWnU.bottominfo_tv);
        this.f2134w = (ImageView) view.findViewById(O0DWnU.iv_bottom);
        View viewFindViewById = view.findViewById(O0DWnU.root_lyt);
        j(view);
        if (getArguments() != null) {
            this.f2115d = getArguments().getInt(PaymentBankConstants.REDIRECT_TO, 0);
            this.f2120i = (Intent) getArguments().getParcelable(PaymentBankConstants.ARG_REDIRECT_INTENT);
            this.f2123l = getArguments().getBoolean(PaymentBankConstants.EXTRA_CAN_SKIP_PASSCODE, false);
            this.f2124m = getArguments().getBoolean(PaymentBankConstants.EXTRA_IS_PPB_LOGIN_FLOW, false);
            v vVar = this.f2121j;
            if (vVar != null) {
                vVar.pRC4y("BankFlow", "isPPBLoginFlow :: " + this.f2124m);
            }
        }
        if (this.f2115d != 100) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), 0);
            q();
        }
        Button button = (Button) view.findViewById(O0DWnU.btn_proceed);
        TextView textView = (TextView) view.findViewById(O0DWnU.tv_forgot_passcode);
        this.f2116e = (TextView) view.findViewById(O0DWnU.tv_passcode_error);
        this.f2117f = (PinEntryView) view.findViewById(O0DWnU.otpView);
        this.f2132u = (TextView) view.findViewById(O0DWnU.titlePasscodeScreen);
        this.f2133v = (TextView) view.findViewById(O0DWnU.subtitlePasscodeScreen);
        r();
        AjKBk.eszJ2B0a(this.f2117f, getString(YcaGN.pb_casa_accessibility_passcode_screen_passcode_view_desc), getString(YcaGN.pb_casa_accessibility_passcode_screen_passcode_view_action));
        AjKBk.eszJ2B0a(textView, getString(YcaGN.pb_casa_accessibility_passcode_screen_forgot_passcode_button_desc), getString(YcaGN.pb_casa_accessibility_passcode_screen_forgot_passcode_button_action));
        this.f2117f.setOnPinEnteredListener(new RFQ3AA8());
        this.f2127p = (CheckBox) view.findViewById(O0DWnU.payment_bank_set_passcode_img_show_hide);
        ImageView imageView = (ImageView) view.findViewById(O0DWnU.iv_back);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: G8.UhFXwfhx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.c(view2);
            }
        });
        AjKBk.eszJ2B0a(imageView, getString(YcaGN.pb_casa_accessibility_passcode_screen_back_button_desc), getString(YcaGN.pb_casa_accessibility_passcode_screen_back_button_action));
        textView.setOnClickListener(new View.OnClickListener() { // from class: G8.OTtpwH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.d(view2);
            }
        });
        this.f2127p.setOnClickListener(new View.OnClickListener() { // from class: G8.QeEV5ji
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.e(view2);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: G8.S104V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.f(view2);
            }
        });
    }

    public final void c(boolean z10) {
        if (z10) {
            if (this.f2114c.isShowing()) {
                return;
            }
            this.f2114c = ProgressDialog.show(getActivity(), "", getString(YcaGN.pb_please_wait_progress_msg), true);
        } else if (this.f2114c.isShowing()) {
            this.f2114c.dismiss();
        }
    }

    public final /* synthetic */ void c(View view) {
        b(false);
        this.f2118g.postDelayed(new LNd998w(), 100L);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void e(String str) {
        H8UuVVi.eszJ2B0a(getActivity(), "biometric_login", "login_failure", "keyInvalidated", "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        FtzTzIH2.eszJ2B0a(getActivity(), "passcode_unsuccessful", "passcode ppbl", "login", "", this.f2108A);
        this.f2131t.setVisibility(0);
        this.f2131t.setText(getString(YcaGN.pb_biometric_changes_detected));
        a(true);
        this.f2130s.setVisibility(8);
        BankSharedPrefs.clearPreviousBiometricCaches(PaymentsBankHelper.getImplListener().getApplicationContext(), PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
    }

    public final /* synthetic */ void f(View view) {
        String string = this.f2117f.getText().toString();
        if (string.length() == this.f2117f.getDigits()) {
            a(string, false);
        } else {
            this.f2116e.setText(YcaGN.pb_forgot_passwrd_invalid_passcode);
            a(true);
        }
    }

    public final void b(boolean z10) {
        View currentFocus = ((Activity) this.f2113b).getCurrentFocus();
        if (currentFocus != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f2113b.getSystemService("input_method");
            if (z10) {
                inputMethodManager.showSoftInputFromInputMethod(currentFocus.getWindowToken(), 0);
            } else {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    public final void b() {
        byte b10;
        PDCSingletonHolder pDCSingletonHolder = PDCSingletonHolder.getInstance();
        Bundle bundle = new Bundle();
        Uri.Builder builderBuildUpon = Uri.parse(FOuNY.rjljd6i()).buildUpon();
        PBUtils pBUtils = PBUtils.INSTANCE;
        if (!pBUtils.isEmpty(pDCSingletonHolder.getFdId())) {
            bundle.putString("fd_id", pDCSingletonHolder.getFdId());
            builderBuildUpon.appendQueryParameter("fd_id", pDCSingletonHolder.getFdId());
        }
        if (!pBUtils.isEmpty(pDCSingletonHolder.getGotoScreen())) {
            bundle.putString("goToScreen", pDCSingletonHolder.getGotoScreen());
            builderBuildUpon.appendQueryParameter("goToScreen", pDCSingletonHolder.getGotoScreen());
        }
        if (!pBUtils.isEmpty(pDCSingletonHolder.getOrderId())) {
            bundle.putString("order_id", pDCSingletonHolder.getOrderId());
            builderBuildUpon.appendQueryParameter("order_id", pDCSingletonHolder.getOrderId());
        }
        if (!pBUtils.isEmpty(pDCSingletonHolder.getQrCodeId())) {
            bundle.putString("pdc_qrcode_id", pDCSingletonHolder.getQrCodeId());
            builderBuildUpon.appendQueryParameter("pdc_qrcode_id", pDCSingletonHolder.getQrCodeId());
        }
        String featureType = pDCSingletonHolder.getFeatureType();
        int iHashCode = featureType.hashCode();
        if (iHashCode != -1252146626) {
            if (iHashCode != -343826921) {
                if (iHashCode != 688076178) {
                    if (iHashCode == 1583022657 && featureType.equals("redeem_fd")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (featureType.equals("manage_debit")) {
                    b10 = 3;
                } else {
                    b10 = -1;
                }
            } else if (featureType.equals(PaymentBankConstants.FEATURE_ACTIVATE_DORMANT_ACCOUNT)) {
                b10 = 2;
            } else {
                b10 = -1;
            }
        } else if (featureType.equals(PaymentBankConstants.FEATURE_FD_BREAK)) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 != 0 && b10 != 1) {
            a(pDCSingletonHolder, bundle, builderBuildUpon);
        } else {
            b(pDCSingletonHolder, bundle, builderBuildUpon);
        }
        pDCSingletonHolder.setGotoScreen(null);
        pDCSingletonHolder.setDeeplink(null);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void f() {
        u();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void b(PDCSingletonHolder pDCSingletonHolder, Bundle bundle, Uri.Builder builder) {
        double d10;
        if (pDCSingletonHolder.getDeeplink() != null) {
            Uri uri = Uri.parse(pDCSingletonHolder.getDeeplink());
            if (uri.getQueryParameter("amount_to_redeem") != null) {
                d10 = Double.parseDouble(uri.getQueryParameter("amount_to_redeem"));
            } else {
                d10 = 0.0d;
            }
        } else {
            d10 = 0.0d;
        }
        bundle.putString("goToScreen", pDCSingletonHolder.getFeatureType());
        builder.appendQueryParameter("goToScreen", pDCSingletonHolder.getFeatureType());
        if (d10 != 0.0d) {
            bundle.putString("amount_to_redeem", String.valueOf(d10));
            builder.appendQueryParameter("amount_to_redeem", String.valueOf(d10));
        }
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        hicDZW.q1ORKN(this.f2113b, bundle, hicDZW.aXYSYCVY(builder, pDCSingletonHolder.getDeeplink(), "amount_to_redeem"));
        this.f2135x = true;
    }

    public final void a(boolean z10) {
        if (z10) {
            o();
            this.f2116e.setVisibility(0);
        } else {
            a(UjGBKKw.prv_passcode_color);
            this.f2116e.setVisibility(8);
        }
    }

    public final /* synthetic */ void a(Kuh1mAB7 kuh1mAB7) {
        G8.MY3jR mY3jR = (G8.MY3jR) kuh1mAB7.eszJ2B0a();
        FragmentActivity activity = getActivity();
        if (activity != null && mY3jR != null && "Proceed FingerPrint".equals(mY3jR.eszJ2B0a()) && mY3jR.aXYSYCVY() != null) {
            new com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst(this, com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.rjljd6i.eszJ2B0a(getString(YcaGN.pb_finger_print_signup_header), "", getString(YcaGN.pb_finger_print_signup_desc), getString(YcaGN.pb_cancel))).uYRSwDm(activity, mY3jR.aXYSYCVY());
            H8UuVVi.eszJ2B0a(getActivity(), "biometric_first_setup", "biometric_validate_success", "", "", "/bank/biometric_first_setup/validate_biometric", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        } else {
            if (mY3jR == null || !mY3jR.eszJ2B0a().equals("Will do it later")) {
                return;
            }
            H8UuVVi.eszJ2B0a(getActivity(), "biometric_first_setup", "intent_no", "", "", "/bank/biometric_first_setup", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
            BankSharedPrefs.updateBiometricSettings(PaymentsBankHelper.getImplListener().getApplicationContext(), PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
        }
    }

    public final void j(View view) {
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void b(String str) {
        a(str, true);
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(int i10, String str, String str2) {
        if (str2.equals("decryption_flow")) {
            a(i10, str);
        } else {
            a(Integer.valueOf(i10), str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010  */
    /* JADX WARN: Code duplicated, block: B:12:0x0014  */
    public final void a(int i10, String str) {
        if (i10 == 7) {
            this.f2130s.setVisibility(8);
            this.f2131t.setVisibility(0);
            this.f2131t.setText(String.format("%s %s", getString(YcaGN.bank_fingerprint_access), str));
            a(true);
        } else if (i10 == 13) {
            f();
        } else if (i10 == 9) {
            this.f2130s.setVisibility(8);
            this.f2131t.setVisibility(0);
            this.f2131t.setText(String.format("%s %s", getString(YcaGN.bank_fingerprint_access), str));
            a(true);
        } else if (i10 == 10) {
            f();
        }
        H8UuVVi.eszJ2B0a(getActivity(), "biometric_login", "login_failure", str, "", "/bank/saving-account/login", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        FtzTzIH2.eszJ2B0a(getActivity(), "passcode_unsuccessful", "passcode ppbl", "login", "", this.f2108A);
    }

    public final void a(Integer num, String str) {
        H8UuVVi.eszJ2B0a(getActivity(), "biometric_first_setup", "biometric_validate_failure", num + ": " + str, "", "/bank/biometric_first_setup/validate_biometric", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        BankSharedPrefs.updateBiometricSettings(PaymentsBankHelper.getImplListener().getApplicationContext(), PaymentBankConstants.BIOMETRIC_SETTING_WILL_DO_IT_LATER);
        if (num.intValue() == -1 || num.intValue() == 13 || num.intValue() == 10) {
            return;
        }
        this.f2129r.wsnPLH().postValue(new G8.LNd998w(num.intValue(), str));
    }

    @Override // com.paytmbank.paymentsBank.biometricAuthWall.AAnYcst.MY3jR
    public void a(String str, String str2) {
        H8UuVVi.eszJ2B0a(getActivity(), "biometric_first_setup", "biometric_validate_success", "", "", "/bank/biometric_first_setup/validate_biometric", Ac.RFQ3AA8.GTM_VERTICAL_BANK_SAVINGS_ACCOUNT);
        this.f2130s.setVisibility(0);
        this.f2131t.setVisibility(0);
        this.f2131t.setText("");
        BankSharedPrefs.saveEncryptedData(PaymentsBankHelper.getImplListener().getApplicationContext(), str, str2, PaymentBankConstants.BIOMETRIC_SETTING_TURNED_ON);
    }

    @Override // G8.JmXmcSi
    public void a() {
        c(false);
        this.f2116e.setText(getString(YcaGN.check_your_network));
        a(true);
    }
}
