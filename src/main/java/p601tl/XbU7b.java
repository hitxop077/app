package p601tl;

import Ac.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum XbU7b {
    MY_PAYMENTS(RFQ3AA8.GTM_EVENT_CATEGORY_MYPAYMENTS, 44719),
    BUSINESS("business", 48984),
    LAYOUT_IGNORE_TYPE("ignore", -1);

    private int categoryId;
    private String type;

    XbU7b(String str, int i10) {
        this.type = str;
        this.categoryId = i10;
    }

    public static XbU7b fromIndex(int i10) {
        for (XbU7b xbU7b : values()) {
            if (xbU7b.categoryId == i10) {
                return xbU7b;
            }
        }
        return LAYOUT_IGNORE_TYPE;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getType() {
        return this.type;
    }

    public void setCategoryId(int i10) {
        this.categoryId = i10;
    }

    public void setType(String str) {
        this.type = str;
    }
}
