package dklu2j7;

import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.cast.framework.media.widget.CastSeekBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends U080F {
    public final RelativeLayout eLbhX59K;
    public final CastSeekBar ivfTYNl;
    public final gqjl703.RFQ3AA8 osx7Pl0E;
    public final TextView zDWsfFRp;

    public O5Z56VT6(RelativeLayout relativeLayout, CastSeekBar castSeekBar, gqjl703.RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = relativeLayout;
        TextView textView = (TextView) relativeLayout.findViewById(n6gcj6.GU39Hcg.tooltip);
        this.zDWsfFRp = textView;
        this.ivfTYNl = castSeekBar;
        this.osx7Pl0E = rfq3aa8;
        TypedArray typedArrayObtainStyledAttributes = textView.getContext().obtainStyledAttributes(null, n6gcj6.VVpVRy.CastExpandedController, n6gcj6.LNd998w.castExpandedControllerStyle, n6gcj6.Bv3FS.CastExpandedController);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castSeekBarTooltipBackgroundColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        textView.getBackground().setColorFilter(textView.getContext().getResources().getColor(resourceId), PorterDuff.Mode.SRC_IN);
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        oZ7qYn();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        oZ7qYn();
    }

    @Override // dklu2j7.U080F
    public final void ivfTYNl(boolean z10) {
        super.ivfTYNl(z10);
        oZ7qYn();
    }

    public final void oZ7qYn() {
        eszJ2B0a();
        this.eLbhX59K.setVisibility(8);
    }

    @Override // dklu2j7.U080F
    public final void osx7Pl0E(long j10) {
        oZ7qYn();
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        super.zDWsfFRp();
        oZ7qYn();
    }
}
