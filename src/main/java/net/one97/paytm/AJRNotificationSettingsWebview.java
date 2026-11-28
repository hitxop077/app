package net.one97.paytm;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.RoboTextView;
import java.util.HashMap;
import net.one97.paytm.common.entity.CJRNotificationItem;
import net.one97.paytm.common.entity.CJRNotificationSettings;
import net.one97.paytm.gtm.GTMLoader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRNotificationSettingsWebview extends CJRActionBarBaseActivity {
    public boolean lMYBjm1Z;
    public Resources pLwVUFgf;
    public RelativeLayout x7Pg0Y;
    public String fhDfH = "";
    public String xKNXp = "";
    public String w8CBmK = "";
    public String yTL1Gt = "email";

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ CJRNotificationItem vo5p9AUA;

        public AAnYcst(String str, CJRNotificationItem cJRNotificationItem) {
            this.njNibPNp = str;
            this.vo5p9AUA = cJRNotificationItem;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            AJRNotificationSettingsWebview.this.nQhc4EwB(z10, this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CompoundButton.OnCheckedChangeListener {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ CJRNotificationItem vo5p9AUA;

        public MY3jR(String str, CJRNotificationItem cJRNotificationItem) {
            this.njNibPNp = str;
            this.vo5p9AUA = cJRNotificationItem;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            AJRNotificationSettingsWebview.this.nQhc4EwB(z10, this.njNibPNp, this.vo5p9AUA);
        }
    }

    public final void gYrer6() {
        String strSKXAQ1t = sKXAQ1t(GTMLoader.pGHyP().rD35B());
        p497q7.LNd998w.rCZ0V("PVN", "url :: " + strSKXAQ1t);
        if (URLUtil.isValidUrl(strSKXAQ1t)) {
            HashMap map = new HashMap();
            map.put("sso_token", p497q7.LNd998w.d3penA(this));
            CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strSKXAQ1t, this, map, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRNotificationSettings(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
            if (!p497q7.LNd998w.dhljW(this)) {
                jMJwZ(cJRCommonNetworkCallAXYSYCVY);
            } else {
                this.x7Pg0Y.setVisibility(0);
                cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        if (isFinishing()) {
            return;
        }
        this.x7Pg0Y.setVisibility(8);
        if (this.lMYBjm1Z) {
            this.lMYBjm1Z = false;
            gYrer6();
        }
        if (networkCustomError != null) {
            if (networkCustomError.getStatusCode() == 410 || networkCustomError.getStatusCode() == 401) {
                net.one97.paytm.utils.UvR31Td.eTQUrp(this, getClass().getName(), null, new NetworkCustomError());
                return;
            }
            if (networkCustomError.getMessage() == null || net.one97.paytm.utils.UvR31Td.ivfTYNl(this, networkCustomError)) {
                return;
            }
            if (networkCustomError.getMessage() != null && networkCustomError.getMessage().equalsIgnoreCase("parsing_error")) {
                p497q7.Lx1jI.dalcauvV(this, networkCustomError.getUrl(), String.valueOf(networkCustomError.getStatusCode()));
                return;
            }
            p497q7.Lx1jI.iu8f9oI(this, getResources().getString(R.string.network_error_heading), getResources().getString(R.string.network_error_message) + " " + networkCustomError.getUrl());
        }
    }

    public final void jbJcSKo(CJRNotificationSettings cJRNotificationSettings) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lyt_settings_container);
        linearLayout.removeAllViews();
        for (CJRNotificationItem cJRNotificationItem : cJRNotificationSettings.getNotificationItems()) {
            LinearLayout linearLayout2 = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.layout_notification_type, (ViewGroup) null, false);
            RoboTextView roboTextView = (RoboTextView) linearLayout2.findViewById(R.id.display_name);
            if (cJRNotificationItem.getDisplayName() != null && cJRNotificationItem.getDisplayName().trim().length() > 0) {
                roboTextView.setText(cJRNotificationItem.getDisplayName());
            }
            RoboTextView roboTextView2 = (RoboTextView) linearLayout2.findViewById(R.id.description);
            if (cJRNotificationItem.getDescription1() != null && cJRNotificationItem.getDescription1().trim().length() > 0) {
                roboTextView2.setText(cJRNotificationItem.getDescription1());
            }
            if (cJRNotificationItem.getSettings().containsKey("push")) {
                String str = this.fhDfH;
                if (p497q7.Lx1jI.wzitIAJ8() > 11) {
                    pnM8H(cJRNotificationItem, linearLayout2, str);
                } else {
                    pShAnnp(cJRNotificationItem, linearLayout2, str);
                }
            }
            if (cJRNotificationItem.getSettings().containsKey("sms")) {
                String str2 = this.xKNXp;
                if (p497q7.Lx1jI.wzitIAJ8() > 11) {
                    pnM8H(cJRNotificationItem, linearLayout2, str2);
                } else {
                    pShAnnp(cJRNotificationItem, linearLayout2, str2);
                }
            }
            if (cJRNotificationItem.getSettings().containsKey(this.yTL1Gt)) {
                String str3 = this.w8CBmK;
                if (p497q7.Lx1jI.wzitIAJ8() > 11) {
                    pnM8H(cJRNotificationItem, linearLayout2, str3);
                } else {
                    pShAnnp(cJRNotificationItem, linearLayout2, str3);
                }
            }
            linearLayout.addView(linearLayout2);
        }
    }

    public final void nQhc4EwB(boolean z10, String str, CJRNotificationItem cJRNotificationItem) {
        this.lMYBjm1Z = true;
        String strSKXAQ1t = sKXAQ1t(GTMLoader.pGHyP().rD35B());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        String str2 = "push";
        if (!str.equalsIgnoreCase(this.fhDfH)) {
            if (str.equalsIgnoreCase(this.xKNXp)) {
                str2 = "sms";
            } else if (str.equalsIgnoreCase(this.w8CBmK)) {
                str2 = this.yTL1Gt;
            }
        }
        try {
            if (z10) {
                jSONObject3.put(str2, 1);
            } else {
                jSONObject3.put(str2, 0);
            }
            jSONObject2.put(cJRNotificationItem.getCategory(), jSONObject3);
            jSONObject.put(YXAkFhvmrjl.MJmJUnBHQONkqz, jSONObject2);
        } catch (JSONException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        p497q7.LNd998w.rCZ0V("PVN", "Switch update request body : " + jSONObject.toString());
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", p497q7.LNd998w.d3penA(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = p601tl.LNd998w.aXYSYCVY(this, strSKXAQ1t, this, map, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRNotificationSettings(), CJRCommonNetworkCall.VerticalId.HOME, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            jMJwZ(cJRCommonNetworkCallAXYSYCVY);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        this.x7Pg0Y.setVisibility(8);
        if (iJRPaytmDataModel instanceof CJRNotificationSettings) {
            jbJcSKo((CJRNotificationSettings) iJRPaytmDataModel);
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content_frame);
        this.dNE3s = frameLayout;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.order_details_layout, (ViewGroup) null));
        utI2b6(false);
        qfNLGfG(true);
        this.pLwVUFgf = getResources();
        setTitle(getResources().getString(R.string.notification_settings));
        this.fhDfH = getResources().getString(R.string.notif_webview_push_notifications);
        this.xKNXp = getResources().getString(R.string.notif_webview_sms);
        this.w8CBmK = getResources().getString(R.string.notif_webview_email);
        this.x7Pg0Y = (RelativeLayout) findViewById(R.id.lyt_progress_bar);
        sRtu3PUY();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setEditViewVisibility(false);
        setSearchButtonVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void pShAnnp(CJRNotificationItem cJRNotificationItem, LinearLayout linearLayout, String str) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.switch_container);
        String str2 = null;
        RelativeLayout relativeLayout = (RelativeLayout) layoutInflaterFrom.inflate(R.layout.layout_notification_checkbox, (ViewGroup) null, false);
        TextView textView = (TextView) relativeLayout.findViewById(R.id.txt_filter_title);
        p497q7.Lx1jI.ziEMq(this, textView, 1);
        textView.setText(str);
        CheckBox checkBox = (CheckBox) relativeLayout.findViewById(R.id.btn_toggle);
        if (str.equalsIgnoreCase(this.fhDfH)) {
            str2 = "push";
        } else if (str.equalsIgnoreCase(this.xKNXp)) {
            str2 = "sms";
        } else if (str.equalsIgnoreCase(this.w8CBmK)) {
            str2 = this.yTL1Gt;
        }
        if (str2 != null && str2.trim().length() > 0) {
            if (cJRNotificationItem.getSettings().containsKey(str2) && cJRNotificationItem.getSettings().get(str2).equalsIgnoreCase("1")) {
                checkBox.setChecked(true);
            } else {
                checkBox.setChecked(false);
            }
        }
        checkBox.setOnCheckedChangeListener(new AAnYcst(str, cJRNotificationItem));
        linearLayout2.addView(relativeLayout);
        if (net.one97.paytm.utils.ItX6BnZf.aXYSYCVY()) {
            return;
        }
        net.one97.paytm.utils.HUwff.dUI84(linearLayout2, this);
    }

    public final void pnM8H(CJRNotificationItem cJRNotificationItem, LinearLayout linearLayout, String str) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.switch_container);
        String str2 = null;
        RelativeLayout relativeLayout = (RelativeLayout) layoutInflaterFrom.inflate(R.layout.lyt_notifcation_switch, (ViewGroup) null, false);
        TextView textView = (TextView) relativeLayout.findViewById(R.id.txt_filter_title);
        p497q7.Lx1jI.ziEMq(this, textView, 1);
        textView.setText(str);
        Switch r10 = (Switch) relativeLayout.findViewById(R.id.btn_toggle);
        if (str.equalsIgnoreCase(this.fhDfH)) {
            str2 = "push";
        } else if (str.equalsIgnoreCase(this.xKNXp)) {
            str2 = "sms";
        } else if (str.equalsIgnoreCase(this.w8CBmK)) {
            str2 = this.yTL1Gt;
        }
        r10.setTextOn(getResources().getString(R.string.toggle_btn_on));
        r10.setTextOff(getResources().getString(R.string.toggle_btn_off));
        if (str2 != null && str2.trim().length() > 0) {
            if (cJRNotificationItem.getSettings().containsKey(str2) && cJRNotificationItem.getSettings().get(str2).equalsIgnoreCase("1")) {
                r10.setChecked(true);
            } else {
                r10.setChecked(false);
            }
        }
        r10.setOnCheckedChangeListener(new MY3jR(str, cJRNotificationItem));
        linearLayout2.addView(relativeLayout);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
        gYrer6();
    }

    public final String sKXAQ1t(String str) {
        return str;
    }
}
