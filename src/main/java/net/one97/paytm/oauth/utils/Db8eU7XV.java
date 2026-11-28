package net.one97.paytm.oauth.utils;

import android.graphics.Color;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum Db8eU7XV {
    WEAK("Weak", Color.parseColor("#fd5c5c")),
    AVERAGE("Average", Color.parseColor("#ffa400")),
    STRONG("Strong", Color.parseColor("#21c17a"));

    private static boolean containsAlphabet;
    private static boolean containsDigit;
    private static boolean containsLower;
    private static boolean containsSpecial;
    private static boolean containsUpper;
    private int color;
    private String strength;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);
    private static int REQUIRED_LENGTH = 5;
    private static int MAXIMUM_LENGTH = 15;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(String str) {
            String[] strArr = {"password", "qwerty", "paytm"};
            for (int i10 = 0; i10 < 3; i10++) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) strArr[i10], false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean dUI84() {
            return Db8eU7XV.containsLower;
        }

        public final boolean eLbhX59K(String str) {
            int length = str.length();
            int i10 = 1;
            int i11 = 0;
            char c10 = 0;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                i10 = cCharAt == c10 ? i10 + 1 : 1;
                if (i10 >= 4) {
                    return true;
                }
                i11++;
                c10 = cCharAt;
            }
            return false;
        }

        public final Db8eU7XV eszJ2B0a(String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            yxejkub();
            int length = password.length();
            char c10 = 0;
            int i10 = 0;
            while (true) {
                boolean z10 = true;
                if (i10 >= length) {
                    break;
                }
                char cCharAt = password.charAt(i10);
                if (!Character.isLetterOrDigit(cCharAt)) {
                    rtsRj(true);
                } else if (Character.isDigit(cCharAt)) {
                    rJCQt16(true);
                } else {
                    if (Character.isUpperCase(cCharAt)) {
                        oyaOvpOs(true);
                    } else {
                        jAM6dcNA(true);
                    }
                    if (!rjljd6i() && !dUI84()) {
                        z10 = false;
                    }
                    mTWLV(z10);
                }
                i10++;
            }
            if (password.length() >= zPJpxWz() && !eLbhX59K(password) && !zDWsfFRp(password) && !aXYSYCVY(password)) {
                if (oZ7qYn() && osx7Pl0E() && dUI84() && rjljd6i()) {
                    c10 = 2;
                } else if (!uTIfLNK0(password) && !qLLw0g(password) && !uYRSwDm(password) && osx7Pl0E() && ivfTYNl() && !q1ORKN(password)) {
                    c10 = 1;
                }
            }
            if (c10 == 0) {
                return Db8eU7XV.WEAK;
            }
            if (c10 != 1) {
                return c10 != 2 ? Db8eU7XV.WEAK : Db8eU7XV.STRONG;
            }
            return Db8eU7XV.AVERAGE;
        }

        public final boolean ivfTYNl() {
            return Db8eU7XV.containsAlphabet;
        }

        public final void jAM6dcNA(boolean z10) {
            Db8eU7XV.containsLower = z10;
        }

        public final void mTWLV(boolean z10) {
            Db8eU7XV.containsAlphabet = z10;
        }

        public final boolean oZ7qYn() {
            return Db8eU7XV.containsSpecial;
        }

        public final boolean osx7Pl0E() {
            return Db8eU7XV.containsDigit;
        }

        public final void oyaOvpOs(boolean z10) {
            Db8eU7XV.containsUpper = z10;
        }

        public final boolean q1ORKN(String str) {
            return new Regex("^[\\da-z]+$").matches(str) || new Regex("^[\\dA-Z]+$").matches(str);
        }

        public final boolean qLLw0g(String str) {
            return new Regex("^[a-zA-Z]*$").matches(str);
        }

        public final void rJCQt16(boolean z10) {
            Db8eU7XV.containsDigit = z10;
        }

        public final boolean rjljd6i() {
            return Db8eU7XV.containsUpper;
        }

        public final void rtsRj(boolean z10) {
            Db8eU7XV.containsSpecial = z10;
        }

        public final boolean uTIfLNK0(String str) {
            return new Regex("\\d+(?:\\.\\d+)?").matches(str);
        }

        public final boolean uYRSwDm(String str) {
            return new Regex("[-/@#$%^&_+=()]+").matches(str);
        }

        public final void yxejkub() {
            oyaOvpOs(false);
            jAM6dcNA(false);
            rJCQt16(false);
            rtsRj(false);
            mTWLV(false);
        }

        public final boolean zDWsfFRp(String str) {
            int length = str.length();
            int i10 = 1;
            int i11 = 0;
            char c10 = 0;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                i10 = cCharAt == c10 + 1 ? i10 + 1 : 1;
                if (i10 >= 4) {
                    return true;
                }
                i11++;
                c10 = cCharAt;
            }
            int length2 = str.length();
            int i12 = 1;
            int i13 = 0;
            char c11 = 0;
            while (i13 < length2) {
                char cCharAt2 = str.charAt(i13);
                i12 = cCharAt2 == c11 - 1 ? i12 + 1 : 1;
                if (i12 >= 4) {
                    return true;
                }
                i13++;
                c11 = cCharAt2;
            }
            return false;
        }

        public final int zPJpxWz() {
            return Db8eU7XV.REQUIRED_LENGTH;
        }

        public MY3jR() {
        }
    }

    Db8eU7XV(String str, int i10) {
        this.strength = str;
        this.color = i10;
    }

    public static EnumEntries<Db8eU7XV> getEntries() {
        return $ENTRIES;
    }

    public final int getColor() {
        return this.color;
    }

    public final String getStrength() {
        return this.strength;
    }

    public final void setColor(int i10) {
        this.color = i10;
    }

    public final void setStrength(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.strength = str;
    }
}
