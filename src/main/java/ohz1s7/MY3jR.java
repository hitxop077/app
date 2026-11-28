package ohz1s7;

import java.util.ArrayList;
import java.util.Collections;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends ce98vs.XbU7b {
    public final ZKBAd yxejkub;

    public MY3jR() {
        super("Mp4WebvttDecoder");
        this.yxejkub = new ZKBAd();
    }

    public static ce98vs.AAnYcst nyeBEo(ZKBAd zKBAd, int i10) throws ce98vs.HicDZW {
        CharSequence charSequenceRJCQt16 = null;
        ce98vs.AAnYcst.C0786AAnYcst c0786AAnYcstYxejkub = null;
        while (i10 > 0) {
            if (i10 < 8) {
                throw new ce98vs.HicDZW("Incomplete vtt cue box header found.");
            }
            int iUYRSwDm = zKBAd.uYRSwDm();
            int iUYRSwDm2 = zKBAd.uYRSwDm();
            int i11 = iUYRSwDm - 8;
            String strNyeBEo = YcaGN.nyeBEo(zKBAd.zDWsfFRp(), zKBAd.ivfTYNl(), i11);
            zKBAd.sVizei(i11);
            i10 = (i10 - 8) - i11;
            if (iUYRSwDm2 == 1937011815) {
                c0786AAnYcstYxejkub = XbU7b.yxejkub(strNyeBEo);
            } else if (iUYRSwDm2 == 1885436268) {
                charSequenceRJCQt16 = XbU7b.rJCQt16(null, strNyeBEo.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceRJCQt16 == null) {
            charSequenceRJCQt16 = "";
        }
        return c0786AAnYcstYxejkub != null ? c0786AAnYcstYxejkub.yxejkub(charSequenceRJCQt16).eszJ2B0a() : XbU7b.q1ORKN(charSequenceRJCQt16);
    }

    @Override // ce98vs.XbU7b
    public ce98vs.W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10) throws ce98vs.HicDZW {
        this.yxejkub.ydGaB1bU(bArr, i10);
        ArrayList arrayList = new ArrayList();
        while (this.yxejkub.eszJ2B0a() > 0) {
            if (this.yxejkub.eszJ2B0a() < 8) {
                throw new ce98vs.HicDZW("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iUYRSwDm = this.yxejkub.uYRSwDm();
            if (this.yxejkub.uYRSwDm() == 1987343459) {
                arrayList.add(nyeBEo(this.yxejkub, iUYRSwDm - 8));
            } else {
                this.yxejkub.sVizei(iUYRSwDm - 8);
            }
        }
        return new AAnYcst(arrayList);
    }
}
