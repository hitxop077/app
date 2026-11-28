package com.paytm.android.chat.view;

import M2.PGzD6265;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p372m3.LNd998w;
import p372m3.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/paytm/android/chat/view/MenuItemListView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lm3/N1vNRFSd;", "listener", "", "setClickListener", "(Lm3/N1vNRFSd;)V", "", "Lcom/paytm/android/chat/view/MenuItem;", "newList", "eszJ2B0a", "(Ljava/util/List;)V", "Lm3/LNd998w;", "njNibPNp", "Lm3/LNd998w;", "adapter", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MenuItemListView extends RelativeLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final LNd998w adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemListView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PGzD6265 pGzD6265ELbhX59K = PGzD6265.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(pGzD6265ELbhX59K, "inflate(...)");
        LNd998w lNd998w = new LNd998w();
        this.adapter = lNd998w;
        pGzD6265ELbhX59K.vo5p9AUA.setAdapter(lNd998w);
    }

    public final void eszJ2B0a(List newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.adapter.updateList(newList);
    }

    public final void setClickListener(N1vNRFSd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.adapter.q1ORKN(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        PGzD6265 pGzD6265ELbhX59K = PGzD6265.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(pGzD6265ELbhX59K, "inflate(...)");
        LNd998w lNd998w = new LNd998w();
        this.adapter = lNd998w;
        pGzD6265ELbhX59K.vo5p9AUA.setAdapter(lNd998w);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        PGzD6265 pGzD6265ELbhX59K = PGzD6265.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(pGzD6265ELbhX59K, "inflate(...)");
        LNd998w lNd998w = new LNd998w();
        this.adapter = lNd998w;
        pGzD6265ELbhX59K.vo5p9AUA.setAdapter(lNd998w);
    }
}
