package com.paytmbank.walletnew.passbook.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.MsY3Fb1M;
import fc6oya3h.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PassbookReadMoreTextView extends AppCompatTextView {
    public int ca3iT;
    public boolean dNE3s;
    public CharSequence fdmP9GD;
    public boolean gmzPK;
    public int i2VlO;
    public CharSequence njNibPNp;
    public int pz7TsV;
    public TextView.BufferType vo5p9AUA;
    public AAnYcst vskcqLTQ;
    public CharSequence xINpNt2d;
    public int zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ClickableSpan {
        public AAnYcst() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            PassbookReadMoreTextView passbookReadMoreTextView = PassbookReadMoreTextView.this;
            passbookReadMoreTextView.gmzPK = !passbookReadMoreTextView.gmzPK;
            passbookReadMoreTextView.qLLw0g();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(PassbookReadMoreTextView.this.pz7TsV);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PassbookReadMoreTextView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            PassbookReadMoreTextView.this.zPJpxWz();
            PassbookReadMoreTextView.this.qLLw0g();
        }
    }

    public PassbookReadMoreTextView(Context context) {
        this(context, null);
    }

    private CharSequence getDisplayableText() {
        return oZ7qYn(this.njNibPNp);
    }

    public final CharSequence dUI84(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        spannableStringBuilder.setSpan(this.vskcqLTQ, spannableStringBuilder.length() - charSequence.length(), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public final CharSequence oZ7qYn(CharSequence charSequence) {
        if (this.i2VlO == 1 && charSequence != null && charSequence.length() > this.zYD7SXW6) {
            return this.gmzPK ? q1ORKN() : uTIfLNK0();
        }
        if (this.i2VlO != 0 || charSequence == null || this.zigsCJW <= 0) {
            return charSequence;
        }
        if (this.gmzPK) {
            return getLayout().getLineCount() > this.ca3iT ? q1ORKN() : charSequence;
        }
        return uTIfLNK0();
    }

    public final CharSequence q1ORKN() {
        int i10;
        int length = this.njNibPNp.length();
        int i11 = this.i2VlO;
        if (i11 == 0) {
            length = this.zigsCJW - (this.xINpNt2d.length() + 5);
            if (length < 0) {
                i10 = this.zYD7SXW6;
                length = i10 + 1;
            }
        } else if (i11 == 1) {
            i10 = this.zYD7SXW6;
            length = i10 + 1;
        }
        return dUI84(new SpannableStringBuilder(this.njNibPNp, 0, length).append((CharSequence) "... ").append(this.xINpNt2d), this.xINpNt2d);
    }

    public final void qLLw0g() {
        super.setText(getDisplayableText(), this.vo5p9AUA);
        setMovementMethod(LinkMovementMethod.getInstance());
        setHighlightColor(0);
    }

    public final void rjljd6i() {
        if (this.i2VlO == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new MY3jR());
        }
    }

    public void setColorClickableText(int i10) {
        this.pz7TsV = i10;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.njNibPNp = charSequence;
        this.vo5p9AUA = bufferType;
        qLLw0g();
    }

    public void setTrimCollapsedText(CharSequence charSequence) {
        this.xINpNt2d = charSequence;
    }

    public void setTrimExpandedText(CharSequence charSequence) {
        this.fdmP9GD = charSequence;
    }

    public void setTrimLength(int i10) {
        this.zYD7SXW6 = i10;
        qLLw0g();
    }

    public void setTrimLines(int i10) {
        this.ca3iT = i10;
    }

    public void setTrimMode(int i10) {
        this.i2VlO = i10;
    }

    public final CharSequence uTIfLNK0() {
        if (!this.dNE3s) {
            return this.njNibPNp;
        }
        CharSequence charSequence = this.njNibPNp;
        return dUI84(new SpannableStringBuilder(charSequence, 0, charSequence.length()).append(this.fdmP9GD), this.fdmP9GD);
    }

    public final void zPJpxWz() {
        try {
            int i10 = this.ca3iT;
            if (i10 == 0) {
                this.zigsCJW = getLayout().getLineEnd(0);
            } else if (i10 <= 0 || getLineCount() < this.ca3iT) {
                this.zigsCJW = -1;
            } else {
                this.zigsCJW = getLayout().getLineEnd(this.ca3iT - 1);
            }
        } catch (Exception unused) {
        }
    }

    public PassbookReadMoreTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MsY3Fb1M.WalletPassReadMoreTextView);
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletPassReadMoreTextView_wallettrimLengthPass, 240);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(MsY3Fb1M.WalletPassReadMoreTextView_wallettrimCollapsedTextPass, KOcix7AQ.wallet_passbook_know_more);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(MsY3Fb1M.WalletPassReadMoreTextView_wallettrimExpandedTextPass, KOcix7AQ.wallet_passbook_know_less);
        this.xINpNt2d = getResources().getString(resourceId);
        if (resourceId2 != 0) {
            this.fdmP9GD = getResources().getString(resourceId2);
        } else {
            this.fdmP9GD = "";
        }
        this.ca3iT = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletPassReadMoreTextView_wallettrimLinesPass, 2);
        this.pz7TsV = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.WalletPassReadMoreTextView_walletcolorClickableTextPass, RFQ3AA8.eLbhX59K(context, GOEop.black));
        this.dNE3s = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.WalletPassReadMoreTextView_walletshowTrimExpandedTextPass, true);
        this.i2VlO = typedArrayObtainStyledAttributes.getInt(MsY3Fb1M.WalletPassReadMoreTextView_wallettrimModePass, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.vskcqLTQ = new AAnYcst();
        rjljd6i();
        qLLw0g();
    }
}
