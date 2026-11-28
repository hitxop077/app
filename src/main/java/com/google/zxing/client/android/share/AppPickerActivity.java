package com.google.zxing.client.android.share;

import android.app.ListActivity;
import android.content.Intent;
import android.os.AsyncTask;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import p005a1.MY3jR;
import p005a1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AppPickerActivity extends ListActivity {
    public AsyncTask njNibPNp;

    @Override // android.app.ListActivity
    public void onListItemClick(ListView listView, View view, int i10, long j10) {
        ListAdapter listAdapter = getListAdapter();
        if (i10 < 0 || i10 >= listAdapter.getCount()) {
            setResult(0);
        } else {
            String strDUI84 = ((MY3jR) listAdapter.getItem(i10)).dUI84();
            Intent intent = new Intent();
            intent.addFlags(524288);
            intent.putExtra("url", "market://details?id=" + strDUI84);
            setResult(-1, intent);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onPause() {
        AsyncTask asyncTask = this.njNibPNp;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.njNibPNp = null;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this);
        this.njNibPNp = rfq3aa8;
        rfq3aa8.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }
}
