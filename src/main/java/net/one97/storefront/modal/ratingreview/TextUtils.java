package net.one97.storefront.modal.ratingreview;

import android.graphics.Color;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import fc6oya3h.RFQ3AA8;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class TextUtils {
    private TextUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SpannableStringBuilder addClickablePartTextViewResizable(Spanned spanned, final TextView textView, String str, final boolean z10) {
        String string = spanned.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spanned);
        if (string.contains(str)) {
            spannableStringBuilder.setSpan(new MySpannable(false) { // from class: net.one97.storefront.modal.ratingreview.TextUtils.2
                @Override // net.one97.storefront.modal.ratingreview.TextUtils.MySpannable, android.text.style.ClickableSpan
                public void onClick(View view) {
                    if (z10) {
                        TextView textView2 = textView;
                        textView2.setLayoutParams(textView2.getLayoutParams());
                        TextView textView3 = textView;
                        textView3.setText(textView3.getTag().toString(), TextView.BufferType.SPANNABLE);
                        textView.invalidate();
                        TextUtils.makeTextViewResizable(textView, -1, "See Less", false);
                        return;
                    }
                    TextView textView4 = textView;
                    textView4.setLayoutParams(textView4.getLayoutParams());
                    TextView textView5 = textView;
                    textView5.setText(textView5.getTag().toString(), TextView.BufferType.SPANNABLE);
                    textView.invalidate();
                    TextUtils.makeTextViewResizable(textView, 3, ".. See More", true);
                }
            }, string.indexOf(str), string.indexOf(str) + str.length(), 0);
        }
        return spannableStringBuilder;
    }

    public static void makeTextViewResizable(TextView textView, int i10) {
        makeTextViewResizable(textView, i10, "View more..", true);
    }

    public static void setBackGroundColor(Group group, int i10) {
        int i11;
        if (i10 == 1) {
            i11 = R.drawable.sf_review_bg_red;
        } else {
            i11 = i10 == 2 ? R.drawable.sf_review_bg_orange : R.drawable.sf_review_bg_green;
        }
        group.setBackground(RFQ3AA8.osx7Pl0E(group.getContext(), i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void makeTextViewResizable(final TextView textView, final int i10, final String str, final boolean z10) {
        if (textView.getTag() == null) {
            textView.setTag(textView.getText());
        }
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.storefront.modal.ratingreview.TextUtils.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                textView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                int i11 = i10;
                if (i11 == 0) {
                    textView.setText(((Object) textView.getText().subSequence(0, (textView.getLayout().getLineEnd(0) - str.length()) + 1)) + " " + str);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    TextView textView2 = textView;
                    textView2.setText(TextUtils.addClickablePartTextViewResizable(Html.fromHtml(textView2.getText().toString()), textView, str, z10), TextView.BufferType.SPANNABLE);
                    return;
                }
                if (i11 <= 0 || textView.getLineCount() < i10) {
                    textView.setText(((Object) textView.getText().subSequence(0, textView.getLayout().getLineEnd(textView.getLayout().getLineCount() - 1))) + " " + str);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    TextView textView3 = textView;
                    textView3.setText(TextUtils.addClickablePartTextViewResizable(Html.fromHtml(textView3.getText().toString()), textView, str, z10), TextView.BufferType.SPANNABLE);
                    return;
                }
                textView.setText(((Object) textView.getText().subSequence(0, (textView.getLayout().getLineEnd(i10 - 1) - str.length()) + 1)) + " " + str);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                TextView textView4 = textView;
                textView4.setText(TextUtils.addClickablePartTextViewResizable(Html.fromHtml(textView4.getText().toString()), textView, str, z10), TextView.BufferType.SPANNABLE);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MySpannable extends ClickableSpan {
        private boolean isUnderline;

        public MySpannable(boolean z10) {
            this.isUnderline = z10;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(this.isUnderline);
            textPaint.setColor(Color.parseColor("#1b76d3"));
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
        }
    }
}
