package dklu2j7;

import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends gqjl703.MY3jR implements uted8rvi.RFQ3AA8.AAnYcst {
    public final TextView aXYSYCVY;
    public final ImageView eLbhX59K;
    public final gqjl703.RFQ3AA8 zDWsfFRp;

    public Gyx10a(View view, gqjl703.RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY = (TextView) view.findViewById(n6gcj6.GU39Hcg.live_indicator_text);
        ImageView imageView = (ImageView) view.findViewById(n6gcj6.GU39Hcg.live_indicator_dot);
        this.eLbhX59K = imageView;
        this.zDWsfFRp = rfq3aa8;
        TypedArray typedArrayObtainStyledAttributes = imageView.getContext().obtainStyledAttributes(null, n6gcj6.VVpVRy.CastExpandedController, n6gcj6.LNd998w.castExpandedControllerStyle, n6gcj6.Bv3FS.CastExpandedController);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castLiveIndicatorColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        imageView.getDrawable().setColorFilter(imageView.getContext().getResources().getColor(resourceId), PorterDuff.Mode.SRC_IN);
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void aXYSYCVY() {
        ivfTYNl();
    }

    @Override // gqjl703.MY3jR
    public final void eLbhX59K(n6gcj6.AAnYcst aAnYcst) {
        super.eLbhX59K(aAnYcst);
        eszJ2B0a();
        ivfTYNl();
    }

    public final void ivfTYNl() {
        eszJ2B0a();
        this.aXYSYCVY.setVisibility(8);
        this.eLbhX59K.setVisibility(8);
    }

    @Override // gqjl703.MY3jR
    public final void zDWsfFRp() {
        eszJ2B0a();
        super.zDWsfFRp();
        ivfTYNl();
    }
}
