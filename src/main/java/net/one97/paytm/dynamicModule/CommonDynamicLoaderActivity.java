package net.one97.paytm.dynamicModule;

import Ac.HicDZW;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Set;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.databinding.FragmentDynamicModuleLoaderBinding;
import p197gd.JQAVH;
import p197gd.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CommonDynamicLoaderActivity extends PaytmActivity implements RFQ3AA8.AAnYcst {
    public static String fdmP9GD = "EXTRA_INIT_ACTIVITY";
    public static String pz7TsV = "EXTRA_TARGET_ACTIVITY_ARGS";
    public static String vskcqLTQ = "EXTRA_INIT_MODULE";
    public Intent gmzPK;
    public FragmentDynamicModuleLoaderBinding njNibPNp;
    public JQAVH vo5p9AUA;
    public String xINpNt2d;
    public String zYD7SXW6;

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void jHZuq(String str) {
        kbvYIwF(str + ": onCancelled");
        this.vo5p9AUA.sMxPLer(str, true, getString(R.string.lbl_cancelled), 0);
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void lOS5q(String str, RFQ3AA8.EnumC1620RFQ3AA8 enumC1620RFQ3AA8, int i10, String str2) {
        kbvYIwF(str + ": onRequestFailed: " + enumC1620RFQ3AA8);
        this.vo5p9AUA.sMxPLer(str, true, LNd998w.eszJ2B0a(this, enumC1620RFQ3AA8), 0);
        if (!this.xINpNt2d.equalsIgnoreCase(str) || enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.ACCESS_DENIED) {
            if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.INSUFFICIENT_STORAGE && this.xINpNt2d.equalsIgnoreCase(str)) {
                N1vNRFSd.dUI84(getSupportFragmentManager(), RFQ3AA8.LNd998w.INSUFFICIENT_STORAGE.name(), str, i10, str2);
                return;
            }
            if (this.xINpNt2d.equalsIgnoreCase(str) && enumC1620RFQ3AA8 != RFQ3AA8.EnumC1620RFQ3AA8.MODULE_UNAVAILABLE) {
                N1vNRFSd.dUI84(getSupportFragmentManager(), RFQ3AA8.LNd998w.MODULE_UNAVAILABLE.name(), str, i10, str2);
                return;
            }
            if (this.xINpNt2d.equalsIgnoreCase(str) && enumC1620RFQ3AA8 != RFQ3AA8.EnumC1620RFQ3AA8.NETWORK_ERROR && enumC1620RFQ3AA8 != RFQ3AA8.EnumC1620RFQ3AA8.SERVICE_DIED) {
                N1vNRFSd.dUI84(getSupportFragmentManager(), RFQ3AA8.LNd998w.OTHER.name(), str, i10, str2);
            } else if (this.xINpNt2d.equalsIgnoreCase(str)) {
                if (enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.MODULE_UNAVAILABLE || enumC1620RFQ3AA8 == RFQ3AA8.EnumC1620RFQ3AA8.API_NOT_AVAILABLE) {
                    N1vNRFSd.dUI84(getSupportFragmentManager(), RFQ3AA8.LNd998w.API_NOT_AVAILABLE.name(), str, i10, str2);
                }
            }
        }
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void mMP995(String str, int i10) {
        kbvYIwF(str + ": onDownloading: " + i10 + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
        this.vo5p9AUA.sMxPLer(str, false, getString(R.string.lbl_downloading), i10);
    }

    public final void nimiGA() {
        try {
            String stringExtra = this.gmzPK.getStringExtra("listener");
            if (!TextUtils.isEmpty(stringExtra)) {
                z4RQA(stringExtra);
            }
            this.gmzPK.setClassName("net.one97.paytm", this.zYD7SXW6);
            startActivity(this.gmzPK);
            finish();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp = (FragmentDynamicModuleLoaderBinding) W7Cnq5.zPJpxWz(this, R.layout.fragment_dynamic_module_loader);
        Intent intent = getIntent();
        this.gmzPK = intent;
        this.zYD7SXW6 = intent.getStringExtra(fdmP9GD);
        this.xINpNt2d = this.gmzPK.getStringExtra(vskcqLTQ);
        this.vo5p9AUA = new JQAVH(this, this, N1vNRFSd.aXYSYCVY);
        this.njNibPNp.rvModuleLoader.setLayoutManager(new LinearLayoutManager(this));
        this.njNibPNp.rvModuleLoader.setAdapter(this.vo5p9AUA);
        RFQ3AA8.jAM6dcNA().sgXstV(this.xINpNt2d, this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        RFQ3AA8.jAM6dcNA().egsKh(this);
        this.vo5p9AUA.n84TFkA9();
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh == null || jqavh.getItemCount() <= 1) {
            this.njNibPNp.tvHeading.setVisibility(8);
        } else {
            this.njNibPNp.tvHeading.setVisibility(0);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        RFQ3AA8.jAM6dcNA().aNB31q(this);
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void pRC4y(String str) {
        kbvYIwF(str + ": onRequestSuccess: Download will start soon.");
        this.vo5p9AUA.sMxPLer(str, false, getString(R.string.msg_request_started_but_not_download), 0);
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void vBYu1(String str) {
        kbvYIwF(str + ": onDownloaded");
        this.vo5p9AUA.sMxPLer(str, false, getString(R.string.lbl_installing), 100);
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void wbdsoq(String str) {
        kbvYIwF(str + ": onInstalled");
        this.vo5p9AUA.sMxPLer(str, false, getString(RFQ3AA8.jAM6dcNA().bsO5Vo(str) ? R.string.lbl_installed : R.string.lbl_installation_failed), 100);
        if (this.xINpNt2d.equalsIgnoreCase(str)) {
            HicDZW.eLbhX59K("Install Module Name :  - " + str);
            Set setRJCQt16 = RFQ3AA8.jAM6dcNA().rJCQt16();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(setRJCQt16);
            HicDZW.eLbhX59K("Install Module List :  - " + arrayList);
            if (RFQ3AA8.jAM6dcNA().bsO5Vo(this.xINpNt2d)) {
                nimiGA();
            }
        }
    }

    public final void z4RQA(String str) {
        try {
            Class.forName(str).newInstance();
        } catch (ClassNotFoundException e10) {
            e10.getMessage();
        } catch (IllegalAccessException e11) {
            e11.getMessage();
        } catch (InstantiationException e12) {
            e12.getMessage();
        }
    }

    private void kbvYIwF(String str) {
    }

    @Override // net.one97.paytm.dynamicModule.RFQ3AA8.AAnYcst
    public void p5ixf7A(String str) {
    }
}
