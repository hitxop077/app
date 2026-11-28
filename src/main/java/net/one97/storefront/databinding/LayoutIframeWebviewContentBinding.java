package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFIFrameWebview;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutIframeWebviewContentBinding extends VI3TfJlk {
    protected Item mItemData;
    public final SFIFrameWebview webview;

    public LayoutIframeWebviewContentBinding(Object obj, View view, int i10, SFIFrameWebview sFIFrameWebview) {
        super(obj, view, i10);
        this.webview = sFIFrameWebview;
    }

    public static LayoutIframeWebviewContentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutIframeWebviewContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Item getItemData() {
        return this.mItemData;
    }

    public abstract void setItemData(Item item);

    @Deprecated
    public static LayoutIframeWebviewContentBinding bind(View view, Object obj) {
        return (LayoutIframeWebviewContentBinding) VI3TfJlk.bind(obj, view, R.layout.layout_iframe_webview_content);
    }

    @Deprecated
    public static LayoutIframeWebviewContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutIframeWebviewContentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_iframe_webview_content, viewGroup, z10, obj);
    }

    public static LayoutIframeWebviewContentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutIframeWebviewContentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutIframeWebviewContentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_iframe_webview_content, null, false, obj);
    }
}
