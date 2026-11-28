package com.google.zxing.client.android.book;

import S0.O5Z56VT6;
import T0.LNd998w;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SearchBookContentsListItem extends LinearLayout {
    public TextView njNibPNp;
    public TextView vo5p9AUA;

    public SearchBookContentsListItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.njNibPNp = (TextView) findViewById(O5Z56VT6.page_number_view);
        this.vo5p9AUA = (TextView) findViewById(O5Z56VT6.snippet_view);
    }

    public void set(LNd998w lNd998w) {
        this.njNibPNp.setText(lNd998w.aXYSYCVY());
        String strZDWsfFRp = lNd998w.zDWsfFRp();
        if (strZDWsfFRp.isEmpty()) {
            this.vo5p9AUA.setText("");
            return;
        }
        if (!lNd998w.ivfTYNl()) {
            this.vo5p9AUA.setText(strZDWsfFRp);
            return;
        }
        String lowerCase = LNd998w.eLbhX59K().toLowerCase(Locale.getDefault());
        String lowerCase2 = strZDWsfFRp.toLowerCase(Locale.getDefault());
        SpannableString spannableString = new SpannableString(strZDWsfFRp);
        StyleSpan styleSpan = new StyleSpan(1);
        int length = lowerCase.length();
        int i10 = 0;
        while (true) {
            int iIndexOf = lowerCase2.indexOf(lowerCase, i10);
            if (iIndexOf < 0) {
                this.vo5p9AUA.setText(spannableString);
                return;
            } else {
                int i11 = iIndexOf + length;
                spannableString.setSpan(styleSpan, iIndexOf, i11, 0);
                i10 = i11;
            }
        }
    }
}
