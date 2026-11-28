package net.one97.paytm.wallet.activity;

import Ac.RFQ3AA8;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRBank;
import net.one97.paytm.common.entity.wallet.CJRBranch;
import net.one97.paytm.common.entity.wallet.CJRBranchDetails;
import net.one97.paytm.common.entity.wallet.CJRCity;
import net.one97.paytm.common.entity.wallet.CJRState;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.wallet.newdesign.activity.CJRBankListActivity;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AJRConfirmIFSCActivity extends PaytmActivity implements PaytmCommonApiListener, View.OnClickListener {
    public EditText bBHqyf;
    public Button cOkM2;
    public EditText ca3iT;
    public TextView dNE3s;
    public Dialog fdmP9GD;
    public String gmzPK;
    public EditText i2VlO;
    public String njNibPNp;
    public ArrayList pz7TsV;
    public boolean sRtu3PUY;
    public String vo5p9AUA;
    public RelativeLayout vskcqLTQ;
    public boolean xINpNt2d;
    public TextView xnFvJEz;
    public String ytgMq = "listType";
    public String zYD7SXW6;
    public EditText zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AJRConfirmIFSCActivity.this.finish();
        }
    }

    private void hideProgressDialog() {
        try {
            Dialog dialog = this.fdmP9GD;
            if (dialog == null || !dialog.isShowing()) {
                return;
            }
            this.fdmP9GD.dismiss();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void initUI() {
        int iF4bPf = LNd998w.f4bPf(this) / 2;
        EditText editText = (EditText) findViewById(R.id.txt_select_bank);
        this.i2VlO = editText;
        editText.setOnClickListener(this);
        EditText editText2 = (EditText) findViewById(R.id.txt_select_state);
        this.zigsCJW = editText2;
        editText2.setOnClickListener(this);
        EditText editText3 = (EditText) findViewById(R.id.txt_select_city);
        this.ca3iT = editText3;
        editText3.setOnClickListener(this);
        EditText editText4 = (EditText) findViewById(R.id.txt_select_branch);
        this.bBHqyf = editText4;
        editText4.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.txt_error);
        this.xnFvJEz = textView;
        textView.setPadding(iF4bPf, iF4bPf, iF4bPf, iF4bPf);
        this.dNE3s = (TextView) findViewById(R.id.ifsc_value);
        this.vskcqLTQ = (RelativeLayout) findViewById(R.id.ifsc_layout);
        Button button = (Button) findViewById(R.id.btn_continue);
        this.cOkM2 = button;
        if (!this.sRtu3PUY) {
            ((RelativeLayout.LayoutParams) button.getLayoutParams()).setMargins(iF4bPf, iF4bPf, iF4bPf, iF4bPf);
        }
        this.cOkM2.setOnClickListener(this);
    }

    private void showProgressDialog() {
        try {
            if (this.fdmP9GD == null) {
                this.fdmP9GD = p454op.MY3jR.yxejkub(this);
            }
            Dialog dialog = this.fdmP9GD;
            if (dialog == null || dialog.isShowing()) {
                return;
            }
            this.fdmP9GD.show();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void wtGiK9b(NetworkCustomError networkCustomError) {
        try {
            hideProgressDialog();
            if (networkCustomError != null) {
                String message = networkCustomError.getMessage();
                if (TextUtils.isEmpty(message) || (!message.equalsIgnoreCase("410") && !message.equalsIgnoreCase("401"))) {
                    CJRError cJRErrorYxejkub = PGzD6265.yxejkub(this, networkCustomError);
                    if (cJRErrorYxejkub != null && !TextUtils.isEmpty(cJRErrorYxejkub.getTitle()) && !TextUtils.isEmpty(cJRErrorYxejkub.getMessage())) {
                        jac3rpKK(cJRErrorYxejkub.getMessage());
                        return;
                    } else if (message == null || !message.equalsIgnoreCase("parsing_error")) {
                        jac3rpKK(getResources().getString(R.string.network_error_message));
                        return;
                    } else {
                        jac3rpKK(PGzD6265.uTIfLNK0(this, networkCustomError.getUrl()).getMessage());
                        return;
                    }
                }
                UvR31Td.uTIfLNK0(this, networkCustomError, null, null, false);
            }
        } catch (Resources.NotFoundException e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        } catch (Exception e11) {
            if (Lx1jI.jAM6dcNA) {
                e11.getMessage();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(W7Cnq5.osx7Pl0E(context));
    }

    public final void c7YX1WU9(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CJRBranchDetails cJRBranchDetails = (CJRBranchDetails) it2.next();
                if (!TextUtils.isEmpty(cJRBranchDetails.getDisplayName())) {
                    arrayList2.add(cJRBranchDetails.getDisplayName());
                }
            }
            Intent intent = new Intent(this, (Class<?>) CJRBankListActivity.class);
            intent.putExtra("list", arrayList2);
            intent.putExtra("hint", getResources().getString(R.string.select_branch));
            intent.putExtra(this.ytgMq, 3);
            startActivityForResult(intent, 107);
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }

    public final void fdmP9GD() {
        if (TextUtils.isEmpty(this.njNibPNp)) {
            return;
        }
        if (!LNd998w.dhljW(this)) {
            p454op.MY3jR.myMyVU(this);
        } else {
            showProgressDialog();
            p364lq.MY3jR.ivfTYNl(this, this.njNibPNp, this);
        }
    }

    public final void gmzPK() {
        if (TextUtils.isEmpty(this.njNibPNp) || TextUtils.isEmpty(this.vo5p9AUA) || TextUtils.isEmpty(this.gmzPK)) {
            return;
        }
        if (!LNd998w.dhljW(this)) {
            p454op.MY3jR.myMyVU(this);
        } else {
            showProgressDialog();
            p364lq.MY3jR.eLbhX59K(this, this.njNibPNp, this.vo5p9AUA, this.gmzPK, this);
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        wtGiK9b(networkCustomError);
    }

    public final void jac3rpKK(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, RFQ3AA8.GTM_EVENT_WALLET_ERROR_IFSC);
            map.put(RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, str);
            net.one97.paytm.gtm.LNd998w.jwHWK(RFQ3AA8.GTM_EVENT_WALLET_ERROR, map, getApplicationContext());
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        this.xnFvJEz.setVisibility(0);
        this.xnFvJEz.setText(str);
    }

    public final void kbvYIwF() {
        this.xnFvJEz.setVisibility(8);
    }

    public void ldrPnFf5(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zYD7SXW6 = str;
        this.bBHqyf.setText(str);
        this.dNE3s.setText(z4RQA(str));
        this.vskcqLTQ.setVisibility(0);
        this.cOkM2.setVisibility(0);
        this.xINpNt2d = true;
    }

    public final void nhkrxQ(ArrayList arrayList) {
        try {
            Intent intent = new Intent(this, (Class<?>) CJRBankListActivity.class);
            intent.putExtra("list", arrayList);
            intent.putExtra("hint", getResources().getString(R.string.select_bank));
            intent.putExtra(this.ytgMq, 0);
            startActivityForResult(intent, 107);
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }

    public void nimiGA(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.njNibPNp = str;
        this.i2VlO.setText(str);
        qLTwSRg(true);
        ytgMq(false);
        sRtu3PUY(false);
        this.dNE3s.setText("");
        fdmP9GD();
    }

    public void njNibPNp(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.gmzPK = str;
        this.ca3iT.setText(str);
        sRtu3PUY(true);
        this.dNE3s.setText("");
        gmzPK();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        kbvYIwF();
        if (i11 == 107) {
            if (intent != null) {
                nimiGA(intent.getStringExtra("selectedName"));
            }
        } else if (i11 == 108) {
            if (intent != null) {
                xnFvJEz(intent.getStringExtra("selectedName"));
            }
        } else if (i11 == 109) {
            if (intent != null) {
                njNibPNp(intent.getStringExtra("selectedName"));
            }
        } else {
            if (i11 != 110 || intent == null) {
                return;
            }
            ldrPnFf5(intent.getStringExtra("selectedName"));
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        CJRBranch cJRBranch;
        hideProgressDialog();
        if (iJRPaytmDataModel instanceof CJRBank) {
            CJRBank cJRBank = (CJRBank) iJRPaytmDataModel;
            if (cJRBank == null || cJRBank.getResponse() == null || cJRBank.getResponse().getList() == null || cJRBank.getResponse().getList().size() <= 0) {
                return;
            }
            nhkrxQ(cJRBank.getResponse().getList());
            return;
        }
        if (iJRPaytmDataModel instanceof CJRState) {
            CJRState cJRState = (CJRState) iJRPaytmDataModel;
            if (cJRState == null || cJRState.getResponse() == null || cJRState.getResponse().getList() == null || cJRState.getResponse().getList().size() <= 0) {
                return;
            }
            tEbMphw(cJRState.getResponse().getList());
            return;
        }
        if (iJRPaytmDataModel instanceof CJRCity) {
            CJRCity cJRCity = (CJRCity) iJRPaytmDataModel;
            if (cJRCity == null || cJRCity.getResponse() == null || cJRCity.getResponse().getList() == null || cJRCity.getResponse().getList().size() <= 0) {
                return;
            }
            unpHX(cJRCity.getResponse().getList());
            return;
        }
        if (!(iJRPaytmDataModel instanceof CJRBranch) || (cJRBranch = (CJRBranch) iJRPaytmDataModel) == null || cJRBranch.getResponse() == null || cJRBranch.getResponse().getBankBranchList() == null || cJRBranch.getResponse().getBankBranchList().size() <= 0) {
            return;
        }
        ArrayList<CJRBranchDetails> bankBranchList = cJRBranch.getResponse().getBankBranchList();
        this.pz7TsV = bankBranchList;
        c7YX1WU9(bankBranchList);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_continue) {
            i2VlO();
            return;
        }
        switch (id2) {
            case R.id.txt_select_bank /* 2131372741 */:
                vo5p9AUA();
                break;
            case R.id.txt_select_branch /* 2131372742 */:
                gmzPK();
                break;
            case R.id.txt_select_city /* 2131372743 */:
                xINpNt2d();
                break;
            case R.id.txt_select_state /* 2131372744 */:
                fdmP9GD();
                break;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra(SFMiYa.SHOW_IFSC_NEW_DESIGN, false);
        this.sRtu3PUY = booleanExtra;
        if (booleanExtra) {
            setContentView(R.layout.activity_confirm_ifsc_new);
            getSupportActionBar().uTIfLNK0();
            findViewById(R.id.iv_back_button).setOnClickListener(new MY3jR());
        } else {
            setContentView(R.layout.activity_confirm_ifsc);
            getSupportActionBar().sMxPLer(true);
            getSupportActionBar().gA0EO(true);
            getSupportActionBar().z3luKc(R.drawable.no_home_icon);
            getSupportActionBar().fk0tr(R.drawable.no_home_icon);
            getSupportActionBar().eTQUrp(2.0f);
            getSupportActionBar().oyaOvpOs(new ColorDrawable(-1));
            getSupportActionBar().f4bPf(getResources().getString(R.string.get_ifsc_code));
        }
        initUI();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public final void qLTwSRg(boolean z10) {
        this.vo5p9AUA = null;
        this.zigsCJW.setEnabled(z10);
    }

    public final void sRtu3PUY(boolean z10) {
        ArrayList arrayList = this.pz7TsV;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.pz7TsV = null;
        this.bBHqyf.setEnabled(z10);
    }

    public final void tEbMphw(ArrayList arrayList) {
        try {
            Intent intent = new Intent(this, (Class<?>) CJRBankListActivity.class);
            intent.putExtra("list", arrayList);
            intent.putExtra("hint", getResources().getString(R.string.select_state));
            intent.putExtra(this.ytgMq, 1);
            startActivityForResult(intent, 107);
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }

    public final void unpHX(ArrayList arrayList) {
        try {
            Intent intent = new Intent(this, (Class<?>) CJRBankListActivity.class);
            intent.putExtra("list", arrayList);
            intent.putExtra("hint", getResources().getString(R.string.select_city));
            intent.putExtra(this.ytgMq, 2);
            startActivityForResult(intent, 107);
        } catch (IllegalStateException e10) {
            e10.getMessage();
        }
    }

    public final void vo5p9AUA() {
        if (!LNd998w.dhljW(this)) {
            p454op.MY3jR.myMyVU(this);
        } else {
            showProgressDialog();
            p364lq.MY3jR.aXYSYCVY(this, this);
        }
    }

    public final void xINpNt2d() {
        if (TextUtils.isEmpty(this.njNibPNp) || TextUtils.isEmpty(this.vo5p9AUA)) {
            return;
        }
        if (!LNd998w.dhljW(this)) {
            p454op.MY3jR.myMyVU(this);
        } else {
            showProgressDialog();
            p364lq.MY3jR.zDWsfFRp(this, this.njNibPNp, this.vo5p9AUA, this);
        }
    }

    public void xnFvJEz(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.vo5p9AUA = str;
        this.zigsCJW.setText(str);
        ytgMq(true);
        sRtu3PUY(false);
        this.dNE3s.setText("");
        xINpNt2d();
    }

    public final void ytgMq(boolean z10) {
        this.gmzPK = null;
        this.ca3iT.setEnabled(z10);
    }

    public final String z4RQA(String str) {
        ArrayList<CJRBranchDetails> arrayList = this.pz7TsV;
        if (arrayList == null) {
            return "";
        }
        for (CJRBranchDetails cJRBranchDetails : arrayList) {
            if (cJRBranchDetails.getDisplayName() != null && cJRBranchDetails.getDisplayName().equalsIgnoreCase(str)) {
                return cJRBranchDetails.getIfscCode();
            }
        }
        return "";
    }

    public final void i2VlO() {
        String string = this.dNE3s.getText().toString();
        if (TextUtils.isEmpty(string)) {
            jac3rpKK(getResources().getString(R.string.enter_valid_ifsc));
            return;
        }
        if (!this.xINpNt2d) {
            jac3rpKK(getResources().getString(R.string.verify_ifsc));
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("new_wallet_screen_type", "money_transfer");
            map.put("new_wallet_bank_ifsc_code", string);
            net.one97.paytm.gtm.LNd998w.jwHWK(meAnPBps.ZRzEYH, map, this);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
        Intent intent = new Intent();
        intent.putExtra("intent_extra_ifsc_code", string);
        intent.putExtra("intent_extra_bank_name", this.njNibPNp);
        intent.putExtra(SFMiYa.INTENT_EXTRA_BANK_BRANCH, this.zYD7SXW6);
        setResult(-1, intent);
        finish();
    }
}
