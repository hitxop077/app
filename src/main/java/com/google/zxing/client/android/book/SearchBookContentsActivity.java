package com.google.zxing.client.android.book;

import S0.AXWzg4r;
import S0.JQAVH;
import S0.O5Z56VT6;
import S0.SFMiYa;
import S0.XR9Xco;
import T0.LNd998w;
import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SearchBookContentsActivity extends Activity {
    public static final String dNE3s = "SearchBookContentsActivity";
    public AsyncTask fdmP9GD;
    public View gmzPK;
    public String njNibPNp;
    public EditText vo5p9AUA;
    public TextView xINpNt2d;
    public ListView zYD7SXW6;
    public static final Pattern i2VlO = Pattern.compile("\\<.*?\\>");
    public static final Pattern zigsCJW = Pattern.compile("&lt;");
    public static final Pattern ca3iT = Pattern.compile("&gt;");
    public static final Pattern bBHqyf = Pattern.compile("&#39;");
    public static final Pattern xnFvJEz = Pattern.compile("&quot;");
    public final View.OnClickListener vskcqLTQ = new MY3jR();
    public final View.OnKeyListener pz7TsV = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnKeyListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (i10 != 66 || keyEvent.getAction() != 0) {
                return false;
            }
            SearchBookContentsActivity.this.uTIfLNK0();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchBookContentsActivity.this.uTIfLNK0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends AsyncTask {
        public final void aXYSYCVY(JSONObject jSONObject) {
            try {
                int i10 = jSONObject.getInt("number_of_results");
                SearchBookContentsActivity.this.xINpNt2d.setText(SearchBookContentsActivity.this.getString(XR9Xco.msg_sbc_results) + " : " + i10);
                if (i10 <= 0) {
                    if (SDKConstants.FALSE.equals(jSONObject.optString("searchable"))) {
                        SearchBookContentsActivity.this.xINpNt2d.setText(XR9Xco.msg_sbc_book_not_searchable);
                    }
                    SearchBookContentsActivity.this.zYD7SXW6.setAdapter((ListAdapter) null);
                    return;
                }
                JSONArray jSONArray = jSONObject.getJSONArray("search_results");
                LNd998w.osx7Pl0E(SearchBookContentsActivity.this.vo5p9AUA.getText().toString());
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    arrayList.add(zDWsfFRp(jSONArray.getJSONObject(i11)));
                }
                SearchBookContentsActivity.this.zYD7SXW6.setOnItemClickListener(new T0.MY3jR(SearchBookContentsActivity.this, arrayList));
                SearchBookContentsActivity.this.zYD7SXW6.setAdapter((ListAdapter) new T0.RFQ3AA8(SearchBookContentsActivity.this, arrayList));
            } catch (JSONException unused) {
                String unused2 = SearchBookContentsActivity.dNE3s;
                SearchBookContentsActivity.this.zYD7SXW6.setAdapter((ListAdapter) null);
                SearchBookContentsActivity.this.xINpNt2d.setText(XR9Xco.msg_sbc_failed);
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(JSONObject jSONObject) {
            if (jSONObject == null) {
                SearchBookContentsActivity.this.xINpNt2d.setText(XR9Xco.msg_sbc_failed);
            } else {
                aXYSYCVY(jSONObject);
            }
            SearchBookContentsActivity.this.vo5p9AUA.setEnabled(true);
            SearchBookContentsActivity.this.vo5p9AUA.selectAll();
            SearchBookContentsActivity.this.gmzPK.setEnabled(true);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public JSONObject doInBackground(String... strArr) {
            String str;
            try {
                String str2 = strArr[0];
                String str3 = strArr[1];
                if (SFMiYa.dUI84(str3)) {
                    str = "http://www.google.com/books?id=" + str3.substring(str3.indexOf(61) + 1) + "&jscmd=SearchWithinVolume2&q=" + str2;
                } else {
                    str = "http://www.google.com/books?vid=isbn" + str3 + "&jscmd=SearchWithinVolume2&q=" + str2;
                }
                return new JSONObject(JQAVH.aXYSYCVY(str, JQAVH.AAnYcst.JSON).toString());
            } catch (IOException unused) {
                String unused2 = SearchBookContentsActivity.dNE3s;
                return null;
            } catch (JSONException unused3) {
                String unused4 = SearchBookContentsActivity.dNE3s;
                return null;
            }
        }

        public final LNd998w zDWsfFRp(JSONObject jSONObject) {
            String str;
            String strReplaceAll;
            boolean z10 = false;
            try {
                String string = jSONObject.getString("page_id");
                String strOptString = jSONObject.optString("page_number");
                String strOptString2 = jSONObject.optString("snippet_text");
                if (strOptString == null || strOptString.isEmpty()) {
                    str = "";
                } else {
                    str = SearchBookContentsActivity.this.getString(XR9Xco.msg_sbc_page) + ' ' + strOptString;
                }
                if (strOptString2 != null && !strOptString2.isEmpty()) {
                    z10 = true;
                }
                if (z10) {
                    strReplaceAll = SearchBookContentsActivity.xnFvJEz.matcher(SearchBookContentsActivity.bBHqyf.matcher(SearchBookContentsActivity.ca3iT.matcher(SearchBookContentsActivity.zigsCJW.matcher(SearchBookContentsActivity.i2VlO.matcher(strOptString2).replaceAll("")).replaceAll("<")).replaceAll(">")).replaceAll("'")).replaceAll("\"");
                } else {
                    strReplaceAll = '(' + SearchBookContentsActivity.this.getString(XR9Xco.msg_sbc_snippet_unavailable) + ')';
                }
                return new LNd998w(string, str, strReplaceAll, z10);
            } catch (JSONException unused) {
                String unused2 = SearchBookContentsActivity.dNE3s;
                return new LNd998w(SearchBookContentsActivity.this.getString(XR9Xco.msg_sbc_no_page_returned), "", "", false);
            }
        }

        public RFQ3AA8() {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CookieSyncManager.createInstance(this);
        CookieManager.getInstance().removeExpiredCookie();
        Intent intent = getIntent();
        if (intent == null || !intent.getAction().equals("com.google.zxing.client.android.SEARCH_BOOK_CONTENTS")) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("ISBN");
        this.njNibPNp = stringExtra;
        if (SFMiYa.dUI84(stringExtra)) {
            setTitle(getString(XR9Xco.sbc_name));
        } else {
            setTitle(getString(XR9Xco.sbc_name) + ": ISBN " + this.njNibPNp);
        }
        setContentView(AXWzg4r.search_book_contents);
        this.vo5p9AUA = (EditText) findViewById(O5Z56VT6.query_text_view);
        String stringExtra2 = intent.getStringExtra("QUERY");
        if (stringExtra2 != null && !stringExtra2.isEmpty()) {
            this.vo5p9AUA.setText(stringExtra2);
        }
        this.vo5p9AUA.setOnKeyListener(this.pz7TsV);
        View viewFindViewById = findViewById(O5Z56VT6.query_button);
        this.gmzPK = viewFindViewById;
        viewFindViewById.setOnClickListener(this.vskcqLTQ);
        this.zYD7SXW6 = (ListView) findViewById(O5Z56VT6.result_list_view);
        TextView textView = (TextView) LayoutInflater.from(this).inflate(AXWzg4r.search_book_contents_header, (ViewGroup) this.zYD7SXW6, false);
        this.xINpNt2d = textView;
        this.zYD7SXW6.addHeaderView(textView);
    }

    @Override // android.app.Activity
    public void onPause() {
        AsyncTask asyncTask = this.fdmP9GD;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.fdmP9GD = null;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.vo5p9AUA.selectAll();
    }

    public String q1ORKN() {
        return this.njNibPNp;
    }

    public final void uTIfLNK0() {
        String string = this.vo5p9AUA.getText().toString();
        if (string == null || string.isEmpty()) {
            return;
        }
        AsyncTask asyncTask = this.fdmP9GD;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.fdmP9GD = rfq3aa8;
        rfq3aa8.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, string, this.njNibPNp);
        this.xINpNt2d.setText(XR9Xco.msg_sbc_searching_book);
        this.zYD7SXW6.setAdapter((ListAdapter) null);
        this.vo5p9AUA.setEnabled(false);
        this.gmzPK.setEnabled(false);
    }
}
