package easypay.actions;

import Oa.zP.COsHXoE;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import easypay.entity.AssistDetailsResponse;
import easypay.entity.AssistMetaData;
import easypay.entity.AssistUrlResponse;
import easypay.entity.NewConfigResponse;
import easypay.entity.Operation;
import easypay.listeners.WebClientListener;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import easypay.manager.EasypayWebViewClient;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import easypay.widget.PinEntryEditText;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class EasypayBrowserFragment extends p562sd.HicDZW implements View.OnClickListener, WebClientListener, CompoundButton.OnCheckedChangeListener {
    public HashMap c7YX1WU9;
    public LinearLayout cOkM2;
    public Operation cYUiV;
    public TextView dUMDR3;
    public ImageButton egwiL;
    public CountDownTimer fhDfH;
    public boolean gCEutX;
    public ImageView gWHlGdCk;
    public AppCompatActivity gmzPK;
    public String gzG2nSGx;
    public ImageView iAc5tE;
    public LottieAnimationView iKLSkMU1;
    public ConstraintLayout jG3Kcwxd;
    public ImageButton jac3rpKK;
    public ImageView jjhZYMmG;
    public LinearLayout kEFka3;
    public TextView kTQyJgB;
    public ConstraintLayout lMYBjm1Z;
    public EditText lw3QOa;
    public ImageView mmRtg;
    public AssistDetailsResponse njNibPNp;
    public boolean pJRO5;
    public ConstraintLayout pLwVUFgf;
    public TextView pl7gz;
    public EasypayWebViewClient pz7TsV;
    public TextView qIFPdAS;
    public EditText qLTwSRg;
    public TextView qfNLGfG;
    public Button rIHX3;
    public ConstraintLayout rVVCuD;
    public CheckBox sRtu3PUY;
    public TextView tEbMphw;
    public TextView tsE7SX;
    public Button unpHX;
    public TextView utI2b6;
    public boolean v89owQ;
    public WebView vo5p9AUA;
    public TextView vzUOf;
    public PinEntryEditText w8CBmK;
    public ConstraintLayout x7Pg0Y;
    public TextView xDFeab8G;
    public b xINpNt2d;
    public TextWatcher xKNXp;
    public volatile AssistMerchantDetails yTL1Gt;
    public EditText ytgMq;
    public easypay.actions.RFQ3AA8 zYD7SXW6;
    public HashMap fdmP9GD = new HashMap();
    public StringBuilder vskcqLTQ = new StringBuilder();
    public boolean dNE3s = false;
    public boolean i2VlO = true;
    public boolean zigsCJW = false;
    public boolean ca3iT = true;
    public boolean bBHqyf = false;
    public boolean xnFvJEz = false;
    public String nhkrxQ = "";
    public boolean aunfN = false;
    public boolean lxTJQA = false;
    public int hPPIn = 0;
    public TextView[] rNBr2J6 = new TextView[3];
    public int t6vEnjR = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(int i10, String str) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            EditText editText;
            try {
                int i10 = this.njNibPNp;
                if (i10 == 1) {
                    EasypayBrowserFragment.this.cOkM2.setVisibility(0);
                    if (EasypayBrowserFragment.this.sRtu3PUY.getVisibility() == 0) {
                        EasypayBrowserFragment.this.sRtu3PUY.setVisibility(8);
                        EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
                        easypayBrowserFragment.nhkrxQ = easypayBrowserFragment.lw3QOa.getText().toString();
                    }
                    EasypayBrowserFragment.this.ytgMq.setVisibility(0);
                    EasypayBrowserFragment.this.jac3rpKK.setVisibility(0);
                    EasypayBrowserFragment.this.egwiL.setVisibility(8);
                    EasypayBrowserFragment.this.lw3QOa.setVisibility(8);
                    EasypayBrowserFragment.this.qLTwSRg.setVisibility(8);
                    EasypayBrowserFragment.this.kEFka3.setVisibility(8);
                    if (EasypayBrowserFragment.this.unpHX.getVisibility() != 0) {
                        EasypayBrowserFragment.this.unpHX.setVisibility(0);
                    }
                    EasypayBrowserFragment.this.xDFeab8G.setVisibility(0);
                    String str = this.vo5p9AUA;
                    if (str == null) {
                        return;
                    } else {
                        EasypayBrowserFragment.this.ytgMq.setText(str);
                    }
                } else if (i10 == 0) {
                    if (EasypayBrowserFragment.this.ytgMq.getVisibility() == 0 || EasypayBrowserFragment.this.ytgMq.getVisibility() == 4) {
                        EasypayBrowserFragment.this.ytgMq.setVisibility(8);
                    }
                    if (EasypayBrowserFragment.this.xDFeab8G.getVisibility() == 0 || EasypayBrowserFragment.this.xDFeab8G.getVisibility() == 4) {
                        EasypayBrowserFragment.this.xDFeab8G.setVisibility(8);
                    }
                    if (EasypayBrowserFragment.this.sRtu3PUY.getVisibility() == 0 || EasypayBrowserFragment.this.sRtu3PUY.getVisibility() == 4) {
                        EasypayBrowserFragment.this.sRtu3PUY.setVisibility(8);
                    }
                    if (EasypayBrowserFragment.this.unpHX.getVisibility() == 0 || EasypayBrowserFragment.this.unpHX.getVisibility() == 4) {
                        View view = EasypayBrowserFragment.this.unpHX;
                        view.setVisibility(8);
                    }
                } else if (i10 == 3) {
                    EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
                    if (easypayBrowserFragment2.cOkM2 != null && (editText = easypayBrowserFragment2.ytgMq) != null) {
                        editText.setText("");
                    }
                } else if (i10 == 4) {
                    LinearLayout linearLayout = EasypayBrowserFragment.this.cOkM2;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                } else if (i10 == 5 && (view = EasypayBrowserFragment.this.cOkM2) != null) {
                    view.setVisibility(8);
                }
                if (this.njNibPNp == 6) {
                    EasypayBrowserFragment.this.cOkM2.setVisibility(0);
                    if (EasypayBrowserFragment.this.sRtu3PUY.getVisibility() == 0) {
                        EasypayBrowserFragment.this.sRtu3PUY.setVisibility(8);
                        EasypayBrowserFragment easypayBrowserFragment3 = EasypayBrowserFragment.this;
                        easypayBrowserFragment3.nhkrxQ = easypayBrowserFragment3.lw3QOa.getText().toString();
                    }
                    EasypayBrowserFragment.this.qLTwSRg.setVisibility(8);
                    EasypayBrowserFragment.this.ytgMq.setVisibility(0);
                    EasypayBrowserFragment.this.jac3rpKK.setVisibility(0);
                    EasypayBrowserFragment.this.egwiL.setVisibility(0);
                    EasypayBrowserFragment.this.lw3QOa.setVisibility(8);
                    EasypayBrowserFragment.this.kEFka3.setVisibility(8);
                    EasypayBrowserFragment.this.unpHX.setVisibility(8);
                    EasypayBrowserFragment.this.xDFeab8G.setVisibility(0);
                    String str2 = this.vo5p9AUA;
                    if (str2 == null) {
                        return;
                    }
                    EasypayBrowserFragment.this.ytgMq.setText(str2);
                }
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AXWzg4r implements Runnable {
        public AXWzg4r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            easypayBrowserFragment.dNE3s = true;
            CountDownTimer countDownTimer = easypayBrowserFragment.fhDfH;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            EasypayBrowserFragment.this.rVVCuD.setVisibility(8);
            EasypayBrowserFragment.this.jG3Kcwxd.setVisibility(0);
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_MINIMIZED, "true");
            EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
            if (!easypayBrowserFragment2.aunfN && easypayBrowserFragment2.lxTJQA) {
                easypayBrowserFragment2.iKLSkMU1.setVisibility(8);
                EasypayBrowserFragment.this.pl7gz.setText(Constants.ONE_TIME_PASSWORD_OTP);
                EasypayBrowserFragment.this.qIFPdAS.setVisibility(0);
                EasypayBrowserFragment.this.pl7gz.setVisibility(0);
                EasypayBrowserFragment.this.w8CBmK.setVisibility(0);
                EasypayBrowserFragment.this.jjhZYMmG.setVisibility(0);
                EasypayBrowserFragment.this.jjhZYMmG.setVisibility(0);
                EasypayBrowserFragment.this.rIHX3.setText(Constants.SUBMIT_OTP);
            }
            EasypayBrowserFragment.this.pXVfQS(false);
            EasypayBrowserFragment easypayBrowserFragment3 = EasypayBrowserFragment.this;
            easypayBrowserFragment3.pJRO5 = true;
            easypayBrowserFragment3.a(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements Runnable {
        public final /* synthetic */ ArrayList njNibPNp;

        public Bv3FS(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.njNibPNp.size();
            for (int i10 = size - 1; i10 >= 0; i10 += -1) {
                EasypayBrowserFragment.this.rNBr2J6[(size - i10) - 1].setText((CharSequence) this.njNibPNp.get(i10));
                AssistLogs.printLog("" + ((String) this.njNibPNp.get(i10)) + " USER ID", this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements Runnable {
        public final /* synthetic */ boolean njNibPNp;

        public GU39Hcg(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.sRtu3PUY.setChecked(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Gyx10a implements Runnable {
        public Gyx10a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Button button;
            boolean z10;
            PinEntryEditText pinEntryEditText = EasypayBrowserFragment.this.w8CBmK;
            if (pinEntryEditText == null || pinEntryEditText.getText() == null) {
                return;
            }
            int length = EasypayBrowserFragment.this.w8CBmK.getText().toString().length();
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            if (!easypayBrowserFragment.pJRO5) {
                if (easypayBrowserFragment.v89owQ) {
                    easypayBrowserFragment.qCGxj(qu.RFQ3AA8.btn_submit_otp, Boolean.FALSE);
                    return;
                }
                return;
            }
            if (length == 6) {
                button = easypayBrowserFragment.rIHX3;
                if (button != null) {
                    z10 = true;
                    button.setEnabled(z10);
                    EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
                    easypayBrowserFragment2.rIHX3.setTextColor(easypayBrowserFragment2.getResources().getColor(qu.MY3jR.white));
                }
            } else {
                button = easypayBrowserFragment.rIHX3;
                if (button != null) {
                    z10 = false;
                    button.setEnabled(z10);
                    EasypayBrowserFragment easypayBrowserFragment3 = EasypayBrowserFragment.this;
                    easypayBrowserFragment3.rIHX3.setTextColor(easypayBrowserFragment3.getResources().getColor(qu.MY3jR.white));
                }
            }
            EasypayBrowserFragment.this.qCGxj(qu.RFQ3AA8.btn_submit_otp, Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class H8UuVVi implements Runnable {
        public H8UuVVi() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
                b bVar = easypayBrowserFragment.xINpNt2d;
                if (bVar != null) {
                    bVar.uTIfLNK0(easypayBrowserFragment.c7YX1WU9, easypayBrowserFragment.njNibPNp);
                }
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public HicDZW(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.njNibPNp;
            if (str == Constants.DETECTED) {
                EasypayBrowserFragment.this.iKLSkMU1.setVisibility(8);
                EasypayBrowserFragment.this.utI2b6.setText(Constants.ONE_TIME_PASSWORD_DETECTED);
                EasypayBrowserFragment.this.dUMDR3.setVisibility(8);
                EasypayBrowserFragment.this.utI2b6.setVisibility(0);
                EasypayBrowserFragment.this.pl7gz.setVisibility(8);
                EasypayBrowserFragment.this.w8CBmK.setVisibility(0);
                EasypayBrowserFragment.this.qIFPdAS.setVisibility(8);
                EasypayBrowserFragment.this.rIHX3.setText(Constants.SUBMIT_NOW);
                EasypayBrowserFragment.this.pLwVUFgf.setVisibility(4);
                EasypayBrowserFragment.this.x7Pg0Y.setVisibility(0);
                EasypayBrowserFragment.this.lMYBjm1Z.setVisibility(0);
                return;
            }
            if (str == Constants.NOT_DETECTED) {
                EasypayBrowserFragment.this.iKLSkMU1.setVisibility(8);
                EasypayBrowserFragment.this.utI2b6.setVisibility(8);
                EasypayBrowserFragment.this.pl7gz.setText(Constants.ONE_TIME_PASSWORD_OTP);
                EasypayBrowserFragment.this.dUMDR3.setText(Constants.COULD_NOT_BE_DETECTED);
                EasypayBrowserFragment.this.qIFPdAS.setVisibility(0);
                EasypayBrowserFragment.this.pl7gz.setVisibility(0);
                EasypayBrowserFragment.this.dUMDR3.setVisibility(0);
                EasypayBrowserFragment.this.w8CBmK.setVisibility(0);
                EasypayBrowserFragment.this.jjhZYMmG.setVisibility(0);
                EasypayBrowserFragment.this.jjhZYMmG.setVisibility(0);
                EasypayBrowserFragment.this.rIHX3.setText(Constants.SUBMIT_OTP);
                EasypayBrowserFragment.this.x7Pg0Y.setVisibility(0);
                EasypayBrowserFragment.this.lMYBjm1Z.setVisibility(0);
                ((InputMethodManager) EasypayBrowserFragment.this.getActivity().getSystemService("input_method")).toggleSoftInputFromWindow(EasypayBrowserFragment.this.w8CBmK.getApplicationWindowToken(), 2, 0);
                EasypayBrowserFragment.this.w8CBmK.requestFocus();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements Runnable {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public JQAVH(boolean z10, int i10) {
            this.njNibPNp = z10;
            this.vo5p9AUA = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.njNibPNp) {
                EasypayBrowserFragment.this.kEFka3.setVisibility(8);
                for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
                    EasypayBrowserFragment.this.rNBr2J6[i10].setVisibility(8);
                }
                return;
            }
            EasypayBrowserFragment.this.kEFka3.setVisibility(0);
            int i11 = 0;
            while (i11 < 3) {
                if (i11 >= this.vo5p9AUA || EasypayBrowserFragment.this.rNBr2J6[i11].getText().equals(EasypayBrowserFragment.this.gzG2nSGx)) {
                    TextView textView = EasypayBrowserFragment.this.rNBr2J6[i11];
                    textView.setVisibility(8);
                } else {
                    EasypayBrowserFragment.this.rNBr2J6[i11].setVisibility(0);
                }
                i11++;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JmXmcSi implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public JmXmcSi(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.c(false);
            EasypayBrowserFragment.this.gzG2nSGx = this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            EasypayBrowserFragment.this.cOkM2.setVisibility(0);
            EasypayBrowserFragment.this.ytgMq.setVisibility(8);
            EasypayBrowserFragment.this.jac3rpKK.setVisibility(8);
            EasypayBrowserFragment.this.xDFeab8G.setVisibility(8);
            EasypayBrowserFragment.this.unpHX.setVisibility(8);
            EasypayBrowserFragment.this.qLTwSRg.setVisibility(8);
            EasypayBrowserFragment.this.egwiL.setVisibility(0);
            EasypayBrowserFragment.this.sRtu3PUY.setVisibility(0);
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            easypayBrowserFragment.c(easypayBrowserFragment.i2VlO);
            EasypayBrowserFragment.this.lw3QOa.setVisibility(0);
            EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
            if (!easypayBrowserFragment2.xnFvJEz || (bVar = easypayBrowserFragment2.xINpNt2d) == null || bVar.yxejkub() <= 1) {
                return;
            }
            EasypayBrowserFragment.this.kEFka3.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ AssistUrlResponse njNibPNp;

        public MY3jR(AssistUrlResponse assistUrlResponse) {
            this.njNibPNp = assistUrlResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (EasypayBrowserFragment.this.vpxfL5(this.njNibPNp.getUrl(), EasypayBrowserFragment.this.vo5p9AUA.getUrl())) {
                EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
                WebView webView = easypayBrowserFragment.vo5p9AUA;
                easypayBrowserFragment.checkAssistFlow(webView, webView.getUrl());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Runnable {
        public N1vNRFSd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.ytgMq.setVisibility(0);
            EasypayBrowserFragment.this.jac3rpKK.setVisibility(0);
            EasypayBrowserFragment.this.xDFeab8G.setVisibility(0);
            EasypayBrowserFragment.this.unpHX.setVisibility(0);
            EasypayBrowserFragment.this.egwiL.setVisibility(8);
            EasypayBrowserFragment.this.qLTwSRg.setVisibility(8);
            EasypayBrowserFragment.this.sRtu3PUY.setVisibility(8);
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            easypayBrowserFragment.i2VlO = easypayBrowserFragment.sRtu3PUY.isChecked();
            EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
            easypayBrowserFragment2.nhkrxQ = easypayBrowserFragment2.lw3QOa.getText().toString();
            EasypayBrowserFragment.this.lw3QOa.setVisibility(8);
            EasypayBrowserFragment.this.kEFka3.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class NUIvmoc implements Runnable {
        public NUIvmoc() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment easypayBrowserFragment;
            View view;
            AssistLogs.printLog("ClickListener set for views", this);
            if (EasypayBrowserFragment.this.yTL1Gt.getIsPayTypeNB()) {
                EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
                easypayBrowserFragment2.tEbMphw.setOnClickListener(easypayBrowserFragment2);
                EasypayBrowserFragment easypayBrowserFragment3 = EasypayBrowserFragment.this;
                easypayBrowserFragment3.vzUOf.setOnClickListener(easypayBrowserFragment3);
                EasypayBrowserFragment easypayBrowserFragment4 = EasypayBrowserFragment.this;
                easypayBrowserFragment4.tsE7SX.setOnClickListener(easypayBrowserFragment4);
                EasypayBrowserFragment easypayBrowserFragment5 = EasypayBrowserFragment.this;
                easypayBrowserFragment5.xDFeab8G.setOnClickListener(easypayBrowserFragment5);
                EasypayBrowserFragment easypayBrowserFragment6 = EasypayBrowserFragment.this;
                easypayBrowserFragment6.egwiL.setOnClickListener(easypayBrowserFragment6);
                EasypayBrowserFragment easypayBrowserFragment7 = EasypayBrowserFragment.this;
                easypayBrowserFragment7.jac3rpKK.setOnClickListener(easypayBrowserFragment7);
                EasypayBrowserFragment easypayBrowserFragment8 = EasypayBrowserFragment.this;
                easypayBrowserFragment8.sRtu3PUY.setOnClickListener(easypayBrowserFragment8);
                easypayBrowserFragment = EasypayBrowserFragment.this;
                view = easypayBrowserFragment.unpHX;
            } else {
                EasypayBrowserFragment easypayBrowserFragment9 = EasypayBrowserFragment.this;
                easypayBrowserFragment9.gWHlGdCk.setOnClickListener(easypayBrowserFragment9);
                EasypayBrowserFragment easypayBrowserFragment10 = EasypayBrowserFragment.this;
                easypayBrowserFragment10.qfNLGfG.setOnClickListener(easypayBrowserFragment10);
                EasypayBrowserFragment easypayBrowserFragment11 = EasypayBrowserFragment.this;
                easypayBrowserFragment11.rIHX3.setOnClickListener(easypayBrowserFragment11);
                EasypayBrowserFragment easypayBrowserFragment12 = EasypayBrowserFragment.this;
                easypayBrowserFragment12.iAc5tE.setOnClickListener(easypayBrowserFragment12);
                easypayBrowserFragment = EasypayBrowserFragment.this;
                view = easypayBrowserFragment.mmRtg;
            }
            view.setOnClickListener(easypayBrowserFragment);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class O5Z56VT6 implements Runnable {
        public O5Z56VT6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            easypayBrowserFragment.dNE3s = false;
            ConstraintLayout constraintLayout = easypayBrowserFragment.rVVCuD;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            EasypayBrowserFragment.this.jG3Kcwxd.setVisibility(8);
            EasypayBrowserFragment.this.n();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public RFQ3AA8(View view, int i10) {
            this.njNibPNp = view;
            this.vo5p9AUA = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.njNibPNp;
            if (view != null) {
                view.setVisibility(this.vo5p9AUA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public SFMiYa(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.kTQyJgB.setText(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F implements Runnable {
        public U080F() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.w8CBmK.setText("");
            if (EasypayBrowserFragment.this.yTL1Gt == null) {
                return;
            }
            EasypayBrowserFragment.this.yTL1Gt.geTxnBank();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VI3TfJlk implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public VI3TfJlk(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.w8CBmK.setText(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy extends CountDownTimer {
        public final /* synthetic */ String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(long j10, long j11, String str) {
            super(j10, j11);
            this.eszJ2B0a = str;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (EasypayBrowserFragment.this.qfNLGfG.getVisibility() == 0) {
                AssistMerchantDetails.getInstance().logNewEvents(Constants.TIMESTAMP_SUBMIT_OTP_AUTO, d.zPJpxWz());
                EasypayBrowserFragment.this.m();
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_PAUSE_BUTTON_TAPPED, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_PAUSE_BUTTON_TAPPED, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTO_SUBMIT_ASSIST_EVENTS, "true");
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_AUTO_SUBMIT_ASSIST_EVENTS, "true");
                easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_AUTO_SUBMIT_ASSIST_EVENTS);
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_OTP_MANUALLY_REQUESTED, SDKConstants.FALSE);
                AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_OTP_MANUALLY_REQUESTED, SDKConstants.FALSE);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            String string;
            StringBuilder sb2;
            String str;
            long j11 = j10 / 1000;
            if (j11 <= 1) {
                if (j11 == 1) {
                    sb2 = new StringBuilder();
                    sb2.append(this.eszJ2B0a);
                    sb2.append(" ");
                    sb2.append(j11);
                    str = " second";
                } else {
                    onFinish();
                    string = "";
                }
                AssistLogs.printLog("Timer countdown:" + string, this);
                EasypayBrowserFragment.this.c(string);
            }
            sb2 = new StringBuilder();
            sb2.append(this.eszJ2B0a);
            sb2.append(" ");
            sb2.append(j11);
            str = " seconds";
            sb2.append(str);
            string = sb2.toString();
            AssistLogs.printLog("Timer countdown:" + string, this);
            EasypayBrowserFragment.this.c(string);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public W7Cnq5(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.lw3QOa.setText(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XR9Xco implements Runnable {
        public XR9Xco() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            easypay.actions.RFQ3AA8 rfq3aa8 = easypayBrowserFragment.zYD7SXW6;
            if (rfq3aa8 != null) {
                rfq3aa8.oZ7qYn(easypayBrowserFragment.fdmP9GD);
                EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
                easypayBrowserFragment2.hmKWj3((Operation) easypayBrowserFragment2.fdmP9GD.get(Constants.FILLER_FROM_CODE));
                EasypayBrowserFragment.this.zYD7SXW6.osx7Pl0E(Constants.FILLER_FROM_WEB);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public XbU7b(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasypayBrowserFragment.this.qLTwSRg.setText(this.njNibPNp);
            EasypayBrowserFragment.this.cOkM2.setVisibility(0);
            EasypayBrowserFragment.this.ytgMq.setVisibility(8);
            EasypayBrowserFragment.this.lw3QOa.setVisibility(8);
            EasypayBrowserFragment.this.qLTwSRg.setVisibility(0);
            EasypayBrowserFragment.this.jac3rpKK.setVisibility(0);
            EasypayBrowserFragment.this.xDFeab8G.setVisibility(8);
            EasypayBrowserFragment.this.unpHX.setVisibility(0);
            EasypayBrowserFragment.this.egwiL.setVisibility(8);
            EasypayBrowserFragment.this.sRtu3PUY.setVisibility(8);
            EasypayBrowserFragment.this.lw3QOa.setVisibility(8);
            EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
            easypayBrowserFragment.i2VlO = easypayBrowserFragment.sRtu3PUY.isChecked();
            EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
            easypayBrowserFragment2.nhkrxQ = easypayBrowserFragment2.lw3QOa.getText().toString();
            EasypayBrowserFragment.this.kEFka3.setVisibility(8);
        }
    }

    private void a() {
        this.vo5p9AUA.addJavascriptInterface(this.yTL1Gt.getEasyPayHelper(), Constants.TAG);
    }

    private void b() {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new NUIvmoc());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fk0tr(boolean z10, String str) {
        if (str == null) {
            str = this.gzG2nSGx;
        }
        b bVar = this.xINpNt2d;
        int iYxejkub = bVar == null ? 0 : bVar.yxejkub();
        if (iYxejkub == 1) {
            LinearLayout linearLayout = this.kEFka3;
            if (z10) {
                linearLayout.setVisibility(0);
                this.rNBr2J6[0].setVisibility(0);
                this.rNBr2J6[0].setText(this.gzG2nSGx);
            } else {
                linearLayout.setVisibility(8);
                this.rNBr2J6[0].setVisibility(8);
            }
        } else if (iYxejkub > 1) {
            for (int i10 = 0; i10 < iYxejkub; i10++) {
                if (this.rNBr2J6[i10].getText().equals(str)) {
                    this.rNBr2J6[i10].setVisibility(8);
                } else if (!this.rNBr2J6[i10].getText().equals("")) {
                    this.rNBr2J6[i10].setVisibility(0);
                }
            }
        }
        c(z10);
    }

    private void g() {
        View view = getView();
        if (view != null) {
            this.cOkM2 = (LinearLayout) view.findViewById(qu.RFQ3AA8.ll_nb_login);
            this.sRtu3PUY = (CheckBox) view.findViewById(qu.RFQ3AA8.cb_nb_userId);
            this.ytgMq = (EditText) view.findViewById(qu.RFQ3AA8.et_nb_password);
            this.qLTwSRg = (EditText) view.findViewById(qu.RFQ3AA8.et_nb_captcha);
            this.lw3QOa = (EditText) view.findViewById(qu.RFQ3AA8.et_nb_userIdCustomerId);
            this.kEFka3 = (LinearLayout) view.findViewById(qu.RFQ3AA8.ll_nb_user_id_Selector);
            this.unpHX = (Button) view.findViewById(qu.RFQ3AA8.bt_netbanking_submit);
            this.tEbMphw = (TextView) view.findViewById(qu.RFQ3AA8.tv_user_id_one);
            this.vzUOf = (TextView) view.findViewById(qu.RFQ3AA8.tv_user_id_two);
            this.tsE7SX = (TextView) view.findViewById(qu.RFQ3AA8.tv_user_id_three);
            this.jac3rpKK = (ImageButton) view.findViewById(qu.RFQ3AA8.nb_image_bt_previous);
            this.egwiL = (ImageButton) view.findViewById(qu.RFQ3AA8.nb_image_bt_next);
            this.xDFeab8G = (TextView) view.findViewById(qu.RFQ3AA8.img_pwd_show);
            this.xKNXp = new Lx1jI();
            TextView[] textViewArr = this.rNBr2J6;
            textViewArr[0] = this.tEbMphw;
            textViewArr[1] = this.vzUOf;
            textViewArr[2] = this.tsE7SX;
            this.ytgMq.setText("");
            this.lw3QOa.setText("");
            this.sRtu3PUY.setOnCheckedChangeListener(this);
            this.sRtu3PUY.setButtonDrawable(qu.AAnYcst.ic_checkbox_selected);
            this.lw3QOa.addTextChangedListener(this.xKNXp);
            Drawable drawable = this.gmzPK.getBaseContext().getResources().getDrawable(qu.AAnYcst.ic_show_passcode);
            drawable.setBounds(0, 0, 24, 24);
            this.xDFeab8G.setCompoundDrawables(drawable, null, null, null);
        }
    }

    private void h() {
        View view = getView();
        if (view != null) {
            this.mmRtg = (ImageView) view.findViewById(qu.RFQ3AA8.img_show_assist);
            this.gWHlGdCk = (ImageView) view.findViewById(qu.RFQ3AA8.img_hide_assist);
            this.w8CBmK = (PinEntryEditText) view.findViewById(qu.RFQ3AA8.edit_text_otp);
            this.kTQyJgB = (TextView) view.findViewById(qu.RFQ3AA8.tv_submit_otp_time);
            this.qfNLGfG = (TextView) view.findViewById(qu.RFQ3AA8.tv_tap_to_pause);
            this.rIHX3 = (Button) view.findViewById(qu.RFQ3AA8.btn_submit_otp);
            this.rVVCuD = (ConstraintLayout) view.findViewById(qu.RFQ3AA8.cl_show_assist);
            this.jG3Kcwxd = (ConstraintLayout) view.findViewById(qu.RFQ3AA8.cl_hide_assist);
            this.pLwVUFgf = (ConstraintLayout) view.findViewById(qu.RFQ3AA8.cl_show_assist_upper);
            this.iAc5tE = (ImageView) view.findViewById(qu.RFQ3AA8.img_paytm_assist_banner);
            this.pl7gz = (TextView) view.findViewById(qu.RFQ3AA8.tv_text_otp_label);
            this.dUMDR3 = (TextView) view.findViewById(qu.RFQ3AA8.tv_text_otp_label2);
            this.utI2b6 = (TextView) view.findViewById(qu.RFQ3AA8.tv_otp_detected_text);
            this.qIFPdAS = (TextView) view.findViewById(qu.RFQ3AA8.tv_enter_otp_manually_text);
            this.iKLSkMU1 = (LottieAnimationView) view.findViewById(qu.RFQ3AA8.ltv_loading_otp);
            this.jjhZYMmG = (ImageView) view.findViewById(qu.RFQ3AA8.img_not_filled_otp_error);
            this.x7Pg0Y = (ConstraintLayout) view.findViewById(qu.RFQ3AA8.cl_show_assist_lower);
            this.lMYBjm1Z = (ConstraintLayout) view.findViewById(qu.RFQ3AA8.ll_enter_otp_text);
            a(true);
            nXpFZpm(this.iKLSkMU1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hmKWj3(Operation operation) {
        try {
            this.cYUiV = operation;
            if (this.w8CBmK != null) {
                AssistLogs.printLog("Text Watcher", this);
                this.w8CBmK.addTextChangedListener(new LksRT6());
                this.w8CBmK.setTag(operation);
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    private void j() {
        if (!this.lxTJQA) {
            this.lxTJQA = true;
        }
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new AXWzg4r());
        }
    }

    private void l() {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new O5Z56VT6());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.lxTJQA = false;
        AssistDetailsResponse assistDetailsResponse = this.njNibPNp;
        if (assistDetailsResponse == null || !this.zigsCJW) {
            return;
        }
        if ("CC".equalsIgnoreCase(assistDetailsResponse.getPayType()) || "DC".equalsIgnoreCase(this.njNibPNp.getPayType())) {
            this.zYD7SXW6.ivfTYNl((Operation) this.fdmP9GD.get(Constants.SUBMIT_BTN));
        }
    }

    public static void nXpFZpm(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.loop(true);
        lottieAnimationView.playAnimation();
    }

    public static EasypayBrowserFragment ydWkWRd() {
        return new EasypayBrowserFragment();
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageFinish(WebView webView, String str) {
        if (this.yTL1Gt != null) {
            this.yTL1Gt.setTimeFinish(System.currentTimeMillis() + "");
        }
        StringBuilder sb2 = this.vskcqLTQ;
        if (sb2 != null) {
            sb2.append(str);
            this.vskcqLTQ.append("|");
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcPageStart(WebView webView, String str, Bitmap bitmap) {
        if (this.yTL1Gt != null) {
            this.yTL1Gt.setTimeStart(System.currentTimeMillis() + "");
        }
    }

    @Override // easypay.listeners.WebClientListener
    public boolean WcshouldOverrideUrlLoading(WebView webView, Object obj) {
        return false;
    }

    public void bglEEIR(String str, int i10) {
        this.gmzPK.runOnUiThread(new AAnYcst(i10, str));
    }

    public void c() {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new U080F());
        }
    }

    public void checkAssistFlow(WebView webView, String str) {
        String str2;
        AssistLogs.printLog("Activity Instance(Check Assist flow):" + this.gmzPK.toString(), this);
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity == null || appCompatActivity.isFinishing()) {
            AppCompatActivity appCompatActivity2 = this.gmzPK;
            if (appCompatActivity2 == null) {
                str2 = "Activity null";
            } else if (!appCompatActivity2.isFinishing()) {
                return;
            } else {
                str2 = "Activity has started finishing";
            }
            AssistLogs.printLog(str2, this);
            return;
        }
        try {
            AssistDetailsResponse assistDetailsResponse = this.njNibPNp;
            if (assistDetailsResponse == null) {
                AssistLogs.printLog("imDetail resoinse Null", this);
                return;
            }
            if (assistDetailsResponse.getBank().equalsIgnoreCase(this.yTL1Gt.geTxnBank())) {
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_BANK_ENABLED, this.njNibPNp.getEnabled().toString());
                if (this.njNibPNp.getEnabled().booleanValue()) {
                    easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(this.yTL1Gt, Constants.EVENTS_IS_BANK_ENABLED);
                    for (int i10 = 0; i10 < this.njNibPNp.getResponse().size(); i10++) {
                        if (!str.toLowerCase().contains("paytm") && this.njNibPNp.getResponse().get(i10).getUrl().equals("LOGGER_SCRIPT_LOAD")) {
                            webView.evaluateJavascript(this.njNibPNp.getResponse().get(i10).getOperations().get(0).getJsTemplate().replace("CARDINFO", AssistMerchantDetails.getInstance().getDetailString()), new Jg4Z0Io9());
                        }
                        if (str.contains(this.njNibPNp.getResponse().get(i10).getUrl())) {
                            this.bBHqyf = true;
                            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_URL_MIS_MATCH, SDKConstants.FALSE);
                            lJbmTkk(webView, str, this.njNibPNp);
                        }
                    }
                    if (this.bBHqyf) {
                        return;
                    }
                    AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_URL_MIS_MATCH, "true");
                    AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_MIS_MATCH_URL, str);
                    return;
                }
            } else {
                AssistLogs.printLog("Config JSON picked from cache doesn't have same bank name", this);
            }
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_POPPED, SDKConstants.FALSE);
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public boolean d() {
        return this.i2VlO;
    }

    public void e() {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new N1vNRFSd());
        }
    }

    public void f() {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new LNd998w());
        }
    }

    public StringBuilder getRedirectUrl() {
        return this.vskcqLTQ;
    }

    public void h8vFiYqL(boolean z10) {
        this.xnFvJEz = z10;
    }

    public final void hYBrF(HashMap map, String str, AssistDetailsResponse assistDetailsResponse) {
        for (AssistUrlResponse assistUrlResponse : assistDetailsResponse.getResponse()) {
            if (str.contains(assistUrlResponse.getUrl())) {
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_ACS_URL, str);
                ArrayList<Operation> operations = assistUrlResponse.getOperations();
                if (operations != null && !operations.isEmpty()) {
                    for (Operation operation : operations) {
                        map.put(operation.getActionType(), operation);
                    }
                }
            }
        }
    }

    public void i() {
        ImageView imageView = this.mmRtg;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        l();
    }

    public boolean isAssistLayoutPopped() {
        return this.zigsCJW;
    }

    public void jMuFaJ(int i10, boolean z10) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new JQAVH(z10, i10));
        }
    }

    public final void lJbmTkk(WebView webView, String str, AssistDetailsResponse assistDetailsResponse) {
        Exception exc;
        EasypayBrowserFragment easypayBrowserFragment;
        try {
            AssistLogs.printLog("In assistNewFlow():mdetailresponse=" + this.njNibPNp.getBank() + p497q7.SFMiYa.COLON + this.njNibPNp.getResponse(), this);
            if (this.njNibPNp != null) {
                if (!assistDetailsResponse.getPayType().equalsIgnoreCase("CC")) {
                    try {
                        if (!assistDetailsResponse.getPayType().equalsIgnoreCase("DC")) {
                            if ("NB".equalsIgnoreCase(assistDetailsResponse.getPayType())) {
                                HashMap map = new HashMap();
                                this.c7YX1WU9 = map;
                                hYBrF(map, str, assistDetailsResponse);
                                if (this.xINpNt2d == null) {
                                    AssistLogs.printLog("Making object NBHelper", this);
                                    this.xINpNt2d = new b(this.c7YX1WU9, this.vo5p9AUA, this.gmzPK, assistDetailsResponse);
                                }
                                if (this.c7YX1WU9.size() > 0) {
                                    AssistLogs.printLog("Starting NB features", this);
                                    new Handler().postDelayed(new H8UuVVi(), 1000L);
                                    return;
                                }
                            }
                        }
                    } catch (Exception e10) {
                        exc = e10;
                        AssistLogs.printError("EXCEPTION", this, exc);
                        return;
                    }
                }
                HashMap map2 = new HashMap();
                this.fdmP9GD = map2;
                hYBrF(map2, str, assistDetailsResponse);
                if (this.zYD7SXW6 == null) {
                    AssistLogs.printLog("Making object NewOtpHelper", this);
                    easypayBrowserFragment = this;
                    try {
                        easypayBrowserFragment.zYD7SXW6 = new easypay.actions.RFQ3AA8(this.gmzPK, webView, easypayBrowserFragment, this.pz7TsV, this.fdmP9GD);
                    } catch (Exception e11) {
                        e = e11;
                        exc = e;
                        AssistLogs.printError("EXCEPTION", this, exc);
                        return;
                    }
                } else {
                    easypayBrowserFragment = this;
                }
                if (easypayBrowserFragment.fdmP9GD.size() > 0) {
                    AssistLogs.printLog("Easypay browser fragment:fire do action-Filler from web ", this);
                    new Handler().postDelayed(new XR9Xco(), 1000L);
                }
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    public void minimizeAssist() {
        ImageView imageView = this.gWHlGdCk;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        j();
    }

    public void n() {
        AssistLogs.printLog("Toggle Submit button State : Assist Layout Visible: " + isAssistLayoutPopped(), this);
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new Gyx10a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 121 && i11 == -1) {
            AssistLogs.printLog("NO SMS permission, user consent received", this);
            if (intent != null) {
                AssistLogs.printLog("NO SMS permission, message data received", this);
                String stringExtra = intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                if (this.zYD7SXW6 != null) {
                    AssistLogs.printLog("NO SMS permission, sending message to OtpHelper", this);
                    easypay.actions.N1vNRFSd.oZ7qYn().ivfTYNl(stringExtra, "", false);
                }
            }
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        CheckBox checkBox;
        this.i2VlO = z10;
        if (!z10 || (checkBox = this.sRtu3PUY) == null) {
            CheckBox checkBox2 = this.sRtu3PUY;
            if (checkBox2 != null) {
                checkBox2.setButtonDrawable(qu.AAnYcst.ic_checkbox_unselected);
                return;
            }
            return;
        }
        checkBox.setButtonDrawable(qu.AAnYcst.ic_checkbox_selected);
        SharedPreferences.Editor editorEdit = this.gmzPK.getSharedPreferences(Constants.BANKPREF, 0).edit();
        editorEdit.putString(Constants.USER_ID_NET_BANK_KEY, "abcd");
        editorEdit.apply();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        HashMap map;
        b bVar;
        Operation operation;
        HashMap map2;
        b bVar2;
        String str2 = Constants.PREVIOUS_BTN;
        try {
            AssistLogs.printLog("Click event received for view ID:" + view.getId(), this);
            if (view.getId() == qu.RFQ3AA8.img_hide_assist) {
                j();
                AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_MINIMIZED_USER, "true");
                return;
            }
            if (view.getId() == qu.RFQ3AA8.img_show_assist) {
                l();
                return;
            }
            if (view.getId() == qu.RFQ3AA8.img_paytm_assist_banner) {
                this.mmRtg.performClick();
                return;
            }
            try {
                if (view.getId() == qu.RFQ3AA8.tv_user_id_one) {
                    b bVar3 = this.xINpNt2d;
                    if (bVar3 != null) {
                        bVar3.jAM6dcNA(this.tEbMphw.getText().toString());
                    }
                    a(this.tEbMphw.getText().toString());
                } else {
                    if (view.getId() != qu.RFQ3AA8.tv_user_id_two) {
                        if (view.getId() == qu.RFQ3AA8.tv_user_id_three) {
                            b bVar4 = this.xINpNt2d;
                            if (bVar4 != null) {
                                bVar4.jAM6dcNA(this.tsE7SX.getText().toString());
                            }
                            a(this.tsE7SX.getText().toString());
                            return;
                        }
                        if (view.getId() == qu.RFQ3AA8.bt_netbanking_submit) {
                            if (!this.bBHqyf || (bVar2 = this.xINpNt2d) == null) {
                                this.ytgMq.setText("");
                                return;
                            }
                            bVar2.q1ORKN(Constants.SUBMIT_BTN, (Operation) this.c7YX1WU9.get(Constants.SUBMIT_BTN));
                            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_NB_SUBMIT_CLICKED, "true");
                            AssistMerchantDetails assistMerchantDetails = AssistMerchantDetails.getInstance();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(!this.ca3iT);
                            sb2.append("");
                            assistMerchantDetails.setEventInEventMap(Constants.EVENTS_IS_SHOW_PASSWORD_CLICKED, sb2.toString());
                            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_REMEMBER_USER_ID_CHECKED, this.i2VlO + "");
                            if (this.i2VlO) {
                                easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_REMEMBER_USER_ID_CHECKED);
                                return;
                            }
                            return;
                        }
                        if (view.getId() != qu.RFQ3AA8.nb_image_bt_next || this.xINpNt2d == null || (map2 = this.c7YX1WU9) == null) {
                            if (view.getId() != qu.RFQ3AA8.nb_image_bt_previous || this.xINpNt2d == null || (map = this.c7YX1WU9) == null) {
                                try {
                                    if (view.getId() == qu.RFQ3AA8.tv_tap_to_pause) {
                                        AssistMerchantDetails.getInstance().logNewEvents(Constants.TIMESTAMP_TAP_TO_PAUSE, d.zPJpxWz());
                                        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_PAUSE_BUTTON_TAPPED, "true");
                                        AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_PAUSE_BUTTON_TAPPED, "true");
                                        easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_PAUSE_BUTTON_TAPPED);
                                        CountDownTimer countDownTimer = this.fhDfH;
                                        if (countDownTimer != null) {
                                            countDownTimer.cancel();
                                        }
                                        a(true);
                                        pXVfQS(false);
                                        this.pJRO5 = true;
                                        n();
                                        return;
                                    }
                                    if (view.getId() == qu.RFQ3AA8.btn_submit_otp) {
                                        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY, "true");
                                        AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY, "true");
                                        easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_SUBMIT_BUTTON_CLICKED_MANUALLY);
                                        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_AUTO_SUBMIT_ASSIST_EVENTS, SDKConstants.FALSE);
                                        AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_AUTO_SUBMIT_ASSIST_EVENTS, SDKConstants.FALSE);
                                        AssistMerchantDetails.getInstance().logNewEvents(Constants.TIMESTAMP_SUBMIT_OTP_MANUAL, d.zPJpxWz());
                                        if (this.gCEutX || !this.v89owQ) {
                                            easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_OTP_MANUALLY_REQUESTED);
                                        }
                                        CountDownTimer countDownTimer2 = this.fhDfH;
                                        if (countDownTimer2 != null) {
                                            countDownTimer2.cancel();
                                        }
                                        m();
                                        return;
                                    }
                                    if (view.getId() == qu.RFQ3AA8.img_pwd_show) {
                                        if (this.ca3iT) {
                                            Drawable drawable = this.gmzPK.getBaseContext().getResources().getDrawable(qu.AAnYcst.ic_hide_passcode);
                                            drawable.setBounds(0, 0, 24, 24);
                                            this.xDFeab8G.setCompoundDrawables(drawable, null, null, null);
                                            this.xDFeab8G.setText(getString(qu.N1vNRFSd.hide));
                                            this.ytgMq.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                                            this.ca3iT = false;
                                            return;
                                        }
                                        Drawable drawable2 = this.gmzPK.getBaseContext().getResources().getDrawable(qu.AAnYcst.ic_show_passcode);
                                        drawable2.setBounds(0, 0, 24, 24);
                                        this.xDFeab8G.setCompoundDrawables(drawable2, null, null, null);
                                        this.xDFeab8G.setText(getString(qu.N1vNRFSd.show));
                                        this.ytgMq.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                        EditText editText = this.ytgMq;
                                        editText.setSelection(editText.getText().length());
                                        this.ca3iT = true;
                                        return;
                                    }
                                    return;
                                } catch (Exception e10) {
                                    str = "EXCEPTION";
                                    try {
                                        AssistLogs.printError(str, this, e10);
                                        return;
                                    } catch (NullPointerException e11) {
                                        e = e11;
                                        AssistLogs.printError(str, this, e);
                                        return;
                                    }
                                }
                            }
                            if (!map.containsKey(Constants.CAPTCHA_PREVIOUS_BTN)) {
                                bVar = this.xINpNt2d;
                                operation = (Operation) this.c7YX1WU9.get(Constants.PREVIOUS_BTN);
                            } else if (this.ytgMq.getVisibility() == 0) {
                                bVar = this.xINpNt2d;
                                operation = (Operation) this.c7YX1WU9.get(Constants.PASSWORD_PREVIOUS_BTN);
                                str2 = Constants.PASSWORD_PREVIOUS_BTN;
                            } else {
                                bVar = this.xINpNt2d;
                                operation = (Operation) this.c7YX1WU9.get(Constants.CAPTCHA_PREVIOUS_BTN);
                                str2 = Constants.CAPTCHA_PREVIOUS_BTN;
                            }
                        } else if (!map2.containsKey(Constants.CAPTCHA_PREVIOUS_BTN)) {
                            bVar = this.xINpNt2d;
                            operation = (Operation) this.c7YX1WU9.get(Constants.NEXT_BTN);
                            str2 = Constants.NEXT_BTN;
                        } else if (this.lw3QOa.getVisibility() == 0) {
                            bVar = this.xINpNt2d;
                            operation = (Operation) this.c7YX1WU9.get(Constants.USER_ID_NEXT_BTN);
                            str2 = Constants.USER_ID_NEXT_BTN;
                        } else {
                            bVar = this.xINpNt2d;
                            operation = (Operation) this.c7YX1WU9.get(Constants.PASSWORD_NEXT_BTN);
                            str2 = Constants.PASSWORD_NEXT_BTN;
                        }
                        bVar.q1ORKN(str2, operation);
                        return;
                    }
                    b bVar5 = this.xINpNt2d;
                    if (bVar5 != null) {
                        bVar5.jAM6dcNA(this.vzUOf.getText().toString());
                    }
                    a(this.vzUOf.getText().toString());
                }
                fk0tr(false, this.gzG2nSGx);
            } catch (NullPointerException e12) {
                e = e12;
                str = "EXCEPTION";
            }
        } catch (NullPointerException e13) {
            e = e13;
            str = "EXCEPTION";
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.yTL1Gt = AssistMerchantDetails.getInstance();
        this.yTL1Gt.setEventInEventMap(Constants.EVENTS_IS_RESPONSE_RECEIVED, SDKConstants.FALSE);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getActivity().getWindow().setSoftInputMode(16);
        return layoutInflater.inflate(this.yTL1Gt.getIsPayTypeNB() ? qu.LNd998w.netbanking : qu.LNd998w.layout_otp_helper, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EditText editText = this.lw3QOa;
        if (editText != null) {
            editText.removeTextChangedListener(this.xKNXp);
        }
        super.onDestroy();
        this.lxTJQA = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        easypay.actions.N1vNRFSd.oZ7qYn().uYRSwDm();
        try {
            this.yTL1Gt.setFragmentResumed(false);
            this.yTL1Gt.setFragmentPaused(false);
            this.yTL1Gt = null;
            AssistLogs.printLog("Inside on destroy EasypayBrowserFragment", this);
            this.xINpNt2d = null;
            this.zYD7SXW6 = null;
        } catch (NullPointerException e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.yTL1Gt.setFragmentResumed(false);
        this.yTL1Gt.setFragmentPaused(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.yTL1Gt.setFragmentResumed(true);
        this.yTL1Gt.setFragmentPaused(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        CountDownTimer countDownTimer = this.fhDfH;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        AssistLogs.printLog("Pushed to background, toggle submit button", this);
        pXVfQS(false);
        this.pJRO5 = true;
        a(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        try {
            this.yTL1Gt = AssistMerchantDetails.getInstance();
            this.gmzPK = (AppCompatActivity) getActivity();
            AssistLogs.printLog("Activity Instance:" + this.gmzPK.toString(), this);
            this.pz7TsV = this.yTL1Gt.getWebClientInstance();
            this.vskcqLTQ.append("|");
            this.vo5p9AUA = this.yTL1Gt.getWebView();
            if (this.yTL1Gt.getIsPayTypeNB()) {
                g();
            } else {
                h();
            }
            this.yTL1Gt.setFragmentResumed(false);
            this.yTL1Gt.setFragmentPaused(false);
            WebView webView = this.vo5p9AUA;
            if (webView != null) {
                webView.getSettings().setDomStorageEnabled(true);
                this.vo5p9AUA.getSettings().setJavaScriptEnabled(true);
                this.vo5p9AUA.getSettings().setMixedContentMode(0);
                if ((requireContext().getApplicationInfo().flags & 2) != 0) {
                    WebView.setWebContentsDebuggingEnabled(true);
                }
                a();
            }
            EasypayWebViewClient easypayWebViewClient = this.pz7TsV;
            if (easypayWebViewClient != null) {
                easypayWebViewClient.addAssistWebClientListener(this);
            }
            b();
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    public void pXVfQS(boolean z10) {
        AssistLogs.printLog("Toggling auto submit UI:" + z10, this);
        qCGxj(qu.RFQ3AA8.tv_tap_to_pause, Boolean.valueOf(z10));
        qCGxj(qu.RFQ3AA8.tv_submit_otp_time, Boolean.valueOf(z10));
        PinEntryEditText pinEntryEditText = this.w8CBmK;
        if (pinEntryEditText == null || pinEntryEditText.getText() == null || this.w8CBmK.getText().toString().length() != 6) {
            return;
        }
        this.pJRO5 = true;
        n();
    }

    public void qi41xwp(ArrayList arrayList) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new Bv3FS(arrayList));
        }
    }

    public void removeAssist() {
        qCGxj(this.yTL1Gt.getIsPayTypeNB() ? qu.RFQ3AA8.ll_nb_login : qu.RFQ3AA8.otpHelper, Boolean.FALSE);
        pXVfQS(false);
        b bVar = this.xINpNt2d;
        if (bVar != null) {
            bVar.uYRSwDm(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i10) {
        if (intent == null) {
            intent = new Intent();
        }
        super.startActivityForResult(intent, i10);
    }

    public final boolean vpxfL5(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return str2.contains(str);
    }

    public void yCg4C59z(NewConfigResponse newConfigResponse) {
        try {
            AssistMerchantDetails.getInstance().isLoadConfiguration = true;
            AssistDetailsResponse assistBaseSRO = newConfigResponse.getAssistBaseSRO();
            this.njNibPNp = assistBaseSRO;
            if (this.gmzPK == null) {
                AssistLogs.printLog("Activity context found null while loading configuration from shared preferences.", this);
                return;
            }
            if (assistBaseSRO != null) {
                for (AssistUrlResponse assistUrlResponse : assistBaseSRO.getResponse()) {
                    AppCompatActivity appCompatActivity = this.gmzPK;
                    if (appCompatActivity != null) {
                        appCompatActivity.runOnUiThread(new MY3jR(assistUrlResponse));
                    }
                }
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new SFMiYa(str));
        }
    }

    public void a(String str) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new JmXmcSi(str));
        }
    }

    public void b(boolean z10) {
        Exception exc;
        if (AssistMerchantDetails.getInstance().getAssistFeatureEvents() == null || AssistMerchantDetails.getInstance().getAssistFeatureEvents().isNewUIEnabled()) {
            this.pJRO5 = true;
            n();
        } else {
            this.pJRO5 = false;
            qCGxj(qu.RFQ3AA8.btn_submit_otp, Boolean.FALSE);
        }
        this.v89owQ = true;
        String string = getString(qu.N1vNRFSd.auto_submit_time);
        try {
            CountDownTimer countDownTimer = this.fhDfH;
            if (countDownTimer != null) {
                try {
                    countDownTimer.cancel();
                } catch (Exception e10) {
                    exc = e10;
                }
            }
            if (this.dNE3s) {
                return;
            }
            try {
                if (z10) {
                    pXVfQS(false);
                    Button button = this.rIHX3;
                    if (button != null) {
                        button.setEnabled(true);
                        this.rIHX3.setTextColor(getResources().getColor(qu.MY3jR.white));
                        return;
                    }
                    return;
                }
                a(false);
                pXVfQS(true);
                AssistLogs.printLog("Timer called", this);
                if (AssistMerchantDetails.getInstance().getAssistFeatureEvents() != null && AssistMerchantDetails.getInstance().getAssistFeatureEvents().getAutoSubmitTimer() != 0) {
                    this.t6vEnjR = this.yTL1Gt.getAssistFeatureEvents().getAutoSubmitTimer();
                    AssistMerchantDetails.getInstance().logNewEvents(Constants.EVENTS_AUTO_SUBMIT_TIMER, Integer.valueOf(this.t6vEnjR));
                }
                this.fhDfH = new VVpVRy(this.t6vEnjR * 1000, 1000L, string).start();
                return;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
        }
        exc = e;
        AssistLogs.printError("EXCEPTION", this, exc);
    }

    public void d(String str) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new W7Cnq5(str));
        }
    }

    public void e(String str) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new XbU7b(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a0 A[Catch: Exception -> 0x0043, TRY_LEAVE, TryCatch #0 {Exception -> 0x0043, blocks: (B:2:0x0000, B:6:0x0011, B:9:0x001c, B:11:0x0022, B:14:0x0045, B:30:0x0090, B:36:0x009c, B:38:0x00a0, B:15:0x004a, B:17:0x004e, B:19:0x0054, B:20:0x007e, B:22:0x0082, B:24:0x0086, B:27:0x008b, B:32:0x0094), top: B:42:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public void qCGxj(int i10, Boolean bool) {
        AppCompatActivity appCompatActivity;
        try {
            View viewFindViewById = this.gmzPK.findViewById(i10);
            int i11 = 0;
            int i12 = bool.booleanValue() ? 0 : 8;
            int i13 = qu.RFQ3AA8.otpHelper;
            String str = COsHXoE.PoecvQPszDbKaMY;
            if (i10 == i13) {
                if (bool.booleanValue()) {
                    AssistLogs.printLog("Layout visible for NewOtpHelper", this);
                    AssistMerchantDetails.getInstance().logNewEvents(str, d.zPJpxWz());
                    AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_POPPED, "true");
                    easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(this.yTL1Gt, Constants.EVENTS_IS_ASSIST_POPPED);
                }
            } else {
                if (i10 != qu.RFQ3AA8.ll_nb_login) {
                    if (i10 != qu.RFQ3AA8.btn_submit_otp && i10 != qu.RFQ3AA8.tv_tap_to_pause && i10 != qu.RFQ3AA8.tv_submit_otp_time) {
                        if (i10 == qu.RFQ3AA8.parentPanel) {
                        }
                        i11 = i12;
                    } else if (!bool.booleanValue()) {
                        i11 = 4;
                    }
                    appCompatActivity = this.gmzPK;
                    if (appCompatActivity != null) {
                        appCompatActivity.runOnUiThread(new RFQ3AA8(viewFindViewById, i11));
                    }
                }
                if (bool.booleanValue()) {
                    AssistLogs.printLog("Layout visible for NBHelper", this);
                    AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_NET_BANKING, "true");
                    AssistMerchantDetails.getInstance().logNewEvents(str, d.zPJpxWz());
                    AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_ASSIST_POPPED, "true");
                    easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(this.yTL1Gt, Constants.EVENTS_IS_ASSIST_POPPED);
                }
            }
            this.zigsCJW = bool.booleanValue();
            i11 = i12;
            appCompatActivity = this.gmzPK;
            if (appCompatActivity != null) {
                appCompatActivity.runOnUiThread(new RFQ3AA8(viewFindViewById, i11));
            }
        } catch (Exception e10) {
            AssistLogs.printError("EXCEPTION", this, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        PinEntryEditText pinEntryEditText = this.w8CBmK;
        if (pinEntryEditText != null) {
            if (z10) {
                pinEntryEditText.setEnabled(true);
                this.w8CBmK.setInputType(2);
            } else {
                pinEntryEditText.setEnabled(false);
                this.w8CBmK.setInputType(0);
            }
            this.rIHX3.setTextColor(getResources().getColor(qu.MY3jR.white));
        }
    }

    public void b(String str) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new VI3TfJlk(str));
        }
    }

    public void c(boolean z10) {
        AppCompatActivity appCompatActivity = this.gmzPK;
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new GU39Hcg(z10));
        }
    }

    public void a(String str, boolean z10) {
        AppCompatActivity appCompatActivity;
        this.aunfN = z10;
        if (this.lxTJQA || (appCompatActivity = this.gmzPK) == null) {
            return;
        }
        appCompatActivity.runOnUiThread(new HicDZW(str));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Jg4Z0Io9 implements ValueCallback {
        public Jg4Z0Io9() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void WcshouldInterceptRequest(WebView webView, String str) {
    }

    @Override // easypay.listeners.WebClientListener
    public void OnWcSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LksRT6 implements TextWatcher {
        public LksRT6() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PinEntryEditText pinEntryEditText;
            JSONObject jSONObject;
            if (EasypayBrowserFragment.this.cYUiV != null) {
                try {
                    String string = editable.toString();
                    AssistLogs.printLog("Text Change:" + string, this);
                    try {
                        if (string.length() > 0 && string.length() < 6) {
                            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_OTP_MANUALLY_REQUESTED, "true");
                            AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_OTP_MANUALLY_REQUESTED, "true");
                            EasypayBrowserFragment.this.gCEutX = true;
                        }
                        if (string.length() < 6) {
                            PinEntryEditText pinEntryEditText2 = EasypayBrowserFragment.this.w8CBmK;
                            if (pinEntryEditText2 != null) {
                                pinEntryEditText2.setTypeface(null, 1);
                            }
                        } else if (string.length() == 6 && (pinEntryEditText = EasypayBrowserFragment.this.w8CBmK) != null) {
                            pinEntryEditText.setTypeface(null, 0);
                        }
                        EasypayBrowserFragment.this.n();
                        PinEntryEditText pinEntryEditText3 = EasypayBrowserFragment.this.w8CBmK;
                        if (pinEntryEditText3 != null) {
                            Operation operation = (Operation) pinEntryEditText3.getTag();
                            try {
                                jSONObject = new JSONObject(operation.getActionMetadata());
                            } catch (JSONException e10) {
                                AssistLogs.printError("EXCEPTION", this, e10);
                                jSONObject = null;
                            }
                            String jsField = ((AssistMetaData) new Gson().fromJson(jSONObject != null ? jSONObject.toString() : null, AssistMetaData.class)).getJsField();
                            easypay.actions.RFQ3AA8 rfq3aa8 = EasypayBrowserFragment.this.zYD7SXW6;
                            if (rfq3aa8 != null) {
                                rfq3aa8.dUI84(jsField, operation.getJsTemplate(), string);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (NullPointerException e11) {
                        AssistLogs.printError("EXCEPTION", this, e11);
                        return;
                    }
                } catch (Exception e12) {
                    AssistLogs.printError("EXCEPTION", this, e12);
                }
                AssistLogs.printError("EXCEPTION", this, e12);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements TextWatcher {
        public Lx1jI() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.toString().equals(EasypayBrowserFragment.this.gzG2nSGx)) {
                EasypayBrowserFragment.this.c(false);
                EasypayBrowserFragment easypayBrowserFragment = EasypayBrowserFragment.this;
                easypayBrowserFragment.fk0tr(false, easypayBrowserFragment.gzG2nSGx);
            } else if (editable.toString().equals(EasypayBrowserFragment.this.nhkrxQ)) {
                EasypayBrowserFragment easypayBrowserFragment2 = EasypayBrowserFragment.this;
                easypayBrowserFragment2.c(easypayBrowserFragment2.i2VlO);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @Override // easypay.listeners.WebClientListener
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
    }
}
