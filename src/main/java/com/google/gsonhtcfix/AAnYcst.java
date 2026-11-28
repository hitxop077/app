package com.google.gsonhtcfix;

import java.lang.reflect.Field;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst implements com.google.gsonhtcfix.RFQ3AA8 {
    private static final /* synthetic */ AAnYcst[] $VALUES;
    public static final AAnYcst IDENTITY;
    public static final AAnYcst LOWER_CASE_WITH_DASHES;
    public static final AAnYcst LOWER_CASE_WITH_UNDERSCORES;
    public static final AAnYcst UPPER_CAMEL_CASE;
    public static final AAnYcst UPPER_CAMEL_CASE_WITH_SPACES;

    /* JADX INFO: compiled from: Obfuscated */
    public static enum MY3jR extends AAnYcst {
        public MY3jR(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gsonhtcfix.AAnYcst, com.google.gsonhtcfix.RFQ3AA8
        public String translateName(Field field) {
            return field.getName();
        }
    }

    static {
        MY3jR mY3jR = new MY3jR("IDENTITY", 0);
        IDENTITY = mY3jR;
        AAnYcst aAnYcst = new AAnYcst("UPPER_CAMEL_CASE", 1) { // from class: com.google.gsonhtcfix.AAnYcst.AAnYcst
            {
                MY3jR mY3jR2 = null;
            }

            @Override // com.google.gsonhtcfix.AAnYcst, com.google.gsonhtcfix.RFQ3AA8
            public String translateName(Field field) {
                return AAnYcst.upperCaseFirstLetter(field.getName());
            }
        };
        UPPER_CAMEL_CASE = aAnYcst;
        AAnYcst aAnYcst2 = new AAnYcst("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gsonhtcfix.AAnYcst.RFQ3AA8
            {
                MY3jR mY3jR2 = null;
            }

            @Override // com.google.gsonhtcfix.AAnYcst, com.google.gsonhtcfix.RFQ3AA8
            public String translateName(Field field) {
                return AAnYcst.upperCaseFirstLetter(AAnYcst.separateCamelCase(field.getName(), " "));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = aAnYcst2;
        AAnYcst aAnYcst3 = new AAnYcst("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gsonhtcfix.AAnYcst.LNd998w
            {
                MY3jR mY3jR2 = null;
            }

            @Override // com.google.gsonhtcfix.AAnYcst, com.google.gsonhtcfix.RFQ3AA8
            public String translateName(Field field) {
                return AAnYcst.separateCamelCase(field.getName(), "_").toLowerCase();
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = aAnYcst3;
        AAnYcst aAnYcst4 = new AAnYcst("LOWER_CASE_WITH_DASHES", 4) { // from class: com.google.gsonhtcfix.AAnYcst.N1vNRFSd
            {
                MY3jR mY3jR2 = null;
            }

            @Override // com.google.gsonhtcfix.AAnYcst, com.google.gsonhtcfix.RFQ3AA8
            public String translateName(Field field) {
                return AAnYcst.separateCamelCase(field.getName(), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER).toLowerCase();
            }
        };
        LOWER_CASE_WITH_DASHES = aAnYcst4;
        $VALUES = new AAnYcst[]{mY3jR, aAnYcst, aAnYcst2, aAnYcst3, aAnYcst4};
    }

    private AAnYcst(String str, int i10) {
        super(str, i10);
    }

    private static String modifyString(char c10, String str, int i10) {
        if (i10 >= str.length()) {
            return String.valueOf(c10);
        }
        return c10 + str.substring(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String separateCamelCase(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(str2);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String upperCaseFirstLetter(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        char cCharAt = str.charAt(0);
        while (i10 < str.length() - 1 && !Character.isLetter(cCharAt)) {
            sb2.append(cCharAt);
            i10++;
            cCharAt = str.charAt(i10);
        }
        if (i10 == str.length()) {
            return sb2.toString();
        }
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        sb2.append(modifyString(Character.toUpperCase(cCharAt), str, i10 + 1));
        return sb2.toString();
    }

    public static AAnYcst valueOf(String str) {
        return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
    }

    public static AAnYcst[] values() {
        return (AAnYcst[]) $VALUES.clone();
    }

    @Override // com.google.gsonhtcfix.RFQ3AA8
    public abstract /* synthetic */ String translateName(Field field);

    public /* synthetic */ AAnYcst(String str, int i10, MY3jR mY3jR) {
        this(str, i10);
    }
}
