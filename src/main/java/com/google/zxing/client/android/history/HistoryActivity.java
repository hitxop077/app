package com.google.zxing.client.android.history;

import S0.JmXmcSi;
import S0.O5Z56VT6;
import S0.XR9Xco;
import Y0.AAnYcst;
import Y0.LNd998w;
import Y0.RFQ3AA8;
import android.app.AlertDialog;
import android.app.ListActivity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import com.google.zxing.client.android.CaptureActivity;
import java.util.Iterator;
import java.util.List;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HistoryActivity extends ListActivity {
    public CharSequence gmzPK;
    public LNd998w njNibPNp;
    public ArrayAdapter vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements DialogInterface.OnClickListener {
        public MY3jR() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) throws Throwable {
            HistoryActivity.this.njNibPNp.ivfTYNl();
            dialogInterface.dismiss();
            HistoryActivity.this.finish();
        }
    }

    public final void aXYSYCVY() throws Throwable {
        List listZDWsfFRp = this.njNibPNp.zDWsfFRp();
        this.vo5p9AUA.clear();
        Iterator it2 = listZDWsfFRp.iterator();
        while (it2.hasNext()) {
            this.vo5p9AUA.add((AAnYcst) it2.next());
        }
        setTitle(((Object) this.gmzPK) + " (" + this.vo5p9AUA.getCount() + ')');
        if (this.vo5p9AUA.isEmpty()) {
            this.vo5p9AUA.add(new AAnYcst(null, null, null));
        }
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) throws Throwable {
        this.njNibPNp.dUI84(menuItem.getItemId());
        aXYSYCVY();
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp = new LNd998w(this);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this);
        this.vo5p9AUA = rfq3aa8;
        setListAdapter(rfq3aa8);
        registerForContextMenu(getListView());
        this.gmzPK = getTitle();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int i10 = ((AdapterView.AdapterContextMenuInfo) contextMenuInfo).position;
        if (i10 >= this.vo5p9AUA.getCount() || ((AAnYcst) this.vo5p9AUA.getItem(i10)).aXYSYCVY() != null) {
            contextMenu.add(0, i10, i10, XR9Xco.history_clear_one_history_text);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.njNibPNp.rjljd6i()) {
            getMenuInflater().inflate(JmXmcSi.history, menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.ListActivity
    public void onListItemClick(ListView listView, View view, int i10, long j10) {
        if (((AAnYcst) this.vo5p9AUA.getItem(i10)).aXYSYCVY() != null) {
            Intent intent = new Intent(this, (Class<?>) CaptureActivity.class);
            intent.putExtra("ITEM_NUMBER", i10);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) throws Throwable {
        if (menuItem.getItemId() == O5Z56VT6.menu_history_send) {
            Uri uriQLLw0g = LNd998w.qLLw0g(this.njNibPNp.aXYSYCVY().toString());
            if (uriQLLw0g == null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage(XR9Xco.msg_unmount_usb);
                builder.setPositiveButton(XR9Xco.button_ok, (DialogInterface.OnClickListener) null);
                builder.show();
            } else {
                Intent intent = new Intent("android.intent.action.SEND", Uri.parse(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT));
                intent.addFlags(524288);
                String string = getResources().getString(XR9Xco.history_email_title);
                intent.putExtra("android.intent.extra.SUBJECT", string);
                intent.putExtra("android.intent.extra.TEXT", string);
                intent.putExtra("android.intent.extra.STREAM", uriQLLw0g);
                intent.setType("text/csv");
                try {
                    startActivity(intent);
                } catch (ActivityNotFoundException e10) {
                    e10.toString();
                }
            }
        } else {
            if (menuItem.getItemId() != O5Z56VT6.menu_history_clear_text) {
                return super.onOptionsItemSelected(menuItem);
            }
            AlertDialog.Builder builder2 = new AlertDialog.Builder(this);
            builder2.setMessage(XR9Xco.msg_sure);
            builder2.setCancelable(true);
            builder2.setPositiveButton(XR9Xco.button_ok, new MY3jR());
            builder2.setNegativeButton(XR9Xco.button_cancel, (DialogInterface.OnClickListener) null);
            builder2.show();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        aXYSYCVY();
    }
}
