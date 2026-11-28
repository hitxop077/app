package p533re;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.VVpVRy;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.OhhnIqrf;
import net.one97.storefront.utils.SFConstants;
import p497q7.BgOcqi;
import p745yi.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst extends VVpVRy implements View.OnClickListener {
    public TextView fdmP9GD;
    public TextView gmzPK;
    public TextView njNibPNp;
    public TextView pz7TsV;
    public TextView vo5p9AUA;
    public String vskcqLTQ;
    public LinearLayout xINpNt2d;
    public ImageView zYD7SXW6;

    public AAnYcst() {
        OhhnIqrf.eszJ2B0a(AAnYcst.class, "Constructor");
    }

    public static long dxmdhl6(Context context) {
        return GTMLoader.pGHyP().u4hrVG5i();
    }

    public static /* synthetic */ void fNlKEW8(Context context, String str, FragmentManager fragmentManager) {
        if (((Activity) context).isFinishing()) {
            return;
        }
        try {
            zQo6G(str).show(fragmentManager.rtsRj(), AAnYcst.class.getName());
            yhZm6(context);
            CPitRVD.eszJ2B0a(context.getApplicationContext()).oZ7qYn("language_suggest_push_locale", false);
        } catch (Exception unused) {
        }
    }

    public static void kizXFy(final Context context, final FragmentManager fragmentManager) {
        final String strBsO5Vo = CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo("language_suggest_push_locale", "", false);
        if (!strBsO5Vo.equals("") && lF33E().equalsIgnoreCase("en") && tGEOvI2(context) && (context instanceof Activity)) {
            new Handler().postDelayed(new Runnable() { // from class: re.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.fNlKEW8(context, strBsO5Vo, fragmentManager);
                }
            }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
        }
    }

    public static String lF33E() {
        return BgOcqi.eszJ2B0a();
    }

    private void ncaY0ovd() {
        String strOXxpXY = oXxpXY();
        String strOBgel = oBgel();
        String strMEx3H = mEx3H();
        this.njNibPNp.setText(strOXxpXY);
        this.vo5p9AUA.setText(strOBgel);
        this.gmzPK.setText(strMEx3H);
    }

    public static boolean tGEOvI2(Context context) {
        return System.currentTimeMillis() > CPitRVD.aXYSYCVY(context.getApplicationContext()).rtsRj("language_suggest_popup_timestamp", 0L, true) + dxmdhl6(context);
    }

    public static void yhZm6(Context context) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).nyeBEo("language_suggest_popup_timestamp", System.currentTimeMillis(), true);
    }

    private void zECWbFJ(String str) {
        MY3jR.eszJ2B0a(getActivity(), str);
    }

    public static AAnYcst zQo6G(String str) {
        AAnYcst aAnYcst = new AAnYcst();
        Bundle bundle = new Bundle();
        bundle.putString("locale", str);
        aAnYcst.setArguments(bundle);
        return aAnYcst;
    }

    public final void k1LND7E1() {
        if (this.vskcqLTQ.equalsIgnoreCase("ta")) {
            this.njNibPNp.setTextSize(1, 36.0f);
            return;
        }
        if (this.vskcqLTQ.equalsIgnoreCase("pa")) {
            this.njNibPNp.setTextSize(1, 36.0f);
        } else if (this.vskcqLTQ.equalsIgnoreCase("kn")) {
            this.njNibPNp.setTextSize(1, 36.0f);
        } else if (this.vskcqLTQ.equalsIgnoreCase("ml")) {
            this.njNibPNp.setTextSize(1, 36.0f);
        }
    }

    public String mEx3H() {
        if (this.vskcqLTQ.equals("hi")) {
            return getString(R.string.choose_dialog_choose_lang_hi);
        }
        if (this.vskcqLTQ.equals("ml")) {
            return getString(R.string.choose_dialog_choose_lang_ml);
        }
        if (this.vskcqLTQ.equals("pa")) {
            return getString(R.string.choose_dialog_choose_lang_pa);
        }
        if (this.vskcqLTQ.equals("mr")) {
            return getString(R.string.choose_dialog_choose_lang_mr);
        }
        if (this.vskcqLTQ.equals("or")) {
            return getString(R.string.choose_dialog_choose_lang_or);
        }
        if (this.vskcqLTQ.equals("bn")) {
            return getString(R.string.choose_dialog_choose_lang_bn);
        }
        if (this.vskcqLTQ.equals("ta")) {
            return getString(R.string.choose_dialog_choose_lang_ta);
        }
        if (this.vskcqLTQ.equals("kn")) {
            return getString(R.string.choose_dialog_choose_lang_kn);
        }
        if (this.vskcqLTQ.equals("gu")) {
            return getString(R.string.choose_dialog_choose_lang_gu);
        }
        return this.vskcqLTQ.equals("te") ? getString(R.string.choose_dialog_choose_lang_te) : getString(R.string.choose_dialog_choose_lang_hi);
    }

    public String oBgel() {
        if (this.vskcqLTQ.equals("hi")) {
            return getString(R.string.choose_dialog_title2_hi);
        }
        if (this.vskcqLTQ.equals("ml")) {
            return getString(R.string.choose_dialog_title2_ml);
        }
        if (this.vskcqLTQ.equals("pa")) {
            return getString(R.string.choose_dialog_title2_pa);
        }
        if (this.vskcqLTQ.equals("mr")) {
            return getString(R.string.choose_dialog_title2_mr);
        }
        if (this.vskcqLTQ.equals("or")) {
            return getString(R.string.choose_dialog_title2_or);
        }
        if (this.vskcqLTQ.equals("bn")) {
            return getString(R.string.choose_dialog_title2_bn);
        }
        if (this.vskcqLTQ.equals("ta")) {
            return getString(R.string.choose_dialog_title2_ta);
        }
        if (this.vskcqLTQ.equals("kn")) {
            return getString(R.string.choose_dialog_title2_kn);
        }
        if (this.vskcqLTQ.equals("gu")) {
            return getString(R.string.choose_dialog_title2_gu);
        }
        return this.vskcqLTQ.equals("te") ? getString(R.string.choose_dialog_title2_te) : getString(R.string.choose_dialog_title2_hi);
    }

    public String oXxpXY() {
        if (this.vskcqLTQ.equals("hi")) {
            return getString(R.string.choose_dialog_title1_hi);
        }
        if (this.vskcqLTQ.equals("ml")) {
            return getString(R.string.choose_dialog_title1_ml);
        }
        if (this.vskcqLTQ.equals("pa")) {
            return getString(R.string.choose_dialog_title1_pa);
        }
        if (this.vskcqLTQ.equals("mr")) {
            return getString(R.string.choose_dialog_title1_mr);
        }
        if (this.vskcqLTQ.equals("or")) {
            return getString(R.string.choose_dialog_title1_or);
        }
        if (this.vskcqLTQ.equals("bn")) {
            return getString(R.string.choose_dialog_title1_bn);
        }
        if (this.vskcqLTQ.equals("ta")) {
            return getString(R.string.choose_dialog_title1_ta);
        }
        if (this.vskcqLTQ.equals("kn")) {
            return getString(R.string.choose_dialog_title1_kn);
        }
        if (this.vskcqLTQ.equals("gu")) {
            return getString(R.string.choose_dialog_title1_gu);
        }
        return this.vskcqLTQ.equals("te") ? getString(R.string.choose_dialog_title1_te) : getString(R.string.choose_dialog_title1_hi);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.zYD7SXW6) {
            dismissAllowingStateLoss();
            return;
        }
        if (view != this.xINpNt2d) {
            if (view == this.fdmP9GD) {
                zECWbFJ("paytmmp://change_language");
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        zECWbFJ("paytmmp://change_language?locale=" + this.vskcqLTQ);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_inapp_push_locale, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.njNibPNp = (TextView) view.findViewById(R.id.title1_tv);
        this.vo5p9AUA = (TextView) view.findViewById(R.id.title2_tv);
        this.gmzPK = (TextView) view.findViewById(R.id.choose_lang_tv);
        this.zYD7SXW6 = (ImageView) view.findViewById(R.id.close_imv);
        this.xINpNt2d = (LinearLayout) view.findViewById(R.id.choose_lang_ll);
        this.fdmP9GD = (TextView) view.findViewById(R.id.choose_another_language_tv);
        this.pz7TsV = (TextView) view.findViewById(R.id.change_lang_tv);
        this.zYD7SXW6.setOnClickListener(this);
        this.xINpNt2d.setOnClickListener(this);
        this.fdmP9GD.setOnClickListener(this);
        if (getArguments() == null) {
            dismiss();
        }
        this.vskcqLTQ = getArguments().getString("locale");
        ncaY0ovd();
        setCancelable(true);
        this.pz7TsV.setText(getString(R.string.change_app_lang, wPmIc(this.vskcqLTQ)));
        k1LND7E1();
    }

    public final String wPmIc(String str) {
        if (str.equals("hi")) {
            return getString(R.string.hindi_en);
        }
        if (str.equals("ml")) {
            return getString(R.string.malyalam_en);
        }
        if (str.equals("pa")) {
            return getString(R.string.punjabi_en);
        }
        if (str.equals("mr")) {
            return getString(R.string.marathi_en);
        }
        if (str.equals("or")) {
            return getString(R.string.oriya_en);
        }
        if (str.equals("bn")) {
            return getString(R.string.bangla_en);
        }
        if (str.equals("ta")) {
            return getString(R.string.tamil_en);
        }
        if (str.equals("kn")) {
            return getString(R.string.kannada_en);
        }
        if (str.equals("gu")) {
            return getString(R.string.gujrati_en);
        }
        return str.equals("te") ? getString(R.string.telugu_en) : getString(R.string.hindi_en);
    }
}
