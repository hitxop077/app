package net.one97.paytm.dynamicModule.test;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import p197gd.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class DynamicModuleTestActivity extends PaytmActivity {
    public ArrayList fdmP9GD;
    public boolean gmzPK;
    public net.one97.paytm.dynamicModule.test.MY3jR njNibPNp;
    public net.one97.paytm.dynamicModule.RFQ3AA8 vo5p9AUA;
    public ArrayList xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements CompoundButton.OnCheckedChangeListener {
        public AAnYcst() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            DynamicModuleTestActivity.this.gmzPK = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = DynamicModuleTestActivity.this.xINpNt2d;
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                arrayList.add(((p228hd.AAnYcst) arrayList2.get(i10)).eszJ2B0a());
                if (arrayList.size() == 2) {
                    break;
                }
            }
            if (DynamicModuleTestActivity.this.gmzPK) {
                DynamicModuleTestActivity.this.vo5p9AUA.uYRSwDm(arrayList);
            } else {
                DynamicModuleTestActivity.this.zYD7SXW6.setText("Starting install without client update");
                DynamicModuleTestActivity.this.vo5p9AUA.ydGaB1bU(arrayList, DynamicModuleTestActivity.this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements net.one97.paytm.dynamicModule.test.MY3jR.InterfaceC1621MY3jR {
        public MY3jR() {
        }

        public final /* synthetic */ void eLbhX59K() {
            DynamicModuleTestActivity.this.zYD7SXW6.setText("Installed Successfully!");
        }

        @Override // net.one97.paytm.dynamicModule.test.MY3jR.InterfaceC1621MY3jR
        public void eszJ2B0a(boolean z10, String str) {
            if (!z10) {
                DynamicModuleTestActivity.this.vo5p9AUA.yxejkub(str);
            } else if (DynamicModuleTestActivity.this.gmzPK) {
                DynamicModuleTestActivity.this.vo5p9AUA.uTIfLNK0(str);
            } else {
                DynamicModuleTestActivity.this.zYD7SXW6.setText("Status");
                p197gd.N1vNRFSd.osx7Pl0E(DynamicModuleTestActivity.this, str, new VI3TfJlk() { // from class: hd.RFQ3AA8
                    @Override // p197gd.VI3TfJlk
                    public final void eszJ2B0a() {
                        this.eszJ2B0a.eLbhX59K();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DynamicModuleTestActivity.this.zYD7SXW6.setText("Status");
            DynamicModuleTestActivity.this.xINpNt2d = DynamicModuleTestActivity.fdmP9GD();
            DynamicModuleTestActivity.this.njNibPNp.qLLw0g(DynamicModuleTestActivity.this.xINpNt2d);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DynamicModuleTestActivity.this.gmzPK) {
                DynamicModuleTestActivity.this.vo5p9AUA.uYRSwDm(DynamicModuleTestActivity.this.fdmP9GD);
            } else {
                DynamicModuleTestActivity.this.zYD7SXW6.setText("Starting install without client update");
                DynamicModuleTestActivity.this.vo5p9AUA.ydGaB1bU(DynamicModuleTestActivity.this.fdmP9GD, DynamicModuleTestActivity.this);
            }
        }
    }

    public static ArrayList fdmP9GD() {
        ArrayList<String> arrayListEszJ2B0a = p197gd.N1vNRFSd.eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        for (String str : arrayListEszJ2B0a) {
            p228hd.AAnYcst aAnYcst = new p228hd.AAnYcst(str);
            aAnYcst.eLbhX59K(net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().bsO5Vo(str));
            arrayList.add(aAnYcst);
        }
        return arrayList;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        ssvz6b3.MY3jR.eszJ2B0a(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dynamic_module_test);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        toolbar.setTitle("DD Modules Controller");
        setSupportActionBar(toolbar);
        getSupportActionBar().sMxPLer(true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv_modules);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.zYD7SXW6 = (TextView) findViewById(R.id.tv_status);
        this.xINpNt2d = fdmP9GD();
        this.fdmP9GD = new ArrayList();
        Iterator it2 = this.xINpNt2d.iterator();
        while (it2.hasNext()) {
            this.fdmP9GD.add(((p228hd.AAnYcst) it2.next()).eszJ2B0a());
        }
        this.vo5p9AUA = net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA();
        net.one97.paytm.dynamicModule.test.MY3jR mY3jR = new net.one97.paytm.dynamicModule.test.MY3jR(this, this.xINpNt2d, new MY3jR());
        this.njNibPNp = mY3jR;
        recyclerView.setAdapter(mY3jR);
        Switch r10 = (Switch) findViewById(R.id.sw_toggle_deffered_install);
        r10.setChecked(this.gmzPK);
        r10.setOnCheckedChangeListener(new AAnYcst());
        findViewById(R.id.btn_toggle_install_all).setOnClickListener(new RFQ3AA8());
        findViewById(R.id.btn_toggle_install_multiple).setOnClickListener(new LNd998w());
        findViewById(R.id.btn_refresh_status).setOnClickListener(new N1vNRFSd());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
