package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.UvR31Td;
import g13xi.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TabItem extends View {
    public final int gmzPK;
    public final CharSequence njNibPNp;
    public final Drawable vo5p9AUA;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(context, attributeSet, VVpVRy.TabItem);
        this.njNibPNp = uvR31TdN84TFkA9.mTWLV(VVpVRy.TabItem_android_text);
        this.vo5p9AUA = uvR31TdN84TFkA9.dUI84(VVpVRy.TabItem_android_icon);
        this.gmzPK = uvR31TdN84TFkA9.uYRSwDm(VVpVRy.TabItem_android_layout, 0);
        uvR31TdN84TFkA9.c1pvtY();
    }
}
