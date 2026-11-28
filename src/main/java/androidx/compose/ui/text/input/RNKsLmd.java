package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public U080F aXYSYCVY;
    public String eszJ2B0a;
    public int eLbhX59K = -1;
    public int zDWsfFRp = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RNKsLmd(String str) {
        this.eszJ2B0a = str;
    }

    public final int aXYSYCVY() {
        U080F u080f = this.aXYSYCVY;
        return u080f == null ? this.eszJ2B0a.length() : (this.eszJ2B0a.length() - (this.zDWsfFRp - this.eLbhX59K)) + u080f.ivfTYNl();
    }

    public final void eLbhX59K(int i10, int i11, String str) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("start index must be less than or equal to end index: " + i10 + " > " + i11).toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(("start must be non-negative, but was " + i10).toString());
        }
        U080F u080f = this.aXYSYCVY;
        if (u080f != null) {
            int i12 = this.eLbhX59K;
            int i13 = i10 - i12;
            int i14 = i11 - i12;
            if (i13 >= 0 && i14 <= u080f.ivfTYNl()) {
                u080f.dUI84(i13, i14, str);
                return;
            }
            this.eszJ2B0a = toString();
            this.aXYSYCVY = null;
            this.eLbhX59K = -1;
            this.zDWsfFRp = -1;
            eLbhX59K(i10, i11, str);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i10, 64);
        int iMin2 = Math.min(this.eszJ2B0a.length() - i11, 64);
        int i15 = i10 - iMin;
        Gyx10a.eszJ2B0a(this.eszJ2B0a, cArr, 0, i15, i10);
        int i16 = iMax - iMin2;
        int i17 = iMin2 + i11;
        Gyx10a.eszJ2B0a(this.eszJ2B0a, cArr, i16, i11, i17);
        VI3TfJlk.aXYSYCVY(str, cArr, iMin);
        this.aXYSYCVY = new U080F(cArr, iMin + str.length(), i16);
        this.eLbhX59K = i15;
        this.zDWsfFRp = i17;
    }

    public final char eszJ2B0a(int i10) {
        U080F u080f = this.aXYSYCVY;
        if (u080f == null) {
            return this.eszJ2B0a.charAt(i10);
        }
        if (i10 < this.eLbhX59K) {
            return this.eszJ2B0a.charAt(i10);
        }
        int iIvfTYNl = u080f.ivfTYNl();
        int i11 = this.eLbhX59K;
        return i10 < iIvfTYNl + i11 ? u080f.zDWsfFRp(i10 - i11) : this.eszJ2B0a.charAt(i10 - ((iIvfTYNl - this.zDWsfFRp) + i11));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public String toString() {
        U080F u080f = this.aXYSYCVY;
        if (u080f == null) {
            return this.eszJ2B0a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.eszJ2B0a, 0, this.eLbhX59K);
        u080f.eszJ2B0a(sb2);
        String str = this.eszJ2B0a;
        sb2.append((CharSequence) str, this.zDWsfFRp, str.length());
        return sb2.toString();
    }
}
