package wavr5b6k;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR dUI84;
    public static final String ivfTYNl;
    public static final MY3jR oZ7qYn;
    public static final String osx7Pl0E;
    public static final SFMiYa zDWsfFRp;
    public final int aXYSYCVY;
    public final SFMiYa eLbhX59K;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static final byte[] osx7Pl0E = new byte[1792];
        public final boolean aXYSYCVY;
        public final int eLbhX59K;
        public final CharSequence eszJ2B0a;
        public char ivfTYNl;
        public int zDWsfFRp;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                osx7Pl0E[i10] = Character.getDirectionality(i10);
            }
        }

        public AAnYcst(CharSequence charSequence, boolean z10) {
            this.eszJ2B0a = charSequence;
            this.aXYSYCVY = z10;
            this.eLbhX59K = charSequence.length();
        }

        public static byte eLbhX59K(char c10) {
            return c10 < 1792 ? osx7Pl0E[c10] : Character.getDirectionality(c10);
        }

        public byte aXYSYCVY() {
            char cCharAt = this.eszJ2B0a.charAt(this.zDWsfFRp);
            this.ivfTYNl = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.eszJ2B0a, this.zDWsfFRp);
                this.zDWsfFRp += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.zDWsfFRp++;
            byte bELbhX59K = eLbhX59K(this.ivfTYNl);
            if (!this.aXYSYCVY) {
                return bELbhX59K;
            }
            char c10 = this.ivfTYNl;
            if (c10 == '<') {
                return rjljd6i();
            }
            return c10 == '&' ? dUI84() : bELbhX59K;
        }

        public final byte dUI84() {
            char cCharAt;
            do {
                int i10 = this.zDWsfFRp;
                if (i10 >= this.eLbhX59K) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.eszJ2B0a;
                this.zDWsfFRp = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.ivfTYNl = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        public byte eszJ2B0a() {
            char cCharAt = this.eszJ2B0a.charAt(this.zDWsfFRp - 1);
            this.ivfTYNl = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.eszJ2B0a, this.zDWsfFRp);
                this.zDWsfFRp -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.zDWsfFRp--;
            byte bELbhX59K = eLbhX59K(this.ivfTYNl);
            if (!this.aXYSYCVY) {
                return bELbhX59K;
            }
            char c10 = this.ivfTYNl;
            if (c10 == '>') {
                return oZ7qYn();
            }
            return c10 == ';' ? osx7Pl0E() : bELbhX59K;
        }

        public int ivfTYNl() {
            this.zDWsfFRp = this.eLbhX59K;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.zDWsfFRp > 0) {
                    byte bEszJ2B0a = eszJ2B0a();
                    if (bEszJ2B0a == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bEszJ2B0a == 1 || bEszJ2B0a == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                        }
                    } else if (bEszJ2B0a != 9) {
                        switch (bEszJ2B0a) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }

        public final byte oZ7qYn() {
            char cCharAt;
            int i10 = this.zDWsfFRp;
            while (true) {
                int i11 = this.zDWsfFRp;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.eszJ2B0a;
                int i12 = i11 - 1;
                this.zDWsfFRp = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.ivfTYNl = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.zDWsfFRp;
                        if (i13 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.eszJ2B0a;
                        int i14 = i13 - 1;
                        this.zDWsfFRp = i14;
                        cCharAt = charSequence2.charAt(i14);
                        this.ivfTYNl = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.zDWsfFRp = i10;
            this.ivfTYNl = Typography.greater;
            return (byte) 13;
        }

        public final byte osx7Pl0E() {
            char cCharAt;
            int i10 = this.zDWsfFRp;
            do {
                int i11 = this.zDWsfFRp;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.eszJ2B0a;
                int i12 = i11 - 1;
                this.zDWsfFRp = i12;
                cCharAt = charSequence.charAt(i12);
                this.ivfTYNl = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.zDWsfFRp = i10;
            this.ivfTYNl = ';';
            return (byte) 13;
        }

        public final byte rjljd6i() {
            char cCharAt;
            int i10 = this.zDWsfFRp;
            while (true) {
                int i11 = this.zDWsfFRp;
                if (i11 >= this.eLbhX59K) {
                    this.zDWsfFRp = i10;
                    this.ivfTYNl = Typography.less;
                    return (byte) 13;
                }
                CharSequence charSequence = this.eszJ2B0a;
                this.zDWsfFRp = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.ivfTYNl = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.zDWsfFRp;
                        if (i12 >= this.eLbhX59K) {
                            break;
                        }
                        CharSequence charSequence2 = this.eszJ2B0a;
                        this.zDWsfFRp = i12 + 1;
                        cCharAt = charSequence2.charAt(i12);
                        this.ivfTYNl = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        public int zDWsfFRp() {
            this.zDWsfFRp = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.zDWsfFRp < this.eLbhX59K && i10 == 0) {
                byte bAXYSYCVY = aXYSYCVY();
                if (bAXYSYCVY != 0) {
                    if (bAXYSYCVY == 1 || bAXYSYCVY == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (bAXYSYCVY != 9) {
                        switch (bAXYSYCVY) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.zDWsfFRp > 0) {
                switch (eszJ2B0a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                    default:
                        continue;
                }
                i12--;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: wavr5b6k.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2312MY3jR {
        public int aXYSYCVY;
        public SFMiYa eLbhX59K;
        public boolean eszJ2B0a;

        public C2312MY3jR() {
            eLbhX59K(MY3jR.ivfTYNl(Locale.getDefault()));
        }

        public static MY3jR aXYSYCVY(boolean z10) {
            return z10 ? MY3jR.oZ7qYn : MY3jR.dUI84;
        }

        public final void eLbhX59K(boolean z10) {
            this.eszJ2B0a = z10;
            this.eLbhX59K = MY3jR.zDWsfFRp;
            this.aXYSYCVY = 2;
        }

        public MY3jR eszJ2B0a() {
            return (this.aXYSYCVY == 2 && this.eLbhX59K == MY3jR.zDWsfFRp) ? aXYSYCVY(this.eszJ2B0a) : new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    static {
        SFMiYa sFMiYa = U080F.eLbhX59K;
        zDWsfFRp = sFMiYa;
        ivfTYNl = Character.toString((char) 8206);
        osx7Pl0E = Character.toString((char) 8207);
        dUI84 = new MY3jR(false, 2, sFMiYa);
        oZ7qYn = new MY3jR(true, 2, sFMiYa);
    }

    public MY3jR(boolean z10, int i10, SFMiYa sFMiYa) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = sFMiYa;
    }

    public static int aXYSYCVY(CharSequence charSequence) {
        return new AAnYcst(charSequence, false).ivfTYNl();
    }

    public static MY3jR eLbhX59K() {
        return new C2312MY3jR().eszJ2B0a();
    }

    public static int eszJ2B0a(CharSequence charSequence) {
        return new AAnYcst(charSequence, false).zDWsfFRp();
    }

    public static boolean ivfTYNl(Locale locale) {
        return VI3TfJlk.eszJ2B0a(locale) == 1;
    }

    public final String dUI84(CharSequence charSequence, SFMiYa sFMiYa) {
        boolean zEszJ2B0a = sFMiYa.eszJ2B0a(charSequence, 0, charSequence.length());
        if (!this.eszJ2B0a && (zEszJ2B0a || eszJ2B0a(charSequence) == 1)) {
            return ivfTYNl;
        }
        if (this.eszJ2B0a) {
            return (!zEszJ2B0a || eszJ2B0a(charSequence) == -1) ? osx7Pl0E : "";
        }
        return "";
    }

    public CharSequence oZ7qYn(CharSequence charSequence) {
        return rjljd6i(charSequence, this.eLbhX59K, true);
    }

    public final String osx7Pl0E(CharSequence charSequence, SFMiYa sFMiYa) {
        boolean zEszJ2B0a = sFMiYa.eszJ2B0a(charSequence, 0, charSequence.length());
        if (!this.eszJ2B0a && (zEszJ2B0a || aXYSYCVY(charSequence) == 1)) {
            return ivfTYNl;
        }
        if (this.eszJ2B0a) {
            return (!zEszJ2B0a || aXYSYCVY(charSequence) == -1) ? osx7Pl0E : "";
        }
        return "";
    }

    public String qLLw0g(String str, SFMiYa sFMiYa, boolean z10) {
        if (str == null) {
            return null;
        }
        return rjljd6i(str, sFMiYa, z10).toString();
    }

    public CharSequence rjljd6i(CharSequence charSequence, SFMiYa sFMiYa, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zEszJ2B0a = sFMiYa.eszJ2B0a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (zDWsfFRp() && z10) {
            spannableStringBuilder.append((CharSequence) dUI84(charSequence, zEszJ2B0a ? U080F.aXYSYCVY : U080F.eszJ2B0a));
        }
        if (zEszJ2B0a != this.eszJ2B0a) {
            spannableStringBuilder.append(zEszJ2B0a ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) osx7Pl0E(charSequence, zEszJ2B0a ? U080F.aXYSYCVY : U080F.eszJ2B0a));
        }
        return spannableStringBuilder;
    }

    public boolean zDWsfFRp() {
        return (this.aXYSYCVY & 2) != 0;
    }

    public String zPJpxWz(String str) {
        return qLLw0g(str, this.eLbhX59K, true);
    }
}
