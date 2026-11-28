package org.bouncycastle.crypto;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public abstract class I1KGSb0S implements GU39Hcg {
    private static final /* synthetic */ I1KGSb0S[] $VALUES;
    public static final I1KGSb0S ASCII;
    public static final I1KGSb0S PKCS12;
    public static final I1KGSb0S UTF8;

    public static enum MY3jR extends I1KGSb0S {
        public MY3jR(String str, int i10) {
            super(str, i10, null);
        }

        @Override // org.bouncycastle.crypto.I1KGSb0S, org.bouncycastle.crypto.GU39Hcg
        public byte[] convert(char[] cArr) {
            return RNKsLmd.PKCS5PasswordToBytes(cArr);
        }

        @Override // org.bouncycastle.crypto.I1KGSb0S, org.bouncycastle.crypto.GU39Hcg
        public String getType() {
            return "ASCII";
        }
    }

    static {
        MY3jR mY3jR = new MY3jR("ASCII", 0);
        ASCII = mY3jR;
        I1KGSb0S i1KGSb0S = new I1KGSb0S("UTF8", 1) { // from class: org.bouncycastle.crypto.I1KGSb0S.AAnYcst
            {
                MY3jR mY3jR2 = null;
            }

            @Override // org.bouncycastle.crypto.I1KGSb0S, org.bouncycastle.crypto.GU39Hcg
            public byte[] convert(char[] cArr) {
                return RNKsLmd.PKCS5PasswordToUTF8Bytes(cArr);
            }

            @Override // org.bouncycastle.crypto.I1KGSb0S, org.bouncycastle.crypto.GU39Hcg
            public String getType() {
                return "UTF8";
            }
        };
        UTF8 = i1KGSb0S;
        I1KGSb0S i1KGSb0S2 = new I1KGSb0S("PKCS12", 2) { // from class: org.bouncycastle.crypto.I1KGSb0S.RFQ3AA8
            {
                MY3jR mY3jR2 = null;
            }

            @Override // org.bouncycastle.crypto.I1KGSb0S, org.bouncycastle.crypto.GU39Hcg
            public byte[] convert(char[] cArr) {
                return RNKsLmd.PKCS12PasswordToBytes(cArr);
            }

            @Override // org.bouncycastle.crypto.I1KGSb0S, org.bouncycastle.crypto.GU39Hcg
            public String getType() {
                return "PKCS12";
            }
        };
        PKCS12 = i1KGSb0S2;
        $VALUES = new I1KGSb0S[]{mY3jR, i1KGSb0S, i1KGSb0S2};
    }

    private I1KGSb0S(String str, int i10) {
        super(str, i10);
    }

    public static I1KGSb0S valueOf(String str) {
        return (I1KGSb0S) Enum.valueOf(I1KGSb0S.class, str);
    }

    public static I1KGSb0S[] values() {
        return (I1KGSb0S[]) $VALUES.clone();
    }

    @Override // org.bouncycastle.crypto.GU39Hcg
    public abstract /* synthetic */ byte[] convert(char[] cArr);

    @Override // org.bouncycastle.crypto.GU39Hcg
    public abstract /* synthetic */ String getType();

    public /* synthetic */ I1KGSb0S(String str, int i10, MY3jR mY3jR) {
        this(str, i10);
    }
}
