package ohz1s7;

import android.text.TextUtils;
import com.google.android.exoplayer2.IGWlX;
import java.util.ArrayList;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends ce98vs.XbU7b {
    public final RFQ3AA8 mTWLV;
    public final ZKBAd yxejkub;

    public GU39Hcg() {
        super("WebvttDecoder");
        this.yxejkub = new ZKBAd();
        this.mTWLV = new RFQ3AA8();
    }

    public static int nyeBEo(ZKBAd zKBAd) {
        int i10 = -1;
        int iIvfTYNl = 0;
        while (i10 == -1) {
            iIvfTYNl = zKBAd.ivfTYNl();
            String strMTWLV = zKBAd.mTWLV();
            if (strMTWLV == null) {
                i10 = 0;
            } else if ("STYLE".equals(strMTWLV)) {
                i10 = 2;
            } else {
                i10 = strMTWLV.startsWith("NOTE") ? 1 : 3;
            }
        }
        zKBAd.fIz14cTt(iIvfTYNl);
        return i10;
    }

    public static void wtGiK9b(ZKBAd zKBAd) {
        while (!TextUtils.isEmpty(zKBAd.mTWLV())) {
        }
    }

    @Override // ce98vs.XbU7b
    public ce98vs.W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) throws ce98vs.HicDZW {
        N1vNRFSd n1vNRFSdUYRSwDm;
        this.yxejkub.ydGaB1bU(bArr, i10);
        ArrayList arrayList = new ArrayList();
        try {
            HicDZW.zDWsfFRp(this.yxejkub);
            while (!TextUtils.isEmpty(this.yxejkub.mTWLV())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iNyeBEo = nyeBEo(this.yxejkub);
                if (iNyeBEo == 0) {
                    return new Lx1jI(arrayList2);
                }
                if (iNyeBEo == 1) {
                    wtGiK9b(this.yxejkub);
                } else if (iNyeBEo == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new ce98vs.HicDZW("A style block was found after the first cue.");
                    }
                    this.yxejkub.mTWLV();
                    arrayList.addAll(this.mTWLV.zDWsfFRp(this.yxejkub));
                } else if (iNyeBEo == 3 && (n1vNRFSdUYRSwDm = XbU7b.uYRSwDm(this.yxejkub, arrayList)) != null) {
                    arrayList2.add(n1vNRFSdUYRSwDm);
                }
            }
        } catch (IGWlX e10) {
            throw new ce98vs.HicDZW(e10);
        }
    }
}
