package com.paytmbank.walletnew.walletaddmoney.addmoneysource.netbanking.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.HicDZW;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.JmXmcSi;
import com.paytmbank.walletnew.OeX8efFe;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.W7Cnq5;
import com.paytmbank.walletnew.XpQK7;
import com.paytmbank.walletnew.YMR2Hx;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.widgets.IndexFastScrollRecyclerView;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NBBanksListActivity extends PaytmActivity implements PBNetworkCommonApiListener, JmXmcSi {
    public String bBHqyf;
    public ImageView ca3iT;
    public TextView dNE3s;
    public W7Cnq5 fdmP9GD;
    public SearchView gmzPK;
    public String i2VlO;
    public List njNibPNp;
    public LinearLayout pz7TsV;
    public IndexFastScrollRecyclerView vo5p9AUA;
    public boolean vskcqLTQ;
    public final List xINpNt2d = new ArrayList();
    public List zYD7SXW6;
    public ProgressBar zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements SearchView.Bv3FS {
        public AAnYcst() {
        }

        @Override // androidx.appcompat.widget.SearchView.Bv3FS
        public boolean eszJ2B0a() {
            NBBanksListActivity.this.dNE3s.setVisibility(0);
            NBBanksListActivity.this.vo5p9AUA.setIndexBarVisibility(true);
            NBBanksListActivity.this.vo5p9AUA.invalidate();
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements SearchView.VVpVRy {
        public LNd998w() {
        }

        @Override // androidx.appcompat.widget.SearchView.VVpVRy
        public boolean aXYSYCVY(String str) {
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.VVpVRy
        public boolean eszJ2B0a(String str) {
            W7Cnq5 w7Cnq5 = NBBanksListActivity.this.fdmP9GD;
            if (w7Cnq5 == null) {
                return true;
            }
            w7Cnq5.getFilter().filter(str);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBBanksListActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Comparator {
        public N1vNRFSd() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(OeX8efFe oeX8efFe, OeX8efFe oeX8efFe2) {
            return oeX8efFe.dUI84().compareTo(oeX8efFe2.dUI84());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBBanksListActivity.this.dNE3s.setVisibility(8);
            NBBanksListActivity.this.vo5p9AUA.setIndexBarHighLateTextVisibility(false);
            NBBanksListActivity.this.vo5p9AUA.setIndexBarVisibility(false);
            NBBanksListActivity.this.vo5p9AUA.invalidate();
        }
    }

    @Override // com.paytmbank.walletnew.JmXmcSi
    public void a() {
        this.pz7TsV.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(AddMoneyListenerProvider.getAddMoneyListener().wrapContext(context));
    }

    @Override // com.paytmbank.walletnew.JmXmcSi
    public void b() {
        this.pz7TsV.setVisibility(0);
    }

    public final void c() {
        this.njNibPNp = com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().dUI84(this.vskcqLTQ);
        this.zYD7SXW6 = new ArrayList();
        List<OeX8efFe> list = this.njNibPNp;
        if (list != null) {
            for (OeX8efFe oeX8efFe : list) {
                if (oeX8efFe.dUI84() != null) {
                    this.zYD7SXW6.add(oeX8efFe);
                }
            }
        }
        Collections.sort(this.zYD7SXW6, new N1vNRFSd());
        e();
        this.xINpNt2d.toString();
        this.vo5p9AUA.setLayoutManager(new LinearLayoutManager(this));
        this.vo5p9AUA.setItemAnimator(new HicDZW());
        List list2 = this.xINpNt2d;
        if (list2 != null) {
            this.fdmP9GD = new W7Cnq5(this, list2, this);
        }
        this.vo5p9AUA.setAdapter(this.fdmP9GD);
    }

    public final void d() {
        this.vo5p9AUA.setIndexTextSize(10);
        this.vo5p9AUA.setIndexBarColor("#FFFFFF");
        this.vo5p9AUA.setIndexBarCornerRadius(0);
        this.vo5p9AUA.setTypeface(Typeface.SANS_SERIF);
        this.vo5p9AUA.setIndexbarMargin(0.0f);
        this.vo5p9AUA.setIndexbarWidth(40.0f);
        this.vo5p9AUA.setPreviewPadding(0);
        this.vo5p9AUA.setIndexBarTextColor("#999999");
        this.vo5p9AUA.setIndexBarVisibility(true);
        this.vo5p9AUA.setIndexBarHighLateTextVisibility(true);
    }

    public final void e() {
        TreeMap treeMap = new TreeMap();
        for (OeX8efFe oeX8efFe : this.zYD7SXW6) {
            if (treeMap.containsKey(oeX8efFe.dUI84().charAt(0) + "")) {
                ((List) treeMap.get(oeX8efFe.dUI84().charAt(0) + "")).add(oeX8efFe);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(oeX8efFe);
                treeMap.put(oeX8efFe.dUI84().charAt(0) + "", arrayList);
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            this.xINpNt2d.add(new YMR2Hx(true, null, (String) entry.getKey()));
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                this.xINpNt2d.add(new YMR2Hx(false, (OeX8efFe) it2.next(), ""));
            }
        }
    }

    public final void f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        String strDhljW = VVpVRy.eLbhX59K(this, "android.permission.READ_PHONE_STATE") ? Lx1jI.dhljW(this) : "";
        String str = Lx1jI.d3penA(this) + System.currentTimeMillis();
        try {
            jSONObject2.put(Lx1jI.eszJ2B0a, AddMoneyListenerProvider.getAddMoneyListener().getClientId());
            jSONObject2.put(SFMiYa.OFFLINE_PG_MID, this.bBHqyf);
            jSONObject2.put(Lx1jI.eLbhX59K, str);
            jSONObject2.put("requestTimestamp", System.currentTimeMillis() + "");
            jSONObject2.put(Lx1jI.zDWsfFRp, p497q7.VVpVRy.zDWsfFRp(this));
            jSONObject2.put("tokenType", Lx1jI.hdY4U1I().toUpperCase());
            jSONObject2.put(Lx1jI.ivfTYNl, AddMoneyListenerProvider.getAddMoneyListener().getBuildConfigVersionName());
            jSONObject3.put(Lx1jI.osx7Pl0E, strDhljW);
            jSONObject3.put(Lx1jI.dUI84, "WEB");
            jSONObject3.put(Lx1jI.oZ7qYn, "Retail");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(PayUtility.CURRENCY, "INR");
            jSONObject4.put("value", "100");
            jSONObject3.put(Lx1jI.rjljd6i, "100");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("NB");
            jSONObject3.put(Lx1jI.zPJpxWz, jSONArray);
            jSONObject3.put(Lx1jI.qLLw0g, jSONArray);
            jSONObject3.put(Lx1jI.q1ORKN, (Object) null);
            jSONObject3.put(Lx1jI.uTIfLNK0, (Object) null);
            jSONObject3.put(Lx1jI.mTWLV, "123456");
            jSONObject.put(Lx1jI.uYRSwDm, jSONObject2);
            jSONObject.put(Lx1jI.yxejkub, jSONObject3);
        } catch (JSONException unused) {
        }
        this.i2VlO = AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.KEY_FETCH_INSTRUMENT_OFFLINE_V2);
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a().setUrl(this.i2VlO).setContext(this).setRequestBody(jSONObject.toString()).setRequestHeaders(map).setModel(new CJPayMethodResponse()).setPaytmBankCommonApiListener(this).setScreenName(AddMoneyConstants.BANK_WALLET + getClass().getSimpleName()).build();
        if (Lx1jI.eGN7m5(getApplicationContext())) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        PBNetworkResponse pBNetworkResponse;
        this.zigsCJW.setVisibility(8);
        if (pBNetworkCustomError != null && !TextUtils.isEmpty(pBNetworkCustomError.getMessage()) && AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES.contains(pBNetworkCustomError.getMessage())) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(this, NBBanksListActivity.class.getCanonicalName(), null, pBNetworkCustomError);
            return;
        }
        if (pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) {
            return;
        }
        int i11 = pBNetworkResponse.statusCode;
        if (i11 == 403 || i11 == 401) {
            AddMoneyListenerProvider.getAddMoneyListener().showSessionTimeoutAlert(this, NBBanksListActivity.class.getCanonicalName(), null, pBNetworkCustomError);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == i11) {
            finish();
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel instanceof CJPayMethodResponse) {
            this.zigsCJW.setVisibility(8);
            com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().oZ7qYn(this, (CJPayMethodResponse) pBNetworkDataModel);
            c();
            d();
            this.gmzPK.setOnCloseListener(new AAnYcst());
            this.gmzPK.setOnSearchClickListener(new RFQ3AA8());
            this.gmzPK.setOnQueryTextListener(new LNd998w());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.vskcqLTQ = getIntent().getBooleanExtra("ADD_AND_PAY", false);
        this.bBHqyf = getIntent().getStringExtra("mid");
        setContentView(UpCEL.layout_netbanking_addmoney);
        this.pz7TsV = (LinearLayout) findViewById(IN53Wicu.list_empty_layout_container);
        this.zigsCJW = (ProgressBar) findViewById(IN53Wicu.pb_progress);
        this.vo5p9AUA = (IndexFastScrollRecyclerView) findViewById(IN53Wicu.rv_bank_list);
        this.gmzPK = (SearchView) findViewById(IN53Wicu.searchView);
        this.dNE3s = (TextView) findViewById(IN53Wicu.tv_toolbar_title);
        ImageView imageView = (ImageView) findViewById(IN53Wicu.iv_back_arrow);
        this.ca3iT = imageView;
        imageView.setOnClickListener(new MY3jR());
        f();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.paytmbank.walletnew.JmXmcSi
    public void z3luKc(OeX8efFe oeX8efFe) {
        com.paytmbank.walletnew.utilitycommon.AAnYcst.rtsRj.eszJ2B0a().zPJpxWz(oeX8efFe);
        setResult(-1);
        finish();
    }
}
