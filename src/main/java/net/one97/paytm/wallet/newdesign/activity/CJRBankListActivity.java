package net.one97.paytm.wallet.newdesign.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import p497q7.Lx1jI;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CJRBankListActivity extends PaytmActivity implements AdapterView.OnItemClickListener {
    public p271iq.MY3jR gmzPK;
    public ArrayList njNibPNp;
    public EditText vo5p9AUA;
    public int xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CJRBankListActivity.this.finish();
        }
    }

    private void hideKeyboard() {
        try {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.vo5p9AUA.getWindowToken(), 0);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    private void initViews() {
        findViewById(R.id.iv_back_button).setOnClickListener(new MY3jR());
        EditText editText = (EditText) findViewById(R.id.edit_search);
        this.vo5p9AUA = editText;
        editText.addTextChangedListener(new AAnYcst());
        ArrayList arrayList = this.njNibPNp;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ListView listView = (ListView) findViewById(R.id.list_banks);
        p271iq.MY3jR mY3jR = new p271iq.MY3jR(this, this.njNibPNp);
        this.gmzPK = mY3jR;
        listView.setAdapter((ListAdapter) mY3jR);
        listView.setOnItemClickListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(W7Cnq5.osx7Pl0E(context));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_bank_list_new);
        this.njNibPNp = (ArrayList) getIntent().getSerializableExtra("list");
        this.zYD7SXW6 = getIntent().getStringExtra("hint");
        this.xINpNt2d = getIntent().getIntExtra("listType", -1);
        getSupportActionBar().uTIfLNK0();
        ((TextView) findViewById(R.id.toolbar_title)).setText(this.zYD7SXW6);
        initViews();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        p271iq.MY3jR mY3jR = this.gmzPK;
        if (mY3jR != null) {
            String item = mY3jR.getItem(i10);
            Intent intent = new Intent();
            intent.putExtra("selectedName", item);
            int i11 = this.xINpNt2d;
            if (i11 == 0) {
                setResult(107, intent);
            } else if (i11 == 1) {
                setResult(108, intent);
            } else if (i11 == 2) {
                setResult(109, intent);
            } else if (i11 == 3) {
                setResult(110, intent);
            }
            hideKeyboard();
            finish();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (CJRBankListActivity.this.gmzPK != null) {
                CJRBankListActivity.this.gmzPK.getFilter().filter(charSequence);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
