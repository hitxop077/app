package net.one97.paytm.common.entity.replacement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum ReplacementPageType {
    L1_GRID(1, "l1_grid"),
    L2_LIST(2, "l2_list"),
    L3_LIST(3, "L3_list"),
    HOME(4, "home");

    private int index;
    private String name;

    ReplacementPageType(int i10, String str) {
        this.index = i10;
        this.name = str;
    }

    public static ReplacementPageType getPageTypeFromIndex(int i10) {
        for (ReplacementPageType replacementPageType : values()) {
            if (replacementPageType.index == i10) {
                return replacementPageType;
            }
        }
        return null;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }
}
