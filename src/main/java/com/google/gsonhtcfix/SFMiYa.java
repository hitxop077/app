package com.google.gsonhtcfix;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    private static final /* synthetic */ SFMiYa[] $VALUES;
    public static final SFMiYa DEFAULT;
    public static final SFMiYa STRING;

    /* JADX INFO: compiled from: Obfuscated */
    public static enum MY3jR extends SFMiYa {
        public MY3jR(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gsonhtcfix.SFMiYa
        public W7Cnq5 serialize(Long l10) {
            return new Bv3FS(l10);
        }
    }

    static {
        MY3jR mY3jR = new MY3jR(p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, 0);
        DEFAULT = mY3jR;
        SFMiYa sFMiYa = new SFMiYa("STRING", 1) { // from class: com.google.gsonhtcfix.SFMiYa.AAnYcst
            {
                MY3jR mY3jR2 = null;
            }

            @Override // com.google.gsonhtcfix.SFMiYa
            public W7Cnq5 serialize(Long l10) {
                return new Bv3FS(String.valueOf(l10));
            }
        };
        STRING = sFMiYa;
        $VALUES = new SFMiYa[]{mY3jR, sFMiYa};
    }

    private SFMiYa(String str, int i10) {
        super(str, i10);
    }

    public static SFMiYa valueOf(String str) {
        return (SFMiYa) Enum.valueOf(SFMiYa.class, str);
    }

    public static SFMiYa[] values() {
        return (SFMiYa[]) $VALUES.clone();
    }

    public abstract W7Cnq5 serialize(Long l10);

    public /* synthetic */ SFMiYa(String str, int i10, MY3jR mY3jR) {
        this(str, i10);
    }
}
