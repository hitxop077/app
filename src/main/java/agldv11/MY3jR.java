package agldv11;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR implements RFQ3AA8 {
    @Override // agldv11.RFQ3AA8
    public void aXYSYCVY(AAnYcst aAnYcst, float f10) {
        mTWLV(aAnYcst).oZ7qYn(f10);
    }

    @Override // agldv11.RFQ3AA8
    public float dUI84(AAnYcst aAnYcst) {
        return eLbhX59K(aAnYcst) * 2.0f;
    }

    @Override // agldv11.RFQ3AA8
    public float eLbhX59K(AAnYcst aAnYcst) {
        return mTWLV(aAnYcst).zDWsfFRp();
    }

    @Override // agldv11.RFQ3AA8
    public float eszJ2B0a(AAnYcst aAnYcst) {
        return aAnYcst.dUI84().getElevation();
    }

    @Override // agldv11.RFQ3AA8
    public float ivfTYNl(AAnYcst aAnYcst) {
        return mTWLV(aAnYcst).eLbhX59K();
    }

    public final LNd998w mTWLV(AAnYcst aAnYcst) {
        return (LNd998w) aAnYcst.ivfTYNl();
    }

    @Override // agldv11.RFQ3AA8
    public void oZ7qYn(AAnYcst aAnYcst, Context context, ColorStateList colorStateList, float f10, float f11, float f12) {
        aAnYcst.zDWsfFRp(new LNd998w(colorStateList, f10));
        View viewDUI84 = aAnYcst.dUI84();
        viewDUI84.setClipToOutline(true);
        viewDUI84.setElevation(f11);
        rjljd6i(aAnYcst, f12);
    }

    @Override // agldv11.RFQ3AA8
    public void osx7Pl0E(AAnYcst aAnYcst) {
        if (!aAnYcst.eLbhX59K()) {
            aAnYcst.aXYSYCVY(0, 0, 0, 0);
            return;
        }
        float fIvfTYNl = ivfTYNl(aAnYcst);
        float fELbhX59K = eLbhX59K(aAnYcst);
        int iCeil = (int) Math.ceil(N1vNRFSd.eszJ2B0a(fIvfTYNl, fELbhX59K, aAnYcst.osx7Pl0E()));
        int iCeil2 = (int) Math.ceil(N1vNRFSd.aXYSYCVY(fIvfTYNl, fELbhX59K, aAnYcst.osx7Pl0E()));
        aAnYcst.aXYSYCVY(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // agldv11.RFQ3AA8
    public void q1ORKN(AAnYcst aAnYcst) {
        rjljd6i(aAnYcst, ivfTYNl(aAnYcst));
    }

    @Override // agldv11.RFQ3AA8
    public float qLLw0g(AAnYcst aAnYcst) {
        return eLbhX59K(aAnYcst) * 2.0f;
    }

    @Override // agldv11.RFQ3AA8
    public void rjljd6i(AAnYcst aAnYcst, float f10) {
        mTWLV(aAnYcst).dUI84(f10, aAnYcst.eLbhX59K(), aAnYcst.osx7Pl0E());
        osx7Pl0E(aAnYcst);
    }

    @Override // agldv11.RFQ3AA8
    public void uTIfLNK0(AAnYcst aAnYcst, ColorStateList colorStateList) {
        mTWLV(aAnYcst).osx7Pl0E(colorStateList);
    }

    @Override // agldv11.RFQ3AA8
    public void uYRSwDm(AAnYcst aAnYcst) {
        rjljd6i(aAnYcst, ivfTYNl(aAnYcst));
    }

    @Override // agldv11.RFQ3AA8
    public void zDWsfFRp(AAnYcst aAnYcst, float f10) {
        aAnYcst.dUI84().setElevation(f10);
    }

    @Override // agldv11.RFQ3AA8
    public ColorStateList zPJpxWz(AAnYcst aAnYcst) {
        return mTWLV(aAnYcst).aXYSYCVY();
    }

    @Override // agldv11.RFQ3AA8
    public void yxejkub() {
    }
}
