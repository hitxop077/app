package com.google.android.exoplayer2.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.exoplayer2.LzHtV;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b implements VX4rr {
    public final Resources eszJ2B0a;

    public XbU7b(Resources resources) {
        this.eszJ2B0a = (Resources) t3jmd7k.MY3jR.ivfTYNl(resources);
    }

    public static int rjljd6i(LzHtV lzHtV) {
        int iRjljd6i = t3jmd7k.XR9Xco.rjljd6i(lzHtV.ca3iT);
        if (iRjljd6i != -1) {
            return iRjljd6i;
        }
        if (t3jmd7k.XR9Xco.qLLw0g(lzHtV.dNE3s) != null) {
            return 2;
        }
        if (t3jmd7k.XR9Xco.aXYSYCVY(lzHtV.dNE3s) != null) {
            return 1;
        }
        if (lzHtV.ytgMq == -1 && lzHtV.lw3QOa == -1) {
            return (lzHtV.c7YX1WU9 == -1 && lzHtV.unpHX == -1) ? -1 : 1;
        }
        return 2;
    }

    public final String aXYSYCVY(LzHtV lzHtV) {
        int i10 = lzHtV.c7YX1WU9;
        if (i10 == -1 || i10 < 1) {
            return "";
        }
        if (i10 == 1) {
            return this.eszJ2B0a.getString(O5Z56VT6.exo_track_mono);
        }
        if (i10 == 2) {
            return this.eszJ2B0a.getString(O5Z56VT6.exo_track_stereo);
        }
        if (i10 == 6 || i10 == 7) {
            return this.eszJ2B0a.getString(O5Z56VT6.exo_track_surround_5_point_1);
        }
        return i10 != 8 ? this.eszJ2B0a.getString(O5Z56VT6.exo_track_surround) : this.eszJ2B0a.getString(O5Z56VT6.exo_track_surround_7_point_1);
    }

    public final String dUI84(LzHtV lzHtV) {
        int i10 = lzHtV.ytgMq;
        int i11 = lzHtV.lw3QOa;
        return (i10 == -1 || i11 == -1) ? "" : this.eszJ2B0a.getString(O5Z56VT6.exo_track_resolution, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public final String eLbhX59K(LzHtV lzHtV) {
        int i10 = lzHtV.pz7TsV;
        return i10 == -1 ? "" : this.eszJ2B0a.getString(O5Z56VT6.exo_track_bitrate, Float.valueOf(i10 / 1000000.0f));
    }

    @Override // com.google.android.exoplayer2.ui.VX4rr
    public String eszJ2B0a(LzHtV lzHtV) {
        String strZPJpxWz;
        int iRjljd6i = rjljd6i(lzHtV);
        if (iRjljd6i == 2) {
            strZPJpxWz = zPJpxWz(oZ7qYn(lzHtV), dUI84(lzHtV), eLbhX59K(lzHtV));
        } else {
            strZPJpxWz = iRjljd6i == 1 ? zPJpxWz(ivfTYNl(lzHtV), aXYSYCVY(lzHtV), eLbhX59K(lzHtV)) : ivfTYNl(lzHtV);
        }
        return strZPJpxWz.length() == 0 ? this.eszJ2B0a.getString(O5Z56VT6.exo_track_unknown) : strZPJpxWz;
    }

    public final String ivfTYNl(LzHtV lzHtV) {
        String strZPJpxWz = zPJpxWz(osx7Pl0E(lzHtV), oZ7qYn(lzHtV));
        return TextUtils.isEmpty(strZPJpxWz) ? zDWsfFRp(lzHtV) : strZPJpxWz;
    }

    public final String oZ7qYn(LzHtV lzHtV) {
        String string = (lzHtV.xINpNt2d & 2) != 0 ? this.eszJ2B0a.getString(O5Z56VT6.exo_track_role_alternate) : "";
        if ((lzHtV.xINpNt2d & 4) != 0) {
            string = zPJpxWz(string, this.eszJ2B0a.getString(O5Z56VT6.exo_track_role_supplementary));
        }
        if ((lzHtV.xINpNt2d & 8) != 0) {
            string = zPJpxWz(string, this.eszJ2B0a.getString(O5Z56VT6.exo_track_role_commentary));
        }
        return (lzHtV.xINpNt2d & 1088) != 0 ? zPJpxWz(string, this.eszJ2B0a.getString(O5Z56VT6.exo_track_role_closed_captions)) : string;
    }

    public final String osx7Pl0E(LzHtV lzHtV) {
        String str = lzHtV.gmzPK;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = t3jmd7k.YcaGN.eszJ2B0a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeMyMyVU = t3jmd7k.YcaGN.myMyVU();
        String displayName = localeForLanguageTag.getDisplayName(localeMyMyVU);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            String strValueOf = String.valueOf(displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeMyMyVU));
            String strValueOf2 = String.valueOf(displayName.substring(iOffsetByCodePoints));
            return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    public final String zDWsfFRp(LzHtV lzHtV) {
        return TextUtils.isEmpty(lzHtV.vo5p9AUA) ? "" : lzHtV.vo5p9AUA;
    }

    public final String zPJpxWz(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.eszJ2B0a.getString(O5Z56VT6.exo_item_list, string, str);
            }
        }
        return string;
    }
}
