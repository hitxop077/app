package byve9e8;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.common.collect.UhFXwfhx;
import java.util.Arrays;
import java.util.List;
import kotlin.UByte;
import l1vhbl.PGzD6265;
import q57uv07c.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends HicDZW {
    public static final byte[] uYRSwDm = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] yxejkub = {79, 112, 117, 115, 84, 97, 103, 115};

    public static boolean mTWLV(ZKBAd zKBAd) {
        return yxejkub(zKBAd, uYRSwDm);
    }

    public static boolean yxejkub(ZKBAd zKBAd, byte[] bArr) {
        if (zKBAd.eszJ2B0a() < bArr.length) {
            return false;
        }
        int iIvfTYNl = zKBAd.ivfTYNl();
        byte[] bArr2 = new byte[bArr.length];
        zKBAd.zPJpxWz(bArr2, 0, bArr.length);
        zKBAd.fIz14cTt(iIvfTYNl);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // byve9e8.HicDZW
    public long osx7Pl0E(ZKBAd zKBAd) {
        return eLbhX59K(uYRSwDm(zKBAd.zDWsfFRp()));
    }

    @Override // byve9e8.HicDZW
    public boolean rjljd6i(ZKBAd zKBAd, long j10, HicDZW.AAnYcst aAnYcst) {
        if (yxejkub(zKBAd, uYRSwDm)) {
            byte[] bArrCopyOf = Arrays.copyOf(zKBAd.zDWsfFRp(), zKBAd.osx7Pl0E());
            int iELbhX59K = YcaGN.eLbhX59K(bArrCopyOf);
            List listEszJ2B0a = YcaGN.eszJ2B0a(bArrCopyOf);
            t3jmd7k.MY3jR.osx7Pl0E(aAnYcst.eszJ2B0a == null);
            aAnYcst.eszJ2B0a = new LzHtV.AAnYcst().pXVfQS("audio/opus").egsKh(iELbhX59K).baBvqf(48000).hOK23P5(listEszJ2B0a).gA0EO();
            return true;
        }
        byte[] bArr = yxejkub;
        if (!yxejkub(zKBAd, bArr)) {
            t3jmd7k.MY3jR.oZ7qYn(aAnYcst.eszJ2B0a);
            return false;
        }
        t3jmd7k.MY3jR.oZ7qYn(aAnYcst.eszJ2B0a);
        zKBAd.sVizei(bArr.length);
        Metadata metadataELbhX59K = PGzD6265.eLbhX59K(UhFXwfhx.copyOf(PGzD6265.zPJpxWz(zKBAd, false, false).aXYSYCVY));
        if (metadataELbhX59K == null) {
            return true;
        }
        aAnYcst.eszJ2B0a = aAnYcst.eszJ2B0a.aXYSYCVY().jNLC3lHE(metadataELbhX59K.aXYSYCVY(aAnYcst.eszJ2B0a.i2VlO)).gA0EO();
        return true;
    }

    public final long uYRSwDm(byte[] bArr) {
        int i10;
        int i11;
        byte b10 = bArr[0];
        int i12 = b10 & UByte.MAX_VALUE;
        int i13 = b10 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = bArr[1] & 63;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = ModuleDescriptor.MODULE_VERSION << (i14 & 1);
        } else {
            i11 = i15 == 3 ? 60000 : ModuleDescriptor.MODULE_VERSION << i15;
        }
        return ((long) i10) * ((long) i11);
    }
}
