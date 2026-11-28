package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PgChangeUrlActivity extends ThemedPaytmActivity {
    private ArrayList<String> urlList = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    public class UrlListAdapter extends RecyclerView.GU39Hcg {
        private View.OnClickListener clickListener;
        private Context mContext;
        private ArrayList<String> mUrlList;

        /* JADX INFO: compiled from: Obfuscated */
        public class ViewHolder extends RecyclerView.GMtmhHQ {
            private View.OnClickListener clickListener;
            private TextView title;

            public ViewHolder(View view, View.OnClickListener onClickListener) {
                super(view);
                this.title = (TextView) view.findViewById(R.id.tv_name);
                this.clickListener = onClickListener;
                view.setOnClickListener(onClickListener);
            }
        }

        public UrlListAdapter(ArrayList<String> arrayList, Context context, View.OnClickListener onClickListener) {
            this.mContext = context;
            this.mUrlList = arrayList;
            this.clickListener = onClickListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.mUrlList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(ViewHolder viewHolder, int i10) {
            String str = this.mUrlList.get(i10);
            viewHolder.title.setText(str);
            viewHolder.itemView.setTag(str);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new ViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.single_tv_item, viewGroup, false), this.clickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(EditText editText, View view) {
        String string = editText.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        NativeSdkGtmLoader.setCustomUrl(string);
        saveSelectedUrl(string);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveSelectedUrl(String str) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this).edit();
        editorEdit.putString("debug_url", str);
        editorEdit.commit();
    }

    private void setUpView() {
        UrlListAdapter urlListAdapter = new UrlListAdapter(this.urlList, this, new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.PgChangeUrlActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str = (String) view.getTag();
                SDKUtility.setPgServer(str);
                PgChangeUrlActivity.this.saveSelectedUrl(str);
                PgChangeUrlActivity.this.finish();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.url_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(urlListAdapter);
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_change_base_url);
        final EditText editText = (EditText) findViewById(R.id.baseUrl);
        Button button = (Button) findViewById(R.id.setCustomBtn);
        createUrlList();
        setUpView();
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreate$0(editText, view);
            }
        });
    }

    private void createUrlList() {
        this.urlList.add("https://pgp-staging.paytm.in/theia");
        this.urlList.add("https://pgp-qa4.paytm.in/theia");
        this.urlList.add("https://pgp-qa5.paytm.in/theia");
        this.urlList.add("https://pgp-qa6.paytm.in/theia");
        this.urlList.add("https://pgp-qa7.paytm.in/theia");
        this.urlList.add("https://pgp-qa8.paytm.in/theia");
        this.urlList.add("https://pgp-qa9.paytm.in/theia");
        this.urlList.add("https://pgp-qa11.paytm.in/theia");
        this.urlList.add("https://pgp-qa12.paytm.in/theia");
        this.urlList.add("https://pgp-qa14.paytm.in/theia");
        this.urlList.add("https://pgp-ite.paytm.in/theia");
        this.urlList.add("https://pgp-hotfix.paytm.in/theia");
        this.urlList.add("https://pgp-devdi.paytm.in/theia");
        this.urlList.add("https://securegw-preprod.paytm.in/theia");
        this.urlList.add("https://paytm.business/link/onlinePayment");
        this.urlList.add(lLImZ.NvdVeSbZa);
        this.urlList.add("https://secure.paytmpayments.com/theia");
        this.urlList.add("https://dev2.paytm.in/theia");
        this.urlList.add("https://securegw.paytm.in/theia");
        this.urlList.add("https://securegw-online.paytm.in/theia");
    }
}
