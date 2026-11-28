package com.google.zxing.client.android.share;

import android.app.ListActivity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ListView;
import p005a1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BookmarkPickerActivity extends ListActivity {
    public Cursor njNibPNp;
    public static final Uri vo5p9AUA = Uri.parse("content://browser/bookmarks");
    public static final String[] gmzPK = {"title", "url"};

    @Override // android.app.ListActivity
    public void onListItemClick(ListView listView, View view, int i10, long j10) {
        if (this.njNibPNp.isClosed() || !this.njNibPNp.moveToPosition(i10)) {
            setResult(0);
        } else {
            Intent intent = new Intent();
            intent.addFlags(524288);
            intent.putExtra("title", this.njNibPNp.getString(0));
            intent.putExtra("url", this.njNibPNp.getString(1));
            setResult(-1, intent);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onPause() {
        Cursor cursor = this.njNibPNp;
        if (cursor != null) {
            cursor.close();
            this.njNibPNp = null;
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Cursor cursorQuery = getContentResolver().query(vo5p9AUA, gmzPK, "bookmark = 1 AND url IS NOT NULL", null, null);
        this.njNibPNp = cursorQuery;
        if (cursorQuery == null) {
            finish();
        } else {
            setListAdapter(new AAnYcst(this, this.njNibPNp));
        }
    }
}
