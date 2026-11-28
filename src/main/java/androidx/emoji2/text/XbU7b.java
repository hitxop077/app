package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteBuffer;
import jprnsn9.HicDZW;
import jprnsn9.W7Cnq5;
import p4g65ppv.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final char[] aXYSYCVY;
    public final MY3jR eLbhX59K = new MY3jR(RedirectTrail.MAX_SERIALIZED_LEN);
    public final fx39ah.AAnYcst eszJ2B0a;
    public final Typeface zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public HicDZW aXYSYCVY;
        public final SparseArray eszJ2B0a;

        public MY3jR() {
            this(1);
        }

        public final HicDZW aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public void eLbhX59K(HicDZW hicDZW, int i10, int i11) {
            MY3jR mY3jREszJ2B0a = eszJ2B0a(hicDZW.aXYSYCVY(i10));
            if (mY3jREszJ2B0a == null) {
                mY3jREszJ2B0a = new MY3jR();
                this.eszJ2B0a.put(hicDZW.aXYSYCVY(i10), mY3jREszJ2B0a);
            }
            if (i11 > i10) {
                mY3jREszJ2B0a.eLbhX59K(hicDZW, i10 + 1, i11);
            } else {
                mY3jREszJ2B0a.aXYSYCVY = hicDZW;
            }
        }

        public MY3jR eszJ2B0a(int i10) {
            SparseArray sparseArray = this.eszJ2B0a;
            if (sparseArray == null) {
                return null;
            }
            return (MY3jR) sparseArray.get(i10);
        }

        public MY3jR(int i10) {
            this.eszJ2B0a = new SparseArray(i10);
        }
    }

    public XbU7b(Typeface typeface, fx39ah.AAnYcst aAnYcst) {
        this.zDWsfFRp = typeface;
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = new char[aAnYcst.qLLw0g() * 2];
        eszJ2B0a(aAnYcst);
    }

    public static XbU7b aXYSYCVY(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            VI3TfJlk.eszJ2B0a("EmojiCompat.MetadataRepo.create");
            return new XbU7b(typeface, W7Cnq5.aXYSYCVY(byteBuffer));
        } finally {
            VI3TfJlk.aXYSYCVY();
        }
    }

    public Typeface dUI84() {
        return this.zDWsfFRp;
    }

    public char[] eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a(fx39ah.AAnYcst aAnYcst) {
        int iQLLw0g = aAnYcst.qLLw0g();
        for (int i10 = 0; i10 < iQLLw0g; i10++) {
            HicDZW hicDZW = new HicDZW(this, i10);
            Character.toChars(hicDZW.osx7Pl0E(), this.aXYSYCVY, i10 * 2);
            oZ7qYn(hicDZW);
        }
    }

    public int ivfTYNl() {
        return this.eszJ2B0a.q1ORKN();
    }

    public void oZ7qYn(HicDZW hicDZW) {
        wodoxfe.HicDZW.oZ7qYn(hicDZW, "emoji metadata cannot be null");
        wodoxfe.HicDZW.aXYSYCVY(hicDZW.eLbhX59K() > 0, "invalid metadata codepoint length");
        this.eLbhX59K.eLbhX59K(hicDZW, 0, hicDZW.eLbhX59K() - 1);
    }

    public MY3jR osx7Pl0E() {
        return this.eLbhX59K;
    }

    public fx39ah.AAnYcst zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
