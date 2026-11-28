package com.google.android.gms.maps;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import p46iu87g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MapView extends FrameLayout {
    public final RFQ3AA8 njNibPNp;

    public MapView(Context context) {
        super(context);
        this.njNibPNp = new RFQ3AA8(this, context, null);
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new RFQ3AA8(this, context, GoogleMapOptions.fIz14cTt(context, attributeSet));
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new RFQ3AA8(this, context, GoogleMapOptions.fIz14cTt(context, attributeSet));
        setClickable(true);
    }
}
