package p505qg;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.FtRxP0tp;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.BaseBottomSheetDialogFragment;
import net.one97.paytm.oauth.password.SetPasswordVM;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.view.PasswordStrengthLayout;
import p261ig.Gyx10a;
import p261ig.JmXmcSi;
import p261ig.NUIvmoc;
import p261ig.O5Z56VT6;
import p261ig.VI3TfJlk;
import p475pg.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class RFQ3AA8 extends BaseBottomSheetDialogFragment {
    public static String lw3QOa = "login_with_other_account";
    public static boolean qLTwSRg = false;
    public static String ytgMq = "key_dismiss";
    public boolean bBHqyf;
    public PasswordStrengthLayout cOkM2;
    public p445og.XbU7b ca3iT;
    public View dNE3s;
    public AppCompatEditText fdmP9GD;
    public AppCompatImageView gmzPK;
    public LottieAnimationView i2VlO;
    public BottomSheetBehavior njNibPNp;
    public AppCompatEditText pz7TsV;
    public boolean sRtu3PUY;
    public Button vo5p9AUA;
    public TextInputLayout vskcqLTQ;
    public TextInputLayout xINpNt2d;
    public boolean xnFvJEz;
    public SetPasswordVM zYD7SXW6;
    public p445og.N1vNRFSd zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!RFQ3AA8.this.sRtu3PUY) {
                if (OAuthUtils.egsKh(RFQ3AA8.this.fdmP9GD.getText().toString())) {
                    RFQ3AA8.this.xINpNt2d.setVisibility(8);
                    RFQ3AA8.this.cOkM2.setVisibility(8);
                    RFQ3AA8.this.vskcqLTQ.setVisibility(0);
                    RFQ3AA8.this.vskcqLTQ.requestFocus();
                    RFQ3AA8.this.vo5p9AUA.setText(RFQ3AA8.this.getString(NUIvmoc.btn_confirm));
                    RFQ3AA8.this.sRtu3PUY = true;
                    RFQ3AA8.this.gmzPK.setVisibility(0);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("password");
                    RFQ3AA8.this.sendGAEvent("/secure_password", "secure_password", "proceed_clicked", arrayList, null);
                    return;
                }
                TextInputLayout textInputLayout = RFQ3AA8.this.xINpNt2d;
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                int i10 = NUIvmoc.msg_invalid_password;
                textInputLayout.setError(rfq3aa8.getString(i10));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("password");
                arrayList2.add(RFQ3AA8.this.getString(i10));
                arrayList2.add(CJRConstants.APP);
                arrayList2.add(RFQ3AA8.this.cOkM2.getPasswordStrengthText());
                RFQ3AA8.this.sendGAEvent("/secure_password", "secure_password", "proceed_clicked", arrayList2, null);
                return;
            }
            if (!OAuthUtils.egsKh(RFQ3AA8.this.pz7TsV.getText().toString())) {
                TextInputLayout textInputLayout2 = RFQ3AA8.this.vskcqLTQ;
                RFQ3AA8 rfq3aa9 = RFQ3AA8.this;
                int i11 = NUIvmoc.msg_invalid_password;
                textInputLayout2.setError(rfq3aa9.getString(i11));
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("password");
                arrayList3.add(RFQ3AA8.this.getString(i11));
                arrayList3.add(CJRConstants.APP);
                RFQ3AA8.this.sendGAEvent("/secure_password", "secure_password", "confirm_clicked", arrayList3, null);
                return;
            }
            if (OAuthUtils.ceTXybVl(RFQ3AA8.this.fdmP9GD.getText().toString(), RFQ3AA8.this.pz7TsV.getText().toString())) {
                RFQ3AA8.this.sendGAEvent("/secure_password", "secure_password", "confirm_clicked", new ArrayList(), null);
                RFQ3AA8 rfq3aa10 = RFQ3AA8.this;
                rfq3aa10.dtqdTx(rfq3aa10.fdmP9GD.getText().toString());
                return;
            }
            TextInputLayout textInputLayout3 = RFQ3AA8.this.vskcqLTQ;
            RFQ3AA8 rfq3aa11 = RFQ3AA8.this;
            int i12 = NUIvmoc.msg_invalid_password_dont_match;
            textInputLayout3.setError(rfq3aa11.getString(i12));
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add("password");
            arrayList4.add(RFQ3AA8.this.getString(i12));
            arrayList4.add(CJRConstants.APP);
            RFQ3AA8.this.sendGAEvent("/secure_password", "secure_password", "confirm_clicked", arrayList4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnShowListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
            Window window = bottomSheetDialog.getWindow();
            int i10 = g13xi.W7Cnq5.design_bottom_sheet;
            window.findViewById(i10).setBackgroundResource(R.color.transparent);
            FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(i10);
            if (frameLayout != null) {
                RFQ3AA8.this.njNibPNp = BottomSheetBehavior.from(frameLayout);
            }
            RFQ3AA8.this.njNibPNp.setState(3);
        }
    }

    /* JADX INFO: renamed from: qg.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class ViewOnClickListenerC2207RFQ3AA8 implements View.OnClickListener {
        public ViewOnClickListenerC2207RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RFQ3AA8.this.dNE3s.getVisibility() == 8) {
                RFQ3AA8.this.sRtu3PUY = false;
                RFQ3AA8.this.vskcqLTQ.setVisibility(8);
                RFQ3AA8.this.pz7TsV.setText("");
                RFQ3AA8.this.xINpNt2d.setVisibility(0);
                RFQ3AA8.this.cOkM2.setVisibility(0);
                RFQ3AA8.this.vo5p9AUA.setText(RFQ3AA8.this.getString(NUIvmoc.btn_proceed));
                RFQ3AA8.this.gmzPK.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements DialogInterface.OnClickListener {
        public W7Cnq5() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            rfq3aa8.dtqdTx(rfq3aa8.fdmP9GD.getText().toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements RNKsLmd {
        public XbU7b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(JmXmcSi jmXmcSi) {
            RFQ3AA8.this.zPJpxWz();
            int i10 = jmXmcSi.eszJ2B0a;
            if (i10 == 101) {
                OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
                oAuthPreferenceHelper.qCP0O(RFQ3AA8.this.cOkM2.getPasswordStrengthText());
                oAuthPreferenceHelper.cn2fu(true);
                if (RFQ3AA8.this.ca3iT != null) {
                    RFQ3AA8.this.ca3iT.eszJ2B0a();
                }
                if (RFQ3AA8.this.isAdded()) {
                    Toast.makeText(RFQ3AA8.this.requireContext().getApplicationContext(), NUIvmoc.msg_pwd_saved, 0).show();
                }
                RFQ3AA8.this.zHXKq7();
                RFQ3AA8.this.dismissAllowingStateLoss();
                return;
            }
            if (i10 == 102) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("password");
                arrayList.add("api");
                RFQ3AA8.this.sendGAEvent("/secure_password", "secure_password", "confirm_clicked", arrayList, null);
                RFQ3AA8.this.dNE3s.setVisibility(8);
                RFQ3AA8.this.l67YuttP((U080F) jmXmcSi.aXYSYCVY, jmXmcSi.eLbhX59K);
            }
        }
    }

    public static RFQ3AA8 aDAs2Wj(boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        bundle.putBoolean(ytgMq, z10);
        bundle.putBoolean(lw3QOa, z11);
        rfq3aa8.setArguments(bundle);
        return rfq3aa8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        sendGAEvent("/secure_password", "secure_password", "login_to_a_diff_account", new ArrayList<>(), null);
        dismissAllowingStateLoss();
        OauthModule.uTIfLNK0().signOutAndLogin(getActivity(), true, OAuthUtils.GU39Hcg.SET_PASSWORD);
    }

    private void showProgress() {
        this.dNE3s.setVisibility(0);
        OAuthUtils.wZvYQ(this.i2VlO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zPJpxWz() {
        this.dNE3s.setVisibility(8);
        OAuthUtils.akPTh9t(this.i2VlO);
    }

    public final void dtqdTx(String str) {
        showProgress();
        this.zYD7SXW6.hdY4U1I(getContext(), str).observe(this, new XbU7b());
    }

    public void iQdQxA(p445og.XbU7b xbU7b) {
        this.ca3iT = xbU7b;
    }

    public void l67YuttP(U080F u080f, Throwable th2) {
        String string;
        String string2;
        if (OAuthUtils.jdF33N(getActivity(), this, (NetworkCustomError) th2)) {
            return;
        }
        if ((th2 instanceof NetworkCustomError) && u080f.getStatus() == -1) {
            string2 = getString(NUIvmoc.no_connection);
            string = getString(NUIvmoc.no_internet);
        } else {
            string = getString(NUIvmoc.some_went_wrong);
            string2 = null;
        }
        OAuthUtils.yiLiUsMh(getActivity(), string2, string, new W7Cnq5());
    }

    public final /* synthetic */ void lambda$onCreateView$1(View view) {
        zHXKq7();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, O5Z56VT6.BottomSheetDialogStyle);
        if (getArguments() != null) {
            this.bBHqyf = getArguments().getBoolean(ytgMq);
            this.xnFvJEz = getArguments().getBoolean(lw3QOa);
        }
        this.zYD7SXW6 = (SetPasswordVM) FtRxP0tp.eszJ2B0a(this).eszJ2B0a(SetPasswordVM.class);
        setCancelable(this.bBHqyf);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        sendGAEvent("/secure_password", "secure_password", "popup_loaded", new ArrayList<>(), null);
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        bottomSheetDialog.setOnShowListener(new MY3jR());
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        qLTwSRg = true;
        View viewInflate = layoutInflater.inflate(Gyx10a.bottomsheet_create_password, viewGroup, false);
        this.i2VlO = (LottieAnimationView) viewInflate.findViewById(VI3TfJlk.lottie_loader);
        this.vo5p9AUA = (Button) viewInflate.findViewById(VI3TfJlk.btnProceed);
        this.xINpNt2d = (TextInputLayout) viewInflate.findViewById(VI3TfJlk.til_password);
        this.fdmP9GD = (AppCompatEditText) viewInflate.findViewById(VI3TfJlk.et_password);
        this.vskcqLTQ = (TextInputLayout) viewInflate.findViewById(VI3TfJlk.til_password_reenter);
        this.pz7TsV = (AppCompatEditText) viewInflate.findViewById(VI3TfJlk.et_password_reenter);
        this.cOkM2 = (PasswordStrengthLayout) viewInflate.findViewById(VI3TfJlk.layoutPwdStrength);
        this.gmzPK = (AppCompatImageView) viewInflate.findViewById(VI3TfJlk.backArrowIcon);
        this.dNE3s = viewInflate.findViewById(VI3TfJlk.progressView);
        this.vo5p9AUA.setOnClickListener(new AAnYcst());
        this.gmzPK.setOnClickListener(new ViewOnClickListenerC2207RFQ3AA8());
        this.fdmP9GD.setFilters(new InputFilter[]{OAuthUtils.aXYSYCVY});
        this.fdmP9GD.addTextChangedListener(new LNd998w());
        this.pz7TsV.setFilters(new InputFilter[]{OAuthUtils.aXYSYCVY});
        this.pz7TsV.addTextChangedListener(new N1vNRFSd());
        TextView textView = (TextView) viewInflate.findViewById(VI3TfJlk.login_with_account);
        if (this.xnFvJEz) {
            textView.setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: qg.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.lambda$onCreateView$0(view);
                }
            });
        } else {
            textView.setVisibility(8);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(VI3TfJlk.iv_cross);
        if (this.bBHqyf) {
            imageView.setVisibility(0);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: qg.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.lambda$onCreateView$1(view);
                }
            });
        } else {
            imageView.setVisibility(8);
        }
        sendOpenScreenEvent("/secure_password");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        M7.U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        qLTwSRg = false;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        OAuthUtils.bsO5Vo(activity);
    }

    public void wfoNLtWI(p445og.N1vNRFSd n1vNRFSd) {
        this.zigsCJW = n1vNRFSd;
    }

    public final void zHXKq7() {
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity == null || OAuthUtils.mK94T(activity) || (intent = activity.getIntent()) == null) {
            return;
        }
        intent.setFlags(536870912);
        activity.startActivity(intent);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            RFQ3AA8.this.vskcqLTQ.setError(null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            RFQ3AA8.this.cOkM2.zPJpxWz(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            RFQ3AA8.this.xINpNt2d.setError(null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
