package Mg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR extends JmXmcSi {
    public static final int $stable = 0;
    private final Integer bgColorRes;
    private final Integer bgDrawable;
    private final int layoutType;
    private final int order;
    private final String url;

    public /* synthetic */ MY3jR(String str, int i10, Integer num, Integer num2, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, (i12 & 4) != 0 ? null : num, (i12 & 8) != 0 ? null : num2, (i12 & 16) != 0 ? 0 : i11);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, int i10, Integer num, Integer num2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = mY3jR.url;
        }
        if ((i12 & 2) != 0) {
            i10 = mY3jR.order;
        }
        if ((i12 & 4) != 0) {
            num = mY3jR.bgDrawable;
        }
        if ((i12 & 8) != 0) {
            num2 = mY3jR.bgColorRes;
        }
        if ((i12 & 16) != 0) {
            i11 = mY3jR.layoutType;
        }
        int i13 = i11;
        Integer num3 = num;
        return mY3jR.copy(str, i10, num3, num2, i13);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.order;
    }

    public final Integer component3() {
        return this.bgDrawable;
    }

    public final Integer component4() {
        return this.bgColorRes;
    }

    public final int component5() {
        return this.layoutType;
    }

    public final MY3jR copy(String url, int i10, Integer num, Integer num2, int i11) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new MY3jR(url, i10, num, num2, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.url, mY3jR.url) && this.order == mY3jR.order && Intrinsics.areEqual(this.bgDrawable, mY3jR.bgDrawable) && Intrinsics.areEqual(this.bgColorRes, mY3jR.bgColorRes) && this.layoutType == mY3jR.layoutType;
    }

    public final Integer getBgColorRes() {
        return this.bgColorRes;
    }

    public final Integer getBgDrawable() {
        return this.bgDrawable;
    }

    public final int getLayoutType() {
        return this.layoutType;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((this.url.hashCode() * 31) + Integer.hashCode(this.order)) * 31;
        Integer num = this.bgDrawable;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.bgColorRes;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.layoutType);
    }

    public String toString() {
        return "AdBannerItem(url=" + this.url + ", order=" + this.order + ", bgDrawable=" + this.bgDrawable + ", bgColorRes=" + this.bgColorRes + ", layoutType=" + this.layoutType + ")";
    }

    public MY3jR(String url, int i10, Integer num, Integer num2, int i11) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.order = i10;
        this.bgDrawable = num;
        this.bgColorRes = num2;
        this.layoutType = i11;
    }
}
