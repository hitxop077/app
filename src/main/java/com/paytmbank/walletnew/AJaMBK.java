package com.paytmbank.walletnew;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AJaMBK {
    public final MY3jR aXYSYCVY;
    public final PBNetworkDataModel dUI84;
    public final ArrayList eLbhX59K;
    public final Context eszJ2B0a;
    public final int ivfTYNl;
    public final String oZ7qYn;
    public final int osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final boolean rjljd6i;
    public final int uTIfLNK0;
    public final int uYRSwDm;
    public final LinearLayout zDWsfFRp;
    public final LayoutInflater zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void dUI84(int i10, int i11, PBNetworkDataModel pBNetworkDataModel);
    }

    public AJaMBK(Context mContext, MY3jR mOnBtnClickListener, ArrayList mButtonTextList, LinearLayout mContainerLayout, int i10, int i11, PBNetworkDataModel mDataModel, String mLastIsInvoice, boolean z10) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mOnBtnClickListener, "mOnBtnClickListener");
        Intrinsics.checkNotNullParameter(mButtonTextList, "mButtonTextList");
        Intrinsics.checkNotNullParameter(mContainerLayout, "mContainerLayout");
        Intrinsics.checkNotNullParameter(mDataModel, "mDataModel");
        Intrinsics.checkNotNullParameter(mLastIsInvoice, "mLastIsInvoice");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = mOnBtnClickListener;
        this.eLbhX59K = mButtonTextList;
        this.zDWsfFRp = mContainerLayout;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.dUI84 = mDataModel;
        this.oZ7qYn = mLastIsInvoice;
        this.rjljd6i = z10;
        this.uTIfLNK0 = 8;
        this.zPJpxWz = LayoutInflater.from(mContext);
        int iYRR2N = p497q7.Lx1jI.yRR2N(mContext);
        this.q1ORKN = iYRR2N;
        this.qLLw0g = iYRR2N / 2;
        this.uYRSwDm = (int) (((double) iYRR2N) * 0.5d);
        eLbhX59K(mContainerLayout);
    }

    public static final void zDWsfFRp(AJaMBK aJaMBK, int i10, View view) {
        aJaMBK.aXYSYCVY.dUI84(i10, aJaMBK.osx7Pl0E, aJaMBK.dUI84);
    }

    public final TextView aXYSYCVY(String str, final int i10) {
        View viewInflate = this.zPJpxWz.inflate(UpCEL.wallet_pass_passbook_actionbutton, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setTransformationMethod(null);
        textView.setText(str);
        textView.setTag(str);
        if (StringsKt.equals(str, this.oZ7qYn, true)) {
            textView.setTextColor(this.eszJ2B0a.getResources().getColor(GOEop.gray));
        } else {
            textView.setTextColor(this.eszJ2B0a.getResources().getColor(GOEop.paytm_blue));
        }
        textView.setTextSize(2, 13.0f);
        int i11 = this.uTIfLNK0;
        textView.setPadding(i11, 0, i11, 0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.IulfvIP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJaMBK.zDWsfFRp(this.njNibPNp, i10, view);
            }
        });
        return textView;
    }

    public final void eLbhX59K(LinearLayout mContainer) {
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        int size = this.eLbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = this.eLbhX59K.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            String str = (String) obj;
            TextView textViewAXYSYCVY = aXYSYCVY(str, i10);
            eszJ2B0a(textViewAXYSYCVY, str);
            textViewAXYSYCVY.setBackgroundColor(0);
            textViewAXYSYCVY.setPadding(0, 0, 0, 30);
            mContainer.addView(textViewAXYSYCVY);
        }
    }

    public final int eszJ2B0a(TextView textView, String text) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        Rect rect = new Rect();
        TextPaint paint = textView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        paint.getTextBounds(text, 0, text.length(), rect);
        int iWidth = rect.width();
        int i10 = this.ivfTYNl;
        return iWidth > i10 ? i10 : iWidth + ((int) (((double) this.uTIfLNK0) * 2.5d)) + (this.uYRSwDm * 2);
    }
}
