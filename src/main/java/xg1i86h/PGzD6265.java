package xg1i86h;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PGzD6265 extends IMpOqqn {
    public static Typeface yxejkub(String str) {
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @Override // xg1i86h.IMpOqqn
    public Font uTIfLNK0(sctyryv.W7Cnq5.AAnYcst aAnYcst) {
        Typeface typefaceYxejkub;
        Font fontZPJpxWz;
        String strELbhX59K = aAnYcst.eLbhX59K();
        if (strELbhX59K == null || (typefaceYxejkub = yxejkub(strELbhX59K)) == null || (fontZPJpxWz = Jg4Z0Io9.zPJpxWz(typefaceYxejkub)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(aAnYcst.osx7Pl0E())) {
            return fontZPJpxWz;
        }
        try {
            return new Font.Builder(fontZPJpxWz).setFontVariationSettings(aAnYcst.osx7Pl0E()).build();
        } catch (IOException unused) {
            return null;
        }
    }
}
