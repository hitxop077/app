package net.one97.paytm.nativesdk.instruments.upicircle.view;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/view/UpiCircleRowMetrics;", "", "<init>", "()V", "rowPaddingHorizontal", "", "getRowPaddingHorizontal", "()I", "rowPaddingVertical", "getRowPaddingVertical", "avatarContainerSize", "getAvatarContainerSize", "textGutter", "getTextGutter", "subtitleTextSize", "getSubtitleTextSize", "lastUsedBadgeCornerRadius", "getLastUsedBadgeCornerRadius", "textStartInsetPx", "resources", "Landroid/content/res/Resources;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCircleRowMetrics {
    public static final int $stable = 0;
    private static final int avatarContainerSize;
    private static final int lastUsedBadgeCornerRadius;
    private static final int rowPaddingVertical;
    private static final int subtitleTextSize;
    private static final int textGutter;
    public static final UpiCircleRowMetrics INSTANCE = new UpiCircleRowMetrics();
    private static final int rowPaddingHorizontal = R.dimen.dimen_16dp;

    static {
        int i10 = R.dimen.dimen_12dp;
        rowPaddingVertical = i10;
        avatarContainerSize = R.dimen.dimen_48dp;
        textGutter = i10;
        subtitleTextSize = R.dimen.dimen_14sp;
        lastUsedBadgeCornerRadius = R.dimen.dimen_24dp;
    }

    private UpiCircleRowMetrics() {
    }

    public final int getAvatarContainerSize() {
        return avatarContainerSize;
    }

    public final int getLastUsedBadgeCornerRadius() {
        return lastUsedBadgeCornerRadius;
    }

    public final int getRowPaddingHorizontal() {
        return rowPaddingHorizontal;
    }

    public final int getRowPaddingVertical() {
        return rowPaddingVertical;
    }

    public final int getSubtitleTextSize() {
        return subtitleTextSize;
    }

    public final int getTextGutter() {
        return textGutter;
    }

    public final int textStartInsetPx(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(rowPaddingHorizontal) + resources.getDimensionPixelSize(avatarContainerSize) + resources.getDimensionPixelSize(textGutter);
    }
}
