package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class OrderSummaryWebView extends WebView {
    public OrderSummaryWebView(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            requestDisallowInterceptTouchEvent(true);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return super.onTouchEvent(motionEvent);
    }

    public OrderSummaryWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
