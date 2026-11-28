package J9;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.travel.train.activity.AJRTrainLoginActivity;
import com.travel.train.model.CJRTrainOrderStatus;
import com.travel.train.utils.CJRTrainUtils;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.widgets.RoboButton;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.utils.SFConstants;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class VI3TfJlk extends p562sd.HicDZW {
    public String aunfN;
    public TextView bBHqyf;
    public String c7YX1WU9;
    public RoboButton cOkM2;
    public int ca3iT;
    public SharedPreferences.Editor dNE3s;
    public ConstraintLayout egwiL;
    public SharedPreferences fdmP9GD;
    public Activity gmzPK;
    public boolean gzG2nSGx;
    public TextView hPPIn;
    public String i2VlO;
    public final String jac3rpKK;
    public LinearLayout kEFka3;
    public RoboButton lw3QOa;
    public boolean lxTJQA;
    public LinearLayout nhkrxQ;
    public WebView njNibPNp;
    public SharedPreferences pz7TsV;
    public TextView qLTwSRg;
    public RoboButton sRtu3PUY;
    public L9.MY3jR tEbMphw;
    public BroadcastReceiver tsE7SX;
    public AXWzg4r unpHX;
    public String vo5p9AUA;
    public SharedPreferences.Editor vskcqLTQ;
    public View vzUOf;
    public ArrayList xINpNt2d;
    public TextView xnFvJEz;
    public TextView ytgMq;
    public ArrayList zYD7SXW6;
    public String zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string;
            if (TextUtils.isEmpty(VI3TfJlk.this.aunfN) || !VI3TfJlk.this.aunfN.equalsIgnoreCase(VI3TfJlk.this.getResources().getString(F9.W7Cnq5.password_text))) {
                String string2 = VI3TfJlk.this.xnFvJEz.getText().toString();
                if (TextUtils.isEmpty(string2)) {
                    return;
                }
                Resources resources = VI3TfJlk.this.getResources();
                int i10 = F9.W7Cnq5.easypay_show_password;
                if (string2.equalsIgnoreCase(resources.getString(i10))) {
                    string = VI3TfJlk.this.getResources().getString(i10);
                    VI3TfJlk.this.hKDYFgjB();
                    VI3TfJlk.this.xnFvJEz.setText(VI3TfJlk.this.getResources().getString(F9.W7Cnq5.easypay_hide_password));
                } else {
                    Resources resources2 = VI3TfJlk.this.getResources();
                    int i11 = F9.W7Cnq5.easypay_hide_password;
                    if (string2.equalsIgnoreCase(resources2.getString(i11))) {
                        string = VI3TfJlk.this.getResources().getString(i11);
                        VI3TfJlk.this.dtqdTx();
                        VI3TfJlk.this.xnFvJEz.setText(VI3TfJlk.this.getResources().getString(i10));
                    } else {
                        string = "";
                    }
                }
                CJRTrainUtils.ceTXybVl("train_irctc_page", string, com.travel.train.utils.W7Cnq5.eLbhX59K(), null, null, null, null, "show_hide_password", "/trains/irctc", VI3TfJlk.this.gmzPK, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public MY3jR() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VI3TfJlk.this.b2Rm3GCi();
            J9.MY3jR.eszJ2B0a("DownloadManager", "updating configuration");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ String njNibPNp;

        public RFQ3AA8(String str) {
            this.njNibPNp = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (VI3TfJlk.this.getActivity() != null && !VI3TfJlk.this.getActivity().isFinishing()) {
                    FirebasePerfOkHttpClient.execute(new OkHttpClient().newCall(new Request.Builder().url(this.njNibPNp + "?user=" + VI3TfJlk.this.i2VlO + "&mid=" + VI3TfJlk.this.fdmP9GD.getString("merchant_mid", "") + "&device=" + VI3TfJlk.this.zigsCJW + "&ruleid=" + VI3TfJlk.this.vo5p9AUA).build()));
                }
            } catch (Exception unused) {
            }
        }
    }

    public VI3TfJlk(boolean z10) {
        this.vo5p9AUA = "";
        this.zYD7SXW6 = new ArrayList();
        this.xINpNt2d = new ArrayList();
        this.ca3iT = 0;
        this.lxTJQA = false;
        this.jac3rpKK = "EasypayTravelBrowserFragment";
        this.tsE7SX = new MY3jR();
        this.lxTJQA = z10;
    }

    public final /* synthetic */ Unit aDAs2Wj() {
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginbuttonw').click()");
        return Unit.INSTANCE;
    }

    public void aIDER() {
        if (this.lxTJQA) {
            this.bBHqyf.setHint(getResources().getString(F9.W7Cnq5.password_text));
            this.bBHqyf.setText("");
            this.xnFvJEz.setText(getResources().getString(F9.W7Cnq5.easypay_show_password));
        } else {
            this.bBHqyf.setText(getResources().getString(F9.W7Cnq5.password_text));
            if (getActivity() != null) {
                this.bBHqyf.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getActivity(), F9.AAnYcst.color_cacaca));
            }
            this.xnFvJEz.setText(getResources().getString(F9.W7Cnq5.easypay_hide_password));
        }
        this.aunfN = "";
    }

    public void b2Rm3GCi() {
        try {
            this.zYD7SXW6 = zqnm7T("rules");
            this.xINpNt2d = zqnm7T("features");
            long j10 = Long.parseLong((String) ((Map) zqnm7T("config").get(0)).get("ttl"));
            SharedPreferences.Editor editorEdit = this.gmzPK.getSharedPreferences("com.paytm.easypay.PREFERENCE_FILE_KEY", 0).edit();
            editorEdit.putLong("easypay_configuration_ttl", j10);
            editorEdit.apply();
        } catch (Exception e10) {
            J9.MY3jR.eszJ2B0a("DownloadManager", AddMoneyConstants.THIRD_PARTY_ERROR);
            e10.getMessage();
        }
    }

    public final void bbm3Ae8Q() {
        if (getActivity() == null || !(getActivity() instanceof AJRTrainLoginActivity)) {
            return;
        }
        String strLoUCr = ((AJRTrainLoginActivity) getActivity()).loUCr();
        if (TextUtils.isEmpty(strLoUCr)) {
            return;
        }
        verQq(strLoUCr);
    }

    public final void cHqesYC(CJRTrainOrderStatus.ButtonConfig buttonConfig, RoboButton roboButton, TextView textView, Consumer consumer) {
        if (buttonConfig == null) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        if (!TextUtils.isEmpty(buttonConfig.getText())) {
            roboButton.setText(buttonConfig.getText());
            textView.setText(buttonConfig.getText());
        }
        eYV4OT(roboButton, buttonConfig.getType());
        consumer.accept(Boolean.valueOf("text".equals(buttonConfig.getType())));
    }

    public final void dtqdTx() {
        TextView textView = this.bBHqyf;
        if (textView == null) {
            return;
        }
        String string = textView.getText().toString();
        this.aunfN = string;
        if (TextUtils.isEmpty(string)) {
            this.bBHqyf.setHint("Password");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = this.aunfN.length();
        while (true) {
            int i10 = length - 1;
            if (length <= 0) {
                this.bBHqyf.setText(sb2.toString());
                return;
            } else {
                sb2.append(ku.XbU7b.ANY_MARKER);
                length = i10;
            }
        }
    }

    public final /* synthetic */ void eLTtT(boolean z10) {
        if (this.gzG2nSGx) {
            if (z10) {
                this.sRtu3PUY.setVisibility(8);
                this.ytgMq.setVisibility(8);
                this.lw3QOa.setVisibility(8);
                this.qLTwSRg.setVisibility(8);
                this.egwiL.setVisibility(8);
                this.kEFka3.setVisibility(0);
                this.cOkM2.setVisibility(0);
                View view = this.vzUOf;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity instanceof AJRTrainLoginActivity) {
                AJRTrainLoginActivity aJRTrainLoginActivity = (AJRTrainLoginActivity) activity;
                CJRTrainOrderStatus.CJRAutofillPasswordConfig cJRAutofillPasswordConfig = aJRTrainLoginActivity.j22Ow9vN;
                if (cJRAutofillPasswordConfig == null || !cJRAutofillPasswordConfig.isEnabled()) {
                    this.egwiL.setVisibility(8);
                }
                CJRTrainOrderStatus.NativeButtonConfig nativeButtonConfig = aJRTrainLoginActivity.e6J7pX;
                if (nativeButtonConfig == null || nativeButtonConfig.getPrimaryButton() == null || !"text".equals(nativeButtonConfig.getPrimaryButton().getType())) {
                    this.sRtu3PUY.setVisibility(0);
                    this.ytgMq.setVisibility(8);
                } else {
                    this.ytgMq.setVisibility(0);
                    this.sRtu3PUY.setVisibility(8);
                }
                if (nativeButtonConfig == null || nativeButtonConfig.getSecondaryButton() == null || !"text".equals(nativeButtonConfig.getSecondaryButton().getType())) {
                    this.lw3QOa.setVisibility(0);
                    this.qLTwSRg.setVisibility(8);
                } else {
                    this.qLTwSRg.setVisibility(0);
                    this.lw3QOa.setVisibility(8);
                }
            } else {
                this.sRtu3PUY.setVisibility(0);
                this.ytgMq.setVisibility(8);
                this.lw3QOa.setVisibility(0);
                this.qLTwSRg.setVisibility(8);
            }
            this.kEFka3.setVisibility(8);
            this.cOkM2.setVisibility(8);
            View view2 = this.vzUOf;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
    }

    public final void eYV4OT(RoboButton roboButton, String str) {
        if (roboButton == null) {
            return;
        }
        str.getClass();
        if (str.equals("hollow")) {
            roboButton.setBackgroundResource(F9.LNd998w.pre_t_train_button_background_ffffff_border_1145e2_rounded_70dp);
            roboButton.setTextColor(getResources().getColor(F9.AAnYcst.color_1145e2));
        } else if (str.equals("solid")) {
            roboButton.setBackgroundResource(F9.LNd998w.pre_t_train_button_background_1145e2_border_4271ff_rounded_70dp);
            roboButton.setTextColor(getResources().getColor(F9.AAnYcst.color_FFFFFF));
        }
    }

    public final void eeNMl(boolean z10) {
        RoboButton roboButton = this.sRtu3PUY;
        if (roboButton == null || this.ytgMq == null) {
            return;
        }
        if (z10) {
            roboButton.setVisibility(8);
            this.ytgMq.setVisibility(0);
        } else {
            roboButton.setVisibility(0);
            this.ytgMq.setVisibility(8);
        }
    }

    public final /* synthetic */ void egPsQi(View view) {
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this.gmzPK);
        Intent intent = new Intent();
        intent.setAction("reset-password-action");
        mY3jRAXYSYCVY.zDWsfFRp(intent);
    }

    public Map gPR8wSDL(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            map.put(jsonReader.nextName(), jsonReader.nextString());
        }
        jsonReader.endObject();
        return map;
    }

    public final void hKDYFgjB() {
        TextView textView = this.bBHqyf;
        if (textView != null) {
            if (TextUtils.isEmpty(textView.getText().toString())) {
                this.bBHqyf.setHint("Password");
            } else {
                this.bBHqyf.setText(this.aunfN);
            }
        }
    }

    public void hTBFqFPh(int i10, final String str) {
        if (getActivity() == null || getActivity().isDestroyed() || getActivity().isFinishing() || !(this.gmzPK.findViewById(i10) instanceof TextView) || i10 != F9.N1vNRFSd.leftTravelHelperView) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.gmzPK.runOnUiThread(new Runnable() { // from class: J9.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.aIDER();
                }
            });
        } else {
            final int color = this.lxTJQA ? getActivity().getResources().getColor(F9.AAnYcst.color_414244) : getActivity().getResources().getColor(F9.AAnYcst.white);
            this.gmzPK.runOnUiThread(new Runnable() { // from class: J9.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.xUx1Ru(color, str);
                }
            });
        }
    }

    public final /* synthetic */ Unit iQdQxA() {
        com.travel.train.utils.W7Cnq5.uYRSwDm("irctc_native_option");
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this.gmzPK);
        Intent intent = new Intent();
        intent.setAction("reset-password-action");
        mY3jRAXYSYCVY.zDWsfFRp(intent);
        FragmentActivity activity = getActivity();
        if (activity instanceof AJRTrainLoginActivity) {
            ((AJRTrainLoginActivity) activity).b2Rm3GCi("forgot_password_clicked", "Paytm");
        }
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Unit ii763sXT() {
        com.travel.train.utils.W7Cnq5.uYRSwDm("irctc_native_option");
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this.gmzPK);
        Intent intent = new Intent();
        intent.setAction("reset-password-action");
        mY3jRAXYSYCVY.zDWsfFRp(intent);
        FragmentActivity activity = getActivity();
        if (activity instanceof AJRTrainLoginActivity) {
            ((AJRTrainLoginActivity) activity).b2Rm3GCi("forgot_password_clicked", "Paytm");
        }
        return Unit.INSTANCE;
    }

    public WebView k5jtefQd(String str) {
        this.vskcqLTQ.putString("merchant_mid", str);
        this.vskcqLTQ.apply();
        return this.njNibPNp;
    }

    public void kNsovV(WebView webView, String str) {
        J9.MY3jR.eszJ2B0a("LOG", "resetting actions ");
        AXWzg4r aXWzg4r = this.unpHX;
        if (aXWzg4r != null) {
            aXWzg4r.qLLw0g("");
            this.unpHX.uTIfLNK0();
        }
    }

    public void l67YuttP() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) this.gmzPK.getSystemService("input_method");
            if (inputMethodManager == null || this.gmzPK.getCurrentFocus() == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(this.gmzPK.getCurrentFocus().getWindowToken(), 0);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public void l9JoL(boolean z10) {
        if (this.lxTJQA != z10) {
            this.lxTJQA = z10;
            if (getArguments() != null) {
                getArguments().putBoolean("is-new-flow", z10);
            }
        }
    }

    @JavascriptInterface
    public void logData(String str, String str2) {
        this.vskcqLTQ.putString(str, str2);
        this.vskcqLTQ.apply();
        J9.MY3jR.eszJ2B0a("LOG", "logging data - " + str + " - " + str2);
    }

    @JavascriptInterface
    public void logError(String str) {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        J9.MY3jR.eszJ2B0a("LOG", "found Error in rule id - " + str);
        this.vo5p9AUA = str;
        String str2 = "rule_" + str + "error_date";
        int date = Calendar.getInstance(Locale.ENGLISH).getTime().getDate();
        if (this.fdmP9GD.getInt(str2, 0) != date) {
            this.vskcqLTQ.putInt(str2, date);
            this.vskcqLTQ.apply();
            new Thread(new RFQ3AA8(getActivity().getResources().getString(F9.W7Cnq5.easypay_error_endpoint))).start();
        }
    }

    @JavascriptInterface
    public void logEvent(String str, String str2) {
        J9.MY3jR.eszJ2B0a("LOG", "logging event - " + str + " rule id - " + str2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("_");
        sb2.append(str);
        String string = sb2.toString();
        this.dNE3s.putInt(string, this.pz7TsV.getInt(string, 0) + 1);
        this.dNE3s.commit();
    }

    @JavascriptInterface
    public void logTempData(String str) {
        AXWzg4r aXWzg4r = this.unpHX;
        if (aXWzg4r != null) {
            aXWzg4r.qLLw0g(str);
        }
    }

    public ArrayList nixfT0(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(gPR8wSDL(jsonReader));
        }
        jsonReader.endArray();
        return arrayList;
    }

    public void o5jRF(int i10, Boolean bool) {
        View viewFindViewById = this.gmzPK.findViewById(i10);
        int i11 = bool.booleanValue() ? 0 : 8;
        if (viewFindViewById.getVisibility() == i11) {
            return;
        }
        if (bool.booleanValue()) {
            viewFindViewById.setVisibility(i11);
        }
        new DecelerateInterpolator();
        if (!bool.booleanValue() && this.ca3iT > 1) {
            viewFindViewById.setVisibility(i11);
        }
        int i12 = this.ca3iT + (bool.booleanValue() ? 1 : -1);
        this.ca3iT = i12;
        if (i12 < 0) {
            this.ca3iT = 0;
        }
    }

    public void oTNo2(boolean z10) {
        if (this.lxTJQA) {
            return;
        }
        yuVF0a(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Activity activity = this.gmzPK;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (getArguments() != null) {
            this.gzG2nSGx = getArguments().getBoolean("enable-travel-helper", false);
            this.c7YX1WU9 = getArguments().getString("bundle_extra_url_matching_text", "wsapplogin");
        }
        this.njNibPNp = (WebView) this.gmzPK.findViewById(F9.N1vNRFSd.webView1);
        this.kEFka3 = (LinearLayout) this.gmzPK.findViewById(F9.N1vNRFSd.travelHelper_upper_view);
        this.bBHqyf = (TextView) this.gmzPK.findViewById(F9.N1vNRFSd.leftTravelHelperView);
        this.xnFvJEz = (TextView) this.gmzPK.findViewById(F9.N1vNRFSd.centerTravelHelperView);
        if (this.lxTJQA) {
            this.lw3QOa = (RoboButton) this.gmzPK.findViewById(F9.N1vNRFSd.rightTravelHelperRb);
            this.qLTwSRg = (TextView) this.gmzPK.findViewById(F9.N1vNRFSd.rightTravelHelperTv);
            this.nhkrxQ = (LinearLayout) this.gmzPK.findViewById(F9.N1vNRFSd.travelHelper_lower_view);
            this.cOkM2 = (RoboButton) this.gmzPK.findViewById(F9.N1vNRFSd.submit_btn_view);
            this.sRtu3PUY = (RoboButton) this.gmzPK.findViewById(F9.N1vNRFSd.submit_btn_view2);
            this.ytgMq = (TextView) this.gmzPK.findViewById(F9.N1vNRFSd.submit_btn_view2_tv);
            this.vzUOf = this.gmzPK.findViewById(F9.N1vNRFSd.vw_vertical);
            this.cOkM2.setSelected(true);
            this.sRtu3PUY.setSelected(true);
            this.ytgMq.setSelected(true);
            CJRTrainUtils.eTQUrp(this.cOkM2, new Function0() { // from class: J9.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.aDAs2Wj();
                }
            });
            CJRTrainUtils.eTQUrp(this.sRtu3PUY, new Function0() { // from class: J9.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.zHXKq7();
                }
            });
            CJRTrainUtils.eTQUrp(this.ytgMq, new Function0() { // from class: J9.HicDZW
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.wfoNLtWI();
                }
            });
            y2LsG();
            CJRTrainUtils.eTQUrp(this.lw3QOa, new Function0() { // from class: J9.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.iQdQxA();
                }
            });
            CJRTrainUtils.eTQUrp(this.qLTwSRg, new Function0() { // from class: J9.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.njNibPNp.ii763sXT();
                }
            });
            this.egwiL = (ConstraintLayout) this.gmzPK.findViewById(F9.N1vNRFSd.cl_autofill_irctc_password);
            this.hPPIn = (TextView) this.gmzPK.findViewById(F9.N1vNRFSd.tv_autofill_irctc_password);
            this.egwiL.setOnClickListener(new View.OnClickListener() { // from class: J9.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.ujRx4Hw0(view);
                }
            });
            xdu68();
        } else {
            ((TextView) this.gmzPK.findViewById(F9.N1vNRFSd.rightTravelHelperTv)).setOnClickListener(new View.OnClickListener() { // from class: J9.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.egPsQi(view);
                }
            });
        }
        if (this.gzG2nSGx) {
            this.kEFka3.setVisibility(0);
            if (this.lxTJQA) {
                this.nhkrxQ.setVisibility(0);
            }
        }
        if (this.lxTJQA) {
            com.travel.train.utils.GU39Hcg.aXYSYCVY(new com.travel.train.utils.GU39Hcg.MY3jR() { // from class: J9.SFMiYa
                @Override // com.travel.train.utils.GU39Hcg.MY3jR
                public final void eszJ2B0a(boolean z10) {
                    VI3TfJlk.mEx3H(z10);
                }
            });
            com.travel.train.utils.GU39Hcg.eszJ2B0a(this.gmzPK, new com.travel.train.utils.GU39Hcg.MY3jR() { // from class: J9.U080F
                @Override // com.travel.train.utils.GU39Hcg.MY3jR
                public final void eszJ2B0a(boolean z10) {
                    this.eszJ2B0a.eLTtT(z10);
                }
            });
        }
        this.xnFvJEz.setOnClickListener(new AAnYcst());
        this.njNibPNp.addJavascriptInterface(this, SDKConstants.OS_TYPE);
        SharedPreferences sharedPreferences = this.gmzPK.getSharedPreferences("com.paytm.easypay.PREFERENCE_FILE_KEY", 0);
        this.fdmP9GD = sharedPreferences;
        this.vskcqLTQ = sharedPreferences.edit();
        SharedPreferences sharedPreferences2 = this.gmzPK.getSharedPreferences("com.paytm.easypay.EVENTS_FILE", 0);
        this.pz7TsV = sharedPreferences2;
        this.dNE3s = sharedPreferences2.edit();
        b2Rm3GCi();
        IntentFilter intentFilter = new IntentFilter("com.drc.paytm_example.EASYPAY_CONFIG_DOWNLOADED");
        if (Build.VERSION.SDK_INT >= 26) {
            this.gmzPK.registerReceiver(this.tsE7SX, intentFilter, "net.one97.paytm.train.COMMON_BROADCAST_PERMISSION", null, 2);
        } else {
            this.gmzPK.registerReceiver(this.tsE7SX, intentFilter, "net.one97.paytm.train.COMMON_BROADCAST_PERMISSION", null);
        }
        this.i2VlO = Settings.Secure.getString(this.gmzPK.getContentResolver(), "android_id");
        this.zigsCJW = Build.MANUFACTURER + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Build.MODEL + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Build.VERSION.RELEASE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        com.travel.train.utils.SFMiYa.eLbhX59K(getActivity());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        com.travel.train.utils.SFMiYa.eLbhX59K(context);
        if (context instanceof L9.MY3jR) {
            this.tEbMphw = (L9.MY3jR) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.travel.train.utils.SFMiYa.eLbhX59K(getActivity());
        if (getArguments() != null) {
            this.lxTJQA = getArguments().getBoolean("is-new-flow", false);
        }
        View viewInflate = this.lxTJQA ? layoutInflater.inflate(F9.XbU7b.pre_t_easypay_travel_browser_fragment_new, viewGroup, false) : layoutInflater.inflate(F9.XbU7b.pre_t_easypay_travel_browser_fragment, viewGroup, false);
        this.gmzPK = getActivity();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        BroadcastReceiver broadcastReceiver;
        AXWzg4r aXWzg4r = this.unpHX;
        if (aXWzg4r != null) {
            aXWzg4r.rJCQt16();
        }
        Activity activity = this.gmzPK;
        if (activity != null && (broadcastReceiver = this.tsE7SX) != null) {
            activity.unregisterReceiver(broadcastReceiver);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.travel.train.utils.SFMiYa.eLbhX59K(getActivity());
        this.gmzPK = getActivity();
    }

    public final void r3XKhbvb(boolean z10) {
        RoboButton roboButton = this.lw3QOa;
        if (roboButton == null || this.qLTwSRg == null) {
            return;
        }
        if (z10) {
            roboButton.setVisibility(8);
            this.qLTwSRg.setVisibility(0);
        } else {
            roboButton.setVisibility(0);
            this.qLTwSRg.setVisibility(8);
        }
    }

    public ArrayList rVUZ0kT(String str) {
        ArrayList arrayList = new ArrayList();
        for (Map map : this.zYD7SXW6) {
            String str2 = (String) map.get("action");
            if (str.indexOf((String) map.get("url")) != -1 || ((String) map.get("url")).equals(ku.XbU7b.ANY_MARKER) || str.contains(this.c7YX1WU9)) {
                String query = Uri.parse(str).getQuery();
                if (query == null) {
                    query = "";
                }
                if (map.get(p497q7.SFMiYa.INTENT_QUERY) != null) {
                    if (((String) map.get(p497q7.SFMiYa.INTENT_QUERY)).equals(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) && !query.equals("")) {
                        J9.MY3jR.eszJ2B0a("LOG", "query1 - " + ((String) map.get(p497q7.SFMiYa.INTENT_QUERY)) + " - " + query);
                    } else if (!((String) map.get(p497q7.SFMiYa.INTENT_QUERY)).equals(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL) && query.indexOf((String) map.get(p497q7.SFMiYa.INTENT_QUERY)) == -1) {
                        J9.MY3jR.eszJ2B0a("LOG", "query2 - " + ((String) map.get(p497q7.SFMiYa.INTENT_QUERY)) + " - " + query);
                    }
                }
                if (((String) ((Map) this.xINpNt2d.get(0)).get(str2)).equals("true")) {
                    arrayList.add(map);
                }
            }
        }
        return arrayList;
    }

    @JavascriptInterface
    public void sendEvent(String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction("com.paytm.easypay.CUSTOM_EVENT");
        intent.putExtra("eventName", str);
        intent.putExtra("data0", str2);
        intent.putExtra("data1", str3);
        this.gmzPK.sendBroadcast(intent);
    }

    @JavascriptInterface
    public void showLog(String str) {
        J9.MY3jR.eszJ2B0a("LOG", "logged - " + str);
    }

    @JavascriptInterface
    public void showToast(String str) {
        Toast.makeText(this.gmzPK, str, 0).show();
    }

    public final /* synthetic */ void ujRx4Hw0(View view) {
        this.tEbMphw.zY0gbzI();
    }

    public void verQq(String str) {
        if (this.unpHX == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.unpHX.q1ORKN(str);
    }

    public final /* synthetic */ Unit wfoNLtWI() {
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginbuttonw').click()");
        return Unit.INSTANCE;
    }

    public void xdu68() {
        CJRTrainOrderStatus.CJRAutofillPasswordConfig cJRAutofillPasswordConfig;
        if (this.egwiL == null || this.hPPIn == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (!(activity instanceof AJRTrainLoginActivity) || (cJRAutofillPasswordConfig = ((AJRTrainLoginActivity) activity).j22Ow9vN) == null) {
            return;
        }
        if (!cJRAutofillPasswordConfig.isEnabled()) {
            this.egwiL.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(cJRAutofillPasswordConfig.getText())) {
            this.hPPIn.setText(cJRAutofillPasswordConfig.getText());
        }
        if (TextUtils.isEmpty(cJRAutofillPasswordConfig.getBgColor())) {
            return;
        }
        try {
            int color = Color.parseColor(cJRAutofillPasswordConfig.getBgColor());
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(color);
            gradientDrawable.setCornerRadius(getResources().getDimension(F9.RFQ3AA8.dimen_8dp));
            gradientDrawable.setStroke((int) getResources().getDimension(F9.RFQ3AA8.dimen_1dp), Color.parseColor("#E0E0E0"));
            this.egwiL.setBackground(gradientDrawable);
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
        }
    }

    public void y2LsG() {
        FragmentActivity activity = getActivity();
        CJRTrainOrderStatus.NativeButtonConfig nativeButtonConfig = activity instanceof AJRTrainLoginActivity ? ((AJRTrainLoginActivity) activity).e6J7pX : null;
        if (nativeButtonConfig == null) {
            return;
        }
        cHqesYC(nativeButtonConfig.getPrimaryButton(), this.sRtu3PUY, this.ytgMq, new Consumer() { // from class: J9.RFQ3AA8
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.eszJ2B0a.eeNMl(((Boolean) obj).booleanValue());
            }
        });
        cHqesYC(nativeButtonConfig.getSecondaryButton(), this.lw3QOa, this.qLTwSRg, new Consumer() { // from class: J9.LNd998w
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.eszJ2B0a.r3XKhbvb(((Boolean) obj).booleanValue());
            }
        });
    }

    public final void yuVF0a(int i10) {
        LinearLayout linearLayout;
        if (this.gzG2nSGx && (linearLayout = this.kEFka3) != null) {
            linearLayout.setVisibility(i10);
        }
    }

    public final /* synthetic */ Unit zHXKq7() {
        this.njNibPNp.loadUrl("javascript:document.getElementById('loginbuttonw').click()");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: zLvhw, reason: merged with bridge method [inline-methods] */
    public void xUx1Ru(int i10, String str) {
        if (getActivity() == null || getActivity().isFinishing()) {
            return;
        }
        try {
            this.bBHqyf.setTextColor(i10);
        } catch (Resources.NotFoundException unused) {
            this.bBHqyf.setTextColor(Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT));
        }
        this.bBHqyf.setText(str);
        if (!TextUtils.isEmpty(str) && this.lxTJQA) {
            this.cOkM2.setSelected(true);
            this.sRtu3PUY.setSelected(true);
            this.ytgMq.setSelected(true);
        }
        String string = this.xnFvJEz.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            if (string.equalsIgnoreCase(getActivity().getResources().getString(F9.W7Cnq5.easypay_show_password))) {
                dtqdTx();
                return;
            }
            string.equalsIgnoreCase(getActivity().getString(F9.W7Cnq5.easypay_hide_password));
        }
        this.aunfN = str;
        hKDYFgjB();
    }

    public ArrayList zqnm7T(String str) throws IOException {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(getActivity().getApplicationContext().getAssets().open("bank_ids")));
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals(str)) {
                    return nixfT0(jsonReader);
                }
                jsonReader.skipValue();
            }
            jsonReader.endObject();
            return nixfT0(jsonReader);
        } finally {
            jsonReader.close();
        }
    }

    public void bPMWP(WebView webView, String str) {
        String str2;
        WebView webView2;
        ArrayList<Map> arrayListRVUZ0kT = rVUZ0kT(str);
        J9.MY3jR.eszJ2B0a("LOG", "found actions " + arrayListRVUZ0kT.size());
        for (Map map : arrayListRVUZ0kT) {
            if (map.get("active") == null || !((String) map.get("active")).equals(SDKConstants.FALSE)) {
                String str3 = (String) map.get("id");
                if (!str3.equals("28") && !str3.equals("22") && !str3.equals(gVZkz.ODNIMdKe)) {
                    if (!str3.equals("19")) {
                        String str4 = (String) map.get("selector");
                        String str5 = (String) map.get("customjs");
                        if (str5 == null) {
                            str5 = "customJs=function(){};";
                        }
                        map.put("functionStart", "(function(){ try { " + str5);
                        map.put("functionEnd", "}catch(e){ Android.logError(" + str3 + "); Android.logData(e); } })();");
                        String str6 = (String) map.get("action");
                        String str7 = (String) map.get("selectorType");
                        String str8 = (String) map.get("buttonSelectorName");
                        if (str7.equals("name")) {
                            str2 = "var fields = document.getElementsByName('" + str4 + "');if(fields.length == 0){Android.showLog('not found - ' + fields.length); throw 'error';}";
                        } else {
                            str2 = "";
                        }
                        if (str7.equals("tagname")) {
                            str2 = "var fields = document.getElementsByTagName('" + str4 + "');if(fields.length == 0){Android.showLog('not found - ' + fields.length); throw 'error';}";
                        }
                        if (str7.equals("id")) {
                            str2 = "var field = document.getElementById('" + str4 + "'); var fields = field ? [field] : [];if(fields.length == 0){Android.showLog('not found - ' + fields.length); throw 'error';}";
                        }
                        if (str7.equals("custom")) {
                            str2 = ((String) map.get("customSelector")) + "if(fields.length == 0){Android.showLog('not found - ' + fields.length); throw 'error';}";
                        }
                        if (str7.equals("password") || str7.equals("text")) {
                            str2 = "var fields = document.getElementsByName('" + str4 + "');if(fields.length == 0){Android.showLog('not found - ' + fields.length); throw 'error';}";
                        }
                        map.put("fields", str2);
                        if (str6.equals("passwordtracker")) {
                            J9.MY3jR.eszJ2B0a("LOG", "performing passwordHelper");
                            webView2 = webView;
                            this.unpHX = new AXWzg4r(this.gmzPK, webView2, this, map, str8);
                            bbm3Ae8Q();
                        } else {
                            webView2 = webView;
                        }
                        webView = webView2;
                    }
                }
            }
        }
    }

    public VI3TfJlk() {
        this.vo5p9AUA = "";
        this.zYD7SXW6 = new ArrayList();
        this.xINpNt2d = new ArrayList();
        this.ca3iT = 0;
        this.lxTJQA = false;
        this.jac3rpKK = "EasypayTravelBrowserFragment";
        this.tsE7SX = new MY3jR();
    }

    public static /* synthetic */ void mEx3H(boolean z10) {
    }
}
