package net.one97.paytm.upi.transaction.requestmoney.view;

import Pj.N1vNRFSd;
import Pj.RFQ3AA8;
import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.ZbNvtLI;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UjGBKKw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.common.UpiBaseActivity;
import net.one97.paytm.upi.common.util.UpiCirclePageIndicator;
import net.one97.paytm.upi.common.util.UpiCustomViewPagerTrasfomationView;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiRequestMoneyPagerActivity extends UpiBaseActivity implements p722xo.MY3jR {
    public UpiCirclePageIndicator fdmP9GD;
    public androidx.viewpager.widget.MY3jR gmzPK;
    public ArrayList njNibPNp;
    public ArrayList vo5p9AUA;
    public N1vNRFSd vskcqLTQ = null;
    public ImageView xINpNt2d;
    public UpiCustomViewPagerTrasfomationView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends UjGBKKw {
        public ArrayList njNibPNp;

        public MY3jR(FragmentManager fragmentManager, ArrayList arrayList) {
            super(fragmentManager);
            this.njNibPNp = arrayList;
        }

        @Override // androidx.viewpager.widget.MY3jR
        public int getCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.fragment.app.UjGBKKw
        public Fragment getItem(int i10) {
            return (Fragment) this.njNibPNp.get(i10);
        }

        @Override // androidx.viewpager.widget.MY3jR
        public int getItemPosition(Object obj) {
            return -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        gmzPK();
        finish();
    }

    private void ldrPnFf5() {
        this.zYD7SXW6 = (UpiCustomViewPagerTrasfomationView) findViewById(Bv3FS.view_pager_upi);
        this.xINpNt2d = (ImageView) findViewById(Bv3FS.upi_close_button);
        this.fdmP9GD = (UpiCirclePageIndicator) findViewById(Bv3FS.cpi_qr_pager);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(context);
        }
        ContextWrapper contextWrapperIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(context);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // p722xo.MY3jR
    public void d3penA(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        Intent intent = new Intent();
        intent.putExtra(SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID, qChIE25g.getTxnId());
        setResult(-1, intent);
        qChIE25g.getTxnId();
        njNibPNp(qChIE25g);
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.size() == 0) {
            finish();
        }
    }

    public final void gmzPK() {
        new AnalyticsEventBuilder("user closes pop up").category(Eu8HaRy.eszJ2B0a.jdF33N()).action(ZbNvtLI.eszJ2B0a.dbW47()).screenName(GlDZha1l.eszJ2B0a.kOOHmYh()).logMoneyTransferEvent(this);
        Qq2TyU2J.zDWsfFRp(this, "/Automatic_Payment_Creation", "Create_close_request_pop_up", "", "", "", "", "", "/Automatic_Payment_create_request_pop-up", "TPAP_UPI");
        Qq2TyU2J.zDWsfFRp(this, "/IPO_Payment_Creation_Request", "Create_close_request_pop_up", "", "", "", "", "", "/IPO_Payment_create_request_pop-up", "TPAP_UPI");
    }

    @Override // p722xo.MY3jR
    public void kOOHmYh(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        Intent intent = new Intent();
        intent.putExtra(SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID, qChIE25g.getTxnId());
        setResult(0, intent);
        qChIE25g.getTxnId();
        finish();
    }

    @Override // p722xo.MY3jR
    public void mtvoSHYx(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        Intent intent = new Intent();
        intent.putExtra(SFMiYa.TYPE_DIGITAL_GOLD_KEY_TXN_ID, qChIE25g.getTxnId());
        setResult(-1, intent);
        vo5p9AUA(qChIE25g);
        qChIE25g.getTxnId();
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.size() == 0) {
            finish();
        }
    }

    public final HashMap nimiGA() {
        HashMap map = new HashMap();
        map.put("actionEvent", "Navigate");
        map.put("category", "Collect");
        map.put("screenName", "CollectHomePopUp");
        return map;
    }

    public final void njNibPNp(final net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        ArrayList arrayList;
        List<net.one97.paytm.pluginupi.common.model.transaction.QChIE25g> list;
        ArrayList arrayList2 = this.njNibPNp;
        if (arrayList2 == null || arrayList2.size() < this.zYD7SXW6.getCurrentItem() || this.njNibPNp.get(this.zYD7SXW6.getCurrentItem()) == null || (arrayList = this.vo5p9AUA) == null || arrayList.isEmpty() || (list = (List) this.vo5p9AUA.stream().filter(new Predicate() { // from class: hp.AAnYcst
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) obj).getPayeeVa().equals(qChIE25g.getPayeeVa());
            }
        }).collect(Collectors.toList())) == null || list.isEmpty()) {
            return;
        }
        for (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 : list) {
            int iIndexOf = this.vo5p9AUA.indexOf(qChIE25g2);
            if (iIndexOf != -1) {
                if (iIndexOf < this.vo5p9AUA.size()) {
                    this.zYD7SXW6.setCurrentItem(iIndexOf - 1);
                }
                this.vo5p9AUA.remove(qChIE25g2);
                this.njNibPNp.remove(iIndexOf);
                this.gmzPK.notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // net.one97.paytm.upi.common.UpiBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setContentView(net.one97.paytm.upi.SFMiYa.activity_upi_request_money_pager);
        xINpNt2d();
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(-1);
        }
        if (getIntent() != null) {
            this.vo5p9AUA = (ArrayList) getIntent().getSerializableExtra("pendingRequestModelArrayList");
        }
        ldrPnFf5();
        this.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: hp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreate$0(view);
            }
        });
        String stringExtra = getIntent().getStringExtra("directJourney");
        this.njNibPNp = new ArrayList();
        new ArrayList();
        ArrayList arrayList = this.vo5p9AUA;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i10 = 0; i10 < this.vo5p9AUA.size(); i10++) {
                if (((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) this.vo5p9AUA.get(i10)).getType().equalsIgnoreCase(SFConstants.COLLECT)) {
                    this.njNibPNp.add(QChIE25g.zDWsfFRp().ivfTYNl().htsFy((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) this.vo5p9AUA.get(i10), this.vskcqLTQ, stringExtra));
                } else {
                    this.njNibPNp.add(QChIE25g.zDWsfFRp().ivfTYNl().d3penA((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) this.vo5p9AUA.get(i10), this.vskcqLTQ, stringExtra));
                }
            }
        }
        MY3jR mY3jR = new MY3jR(getSupportFragmentManager(), this.njNibPNp);
        this.gmzPK = mY3jR;
        this.zYD7SXW6.setAdapter(mY3jR);
        this.zYD7SXW6.setAnimationEnabled(true);
        if (TextUtils.isEmpty(stringExtra)) {
            this.zYD7SXW6.setFadeEnabled(true);
            this.zYD7SXW6.setFadeFactor(0.6f);
            this.xINpNt2d.setVisibility(0);
        } else {
            this.zYD7SXW6.setFadeEnabled(false);
            this.zYD7SXW6.setFadeFactor(0.0f);
            this.xINpNt2d.setVisibility(4);
        }
        if (this.njNibPNp.size() <= 1) {
            this.fdmP9GD.setVisibility(8);
        } else {
            this.fdmP9GD.setVisibility(0);
            this.fdmP9GD.setViewPager(this.zYD7SXW6);
        }
    }

    public final void vo5p9AUA(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        ArrayList arrayList;
        int iIndexOf;
        ArrayList arrayList2 = this.njNibPNp;
        if (arrayList2 == null || arrayList2.size() < this.zYD7SXW6.getCurrentItem() || this.njNibPNp.get(this.zYD7SXW6.getCurrentItem()) == null || (arrayList = this.vo5p9AUA) == null || arrayList.isEmpty() || (iIndexOf = this.vo5p9AUA.indexOf(qChIE25g)) == -1) {
            return;
        }
        if (iIndexOf < this.vo5p9AUA.size()) {
            this.zYD7SXW6.setCurrentItem(iIndexOf - 1);
        }
        this.vo5p9AUA.remove(qChIE25g);
        this.njNibPNp.remove(iIndexOf);
        this.gmzPK.notifyDataSetChanged();
    }

    public final void xINpNt2d() {
        RFQ3AA8.eszJ2B0a.dUI84();
        N1vNRFSd n1vNRFSd = new N1vNRFSd(nimiGA());
        this.vskcqLTQ = n1vNRFSd;
        n1vNRFSd.startTrace();
        O0DWnU.eszJ2B0a(RFQ3AA8.class.getSimpleName() + " start-Collect Dialog ProceedEvent", String.valueOf(this.vskcqLTQ.getCurrentTraceStartResumeTime()));
    }
}
