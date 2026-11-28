package com.google.zxing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements SFMiYa {
    public SFMiYa[] aXYSYCVY;
    public Map eszJ2B0a;

    public final VI3TfJlk aXYSYCVY(RFQ3AA8 rfq3aa8) throws Bv3FS {
        SFMiYa[] sFMiYaArr = this.aXYSYCVY;
        if (sFMiYaArr != null) {
            for (SFMiYa sFMiYa : sFMiYaArr) {
                try {
                    return sFMiYa.eszJ2B0a(rfq3aa8, this.eszJ2B0a);
                } catch (U080F unused) {
                }
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public VI3TfJlk eLbhX59K(RFQ3AA8 rfq3aa8) {
        if (this.aXYSYCVY == null) {
            zDWsfFRp(null);
        }
        return aXYSYCVY(rfq3aa8);
    }

    @Override // com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(RFQ3AA8 rfq3aa8, Map map) {
        zDWsfFRp(map);
        return aXYSYCVY(rfq3aa8);
    }

    @Override // com.google.zxing.SFMiYa
    public void reset() {
        SFMiYa[] sFMiYaArr = this.aXYSYCVY;
        if (sFMiYaArr != null) {
            for (SFMiYa sFMiYa : sFMiYaArr) {
                sFMiYa.reset();
            }
        }
    }

    public void zDWsfFRp(Map map) {
        this.eszJ2B0a = map;
        boolean z10 = map != null && map.containsKey(N1vNRFSd.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(N1vNRFSd.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z11 = collection.contains(MY3jR.UPC_A) || collection.contains(MY3jR.UPC_E) || collection.contains(MY3jR.EAN_13) || collection.contains(MY3jR.EAN_8) || collection.contains(MY3jR.CODABAR) || collection.contains(MY3jR.CODE_39) || collection.contains(MY3jR.CODE_93) || collection.contains(MY3jR.CODE_128) || collection.contains(MY3jR.ITF) || collection.contains(MY3jR.RSS_14) || collection.contains(MY3jR.RSS_EXPANDED);
            if (z11 && !z10) {
                arrayList.add(new p432o1.VI3TfJlk(map));
            }
            if (collection.contains(MY3jR.QR_CODE)) {
                arrayList.add(new p700x1.MY3jR());
            }
            if (collection.contains(MY3jR.DATA_MATRIX)) {
                arrayList.add(new p185g1.MY3jR());
            }
            if (collection.contains(MY3jR.AZTEC)) {
                arrayList.add(new O0.AAnYcst());
            }
            if (collection.contains(MY3jR.PDF_417)) {
                arrayList.add(new p551s1.AAnYcst());
            }
            if (collection.contains(MY3jR.MAXICODE)) {
                arrayList.add(new p308k1.MY3jR());
            }
            if (z11 && z10) {
                arrayList.add(new p432o1.VI3TfJlk(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z10) {
                arrayList.add(new p432o1.VI3TfJlk(map));
            }
            arrayList.add(new p700x1.MY3jR());
            arrayList.add(new p185g1.MY3jR());
            arrayList.add(new O0.AAnYcst());
            arrayList.add(new p551s1.AAnYcst());
            arrayList.add(new p308k1.MY3jR());
            if (z10) {
                arrayList.add(new p432o1.VI3TfJlk(map));
            }
        }
        this.aXYSYCVY = (SFMiYa[]) arrayList.toArray(new SFMiYa[arrayList.size()]);
    }
}
