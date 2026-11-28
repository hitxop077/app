package com.paytm.sprint.sdk.color;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/color/SprintColorPalette;", "", "<init>", "()V", "", SFMiYa.IS_DARK_ENABLED, "()Z", "Landroidx/compose/ui/graphics/ANa7XE;", "getChromeBackground-0d7_KjU", "()J", "chromeBackground", "getChromeOnBackground-0d7_KjU", "chromeOnBackground", "getChromeOnBackgroundSecondary-0d7_KjU", "chromeOnBackgroundSecondary", "getChromeAccent-0d7_KjU", "chromeAccent", "getSheetBackground-0d7_KjU", "sheetBackground", "getSheetScrim-0d7_KjU", "sheetScrim", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintColorPalette {
    public static final int $stable = 0;
    public static final SprintColorPalette INSTANCE = new SprintColorPalette();

    private SprintColorPalette() {
    }

    private final boolean isDark() {
        SprintColorDelegate colorDelegate;
        SprintConfig config = SprintSDK.INSTANCE.getConfig();
        if (config == null || (colorDelegate = config.getColorDelegate()) == null) {
            return false;
        }
        return colorDelegate.isDarkMode();
    }

    /* JADX INFO: renamed from: getChromeAccent-0d7_KjU, reason: not valid java name */
    public final long m351getChromeAccent0d7_KjU() {
        return IvVqPzQ.zDWsfFRp(isDark() ? 4283417591L : 4278237429L);
    }

    /* JADX INFO: renamed from: getChromeBackground-0d7_KjU, reason: not valid java name */
    public final long m352getChromeBackground0d7_KjU() {
        return isDark() ? IvVqPzQ.zDWsfFRp(4279374354L) : ANa7XE.aXYSYCVY.dUI84();
    }

    /* JADX INFO: renamed from: getChromeOnBackground-0d7_KjU, reason: not valid java name */
    public final long m353getChromeOnBackground0d7_KjU() {
        return IvVqPzQ.zDWsfFRp(isDark() ? 4292927712L : 4280232247L);
    }

    /* JADX INFO: renamed from: getChromeOnBackgroundSecondary-0d7_KjU, reason: not valid java name */
    public final long m354getChromeOnBackgroundSecondary0d7_KjU() {
        return isDark() ? IvVqPzQ.zDWsfFRp(4288585374L) : ANa7XE.aXYSYCVY.eLbhX59K();
    }

    /* JADX INFO: renamed from: getSheetBackground-0d7_KjU, reason: not valid java name */
    public final long m355getSheetBackground0d7_KjU() {
        return isDark() ? IvVqPzQ.zDWsfFRp(4280163870L) : ANa7XE.aXYSYCVY.dUI84();
    }

    /* JADX INFO: renamed from: getSheetScrim-0d7_KjU, reason: not valid java name */
    public final long m356getSheetScrim0d7_KjU() {
        isDark();
        return ANa7XE.aXYSYCVY.eszJ2B0a();
    }
}
