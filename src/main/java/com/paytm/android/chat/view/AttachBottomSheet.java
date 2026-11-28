package com.paytm.android.chat.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.chat.Jg4Z0Io9;
import com.paytm.android.chat.JmXmcSi;
import java.util.List;
import p156f2.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AttachBottomSheet extends LinearLayout {
    public Group fdmP9GD;
    public LinearLayoutManager gmzPK;
    public BottomSheetDialog njNibPNp;
    public RecyclerView vo5p9AUA;
    public TextView xINpNt2d;
    public RFQ3AA8 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void ajI4U(String str);
    }

    public AttachBottomSheet(Context context, BottomSheetDialog bottomSheetDialog, Boolean bool, MY3jR mY3jR) {
        super(context);
        aXYSYCVY(context);
        this.njNibPNp = bottomSheetDialog;
        bottomSheetDialog.setContentView(this);
        ((View) getParent()).setBackgroundColor(getResources().getColor(R.color.transparent));
        ((View) getParent()).setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.transparent)));
        this.gmzPK = new LinearLayoutManager(context, 1, false);
        this.zYD7SXW6 = new RFQ3AA8(mY3jR, bool.booleanValue());
        this.vo5p9AUA.setLayoutManager(this.gmzPK);
        this.vo5p9AUA.setAdapter(this.zYD7SXW6);
    }

    public final void aXYSYCVY(Context context) {
        View.inflate(context, Jg4Z0Io9.chat_attach_bottom_sheet, this);
        this.vo5p9AUA = (RecyclerView) findViewById(JmXmcSi.rv);
        this.xINpNt2d = (TextView) findViewById(JmXmcSi.title);
        this.fdmP9GD = (Group) findViewById(JmXmcSi.titleGroup);
    }

    public void eLbhX59K(List list) {
        if (this.njNibPNp != null) {
            this.zYD7SXW6.q1ORKN(list);
            this.njNibPNp.show();
        }
    }

    public void eszJ2B0a() {
        BottomSheetDialog bottomSheetDialog = this.njNibPNp;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    public void setTitle(String str) {
        if (str == null || str.isEmpty()) {
            this.fdmP9GD.setVisibility(8);
        } else {
            this.xINpNt2d.setText(str);
            this.fdmP9GD.setVisibility(0);
        }
    }
}
