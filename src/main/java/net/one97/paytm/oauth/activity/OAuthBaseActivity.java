package net.one97.paytm.oauth.activity;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.Bv3FS;
import p261ig.LNd998w;
import p261ig.NUIvmoc;
import p261ig.VVpVRy;
import p445og.AAnYcst;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class OAuthBaseActivity extends PaytmActivity implements AAnYcst {
    public boolean njNibPNp = false;
    public Bv3FS vo5p9AUA;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(OauthModule.uTIfLNK0().getLocalisedContext(context));
    }

    @Override // p445og.AAnYcst
    public void hykDcAq(String str) {
        if (this.njNibPNp) {
            OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this, "login_signup", str, null, null, "/login_signup", "oauth", null);
        }
    }

    public void kbvYIwF(TextView textView, boolean z10) {
        if (textView == null) {
            return;
        }
        this.njNibPNp = z10;
        String string = getString(NUIvmoc.oauth_tnc_txt_login_new);
        String string2 = getString(NUIvmoc.oauth_privacy_txt_login_new);
        String string3 = LNd998w.bsO5Vo().oZ7qYn() ? getString(NUIvmoc.terms_and_conditions_contact_sdk_sync_version, string, string2) : getString(NUIvmoc.lbl_terms_and_conditions_new, string, string2);
        int iIndexOf = string3.indexOf(string);
        int iIndexOf2 = string3.indexOf(string2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        SpannableString spannableString = new SpannableString(string3);
        z4RQA(spannableString, string, true, iIndexOf, string3.length());
        z4RQA(spannableString, string2, false, iIndexOf2, string3.length());
        textView.setText(spannableString);
    }

    public void ldrPnFf5(String str) {
        OauthModule.uTIfLNK0().sendOpenScreenWithDeviceInfo(str, "oauth", this);
    }

    public void nimiGA() {
        Lx1jI.pYrsb(this, Lx1jI.AAnYcst.Secured);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Bv3FS bv3FS = this.vo5p9AUA;
        if (bv3FS != null) {
            bv3FS.eszJ2B0a();
            this.vo5p9AUA = null;
        }
        super.onDestroy();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        p416ng.AAnYcst.eLbhX59K();
        super.onStop();
    }

    public final void z4RQA(Spannable spannable, String str, boolean z10, int i10, int i11) {
        if (i10 <= 0 || str.length() + i10 > i11) {
            return;
        }
        spannable.setSpan(str, i10, str.length() + i10, 33);
        Bv3FS bv3FS = new Bv3FS(str, z10, this, this);
        this.vo5p9AUA = bv3FS;
        spannable.setSpan(bv3FS, i10, str.length() + i10, 33);
        spannable.setSpan(new ForegroundColorSpan(getResources().getColor(VVpVRy.paytm_blue)), i10, str.length() + i10, 33);
    }
}
