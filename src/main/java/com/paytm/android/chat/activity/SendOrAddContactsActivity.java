package com.paytm.android.chat.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.base.BaseActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class SendOrAddContactsActivity extends BaseActivity {
    public p217h2.BgOcqi dNE3s;
    public boolean fdmP9GD = false;
    public p156f2.IMpOqqn gmzPK;
    public M2.XbU7b i2VlO;
    public Gson pz7TsV;
    public boolean vskcqLTQ;
    public List xINpNt2d;
    public List zYD7SXW6;
    public com.paytm.android.chat.managers.syncing.MY3jR zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements f2.IMpOqqn.N1vNRFSd {
        public AAnYcst() {
        }

        @Override // f2.IMpOqqn.N1vNRFSd
        public void eszJ2B0a(int i10, String str) {
            ((p217h2.QLaNltKD) SendOrAddContactsActivity.this.zYD7SXW6.get(i10)).getSendContactBean().setContactPhone(str);
            SendOrAddContactsActivity.this.fdmP9GD = true;
            boolean z10 = false;
            for (int i11 = 0; i11 < SendOrAddContactsActivity.this.zYD7SXW6.size(); i11++) {
                if (((p217h2.QLaNltKD) SendOrAddContactsActivity.this.zYD7SXW6.get(i11)).getSendContactBean().getContactPhone() != null && !"".equals(((p217h2.QLaNltKD) SendOrAddContactsActivity.this.zYD7SXW6.get(i11)).getSendContactBean().getContactPhone())) {
                    z10 = true;
                }
            }
            if (!z10) {
                SendOrAddContactsActivity.this.i2VlO.gmzPK.setVisibility(8);
            } else {
                SendOrAddContactsActivity.this.i2VlO.gmzPK.setVisibility(0);
                SendOrAddContactsActivity.this.i2VlO.zYD7SXW6.setPadding(0, 0, 0, com.paytm.android.chat.utils.O5Z56VT6.eszJ2B0a(70.0f));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements f2.IMpOqqn.LNd998w {
        public LNd998w() {
        }

        @Override // f2.IMpOqqn.LNd998w
        public void eszJ2B0a(p217h2.BgOcqi bgOcqi) {
            SendOrAddContactsActivity.this.dNE3s = bgOcqi;
            SendOrAddContactsActivity.this.ytgMq(bgOcqi.getContactName(), bgOcqi.getContactPhone().split(","));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SendOrAddContactsActivity.this.finish();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a()) {
                if (SendOrAddContactsActivity.this.fdmP9GD) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < SendOrAddContactsActivity.this.zYD7SXW6.size(); i10++) {
                        if (((p217h2.QLaNltKD) SendOrAddContactsActivity.this.zYD7SXW6.get(i10)).getSendContactBean().getContactPhone() != null && !"".equals(((p217h2.QLaNltKD) SendOrAddContactsActivity.this.zYD7SXW6.get(i10)).getSendContactBean().getContactPhone())) {
                            arrayList.add((p217h2.QLaNltKD) SendOrAddContactsActivity.this.zYD7SXW6.get(i10));
                        }
                    }
                    String json = SendOrAddContactsActivity.this.pz7TsV.toJson(arrayList);
                    Intent intent = new Intent();
                    intent.putExtra("SELECTED_CONTACTS", json);
                    SendOrAddContactsActivity.this.setResult(-1, intent);
                    SendOrAddContactsActivity.this.finish();
                    return;
                }
                SendOrAddContactsActivity.this.xINpNt2d = new ArrayList();
                SendOrAddContactsActivity.this.xINpNt2d.addAll(SendOrAddContactsActivity.this.zYD7SXW6);
                for (int i11 = 0; i11 < SendOrAddContactsActivity.this.xINpNt2d.size(); i11++) {
                    String[] strArrSplit = ((p217h2.QLaNltKD) SendOrAddContactsActivity.this.xINpNt2d.get(i11)).getSendContactBean().getContactPhone().split(",");
                    if (strArrSplit.length > 0) {
                        ((p217h2.QLaNltKD) SendOrAddContactsActivity.this.xINpNt2d.get(i11)).getSendContactBean().setContactPhone(strArrSplit[0]);
                    }
                }
                String json2 = SendOrAddContactsActivity.this.pz7TsV.toJson(SendOrAddContactsActivity.this.xINpNt2d);
                Intent intent2 = new Intent();
                intent2.putExtra("SELECTED_CONTACTS", json2);
                SendOrAddContactsActivity.this.setResult(-1, intent2);
                SendOrAddContactsActivity.this.finish();
            }
        }
    }

    private void c7YX1WU9() {
        if (this.vskcqLTQ) {
            this.i2VlO.xINpNt2d.setTitle(getResources().getString(com.paytm.android.chat.LksRT6.chat_module_view_contacts));
        } else {
            this.i2VlO.xINpNt2d.setTitle(getResources().getString(com.paytm.android.chat.LksRT6.chat_module_send_contacts));
        }
        this.i2VlO.xINpNt2d.setNavigationOnClickListener(new MY3jR());
        this.i2VlO.zYD7SXW6.setLayoutManager(new LinearLayoutManager(this));
        if (this.vskcqLTQ) {
            this.i2VlO.gmzPK.setVisibility(8);
        } else {
            this.i2VlO.gmzPK.setVisibility(0);
            this.i2VlO.zYD7SXW6.setPadding(0, 0, 0, com.paytm.android.chat.utils.O5Z56VT6.eszJ2B0a(70.0f));
        }
    }

    private void nhkrxQ() {
        this.gmzPK.uTIfLNK0(new AAnYcst());
        this.i2VlO.gmzPK.setOnClickListener(new RFQ3AA8());
        this.gmzPK.q1ORKN(new LNd998w());
    }

    private void qLTwSRg() {
        p156f2.IMpOqqn iMpOqqn = this.gmzPK;
        if (iMpOqqn != null) {
            iMpOqqn.notifyDataSetChanged();
            return;
        }
        p156f2.IMpOqqn iMpOqqn2 = new p156f2.IMpOqqn(this, this.zYD7SXW6);
        this.gmzPK = iMpOqqn2;
        this.i2VlO.zYD7SXW6.setAdapter(iMpOqqn2);
        this.gmzPK.qLLw0g(this.vskcqLTQ);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public net.one97.paytm.utils.XaeRKn getSystemBarInsetMode() {
        return net.one97.paytm.utils.XaeRKn.NAVIGATION_BAR;
    }

    @Override // com.paytm.android.chat.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        M2.XbU7b xbU7bELbhX59K = M2.XbU7b.eLbhX59K(getLayoutInflater());
        this.i2VlO = xbU7bELbhX59K;
        setContentView(xbU7bELbhX59K.getRoot());
        N2.MY3jR.eszJ2B0a().aXYSYCVY(this);
        z4RQA(this.zigsCJW);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("SELECTED_CONTACTS");
        this.vskcqLTQ = intent.getBooleanExtra("IS_ADD", false);
        this.pz7TsV = new Gson();
        this.zYD7SXW6 = (List) this.pz7TsV.fromJson(stringExtra, new TypeToken<List<p217h2.QLaNltKD>>() { // from class: com.paytm.android.chat.activity.SendOrAddContactsActivity.1
        }.getType());
        c7YX1WU9();
        qLTwSRg();
        nhkrxQ();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == 2001) {
            ytgMq(this.dNE3s.getContactName(), this.dNE3s.getContactPhone().split(","));
        }
    }

    public void ytgMq(String str, String[] strArr) {
        Intent intent = new Intent("android.intent.action.INSERT", Uri.withAppendedPath(Uri.parse("content://com.android.contacts"), "contacts"));
        intent.setType("vnd.android.cursor.dir/person");
        intent.setType("vnd.android.cursor.dir/contact");
        intent.setType("vnd.android.cursor.dir/raw_contact");
        intent.putExtra("name", str);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (i10 == 0) {
                intent.putExtra(p524r4.HicDZW.KEY_PHONE, strArr[i10]);
            } else if (i10 == 1) {
                intent.putExtra("secondary_phone", strArr[i10]);
            } else {
                intent.putExtra("tertiary_phone", strArr[i10]);
            }
        }
        startActivity(intent);
    }
}
