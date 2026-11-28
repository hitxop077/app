package com.google.zxing.client.android.share;

import S0.AXWzg4r;
import S0.O5Z56VT6;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ShareActivity extends Activity {
    public View njNibPNp;
    public final View.OnClickListener vo5p9AUA = new MY3jR();
    public final View.OnClickListener gmzPK = new AAnYcst();
    public final View.OnClickListener zYD7SXW6 = new RFQ3AA8();
    public final View.OnClickListener xINpNt2d = new LNd998w();
    public final View.OnKeyListener fdmP9GD = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.addFlags(524288);
            intent.setClassName(ShareActivity.this, BookmarkPickerActivity.class.getName());
            ShareActivity.this.startActivityForResult(intent, 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnClickListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CharSequence charSequenceAXYSYCVY = W0.MY3jR.aXYSYCVY(ShareActivity.this);
            if (charSequenceAXYSYCVY != null) {
                ShareActivity.this.aXYSYCVY(charSequenceAXYSYCVY.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.intent.action.PICK", ContactsContract.Contacts.CONTENT_URI);
            intent.addFlags(524288);
            ShareActivity.this.startActivityForResult(intent, 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnKeyListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (i10 != 66 || keyEvent.getAction() != 0) {
                return false;
            }
            String string = ((TextView) view).getText().toString();
            if (string == null || string.isEmpty()) {
                return true;
            }
            ShareActivity.this.aXYSYCVY(string);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.addFlags(524288);
            intent.setClassName(ShareActivity.this, AppPickerActivity.class.getName());
            ShareActivity.this.startActivityForResult(intent, 2);
        }
    }

    public static String eLbhX59K(String str) {
        if (str.indexOf(10) >= 0) {
            str = str.replace("\n", " ");
        }
        return str.indexOf(13) >= 0 ? str.replace("\r", " ") : str;
    }

    public final void aXYSYCVY(String str) {
        Intent intent = new Intent("com.google.zxing.client.android.ENCODE");
        intent.addFlags(524288);
        intent.putExtra("ENCODE_TYPE", "TEXT_TYPE");
        intent.putExtra("ENCODE_DATA", str);
        intent.putExtra("ENCODE_FORMAT", com.google.zxing.MY3jR.QR_CODE.toString());
        startActivity(intent);
    }

    public final void ivfTYNl(String str) {
        if (str == null) {
            return;
        }
        Intent intent = new Intent("com.google.zxing.client.android.ENCODE");
        intent.addFlags(524288);
        intent.putExtra("ENCODE_TYPE", "TEXT_TYPE");
        intent.putExtra("ENCODE_DATA", str);
        intent.putExtra("ENCODE_FORMAT", com.google.zxing.MY3jR.QR_CODE.toString());
        startActivity(intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i11 == -1) {
            if (i10 != 0) {
                if (i10 == 1) {
                    zDWsfFRp(intent.getData());
                    return;
                } else if (i10 != 2) {
                    return;
                }
            }
            ivfTYNl(intent.getStringExtra("url"));
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AXWzg4r.share);
        findViewById(O5Z56VT6.share_contact_button).setOnClickListener(this.vo5p9AUA);
        findViewById(O5Z56VT6.share_bookmark_button).setOnClickListener(this.gmzPK);
        findViewById(O5Z56VT6.share_app_button).setOnClickListener(this.zYD7SXW6);
        View viewFindViewById = findViewById(O5Z56VT6.share_clipboard_button);
        this.njNibPNp = viewFindViewById;
        viewFindViewById.setOnClickListener(this.xINpNt2d);
        findViewById(O5Z56VT6.share_text_view).setOnKeyListener(this.fdmP9GD);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.njNibPNp.setEnabled(W0.MY3jR.eLbhX59K(this));
    }

    public final void zDWsfFRp(Uri uri) {
        String string;
        Objects.toString(uri);
        if (uri == null) {
            return;
        }
        ContentResolver contentResolver = getContentResolver();
        try {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                int i10 = 0;
                boolean z10 = cursorQuery.getInt(cursorQuery.getColumnIndex("has_phone_number")) > 0;
                cursorQuery.close();
                Bundle bundle = new Bundle();
                if (string3 != null && !string3.isEmpty()) {
                    bundle.putString("name", eLbhX59K(string3));
                }
                if (z10) {
                    Cursor cursorQuery2 = contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id=" + string2, null, null);
                    if (cursorQuery2 != null) {
                        try {
                            int columnIndex = cursorQuery2.getColumnIndex("data1");
                            int columnIndex2 = cursorQuery2.getColumnIndex("data2");
                            int i11 = 0;
                            while (cursorQuery2.moveToNext()) {
                                String[] strArr = S0.LNd998w.eszJ2B0a;
                                if (i11 < strArr.length) {
                                    String string4 = cursorQuery2.getString(columnIndex);
                                    if (string4 != null && !string4.isEmpty()) {
                                        bundle.putString(strArr[i11], eLbhX59K(string4));
                                    }
                                    bundle.putInt(S0.LNd998w.aXYSYCVY[i11], cursorQuery2.getInt(columnIndex2));
                                    i11++;
                                }
                            }
                        } finally {
                            cursorQuery2.close();
                        }
                    }
                }
                Cursor cursorQuery3 = contentResolver.query(ContactsContract.CommonDataKinds.StructuredPostal.CONTENT_URI, null, "contact_id=" + string2, null, null);
                if (cursorQuery3 != null) {
                    try {
                        if (cursorQuery3.moveToNext() && (string = cursorQuery3.getString(cursorQuery3.getColumnIndex("data1"))) != null && !string.isEmpty()) {
                            bundle.putString("postal", eLbhX59K(string));
                        }
                        cursorQuery3.close();
                    } catch (Throwable th2) {
                        cursorQuery3.close();
                        throw th2;
                    }
                }
                Cursor cursorQuery4 = contentResolver.query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, null, "contact_id=" + string2, null, null);
                if (cursorQuery4 != null) {
                    try {
                        int columnIndex3 = cursorQuery4.getColumnIndex("data1");
                        while (cursorQuery4.moveToNext()) {
                            String[] strArr2 = S0.LNd998w.eLbhX59K;
                            if (i10 >= strArr2.length) {
                                break;
                            }
                            String string5 = cursorQuery4.getString(columnIndex3);
                            if (string5 != null && !string5.isEmpty()) {
                                bundle.putString(strArr2[i10], eLbhX59K(string5));
                            }
                            i10++;
                        }
                        cursorQuery4.close();
                    } catch (Throwable th3) {
                        cursorQuery4.close();
                        throw th3;
                    }
                }
                Intent intent = new Intent("com.google.zxing.client.android.ENCODE");
                intent.addFlags(524288);
                intent.putExtra("ENCODE_TYPE", "CONTACT_TYPE");
                intent.putExtra("ENCODE_DATA", bundle);
                intent.putExtra("ENCODE_FORMAT", com.google.zxing.MY3jR.QR_CODE.toString());
                bundle.toString();
                startActivity(intent);
            } catch (Throwable th4) {
                cursorQuery.close();
                throw th4;
            }
        } catch (IllegalArgumentException unused) {
        }
    }
}
