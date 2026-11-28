package p106dd;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmButtonV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class YcaGN {
    public final LinearLayout aXYSYCVY;
    public final PaytmButtonV3 eLbhX59K;
    public final Context eszJ2B0a;
    public int ivfTYNl;
    public int osx7Pl0E;
    public final PaytmButtonV3 zDWsfFRp;

    public YcaGN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        LinearLayout linearLayoutELbhX59K = eLbhX59K();
        this.aXYSYCVY = linearLayoutELbhX59K;
        PaytmButtonV3 paytmButtonV3ZDWsfFRp = zDWsfFRp();
        this.eLbhX59K = paytmButtonV3ZDWsfFRp;
        PaytmButtonV3 paytmButtonV3IvfTYNl = ivfTYNl();
        this.zDWsfFRp = paytmButtonV3IvfTYNl;
        linearLayoutELbhX59K.addView(paytmButtonV3ZDWsfFRp);
        linearLayoutELbhX59K.addView(paytmButtonV3IvfTYNl);
    }

    public static final void oZ7qYn(UvR31Td uvR31Td, View view) {
        uvR31Td.zDWsfFRp().invoke();
    }

    public static final void rjljd6i(UvR31Td uvR31Td, View view) {
        uvR31Td.zDWsfFRp().invoke();
    }

    public final void dUI84(final UvR31Td uvR31Td, final UvR31Td uvR31Td2) {
        if (uvR31Td != null) {
            PaytmButtonV3 paytmButtonV3 = this.eLbhX59K;
            paytmButtonV3.setVisibility(0);
            paytmButtonV3.setText(uvR31Td.rjljd6i());
            paytmButtonV3.setEnabled(uvR31Td.zPJpxWz());
            Integer numELbhX59K = uvR31Td.eLbhX59K();
            paytmButtonV3.setButtonStyle(numELbhX59K != null ? numELbhX59K.intValue() : this.ivfTYNl, 0, uvR31Td.osx7Pl0E(), uvR31Td.zPJpxWz());
            Integer numIvfTYNl = uvR31Td.ivfTYNl();
            if (numIvfTYNl != null) {
                paytmButtonV3.setIconResource(numIvfTYNl.intValue());
            }
            paytmButtonV3.setOnClickListener(new View.OnClickListener() { // from class: dd.O0DWnU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YcaGN.rjljd6i(uvR31Td, view);
                }
            });
        } else {
            this.eLbhX59K.setVisibility(8);
            Unit unit = Unit.INSTANCE;
        }
        if (uvR31Td2 == null) {
            this.zDWsfFRp.setVisibility(8);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        PaytmButtonV3 paytmButtonV4 = this.zDWsfFRp;
        paytmButtonV4.setVisibility(0);
        paytmButtonV4.setText(uvR31Td2.rjljd6i());
        paytmButtonV4.setEnabled(uvR31Td2.zPJpxWz());
        Integer numELbhX59K2 = uvR31Td2.eLbhX59K();
        paytmButtonV4.setButtonStyle(numELbhX59K2 != null ? numELbhX59K2.intValue() : this.osx7Pl0E, 0, uvR31Td2.oZ7qYn(), uvR31Td2.zPJpxWz());
        Integer numDUI84 = uvR31Td2.dUI84();
        if (numDUI84 != null) {
            paytmButtonV4.setIconResource(numDUI84.intValue());
        }
        paytmButtonV4.setOnClickListener(new View.OnClickListener() { // from class: dd.QLaNltKD
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YcaGN.oZ7qYn(uvR31Td2, view);
            }
        });
    }

    public final LinearLayout eLbhX59K() {
        LinearLayout linearLayout = new LinearLayout(this.eszJ2B0a);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    public final PaytmButtonV3 ivfTYNl() {
        PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(this.eszJ2B0a, null, 0, 6, null);
        paytmButtonV3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        paytmButtonV3.setButtonStyle(this.osx7Pl0E, 0, 0, true);
        paytmButtonV3.setVisibility(8);
        return paytmButtonV3;
    }

    public final View osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final PaytmButtonV3 zDWsfFRp() {
        PaytmButtonV3 paytmButtonV3 = new PaytmButtonV3(this.eszJ2B0a, null, 0, 6, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, ZTkvew3.aXYSYCVY(8));
        paytmButtonV3.setLayoutParams(layoutParams);
        paytmButtonV3.setButtonStyle(this.ivfTYNl, 0, 0, true);
        paytmButtonV3.setVisibility(8);
        return paytmButtonV3;
    }

    public final void zPJpxWz(int i10, int i11) {
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        PaytmButtonV3 paytmButtonV3 = this.eLbhX59K;
        paytmButtonV3.setButtonStyle(i10, 0, 0, paytmButtonV3.isEnabled());
        PaytmButtonV3 paytmButtonV4 = this.zDWsfFRp;
        paytmButtonV4.setButtonStyle(this.osx7Pl0E, 0, 0, paytmButtonV4.isEnabled());
    }
}
