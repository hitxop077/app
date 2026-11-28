package net.one97.storefront.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/utils/SmartCarouselCard2XNColumnCornerStyle;", "", "<init>", "()V", "", "index", "count", "colIndex", "Lr11p5ikb/W7Cnq5;", "shapeForIndex", "(III)Lr11p5ikb/W7Cnq5;", "Lfxz8mb/GU39Hcg;", "OUTER", "F", "INNER", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNColumnCornerStyle {
    public static final int $stable = 0;
    public static final SmartCarouselCard2XNColumnCornerStyle INSTANCE = new SmartCarouselCard2XNColumnCornerStyle();
    private static final float OUTER = fxz8mb.GU39Hcg.qLLw0g(10);
    private static final float INNER = fxz8mb.GU39Hcg.qLLw0g(0);

    private SmartCarouselCard2XNColumnCornerStyle() {
    }

    @JvmStatic
    public static final r11p5ikb.W7Cnq5 shapeForIndex(int index, int count, int colIndex) {
        if (count <= 0 || index < 0 || index >= count) {
            return r11p5ikb.GU39Hcg.ivfTYNl(INNER);
        }
        boolean z10 = index == 0;
        boolean z11 = index == count - 1;
        if (colIndex == 0) {
            float f10 = z10 ? OUTER : INNER;
            float f11 = INNER;
            return r11p5ikb.GU39Hcg.osx7Pl0E(f10, f11, f11, z11 ? OUTER : f11);
        }
        if (colIndex != 1) {
            return r11p5ikb.GU39Hcg.ivfTYNl(INNER);
        }
        float f12 = INNER;
        return r11p5ikb.GU39Hcg.osx7Pl0E(f12, z10 ? OUTER : f12, z11 ? OUTER : f12, f12);
    }
}
